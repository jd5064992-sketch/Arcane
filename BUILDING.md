# Building Arcane

## Quick Build (if you already have Gradle)

```bash
gradle build
```

The server JAR will be at:
`server/build/libs/arcane-server-1.0.0-SNAPSHOT.jar`

## Recommended: Generate the Gradle Wrapper

If you don't have the `gradlew` scripts yet, run this once (requires Gradle installed):

```bash
gradle wrapper --gradle-version 8.10.2
```

Then you can use:

```bash
./gradlew build          # Linux / macOS
gradlew.bat build        # Windows
```

## Run the Server

```bash
java -jar server/build/libs/arcane-server-1.0.0-SNAPSHOT.jar
```

You will see the Arcane banner and startup logs.  
This is a **skeleton** server — it does not accept Minecraft clients.

## Requirements

- Java 17+
- Gradle 8.x (or use the wrapper once generated)
