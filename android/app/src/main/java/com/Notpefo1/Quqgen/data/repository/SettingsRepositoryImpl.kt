package com.Notpefo1.Quqgen.data.repository

import com.Notpefo1.Quqgen.data.local.SettingsPreferences
import com.Notpefo1.Quqgen.domain.model.GameSettings
import com.Notpefo1.Quqgen.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsRepositoryImpl(
    private val preferences: SettingsPreferences
) : SettingsRepository {

    private val current = MutableStateFlow(preferences.read())

    override val settings: StateFlow<GameSettings> = current.asStateFlow()

    override fun save(value: GameSettings) {
        preferences.write(value)
        current.value = value
    }
}
