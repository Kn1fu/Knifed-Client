# Knifed Client

> A fast, clean, and fully customizable client with a modern UI, profiles, and a module system.

<!-- Replace the badges' paths/names with your real ones -->
![version](https://img.shields.io/badge/version-0.1.0-1ea16d) ![license](https://img.shields.io/badge/license-MIT-2f7559) ![status](https://img.shields.io/badge/status-active-225e46)

![Knifed Client preview](docs/screenshots/main.png)
<!-- GIF: docs/screenshots/demo.gif -->

## Features

- **Redesigned UI**: sidebar navigation, card-based module grid, and a detail panel for quick tweaks
- **Module system**: toggle, search, and categorize modules in one place
- **Profiles**: save and swap full configurations in one click
- **Command palette**: press `Ctrl + K` to jump anywhere or toggle anything
- **Keybind manager**: bind any module or profile to a key
- **Theme engine**: ships with the Knife Green theme, with custom accent colors
- **Import / export**: share configs as a single JSON file
- **Lightweight**: low overhead and fast startup

## Install

### Requirements
- A supported runtime (fill in: e.g. Java 17+ / Node 18+ / .NET 8)
- Git

### From a release
1. Download the latest build from the [Releases](../../releases) page.
2. Place it in your target folder (fill in).
3. Launch it.

### From source
```bash
git clone https://github.com/Kn1fu/Knifed-Client.git
cd Knifed-Client
# build command (fill in), e.g.
# ./gradlew build   |   npm install && npm run build
```

## Quick start

1. Launch the client.
2. Open the **Modules** tab and toggle what you need.
3. Click a module to adjust its settings in the side panel.
4. Save everything as a **Profile** so you can switch setups later.

## Usage

| Action | How |
|---|---|
| Open the menu | `Right Shift` (configurable) |
| Command palette | `Ctrl + K` |
| Toggle a module | Click its card, or use its keybind |
| Switch profile | Profiles tab, or `/profile <name>` |
| Export config | Settings → Export |

```text
/profile load pvp
/bind <module> <key>
/theme set knife-green
```

## Configuration

Config lives in `config/knifed/` (adjust to your real path):

```json
{
  "theme": "knife-green",
  "accent": "#1ea16d",
  "menuKey": "RIGHT_SHIFT",
  "activeProfile": "default",
  "ui": { "compact": false, "animations": true }
}
```

## Theme palette

| Role | Color |
|---|---|
| Accent | `#1ea16d` |
| Primary | `#2f7559` |
| Deep | `#225e46` |
| Surface | `#121614` |
| Highlight | `#cfa887` |

## Contributing

1. Fork the repo and create a branch: `git checkout -b feature/my-change`
2. Make your change and add tests where it makes sense
3. Follow the existing code style
4. Open a pull request describing what and why

Bug reports and feature ideas are welcome in [Issues](../../issues).

## License

Released under the MIT License. See [LICENSE](LICENSE). (Change this if you use a different license.)
