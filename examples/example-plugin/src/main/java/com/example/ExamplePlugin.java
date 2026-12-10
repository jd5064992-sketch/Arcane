package com.example;

import com.arcane.api.ArcanePlugin;

public class ExamplePlugin extends ArcanePlugin {

    @Override
    public void onEnable() {
        getLogger().info("ExamplePlugin has been enabled!");
        // Register commands, listeners, content here
    }

    @Override
    public void onDisable() {
        getLogger().info("ExamplePlugin has been disabled.");
    }

    // Temporary helper until full API is wired
    private void getLogger() {
        // In real implementation this would return a proper logger
        System.out.println("[" + getDescription().getName() + "] ");
    }
}
