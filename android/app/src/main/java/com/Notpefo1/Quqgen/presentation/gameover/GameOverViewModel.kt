package com.Notpefo1.Quqgen.presentation.gameover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Notpefo1.Quqgen.core.config.GameConfig
import com.Notpefo1.Quqgen.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class GameOverUiState(
    val towersFinished: Int = 0,
    val bestCalmStreak: Int = 0,
    val tallestTower: Int = 0,
    val nextTowerFloors: Int = GameConfig.MIN_TOWER_FLOORS
)

class GameOverViewModel(
    private val progressRepository: ProgressRepository
) : ViewModel() {

    private val uiState = MutableStateFlow(GameOverUiState())
    val state: StateFlow<GameOverUiState> = uiState.asStateFlow()

    init {
        viewModelScope.launch {
            progressRepository.progress.collect { progress ->
                uiState.value = GameOverUiState(
                    towersFinished = progress.towersFinished,
                    bestCalmStreak = progress.bestCalmStreak,
                    tallestTower = progress.tallestTower,
                    nextTowerFloors = progress.nextTowerFloors
                )
            }
        }
    }
}
