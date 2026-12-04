# FAKEITZZ UTILS

A client-side Fabric utility mod project for **Minecraft Java 1.21.5**.

## Included in this starter build

- Click GUI opened with Right Shift
- Toggleable module registry and saved enabled-state configuration
- Zoom key (C)
- Coordinates HUD
- Keystrokes HUD
- FPS and ping HUD
- CPS counter (GUI mouse clicks in this starter implementation)
- Armor status HUD
- Toggle sprint / sneak
- Fullbright toggle
- Freecam and Shulker Box Tooltip module entries and extension points

## Important implementation status

This is the first source-project milestone, not a verified finished release JAR. The Freecam camera controller and Shulker Box Tooltip inventory-preview renderer are registered as planned modules but are **not implemented yet**. CPS currently counts clicks delivered to GUI screens; a world-click mixin is still needed for accurate in-game CPS. Test and finish these modules before distributing the mod.

## Requirements

- Minecraft Java Edition 1.21.5
- Fabric Loader 0.16.10 or newer compatible 1.21.5 loader
- Fabric API 0.121.0+1.21.5
- Java 21 JDK
- Gradle 8.12+ (Loom 1.10 requires Gradle 8.12)

## Build

Open this folder in IntelliJ IDEA as a Gradle project, allow Gradle to sync, then run:

```bash
gradle build
```

The remapped mod JAR should appear in `build/libs/`.

To launch a development client:

```bash
gradle runClient
```

If Gradle cannot resolve dependencies, check internet access and refresh dependencies:

```bash
gradle build --refresh-dependencies
```

## Controls

| Key | Action |
|---|---|
| Right Shift | Open / close Click GUI |
| C | Hold to zoom |
| F6 | Toggle Freecam module (placeholder in this milestone) |
| F7 | Toggle Fullbright |
| F8 | Toggle Toggle Sprint |
| F9 | Toggle Toggle Sneak |

Other modules can be enabled in the Click GUI.

## Configuration

The mod saves enabled modules in `.minecraft/config/fakeitzz-utils.properties`.

## Project layout

- `src/main/java` – mod entry point and metadata
- `src/client/java` – client modules, GUI, and HUD
- `src/main/resources` – Fabric metadata and assets

## Notes

This project is client-side utility software. Use it only where permitted by the server rules. Freecam and other client-side advantages may be prohibited on multiplayer servers.
