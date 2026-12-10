package com.arcane.server;

import com.arcane.api.ArcanePlugin;
import com.arcane.api.PluginManager;

import java.util.Collection;
import java.util.Collections;

/**
 * Minimal plugin manager for the skeleton server.
 */
public class SimplePluginManager implements PluginManager {

    @Override
    public Collection<ArcanePlugin> getPlugins() {
        return Collections.emptyList();
    }

    @Override
    public ArcanePlugin getPlugin(String name) {
        return null;
    }

    @Override
    public boolean isPluginEnabled(String name) {
        return false;
    }
}
