package gator.lib.web.gui;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.Gson;
import gator.lib.i18.GappTranslator;
import gator.lib.web.gui.data.GatorElementData;
import gator.lib.web.gui.data.GatorScreenData;
import org.junit.jupiter.api.Test;

class GatorElementDataTest {
    @Test
    void ellipsisButtonsUseInfoInBothRenderers() {
        var screen = new GatorScreenData();
        var i18n = new GappTranslator("es").getI18n();
        for (String tag : new String[]{"button", "a", "input"}) {
            var element = new Gson().fromJson("{\"tag\":\"" + tag + "\",\"label\":\"...\","
                    + "\"defaultValue\":\"...\",\"clases\":\"btn btn-outline-primary btn-sm me-1\","
                    + "\"actions\":[{\"type\":\"button\"},{\"onclick\":\"window.chosen=true\"}]}", GatorElementData.class);
            for (String html : new String[]{element.buildGeneric(screen, element, i18n, "/"),
                    element.buildGeneric2(screen, element, i18n, "/", true)}) {
                assertTrue(html.contains("btn-info"), html);
                assertTrue(html.contains("gator-ellipsis-button"), html);
                assertFalse(html.contains("btn-outline-primary"), html);
                assertTrue(html.contains("btn-sm me-1"), html);
                assertTrue(html.contains("onclick=\"window.chosen=true\""), html);
            }
        }
    }

    @Test
    void legacyEllipsisButtonsUseInfoWithoutChangingOtherButtons() {
        var button = new GatorAppButton("", "", "", "");
        button.setLabel("…");
        button.setType("btn btn-danger btn-sm");
        assertTrue(button.getType().contains("btn-info"));
        assertFalse(button.getType().contains("btn-danger"));
        button.setLabel("Delete");
        assertEquals("btn btn-danger btn-sm", button.getType());

        var field = new Gson().fromJson("{\"tag\":\"input\",\"defaultValue\":\"...\",\"clases\":\"form-control\",\"actions\":[{\"type\":\"text\"}]}", GatorElementData.class);
        assertEquals("form-control", field.getClasses(new java.util.HashMap<>()));
    }

    @Test
    void rendersElementWithoutId() {
        var element = new GatorElementData();
        element.setId(null);
        element.setTag("button");
        var screen = new GatorScreenData();
        var i18n = new GappTranslator("es").getI18n();

        assertFalse(assertDoesNotThrow(() -> element.buildGeneric(screen, element, i18n, "/")).contains("id="));
        assertFalse(assertDoesNotThrow(() -> element.buildGeneric2(screen, element, i18n, "/", true)).contains("id="));
    }

    @Test
    void rendersElementWithNullActions() {
        var element = new Gson().fromJson("{\"tag\":\"button\",\"actions\":null}", GatorElementData.class);
        var screen = new GatorScreenData();
        var i18n = new GappTranslator("es").getI18n();

        assertDoesNotThrow(() -> element.buildGeneric(screen, element, i18n, "/"));
        assertDoesNotThrow(() -> element.buildGeneric2(screen, element, i18n, "/", true));
    }

    @Test
    void rendersNativeLocalDateTimeInput() {
        var element = new Gson().fromJson("{\"tag\":\"input\",\"id\":\"snFechaHora\",\"value\":\"fecha\",\"actions\":[{\"type\":\"datetime-local\"}]}", GatorElementData.class);
        var screen = new GatorScreenData();
        screen.addValor("fecha", "2026-09-04T14:30");
        var i18n = new GappTranslator("es").getI18n();

        assertTrue(element.buildGeneric2(screen, element, i18n, "/", true)
                .contains("type=\"datetime-local\""));
        assertTrue(element.buildGeneric2(screen, element, i18n, "/", true)
                .contains("value='2026-09-04T14:30'"));
    }
}
