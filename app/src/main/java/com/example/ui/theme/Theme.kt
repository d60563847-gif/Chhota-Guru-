package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

// Intentionally light-only pastel theme matching the Chhota Guru kids UI brief (zero dark themes).
private val ChhotaGuruColorScheme = lightColorScheme(
    primary = SkyBlue,
    onPrimary = CardWhite,
    primaryContainer = SkyBlueSoft,
    onPrimaryContainer = SkyBlueDark,
    secondary = SunnyYellow,
    onSecondary = InkDark,
    secondaryContainer = SunnyYellowSoft,
    onSecondaryContainer = SunnyYellowDark,
    tertiary = LeafGreen,
    onTertiary = CardWhite,
    tertiaryContainer = LeafGreenSoft,
    onTertiaryContainer = LeafGreenDark,
    background = CreamBackground,
    onBackground = InkDark,
    surface = CardWhite,
    onSurface = InkDark,
    surfaceVariant = SkyTintBackground,
    onSurfaceVariant = InkMedium,
    outline = SoftBorder,
)

val ChhotaGuruShapes = Shapes(
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(24.dp),
    large = RoundedCornerShape(32.dp),
    extraLarge = RoundedCornerShape(40.dp),
)

@Composable
fun ChhotaGuruTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ChhotaGuruColorScheme,
        typography = ChhotaGuruTypography,
        shapes = ChhotaGuruShapes,
        content = content,
    )
}
