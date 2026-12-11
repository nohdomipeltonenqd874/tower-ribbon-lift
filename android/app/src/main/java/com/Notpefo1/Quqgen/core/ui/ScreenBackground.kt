package com.Notpefo1.Quqgen.core.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.theme.BackgroundBase

@Composable
fun ScreenBackground(
    overlay: Brush,
    modifier: Modifier = Modifier,
    imageAlpha: Float = 1f,
    content: @Composable BoxScope.() -> Unit
) {
    Box(modifier = modifier.fillMaxSize().background(BackgroundBase)) {
        Image(
            painter = painterResource(R.drawable.bg_game),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().alpha(imageAlpha),
            contentScale = ContentScale.Crop
        )
        Box(modifier = Modifier.fillMaxSize().background(overlay))
        content()
    }
}
