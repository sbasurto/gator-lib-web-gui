package gator.lib.web.gui;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.*;
import jakarta.websocket.*;
import jakarta.websocket.server.*;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Predicate;

/** The only client-writable state is presence and replies to existing notices. */
public final class ScreenEvents extends HttpServlet {
    @FunctionalInterface public interface ConnectionSource { java.sql.Connection open(String database) throws java.sql.SQLException; }
    public static final String PATH = "/api/v1/screen-events";
    private static final String KEY = ScreenEvents.class.getName();
    private static final Gson JSON = new Gson();
    private static final int LEASE = 75000;
    public record Room(String database, String application, String account, String warehouse,
                       String screen, String document) {}
    public record View(Room room, String user, String profile, Set<String> groups, Predicate<HttpSession> valid,
                       Set<String> documentFields, String attachmentTable, String attachmentField) {
        public View(Room room, String user, String profile, Set<String> groups, Predicate<HttpSession> valid) {
            this(room,user,profile,groups,valid,Set.of(),null,null);
        }
    }
    public record Rule(String type, String mode, int priority, int seconds, boolean ack,
                       boolean required, List<String> actions, String audience) {}
    record Event(String id, Room room, String source, String user, String op, String target,
                 Rule rule, long expires) {}
    private static final Map<String,Rule> RULES=rules();
    private static Map<String,Rule> rules() {
        try(var input=ScreenEvents.class.getResourceAsStream("/META-INF/screen-events.json")) {
            var rules=new HashMap<String,Rule>();
            for(Rule rule:JSON.fromJson(new java.io.InputStreamReader(input,java.nio.charset.StandardCharsets.UTF_8),Rule[].class)){
                if(rule.seconds>300 || rule.seconds<1 || rule.required && rule.actions.isEmpty()
                        || rules.put(rule.type,rule)!=null)throw new IllegalArgumentException();
            }
            return Map.copyOf(rules);
        }catch(IOException|RuntimeException invalid){return Map.of();}
    }
    public static Rule rule(String type){return RULES.get(type);}
    private record Pending(Event event, boolean received) {}
    private final Map<String,Seat> seats = new ConcurrentHashMap<>();
    private final Map<String,ScreenCluster> clusters = new ConcurrentHashMap<>();
    private final ScheduledThreadPoolExecutor loop = new ScheduledThreadPoolExecutor(1,
        Thread.ofPlatform().daemon().name("gator-screen-events").factory());

    private static final class Grants extends LinkedHashMap<String,View> {
        @Override protected boolean removeEldestEntry(Map.Entry<String,View> entry) { return size()>128; }
    }

    /** Called only after the normal application controller has authorized and resolved this record. */
    public static String issue(HttpSession session, View view) {
        if (session==null || view==null || !view.valid.test(session)) return "";
        var r=view.room;
        for (String part : new String[]{r.database,r.application,r.account,r.warehouse,r.screen,r.document,view.user})
            if(part==null || part.isBlank() || part.length()>256) return "";
        String ticket=UUID.randomUUID().toString();
        synchronized(session) {
            var grants=(Grants)session.getAttribute(KEY);
            if(grants==null) { grants=new Grants(); session.setAttribute(KEY,grants); }
            grants.put(ticket,view);
        }
        return ticket;
    }

    public static View resolve(HttpSession session,String ticket) {
        if(session==null || ticket==null)return null;
        try {
            synchronized(session) {
                var grants=(Grants)session.getAttribute(KEY);
                var view=grants==null?null:grants.get(ticket);
                return view!=null && view.valid.test(session)?view:null;
            }
        } catch(RuntimeException expired) { return null; }
    }

    @Override public void init() {
        getServletContext().setAttribute(KEY,this);
        loop.scheduleWithFixedDelay(this::reap,5,5,TimeUnit.SECONDS);
    }

    @Override public void destroy() {
        getServletContext().removeAttribute(KEY);
        loop.shutdownNow();
        clusters.values().forEach(ScreenCluster::close);
        seats.values().forEach(seat->seat.link.stop());
        seats.clear();
    }

    public static final class LocalProxy {
        private LocalProxy() {}
        public static boolean localTlsUpgrade(HttpServletRequest req) {
            return (req.getContextPath()+PATH).equals(req.getRequestURI())
                && "127.0.0.1".equals(req.getRemoteAddr()) && "GET".equals(req.getMethod())
                && "websocket".equalsIgnoreCase(req.getHeader("Upgrade"))
                && "1".equals(req.getHeader("X-Gator-Screen-TLS"));
        }
    }

    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
        var session=req.getSession(false);
        String origin=(LocalProxy.localTlsUpgrade(req)?"https":req.getScheme())+"://"+req.getHeader("Host");
        if(session==null || session.getAttribute(KEY)==null || !origin.equalsIgnoreCase(req.getHeader("Origin"))
                || !"websocket".equalsIgnoreCase(req.getHeader("Upgrade")) || req.getQueryString()!=null) {
            res.sendError(403);return;
        }
        var container=(ServerContainer)getServletContext().getAttribute(ServerContainer.class.getName());
        if(container==null){res.sendError(503);return;}
        var config=ServerEndpointConfig.Builder.create(Link.class,PATH)
            .configurator(new ServerEndpointConfig.Configurator() {
                @Override public <T> T getEndpointInstance(Class<T> cls){return cls.cast(new Link(session));}
            }).build();
        try { container.upgradeHttpToWebSocket(req,res,config,Map.of()); }
        catch(DeploymentException ex){throw new IOException("Screen events unavailable",ex);}
    }

    public final class Link extends Endpoint {
        private final HttpSession http;
        private final Set<String> tickets=ConcurrentHashMap.newKeySet();
        private final BlockingQueue<String> out=new ArrayBlockingQueue<>(128);
        private volatile long last=System.currentTimeMillis();
        private volatile boolean stopped;
        private Session socket;
        private int count;
        private long window;
        Link(HttpSession http){this.http=http;}
        @Override public void onOpen(Session socket,EndpointConfig config) {
            this.socket=socket;
            socket.setMaxTextMessageBufferSize(1024);
            socket.setMaxIdleTimeout(LEASE);
            socket.getUserProperties().put("org.apache.tomcat.websocket.BLOCKING_SEND_TIMEOUT",5000L);
            socket.addMessageHandler(String.class,this::handle);
            Thread.startVirtualThread(()->{
                try {
                    while(!stopped && socket.isOpen() && System.currentTimeMillis()-last<LEASE) {
                        String msg=out.poll(3,TimeUnit.SECONDS);
                        if(msg!=null && !msg.isEmpty())socket.getBasicRemote().sendText(msg);
                    }
                } catch(IOException|RuntimeException ignored) {
                    // A broken connection must not propagate into an operation request.
                } catch(InterruptedException ex){ Thread.currentThread().interrupt(); }
                finally { stop();try{socket.close();}catch(Exception ignored){} }
            });
        }
        void send(String ticket,String op,Object data) {
            if(!stopped && !out.offer(JSON.toJson(Map.of("ticket",ticket,"op",op,"data",data))))stop();
        }
        private void handle(String text) {
            try {
                long now=System.currentTimeMillis();
                if(now-window>10000){window=now;count=0;}
                if(++count>240 || stopped){stop();return;}
                JsonObject msg=JsonParser.parseString(text).getAsJsonObject();
                String op=msg.get("op").getAsString();
                last=now;
                if(op.equals("ping")) {
                    if(http.getAttribute(KEY)==null){stop();return;}
                    send("","pong",true);return;
                }
                String ticket=msg.get("ticket").getAsString();
                View view=resolve(http,ticket);
                if(view==null){send(ticket,"denied",true);return;}
                if(op.equals("subscribe") && tickets.size()<64 && tickets.add(ticket)) {
                    Seat seat=new Seat(this,ticket,view);
                    Seat old=seats.put(ticket,seat);
                    if(old!=null)old.link.tickets.remove(ticket);
                    seat.editing=msg.has("editing")&&msg.get("editing").getAsBoolean();
                    seat.presence("join");
                    seat.snapshot();
                    send(ticket,"subscribed",true);
                    return;
                }
                Seat seat=seats.get(ticket);
                if(seat==null || seat.link!=this)return;
                switch(op) {
                    case "unsubscribe" -> leave(ticket);
                    case "editing" -> {
                        boolean editing=msg.get("editing").getAsBoolean();
                        if(seat.editing!=editing){seat.editing=editing;seat.presence("presence");}
                    }
                    case "ack","reply" -> seat.answer(msg,op);
                    default -> send(ticket,"unsupported",true);
                }
            } catch(RuntimeException invalid){stop();}
        }
        private void leave(String ticket) {
            tickets.remove(ticket);
            Seat seat=seats.get(ticket);
            if(seat!=null && seat.link==this && seats.remove(ticket,seat))seat.presence("leave");
        }
        void stop(){stopped=true;out.offer("");tickets.forEach(this::leave);}
        @Override public void onClose(Session session,CloseReason reason){stop();}
        @Override public void onError(Session session,Throwable error){stop();}
    }

    private record Peer(String user,boolean editing,long expires) {}
    private final class Seat {
        final Link link;
        final String ticket;
        final String id=UUID.randomUUID().toString();
        final View view;
        final Map<String,Peer> peers=new ConcurrentHashMap<>();
        final Map<String,Pending> pending=new ConcurrentHashMap<>();
        volatile boolean editing;
        long pulse;
        Seat(Link link,String ticket,View view){this.link=link;this.ticket=ticket;this.view=view;}
        void presence(String op) {
            pulse=System.currentTimeMillis();
            emit(new Event(UUID.randomUUID().toString(),view.room,id,view.user,op,editing?"edit":"read",null,pulse+LEASE));
        }
        void snapshot() {
            Map<String,Boolean> users=new TreeMap<>();
            peers.values().forEach(p->users.merge(p.user,p.editing,Boolean::logicalOr));
            link.send(ticket,"presence",users);
        }
        void receive(Event event) {
            if(event.user.equals(view.user) || !view.room.equals(event.room) || resolve(link.http,ticket)!=view)return;
            switch(event.op) {
                case "join","presence","leave" -> {
                    Peer next=new Peer(event.user,event.target.equals("edit"),event.expires);
                    Peer old=event.op.equals("leave")?peers.remove(event.source):peers.put(event.source,next);
                    if(old==null || old.editing!=next.editing || event.op.equals("leave"))snapshot();
                    if(event.op.equals("join") || old==null && event.op.equals("presence"))presence("presence");
                }
                case "notice" -> {
                    Rule rule=event.rule;
                    if(!rule.audience.equals("document") && !rule.audience.equals("user:"+view.user)
                            && !rule.audience.equals("profile:"+view.profile)
                            && view.groups.stream().noneMatch(g->rule.audience.equals("group:"+g)))return;
                    if(pending.size()>=64)return;
                    if(rule.ack || !rule.actions.isEmpty())pending.put(event.id,new Pending(event,false));
                    link.send(ticket,"notice",Map.of("id",event.id,"user",event.user,"rule",rule,
                            "ttl",Math.max(0,event.expires-System.currentTimeMillis())));
                }
                default -> {
                    if(event.target.equals(view.user))link.send(ticket,"receipt",Map.of("id",event.id,"user",event.user,"status",event.op));
                }
            }
        }
        void answer(JsonObject msg,String op) {
            String id=msg.get("id").getAsString();
            Pending value=pending.get(id);
            if(value==null || value.event.expires<=System.currentTimeMillis())return;
            Event original=value.event;
            if(op.equals("ack")) {
                if(value.received || !original.rule.ack)return;
                if(original.rule.actions.isEmpty())pending.remove(id);else pending.put(id,new Pending(original,true));
            } else {
                String action=msg.get("action").getAsString();
                if(!original.rule.actions.contains(action) || original.rule.ack && !value.received)return;
                op="reply."+action;
                pending.remove(id);
            }
            emit(new Event(id,view.room,this.id,view.user,op,original.user,null,original.expires));
        }
    }

    public static void publish(ServletContext context,Room room,String user,Rule rule) {
        try {
            if(rule==null || !(context.getAttribute(KEY) instanceof ScreenEvents engine))return;
            engine.emit(new Event(UUID.randomUUID().toString(),room,"",user,"notice","",rule,
                    System.currentTimeMillis()+rule.seconds*1000L));
        } catch(RuntimeException ignored){ /* Notifications are best effort. */ }
    }
    // Bound transient work even if a node is overloaded. Later presence pulses repair missing snapshots.
    private void enqueue(Runnable task) {
        if(loop.isShutdown() || loop.getQueue().size()>=2048)return;
        try{loop.execute(task);}catch(RejectedExecutionException stopped){ /* WAR is stopping. */ }
    }
    private void emit(Event event) {
        enqueue(()->{
            ScreenCluster cluster=clusters.computeIfAbsent(event.room.database,db->new ScreenCluster(getServletContext(),db,this::incoming));
            cluster.offer(event);
            dispatch(event);
        });
    }
    private void incoming(Event event){enqueue(()->dispatch(event));}
    private void dispatch(Event event) {
        if(event.expires<=System.currentTimeMillis())return;
        for(Seat seat:seats.values())seat.receive(event);
    }
    private void reap() {
        long now=System.currentTimeMillis();
        for(Seat seat:seats.values()) {
            if(resolve(seat.link.http,seat.ticket)!=seat.view){
                seat.link.send(seat.ticket,"denied",true);
                seat.link.leave(seat.ticket);
                continue;
            }
            if(seat.peers.values().removeIf(peer->peer.expires<=now))seat.snapshot();
            seat.pending.values().removeIf(p->p.event.expires<=now);
            if(now-seat.pulse>=20000)seat.presence("presence");
        }
    }
}
