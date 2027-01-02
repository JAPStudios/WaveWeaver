package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val WaveWeaverDarkColorScheme = darkColorScheme(
    primary = DocsBlue,
    onPrimary = DocsOnPrimary,
    primaryContainer = DialogSurface,
    onPrimaryContainer = TextPrimary,
    secondary = SurfaceElevated,
    onSecondary = TextPrimary,
    secondaryContainer = BorderMuted,
    onSecondaryContainer = TextPrimary,
    tertiary = StarYellow,
    onTertiary = DocsBackground,
    background = HomeBackground,
    onBackground = TextPrimary,
    surface = DocsBackground,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = HomeBackground,
    surfaceContainerLow = DocsBackground,
    surfaceContainer = SurfaceElevated,
    surfaceContainerHigh = DialogSurface,
    surfaceContainerHighest = BorderMuted,
    outline = BorderMuted,
    outlineVariant = DividerSubtle,
    error = DestructiveRed,
    onError = DestructiveOnError
)

private val WaveWeaverShapes = Shapes(
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(10.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun WaveWeaverTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WaveWeaverDarkColorScheme,
        typography = WaveWeaverTypography,
        shapes = WaveWeaverShapes,
        content = content
    )
}
