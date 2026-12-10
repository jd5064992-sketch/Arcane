# Arcane

**Create Once, Play Forever.**

Arcane is a modern Minecraft server platform designed as a high-performance alternative to Paper, Spigot, and Bukkit. It focuses on **visual, no-code plugin creation** and **true long-term universal plugin compatibility**.

> **Current Status**: Foundation / Skeleton  
> This repository builds a real `arcane-server.jar`. The JAR starts and runs, but it is **not** a full Minecraft server yet (no protocol, no worlds, no clients).

## Slogan
**Arcane - Create Once, Play Forever.**

## Building (Java 17 – Java 25 supported)

```bash
git clone https://github.com/jd5064992-sketch/Arcane.git
cd Arcane

# Generate wrapper if needed
gradle wrapper --gradle-version 9.9.4

# Build
./gradlew build          # Linux/macOS
gradlew.bat build        # Windows
```

The server JAR will be at:

```
server/build/libs/arcane-server-1.0.0-SNAPSHOT.jar
```

Run it with:

```bash
java -jar server/build/libs/arcane-server-1.0.0-SNAPSHOT.jar
```

See [BUILDING.md](BUILDING.md) for more details.

## Project Structure

```
Arcane/
├── api/                    # Stable public API
├── server/                 # Server implementation + bootstrap
├── docs/                   # Architecture & design documents
├── examples/               # Example plugin
├── build.gradle.kts
└── settings.gradle.kts
```

## Important Note

This is a **skeleton**. It starts and shows the Arcane banner, but does **not** accept Minecraft clients or run gameplay.

## License

MIT License – see [LICENSE](LICENSE).

---

*Arcane is an independent project and is not affiliated with Mojang or Microsoft.*
