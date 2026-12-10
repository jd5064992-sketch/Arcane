package com.arcane.api;

/**
 * Static access point for the Arcane server instance.
 * Similar in spirit to Bukkit.getServer().
 */
public final class Arcane {

    private static ArcaneServer server;

    private Arcane() {}

    public static void setServer(ArcaneServer server) {
        if (Arcane.server != null) {
            throw new UnsupportedOperationException("Server instance already set");
        }
        Arcane.server = server;
    }

    public static ArcaneServer getServer() {
        return server;
    }
}
