package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppGuiLayout
import com.example.data.model.AppThemeStyle

private val SanctuaryParchmentScheme = lightColorScheme(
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
    outlineVariant = SanctuaryBorderGold,
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val CathedralMidnightScheme = darkColorScheme(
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

private val AssisiMeadowScheme = lightColorScheme(
    primary = Color(0xFF2B5B44),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD8EDE0),
    onPrimaryContainer = Color(0xFF103322),
    secondary = Color(0xFFB57C24),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF9E9C6),
    onSecondaryContainer = Color(0xFF442A04),
    tertiary = Color(0xFF6E5035),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF2E2D4),
    onTertiaryContainer = Color(0xFF332010),
    background = Color(0xFFF6F8F2),
    onBackground = Color(0xFF1C271F),
    surface = Color(0xFFFCFDF9),
    onSurface = Color(0xFF1C271F),
    surfaceVariant = Color(0xFFE9EFE4),
    onSurfaceVariant = Color(0xFF48594D),
    outline = Color(0xFFBCC8B8),
    outlineVariant = Color(0xFFDCE4D8),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val GuadalupeRoseScheme = lightColorScheme(
    primary = Color(0xFF7D2E46),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFADCE4),
    onPrimaryContainer = Color(0xFF3F0F20),
    secondary = Color(0xFF1D6A73),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD1EFF2),
    onSecondaryContainer = Color(0xFF0A343A),
    tertiary = Color(0xFFB8862D),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFBF0D5),
    onTertiaryContainer = Color(0xFF452E06),
    background = Color(0xFFFDF6F6),
    onBackground = Color(0xFF2B1920),
    surface = Color(0xFFFFFBFB),
    onSurface = Color(0xFF2B1920),
    surfaceVariant = Color(0xFFF4E6E8),
    onSurfaceVariant = Color(0xFF634850),
    outline = Color(0xFFD7BDC3),
    outlineVariant = Color(0xFFECDCE0),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val VaticanRoyalScheme = lightColorScheme(
    primary = Color(0xFF7C5410),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF9E6B8),
    onPrimaryContainer = Color(0xFF382200),
    secondary = Color(0xFF8C2733),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFADBD9),
    onSecondaryContainer = Color(0xFF420A12),
    tertiary = Color(0xFF25436B),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFDCE7F7),
    onTertiaryContainer = Color(0xFF102542),
    background = Color(0xFFFCF9F0),
    onBackground = Color(0xFF261E14),
    surface = Color(0xFFFFFDF7),
    onSurface = Color(0xFF261E14),
    surfaceVariant = Color(0xFFF2EBD8),
    onSurfaceVariant = Color(0xFF5D503C),
    outline = Color(0xFFD4C6A9),
    outlineVariant = Color(0xFFE9DFCA),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val HighContrastDaylightScheme = lightColorScheme(
    primary = Color(0xFF0A1F44),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD6E4FF),
    onPrimaryContainer = Color(0xFF00112E),
    secondary = Color(0xFF7A4F00),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE7B3),
    onSecondaryContainer = Color(0xFF2E1B00),
    tertiary = Color(0xFF0E4D2F),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFCFF2DD),
    onTertiaryContainer = Color(0xFF042616),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF090D14),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF090D14),
    surfaceVariant = Color(0xFFEBF0F7),
    onSurfaceVariant = Color(0xFF1F2A3A),
    outline = Color(0xFF475569),
    outlineVariant = Color(0xFF94A3B8),
    error = Color(0xFF9B1C1C),
    onError = Color.White,
    errorContainer = Color(0xFFFDE8E8),
    onErrorContainer = Color(0xFF3F0606)
)

private val WebAppHeavenlyGoldScheme = lightColorScheme(
    primary = Color(0xFFA67C2E),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF7E9C8),
    onPrimaryContainer = Color(0xFF3D2A06),
    secondary = Color(0xFF1F3864),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFDCE6F7),
    onSecondaryContainer = Color(0xFF0E1D38),
    tertiary = Color(0xFF54735A),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFDCEBE0),
    onTertiaryContainer = Color(0xFF18301E),
    background = Color(0xFFFAF6EE),
    onBackground = Color(0xFF221C14),
    surface = Color(0xFFFFFDF8),
    onSurface = Color(0xFF221C14),
    surfaceVariant = Color(0xFFF1E8D8),
    onSurfaceVariant = Color(0xFF584E3E),
    outline = Color(0xFFD3C3A3),
    outlineVariant = Color(0xFFE7DAC1),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val WebAppMarianLapisScheme = lightColorScheme(
    primary = Color(0xFF1A438A),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD8E6FF),
    onPrimaryContainer = Color(0xFF0A214A),
    secondary = Color(0xFFC59B43),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFAF0D3),
    onSecondaryContainer = Color(0xFF422F06),
    tertiary = Color(0xFF3B6E7D),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD4EEF6),
    onTertiaryContainer = Color(0xFF0F313B),
    background = Color(0xFFF4F7FC),
    onBackground = Color(0xFF141D2E),
    surface = Color(0xFFFCFDFE),
    onSurface = Color(0xFF141D2E),
    surfaceVariant = Color(0xFFE5ECF7),
    onSurfaceVariant = Color(0xFF435068),
    outline = Color(0xFFB7C5DE),
    outlineVariant = Color(0xFFD6E0F0),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val WebAppMonasticOakScheme = lightColorScheme(
    primary = Color(0xFF5D3F27),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEEDCCB),
    onPrimaryContainer = Color(0xFF2E1B0C),
    secondary = Color(0xFFC28B37),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF8E8C8),
    onSecondaryContainer = Color(0xFF432B06),
    tertiary = Color(0xFF47604A),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFDCE8DE),
    onTertiaryContainer = Color(0xFF182C1B),
    background = Color(0xFFF8F3EC),
    onBackground = Color(0xFF261C15),
    surface = Color(0xFFFFFBF6),
    onSurface = Color(0xFF261C15),
    surfaceVariant = Color(0xFFEDE3D7),
    onSurfaceVariant = Color(0xFF5D4D3F),
    outline = Color(0xFFCBBBA8),
    outlineVariant = Color(0xFFE2D6C8),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val WebAppOliveGardenScheme = lightColorScheme(
    primary = Color(0xFF3A5F43),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD9ECDC),
    onPrimaryContainer = Color(0xFF142E1B),
    secondary = Color(0xFFC49238),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFAECCB),
    onSecondaryContainer = Color(0xFF422D06),
    tertiary = Color(0xFF5A5243),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFEAE5DC),
    onTertiaryContainer = Color(0xFF29241B),
    background = Color(0xFFF4F7F2),
    onBackground = Color(0xFF1B241D),
    surface = Color(0xFFFCFEFB),
    onSurface = Color(0xFF1B241D),
    surfaceVariant = Color(0xFFE5ECE2),
    onSurfaceVariant = Color(0xFF4A594C),
    outline = Color(0xFFBAC7B7),
    outlineVariant = Color(0xFFD7E1D4),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val WebAppRoyalVespersScheme = darkColorScheme(
    primary = Color(0xFFE3B958),
    onPrimary = Color(0xFF1A2238),
    primaryContainer = Color(0xFF2A3E66),
    onPrimaryContainer = Color(0xFFFFF0C8),
    secondary = Color(0xFF9EC3F2),
    onSecondary = Color(0xFF0E1D38),
    secondaryContainer = Color(0xFF1F3358),
    onSecondaryContainer = Color(0xFFDCE9FC),
    tertiary = Color(0xFF9CD1B1),
    onTertiary = Color(0xFF0E341F),
    tertiaryContainer = Color(0xFF1F4531),
    onTertiaryContainer = OliveSageSoft,
    background = Color(0xFF0D172B),
    onBackground = Color(0xFFF5F1E8),
    surface = Color(0xFF13223F),
    onSurface = Color(0xFFF5F1E8),
    surfaceVariant = Color(0xFF1D3054),
    onSurfaceVariant = Color(0xFFC8D3E6),
    outline = Color(0xFF3E5378),
    outlineVariant = Color(0xFF2A3D61),
    error = ErrorWarmDark,
    onError = Color(0xFF601410),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

val LocalKidsCartoonMode = androidx.compose.runtime.compositionLocalOf { false }

private val CartoonKidsScheme = lightColorScheme(
    primary = Color(0xFFFF5E7E),          // Joyful Bubblegum Coral
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE4EC),
    onPrimaryContainer = Color(0xFF241E4E),
    secondary = Color(0xFFFFA800),        // Sunshine Gold
    onSecondary = Color(0xFF241E4E),
    secondaryContainer = Color(0xFFFFF0B8),
    onSecondaryContainer = Color(0xFF241E4E),
    tertiary = Color(0xFF0EA5E9),         // Bright Sky Blue
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE0F5FF),
    onTertiaryContainer = Color(0xFF172554),
    background = Color(0xFFFFF9E6),       // Sunny Cream Storybook Canvas
    onBackground = Color(0xFF241E4E),     // Crisp Deep Storybook Indigo Ink
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF241E4E),
    surfaceVariant = Color(0xFFE6F7FF),   // Soft Sky Card Tint
    onSurfaceVariant = Color(0xFF473F78),
    outline = Color(0xFF2D2A5E),          // Chunky Cartoon Ink Outline
    outlineVariant = Color(0xFF7DD3FC),
    error = Color(0xFFE11D48),
    onError = Color.White,
    errorContainer = Color(0xFFFFE4E6),
    onErrorContainer = Color(0xFF4C0519)
)

val CartoonKidsShapes = Shapes(
    small = RoundedCornerShape(18.dp),
    medium = RoundedCornerShape(26.dp),
    large = RoundedCornerShape(34.dp)
)

val SacredShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp)
)

private fun scaledTypography(base: Typography, scale: Float): Typography {
    if (scale == 1.0f) return base
    return Typography(
        displayLarge = base.displayLarge.copy(fontSize = (base.displayLarge.fontSize.value * scale).sp, lineHeight = (base.displayLarge.lineHeight.value * scale).sp),
        displayMedium = base.displayMedium.copy(fontSize = (base.displayMedium.fontSize.value * scale).sp, lineHeight = (base.displayMedium.lineHeight.value * scale).sp),
        displaySmall = base.displaySmall.copy(fontSize = (base.displaySmall.fontSize.value * scale).sp, lineHeight = (base.displaySmall.lineHeight.value * scale).sp),
        headlineLarge = base.headlineLarge.copy(fontSize = (base.headlineLarge.fontSize.value * scale).sp, lineHeight = (base.headlineLarge.lineHeight.value * scale).sp),
        headlineMedium = base.headlineMedium.copy(fontSize = (base.headlineMedium.fontSize.value * scale).sp, lineHeight = (base.headlineMedium.lineHeight.value * scale).sp),
        headlineSmall = base.headlineSmall.copy(fontSize = (base.headlineSmall.fontSize.value * scale).sp, lineHeight = (base.headlineSmall.lineHeight.value * scale).sp),
        titleLarge = base.titleLarge.copy(fontSize = (base.titleLarge.fontSize.value * scale).sp, lineHeight = (base.titleLarge.lineHeight.value * scale).sp),
        titleMedium = base.titleMedium.copy(fontSize = (base.titleMedium.fontSize.value * scale).sp, lineHeight = (base.titleMedium.lineHeight.value * scale).sp),
        titleSmall = base.titleSmall.copy(fontSize = (base.titleSmall.fontSize.value * scale).sp, lineHeight = (base.titleSmall.lineHeight.value * scale).sp),
        bodyLarge = base.bodyLarge.copy(fontSize = (base.bodyLarge.fontSize.value * scale).sp, lineHeight = (base.bodyLarge.lineHeight.value * scale).sp),
        bodyMedium = base.bodyMedium.copy(fontSize = (base.bodyMedium.fontSize.value * scale).sp, lineHeight = (base.bodyMedium.lineHeight.value * scale).sp),
        bodySmall = base.bodySmall.copy(fontSize = (base.bodySmall.fontSize.value * scale).sp, lineHeight = (base.bodySmall.lineHeight.value * scale).sp),
        labelLarge = base.labelLarge.copy(fontSize = (base.labelLarge.fontSize.value * scale).sp, lineHeight = (base.labelLarge.lineHeight.value * scale).sp),
        labelMedium = base.labelMedium.copy(fontSize = (base.labelMedium.fontSize.value * scale).sp, lineHeight = (base.labelMedium.lineHeight.value * scale).sp),
        labelSmall = base.labelSmall.copy(fontSize = (base.labelSmall.fontSize.value * scale).sp, lineHeight = (base.labelSmall.lineHeight.value * scale).sp)
    )
}

@Composable
fun SacredLightTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    themeStyle: AppThemeStyle = AppThemeStyle.SANCTUARY_PARCHMENT,
    guiLayout: AppGuiLayout = AppGuiLayout.FULL_SANCTUARY,
    kidsCartoonMode: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (kidsCartoonMode) {
        CartoonKidsScheme
    } else {
        when (themeStyle) {
            AppThemeStyle.SANCTUARY_PARCHMENT -> if (darkTheme) CathedralMidnightScheme else SanctuaryParchmentScheme
            AppThemeStyle.CATHEDRAL_MIDNIGHT -> CathedralMidnightScheme
            AppThemeStyle.ASSISI_MEADOW -> AssisiMeadowScheme
            AppThemeStyle.GUADALUPE_ROSE -> GuadalupeRoseScheme
            AppThemeStyle.VATICAN_ROYAL -> VaticanRoyalScheme
            AppThemeStyle.HIGH_CONTRAST_DAYLIGHT -> HighContrastDaylightScheme
            AppThemeStyle.WEBAPP_HEAVENLY_GOLD -> WebAppHeavenlyGoldScheme
            AppThemeStyle.WEBAPP_MARIAN_LAPIS -> WebAppMarianLapisScheme
            AppThemeStyle.WEBAPP_MONASTIC_OAK -> WebAppMonasticOakScheme
            AppThemeStyle.WEBAPP_OLIVE_GARDEN -> WebAppOliveGardenScheme
            AppThemeStyle.WEBAPP_ROYAL_VESPERS -> WebAppRoyalVespersScheme
        }
    }
    val typographyScale = when {
        kidsCartoonMode -> 1.07f
        guiLayout == AppGuiLayout.SIMPLE_CALM -> 1.12f
        guiLayout == AppGuiLayout.COMPACT_SCHOLAR -> 0.94f
        else -> 1.0f
    }
    val shapes = when {
        kidsCartoonMode -> CartoonKidsShapes
        guiLayout == AppGuiLayout.SIMPLE_CALM -> Shapes(
            small = RoundedCornerShape(16.dp),
            medium = RoundedCornerShape(24.dp),
            large = RoundedCornerShape(32.dp)
        )
        guiLayout == AppGuiLayout.COMPACT_SCHOLAR -> Shapes(
            small = RoundedCornerShape(8.dp),
            medium = RoundedCornerShape(12.dp),
            large = RoundedCornerShape(18.dp)
        )
        else -> SacredShapes
    }
    androidx.compose.runtime.CompositionLocalProvider(LocalKidsCartoonMode provides kidsCartoonMode) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = scaledTypography(Typography, typographyScale),
            shapes = shapes,
            content = content
        )
    }
}
