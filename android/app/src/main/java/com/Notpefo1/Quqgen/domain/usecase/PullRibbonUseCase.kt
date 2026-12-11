package com.Notpefo1.Quqgen.domain.usecase

import com.Notpefo1.Quqgen.core.config.GameConfig
import com.Notpefo1.Quqgen.domain.model.Symbol

data class PullOutcome(
    val matched: Boolean,
    val calmStreak: Int,
    val sparkleProgress: Int,
    val tangles: Int,
    val sparkles: Int,
    val sparkleAwarded: Boolean
)

class PullRibbonUseCase {

    operator fun invoke(
        target: Symbol,
        pulled: Symbol,
        calmStreak: Int,
        sparkleProgress: Int,
        tangles: Int,
        sparkles: Int
    ): PullOutcome {
        if (target != pulled) {
            return PullOutcome(
                matched = false,
                calmStreak = 0,
                sparkleProgress = 0,
                tangles = tangles + 1,
                sparkles = sparkles,
                sparkleAwarded = false
            )
        }
        val streak = calmStreak + 1
        val progress = sparkleProgress + 1
        val rewarded = progress >= GameConfig.CALM_STREAK_REWARD
        val awarded = rewarded && sparkles < GameConfig.SPARKLE_MAX
        return PullOutcome(
            matched = true,
            calmStreak = streak,
            sparkleProgress = if (rewarded) 0 else progress,
            tangles = tangles,
            sparkles = if (awarded) sparkles + 1 else sparkles,
            sparkleAwarded = awarded
        )
    }
}
