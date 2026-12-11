package com.Notpefo1.Quqgen.data.local

import android.content.Context
import com.Notpefo1.Quqgen.data.sample.SampleData
import com.Notpefo1.Quqgen.domain.model.GameSettings

class SettingsPreferences(context: Context) {

    private val preferences = context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    fun read(): GameSettings {
        val defaults = SampleData.defaultSettings
        return GameSettings(
            bigHandles = preferences.getBoolean(KEY_BIG_HANDLES, defaults.bigHandles),
            calmMotion = preferences.getBoolean(KEY_CALM_MOTION, defaults.calmMotion),
            startingFloors = preferences.getInt(KEY_START_FLOORS, defaults.startingFloors)
        )
    }

    fun write(value: GameSettings) {
        preferences.edit()
            .putBoolean(KEY_BIG_HANDLES, value.bigHandles)
            .putBoolean(KEY_CALM_MOTION, value.calmMotion)
            .putInt(KEY_START_FLOORS, value.startingFloors)
            .apply()
    }

    private companion object {
        const val FILE_NAME = "tower_ribbon_settings"
        const val KEY_BIG_HANDLES = "big_handles"
        const val KEY_CALM_MOTION = "calm_motion"
        const val KEY_START_FLOORS = "starting_floors"
    }
}
