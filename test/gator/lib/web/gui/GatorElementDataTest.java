package gator.lib.web.gui;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;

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
}
