# ZeroDay 1.8.9 (Minecraft 1.8.9 + OptiFine + ViaMCP + Baritone)

Portable Java 8 Gradle source project (`2,975` `.java` source files covering all client modules, commands, events, settings, UI/ClickGUI/AltManager, ViaMCP, entrypoints, and clean MCP 1.8.9 + OptiFine HD U M6-pre2 `net.minecraft` / `net.optifine` sources with ZeroDay & Baritone hooks ported cleanly).

## Requirements
- Any JDK 17+ to run Gradle (Java 8 toolchain & all Minecraft/Maven/Native libraries are downloaded automatically on first Gradle sync/run).
- For JavaFX in-game Browser support at runtime, use a Full Java 8 distribution containing `jfxrt.jar` (e.g., BellSoft Liberica Full JDK 8 or Azul Zulu FX 8).

## Usage

### IntelliJ IDEA
1. Open the `zeroday-1.8.9` folder in IntelliJ IDEA (**File -> Open...**).
2. Wait for Gradle sync to finish automatically.
3. Run `application -> runClient` to launch, or `build -> clientJar` to build `build/libs/zeroday-1.8.9-runtime.jar` (drop-in replacement for `.minecraft/versions/Zeroday/Zeroday.jar`).

### Command Line
```powershell
# Build standalone client JAR (build/libs/zeroday-1.8.9-runtime.jar)
.\gradlew.bat clientJar

# Launch client
.\gradlew.bat runClient
```
