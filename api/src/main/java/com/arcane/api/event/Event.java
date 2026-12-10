package com.arcane.api.event;

/**
 * Base marker for all Arcane events (version-agnostic).
 */
public interface Event {

    boolean isCancelled();

    void setCancelled(boolean cancelled);
}
