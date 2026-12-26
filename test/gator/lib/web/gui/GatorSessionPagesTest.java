package gator.lib.web.gui;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GatorSessionPagesTest {
    @Test void confirmationUsesCatalogAndEscapesTheCsrfToken() throws Exception {
        String html = GatorSessionPages.confirmation("/mail", "en", "/mail/oauth/logout",
                "csrf", "\"><script>bad</script>", "/mail/");
        assertTrue(html.contains("Are you sure you want to log out?"));
        assertTrue(html.contains("favicon-softgator.png"));
        assertTrue(html.contains("method=\"post\""));
        assertTrue(html.contains("/mail/assets/gator-logout.js"));
        assertTrue(html.contains("/mail/assets/vendor/js/sweetalert2.all.min.js"));
        assertTrue(html.contains("/mail/assets/vendor/css2/sweetalert2.min.css"));
        assertFalse(html.contains("/elib/"));
        assertFalse(html.contains("<script>bad</script>"));
        assertTrue(GatorSessionPages.confirmation("/wms", "es", "/wms/logout", "csrf", "token", "/wms/")
                .contains("¿Desea cerrar la sesión?"));
    }

    @Test void signedOutUsesTheSameStandardPageAndPreservesExpiryMeaning() throws Exception {
        assertTrue(GatorSessionPages.signedOut("/mail", "es", false).contains("Tu sesión ha finalizado"));
        String expired = GatorSessionPages.signedOut("/mail", "en", true);
        assertTrue(expired.contains("Your session has expired"));
        assertTrue(expired.contains("href=\"/mail/\""));
        assertTrue(expired.contains("favicon-softgator.png"));
    }
}
