# Arcane

**Create Once, Play Forever.**

Arcane is a modern Minecraft server platform designed as a high-performance alternative to Paper, Spigot, and Bukkit. It focuses on **visual, no-code plugin creation** and **true long-term universal plugin compatibility**.

> **Current Status**: Foundation / Skeleton  
> This repository now builds a real `arcane-server.jar`. The JAR starts and runs, but it is **not** a full Minecraft server yet (no protocol, no worlds, no clients). It demonstrates the project structure, API, and build system.

## Slogan
**Arcane - Create Once, Play Forever.**

## Building the Server JAR

### Requirements
- Java 17 or newer
- Git

### Build Steps

```bash
git clone https://github.com/jd5064992-sketch/Arcane.git
cd Arcane

# If you have Gradle installed:
gradlew build

# Or on Windows:
gradlew.bat build
```

After a successful build you will find the server JAR at:

```
server/build/libs/arcane-server-1.0.0-SNAPSHOT.jar
```

### Running the Server

```bash
java -jar server/build/libs/arcane-server-1.0.0-SNAPSHOT.jar
```

You should see the Arcane banner and startup messages. Press `Ctrl+C` to stop.

> **Important**: This JAR does **not** accept Minecraft clients. It is a foundation for future development.

## Project Structure

```
Arcane/
├── api/                    # Stable public API (arcane-api)
├── server/                 # Server implementation + bootstrap
├── docs/                   # Architecture & design documents
├── examples/               # Example plugin
├── build.gradle.kts
└── settings.gradle.kts
```

## Core Vision

- **Universal Plugin System**: Plugins built for Arcane 1.0 continue working on future versions.
- **Visual Plugin Creator (Arcane Studio)**: Planned drag-and-drop editor (MCreator / Blueprints style).
- **Resource Pack-Free Philosophy**: Prefer server-side presentation of custom content.
- **Clean Developer API**: Stable, version-independent Java API.

## Documentation

- [Architecture](docs/ARCHITECTURE.md)
- [Roadmap](docs/ROADMAP.md)
- [Plugin Format](docs/PLUGIN_FORMAT.md)

## License

MIT License – see [LICENSE](LICENSE).

---

*Arcane is an independent project and is not affiliated with Mojang or Microsoft.*
