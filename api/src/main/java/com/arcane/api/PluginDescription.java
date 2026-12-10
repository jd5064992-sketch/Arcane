package com.arcane.api;

import java.util.List;
import java.util.Map;

/**
 * Metadata describing an Arcane plugin.
 */
public class PluginDescription {

    private final String name;
    private final String version;
    private final String main;
    private final String apiVersion;
    private final List<String> authors;
    private final String description;
    private final Map<String, Object> extra;

    public PluginDescription(String name, String version, String main, String apiVersion,
                             List<String> authors, String description, Map<String, Object> extra) {
        this.name = name;
        this.version = version;
        this.main = main;
        this.apiVersion = apiVersion;
        this.authors = authors;
        this.description = description;
        this.extra = extra;
    }

    public String getName() { return name; }
    public String getVersion() { return version; }
    public String getMain() { return main; }
    public String getApiVersion() { return apiVersion; }
    public List<String> getAuthors() { return authors; }
    public String getDescription() { return description; }
    public Map<String, Object> getExtra() { return extra; }
}
