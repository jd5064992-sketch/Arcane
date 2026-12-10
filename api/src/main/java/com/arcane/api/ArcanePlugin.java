package com.arcane.api;

/**
 * Base class for all Arcane plugins.
 * Both visually generated and hand-written plugins extend or implement this.
 */
public abstract class ArcanePlugin {

    private PluginDescription description;
    private boolean enabled;

    public final void init(PluginDescription description) {
        this.description = description;
    }

    public PluginDescription getDescription() {
        return description;
    }

    public boolean isEnabled() {
        return enabled;
    }

    /** Called when the plugin is loaded (before enable). */
    public void onLoad() {}

    /** Called when the plugin is enabled. */
    public abstract void onEnable();

    /** Called when the plugin is disabled. */
    public void onDisable() {}

    // Internal use by the loader
    public final void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
