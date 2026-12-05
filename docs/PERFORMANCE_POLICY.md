# Performance policy

## Default target
- Every new profile starts with a 60 FPS cap.
- Low-End, Balanced, and Performance profiles all retain the 60 FPS default.
- Users can manually select another cap later.
- VSync/display refresh synchronization is preferred where the runtime/renderer supports it.

## Important distinction
A cap of 60 FPS limits the game's target; it does not force 60 FPS. Low-end hardware may render below 60 depending on CPU/GPU load, resolution, mods, shaders, world complexity, and thermal throttling.

## Stability strategy
1. Measure frame times and 1% lows, not only average FPS.
2. Monitor Android thermal status and reduce workload when needed.
3. Keep background launcher work off the game/render critical path.
4. Avoid aggressive memory settings that cause garbage-collection spikes or Android memory pressure.
5. Validate performance with repeatable gameplay scenes and sustained sessions.

## Planned profile controls
- Render distance and simulation distance suggestions
- Resolution scale (only if supported by the chosen renderer)
- Shader preset default: Off
- VSync: On when supported
- FPS cap: 60
