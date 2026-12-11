package com.Notpefo1.Quqgen.presentation.menu

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.di.AppViewModelFactory
import com.Notpefo1.Quqgen.core.theme.BackgroundBase
import com.Notpefo1.Quqgen.core.theme.PrimaryPink
import com.Notpefo1.Quqgen.core.theme.RibbonLeaf
import com.Notpefo1.Quqgen.core.theme.RibbonStar
import com.Notpefo1.Quqgen.core.theme.SurfaceWhite
import com.Notpefo1.Quqgen.core.theme.TextPrimary
import com.Notpefo1.Quqgen.core.theme.TextSecondary
import com.Notpefo1.Quqgen.core.ui.PrimaryButton
import com.Notpefo1.Quqgen.core.ui.ScreenBackground
import com.Notpefo1.Quqgen.core.ui.SecondaryButton
import com.Notpefo1.Quqgen.core.ui.StatCard
import com.Notpefo1.Quqgen.presentation.dialog.SettingsDialog

@Composable
fun MenuScreen(
    onPlay: () -> Unit,
    onRules: () -> Unit
) {
    val menuViewModel: MenuViewModel = viewModel(factory = AppViewModelFactory)
    val state by menuViewModel.state.collectAsStateWithLifecycle()

    MenuContent(
        state = state,
        onPlay = onPlay,
        onRules = onRules,
        onSettings = menuViewModel::openSettings
    )

    if (state.settingsVisible) {
        SettingsDialog(
            bigHandles = state.bigHandles,
            calmMotion = state.calmMotion,
            startingFloors = state.startingFloors,
            onBigHandles = menuViewModel::setBigHandles,
            onCalmMotion = menuViewModel::setCalmMotion,
            onStartingFloors = menuViewModel::setStartingFloors,
            onClose = menuViewModel::closeSettings
        )
    }
}

@Composable
private fun MenuContent(
    state: MenuUiState,
    onPlay: () -> Unit,
    onRules: () -> Unit,
    onSettings: () -> Unit
) {
    val entrance = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        entrance.animateTo(1f, tween(durationMillis = 460, easing = FastOutSlowInEasing))
    }
    val lift = with(LocalDensity.current) { 36.dp.toPx() }
    val progress = entrance.value

    ScreenBackground(
        overlay = Brush.verticalGradient(
            0f to BackgroundBase.copy(alpha = 0.10f),
            0.5f to BackgroundBase.copy(alpha = 0.35f),
            1f to BackgroundBase.copy(alpha = 0.88f)
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize().safeDrawingPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = stringResource(R.string.logo_description),
                    modifier = Modifier.size(132.dp).graphicsLayer {
                        alpha = progress
                        scaleX = 0.9f + 0.1f * progress
                        scaleY = 0.9f + 0.1f * progress
                    },
                    contentScale = ContentScale.Fit
                )
                Image(
                    painter = painterResource(R.drawable.sprite_5),
                    contentDescription = stringResource(R.string.flag_description),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(end = 28.dp, top = 24.dp)
                        .size(78.dp)
                        .graphicsLayer {
                            alpha = progress
                            rotationZ = -5f + 10f * progress
                        },
                    contentScale = ContentScale.Fit
                )
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp)
                    .graphicsLayer {
                        translationY = lift * (1f - progress)
                        alpha = progress
                    },
                shape = RoundedCornerShape(32.dp),
                color = SurfaceWhite.copy(alpha = 0.94f),
                shadowElevation = 10.dp
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 22.dp, vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.splash_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary,
                        textAlign = TextAlign.Center,
                        maxLines = 2
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = stringResource(R.string.tagline),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (state.statsReady) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (state.towersFinished > 0) {
                                StatCard(
                                    value = state.towersFinished.toString(),
                                    label = stringResource(R.string.stat_towers),
                                    accent = PrimaryPink,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (state.bestCalmStreak > 0) {
                                StatCard(
                                    value = state.bestCalmStreak.toString(),
                                    label = stringResource(R.string.stat_best_run),
                                    accent = RibbonStar,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (state.tallestTower > 0) {
                                StatCard(
                                    value = state.tallestTower.toString(),
                                    label = stringResource(R.string.stat_top_floor),
                                    accent = RibbonLeaf,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    } else {
                        Text(
                            text = stringResource(R.string.empty_stats),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    PrimaryButton(
                        text = stringResource(R.string.play),
                        onClick = onPlay,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SecondaryButton(
                            text = stringResource(R.string.rules),
                            onClick = onRules,
                            modifier = Modifier.weight(1f)
                        )
                        SecondaryButton(
                            text = stringResource(R.string.settings),
                            onClick = onSettings,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}
