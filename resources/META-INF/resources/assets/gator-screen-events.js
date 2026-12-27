(() => {
    'use strict';
    const script = document.currentScript;
    const base = new URL('../',script.src);
    if (base.origin!==location.origin || window.gatorScreenEvents) return;
    const style = document.createElement('link');
    style.rel='stylesheet';
    style.href=new URL('assets/gator-screen-events.css',base);
    document.head.append(style);

    // One transport for the same application and its frames. Never share across WARs.
    function transport(owner) {
        const clients = new Map();
        const url = new URL('api/v1/screen-events',base);
        url.protocol = base.protocol==='https:'?'wss:':'ws:';
        let socket, retry, heartbeat, last, attempt=0;
        function send(message) {
            if (socket?.readyState===1) {
                try {socket.send(JSON.stringify(message));} catch (_) {socket.close();}
            }
        }
        function disconnect() {
            owner.clearTimeout(retry);
            owner.clearInterval(heartbeat);
            const previous=socket;
            socket=null;
            previous?.close();
        }
        function reconnect() {
            disconnect();
            clients.forEach(client=>client.receive('offline',{}));
            if(clients.size) retry=owner.setTimeout(connect,Math.min(30000,750*2**attempt++)+Math.random()*350);
        }
        function connect() {
            if(socket || !clients.size)return;
            owner.clearTimeout(retry);
            try {socket=new owner.WebSocket(url.href);} catch (_) {reconnect();return;}
            const current=socket;
            last=Date.now();
            heartbeat=owner.setInterval(()=>{
                if(current!==socket)return;
                if(Date.now()-last>50000){reconnect();return;}
                send({op:'ping'});
            },20000);
            current.onopen=()=>{if(socket===current)clients.forEach(client=>client.subscribe());};
            current.onmessage=event=>{
                if(socket!==current)return;
                try {
                    const {op,ticket,data}=JSON.parse(event.data);
                    last=Date.now();
                    if(op==='subscribed')attempt=0;
                    clients.get(ticket)?.receive(op,data);
                } catch (_) { /* An unreadable notice never interrupts the form. */ }
            };
            current.onclose=()=>{if(socket===current)reconnect();};
        }
        owner.addEventListener('online',()=>{if(!socket || socket.readyState!==1) {disconnect();connect();}});
        owner.document.addEventListener('visibilitychange',()=>{
            if(!owner.document.hidden && clients.size){
                if(!socket || Date.now()-last>50000){disconnect();connect();}else send({op:'ping'});
            }
        });
        return {
            send,
            join(ticket,client) {
                clients.set(ticket,client);
                if(socket?.readyState===1)client.subscribe();else connect();
            },
            leave(ticket) {
                send({op:'unsubscribe',ticket});
                clients.delete(ticket);
                if(!clients.size)disconnect();
            }
        };
    }
    let owner=window;
    try {if(top.location.origin===location.origin && top.location.pathname.startsWith(base.pathname))owner=top;} catch (_) {}
    const bus=owner.__gatorScreenBus ??= transport(owner);
    const en=(document.querySelector('#gator-translation')?.dataset.language || document.documentElement.lang || 'es').startsWith('en');
    const tr=(es,english)=>en?english:es;
    const labels={
        editing:tr('está editando este documento','is editing this document'),
        reading:tr('está consultando este documento','is viewing this document'),
        added:tr('agregó una partida','added an item'),changed:tr('modificó una partida','changed an item'),
        removed:tr('eliminó una partida','removed an item'),saved:tr('guardó cambios en este documento','saved changes to this document'),
        updated:tr('actualizó este documento','updated this document'),confirmed:tr('confirmó este documento','confirmed this document'),
        cancelled:tr('canceló este documento','cancelled this document'),deleted:tr('eliminó este registro','deleted this record'),
        attached:tr('adjuntó archivos al documento','attached files to the document'),
        detached:tr('eliminó un archivo adjunto','removed an attachment'),
        authorized:tr('autorizó la operación','authorized the operation'),
        authorization:tr('solicitó autorización. Revisa la solicitud en el canal de autorización elegido','requested authorization. Review the request in the selected authorization channel'),
        continue:tr('Continuar editando','Continue editing'),refresh:tr('Actualizar','Refresh'),review:tr('Ver actividad','View activity'),
        acknowledge:tr('Entendido','Acknowledge'),critical:tr('Atención requerida','Attention required'),
        interactive:tr('Documento actualizado','Document updated'),request:tr('Solicitud de autorización','Authorization request')
    };
    const emit=(name,detail)=>window.dispatchEvent(new CustomEvent('gator:screen:'+name,{detail}));
    function node(tag,cls,text) {
        const item=document.createElement(tag);
        item.className='gse-'+cls;
        if(text)item.textContent=text;
        return item;
    }
    let ticket='', root=document, dirty=false, active, timer, lastFocus;
    const history=[],queue=[],seen=new Set();
    const area=node('aside','status');
    area.setAttribute('aria-live','polite');
    area.setAttribute('aria-label',tr('Actividad del documento','Document activity'));
    const presence=node('div','presence'),toast=node('div','toast');
    area.append(presence,toast);
    const pending=()=>dirty || window.gatorDetailSaveState?.hasPending || window.gatorDetailSaveState?.busy ||
        window.gatorCapture?.hasPending || window.gatorCapture?.hasUncertain || window.gatorCapture?.busy ||
        root.querySelector('[data-save-state="pending"]');
    const send=(op,options={})=>{if(ticket)bus.send({op,ticket,...options});};
    function editing(value) {
        if(dirty===value)return;
        dirty=value;
        send('editing',{editing:dirty});
        emit('editing',dirty);
        if(dirty)active?.querySelector('.gse-refresh')?.remove();
    }
    function display() {
        if(active || !queue.length)return;
        clearTimeout(timer);
        if(document.hidden || document.querySelector('.swal2-container,.modal.show,dialog[open]:not(#editor,#task-drawer)')) {
            timer=setTimeout(display,400);return;
        }
        const message=queue.shift();
        const {id,rule,text,expires}=message;
        if(expires<=Date.now()){display();return;}
        const dialog=active=node('dialog','dialog');
        lastFocus=document.activeElement;
        dialog.dataset.mode=rule.mode;
        dialog.setAttribute('aria-labelledby','gse-title');
        const title=node('h2','title',rule.mode==='authorization'?labels.request:labels[rule.mode]);
        title.id='gse-title';
        const actions=node('div','actions');
        dialog.append(title,node('p','copy',text));
        if(pending())dialog.append(node('p','pending',tr('Tienes cambios pendientes. Se conservará tu captura.','You have unsaved changes. Your edits will be kept.')));
        else if(rule.actions.includes('refresh') && script.dataset.refresh==='true')
            dialog.append(node('p','hint',tr('Actualizar recarga los datos guardados. Las cantidades no se suman.',
                'Refresh reloads saved data. Quantities are not added together.')));
        const finish=action=>{
            if(dialog!==active)return;
            if(action==='refresh' && pending())return;
            if(action)send('reply',{id,action});
            dialog.close();
            dialog.remove();active=null;
            if(lastFocus?.isConnected)lastFocus.focus({preventScroll:true});
            if(action==='refresh'){location.reload();return;}
            display();
        };
        for(const action of rule.actions) {
            if(!labels[action] || (action==='refresh' && (pending() || script.dataset.refresh!=='true')))continue;
            const button=node('button',action,labels[action]);
            button.type='button';
            button.onclick=()=>{
                if(action==='review'){
                    const list=node('ol','history');
                    history.forEach(line=>list.append(node('li','activity',line)));
                    dialog.insertBefore(list,actions);button.remove();return;
                }
                finish(action);
            };
            actions.append(button);
        }
        dialog.append(actions);
        dialog.addEventListener('cancel',event=>{event.preventDefault();if(!rule.required)finish('continue');});
        document.body.append(dialog);
        dialog.showModal();
        timer=setTimeout(()=>finish(null),Math.max(0,expires-Date.now()));
    }
    function receive(op,data) {
        if(op==='denied'){close();return;}
        if(op==='presence' || op==='offline'){
            presence.replaceChildren();
            for(const [user,edits] of Object.entries(data))presence.append(node('div',edits?'editing':'reading',user+' '+(edits?labels.editing:labels.reading)));
        }
        if(op==='notice'){
            const {id,user,rule,ttl}=data;
            if(!(ttl>0) || !labels[rule.type] || seen.has(id))return;
            seen.add(id);
            if(seen.size>256)seen.delete(seen.values().next().value);
            if(rule.ack)send('ack',{id});
            const text=user+' '+labels[rule.type]+'.';
            history.unshift(new Date().toLocaleTimeString()+' · '+text);
            if(history.length>20)history.pop();
            if(rule.mode==='info' || rule.mode==='warning'){
                toast.dataset.mode=rule.mode;toast.textContent=text;
                clearTimeout(toast.timer);
                toast.timer=setTimeout(()=>toast.textContent='',Math.min(10000,ttl));
            } else {
                queue.push({id,rule,text,expires:Date.now()+ttl});
                queue.sort((a,b)=>b.rule.priority-a.rule.priority);
                if(queue.length>32)queue.pop();
                display();
            }
        }
        emit(op,data);
    }
    function close() {
        if(ticket){bus.leave(ticket);emit('closed',{});}
        ticket='';dirty=false;root=document;
        area.remove();presence.replaceChildren();toast.textContent='';
        active?.close();active?.remove();active=null;
        history.length=queue.length=0;
        clearTimeout(timer);clearTimeout(toast.timer);
    }
    function open(next,container=document) {
        close();
        emit('opened',{shared:!!next});
        if(!next)return;
        ticket=next;root=container;
        const host=container===document?document.body:container;
        const header=host.querySelector('.gator-detail-window-bar,.capture-window-bar,:scope > .dialog-head');
        if(header)header.after(area);
        else host.prepend(area);
        dirty=!!pending();
        bus.join(ticket,{subscribe:()=>send('subscribe',{editing:dirty}),receive});
    }
    for(const name of ['input','change'])document.addEventListener(name,event=>{
        if(root.contains(event.target) && event.isTrusted &&
            event.target.matches('textarea,select,input:not([type=search],[type=password],[type=hidden],[type=file]),[contenteditable=true]') &&
            !event.target.closest('[role=search],.gse-dialog,.swal2-container,[id^=innerPoolsContainer]'))editing(true);
    },true);
    new MutationObserver(records=>{
        for(const record of records)if(root.contains(record.target)) {
            if(record.target.dataset.saveState==='pending')editing(true);
            if(['saved','clean'].includes(record.target.dataset.saveState) && !window.gatorDetailSaveState?.hasPending && !window.gatorCapture?.hasPending)editing(false);
        }
    }).observe(document.documentElement,{subtree:true,attributes:true,attributeFilter:['data-save-state']});
    document.addEventListener('reset',()=>setTimeout(()=>{if(!window.gatorDetailSaveState?.hasPending && !window.gatorCapture?.hasPending)editing(false);},0));
    let suspended;
    window.addEventListener('pagehide',()=>{suspended=[ticket,root];close();});
    window.addEventListener('pageshow',event=>{if(event.persisted && suspended)open(...suspended);});
    window.gatorScreenEvents={open,close,editing,get ticket(){return ticket;}};
    open(script.dataset.gatorView);
})();
