package com.Notpefo1.Quqgen.domain.usecase

import com.Notpefo1.Quqgen.core.config.GameConfig
import com.Notpefo1.Quqgen.domain.model.PlayerProgress
import com.Notpefo1.Quqgen.domain.model.RoundOutcome

class ApplyProgressionUseCase {

    operator fun invoke(
        current: PlayerProgress,
        outcome: RoundOutcome,
        totalFloors: Int,
        calmStreak: Int,
        startingFloors: Int
    ): PlayerProgress {
        val raised = outcome == RoundOutcome.FLAG_RAISED
        val grown = if (raised) totalFloors + 1 else totalFloors
        return PlayerProgress(
            towersFinished = if (raised) current.towersFinished + 1 else current.towersFinished,
            bestCalmStreak = maxOf(current.bestCalmStreak, calmStreak),
            tallestTower = if (raised) maxOf(current.tallestTower, totalFloors) else current.tallestTower,
            nextTowerFloors = maxOf(grown, startingFloors)
                .coerceIn(GameConfig.MIN_TOWER_FLOORS, GameConfig.MAX_TOWER_FLOORS)
        )
    }
}
