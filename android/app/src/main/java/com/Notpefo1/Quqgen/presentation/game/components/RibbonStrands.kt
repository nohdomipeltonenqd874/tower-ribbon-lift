package com.Notpefo1.Quqgen.presentation.game.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.Notpefo1.Quqgen.core.ui.ribbonColor
import com.Notpefo1.Quqgen.domain.model.Symbol

@Composable
fun RibbonStrands(
    order: List<Symbol>,
    pulled: Symbol?,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val count = order.size.coerceAtLeast(1)
        order.forEachIndexed { index, symbol ->
            val taut = symbol == pulled
            val x = size.width * (index + 0.5f) / count
            val bend = if (taut) 8f else 42f
            val path = Path()
            path.moveTo(x, 0f)
            path.cubicTo(
                x + bend,
                size.height * 0.34f,
                x - bend,
                size.height * 0.68f,
                x,
                size.height
            )
            drawPath(
                path = path,
                color = ribbonColor(symbol).copy(alpha = if (taut) 0.55f else 0.2f),
                style = Stroke(width = 9.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}
