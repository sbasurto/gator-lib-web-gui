/*
 * Copyright (C) 2026 Sergio Basurto Juárez
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package gator.lib.web.gui;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Renders a small, safe HTML view declared as JSON. */
public final class GatorJsonView {
    private static final Pattern VALUE = Pattern.compile("\\$\\{([A-Za-z0-9_.-]+)}");
    private static final Set<String> TAGS = Set.of(
            "html", "head", "body", "title", "meta", "link", "script", "header", "main", "nav",
            "section", "div", "span", "strong", "small", "p", "h1", "h2", "a", "img", "form", "label",
            "details", "summary",
            "input", "button", "textarea", "select", "option", "time", "dl", "dt", "dd", "pre", "iframe",
            "table", "thead", "tbody", "tr", "th", "td", "progress");
    private static final Set<String> ATTRIBUTES = Set.of(
            "lang", "charset", "name", "content", "rel", "target", "href", "src", "class", "id", "method", "action", "form",
            "type", "value", "min", "max", "minlength", "maxlength", "pattern", "autocomplete", "placeholder",
            "enctype", "accept", "multiple",
            "required", "autofocus", "disabled", "checked", "selected", "open", "title", "role", "aria-label", "aria-controls",
            "aria-expanded", "aria-multiline", "for", "inputmode", "alt", "contenteditable",
            "sandbox", "srcdoc", "referrerpolicy", "aria-hidden", "defer", "draggable",
            "data-folder", "data-message-uid", "data-csrf", "data-drop-root", "data-md",
            "data-contact-target", "data-contact-email", "rows", "spellcheck");
    private static final Set<String> VOID_TAGS = Set.of("meta", "link", "img", "input");
    private static final Set<String> BOOLEAN_ATTRIBUTES = Set.of(
            "required", "autofocus", "disabled", "checked", "selected", "open", "defer", "multiple");

    public String renderResource(String resource, Map<String, ?> model) throws IOException {
        String name = resource.startsWith("/") ? resource.substring(1) : resource;
        try (InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(name)) {
            if (input == null) throw new IOException("JSON view not found: " + resource);
            return render(new String(input.readAllBytes(), StandardCharsets.UTF_8), model);
        }
    }

    public String render(String json, Map<String, ?> model) {
        JsonObject view = JsonParser.parseString(json).getAsJsonObject();
        StringBuilder html = new StringBuilder();
        if (!view.has("doctype") || view.get("doctype").getAsBoolean()) html.append("<!doctype html>");
        Deque<Map<String, ?>> scopes = new ArrayDeque<>();
        scopes.push(model);
        renderNode(view.getAsJsonObject("root"), scopes, html);
        return html.toString();
    }

    private void renderNode(JsonObject node, Deque<Map<String, ?>> scopes, StringBuilder html) {
        if (node.has("if") && !truthy(resolve(node.get("if").getAsString(), scopes))) return;
        if (node.has("each")) {
            Object value = resolve(node.get("each").getAsString(), scopes);
            if (value instanceof Iterable<?> values) {
                String alias = node.has("as") ? node.get("as").getAsString() : "item";
                JsonObject copy = node.deepCopy();
                copy.remove("each");
                copy.remove("as");
                for (Object item : values) {
                    scopes.push(Map.of(alias, item));
                    renderNode(copy, scopes, html);
                    scopes.pop();
                }
            }
            return;
        }

        String tag = node.get("tag").getAsString().toLowerCase();
        if (!TAGS.contains(tag)) throw new IllegalArgumentException("Unsupported tag: " + tag);
        if (tag.equals("iframe") && (!node.has("attrs") || !node.getAsJsonObject("attrs").has("sandbox")))
            throw new IllegalArgumentException("Iframe requires sandbox");
        html.append('<').append(tag);
        if (node.has("attrs")) renderAttributes(node.getAsJsonObject("attrs"), scopes, html);
        html.append('>');
        if (VOID_TAGS.contains(tag)) return;
        if (node.has("text")) html.append(escape(interpolate(node.get("text").getAsString(), scopes)));
        JsonArray children = node.getAsJsonArray("children");
        if (children != null) for (JsonElement child : children) renderNode(child.getAsJsonObject(), scopes, html);
        html.append("</").append(tag).append('>');
    }

    private void renderAttributes(JsonObject attributes, Deque<Map<String, ?>> scopes, StringBuilder html) {
        if (attributes.has("target")) {
            String target = interpolate(attributes.get("target").getAsString(), scopes);
            String rel = attributes.has("rel") ? interpolate(attributes.get("rel").getAsString(), scopes) : "";
            Set<String> relations = Set.of(rel.toLowerCase().split("\\s+"));
            if (!"_blank".equals(target) || !relations.containsAll(Set.of("noopener", "noreferrer")))
                throw new IllegalArgumentException("Unsafe link target");
        }
        for (Map.Entry<String, JsonElement> attribute : attributes.entrySet()) {
            String name = attribute.getKey().toLowerCase();
            if (!ATTRIBUTES.contains(name) || name.startsWith("on"))
                throw new IllegalArgumentException("Unsupported attribute: " + name);
            String value = interpolate(attribute.getValue().getAsString(), scopes);
            if ((name.equals("href") || name.equals("src") || name.equals("action")) && unsafeUrl(value))
                throw new IllegalArgumentException("Unsafe URL");
            if (BOOLEAN_ATTRIBUTES.contains(name) && value.equals("false")) continue;
            html.append(' ').append(name);
            if (!BOOLEAN_ATTRIBUTES.contains(name) || !value.equals("true"))
                html.append("=\"").append(escape(value)).append('"');
        }
    }

    private String interpolate(String template, Deque<Map<String, ?>> scopes) {
        Matcher matcher = VALUE.matcher(template);
        StringBuilder result = new StringBuilder();
        while (matcher.find()) {
            Object value = resolve(matcher.group(1), scopes);
            matcher.appendReplacement(result, Matcher.quoteReplacement(value == null ? "" : String.valueOf(value)));
        }
        matcher.appendTail(result);
        return result.toString();
    }

    private Object resolve(String path, Deque<Map<String, ?>> scopes) {
        String[] names = path.split("\\.");
        Object value = null;
        for (Map<String, ?> scope : scopes) {
            if (scope.containsKey(names[0])) {
                value = scope.get(names[0]);
                break;
            }
        }
        for (int i = 1; i < names.length && value != null; i++) {
            if (value instanceof Map<?, ?> map) value = map.get(names[i]);
            else throw new IllegalArgumentException("View model path is not a map: " + path);
        }
        return value;
    }

    private static boolean truthy(Object value) {
        return value instanceof Boolean flag ? flag : value != null && !String.valueOf(value).isBlank();
    }

    private static boolean unsafeUrl(String value) {
        String normalized = value.stripLeading().toLowerCase();
        return normalized.startsWith("javascript:") || normalized.startsWith("data:");
    }

    private static String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
}
