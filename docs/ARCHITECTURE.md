# Arcane Architecture

## High-Level Layers

1. **Arcane Studio** (Desktop app) – Visual editor that exports `.jar` plugins.
2. **Arcane Server Core** – Network, world, entity, scheduler.
3. **Universal Abstraction Layer (UAL)** – Stable API that plugins use.
4. **Version Adapters** – Translate UAL calls to specific Minecraft versions.
5. **Plugin Loader** – Isolated classloaders, lifecycle, content registration.
6. **Content Systems** – Items, entities, blocks, GUIs, procedures runtime.

## Universal Compatibility Model

- Plugins compile only against `arcane-api`.
- They never reference NMS or version-specific classes.
- Content is registered with stable string IDs.
- Adapters map those IDs + behaviour to the current server version.
- Feature capability queries allow graceful degradation.

## Plugin Lifecycle

1. Discover `.jar` in `plugins/`
2. Read manifest (`arcane-plugin.yml` or embedded)
3. Validate API version & capabilities
4. Create isolated PluginClassLoader
5. Instantiate main class implementing `ArcanePlugin`
6. `onLoad()` → `onEnable()` → register content & events
7. On disable: cleanup registries and resources

## Design Goals

- Binary compatibility across major versions for the core API
- Visual plugins and hand-written plugins use the same runtime
- Resource-pack-free presentation preferred
- High performance (async-first where possible)
