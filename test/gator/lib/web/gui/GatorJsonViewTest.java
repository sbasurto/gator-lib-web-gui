/* Copyright (C) 2026 Sergio Basurto Juárez, GPL-3.0-or-later */
package gator.lib.web.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GatorJsonViewTest {
    private final GatorJsonView view = new GatorJsonView();

    @Test void permitsNativeDialogsAndSemanticPageSections() {
        assertEquals("<!doctype html><aside><h3>Panel</h3><dialog aria-labelledby=\"title\"><footer>Pie</footer></dialog></aside>",
                view.render("{\"root\":{\"tag\":\"aside\",\"children\":[{\"tag\":\"h3\",\"text\":\"Panel\"},{\"tag\":\"dialog\",\"attrs\":{\"aria-labelledby\":\"title\"},\"children\":[{\"tag\":\"footer\",\"text\":\"Pie\"}]}]}}", Map.of()));
    }

    @Test
    void escapesValuesAndRepeatsItems() {
        String json = """
                {"root":{"tag":"main","children":[
                  {"tag":"p","each":"items","as":"item","attrs":{"class":"${item.style}"},"text":"${item.label}"}
                ]}}
                """;
        assertEquals("<!doctype html><main><p class=\"active\">&lt;Inbox&gt;</p><p class=\"\">Sent &amp; archived</p></main>",
                view.render(json, Map.of("items", List.of(
                        Map.of("style", "active", "label", "<Inbox>"),
                        Map.of("style", "", "label", "Sent & archived")))));
    }

    @Test
    void rejectsExecutableContent() {
        assertThrows(IllegalArgumentException.class, () -> view.render(
                "{\"root\":{\"tag\":\"a\",\"attrs\":{\"href\":\"javascript:alert(1)\"}}}", Map.of()));
        assertThrows(IllegalArgumentException.class, () -> view.render(
                "{\"root\":{\"tag\":\"button\",\"attrs\":{\"onclick\":\"alert(1)\"}}}", Map.of()));
        assertThrows(IllegalArgumentException.class, () -> view.render(
                "{\"root\":{\"tag\":\"img\",\"attrs\":{\"src\":\"data:text/html,bad\"}}}", Map.of()));
        assertThrows(IllegalArgumentException.class, () -> view.render(
                "{\"root\":{\"tag\":\"form\",\"attrs\":{\"action\":\"javascript:alert(1)\"}}}", Map.of()));
    }

    @Test
    void permitsAccessibleNativeFormAttributes() {
        assertEquals("<!doctype html><form id=\"codes\" action=\"/mail\" enctype=\"multipart/form-data\"><label for=\"code\">Clave</label><input id=\"code\" inputmode=\"numeric\"><input type=\"file\" accept=\"image/png,image/jpeg\" multiple><button form=\"codes\"></button></form>",
                view.render("{\"root\":{\"tag\":\"form\",\"attrs\":{\"id\":\"codes\",\"action\":\"/mail\",\"enctype\":\"multipart/form-data\"},\"children\":[{\"tag\":\"label\",\"attrs\":{\"for\":\"code\"},\"text\":\"Clave\"},{\"tag\":\"input\",\"attrs\":{\"id\":\"code\",\"inputmode\":\"numeric\"}},{\"tag\":\"input\",\"attrs\":{\"type\":\"file\",\"accept\":\"image/png,image/jpeg\",\"multiple\":\"true\"}},{\"tag\":\"button\",\"attrs\":{\"form\":\"codes\"}}]}}", Map.of()));
    }

    @Test
    void permitsAccessibleContactPickerData() {
        assertEquals("<!doctype html><button aria-controls=\"contacts\" aria-expanded=\"false\" data-contact-target=\"to\" data-contact-email=\"a@example.com\"></button>",
                view.render("{\"root\":{\"tag\":\"button\",\"attrs\":{\"aria-controls\":\"contacts\",\"aria-expanded\":\"false\",\"data-contact-target\":\"to\",\"data-contact-email\":\"a@example.com\"}}}", Map.of()));
    }

    @Test
    void permitsAccessibleRichTextEditor() {
        assertEquals("<!doctype html><div id=\"editor\" contenteditable=\"true\" role=\"textbox\" aria-label=\"Contenido HTML\" aria-multiline=\"true\"></div>",
                view.render("{\"root\":{\"tag\":\"div\",\"attrs\":{\"id\":\"editor\",\"contenteditable\":\"true\",\"role\":\"textbox\",\"aria-label\":\"Contenido HTML\",\"aria-multiline\":\"true\"}}}", Map.of()));
    }

    @Test
    void permitsFolderDragDataWithoutEventHandlers() {
        assertEquals("<!doctype html><a href=\"mail\" draggable=\"true\" data-folder=\"INBOX\">Entrada</a>",
                view.render("{\"root\":{\"tag\":\"a\",\"attrs\":{\"href\":\"mail\",\"draggable\":\"true\",\"data-folder\":\"INBOX\"},\"text\":\"Entrada\"}}", Map.of()));
    }

    @Test
    void permitsOnlyIsolatedBlankTargets() {
        assertEquals("<!doctype html><a href=\"document.pdf\" target=\"_blank\" rel=\"noopener noreferrer\">Abrir</a>",
                view.render("{\"root\":{\"tag\":\"a\",\"attrs\":{\"href\":\"document.pdf\",\"target\":\"_blank\",\"rel\":\"noopener noreferrer\"},\"text\":\"Abrir\"}}", Map.of()));
        assertThrows(IllegalArgumentException.class, () -> view.render(
                "{\"root\":{\"tag\":\"a\",\"attrs\":{\"href\":\"document.pdf\",\"target\":\"_blank\"}}}", Map.of()));
    }

    @Test
    void permitsMessageUidForDragAndDrop() {
        assertEquals("<!doctype html><a draggable=\"true\" data-folder=\"INBOX\" data-message-uid=\"42\"></a>",
                view.render("{\"root\":{\"tag\":\"a\",\"attrs\":{\"draggable\":\"true\",\"data-folder\":\"INBOX\",\"data-message-uid\":\"42\"}}}", Map.of()));
    }

    @Test
    void escapesMarkdownEditorContent() {
        assertEquals("<!doctype html><textarea name=\"body\" rows=\"12\">&lt;script&gt;</textarea>",
                view.render("{\"root\":{\"tag\":\"textarea\",\"attrs\":{\"name\":\"body\",\"rows\":\"12\"},\"text\":\"${body}\"}}",
                        Map.of("body", "<script>")));
    }

    @Test
    void permitsNativeDisclosureMenus() {
        assertEquals("<!doctype html><details open><summary>Carpetas</summary><a href=\"mail\">Entrada</a></details>",
                view.render("{\"root\":{\"tag\":\"details\",\"attrs\":{\"open\":\"true\"},\"children\":[{\"tag\":\"summary\",\"text\":\"Carpetas\"},{\"tag\":\"a\",\"attrs\":{\"href\":\"mail\"},\"text\":\"Entrada\"}]}}", Map.of()));
    }

    @Test
    void permitsNativeProgressIndicators() {
        assertEquals("<!doctype html><progress class=\"ranking\" value=\"8\" max=\"10\" aria-label=\"8 mensajes\"></progress>",
                view.render("{\"root\":{\"tag\":\"progress\",\"attrs\":{\"class\":\"ranking\",\"value\":\"8\",\"max\":\"10\",\"aria-label\":\"8 mensajes\"}}}", Map.of()));
    }

    @Test
    void isolatesAndEscapesEmbeddedHtml() {
        assertEquals("<!doctype html><iframe sandbox=\"\" srcdoc=\"&lt;script&gt;alert(&quot;x&quot;)&lt;/script&gt;\"></iframe>",
                view.render("{\"root\":{\"tag\":\"iframe\",\"attrs\":{\"sandbox\":\"\",\"srcdoc\":\"${body}\"}}}",
                        Map.of("body", "<script>alert(\"x\")</script>")));
        assertThrows(IllegalArgumentException.class, () -> view.render(
                "{\"root\":{\"tag\":\"iframe\",\"attrs\":{\"srcdoc\":\"${body}\"}}}", Map.of("body", "")));
    }

    @Test
    void permitsOpenEndedAttributesAndEscapesValues() {
        String json = """
                {"root":{"tag":"main","attrs":{"data-mail-account":"${account}",
                "data-mail-theme-picker":"true","data-mail-nav":"entrada",
                "tabindex":"-1","aria-live":"polite","custom-feature":"enabled"}}}
                """;
        assertEquals("<!doctype html><main data-mail-account=\"a&amp;&quot;b\" data-mail-theme-picker=\"true\" data-mail-nav=\"entrada\" tabindex=\"-1\" aria-live=\"polite\" custom-feature=\"enabled\"></main>",
                view.render(json, Map.of("account", "a&\"b")));
    }

    @Test
    void rejectsAttributeInjectionAndActiveContent() {
        for (String name : List.of("", "x y", "x=bad", "x\">", "x/onclick", "onkeyup", "OnClick", "style")) {
            String json = new com.google.gson.Gson().toJson(Map.of("root",
                    Map.of("tag", "button", "attrs", Map.of(name, "value"))));
            assertThrows(IllegalArgumentException.class, () -> view.render(json, Map.of()), name);
        }
        for (String name : List.of("href", "src", "action", "formaction", "xlink:href", "srcset", "imagesrcset")) {
            String json = new com.google.gson.Gson().toJson(Map.of("root",
                    Map.of("tag", "button", "attrs", Map.of(name, "${url}"))));
            for (String url : List.of("javascript:alert(1)", "java\tscript:alert(1)", "vbscript:bad", "data:text/html,bad"))
                assertThrows(IllegalArgumentException.class, () -> view.render(json, Map.of("url", url)), name + ": " + url);
        }
    }

    @Test
    void requiresEffectiveIsolationForEmbeddedContent() {
        for (String sandbox : List.of("allow-scripts", "allow-same-origin", "ALLOW-SCRIPTS allow-popups")) {
            assertThrows(IllegalArgumentException.class, () -> view.render(
                    "{\"root\":{\"tag\":\"iframe\",\"attrs\":{\"sandbox\":\"${sandbox}\",\"srcdoc\":\"body\"}}}",
                    Map.of("sandbox", sandbox)));
        }
        assertThrows(IllegalArgumentException.class, () -> view.render(
                "{\"root\":{\"tag\":\"div\",\"attrs\":{\"srcdoc\":\"body\"}}}", Map.of()));
        assertEquals("<!doctype html><iframe sandbox=\"allow-popups allow-popups-to-escape-sandbox\" srcdoc=\"&lt;p&gt;Correo&lt;/p&gt;\"></iframe>",
                view.render("{\"root\":{\"tag\":\"iframe\",\"attrs\":{\"SANDBOX\":\"allow-popups allow-popups-to-escape-sandbox\",\"SRCDOC\":\"${body}\"}}}",
                        Map.of("body", "<p>Correo</p>")));
    }
}
