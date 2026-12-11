package com.Notpefo1.Quqgen.presentation.splash

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
import com.Notpefo1.Quqgen.core.theme.PrimaryPink
import com.Notpefo1.Quqgen.core.theme.RibbonMoon
import com.Notpefo1.Quqgen.core.theme.RibbonStar
import com.Notpefo1.Quqgen.core.theme.SplashBottom
import com.Notpefo1.Quqgen.core.theme.SplashMid
import com.Notpefo1.Quqgen.core.theme.SplashTop
import com.Notpefo1.Quqgen.core.theme.SurfaceSunken
import com.Notpefo1.Quqgen.core.theme.TextInverse
import com.Notpefo1.Quqgen.core.theme.TextOnSplash
import com.Notpefo1.Quqgen.core.ui.ScreenBackground

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val splashViewModel: SplashViewModel = viewModel(factory = AppViewModelFactory)
    val handOffReady by splashViewModel.finished.collectAsStateWithLifecycle()

    SplashContent()

    LaunchedEffect(handOffReady) {
        if (handOffReady) {
            onFinished()
        }
    }
}

@Composable
private fun SplashContent() {
    val transition = rememberInfiniteTransition(label = "splashLoop")
    val sway by transition.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ribbonSway"
    )
    val breathe by transition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "logoBreathe"
    )
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "dotDrift"
    )

    ScreenBackground(
        overlay = Brush.verticalGradient(
            0f to SplashTop.copy(alpha = 0.97f),
            0.55f to SplashMid.copy(alpha = 0.94f),
            1f to SplashBottom.copy(alpha = 0.92f)
        ),
        imageAlpha = 0.22f
    ) {
        RibbonStreamers(sway = sway, modifier = Modifier.fillMaxSize())
        DriftingDots(progress = drift, modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(230.dp)
                        .background(
                            Brush.radialGradient(
                                listOf(PrimaryPink.copy(alpha = 0.34f), Color.Transparent)
                            )
                        )
                )
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = stringResource(R.string.logo_description),
                    modifier = Modifier
                        .size(168.dp)
                        .graphicsLayer {
                            scaleX = breathe
                            scaleY = breathe
                        },
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = stringResource(R.string.splash_title),
                style = MaterialTheme.typography.displaySmall,
                color = TextInverse,
                textAlign = TextAlign.Center,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(R.string.tagline),
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp),
                color = TextOnSplash.copy(alpha = 0.82f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            LinearProgressIndicator(
                modifier = Modifier
                    .width(220.dp)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = PrimaryPink,
                trackColor = Color.White.copy(alpha = 0.18f)
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = stringResource(R.string.loading),
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                color = TextOnSplash.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun RibbonStreamers(sway: Float, modifier: Modifier) {
    val strands = listOf(PrimaryPink, RibbonStar, RibbonMoon)
    Canvas(modifier = modifier) {
        strands.forEachIndexed { index, color ->
            val baseX = size.width * (0.18f + index * 0.32f)
            val amplitude = 48f + index * 18f
            val path = Path()
            path.moveTo(baseX, -20f)
            path.cubicTo(
                baseX + amplitude * sway,
                size.height * 0.3f,
                baseX - amplitude * sway,
                size.height * 0.62f,
                baseX + amplitude * sway * 0.4f,
                size.height + 20f
            )
            drawPath(
                path = path,
                color = color.copy(alpha = 0.22f),
                style = Stroke(width = 10.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
private fun DriftingDots(progress: Float, modifier: Modifier) {
    Canvas(modifier = modifier) {
        for (index in 0 until 12) {
            val column = (index % 6) / 6f
            val lane = (index / 6) * 0.5f
            val x = size.width * (0.08f + column * 0.84f + lane * 0.06f)
            val span = size.height * 1.15f
            val start = size.height * (1f - index * 0.08f)
            val raw = start - span * progress
            val wrapped = if (raw < -40f) raw + span else raw
            val radius = 3.dp.toPx() + (index % 3) * 2.dp.toPx()
            drawCircle(
                color = SurfaceSunken.copy(alpha = 0.2f + (index % 4) * 0.05f),
                radius = radius,
                center = Offset(x, wrapped)
            )
        }
    }
}
