package com.Notpefo1.Quqgen.core.di

import android.content.Context
import com.Notpefo1.Quqgen.data.local.ProgressPreferences
import com.Notpefo1.Quqgen.data.local.SettingsPreferences
import com.Notpefo1.Quqgen.data.repository.ProgressRepositoryImpl
import com.Notpefo1.Quqgen.data.repository.SettingsRepositoryImpl
import com.Notpefo1.Quqgen.data.sample.SampleData
import com.Notpefo1.Quqgen.domain.repository.ProgressRepository
import com.Notpefo1.Quqgen.domain.repository.SettingsRepository
import com.Notpefo1.Quqgen.domain.usecase.ApplyProgressionUseCase
import com.Notpefo1.Quqgen.domain.usecase.GenerateTowerUseCase
import com.Notpefo1.Quqgen.domain.usecase.PullRibbonUseCase

object ServiceLocator {

    private var progressStore: ProgressRepository? = null
    private var settingsStore: SettingsRepository? = null

    val generateTowerUseCase = GenerateTowerUseCase(SampleData.fallbackTower)
    val pullRibbonUseCase = PullRibbonUseCase()
    val applyProgressionUseCase = ApplyProgressionUseCase()

    fun init(context: Context) {
        if (progressStore == null) {
            progressStore = ProgressRepositoryImpl(ProgressPreferences(context))
        }
        if (settingsStore == null) {
            settingsStore = SettingsRepositoryImpl(SettingsPreferences(context))
        }
    }

    val progressRepository: ProgressRepository
        get() = requireNotNull(progressStore)

    val settingsRepository: SettingsRepository
        get() = requireNotNull(settingsStore)
}
