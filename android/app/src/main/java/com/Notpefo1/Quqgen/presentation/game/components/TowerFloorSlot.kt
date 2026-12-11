package com.Notpefo1.Quqgen.presentation.game.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.theme.PrimaryPink
import com.Notpefo1.Quqgen.core.theme.SurfaceAlt
import com.Notpefo1.Quqgen.core.theme.SurfaceSunken
import com.Notpefo1.Quqgen.core.theme.TextInverse
import com.Notpefo1.Quqgen.core.ui.ribbonColor
import com.Notpefo1.Quqgen.core.ui.symbolDrawable
import com.Notpefo1.Quqgen.core.ui.symbolLabel
import com.Notpefo1.Quqgen.domain.model.Symbol
import com.Notpefo1.Quqgen.presentation.game.SlotState

@Composable
fun TowerFloorSlot(
    symbol: Symbol,
    slotState: SlotState,
    height: Dp,
    pulse: Float,
    shake: Float,
    onHintTap: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ribbon = ribbonColor(symbol)
    val word = stringResource(symbolLabel(symbol))
    val description = when (slotState) {
        SlotState.FILLED -> stringResource(R.string.slot_filled_state, word)
        SlotState.TARGET -> stringResource(R.string.slot_target_state, word)
        SlotState.GHOST -> stringResource(R.string.slot_empty_state)
    }
    val fill = when (slotState) {
        SlotState.FILLED -> Brush.verticalGradient(
            listOf(ribbon.copy(alpha = 0.82f), ribbon)
        )

        SlotState.TARGET -> Brush.verticalGradient(
            listOf(SurfaceSunken, SurfaceSunken.copy(alpha = 0.85f))
        )

        SlotState.GHOST -> Brush.verticalGradient(
            listOf(SurfaceAlt.copy(alpha = 0.55f), SurfaceAlt.copy(alpha = 0.4f))
        )
    }
    val borderColor = when (slotState) {
        SlotState.FILLED -> TextInverse.copy(alpha = 0.9f)
        SlotState.TARGET -> PrimaryPink
        SlotState.GHOST -> SurfaceSunken
    }
    val spriteAlpha = when (slotState) {
        SlotState.FILLED -> 1f
        SlotState.TARGET -> 0.55f
        SlotState.GHOST -> 0.22f
    }
    val shape = RoundedCornerShape(14.dp)
    val interactive = slotState == SlotState.TARGET

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .graphicsLayer {
                translationX = shake
                scaleX = if (interactive) pulse else 1f
                scaleY = if (interactive) pulse else 1f
            }
            .clip(shape)
            .background(fill)
            .border(if (interactive) 2.5.dp else 2.dp, borderColor, shape)
            .then(
                if (interactive) Modifier.clickable(onClick = onHintTap) else Modifier
            )
            .semantics { stateDescription = description },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(symbolDrawable(symbol)),
            contentDescription = null,
            modifier = Modifier
                .height(height - 14.dp)
                .alpha(spriteAlpha),
            contentScale = ContentScale.Fit
        )
    }
}
