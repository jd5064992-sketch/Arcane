# Arcane

**Create Once, Play Forever.**

Arcane is a modern Minecraft server platform designed as a high-performance alternative to Paper, Spigot, and Bukkit. It focuses on **visual, no-code plugin creation** and **true long-term universal plugin compatibility**.

Plugins are standard `.jar` files that continue to work across major Arcane versions through a stable abstraction layer.

> **Status**: Early architecture & API design stage. This repository contains the foundational structure, Universal Abstraction Layer (UAL) interfaces, plugin system skeleton, and documentation for the full vision.

## Core Vision

- **Universal Plugin System**: A plugin built for Arcane 1.0 works on Arcane 2.0, 3.0, and beyond without recompilation (unless using newer optional features).
- **Visual Plugin Creator (Arcane Studio)**: Drag-and-drop interface inspired by MCreator and Unreal Engine Blueprints. Create items, mobs, blocks, GUIs, commands, abilities, bosses, dimensions, structures, recipes, and quests with a node-based procedure editor. No Java required.
- **Resource Pack-Free Philosophy**: Advanced server-side systems display custom content whenever possible.
- **Clean Developer API**: Stable, version-independent Java API for experts.

## Slogan
**Arcane - Create Once, Play Forever.**

## Repository Structure

```
Arcane/
├── api/                    # Stable public API (arcane-api)
├── server/                 # Core server implementation
├── ual/                    # Universal Abstraction Layer
├── adapters/               # Version-specific adapters
├── plugin-loader/          # Plugin loading & lifecycle
├── content/                # Custom content systems
├── studio/                 # Arcane Studio (visual editor) - planned
├── examples/               # Example plugins
├── docs/                   # Architecture & design docs
└── gradle/ or build files
```

## Quick Start (Developers)

This is currently a design + skeleton repository. Full runnable server is under active design.

1. Clone the repo
2. Explore `api/` for the stable interfaces
3. See `docs/` for full architecture
4. Check `examples/` for sample plugin structure

## Key Features (Planned / In Design)

### Universal Compatibility
Plugins interact only with the Universal Abstraction Layer. Version adapters translate to actual Minecraft internals.

### Visual Creation
Arcane Studio will allow complete plugin creation without writing code.

### Server Features
- Multi-world support
- Permissions system
- Economy API
- Placeholder API
- Database support
- Discord integration
- Automatic backups
- Performance profiler

## Roadmap Summary

- **1.0**: Core server + UAL + basic Studio + Java API
- **2.0**: Advanced visual tools, behaviour trees, marketplace beta
- **3.0**: Dimensions, stronger resource-pack-free tech, AI assistant
- **4.0–5.0**: Mature platform & ecosystem

See [docs/ROADMAP.md](docs/ROADMAP.md) for details.

## Contributing

We welcome contributions to the design, API, documentation, and eventually implementation. Please open issues for discussion.

## License

MIT License – see [LICENSE](LICENSE).

---

*Arcane is an independent project and is not affiliated with Mojang or Microsoft.*
