package gator.lib.web.gui;

import gator.lib.i18.GappTranslator;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/** Shared logout presentation; callers retain their own session and CSRF handling. */
public final class GatorSessionPages {
    private GatorSessionPages() { }

    private static Map<String, Object> model(String context, String language) {
        String tag = Locale.forLanguageTag(language == null ? "es" : language.replace('_', '-')).getLanguage();
        return new HashMap<>(Map.of("contextPath", context, "language", tag.equals("en") ? "en" : "es"));
    }

    public static String confirmation(String context, String language, String action,
            String csrfName, String csrfToken, String cancelUrl) throws IOException {
        var model = model(context, language);
        var translator = new GappTranslator(language);
        model.put("title", translator.translate("Are you sure you want to log out?"));
        model.put("confirm", translator.translate("Log out"));
        model.put("cancel", translator.translate("Cancel"));
        model.put("action", action);
        model.put("csrfName", csrfName);
        model.put("csrfToken", csrfToken);
        model.put("cancelUrl", cancelUrl);
        return new GatorJsonView().renderResource("gator/session/logout.json", model);
    }

    public static String signedOut(String context, String language, boolean expired) throws IOException {
        var model = model(context, language);
        var translator = new GappTranslator(language);
        model.put("title", translator.translate(expired ? "Your session has expired" : "Your session has ended"));
        model.put("copy", translator.translate("For your security, sign in again to continue."));
        model.put("login", translator.translate("Go to sign in"));
        return new GatorJsonView().renderResource("gator/session/signed-out.json", model);
    }
}
