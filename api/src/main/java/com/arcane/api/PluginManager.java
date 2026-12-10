package com.arcane.api;

import java.util.Collection;

public interface PluginManager {

    Collection<ArcanePlugin> getPlugins();

    ArcanePlugin getPlugin(String name);

    boolean isPluginEnabled(String name);
}
