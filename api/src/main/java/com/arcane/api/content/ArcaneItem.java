package com.arcane.api.content;

/**
 * Represents a custom item registered through the Universal Abstraction Layer.
 * Plugins create and register these; adapters handle version-specific rendering.
 */
public interface ArcaneItem {

    String getId();          // e.g. "myplugin:magic_sword"
    String getDisplayName();
    // Future: material base, lore, abilities, durability, etc.
}
