package gator.lib.web.gui.data;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ScreenActions {
    private ScreenActions() {}
    private static final Gson JSON = new Gson();
    private static final Pattern COMMAND = Pattern.compile("@gator/([a-z]+):([0-9a-f]+)@");

    private static final class Catalog {
        static final Map<String, String> ACTIONS = load("screen");
        static final Map<String, String> STARTUP = load("startup");

        static Map<String, String> load(String name) {
            try (var reader = new InputStreamReader(ScreenActions.class.getResourceAsStream(
                    "/gator/" + name + "-actions.json"), StandardCharsets.UTF_8)) {
                return Map.copyOf(JSON.fromJson(reader, new TypeToken<Map<String, String>>() {}));
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    public static String resolve(String value) {
        if (value == null || !value.startsWith("@gator/")) return value;
        int pos = value.indexOf('#');
        String id = pos < 0 ? value : value.substring(0, pos) + "#::i::";
        String body = Catalog.ACTIONS.get(id);
        if (body == null) throw new IllegalArgumentException("Unknown screen action");
        if (pos < 0 || value.equals(id)) return body;
        String index = value.substring(pos + 1);
        if (!index.matches("[0-9]{1,10}")) throw new IllegalArgumentException("Invalid screen row");
        return body.replace("::i::", index);
    }

    // Script labels can combine startup code and several pool commands.
    static String startup(String label) {
        if (!label.contains("@gator/")) return label;
        return COMMAND.matcher(label).replaceAll(match -> {
            String encoded = new String(HexFormat.of().parseHex(match.group(2)), StandardCharsets.UTF_8);
            String body = Catalog.STARTUP.get(match.group(1));
            if (body == null) throw new IllegalArgumentException("Unknown startup action");
            JsonArray params = JSON.fromJson(encoded, JsonArray.class);
            if (params == null) throw new IllegalArgumentException("Invalid startup parameters");
            for (var param : params) {
                if (!param.isJsonNull() && !param.isJsonPrimitive()) {
                    throw new IllegalArgumentException("Invalid startup parameter");
                }
            }
            return Matcher.quoteReplacement("(" + body + ")(..." + JSON.toJson(params) + ");");
        });
    }
}
