package gator.lib.web.gui.data;

import com.google.gson.Gson;
import gator.lib.web.gui.GatorAppButton;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HexFormat;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ScreenActionsTest {
    @Test void uploadDialogButtonsResolveCatalogActionsBeforeRendering() {
        var modal = new Gson().fromJson("""
            {"botonesDerecha":[
                {"id":"btnSubeArchivos","accion":"@gator/uploadFiles-a66e57c3d5fb237f"},
                {"id":"btnCierrame","accion":"@gator/modal-ba0edcf90909039f"}
            ]}
            """, GatorModalData.class);
        var buttons = modal.getRightButtons();
        assertEquals("uploadFiles();", buttons.getFirst().getAccion(modal.getValores()));
        assertEquals("$('#modalUploadForm').modal('hide');", buttons.getLast().getAccion(modal.getValores()));
    }

    @Test void buttonResolvesRowsAndRejectsUnknownActions() {
        var button = new GatorAppButton("Presentaciones", "presentaciones", "", "btn");
        var row = new GatorElementData();
        row.setReplaceI(true);
        row.setI(5);
        button.setAccion("@gator/gatorPresentacionesCargar-88b4bd1b98898160#::i::");
        assertEquals("gatorPresentacionesCargar(5, 'surtido', 'venta');", button.getAccion(new HashMap<>(), row));
        button.setAccion("@gator/no-such-action");
        assertThrows(IllegalArgumentException.class, () -> button.getAccion());
    }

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
