package com.arcane.api.content;

/**
 * Custom entity / mob type definition.
 */
public interface ArcaneEntityType {

    String getId();
    String getDisplayName();
    // Future: base type, attributes, AI behaviour tree reference, etc.
}
