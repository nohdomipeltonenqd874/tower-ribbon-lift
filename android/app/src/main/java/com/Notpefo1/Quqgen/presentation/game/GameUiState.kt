package com.Notpefo1.Quqgen.presentation.game

import com.Notpefo1.Quqgen.core.config.GameConfig
import com.Notpefo1.Quqgen.domain.model.RoundOutcome
import com.Notpefo1.Quqgen.domain.model.Symbol
import com.Notpefo1.Quqgen.domain.model.TowerFloor

enum class GamePhase {
    IDLE,
    LIFTING,
    TANGLING,
    CELEBRATING,
    FINISHED
}

enum class SlotState {
    GHOST,
    TARGET,
    FILLED
}

data class GameUiState(
    val roundId: Int = 0,
    val floors: List<TowerFloor> = emptyList(),
    val totalFloors: Int = GameConfig.MIN_TOWER_FLOORS,
    val targetIndex: Int = 0,
    val rackOrder: List<Symbol> = listOf(Symbol.STAR, Symbol.HEART, Symbol.LEAF, Symbol.MOON),
    val phase: GamePhase = GamePhase.IDLE,
    val liftingSymbol: Symbol? = null,
    val liftToken: Int = 0,
    val wobbleSymbol: Symbol? = null,
    val shakeToken: Int = 0,
    val glowSymbol: Symbol? = null,
    val noSparkleToken: Int = 0,
    val tangles: Int = 0,
    val sparkles: Int = GameConfig.SPARKLE_START,
    val calmStreak: Int = 0,
    val sparkleProgress: Int = 0,
    val floorsFilled: Int = 0,
    val paused: Boolean = false,
    val bigHandles: Boolean = false,
    val calmMotion: Boolean = false,
    val seed: Long = 0L
) {
    val handlesEnabled: Boolean
        get() = phase == GamePhase.IDLE && !paused

    val targetSymbol: Symbol?
        get() = floors.getOrNull(targetIndex)?.symbol

    val currentFloorNumber: Int
        get() = (floorsFilled + 1).coerceAtMost(totalFloors.coerceAtLeast(1))

    fun slotState(index: Int): SlotState = when {
        floors.getOrNull(index)?.filled == true -> SlotState.FILLED
        index == targetIndex && phase != GamePhase.FINISHED -> SlotState.TARGET
        else -> SlotState.GHOST
    }
}

data class RoundFinished(
    val outcome: RoundOutcome,
    val floorsFilled: Int,
    val totalFloors: Int,
    val calmStreak: Int,
    val sparkles: Int
)
