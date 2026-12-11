# Knifed Client — Minecraft 26.4 starter

A Fabric client-mod foundation for Knifed, using an emerald/forest/earth palette inspired by the owner's Minecraft skin.

## Verified target toolchain (10 Dec 2026)
- Minecraft Java Edition 26.4
- Java 25+
- Fabric Loader 0.20.1
- Fabric Loom 1.19-SNAPSHOT
- Gradle 9.8
- Fabric API 0.169.3+26.4

Minecraft 26.1+ ships unobfuscated code, so this project uses Mojang's names and does not configure Yarn mappings.

## Build
1. Install JDK 25 and Gradle 9.8.
2. From this folder, run `gradle wrapper --gradle-version 9.8`.
3. Run `gradlew.bat build` on Windows (or `./gradlew build` on macOS/Linux).
4. The mod JAR will be in `build/libs/`.

## Current implementation
- Fabric client entrypoint
- Centralized Knifed skin-inspired color palette
- Mod metadata for Minecraft 26.4

## Next milestones
1. Register a Right Shift key mapping and open a custom ClickGUI.
2. Add module registry, settings, and persistence.
3. Add HUD elements and visual modules.
4. Build a separate Windows launcher after defining its supported launch flow.

The launcher is intentionally separate from the mod. No proprietary loader source, process injection, or undocumented loader interface is included.
