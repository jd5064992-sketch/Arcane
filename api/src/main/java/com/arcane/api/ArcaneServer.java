package com.arcane.api;

/**
 * Main entry point for plugins to interact with the server.
 * Obtained via Arcane.getServer() or injected.
 */
public interface ArcaneServer {

    PluginManager getPluginManager();

    // Future: WorldManager, EntityManager, ItemRegistry, etc.
    // These will be added as the UAL expands.

    String getVersion();

    boolean hasCapability(String capability);
}
