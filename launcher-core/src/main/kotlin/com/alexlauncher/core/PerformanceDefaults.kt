package com.alexlauncher.core

/**
 * Launcher-side defaults. These values are applied to generated Minecraft
 * profiles/options; they cannot guarantee the device will render at 60 FPS.
 */
object PerformanceDefaults {
    const val DEFAULT_FPS_CAP: Int = 60

    enum class DeviceProfile {
        LOW_END,
        BALANCED,
        PERFORMANCE
    }

    fun defaultFpsCap(@Suppress("UNUSED_PARAMETER") profile: DeviceProfile): Int =
        DEFAULT_FPS_CAP
}
