package com.Notpefo1.Quqgen.presentation.game

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.repeatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.config.GameConfig
import com.Notpefo1.Quqgen.core.di.AppViewModelFactory
import com.Notpefo1.Quqgen.core.theme.BackgroundBase
import com.Notpefo1.Quqgen.core.theme.RibbonHeart
import com.Notpefo1.Quqgen.core.theme.SurfaceAlt
import com.Notpefo1.Quqgen.core.theme.SurfaceSunken
import com.Notpefo1.Quqgen.core.theme.SurfaceWhite
import com.Notpefo1.Quqgen.core.theme.TextInverse
import com.Notpefo1.Quqgen.core.theme.TextPrimary
import com.Notpefo1.Quqgen.core.theme.TextSecondary
import com.Notpefo1.Quqgen.core.ui.ScreenBackground
import com.Notpefo1.Quqgen.core.ui.SparkleBadge
import com.Notpefo1.Quqgen.core.ui.ribbonColor
import com.Notpefo1.Quqgen.core.ui.symbolDrawable
import com.Notpefo1.Quqgen.core.ui.symbolLabel
import com.Notpefo1.Quqgen.domain.model.Symbol
import com.Notpefo1.Quqgen.presentation.dialog.PauseDialog
import com.Notpefo1.Quqgen.presentation.game.components.FlagReveal
import com.Notpefo1.Quqgen.presentation.game.components.RibbonHandle
import com.Notpefo1.Quqgen.presentation.game.components.RibbonStrands
import com.Notpefo1.Quqgen.presentation.game.components.TowerFloorSlot

private val TOWER_FRAME = 11.dp
private val SLOT_GAP = 6.dp
private val FLAG_RESERVE = 56.dp
private val PLINTH_RESERVE = 20.dp

@Composable
fun GameScreen(
    roundId: Int,
    onFinished: (RoundFinished) -> Unit,
    onMenu: () -> Unit
) {
    val gameViewModel: GameViewModel = viewModel(factory = AppViewModelFactory)
    val state by gameViewModel.state.collectAsStateWithLifecycle()

    DisposableEffect(roundId) {
        gameViewModel.enterRound(roundId)
        onDispose { gameViewModel.leaveRound() }
    }

    GameContent(
        state = state,
        onPull = gameViewModel::onPullRibbon,
        onHint = gameViewModel::onHintTap,
        onPauseOpen = gameViewModel::openPause,
        onPauseClose = gameViewModel::closePause,
        onMenu = onMenu
    )

    LaunchedEffect(Unit) {
        gameViewModel.events.collect { result ->
            onFinished(result)
        }
    }
}

@Composable
private fun GameContent(
    state: GameUiState,
    onPull: (Symbol) -> Unit,
    onHint: () -> Unit,
    onPauseOpen: () -> Unit,
    onPauseClose: () -> Unit,
    onMenu: () -> Unit
) {
    ScreenBackground(
        overlay = Brush.verticalGradient(
            0f to BackgroundBase.copy(alpha = 0.22f),
            0.45f to BackgroundBase.copy(alpha = 0.58f),
            1f to SurfaceSunken.copy(alpha = 0.92f)
        )
    ) {
        Column(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
            GameHeader(state = state, onPause = onPauseOpen)

            TowerBoard(
                state = state,
                onHint = onHint,
                modifier = Modifier.fillMaxWidth().weight(1f)
            )

            Text(
                text = stringResource(R.string.hint_line),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            RibbonRack(state = state, onPull = onPull)

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    if (state.paused) {
        PauseDialog(onResume = onPauseClose, onMenu = onMenu)
    }
}

@Composable
private fun GameHeader(state: GameUiState, onPause: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().height(72.dp),
        shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp),
        color = SurfaceWhite.copy(alpha = 0.86f),
        border = BorderStroke(1.dp, SurfaceSunken),
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onPause, modifier = Modifier.size(48.dp)) {
                Image(
                    painter = painterResource(R.drawable.icon_pause),
                    contentDescription = stringResource(R.string.pause_description),
                    modifier = Modifier.size(26.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Text(
                text = stringResource(
                    R.string.floor_counter,
                    state.currentFloorNumber,
                    state.totalFloors
                ),
                modifier = Modifier
                    .weight(1f)
                    .semantics { liveRegion = LiveRegionMode.Polite },
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                maxLines = 1
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                SparkleBadge(count = state.sparkles)
                Spacer(modifier = Modifier.height(5.dp))
                TanglePips(used = state.tangles)
            }
        }
    }
}

@Composable
private fun TanglePips(used: Int) {
    val description = stringResource(R.string.tangle_state, used, GameConfig.MAX_TANGLES)
    Row(
        modifier = Modifier.semantics { stateDescription = description },
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        for (index in 0 until GameConfig.MAX_TANGLES) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(if (index < used) RibbonHeart else SurfaceSunken)
            )
        }
    }
}

@Composable
private fun TowerBoard(
    state: GameUiState,
    onHint: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pulse = remember { Animatable(1f) }
    LaunchedEffect(state.targetIndex, state.roundId) {
        pulse.snapTo(1f)
        pulse.animateTo(
            targetValue = 1.03f,
            animationSpec = repeatable(
                iterations = 4,
                animation = tween(durationMillis = 450, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            )
        )
    }

    val shake = remember { Animatable(0f) }
    val shakeTrigger = state.shakeToken + state.noSparkleToken
    LaunchedEffect(shakeTrigger) {
        if (shakeTrigger > 0) {
            shake.snapTo(0f)
            shake.animateTo(
                targetValue = 0f,
                animationSpec = keyframes {
                    durationMillis = 420
                    0f at 0
                    (-18f) at 70
                    18f at 150
                    (-10f) at 240
                    6f at 320
                    0f at 420
                }
            )
        }
    }

    BoxWithConstraints(modifier = modifier) {
        val floorCount = state.floors.size.coerceAtLeast(1)
        val towerWidth = minOf(maxWidth - 48.dp, 300.dp)
        val available = maxHeight - FLAG_RESERVE - PLINTH_RESERVE
        val raw = (available - TOWER_FRAME * 2 - SLOT_GAP * (floorCount - 1)) / floorCount
        val slotHeight = raw.coerceIn(36.dp, 84.dp)
        val towerHeight = slotHeight * floorCount + SLOT_GAP * (floorCount - 1) + TOWER_FRAME * 2

        RibbonStrands(
            order = state.rackOrder,
            pulled = state.liftingSymbol,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier.align(Alignment.BottomCenter),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(modifier = Modifier.width(towerWidth).height(towerHeight)) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(26.dp),
                    color = SurfaceWhite.copy(alpha = 0.72f),
                    border = BorderStroke(3.dp, SurfaceSunken),
                    shadowElevation = 6.dp
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(
                            SLOT_GAP,
                            Alignment.CenterVertically
                        )
                    ) {
                        for (index in (state.floors.size - 1) downTo 0) {
                            val floor = state.floors[index]
                            TowerFloorSlot(
                                symbol = floor.symbol,
                                slotState = state.slotState(index),
                                height = slotHeight,
                                pulse = pulse.value,
                                shake = if (index == state.targetIndex) shake.value else 0f,
                                onHintTap = onHint
                            )
                        }
                    }
                }

                val lifting = state.liftingSymbol
                if (lifting != null && state.phase == GamePhase.LIFTING) {
                    key(state.liftToken) {
                        LiftingBlock(
                            symbol = lifting,
                            width = towerWidth - TOWER_FRAME * 2,
                            height = slotHeight,
                            startOffset = slotHeight + 24.dp,
                            targetOffset = -(TOWER_FRAME + (slotHeight + SLOT_GAP) * state.targetIndex),
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Box(
                modifier = Modifier
                    .width(towerWidth + 20.dp)
                    .height(14.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(SurfaceAlt)
            )
        }

        FlagReveal(
            visible = state.phase == GamePhase.CELEBRATING,
            calmMotion = state.calmMotion,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}

@Composable
private fun LiftingBlock(
    symbol: Symbol,
    width: Dp,
    height: Dp,
    startOffset: Dp,
    targetOffset: Dp,
    modifier: Modifier = Modifier
) {
    val travel = remember { Animatable(startOffset, Dp.VectorConverter) }
    LaunchedEffect(Unit) {
        travel.animateTo(targetOffset, spring(dampingRatio = 0.62f, stiffness = 260f))
    }
    val color = ribbonColor(symbol)
    Box(
        modifier = modifier
            .offset(y = travel.value)
            .width(width)
            .height(height)
            .clip(RoundedCornerShape(14.dp))
            .background(Brush.verticalGradient(listOf(color.copy(alpha = 0.82f), color))),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(symbolDrawable(symbol)),
            contentDescription = null,
            modifier = Modifier.height(height - 14.dp),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
private fun RibbonRack(state: GameUiState, onPull: (Symbol) -> Unit) {
    val handleHeight = if (state.bigHandles) 120.dp else 96.dp
    Surface(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        shape = RoundedCornerShape(26.dp),
        color = SurfaceWhite.copy(alpha = 0.92f),
        border = BorderStroke(1.dp, SurfaceSunken),
        shadowElevation = 12.dp
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            state.rackOrder.forEach { symbol ->
                RibbonHandle(
                    symbol = symbol,
                    label = stringResource(symbolLabel(symbol)),
                    description = stringResource(
                        R.string.ribbon_description,
                        stringResource(symbolLabel(symbol))
                    ),
                    stateText = if (state.liftingSymbol == symbol) {
                        stringResource(R.string.handle_lifting)
                    } else {
                        stringResource(R.string.handle_ready)
                    },
                    handleHeight = handleHeight,
                    glowing = state.glowSymbol == symbol,
                    enabled = state.handlesEnabled,
                    wobbleToken = if (state.wobbleSymbol == symbol) state.shakeToken else 0,
                    onPull = { onPull(symbol) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
