package com.example;

import com.arcane.api.ArcanePlugin;

/**
 * Simple example plugin for Arcane.
 * This will become fully functional once the real plugin loader is implemented.
 */
public class ExamplePlugin extends ArcanePlugin {

    @Override
    public void onEnable() {
        System.out.println("[" + getDescription().getName() + "] ExamplePlugin has been enabled!");
        // Future: register commands, listeners, custom content here
    }

    @Override
    public void onDisable() {
        System.out.println("[" + getDescription().getName() + "] ExamplePlugin has been disabled.");
    }
}
