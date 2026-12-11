package com.Notpefo1.Quqgen.data.sample

import com.Notpefo1.Quqgen.core.config.GameConfig
import com.Notpefo1.Quqgen.domain.model.GameSettings
import com.Notpefo1.Quqgen.domain.model.PlayerProgress
import com.Notpefo1.Quqgen.domain.model.Symbol

object SampleData {

    val fallbackTower: List<Symbol> = listOf(
        Symbol.STAR,
        Symbol.HEART,
        Symbol.LEAF,
        Symbol.MOON,
        Symbol.HEART,
        Symbol.STAR,
        Symbol.LEAF
    )

    val firstTowerPreview: List<Symbol> = listOf(
        Symbol.LEAF,
        Symbol.MOON,
        Symbol.STAR
    )

    val freshProgress = PlayerProgress(
        towersFinished = 0,
        bestCalmStreak = 0,
        tallestTower = 0,
        nextTowerFloors = GameConfig.MIN_TOWER_FLOORS
    )

    val defaultSettings = GameSettings(
        bigHandles = false,
        calmMotion = false,
        startingFloors = GameConfig.MIN_TOWER_FLOORS
    )
}
