package com.Notpefo1.Quqgen.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val CandySweetScheme = lightColorScheme(
    primary = PrimaryPink,
    onPrimary = TextInverse,
    primaryContainer = SurfaceSunken,
    onPrimaryContainer = TextPrimary,
    secondary = SecondaryOrchid,
    onSecondary = TextInverse,
    secondaryContainer = SurfaceAlt,
    onSecondaryContainer = TextPrimary,
    tertiary = RibbonStar,
    onTertiary = TextPrimary,
    background = BackgroundBase,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceAlt,
    onSurfaceVariant = TextSecondary,
    outline = SurfaceSunken,
    outlineVariant = SurfaceAlt,
    error = RibbonHeart,
    onError = TextInverse
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CandySweetScheme,
        typography = AppTypography,
        content = content
    )
}
