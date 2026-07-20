/* Copyright (C) 2026 Sergio Basurto Juárez, GPL-3.0-or-later */
package gator.lib.web.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GatorJsonViewTest {
    private final GatorJsonView view = new GatorJsonView();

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
    }

    @Test
    void permitsAccessibleNativeFormAttributes() {
        assertEquals("<!doctype html><form><label for=\"code\">Clave</label><input id=\"code\" inputmode=\"numeric\"></form>",
                view.render("{\"root\":{\"tag\":\"form\",\"children\":[{\"tag\":\"label\",\"attrs\":{\"for\":\"code\"},\"text\":\"Clave\"},{\"tag\":\"input\",\"attrs\":{\"id\":\"code\",\"inputmode\":\"numeric\"}}]}}", Map.of()));
    }
}
