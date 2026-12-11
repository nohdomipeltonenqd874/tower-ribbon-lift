package com.Notpefo1.Quqgen.presentation.game.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Notpefo1.Quqgen.core.theme.TextInverse
import com.Notpefo1.Quqgen.core.ui.ribbonColor
import com.Notpefo1.Quqgen.core.ui.symbolDrawable
import com.Notpefo1.Quqgen.domain.model.Symbol

@Composable
fun RibbonHandle(
    symbol: Symbol,
    label: String,
    description: String,
    stateText: String,
    handleHeight: Dp,
    glowing: Boolean,
    enabled: Boolean,
    wobbleToken: Int,
    onPull: () -> Unit,
    modifier: Modifier = Modifier
) {
    val color = ribbonColor(symbol)
    val wobble = remember { Animatable(0f) }
    LaunchedEffect(wobbleToken) {
        if (wobbleToken > 0) {
            wobble.snapTo(0f)
            wobble.animateTo(
                targetValue = 0f,
                animationSpec = keyframes {
                    durationMillis = 600
                    0f at 0
                    (-6f) at 120
                    6f at 260
                    (-3f) at 400
                    0f at 600
                }
            )
        }
    }
    val glowScale by animateFloatAsState(
        targetValue = if (glowing) 1.08f else 1f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 420f),
        label = "handleGlow"
    )
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (pressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 520f),
        label = "handlePress"
    )

    Button(
        onClick = onPull,
        enabled = enabled,
        interactionSource = interactionSource,
        modifier = modifier
            .height(handleHeight)
            .graphicsLayer {
                rotationZ = wobble.value
                scaleX = glowScale * pressScale
                scaleY = glowScale * pressScale
                alpha = if (enabled) 1f else 0.45f
                translationY = if (enabled) 0f else 4f
            }
            .semantics { stateDescription = stateText },
        shape = RoundedCornerShape(22.dp),
        contentPadding = PaddingValues(horizontal = 2.dp, vertical = 6.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = TextInverse,
            disabledContainerColor = color,
            disabledContentColor = TextInverse
        ),
        border = BorderStroke(3.dp, if (glowing) TextInverse else TextInverse.copy(alpha = 0.75f)),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 1.dp,
            disabledElevation = 0.dp
        )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(symbolDrawable(symbol)),
                contentDescription = description,
                modifier = Modifier.size(44.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, letterSpacing = 0.8.sp),
                color = TextInverse,
                maxLines = 1
            )
        }
    }
}
