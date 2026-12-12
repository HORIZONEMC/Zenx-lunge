# ZenX Dash (Fabric 1.21.11)

A small, client-side, non-combat movement dash mod.

## Features
- Press **V** by default to dash in the direction you are looking.
- Rebind the key in **Options → Controls → Key Binds → ZenX Dash**.
- Config file: `.minecraft/config/zenx-dash.json`
- Default cooldown: **500 ms (0.5 seconds)**.
- Editable strength and vertical boost in the JSON config.
- No hotbar slot or item is changed.

## Build
Requires JDK 21 and internet access for Gradle dependencies.

1. Extract this project.
2. Open the project folder in Android Studio/IntelliJ, or run `gradle build` where Gradle is installed.
3. The mod JAR is created in `build/libs/`.

This source is a starter project. Fabric/Minecraft API names can change between mappings/builds; if Gradle reports an API mismatch, update the relevant Fabric versions in `gradle.properties`.

## Config example
```json
{
  "strength": 1.5,
  "verticalBoost": 0.12,
  "cooldownMs": 500
}
```

## Touchscreen note
The keybind is registered through Minecraft's normal keybinding system. Whether a mobile launcher exposes it as an on-screen touch button depends on that launcher's keybind overlay support.
