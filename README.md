# Aura

A lightweight client-side aura mod for Minecraft Java 1.21.11 (Fabric).

## Features

- Personal particle aura around the local player.
- Aura is hidden in first-person and shown in both third-person camera views.
- In-game control screen with enable/disable, seven color presets, and five intensity levels.
- Settings persist in `config/aura.properties`.
- Configurable menu key: default **O**, change it in **Options → Controls → Key Binds → Aura**.
- Arabic and English keybind labels.

## Build

Requires Java 21 and a Gradle version supported by Fabric Loom.

```sh
gradle build
```

The mod jar is produced in `build/libs/`. GitHub Actions builds the project on every push to `main` and uploads the jar as the `aura-fabric-1.21.11` artifact when the workflow succeeds.

## Use

Install Fabric Loader and Fabric API for Minecraft 1.21.11, place the built Aura jar in the `mods` folder, then launch the game. Press **O** to open the Aura menu. The key can be rebound in Controls.

## Author

By yzdmr222l
