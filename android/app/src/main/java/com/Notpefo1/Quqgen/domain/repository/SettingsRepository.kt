package com.Notpefo1.Quqgen.domain.repository

import com.Notpefo1.Quqgen.domain.model.GameSettings
import kotlinx.coroutines.flow.StateFlow

interface SettingsRepository {
    val settings: StateFlow<GameSettings>

    fun save(value: GameSettings)
}
