package com.Notpefo1.Quqgen.presentation.game.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.theme.PrimaryPink
import com.Notpefo1.Quqgen.core.theme.RibbonHeart
import com.Notpefo1.Quqgen.core.theme.RibbonLeaf
import com.Notpefo1.Quqgen.core.theme.RibbonMoon
import com.Notpefo1.Quqgen.core.theme.RibbonStar
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun FlagReveal(
    visible: Boolean,
    calmMotion: Boolean,
    modifier: Modifier = Modifier
) {
    val reveal = remember { Animatable(0f) }
    LaunchedEffect(visible) {
        if (visible) {
            reveal.animateTo(1f, spring(dampingRatio = 0.5f, stiffness = 180f))
        } else {
            reveal.snapTo(0f)
        }
    }
    if (visible) {
        Box(modifier = modifier.size(140.dp), contentAlignment = Alignment.Center) {
            if (!calmMotion) {
                ConfettiBurst(active = true, modifier = Modifier.fillMaxSize())
            }
            Image(
                painter = painterResource(R.drawable.sprite_5),
                contentDescription = stringResource(R.string.flag_description),
                modifier = Modifier
                    .size(92.dp)
                    .graphicsLayer {
                        scaleX = reveal.value
                        scaleY = reveal.value
                        rotationZ = (1f - reveal.value) * 18f
                    },
                contentScale = ContentScale.Fit
            )
        }
    }
}

@Composable
fun ConfettiBurst(
    active: Boolean,
    modifier: Modifier = Modifier
) {
    val burst = remember { Animatable(0f) }
    LaunchedEffect(active) {
        if (active) {
            burst.snapTo(0f)
            burst.animateTo(1f, tween(durationMillis = 900, easing = LinearOutSlowInEasing))
        }
    }
    val palette = listOf(RibbonStar, RibbonHeart, RibbonLeaf, RibbonMoon, PrimaryPink)
    Canvas(modifier = modifier) {
        val progress = burst.value
        if (progress <= 0f) return@Canvas
        val fade = (1f - progress).coerceIn(0f, 1f)
        for (index in 0 until 18) {
            val angle = (index * 20f) * (PI / 180.0).toFloat()
            val radius = size.minDimension * 0.52f * progress
            val centerX = size.width / 2f + cos(angle) * radius
            val centerY = size.height / 2f + sin(angle) * radius * 0.8f - 36f * progress
            drawCircle(
                color = palette[index % palette.size].copy(alpha = fade * 0.9f),
                radius = 5f,
                center = Offset(centerX, centerY)
            )
        }
    }
}
