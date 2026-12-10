# Building Arcane

## Requirements

- **Java 17 or newer** (Java 25 is fully supported)
- Git

## Recommended Way (Gradle Wrapper)

1. Clone the repository:
   ```bash
   git clone https://github.com/jd5064992-sketch/Arcane.git
   cd Arcane
   ```

2. Generate / update the Gradle wrapper (only needed once if `gradlew` is missing):
   ```bash
   gradle wrapper --gradle-version 9.9.4
   ```

3. Build:
   ```bash
   ./gradlew build          # Linux / macOS
   gradlew.bat build        # Windows
   ```

4. Run the server:
   ```bash
   java -jar server/build/libs/arcane-server-1.0.0-SNAPSHOT.jar
   ```

## If you get Java version errors

This project now uses **Gradle 9.9.4**, which supports Java 25.

Make sure you are using the wrapper (`./gradlew`) and not an old system-installed Gradle 8.x.

## Output

After a successful build the JAR is located at:

```
server/build/libs/arcane-server-1.0.0-SNAPSHOT.jar
```
