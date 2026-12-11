package com.Notpefo1.Quqgen.domain.repository

import com.Notpefo1.Quqgen.domain.model.PlayerProgress
import kotlinx.coroutines.flow.StateFlow

interface ProgressRepository {
    val progress: StateFlow<PlayerProgress>

    fun save(value: PlayerProgress)
}
