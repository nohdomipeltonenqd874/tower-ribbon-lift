package com.Notpefo1.Quqgen.core.navigation

import com.Notpefo1.Quqgen.domain.model.RoundOutcome

sealed interface Screen {

    data object Splash : Screen

    data object Menu : Screen

    data object Rules : Screen

    data class Game(val roundId: Int) : Screen

    data class GameOver(
        val outcome: RoundOutcome,
        val floorsFilled: Int,
        val totalFloors: Int,
        val calmStreak: Int,
        val sparkles: Int
    ) : Screen
}
