package gator.lib.web.gui.data;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HexFormat;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ScreenActionsTest {
    @Test void resolvesCatalogAndPreservesRowAndLegacyValues() {
        String id = "@gator/gatorPresentacionesCargar-88b4bd1b98898160#";
        var el = new GatorElementData();
        var attrs = new HashMap<String,String>();
        attrs.put("onclick", id + "17");
        el.addAction(attrs);
        assertEquals("onclick=\"gatorPresentacionesCargar(17, 'surtido', 'venta');\"", el.getActions(new HashMap<>()));
        assertEquals("legacy()", ScreenActions.resolve("legacy()"));
        assertThrows(IllegalArgumentException.class, () -> ScreenActions.resolve(id + "1);"));
        assertThrows(IllegalArgumentException.class, () -> ScreenActions.resolve("@gator/no-such-action"));
    }

    @Test void startupEscapesParametersAndKeepsOrder() {
        String params = "[\"ab-1\",\"</script>$1'\",\"field\"]";
        String encoded = HexFormat.of().formatHex(params.getBytes(StandardCharsets.UTF_8));
        String script = ScreenActions.startup("ready(@gator/choose:" + encoded + "@" + "@gator/pool:5b2232225d@)");
        var el = new GatorElementData();
        el.setTag("script");
        el.setLabel("@gator/production:5b5d@");
        assertTrue(el.getLabel(null).contains("produccionInicializar()"));
        assertTrue(script.contains("gatorOpenPool(id)"));
        assertTrue(script.contains("pushButton('reportesLink'+id)"));
        assertFalse(script.contains("</script>"));
        assertTrue(script.contains("$1"));
        assertTrue(script.contains("ab-1"));
        assertTrue(script.indexOf("ab-1") < script.indexOf("...[\"2\"]"));
        assertThrows(IllegalArgumentException.class, () -> ScreenActions.startup("@gator/other:5b5d@"));
    }
}
