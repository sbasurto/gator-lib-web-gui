# gator-lib-web-gui

Small Java 21 library for Gator application screens and dashboards.

The library includes the legacy screen data model and `GatorJsonView`, a
safe JSON-to-HTML renderer for server-side views. Text and attributes are
escaped, executable URLs and event attributes are rejected, and repeated
items are supported with `each`/`as`.

```java
String html = new GatorJsonView().renderResource(
        "/views/inbox.json", Map.of("title", "Inbox"));
```

Views use a `root` node with `tag`, optional `attrs`, `text`, `children`,
`if`, and `each` properties. The project is GPL-3.0-or-later; see
[`LICENSE`](LICENSE) and [`NOTICE`](NOTICE).
