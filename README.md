# TilesOnTiles — Android TV launcher

<img width="512" height="512" alt="TilesOnTiles_512" src="https://github.com/user-attachments/assets/644953e3-7add-4ce2-9a56-37e1191dc879" />

**TilesOnTiles** is a customizable launcher for Android TV and set-top boxes, designed for remote-control navigation and a 4×4 home-screen grid.

<img width="1280" height="720" alt="eltex_screen" src="https://github.com/user-attachments/assets/37d26d80-8d71-40a5-a187-539feaec72e1" />

## Features

- 4×4 tile layout with adjustable spacing (8, 18 or 32 px), app shortcuts and explicitly empty “air” slots.
- Tile editing with directional movement, resizing and removal; add apps from launcher activities.
- Photo tiles with heart, star and flower frames, image selection and fullscreen viewing.
- Five color palettes: Orange Sunset, Deep Space, Emerald Forest, Ruby Neon and Graphite.
- On-screen time, RAM and CPU widgets, Wi-Fi/IP status, weather and connected USB/gamepad indicators.
- Full-screen landscape interface intended for D-pad and mouse/touch input.

## Build

Requirements: Android SDK, JDK 21 and Android Gradle Plugin configured in the environment.

```sh
./gradlew assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Installation

Install the debug APK using `adb install -r app/build/outputs/apk/debug/app-debug.apk`, or transfer it to a compatible device using your preferred deployment method.

## Project

Package: `dev.eltex.tiles` · Minimum Android: API 21 · Target Android: API 28
Fully Vibecoded And it wouldn't run on anything except the Eltex NV 711 WAC!!!
