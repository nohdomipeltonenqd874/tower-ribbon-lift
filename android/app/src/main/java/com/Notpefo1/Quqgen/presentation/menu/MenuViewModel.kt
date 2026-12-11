package com.Notpefo1.Quqgen.presentation.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Notpefo1.Quqgen.core.config.GameConfig
import com.Notpefo1.Quqgen.domain.repository.ProgressRepository
import com.Notpefo1.Quqgen.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MenuViewModel(
    private val progressRepository: ProgressRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val uiState = MutableStateFlow(MenuUiState())
    val state: StateFlow<MenuUiState> = uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(progressRepository.progress, settingsRepository.settings) { progress, settings ->
                MenuUiState(
                    towersFinished = progress.towersFinished,
                    bestCalmStreak = progress.bestCalmStreak,
                    tallestTower = progress.tallestTower,
                    bigHandles = settings.bigHandles,
                    calmMotion = settings.calmMotion,
                    startingFloors = settings.startingFloors
                )
            }.collect { snapshot ->
                uiState.update { previous ->
                    snapshot.copy(settingsVisible = previous.settingsVisible)
                }
            }
        }
    }

    fun openSettings() {
        uiState.update { it.copy(settingsVisible = true) }
    }

    fun closeSettings() {
        uiState.update { it.copy(settingsVisible = false) }
    }

    fun setBigHandles(value: Boolean) {
        settingsRepository.save(settingsRepository.settings.value.copy(bigHandles = value))
    }

    fun setCalmMotion(value: Boolean) {
        settingsRepository.save(settingsRepository.settings.value.copy(calmMotion = value))
    }

    fun setStartingFloors(value: Int) {
        val floors = value.coerceIn(GameConfig.MIN_TOWER_FLOORS, GameConfig.MAX_TOWER_FLOORS)
        settingsRepository.save(settingsRepository.settings.value.copy(startingFloors = floors))
        val progress = progressRepository.progress.value
        if (progress.nextTowerFloors < floors) {
            progressRepository.save(progress.copy(nextTowerFloors = floors))
        }
    }
}
