package gator.lib.web.gui;

import com.google.gson.Gson;
import gator.lib.db.conf.GappDBConfFile;
import gator.lib.io.files.GappFiles;
import gator.lib.uihelpers.GappUIHelper;
import jakarta.servlet.ServletContext;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.SecureRandom;
import java.sql.*;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.postgresql.PGConnection;

/** Transient PostgreSQL channel between websocket nodes. No business transaction or pool is held. */
final class ScreenCluster {
    private static final Gson JSON=new Gson();
    private static final SecureRandom RANDOM=new SecureRandom();
    private final ArrayBlockingQueue<ScreenEvents.Event> outgoing=new ArrayBlockingQueue<>(256);
    private final String database;
    private final ServletContext context;
    private final Consumer<ScreenEvents.Event> incoming;
    private final Thread worker;
    private volatile boolean closed;
    private final Map<String,Long> recent=new LinkedHashMap<>();
    private record Packet(String nonce,ScreenEvents.Event event) {}

    ScreenCluster(ServletContext context,String database,Consumer<ScreenEvents.Event> incoming) {
        this.database=database;
        this.context=context;
        this.incoming=incoming;
        String key=System.getenv("GATOR_SCREEN_EVENTS_KEY");
        worker=key==null || key.isBlank()?null:Thread.ofPlatform().daemon().name("gator-screen-cluster").start(()->run(key));
    }
    void offer(ScreenEvents.Event event) {
        if(worker!=null && !closed && !outgoing.offer(event)) {
            outgoing.poll();outgoing.offer(event);
        }
    }
    void close(){
        closed=true;
        if(worker==null)return;
        worker.interrupt();
        try{worker.join(1500);}catch(InterruptedException ex){Thread.currentThread().interrupt();}
    }
    private Connection connect() throws Exception {
        if(context.getAttribute(ScreenEvents.ConnectionSource.class.getName()) instanceof ScreenEvents.ConnectionSource source)
            return source.open(database);
        String file=new GappUIHelper().getIndexConfig2(database,"system").getConfigurationFile();
        var db=JSON.fromJson(Files.readString(Path.of(GappFiles.CONF_DIR,file)),GappDBConfFile.class);
        var options=new Properties();
        options.setProperty("user",db.getUser());
        options.setProperty("password",db.getSecret());
        options.setProperty("connectTimeout","4");
        options.setProperty("socketTimeout","8");
        options.setProperty("tcpKeepAlive","true");
        if("true".equalsIgnoreCase(db.getSSL()))options.setProperty("ssl","true");
        String port=System.getenv().getOrDefault("GATOR_SCREEN_EVENTS_SESSION_PORT",db.getPortNumber());
        return DriverManager.getConnection("jdbc:postgresql://"+db.getServer()+":"+port+"/"+db.getSID(),options);
    }
    private void run(String encoded) {
        int delay=1;
        while(!closed) {
            try {
                byte[] key=Base64.getDecoder().decode(encoded);
                if(key.length!=32)throw new IllegalArgumentException();
                var secret=new SecretKeySpec(key,"AES");
                try(Connection conn=connect();Statement listen=conn.createStatement();
                    PreparedStatement send=conn.prepareStatement("select pg_notify('gator_screen_v1',?)")) {
                    conn.setAutoCommit(true);
                    var pg=conn.unwrap(PGConnection.class);
                    listen.execute("listen gator_screen_v1");
                    delay=1;
                    while(!closed) {
                        for(int i=0;i<32;i++) {
                            var event=outgoing.poll();
                            if(event==null)break;
                            if(event.expires()<=System.currentTimeMillis())continue;
                            String payload=seal(secret,event);
                            if(payload.length()>=8000)continue;
                            send.setString(1,payload);
                            send.execute();
                        }
                        for(var note:pg.getNotifications(150)) {
                            if(note.getPID()==pg.getBackendPID() || !"gator_screen_v1".equals(note.getName()))continue;
                            accept(secret,note.getParameter());
                        }
                    }
                }
            } catch(Exception unavailable) {
                if(closed)return;
                context.log("Screen events running locally. Retrying cluster connection ("+unavailable.getClass().getSimpleName()+").");
                try{Thread.sleep(delay*1000L);}catch(InterruptedException stop){return;}
                delay=Math.min(60,delay*2);
            }
        }
    }

    // PostgreSQL NOTIFY can be read and sent by other roles in this database.
    private String seal(SecretKeySpec key,ScreenEvents.Event event) throws Exception {
        var cipher=Cipher.getInstance("AES/GCM/NoPadding");
        byte[] iv=new byte[12]; RANDOM.nextBytes(iv);
        cipher.init(Cipher.ENCRYPT_MODE,key,new GCMParameterSpec(128,iv));
        var packet=new Packet(UUID.randomUUID().toString(),event);
        byte[] sealed=cipher.doFinal(JSON.toJson(packet).getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(iv)+Base64.getEncoder().encodeToString(sealed);
    }
    private void accept(SecretKeySpec key,String message) {
        try {
            var cipher=Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE,key,new GCMParameterSpec(128,Base64.getDecoder().decode(message.substring(0,16))));
            byte[] bytes=cipher.doFinal(Base64.getDecoder().decode(message.substring(16)));
            var packet=JSON.fromJson(new String(bytes,StandardCharsets.UTF_8),Packet.class);
            var event=packet.event();
            long now=System.currentTimeMillis();
            if(!database.equals(event.room().database()) || event.expires()<=now || recent.containsKey(packet.nonce()))return;
            if(recent.size()>=4096)recent.values().removeIf(expires->expires<=now);
            if(recent.size()>=4096)return;
            recent.put(packet.nonce(),event.expires());
            incoming.accept(event);
        }catch(Exception invalid){ /* Reject untrusted or foreign notifications. */ }
    }
}
