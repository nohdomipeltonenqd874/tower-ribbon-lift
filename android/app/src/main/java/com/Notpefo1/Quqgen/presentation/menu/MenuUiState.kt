package com.Notpefo1.Quqgen.presentation.menu

import com.Notpefo1.Quqgen.core.config.GameConfig

data class MenuUiState(
    val towersFinished: Int = 0,
    val bestCalmStreak: Int = 0,
    val tallestTower: Int = 0,
    val bigHandles: Boolean = false,
    val calmMotion: Boolean = false,
    val startingFloors: Int = GameConfig.MIN_TOWER_FLOORS,
    val settingsVisible: Boolean = false
) {
    val visibleStatCount: Int
        get() = listOf(towersFinished, bestCalmStreak, tallestTower).count { it > 0 }

    val statsReady: Boolean
        get() = visibleStatCount >= 2
}
