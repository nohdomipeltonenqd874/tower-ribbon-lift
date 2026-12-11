package com.Notpefo1.Quqgen.presentation.gameover

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.di.AppViewModelFactory
import com.Notpefo1.Quqgen.core.theme.BackgroundBase
import com.Notpefo1.Quqgen.core.theme.PrimaryPink
import com.Notpefo1.Quqgen.core.theme.RibbonHeart
import com.Notpefo1.Quqgen.core.theme.RibbonLeaf
import com.Notpefo1.Quqgen.core.theme.RibbonMoon
import com.Notpefo1.Quqgen.core.theme.RibbonStar
import com.Notpefo1.Quqgen.core.theme.SecondaryOrchid
import com.Notpefo1.Quqgen.core.theme.SurfaceSunken
import com.Notpefo1.Quqgen.core.theme.TextPrimary
import com.Notpefo1.Quqgen.core.theme.TextSecondary
import com.Notpefo1.Quqgen.core.ui.PrimaryButton
import com.Notpefo1.Quqgen.core.ui.ScreenBackground
import com.Notpefo1.Quqgen.core.ui.SecondaryButton
import com.Notpefo1.Quqgen.core.ui.StatCard
import com.Notpefo1.Quqgen.domain.model.RoundOutcome

@Composable
fun GameOverScreen(
    outcome: RoundOutcome,
    floorsFilled: Int,
    totalFloors: Int,
    calmStreak: Int,
    sparkles: Int,
    onPlayAgain: () -> Unit,
    onMenu: () -> Unit
) {
    val gameOverViewModel: GameOverViewModel = viewModel(factory = AppViewModelFactory)
    val state by gameOverViewModel.state.collectAsStateWithLifecycle()

    val reveal = remember { Animatable(0f) }
    LaunchedEffect(outcome) {
        reveal.snapTo(0f)
        reveal.animateTo(1f, spring(dampingRatio = 0.6f, stiffness = 220f))
    }

    val headline = when (outcome) {
        RoundOutcome.FLAG_RAISED -> R.string.result_win
        RoundOutcome.TANGLED -> R.string.result_tangled
        RoundOutcome.RESTED -> R.string.result_rested
    }
    val note = when (outcome) {
        RoundOutcome.FLAG_RAISED -> R.string.result_win_note
        RoundOutcome.TANGLED -> R.string.result_tangled_note
        RoundOutcome.RESTED -> R.string.result_rested_note
    }
    val visibleStats = listOf(floorsFilled, calmStreak, sparkles).count { it > 0 }

    ScreenBackground(
        overlay = Brush.verticalGradient(
            0f to SecondaryOrchid.copy(alpha = 0.30f),
            0.55f to BackgroundBase.copy(alpha = 0.72f),
            1f to BackgroundBase.copy(alpha = 0.92f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(210.dp)
                        .background(
                            Brush.radialGradient(
                                listOf(PrimaryPink.copy(alpha = 0.26f), BackgroundBase.copy(alpha = 0f))
                            )
                        )
                )
                when (outcome) {
                    RoundOutcome.FLAG_RAISED -> Image(
                        painter = painterResource(R.drawable.sprite_5),
                        contentDescription = stringResource(R.string.flag_description),
                        modifier = Modifier.size(140.dp).graphicsLayer {
                            scaleX = reveal.value
                            scaleY = reveal.value
                        },
                        contentScale = ContentScale.Fit
                    )

                    RoundOutcome.TANGLED -> TangleKnot(
                        progress = reveal.value,
                        modifier = Modifier.size(150.dp)
                    )

                    RoundOutcome.RESTED -> RestingTower(
                        progress = reveal.value,
                        filled = floorsFilled,
                        total = totalFloors
                    )
                }
            }

            Text(
                text = stringResource(headline),
                style = MaterialTheme.typography.displaySmall.copy(fontSize = 32.sp),
                color = TextPrimary,
                textAlign = TextAlign.Center,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = stringResource(note),
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            if (visibleStats >= 2) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (floorsFilled > 0) {
                        StatCard(
                            value = floorsFilled.toString(),
                            label = stringResource(R.string.stat_floors),
                            accent = PrimaryPink,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (calmStreak > 0) {
                        StatCard(
                            value = calmStreak.toString(),
                            label = stringResource(R.string.stat_calm_run),
                            accent = RibbonLeaf,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (sparkles > 0) {
                        StatCard(
                            value = sparkles.toString(),
                            label = stringResource(R.string.stat_sparkles),
                            accent = RibbonStar,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
            }

            if (outcome == RoundOutcome.FLAG_RAISED) {
                Text(
                    text = stringResource(R.string.next_tower, state.nextTowerFloors),
                    style = MaterialTheme.typography.labelSmall,
                    color = PrimaryPink,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(14.dp))
            }

            PrimaryButton(
                text = stringResource(R.string.play_again),
                onClick = onPlayAgain,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            SecondaryButton(
                text = stringResource(R.string.menu),
                onClick = onMenu,
                modifier = Modifier.fillMaxWidth(),
                leadingPainter = painterResource(R.drawable.icon_home),
                leadingDescription = null
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun TangleKnot(progress: Float, modifier: Modifier = Modifier) {
    val strands = listOf(RibbonHeart, RibbonStar, RibbonMoon)
    Canvas(modifier = modifier.graphicsLayer { rotationZ = -3f + 6f * progress }) {
        strands.forEachIndexed { index, color ->
            val inset = 18f + index * 20f
            val path = Path()
            path.moveTo(inset, size.height - inset)
            path.cubicTo(
                size.width * 0.9f,
                size.height * 0.1f + index * 12f,
                size.width * 0.1f - index * 10f,
                size.height * 0.2f,
                size.width - inset,
                size.height - inset
            )
            drawPath(
                path = path,
                color = color.copy(alpha = 0.85f),
                style = Stroke(width = 11.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
private fun RestingTower(progress: Float, filled: Int, total: Int) {
    val rows = filled.coerceIn(1, 3)
    val palette = listOf(RibbonLeaf, RibbonStar, RibbonMoon)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier.graphicsLayer { alpha = progress }
    ) {
        for (index in 0 until rows) {
            Box(
                modifier = Modifier
                    .width(if (total > 5) 150.dp else 130.dp)
                    .height(34.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(palette[index % palette.size].copy(alpha = 0.85f))
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .width(170.dp)
                .height(12.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(SurfaceSunken)
        )
    }
}
