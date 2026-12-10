package com.arcane.api.event;

/**
 * Central event bus for plugins.
 */
public interface EventBus {

    void register(Object listener);

    void unregister(Object listener);

    void call(Event event);
}
