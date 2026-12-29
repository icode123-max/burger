# KALI CLIENT 1.1.0

Minecraft Java 1.21.11 · Fabric · Java 21

## Features
- Right Shift opens/closes the black/crimson ClickGUI.
- 50 toggleable client-side modules across Combat, Crystal, Sword, Axe, Movement, Render, World, Base Finder, and HUD categories.
- Search field: type while the GUI is open.
- Click a module row to toggle it.
- Up/Down arrows scroll the module list.
- Module states save to `.minecraft/config/kali-client.json`.
- Basic watermark, FPS, coordinates, and enabled-module HUD overlays.

## Build on Windows
Install Java 21, then double-click `build.bat` in the project root. It uses Gradle if already installed, otherwise it downloads Gradle 9.9. The JAR is generated in `build/libs/`. An internet connection is required for the first build because Gradle and Minecraft/Fabric dependencies must be downloaded.

## Install
Copy the generated JAR into the `mods` folder of a Minecraft 1.21.11 Fabric profile.

## Notes
This project provides client-side information, visual customization, and manual waypoint/exploration notes. It does not implement automated combat, hidden-player/base scanning, server-data extraction, or server-protection bypasses.
