package com.rickandmortyapi.e2e.base

import androidx.test.platform.app.InstrumentationRegistry

class SystemAnimationsDisabler {

    fun disable() {
        setAnimations(enabled = false)
    }

    fun enable() {
        setAnimations(enabled = true)
    }

    private fun setAnimations(enabled: Boolean) {
        val value = if (enabled) "1" else "0"
        val uiAutomation = InstrumentationRegistry.getInstrumentation().uiAutomation

        runCatching {
            uiAutomation.executeShellCommand("settings put global window_animation_scale $value").close()
            uiAutomation.executeShellCommand("settings put global transition_animation_scale $value").close()
            uiAutomation.executeShellCommand("settings put global animator_duration_scale $value").close()
        }
    }
}
