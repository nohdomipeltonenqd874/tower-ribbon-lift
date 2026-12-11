package com.Notpefo1.Quqgen.data.local

import android.content.Context
import com.Notpefo1.Quqgen.data.sample.SampleData
import com.Notpefo1.Quqgen.domain.model.PlayerProgress

class ProgressPreferences(context: Context) {

    private val preferences = context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    fun read(): PlayerProgress {
        val defaults = SampleData.freshProgress
        return PlayerProgress(
            towersFinished = preferences.getInt(KEY_TOWERS, defaults.towersFinished),
            bestCalmStreak = preferences.getInt(KEY_STREAK, defaults.bestCalmStreak),
            tallestTower = preferences.getInt(KEY_TALLEST, defaults.tallestTower),
            nextTowerFloors = preferences.getInt(KEY_NEXT_FLOORS, defaults.nextTowerFloors)
        )
    }

    fun write(value: PlayerProgress) {
        preferences.edit()
            .putInt(KEY_TOWERS, value.towersFinished)
            .putInt(KEY_STREAK, value.bestCalmStreak)
            .putInt(KEY_TALLEST, value.tallestTower)
            .putInt(KEY_NEXT_FLOORS, value.nextTowerFloors)
            .apply()
    }

    private companion object {
        const val FILE_NAME = "tower_ribbon_progress"
        const val KEY_TOWERS = "towers_finished"
        const val KEY_STREAK = "best_calm_streak"
        const val KEY_TALLEST = "tallest_tower"
        const val KEY_NEXT_FLOORS = "next_tower_floors"
    }
}
