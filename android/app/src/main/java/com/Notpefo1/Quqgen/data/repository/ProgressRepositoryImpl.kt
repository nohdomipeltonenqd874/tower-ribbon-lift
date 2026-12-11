package com.Notpefo1.Quqgen.data.repository

import com.Notpefo1.Quqgen.data.local.ProgressPreferences
import com.Notpefo1.Quqgen.domain.model.PlayerProgress
import com.Notpefo1.Quqgen.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProgressRepositoryImpl(
    private val preferences: ProgressPreferences
) : ProgressRepository {

    private val current = MutableStateFlow(preferences.read())

    override val progress: StateFlow<PlayerProgress> = current.asStateFlow()

    override fun save(value: PlayerProgress) {
        preferences.write(value)
        current.value = value
    }
}
