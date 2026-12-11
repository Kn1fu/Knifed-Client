# Knifed Client

> A lightweight Fabric client for Minecraft 26.4 with a clean green UI.

![Minecraft](https://img.shields.io/badge/minecraft-26.4-1ea16d) ![Loader](https://img.shields.io/badge/fabric--loader-0.20.1-2f7559) ![Java](https://img.shields.io/badge/java-25-225e46) ![Version](https://img.shields.io/badge/version-0.1.0-1ea16d)

<!-- Put a real screenshot in /Images and update this path -->
![Knifed Client preview](Images/preview.png)

## Features

<!-- Keep only what the client really does. Suggested format: -->
- **Modules**: toggle features from an in-game menu
- **Keybinds**: bind modules to keys
- **Themed UI**: green palette (`#1ea16d`, `#2f7559`, `#225e46`)
- **Fabric-native**: built on Fabric Loader and Fabric API, no extra launchers

## Requirements

| Requirement | Version |
|---|---|
| Minecraft | 26.4 |
| Fabric Loader | 0.20.1 or newer |
| Fabric API | 0.169.3+26.4 |
| Java | 25 |

## Install

1. Install [Fabric Loader](https://fabricmc.net/use/) for Minecraft 26.4.
2. Download [Fabric API](https://modrinth.com/mod/fabric-api) and put it in your `mods` folder.
3. Download `knifed-client-0.1.0.jar` from [Releases](../../releases) and put it in the same `mods` folder.
4. Launch the Fabric profile.

## Build from source

```bash
git clone https://github.com/Kn1fu/Knifed-Client.git
cd Knifed-Client
./gradlew build          # Windows: gradlew.bat build
```

The jar is written to `build/libs/`. Use the file **without** the `-sources` suffix.

Run a dev client:

```bash
./gradlew runClient
```

## Quick start

1. Join a world or server.
2. Open the client menu (key: see in-game controls).
3. Toggle a module and adjust its settings.
4. Bind it to a key if you want a shortcut.

## Project layout

```text
src/main/        client source and resources
Images/          screenshots and assets
build.gradle     Fabric Loom build
gradle.properties  versions (Minecraft, loader, Fabric API)
```

To target another Minecraft version, change `minecraft_version`, `loader_version` and `fabric_api_version` in `gradle.properties`.

## Contributing

1. Fork the repo and create a branch: `git checkout -b feature/my-change`
2. Make your change and run `./gradlew build`
3. Open a pull request describing what changed and why

Bug reports and ideas go in [Issues](../../issues).

## License

See [LICENSE](LICENSE).
