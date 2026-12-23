package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = MarianIndigo,
    onPrimary = Color.White,
    primaryContainer = MarianSkySoft,
    onPrimaryContainer = MarianIndigoDark,
    secondary = CandleGold,
    onSecondary = Color.White,
    secondaryContainer = CandleGoldLight,
    onSecondaryContainer = Color(0xFF473008),
    tertiary = OliveSage,
    onTertiary = Color.White,
    tertiaryContainer = OliveSageSoft,
    onTertiaryContainer = Color(0xFF173625),
    background = ParchmentCanvas,
    onBackground = InkDeep,
    surface = ParchmentSurface,
    onSurface = InkDeep,
    surfaceVariant = ParchmentVariant,
    onSurfaceVariant = InkMuted,
    outline = ParchmentOutline,
    outlineVariant = Color(0xFFE6DDD0),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFA9C7EB),
    onPrimary = MarianIndigoDark,
    primaryContainer = Color(0xFF25446E),
    onPrimaryContainer = MarianSkySoft,
    secondary = CandleGoldGlow,
    onSecondary = Color(0xFF3E2904),
    secondaryContainer = Color(0xFF563B0A),
    onSecondaryContainer = CandleGoldLight,
    tertiary = Color(0xFF9CD1B1),
    onTertiary = Color(0xFF0E341F),
    tertiaryContainer = Color(0xFF224B34),
    onTertiaryContainer = OliveSageSoft,
    background = NightCanvas,
    onBackground = NightInk,
    surface = NightSurface,
    onSurface = NightInk,
    surfaceVariant = NightVariant,
    onSurfaceVariant = NightInkMuted,
    outline = NightOutline,
    outlineVariant = Color(0xFF2B3A54),
    error = ErrorWarmDark,
    onError = Color(0xFF601410),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

val SacredShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp)
)

@Composable
fun SacredLightTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = SacredShapes,
        content = content
    )
}
