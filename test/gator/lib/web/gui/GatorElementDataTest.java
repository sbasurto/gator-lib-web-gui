package gator.lib.web.gui;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.Gson;
import gator.lib.i18.GappTranslator;
import gator.lib.web.gui.data.GatorElementData;
import gator.lib.web.gui.data.GatorScreenData;
import org.junit.jupiter.api.Test;

class GatorElementDataTest {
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
