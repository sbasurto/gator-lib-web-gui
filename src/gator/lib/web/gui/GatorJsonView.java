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
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Renders a small, safe HTML view declared as JSON. */
public final class GatorJsonView {
    private static final Pattern VALUE = Pattern.compile("\\$\\{([A-Za-z0-9_.-]+)}");
    private static final Set<String> TAGS = Set.of(
            "html", "head", "body", "title", "meta", "link", "script", "header", "main", "nav",
            "section", "div", "span", "strong", "small", "p", "h1", "h2", "a", "img", "form", "label",
            "details", "summary", "dialog", "aside", "footer", "article", "h3", "h4", "ul", "li",
            "input", "button", "textarea", "select", "option", "time", "dl", "dt", "dd", "pre", "iframe",
            "table", "thead", "tbody", "tr", "th", "td", "progress");
    private static final Pattern ATTRIBUTE_NAME = Pattern.compile("[^\\x00-\\x20\\x7f\"'<>/=]+");
    private static final Set<String> URL_ATTRIBUTES = Set.of(
            "href", "src", "action", "formaction", "poster", "background", "cite", "longdesc", "xlink:href");
    private static final Set<String> URL_LIST_ATTRIBUTES = Set.of("srcset", "imagesrcset", "ping");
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
        JsonObject attributes = new JsonObject();
        if (node.has("attrs")) for (Map.Entry<String, JsonElement> attribute : node.getAsJsonObject("attrs").entrySet()) {
            String name = attribute.getKey().toLowerCase(Locale.ROOT);
            if (!ATTRIBUTE_NAME.matcher(name).matches() || name.startsWith("on") || name.equals("style"))
                throw new IllegalArgumentException("Unsafe attribute: " + name);
            if (attributes.has(name)) throw new IllegalArgumentException("Duplicate attribute: " + name);
            attributes.add(name, attribute.getValue());
        }
        if (attributes.has("srcdoc") && !tag.equals("iframe"))
            throw new IllegalArgumentException("Srcdoc requires an isolated iframe");
        if (tag.equals("iframe")) {
            if (!attributes.has("sandbox")) throw new IllegalArgumentException("Iframe requires sandbox");
            String sandbox = interpolate(attributes.get("sandbox").getAsString(), scopes).toLowerCase(Locale.ROOT);
            for (String permission : sandbox.split("\\s+"))
                if (permission.equals("allow-scripts") || permission.equals("allow-same-origin"))
                    throw new IllegalArgumentException("Iframe must isolate scripts and origin");
        }
        html.append('<').append(tag);
        renderAttributes(attributes, scopes, html);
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
            String name = attribute.getKey();
            String value = interpolate(attribute.getValue().getAsString(), scopes);
            if (URL_ATTRIBUTES.contains(name) && unsafeUrl(value))
                throw new IllegalArgumentException("Unsafe URL");
            if (URL_LIST_ATTRIBUTES.contains(name))
                for (String url : value.replace("\t", "").replace("\r", "").replace("\n", "").split("[ ,]+"))
                    if (unsafeUrl(url)) throw new IllegalArgumentException("Unsafe URL");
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
        String normalized = value.replace("\t", "").replace("\r", "").replace("\n", "")
                .replaceAll("^[\\x00-\\x20]+", "").toLowerCase(Locale.ROOT);
        return normalized.startsWith("javascript:") || normalized.startsWith("vbscript:") || normalized.startsWith("data:");
    }

    private static String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
}
