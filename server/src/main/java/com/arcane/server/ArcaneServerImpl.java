package com.arcane.server;

import com.arcane.api.ArcaneServer;
import com.arcane.api.PluginManager;

/**
 * Basic implementation of the ArcaneServer API.
 * Will be expanded as the real server is built.
 */
public class ArcaneServerImpl implements ArcaneServer {

    private final PluginManager pluginManager = new SimplePluginManager();

    @Override
    public PluginManager getPluginManager() {
        return pluginManager;
    }

    @Override
    public String getVersion() {
        return "1.0.0-SNAPSHOT";
    }

    @Override
    public boolean hasCapability(String capability) {
        // Skeleton: no special capabilities yet
        return false;
    }
}
