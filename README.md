# ALEX Launcher

An independent Android launcher for Minecraft: Java Edition, designed for phones, tablets, touch controls, and external keyboard/mouse.

## Priorities
1. Stable frame pacing and sustained performance.
2. A default Minecraft FPS cap of **60 FPS** for every device profile, including Low-End and Device profiles.
3. Compatibility-first Java runtime and graphics integration.
4. Original launcher UI, separate from the game runtime.

> A 60 FPS cap is the default target, not a promise that every device or Minecraft configuration can sustain 60 FPS. Actual FPS depends on the device, game version, mods, render distance, shaders, world, and thermal conditions.

## Architecture
- `app/`: Android application and UI
- `launcher-core/`: profiles, game options, launch lifecycle
- `runtime/`: Java/LWJGL/native runtime integration (planned)
- `graphics/`: renderer compatibility and diagnostics (planned)
- `performance/`: frame target, telemetry, thermal monitoring
- `input/`: touch, keyboard, mouse and controller support

## Current milestone
**Milestone 0:** Android project skeleton, performance defaults, and architecture documentation.

The Minecraft runtime is not integrated yet. Runtime selection and licensing/attribution review must happen before shipping it.
