<div align="center">

# TilesOnTiles v2.0
### Windows Phone & Material You 3 Launcher for Android TV

A colourful, remote-first Android TV launcher built around live tiles, expressive themes and customisable widgets.

[![Release](https://img.shields.io/badge/release-v2.0-7857ff)](https://github.com/VasechkaVR/TilesOnTiles/releases/tag/v2.0)
[![Platform](https://img.shields.io/badge/platform-Android%20TV-3ddc84)](https://www.android.com/tv/)
[![Language](https://img.shields.io/badge/languages-RU%20%2F%20EN-blue)](https://github.com/VasechkaVR/TilesOnTiles)

**Author: [VasechkaVR](https://github.com/VasechkaVR)** · **Official repository: [github.com/VasechkaVR/TilesOnTiles](https://github.com/VasechkaVR/TilesOnTiles)**

</div>

---

## About

TilesOnTiles combines the bold, glanceable tile layout of Windows Phone with the colour, motion and personalisation of Material You 3. Version 2.0 focuses on comfortable D-pad navigation and hands-on home-screen customisation for Android TV.

## Screenshots

| Home screen | Slide-out settings |
|:--:|:--:|
| ![TilesOnTiles home screen](docs/screenshots/home.jpg) | ![TilesOnTiles settings panel](docs/screenshots/settings.jpg) |

| Colour palettes | Focus styles |
|:--:|:--:|
| ![Palette selector](docs/screenshots/palettes.jpg) | ![Focus style selector](docs/screenshots/focus-styles.jpg) |

| Widget panel options |
|:--:|
| ![Widget panel settings](docs/screenshots/widget-panel.jpg) |

## What's new in 2.0

### Settings & navigation
- A redesigned, slide-out settings panel inspired by Material You 3 and Windows Phone.
- D-pad-friendly controls and a configurable interface language (Russian / English).
- Adjustable interface text scale.

### Tile editing
- An eight-section radial size/action menu centred on the selected tile.
- Interactive tile dragging on a 4×4 grid, with collision checks and neighbour shifting. Invalid moves are rejected; changes can be saved or cancelled.
- Configure tile width and height with TV-remote controls.

### Colour & atmosphere
- 12+ colour palettes, each with shade previews.
- Automatic contrasting text colours for readability.
- Animated Circular Reveal when changing themes.
- A softly animated, multi-point radial background glow.
- A compact local-network / LAN IP indicator; connected USB drives, mice, gamepads and other peripherals are not displayed as status badges.
- A shield icon appears beside the LAN/IP indicator only while Android reports an active VPN transport.

### Widget panel & custom widgets
- Configurable widget-panel position (left, right, top or bottom), shape and content.
- Built-in system widgets and support for custom Java/BeanShell (`.bsh`) canvas widgets.
- Read the [Widget SDK guide](WIDGET_SDK_GUIDE.md) for the script interface and examples.

> **Security:** custom Java and BeanShell widgets execute third-party code inside the launcher and may access device APIs. Only run scripts you trust. The guide describes the current interface and its limitations; it is not a security sandbox.

### Photo tiles & focus animations
- Add Heart, Star and Flower photo tiles; crop the image to the selected shape using the TV remote.
- Flower tiles rotate continuously. Heart and Star tiles receive a contour outline.
- Three focus styles: **Classic Frame**, **Wave** (animated sinusoidal outline), and **Dash-by-Dash** (animated dashed perimeter).

## Install

Download the Android TV APK from [GitHub Releases](https://github.com/VasechkaVR/TilesOnTiles/releases) and install it on your device. The launcher is designed for remote/D-pad navigation.

## Build from source

Requirements: JDK 21, Android SDK (API 35), and Gradle 8.7.

```bash
gradle assembleDebug
```

Debug APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Documentation

- [Widget SDK guide](WIDGET_SDK_GUIDE.md)
- [Releases](https://github.com/VasechkaVR/TilesOnTiles/releases)
- [Issues](https://github.com/VasechkaVR/TilesOnTiles/issues)

## Credits

Created by **[VasechkaVR](https://github.com/VasechkaVR)**.
