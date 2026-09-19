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
