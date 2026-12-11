package com.Notpefo1.Quqgen.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Notpefo1.Quqgen.core.config.GameConfig
import com.Notpefo1.Quqgen.domain.model.RoundOutcome
import com.Notpefo1.Quqgen.domain.model.Symbol
import com.Notpefo1.Quqgen.domain.repository.ProgressRepository
import com.Notpefo1.Quqgen.domain.repository.SettingsRepository
import com.Notpefo1.Quqgen.domain.usecase.ApplyProgressionUseCase
import com.Notpefo1.Quqgen.domain.usecase.GenerateTowerUseCase
import com.Notpefo1.Quqgen.domain.usecase.PullOutcome
import com.Notpefo1.Quqgen.domain.usecase.PullRibbonUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class GameViewModel(
    private val progressRepository: ProgressRepository,
    private val settingsRepository: SettingsRepository,
    private val generateTower: GenerateTowerUseCase,
    private val pullRibbon: PullRibbonUseCase,
    private val applyProgression: ApplyProgressionUseCase
) : ViewModel() {

    private val uiState = MutableStateFlow(GameUiState())
    val state: StateFlow<GameUiState> = uiState.asStateFlow()

    private val roundEvents = Channel<RoundFinished>(Channel.BUFFERED)
    val events: Flow<RoundFinished> = roundEvents.receiveAsFlow()

    private var rackRandom = Random(0)
    private var idleJob: Job? = null
    private var capJob: Job? = null
    private var resolveJob: Job? = null
    private var hintJob: Job? = null

    fun enterRound(roundId: Int) {
        val current = uiState.value
        if (current.roundId != roundId || current.phase == GamePhase.FINISHED) {
            beginRound(roundId)
        } else {
            armIdleBackstop()
            armRoundCap()
        }
    }

    fun leaveRound() {
        idleJob?.cancel()
        capJob?.cancel()
    }

    fun onPullRibbon(symbol: Symbol) {
        val current = uiState.value
        if (!current.handlesEnabled) return
        val target = current.targetSymbol ?: return
        armIdleBackstop()
        val outcome = pullRibbon(
            target = target,
            pulled = symbol,
            calmStreak = current.calmStreak,
            sparkleProgress = current.sparkleProgress,
            tangles = current.tangles,
            sparkles = current.sparkles
        )
        if (outcome.matched) {
            uiState.update {
                it.copy(
                    phase = GamePhase.LIFTING,
                    liftingSymbol = symbol,
                    liftToken = it.liftToken + 1,
                    glowSymbol = null
                )
            }
            resolveJob?.cancel()
            resolveJob = viewModelScope.launch {
                delay(scaled(GameConfig.LIFT_DURATION_MS))
                completeLift(outcome)
            }
        } else {
            uiState.update {
                it.copy(
                    phase = GamePhase.TANGLING,
                    wobbleSymbol = symbol,
                    shakeToken = it.shakeToken + 1,
                    tangles = outcome.tangles,
                    calmStreak = 0,
                    sparkleProgress = 0,
                    glowSymbol = null
                )
            }
            resolveJob?.cancel()
            resolveJob = viewModelScope.launch {
                delay(scaled(GameConfig.TANGLE_DURATION_MS))
                if (uiState.value.tangles >= GameConfig.MAX_TANGLES) {
                    finishRound(RoundOutcome.TANGLED)
                } else {
                    uiState.update { it.copy(phase = GamePhase.IDLE, wobbleSymbol = null) }
                }
            }
        }
    }

    fun onHintTap() {
        val current = uiState.value
        if (current.phase != GamePhase.IDLE || current.paused) return
        armIdleBackstop()
        if (current.sparkles <= 0) {
            uiState.update { it.copy(noSparkleToken = it.noSparkleToken + 1) }
            return
        }
        val target = current.targetSymbol ?: return
        uiState.update { it.copy(sparkles = it.sparkles - 1, glowSymbol = target) }
        hintJob?.cancel()
        hintJob = viewModelScope.launch {
            delay(scaled(GameConfig.HINT_DURATION_MS))
            uiState.update { it.copy(glowSymbol = null) }
        }
    }

    fun openPause() {
        if (uiState.value.phase == GamePhase.FINISHED) return
        uiState.update { it.copy(paused = true) }
        idleJob?.cancel()
        capJob?.cancel()
    }

    fun closePause() {
        if (!uiState.value.paused) return
        uiState.update { it.copy(paused = false) }
        armIdleBackstop()
        armRoundCap()
    }

    private fun beginRound(roundId: Int) {
        resolveJob?.cancel()
        hintJob?.cancel()
        val progress = progressRepository.progress.value
        val settings = settingsRepository.settings.value
        val floors = maxOf(progress.nextTowerFloors, settings.startingFloors)
            .coerceIn(GameConfig.MIN_TOWER_FLOORS, GameConfig.MAX_TOWER_FLOORS)
        val layout = generateTower(floors, progress.towersFinished, roundId)
        rackRandom = Random(layout.seed)
        uiState.value = GameUiState(
            roundId = roundId,
            floors = layout.floors,
            totalFloors = layout.floors.size,
            targetIndex = 0,
            rackOrder = Symbol.entries.toList().shuffled(rackRandom),
            phase = GamePhase.IDLE,
            sparkles = GameConfig.SPARKLE_START,
            bigHandles = settings.bigHandles,
            calmMotion = settings.calmMotion,
            seed = layout.seed
        )
        armIdleBackstop()
        armRoundCap()
    }

    private fun completeLift(outcome: PullOutcome) {
        val current = uiState.value
        val index = current.targetIndex
        val updatedFloors = current.floors.mapIndexed { position, floor ->
            if (position == index) floor.copy(filled = true) else floor
        }
        val filled = current.floorsFilled + 1
        val complete = filled >= current.totalFloors
        uiState.update {
            it.copy(
                floors = updatedFloors,
                floorsFilled = filled,
                targetIndex = if (complete) index else index + 1,
                calmStreak = outcome.calmStreak,
                sparkleProgress = outcome.sparkleProgress,
                sparkles = outcome.sparkles,
                rackOrder = it.rackOrder.shuffled(rackRandom),
                liftingSymbol = null,
                phase = if (complete) GamePhase.CELEBRATING else GamePhase.IDLE
            )
        }
        if (complete) {
            resolveJob = viewModelScope.launch {
                delay(scaled(GameConfig.CELEBRATION_MS))
                finishRound(RoundOutcome.FLAG_RAISED)
            }
        }
    }

    private fun finishRound(outcome: RoundOutcome) {
        val current = uiState.value
        if (current.phase == GamePhase.FINISHED) return
        idleJob?.cancel()
        capJob?.cancel()
        hintJob?.cancel()
        val settings = settingsRepository.settings.value
        progressRepository.save(
            applyProgression(
                current = progressRepository.progress.value,
                outcome = outcome,
                totalFloors = current.totalFloors,
                calmStreak = current.calmStreak,
                startingFloors = settings.startingFloors
            )
        )
        uiState.update {
            it.copy(
                phase = GamePhase.FINISHED,
                paused = false,
                glowSymbol = null,
                liftingSymbol = null,
                wobbleSymbol = null
            )
        }
        roundEvents.trySend(
            RoundFinished(
                outcome = outcome,
                floorsFilled = current.floorsFilled,
                totalFloors = current.totalFloors,
                calmStreak = current.calmStreak,
                sparkles = current.sparkles
            )
        )
    }

    private fun armIdleBackstop() {
        idleJob?.cancel()
        idleJob = viewModelScope.launch {
            delay(GameConfig.IDLE_BACKSTOP_MS)
            finishRound(RoundOutcome.RESTED)
        }
    }

    private fun armRoundCap() {
        capJob?.cancel()
        capJob = viewModelScope.launch {
            delay(GameConfig.ROUND_CAP_MS)
            finishRound(RoundOutcome.RESTED)
        }
    }

    private fun scaled(duration: Long): Long =
        if (uiState.value.calmMotion) duration / 2 else duration
}
