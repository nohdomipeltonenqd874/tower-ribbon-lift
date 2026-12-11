package com.Notpefo1.Quqgen.domain.usecase

import com.Notpefo1.Quqgen.core.config.GameConfig
import com.Notpefo1.Quqgen.domain.model.Symbol
import com.Notpefo1.Quqgen.domain.model.TowerFloor
import com.Notpefo1.Quqgen.domain.model.TowerLayout
import kotlin.random.Random

class GenerateTowerUseCase(private val fallback: List<Symbol>) {

    operator fun invoke(floors: Int, towerIndex: Int, attempt: Int): TowerLayout {
        val height = floors.coerceIn(GameConfig.MIN_TOWER_FLOORS, GameConfig.MAX_TOWER_FLOORS)
        val seed = towerIndex * GameConfig.SEED_PRIME xor (attempt * GameConfig.SEED_SALT)
        val random = Random(seed)
        val roster = Symbol.entries.toList()
        var attempts = 0
        while (attempts < GameConfig.GENERATION_ATTEMPTS) {
            val candidate = if (height >= roster.size) {
                val extra = List(height - roster.size) { roster[random.nextInt(roster.size)] }
                (roster + extra).shuffled(random)
            } else {
                List(height) { roster[random.nextInt(roster.size)] }
            }
            if (isPlayable(candidate, roster)) {
                return TowerLayout(candidate.map { TowerFloor(it, false) }, seed, false)
            }
            attempts += 1
        }
        val safe = fallbackOfLength(height)
        return TowerLayout(safe.map { TowerFloor(it, false) }, seed, true)
    }

    private fun fallbackOfLength(height: Int): List<Symbol> {
        val roster = Symbol.entries.toList()
        return List(height) { index -> fallback.getOrElse(index) { roster[index % roster.size] } }
    }

    private fun isPlayable(candidate: List<Symbol>, roster: List<Symbol>): Boolean {
        if (candidate.isEmpty()) return false
        if (candidate.first() == candidate.last()) return false
        for (index in 2 until candidate.size) {
            if (candidate[index] == candidate[index - 1] && candidate[index] == candidate[index - 2]) return false
        }
        if (candidate.size >= roster.size && candidate.toSet().size < roster.size) return false
        return roster.containsAll(candidate.toSet())
    }
}
