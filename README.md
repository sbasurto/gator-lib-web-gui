# gator-lib-web-gui

Small Java 21 library for Gator application screens and dashboards.

The library includes the legacy screen data model and `GatorJsonView`, a
safe JSON-to-HTML renderer for server-side views. Text and attributes are
escaped, executable URLs, inline styles and event attributes are rejected, and repeated
items are supported with `each`/`as`.

```java
String html = new GatorJsonView().renderResource(
        "/views/inbox.json", Map.of("title", "Inbox"));
```

Views use a `root` node with `tag`, optional `attrs`, `text`, `children`,
`if`, and `each` properties. The project is GPL-3.0-or-later; see
[`LICENSE`](LICENSE) and [`NOTICE`](NOTICE).


Attributes in `attrs` are open-ended: valid HTML attribute names, including
custom attributes, `data-*`, `aria-*` and `tabindex`, do not require registration.
Names are normalized case-insensitively; invalid or duplicate names are rejected.
Values retain model interpolation and HTML escaping. Event handlers (`on*`)
and inline `style` are blocked; attach behavior using external JavaScript.
Executable URLs are rejected in single-URL attributes and URL lists.

`srcdoc` remains available only on an iframe with an explicit `sandbox`.
The sandbox cannot grant `allow-scripts` or `allow-same-origin`; this preserves
the isolated HTML mail reader. Existing link-target protections still apply.
Screen definitions remain trusted application templates, not an HTML sanitizer
for arbitrary user-provided JSON. No `acciones` property is introduced.

## Session pages

`GatorSessionPages.confirmation` and `signedOut` render the same logout screens
for Spring applications and Gator Mail. They use `gator-lib-i18` through
`GappTranslator`, the shared favicon, and resources under `/assets/`.
The caller owns session invalidation and CSRF verification. Confirmation is
read-only; the form submits a POST only after acceptance. Without SweetAlert,
the normal form remains usable.

## Eventos de pantalla y colaboración por documento

Al abrir un documento, Gator muestra quién lo consulta y quién está editando.
El indicador de edición se activa al modificar campos. Un aviso de guardado
permite revisar la actividad recibida durante esta visita y continuar editando.
**Actualizar** solo aparece en vistas recargables por GET y sin cambios
pendientes. La actividad muestra el tipo de operación y al usuario, nunca los
valores capturados. Un aviso de cancelación o eliminación requiere pulsar
**Entendido** mientras esté vigente. Las autorizaciones se resuelven por el canal
de autorización existente. Aceptar el aviso solo confirma su lectura.

### Alcance y permisos

El controlador emite un identificador aleatorio vinculado a la sesión después
de resolver la vista. La suscripción exige la misma base, aplicación, cuenta,
bodega, tipo de documento e identificador interno. El folio visible por sí solo
es insuficiente. El tipo normalizado permite reunir el encabezado y la captura
de partidas de una entrada o salida. Otros documentos emplean su propia
pantalla y función de consulta. Un borrador sin identificador verificable,
un buscador y un listado sin documento permanecen fuera de la difusión entre
usuarios. El portal restringido de proveedores conserva su política de acceso.

Los estados de presencia se renuevan cada 20 segundos y expiran a los 75.
La salida normal los retira de inmediato. El navegador comparte el WebSocket
entre los marcos del mismo contexto y renueva las suscripciones al reconectar.
Los eventos enviados al navegador se limitan a presencia, mensajes y acuses.
El servidor descarta la identidad y los destinatarios propuestos por el cliente.
El autor no recibe una notificación de su propia acción.

### Integración de nuevas pantallas

* En el motor JSP, usar las etiquetas comunes y devolver el identificador real
  en los valores resueltos por el getter. Para agrupar varias vistas del mismo
  documento, registrar el campo de cabecera en `ScreenChannel.DOCUMENTS` de
  `gator-lib-web`. Comprobar el contexto de negocio antes de emitir una vista.
* Las operaciones de `OperationApi` notifican solo resultados exitosos con
  identidad de documento coincidente. Para una operación nueva, clasificarla en
  `ScreenChannel.rule` y declarar la clave traducida en el cliente. Cuando el
  controlador tiene su propio contrato, emitir `ScreenEvents.publish` después
  de confirmar la escritura con los identificadores del servidor. Gator Proyectos
  usa ese recorrido para proyectos, tareas, miembros, comentarios y adjuntos.
* El canónico `resources/META-INF/screen-events.json` define presentación,
  prioridad, vigencia, acuse, respuesta obligatoria, acciones y audiencia.
  Las audiencias `document`, `user:`, `group:` y `profile:` siempre se restringen
  al mismo documento. La solicitud de autorización utiliza únicamente usuarios
  que el servicio considera elegibles. El navegador puede observar
  `gator:screen:opened`, `editing`, `presence`, `notice`, `receipt`, `offline` y
  `closed` con el mismo prefijo. Los acuses nunca ejecutan operaciones de negocio.

### Despliegue y operación

1. Empaquetar las bibliotecas GUI, web, seguridad y recursos de cada interfaz
   en la misma liberación. El fragmento Servlet publica
   `/api/v1/screen-events` relativo al contexto de cada WAR. Conservar el
   origen, Host, esquema HTTPS y las cabeceras Upgrade y Connection en el proxy
   HTTP. Usar afinidad de sesión entre las solicitudes HTTP y el WebSocket.
   En Local, con Apache 2.4.47 o posterior y los módulos proxy, proxy_http y
   headers instalados, ejecutar `gator-deployer screen-events-proxy --server=localhost`.
   Revisar el plan y repetir con privilegios de administración y `--execute`.
   Solo las rutas de eventos montadas usan el conector HTTP de Tomcat por
   127.0.0.1:8080. Apache conserva Host y marca el fin de TLS exclusivamente
   en esas rutas. El resto del tráfico mantiene AJP. Verificar el cambio de
   protocolo HTTP 101 con sesión válida. Para revertir, recuperar el vhost
   respaldado por el publicador, validar la configuración y recargar Apache.
2. Para un solo nodo funciona sin configuración adicional. Para varios nodos,
   aprovisionar mediante el gestor de secretos `GATOR_SCREEN_EVENTS_KEY` con
   32 bytes aleatorios en Base64, iguales entre los nodos del mismo ambiente y
   distintos entre ambientes. Nunca guardar la clave en Git o en el WAR.
3. Los nodos deben resolver el mismo índice de base al mismo PostgreSQL.
   El enlace utiliza una conexión independiente por base activa de cada WAR,
   con LISTEN y NOTIFY sobre `gator_screen_v1` y mensajes autenticados y cifrados.
   Usar conexión directa o agrupación de sesiones. Si el índice apunta a
   PgBouncer transaccional, definir `GATOR_SCREEN_EVENTS_SESSION_PORT` con el
   puerto de sesión del mismo servidor y base. Proyectos utiliza su URL JDBC
   configurada, que debe admitir sesiones. No requiere tablas ni migraciones.
4. Probar dos sesiones en nodos distintos. Verificar la presencia al abrir el
   mismo documento, la ausencia de avisos con otra cuenta o bodega y la
   conservación de la captura al guardar el otro usuario. No se necesita
   modificar el servicio de autorizaciones móviles.
5. Si falla el enlace entre nodos, la operación HTTP continúa y el nodo conserva
   la entrega local. Los eventos son transitorios. Las colas están acotadas y
   los mensajes vencidos se descartan. Los avisos no sustituyen la bitácora
   ni la validación de concurrencia del documento. Para retirar el enlace,
   quitar la clave y reiniciar los nodos en la ventana de mantenimiento.
   Para revertir la funcionalidad completa, restaurar los WAR anteriores.

La prueba `./gradlew screenEventsTest` de `gator-lib-web` inicia dos Tomcat y un
PostgreSQL temporal limitado a loopback. Requiere JDK 21, initdb, pg_ctl, Node,
Playwright, Chrome y Firefox. Usa datos sintéticos, verifica la caída del enlace,
la reconexión, los acuses y la salida de sesión, y retira el clúster al finalizar.
