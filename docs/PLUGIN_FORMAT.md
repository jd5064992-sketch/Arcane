# Arcane Plugin Format

## Manifest (`arcane-plugin.yml`)

```yaml
name: MyAwesomePlugin
version: 1.0.0
main: com.example.MyPlugin
api-version: "1.0"
authors: ["YourName"]
description: What this plugin does

# Optional
depend: []
softdepend: []
loadbefore: []

# Declared content (helps the loader and Studio)
content:
  items: []
  entities: []
  blocks: []
```

## JAR Layout

- `arcane-plugin.yml` (or embedded in META-INF)
- Compiled classes
- Any resources (textures used by server-side renderer, procedure graphs, etc.)
- Optional: visual procedure definitions (JSON/YAML graphs)

Visually created plugins from Arcane Studio will generate both the Java entry point (or a pure procedure runtime) and the content definitions automatically.
