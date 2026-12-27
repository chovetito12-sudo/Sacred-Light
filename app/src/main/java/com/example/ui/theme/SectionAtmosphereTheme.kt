package com.example.ui.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Church
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.Museum
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Distinct full-section visual atmospheres so every major part of Sacred Light feels like
 * stepping into a lovingly crafted physical sanctuary:
 *  - [CATHEDRAL_MUSEUM_LIBRARY]: Gilded limestone cathedral nave, museum brass & illuminated archive
 *  - [CARTOONY_KIDS_GARDEN]: Joyful sunlit storybook meadow, fluffy clouds, rainbow sky & playful shapes
 *  - [COZY_LIBRARY_JOURNAL]: Warm mahogany study desk, lined cream vellum notebook & reading lamp glow
 *  - [MAJESTIC_CREATION_EARTH]: Alpine dawn, forest canopy, living oceans & starry heavens — God's Common Home
 */
enum class SectionAtmosphere(
    val tagKey: String,
    val badgeEn: String,
    val badgeEs: String,
    val mottoEn: String,
    val mottoEs: String
) {
    CATHEDRAL_MUSEUM_LIBRARY(
        tagKey = "cathedral_museum_library",
        badgeEn = "Cathedral Treasury • Museum & Illuminated Library",
        badgeEs = "Tesoro Catedralicio • Museo y Biblioteca Iluminada",
        mottoEn = "Step inside the sacred gallery of Scripture, Saints, Relics, Manuscripts & Music",
        mottoEs = "Entra en la galería sagrada de Escritura, Santos, Reliquias, Manuscritos y Música"
    ),
    CARTOONY_KIDS_GARDEN(
        tagKey = "cartoony_kids_garden",
        badgeEn = "Storybook Kids Garden • Bright, Playful & Joyful",
        badgeEs = "Jardín Infantil de Cuento • Alegre, Colorido y Seguro",
        mottoEn = "Sunlit adventures, cartoon games, bouncing-ball songs & kind little prayers!",
        mottoEs = "¡Aventuras soleadas, juegos de caricatura, cantos alegres y dulces oraciones!"
    ),
    COZY_LIBRARY_JOURNAL(
        tagKey = "cozy_library_journal",
        badgeEn = "Private Scriptorium & Faith Library",
        badgeEs = "Scriptorium Privado y Biblioteca de Fe",
        mottoEn = "A quiet wooden reading desk for personal reflections, prayers & saved treasures",
        mottoEs = "Un tranquilo escritorio de biblioteca para reflexiones, oraciones y tesoros guardados"
    ),
    MAJESTIC_CREATION_EARTH(
        tagKey = "majestic_creation_earth",
        badgeEn = "God's Majestic Creation • Our Common Home",
        badgeEs = "La Majestuosa Creación de Dios • Nuestra Casa Común",
        mottoEn = "“The heavens declare the glory of God; the earth is full of His loving handiwork.” — Psalm 19:1",
        mottoEs = "«Los cielos proclaman la gloria de Dios; toda la tierra refleja su amor.» — Salmo 19:1"
    ),
    GUADALUPE_CATECHISM(
        tagKey = "guadalupe_catechism",
        badgeEn = "Tepeyac Sanctuary • Our Lady of Guadalupe Catechism",
        badgeEs = "Santuario del Tepeyac • Catecismo con la Virgen de Guadalupe",
        mottoEn = "“Am I not here, who am your Mother?” — Tepeyac Starlight, Roses & Living Faith",
        mottoEs = "«¿No estoy yo aquí, que soy tu Madre?» — Estrellas del Tepeyac, Rosas y Fe Viva"
    ),
    THERESE_HOMESCHOOL(
        tagKey = "therese_homeschool",
        badgeEn = "Little Flower Academy • Saint Thérèse Homeschool",
        badgeEs = "Academia Florecita • Escuela en Casa con Santa Teresita",
        mottoEn = "“Do small lessons with great love — a shower of roses for curious young minds!”",
        mottoEs = "«Haz pequeñas lecciones con gran amor — ¡una lluvia de rosas para aprender con alegría!»"
    ),
    BRIDGET_NORDIC_HOME(
        tagKey = "bridget_nordic_home",
        badgeEn = "Nordic Hearth & Home • Saint Bridget of Sweden",
        badgeEs = "Hogar y Fogón Nórdico • Santa Brígida de Suecia",
        mottoEn = "Warmth, hospitality, wholesome skills & self-sufficient peace for every family roof",
        mottoEs = "Calidez, hospitalidad, oficios sanos y paz autosuficiente bajo el techo familiar"
    ),
    ODILIA_CLARE_CATHEDRAL_LIBRARY(
        tagKey = "odilia_clare_cathedral_library",
        badgeEn = "Cathedral Illuminated Library • St. Odilia & St. Clare",
        badgeEs = "Biblioteca Catedralicia Iluminada • Santa Odilia y Santa Clara",
        mottoEn = "Cathedral timber arches, radiant manuscripts & timeless books preserved for quiet study",
        mottoEs = "Arcos de catedral, manuscritos iluminados y libros eternos para lectura serena"
    ),
    LABRE_PILGRIM_EARTH(
        tagKey = "labre_pilgrim_earth",
        badgeEn = "Creation & Pilgrim Earth • Saint Benedict Joseph Labre",
        badgeEs = "Creación y Tierra Peregrina • San José Benito Labre",
        mottoEn = "God's majestic forests, clean waters & living Earth tended with humble pilgrim love",
        mottoEs = "Bosques majestuosos, aguas limpias y Tierra viva cuidados con humilde amor peregrino"
    ),
    MAGDALENE_CATHEDRAL_MUSEUM(
        tagKey = "magdalene_cathedral_museum",
        badgeEn = "Cathedral Art & Relics Gallery • Saint Mary Magdalene",
        badgeEs = "Galería Catedralicia de Arte y Reliquias • Santa María Magdalena",
        mottoEn = "Gilded museum vaults, sacred paintings, statues & relics honoring Resurrection beauty",
        mottoEs = "Bóvedas doradas de museo, pinturas, esculturas y reliquias que honran la belleza sagrada"
    ),
    HEAVENLY_ANGELS_SANCTUARY(
        tagKey = "heavenly_angels_sanctuary",
        badgeEn = "Heavenly Angels Sanctuary • Nine Choirs & Messengers",
        badgeEs = "Santuario Celestial de los Ángeles • Nueve Coros y Mensajeros",
        mottoEn = "“For He will command His angels concerning you to guard you in all your ways.” — Psalm 91:11",
        mottoEs = "«Pues Él ordenará a sus ángeles que te guarden en todos tus caminos.» — Salmo 91:11"
    )
}

// ============================================================================
// 1. CATHEDRAL / MUSEUM / LIBRARY PALETTES (Treasury)
// ============================================================================
private val CathedralMuseumLightScheme = lightColorScheme(
    primary = Color(0xFF6B4423),           // Cathedral bronze & aged oak
    onPrimary = Color(0xFFFFFDF8),
    primaryContainer = Color(0xFFF3E4C8),  // Illuminated gold parchment
    onPrimaryContainer = Color(0xFF331C08),
    secondary = Color(0xFF9C6D18),         // Burnished museum gold leaf
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF9EBC8),
    onSecondaryContainer = Color(0xFF3D2700),
    tertiary = Color(0xFF28466E),          // Stained-glass Chartres sapphire
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFDCE7F7),
    onTertiaryContainer = Color(0xFF102442),
    background = Color(0xFFF6EFE0),        // Warm cathedral limestone parchment
    onBackground = Color(0xFF231A12),
    surface = Color(0xFFFFFBF2),           // Illuminated vellum card
    onSurface = Color(0xFF231A12),
    surfaceVariant = Color(0xFFEDE2CC),
    onSurfaceVariant = Color(0xFF574736),
    outline = Color(0xFFCBB692),
    outlineVariant = Color(0xFFE3D5BC),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val CathedralMuseumDarkScheme = darkColorScheme(
    primary = Color(0xFFE5BE72),           // Candlelit gold filigree
    onPrimary = Color(0xFF362205),
    primaryContainer = Color(0xFF4D3417),
    onPrimaryContainer = Color(0xFFFBE9C2),
    secondary = Color(0xFFD5A668),
    onSecondary = Color(0xFF362004),
    secondaryContainer = Color(0xFF4A3219),
    onSecondaryContainer = Color(0xFFF5E2C4),
    tertiary = Color(0xFF97BEEB),          // Evening stained glass blue
    onTertiary = Color(0xFF0E294A),
    tertiaryContainer = Color(0xFF1F3C63),
    onTertiaryContainer = Color(0xFFDCEBFF),
    background = Color(0xFF16110D),        // Candlelit cathedral stone nave
    onBackground = Color(0xFFF4ECDF),
    surface = Color(0xFF211A14),
    onSurface = Color(0xFFF4ECDF),
    surfaceVariant = Color(0xFF30261D),
    onSurfaceVariant = Color(0xFFD0C0AC),
    outline = Color(0xFF6B5843),
    outlineVariant = Color(0xFF3F3226),
    error = ErrorWarmDark,
    onError = Color(0xFF601410),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

// ============================================================================
// 2. CARTOONY STORYBOOK KIDS GARDEN PALETTES (KidsStoriesScreen)
// ============================================================================
private val CartoonyKidsLightScheme = lightColorScheme(
    primary = Color(0xFF1677D9),           // Bright storybook sky blue
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD3ECFF),
    onPrimaryContainer = Color(0xFF083260),
    secondary = Color(0xFFE07A00),         // Sunny marigold tangerine
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFEAB8),
    onSecondaryContainer = Color(0xFF4A2500),
    tertiary = Color(0xFF168A47),          // Cheerful meadow emerald
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFD2F7DE),
    onTertiaryContainer = Color(0xFF083B1D),
    background = Color(0xFFEBF7FF),        // Sunny sky canvas
    onBackground = Color(0xFF142438),
    surface = Color(0xFFFFFFFF),           // Crisp storybook page card
    onSurface = Color(0xFF142438),
    surfaceVariant = Color(0xFFFFF4D4),    // Warm buttercup highlight
    onSurfaceVariant = Color(0xFF3F5168),
    outline = Color(0xFF8CC4F5),
    outlineVariant = Color(0xFFCAE5FC),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val CartoonyKidsDarkScheme = darkColorScheme(
    primary = Color(0xFF7CD0FF),           // Starlit storybook blue
    onPrimary = Color(0xFF053152),
    primaryContainer = Color(0xFF164A7A),
    onPrimaryContainer = Color(0xFFD8F1FF),
    secondary = Color(0xFFFFD063),         // Smiling moon gold
    onSecondary = Color(0xFF422A00),
    secondaryContainer = Color(0xFF5D3F08),
    onSecondaryContainer = Color(0xFFFFECC2),
    tertiary = Color(0xFF6FE6A3),          // Firefly meadow green
    onTertiary = Color(0xFF063A1F),
    tertiaryContainer = Color(0xFF155433),
    onTertiaryContainer = Color(0xFFD3FAE3),
    background = Color(0xFF0F1D36),        // Cozy bedtime storybook night sky
    onBackground = Color(0xFFF0F7FF),
    surface = Color(0xFF182A4A),
    onSurface = Color(0xFFF0F7FF),
    surfaceVariant = Color(0xFF23395F),
    onSurfaceVariant = Color(0xFFC2D7F2),
    outline = Color(0xFF4E72A3),
    outlineVariant = Color(0xFF2B446E),
    error = ErrorWarmDark,
    onError = Color(0xFF601410),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

// ============================================================================
// 3. COZY LIBRARY JOURNAL PALETTES (JournalScreen)
// ============================================================================
private val CozyLibraryLightScheme = lightColorScheme(
    primary = Color(0xFF5C3820),           // Mahogany bookshelf walnut
    onPrimary = Color(0xFFFFFBF4),
    primaryContainer = Color(0xFFEBD9C3),  // Antique bookcloth cream
    onPrimaryContainer = Color(0xFF2D1708),
    secondary = Color(0xFF8B5627),         // Leather-bound spine cognac
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF5E5CE),
    onSecondaryContainer = Color(0xFF3E2208),
    tertiary = Color(0xFF2B5943),          // Classic green library banker's lamp
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFD5EBE0),
    onTertiaryContainer = Color(0xFF0E3020),
    background = Color(0xFFF4ECDE),        // Warm study vellum paper
    onBackground = Color(0xFF241A12),
    surface = Color(0xFFFFFBF2),           // Cream journal sheet
    onSurface = Color(0xFF241A12),
    surfaceVariant = Color(0xFFE8DAC4),
    onSurfaceVariant = Color(0xFF594737),
    outline = Color(0xFFC2AC8F),
    outlineVariant = Color(0xFFDFD0B9),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val CozyLibraryDarkScheme = darkColorScheme(
    primary = Color(0xFFE0BC8E),           // Reading-lamp warm parchment
    onPrimary = Color(0xFF361F09),
    primaryContainer = Color(0xFF4E331A),
    onPrimaryContainer = Color(0xFFF6E6D0),
    secondary = Color(0xFFCFA16E),
    onSecondary = Color(0xFF361F07),
    secondaryContainer = Color(0xFF4A311A),
    onSecondaryContainer = Color(0xFFF4DFC5),
    tertiary = Color(0xFF84CAA4),          // Soft library lamp emerald
    onTertiary = Color(0xFF0A331F),
    tertiaryContainer = Color(0xFF1D4D35),
    onTertiaryContainer = Color(0xFFD5F4E3),
    background = Color(0xFF17120E),        // Walnut wood study at dusk
    onBackground = Color(0xFFF3EBDF),
    surface = Color(0xFF231C16),
    onSurface = Color(0xFFF3EBDF),
    surfaceVariant = Color(0xFF322820),
    onSurfaceVariant = Color(0xFFD1C1AF),
    outline = Color(0xFF6A5643),
    outlineVariant = Color(0xFF3F3227),
    error = ErrorWarmDark,
    onError = Color(0xFF601410),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

// ============================================================================
// 4. GOD'S MAJESTIC CREATION EARTH PALETTES (Earth Hub / Earth Tab / Earth News)
// ============================================================================
private val MajesticEarthLightScheme = lightColorScheme(
    primary = Color(0xFF136348),           // Deep forest cedar emerald
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFCAEFE0),  // Sunlit canopy mist
    onPrimaryContainer = Color(0xFF053322),
    secondary = Color(0xFF0D718C),         // Living ocean & mountain river teal
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFCDEEF6),
    onSecondaryContainer = Color(0xFF043340),
    tertiary = Color(0xFFB37819),          // Sunrise over creation gold
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFBEBC7),
    onTertiaryContainer = Color(0xFF3E2600),
    background = Color(0xFFEAF6F1),        // Morning mountain mist
    onBackground = Color(0xFF11261E),
    surface = Color(0xFFF9FEFB),           // Pure botanical leaf-white
    onSurface = Color(0xFF11261E),
    surfaceVariant = Color(0xFFDCEEE6),
    onSurfaceVariant = Color(0xFF3B5A4E),
    outline = Color(0xFF8CC1AC),
    outlineVariant = Color(0xFFC7E4D8),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val MajesticEarthDarkScheme = darkColorScheme(
    primary = Color(0xFF73E2B5),           // Aurora emerald light
    onPrimary = Color(0xFF033824),
    primaryContainer = Color(0xFF114F38),
    onPrimaryContainer = Color(0xFFCAF7E3),
    secondary = Color(0xFF6EDCF2),         // Starlit ocean shimmer
    onSecondary = Color(0xFF033540),
    secondaryContainer = Color(0xFF124D5C),
    onSecondaryContainer = Color(0xFFCDF5FD),
    tertiary = Color(0xFFFAD170),          // Creation dawn starlight
    onTertiary = Color(0xFF3E2800),
    tertiaryContainer = Color(0xFF593B08),
    onTertiaryContainer = Color(0xFFFFECC2),
    background = Color(0xFF0A1A16),        // Starlit alpine valley night
    onBackground = Color(0xFFE9F6F0),
    surface = Color(0xFF112822),
    onSurface = Color(0xFFE9F6F0),
    surfaceVariant = Color(0xFF1A3830),
    onSurfaceVariant = Color(0xFFB6D4C7),
    outline = Color(0xFF427362),
    outlineVariant = Color(0xFF23473C),
    error = ErrorWarmDark,
    onError = Color(0xFF601410),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

// ============================================================================
// 5. BESPOKE V27 LIAISON PALETTES (Tepeyac, Little Flower, Nordic Hearth, Cathedral Library/Museum, Pilgrim Earth)
// ============================================================================
private val GuadalupeCatechismLightScheme = lightColorScheme(
    primary = Color(0xFF0E6466),           // Tepeyac Tilma jade-teal
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD6F1EE),
    onPrimaryContainer = Color(0xFF063436),
    secondary = Color(0xFFB43B5C),         // Castilian rose crimson
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFDCE5),
    onSecondaryContainer = Color(0xFF4A0E22),
    tertiary = Color(0xFFB8861A),          // Starlight sunburst gold
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFDF0CA),
    onTertiaryContainer = Color(0xFF3E2B00),
    background = Color(0xFFF6F9F7),
    onBackground = Color(0xFF142424),
    surface = Color(0xFFFFFDF9),
    onSurface = Color(0xFF142424),
    surfaceVariant = Color(0xFFE4EFEA),
    onSurfaceVariant = Color(0xFF3B5352),
    outline = Color(0xFF8AB5B0),
    outlineVariant = Color(0xFFC9DFDB),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val GuadalupeCatechismDarkScheme = darkColorScheme(
    primary = Color(0xFF72D4CF),
    onPrimary = Color(0xFF053334),
    primaryContainer = Color(0xFF0D4E50),
    onPrimaryContainer = Color(0xFFD4F4F1),
    secondary = Color(0xFFFFA9BF),
    onSecondary = Color(0xFF561028),
    secondaryContainer = Color(0xFF7E223F),
    onSecondaryContainer = Color(0xFFFFDCE5),
    tertiary = Color(0xFFF1CA6E),
    onTertiary = Color(0xFF402C00),
    tertiaryContainer = Color(0xFF5C4200),
    onTertiaryContainer = Color(0xFFFDF0CA),
    background = Color(0xFF0B191A),
    onBackground = Color(0xFFE7F3F1),
    surface = Color(0xFF122324),
    onSurface = Color(0xFFE7F3F1),
    surfaceVariant = Color(0xFF1E3334),
    onSurfaceVariant = Color(0xFFB3CCC9),
    outline = Color(0xFF4C7270),
    outlineVariant = Color(0xFF284344),
    error = ErrorWarmDark,
    onError = Color(0xFF5A1616),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

private val ThereseHomeschoolLightScheme = lightColorScheme(
    primary = Color(0xFFB8436A),           // Little Flower rose
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFDFE8),
    onPrimaryContainer = Color(0xFF480E23),
    secondary = Color(0xFFC98B1C),         // Sunlit petal gold
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFF0C7),
    onSecondaryContainer = Color(0xFF412B00),
    tertiary = Color(0xFF2D7D6E),          // Garden leaf sage
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFD6F3EA),
    onTertiaryContainer = Color(0xFF0B3A32),
    background = Color(0xFFFFF7F8),
    onBackground = Color(0xFF2B181E),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF2B181E),
    surfaceVariant = Color(0xFFFCE9EE),
    onSurfaceVariant = Color(0xFF674750),
    outline = Color(0xFFD8A4B3),
    outlineVariant = Color(0xFFF2CED8),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val ThereseHomeschoolDarkScheme = darkColorScheme(
    primary = Color(0xFFFFA9C2),
    onPrimary = Color(0xFF561229),
    primaryContainer = Color(0xFF7D2545),
    onPrimaryContainer = Color(0xFFFFDFE8),
    secondary = Color(0xFFF6CB6D),
    onSecondary = Color(0xFF432C00),
    secondaryContainer = Color(0xFF614200),
    onSecondaryContainer = Color(0xFFFFF0C7),
    tertiary = Color(0xFF83DBC8),
    onTertiary = Color(0xFF07382F),
    tertiaryContainer = Color(0xFF17554A),
    onTertiaryContainer = Color(0xFFD6F3EA),
    background = Color(0xFF1D1115),
    onBackground = Color(0xFFF8E8EC),
    surface = Color(0xFF28181D),
    onSurface = Color(0xFFF8E8EC),
    surfaceVariant = Color(0xFF39232A),
    onSurfaceVariant = Color(0xFFD8B8C1),
    outline = Color(0xFF7D5561),
    outlineVariant = Color(0xFF4A2E37),
    error = ErrorWarmDark,
    onError = Color(0xFF5A1616),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

private val BridgetNordicHomeLightScheme = lightColorScheme(
    primary = Color(0xFF8C3B2B),           // Swedish hearth timber & clay
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFBE1D6),
    onPrimaryContainer = Color(0xFF3E1208),
    secondary = Color(0xFF2E5A7B),         // Nordic flax-blue linen
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD8EBFA),
    onSecondaryContainer = Color(0xFF0E2C42),
    tertiary = Color(0xFFB37D1E),          // Beeswax candle amber
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFAECC7),
    onTertiaryContainer = Color(0xFF3E2800),
    background = Color(0xFFFAF5EC),        // Warm Nordic birch linen
    onBackground = Color(0xFF271C15),
    surface = Color(0xFFFFFDF8),
    onSurface = Color(0xFF271C15),
    surfaceVariant = Color(0xFFF0E5D4),
    onSurfaceVariant = Color(0xFF5E4A3C),
    outline = Color(0xFFC8AE92),
    outlineVariant = Color(0xFFE5D7C3),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val BridgetNordicHomeDarkScheme = darkColorScheme(
    primary = Color(0xFFF2A490),
    onPrimary = Color(0xFF4A160B),
    primaryContainer = Color(0xFF6B281B),
    onPrimaryContainer = Color(0xFFFBE1D6),
    secondary = Color(0xFF9AC9EE),
    onSecondary = Color(0xFF0C2E47),
    secondaryContainer = Color(0xFF1C4666),
    onSecondaryContainer = Color(0xFFD8EBFA),
    tertiary = Color(0xFFEEC570),
    onTertiary = Color(0xFF3D2700),
    tertiaryContainer = Color(0xFF5A3D00),
    onTertiaryContainer = Color(0xFFFAECC7),
    background = Color(0xFF1B1410),
    onBackground = Color(0xFFF3E9DE),
    surface = Color(0xFF261C17),
    onSurface = Color(0xFFF3E9DE),
    surfaceVariant = Color(0xFF362922),
    onSurfaceVariant = Color(0xFFD1BFAE),
    outline = Color(0xFF7B6352),
    outlineVariant = Color(0xFF47362D),
    error = ErrorWarmDark,
    onError = Color(0xFF5A1616),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

private val OdiliaClareLibraryLightScheme = CathedralMuseumLightScheme.copy(
    primary = Color(0xFF294670),           // Illuminated cathedral sapphire
    primaryContainer = Color(0xFFDCE7F9),
    onPrimaryContainer = Color(0xFF102444),
    secondary = Color(0xFF9C6D18),         // Illuminated gold leaf
    background = Color(0xFFF5EFE2)         // Warm cathedral parchment
)

private val OdiliaClareLibraryDarkScheme = CathedralMuseumDarkScheme.copy(
    primary = Color(0xFFA8C7F6),
    primaryContainer = Color(0xFF1C3559),
    onPrimaryContainer = Color(0xFFDCE7F9)
)

private val MagdaleneMuseumLightScheme = CathedralMuseumLightScheme.copy(
    primary = Color(0xFF7B2435),           // Venetian museum crimson
    primaryContainer = Color(0xFFF8DCE1),
    onPrimaryContainer = Color(0xFF3B0914),
    secondary = Color(0xFFA27219),         // Gilded reliquary gold
    background = Color(0xFFF7EFE3)         // Alabaster cathedral gallery
)

private val MagdaleneMuseumDarkScheme = CathedralMuseumDarkScheme.copy(
    primary = Color(0xFFF2A4B4),
    primaryContainer = Color(0xFF5C1726),
    onPrimaryContainer = Color(0xFFF8DCE1)
)

private val HeavenlyAngelsLightScheme = lightColorScheme(
    primary = Color(0xFF2B5B9E),           // Celestial sky sapphire
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDFEEFF),  // Luminous heaven cloud blue
    onPrimaryContainer = Color(0xFF0C274E),
    secondary = Color(0xFFC19225),         // Halo spun gold
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFF2CE),
    onSecondaryContainer = Color(0xFF422D00),
    tertiary = Color(0xFF6B5B95),          // Seraphic twilight amethyst
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFECE6FA),
    onTertiaryContainer = Color(0xFF281C46),
    background = Color(0xFFF6F9FF),        // Pearlescent cloud alabaster
    onBackground = Color(0xFF162033),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF162033),
    surfaceVariant = Color(0xFFE7EFFA),
    onSurfaceVariant = Color(0xFF43536B),
    outline = Color(0xFFA2BADB),
    outlineVariant = Color(0xFFD2E1F5),
    error = ErrorWarm,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410E0B)
)

private val HeavenlyAngelsDarkScheme = darkColorScheme(
    primary = Color(0xFF9AC5FF),
    onPrimary = Color(0xFF0B2954),
    primaryContainer = Color(0xFF1A4278),
    onPrimaryContainer = Color(0xFFDFEEFF),
    secondary = Color(0xFFF6D277),
    onSecondary = Color(0xFF442F00),
    secondaryContainer = Color(0xFF624600),
    onSecondaryContainer = Color(0xFFFFF2CE),
    tertiary = Color(0xFFCDC0F5),
    onTertiary = Color(0xFF2B1F4A),
    tertiaryContainer = Color(0xFF44366B),
    onTertiaryContainer = Color(0xFFECE6FA),
    background = Color(0xFF0C1424),
    onBackground = Color(0xFFEBF2FF),
    surface = Color(0xFF131E33),
    onSurface = Color(0xFFEBF2FF),
    surfaceVariant = Color(0xFF1D2B45),
    onSurfaceVariant = Color(0xFFB7C7E3),
    outline = Color(0xFF566F99),
    outlineVariant = Color(0xFF2B3D5E),
    error = ErrorWarmDark,
    onError = Color(0xFF5A1616),
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight
)

fun colorSchemeForAtmosphere(atmosphere: SectionAtmosphere, darkTheme: Boolean): ColorScheme =
    when (atmosphere) {
        SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY ->
            if (darkTheme) CathedralMuseumDarkScheme else CathedralMuseumLightScheme
        SectionAtmosphere.CARTOONY_KIDS_GARDEN ->
            if (darkTheme) CartoonyKidsDarkScheme else CartoonyKidsLightScheme
        SectionAtmosphere.COZY_LIBRARY_JOURNAL ->
            if (darkTheme) CozyLibraryDarkScheme else CozyLibraryLightScheme
        SectionAtmosphere.MAJESTIC_CREATION_EARTH,
        SectionAtmosphere.LABRE_PILGRIM_EARTH ->
            if (darkTheme) MajesticEarthDarkScheme else MajesticEarthLightScheme
        SectionAtmosphere.GUADALUPE_CATECHISM ->
            if (darkTheme) GuadalupeCatechismDarkScheme else GuadalupeCatechismLightScheme
        SectionAtmosphere.THERESE_HOMESCHOOL ->
            if (darkTheme) ThereseHomeschoolDarkScheme else ThereseHomeschoolLightScheme
        SectionAtmosphere.BRIDGET_NORDIC_HOME ->
            if (darkTheme) BridgetNordicHomeDarkScheme else BridgetNordicHomeLightScheme
        SectionAtmosphere.ODILIA_CLARE_CATHEDRAL_LIBRARY ->
            if (darkTheme) OdiliaClareLibraryDarkScheme else OdiliaClareLibraryLightScheme
        SectionAtmosphere.MAGDALENE_CATHEDRAL_MUSEUM ->
            if (darkTheme) MagdaleneMuseumDarkScheme else MagdaleneMuseumLightScheme
        SectionAtmosphere.HEAVENLY_ANGELS_SANCTUARY ->
            if (darkTheme) HeavenlyAngelsDarkScheme else HeavenlyAngelsLightScheme
    }

private fun shapesForAtmosphere(atmosphere: SectionAtmosphere): Shapes = when (atmosphere) {
    SectionAtmosphere.CARTOONY_KIDS_GARDEN,
    SectionAtmosphere.THERESE_HOMESCHOOL -> Shapes(
        small = RoundedCornerShape(18.dp),
        medium = RoundedCornerShape(26.dp),
        large = RoundedCornerShape(34.dp)
    )
    SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY,
    SectionAtmosphere.ODILIA_CLARE_CATHEDRAL_LIBRARY,
    SectionAtmosphere.MAGDALENE_CATHEDRAL_MUSEUM -> Shapes(
        small = RoundedCornerShape(10.dp),
        medium = RoundedCornerShape(18.dp),
        large = RoundedCornerShape(24.dp)
    )
    SectionAtmosphere.COZY_LIBRARY_JOURNAL,
    SectionAtmosphere.BRIDGET_NORDIC_HOME -> Shapes(
        small = RoundedCornerShape(12.dp),
        medium = RoundedCornerShape(18.dp),
        large = RoundedCornerShape(24.dp)
    )
    SectionAtmosphere.MAJESTIC_CREATION_EARTH,
    SectionAtmosphere.LABRE_PILGRIM_EARTH,
    SectionAtmosphere.GUADALUPE_CATECHISM,
    SectionAtmosphere.HEAVENLY_ANGELS_SANCTUARY -> Shapes(
        small = RoundedCornerShape(14.dp),
        medium = RoundedCornerShape(22.dp),
        large = RoundedCornerShape(30.dp)
    )
}

/**
 * Wraps an entire screen or section in a cohesive, living Material 3 theme + full-bleed custom
 * Compose Canvas architectural/nature backdrop so switching tabs transforms the entire atmosphere!
 */
@Composable
fun SectionAtmosphereContainer(
    atmosphere: SectionAtmosphere,
    modifier: Modifier = Modifier,
    forceDark: Boolean? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val inheritedDark = MaterialTheme.colorScheme.background.luminance() < 0.25f
    val isDark = forceDark ?: inheritedDark || isSystemInDarkTheme() && inheritedDark
    val targetScheme = colorSchemeForAtmosphere(atmosphere, isDark)
    val animatedBg by animateColorAsState(
        targetValue = targetScheme.background,
        animationSpec = tween(durationMillis = 360),
        label = "atmosphere_bg"
    )
    val schemeWithAnimatedBg = targetScheme.copy(background = animatedBg)

    MaterialTheme(
        colorScheme = schemeWithAnimatedBg,
        typography = MaterialTheme.typography,
        shapes = shapesForAtmosphere(atmosphere)
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(animatedBg)
                .testTag("section_atmosphere_${atmosphere.tagKey}")
        ) {
            SectionAtmosphereCanvasBackdrop(
                atmosphere = atmosphere,
                isDark = isDark,
                modifier = Modifier.fillMaxSize()
            )
            content()
        }
    }
}

/**
 * Compact, refined atmospheric crest card displayed at the top of a themed section.
 */
@Composable
fun SectionAtmosphereCrestBanner(
    atmosphere: SectionAtmosphere,
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val icon = when (atmosphere) {
        SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY -> Icons.Rounded.Church
        SectionAtmosphere.CARTOONY_KIDS_GARDEN -> Icons.Rounded.WbSunny
        SectionAtmosphere.COZY_LIBRARY_JOURNAL -> Icons.Rounded.AutoStories
        SectionAtmosphere.MAJESTIC_CREATION_EARTH,
        SectionAtmosphere.LABRE_PILGRIM_EARTH -> Icons.Rounded.Eco
        SectionAtmosphere.GUADALUPE_CATECHISM -> Icons.Rounded.Star
        SectionAtmosphere.THERESE_HOMESCHOOL -> Icons.Rounded.School
        SectionAtmosphere.BRIDGET_NORDIC_HOME -> Icons.Rounded.Home
        SectionAtmosphere.ODILIA_CLARE_CATHEDRAL_LIBRARY -> Icons.Rounded.LocalLibrary
        SectionAtmosphere.MAGDALENE_CATHEDRAL_MUSEUM -> Icons.Rounded.Museum
        SectionAtmosphere.HEAVENLY_ANGELS_SANCTUARY -> Icons.Rounded.Star
    }
    val containerColor = when (atmosphere) {
        SectionAtmosphere.CARTOONY_KIDS_GARDEN,
        SectionAtmosphere.THERESE_HOMESCHOOL -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.85f)
        SectionAtmosphere.COZY_LIBRARY_JOURNAL -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)
        else -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f)
    }
    val borderColor = when (atmosphere) {
        SectionAtmosphere.CARTOONY_KIDS_GARDEN,
        SectionAtmosphere.THERESE_HOMESCHOOL -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.65f)
        SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY,
        SectionAtmosphere.ODILIA_CLARE_CATHEDRAL_LIBRARY,
        SectionAtmosphere.MAGDALENE_CATHEDRAL_MUSEUM,
        SectionAtmosphere.HEAVENLY_ANGELS_SANCTUARY -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.58f)
        else -> MaterialTheme.colorScheme.primary.copy(alpha = 0.48f)
    }
    val useSerif = atmosphere == SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY ||
        atmosphere == SectionAtmosphere.COZY_LIBRARY_JOURNAL ||
        atmosphere == SectionAtmosphere.GUADALUPE_CATECHISM ||
        atmosphere == SectionAtmosphere.BRIDGET_NORDIC_HOME ||
        atmosphere == SectionAtmosphere.ODILIA_CLARE_CATHEDRAL_LIBRARY ||
        atmosphere == SectionAtmosphere.MAGDALENE_CATHEDRAL_MUSEUM ||
        atmosphere == SectionAtmosphere.HEAVENLY_ANGELS_SANCTUARY

    Surface(
        shape = RoundedCornerShape(
            if (atmosphere == SectionAtmosphere.CARTOONY_KIDS_GARDEN) 24.dp else 16.dp
        ),
        color = containerColor,
        border = BorderStroke(
            width = if (atmosphere == SectionAtmosphere.CARTOONY_KIDS_GARDEN) 2.dp else 1.dp,
            color = borderColor
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("atmosphere_crest_${atmosphere.tagKey}")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(34.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(1.dp)) {
                Text(
                    text = if (isEs) atmosphere.badgeEs else atmosphere.badgeEn,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontFamily = if (useSerif) FontFamily.Serif else FontFamily.SansSerif
                    ),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = if (isEs) atmosphere.mottoEs else atmosphere.mottoEn,
                    style = MaterialTheme.typography.bodySmall,
                    fontStyle = if (useSerif || atmosphere == SectionAtmosphere.MAJESTIC_CREATION_EARTH) FontStyle.Italic else FontStyle.Normal,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Full-bleed subtle architectural & nature Canvas backdrop drawn behind each section.
 */
@Composable
private fun SectionAtmosphereCanvasBackdrop(
    atmosphere: SectionAtmosphere,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        when (atmosphere) {
            SectionAtmosphere.CATHEDRAL_MUSEUM_LIBRARY -> {
                // Warm candlelight glow at the apex + subtle Gothic lancet arches & rose window tracery
                val glowTop = if (isDark) Color(0x2EE5BE72) else Color(0x36E8C67D)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(glowTop, Color.Transparent),
                        center = Offset(w * 0.5f, h * 0.08f),
                        radius = w * 0.9f
                    )
                )
                val archStroke = if (isDark) Color(0x22E5BE72) else Color(0x289C6D18)
                val roseStroke = if (isDark) Color(0x1C97BEEB) else Color(0x1C28466E)
                val archCount = 3
                val archW = w / archCount
                for (i in 0 until archCount) {
                    val left = i * archW + archW * 0.08f
                    val right = (i + 1) * archW - archW * 0.08f
                    val mid = (left + right) * 0.5f
                    val archPath = Path().apply {
                        moveTo(left, h * 0.42f)
                        lineTo(left, h * 0.14f)
                        quadraticTo(left, h * 0.04f, mid, h * 0.015f)
                        quadraticTo(right, h * 0.04f, right, h * 0.14f)
                        lineTo(right, h * 0.42f)
                    }
                    drawPath(archPath, color = archStroke, style = Stroke(width = 2.5f))
                }
                // Delicate Gothic Rose Window medallion near top center
                val roseCenter = Offset(w * 0.5f, h * 0.12f)
                val roseR = w * 0.19f
                drawCircle(color = roseStroke, radius = roseR, center = roseCenter, style = Stroke(width = 2f))
                drawCircle(color = archStroke, radius = roseR * 0.65f, center = roseCenter, style = Stroke(width = 1.5f))
                for (spoke in 0 until 12) {
                    val angle = spoke * (Math.PI * 2.0 / 12.0)
                    val endX = roseCenter.x + (roseR * kotlin.math.cos(angle)).toFloat()
                    val endY = roseCenter.y + (roseR * kotlin.math.sin(angle)).toFloat()
                    drawLine(color = archStroke, start = roseCenter, end = Offset(endX, endY), strokeWidth = 1.2f)
                }
                // Subtle brass gallery wainscot rule near bottom
                drawLine(
                    color = archStroke,
                    start = Offset(0f, h * 0.92f),
                    end = Offset(w, h * 0.92f),
                    strokeWidth = 2f
                )
            }

            SectionAtmosphere.CARTOONY_KIDS_GARDEN -> {
                // Bright storybook sky gradient -> sunlit meadow hills + fluffy cartoon clouds + golden sun
                val skyTop = if (isDark) Color(0xFF102244) else Color(0xFFCDEEFF)
                val skyBottom = if (isDark) Color(0xFF0F1D36) else Color(0xFFF3FBFF)
                drawRect(brush = Brush.verticalGradient(listOf(skyTop, skyBottom)))

                // Cheerful cartoon sun with soft glowing halo in top-right
                val sunCenter = Offset(w * 0.87f, h * 0.08f)
                drawCircle(
                    color = if (isDark) Color(0x28FFD063) else Color(0x45FFD54F),
                    radius = w * 0.17f,
                    center = sunCenter
                )
                drawCircle(
                    color = if (isDark) Color(0x55FFD063) else Color(0x70FFCA28),
                    radius = w * 0.085f,
                    center = sunCenter
                )

                // Soft pastel rainbow arc behind the top sky
                val rainbowColors = if (isDark) {
                    listOf(Color(0x18FF8A80), Color(0x18FFD180), Color(0x1869F0AE), Color(0x1880D8FF))
                } else {
                    listOf(Color(0x26FF8A80), Color(0x28FFD54F), Color(0x2666BB6A), Color(0x2642A5F5))
                }
                rainbowColors.forEachIndexed { idx, col ->
                    val r = w * (0.58f - idx * 0.032f)
                    drawCircle(
                        color = col,
                        radius = r,
                        center = Offset(w * 0.5f, h * 0.25f),
                        style = Stroke(width = 14f)
                    )
                }

                // Fluffy cartoon cloud puffs
                val cloudColor = if (isDark) Color(0x1EFFFFFF) else Color(0xB8FFFFFF)
                val clouds = listOf(
                    Triple(w * 0.18f, h * 0.09f, w * 0.065f),
                    Triple(w * 0.56f, h * 0.06f, w * 0.052f)
                )
                clouds.forEach { (cx, cy, r) ->
                    drawCircle(cloudColor, r, Offset(cx, cy))
                    drawCircle(cloudColor, r * 0.8f, Offset(cx - r * 0.9f, cy + r * 0.22f))
                    drawCircle(cloudColor, r * 0.85f, Offset(cx + r * 0.95f, cy + r * 0.2f))
                }

                // Gentle rolling cartoon emerald hills at the bottom
                val hillBack = if (isDark) Color(0x361B5E3F) else Color(0x3081C784)
                val hillFront = if (isDark) Color(0x4226734E) else Color(0x364CAF50)
                val backHillPath = Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, h * 0.86f)
                    quadraticTo(w * 0.30f, h * 0.78f, w * 0.65f, h * 0.86f)
                    quadraticTo(w * 0.85f, h * 0.90f, w, h * 0.83f)
                    lineTo(w, h)
                    close()
                }
                val frontHillPath = Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, h * 0.91f)
                    quadraticTo(w * 0.42f, h * 0.84f, w, h * 0.92f)
                    lineTo(w, h)
                    close()
                }
                drawPath(backHillPath, color = hillBack)
                drawPath(frontHillPath, color = hillFront)
            }

            SectionAtmosphere.COZY_LIBRARY_JOURNAL -> {
                // Warm amber study-lamp glow from upper-left + wooden bookshelves + lined vellum journal page
                val lampGlow = if (isDark) Color(0x2CE0BC8E) else Color(0x34E2B66D)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(lampGlow, Color.Transparent),
                        center = Offset(w * 0.16f, h * 0.08f),
                        radius = w * 0.85f
                    )
                )

                // Classic wooden library bookshelf silhouette along the top edge
                val shelfWood = if (isDark) Color(0x2EE0BC8E) else Color(0x265C3820)
                val bookSpines = listOf(
                    0.04f to 0.055f, 0.095f to 0.045f, 0.145f to 0.06f, 0.21f to 0.05f,
                    0.72f to 0.05f, 0.775f to 0.06f, 0.84f to 0.045f, 0.89f to 0.055f
                )
                bookSpines.forEachIndexed { idx, (xFrac, widthFrac) ->
                    val bookH = (h * (0.045f + (idx % 3) * 0.012f)).coerceAtMost(90f)
                    drawRoundRect(
                        color = if (idx % 2 == 0) shelfWood else shelfWood.copy(alpha = shelfWood.alpha * 0.7f),
                        topLeft = Offset(w * xFrac, 0f),
                        size = Size(w * widthFrac, bookH),
                        cornerRadius = CornerRadius(4f, 4f)
                    )
                }

                // Delicate horizontal lined notebook rules across the canvas
                val lineColor = if (isDark) Color(0x14E0BC8E) else Color(0x1D8B6E4E)
                val spacing = 54f
                var y = 120f
                while (y < h) {
                    drawLine(lineColor, Offset(0f, y), Offset(w, y), strokeWidth = 1.2f)
                    y += spacing
                }
                // Classic faint crimson margin line on left edge
                val marginColor = if (isDark) Color(0x22C45B5B) else Color(0x24B03A3A)
                drawLine(marginColor, Offset(w * 0.065f, 0f), Offset(w * 0.065f, h), strokeWidth = 1.6f)

                // Velvet ribbon bookmark tucked at top-right
                val ribbonColor = if (isDark) Color(0x40A63446) else Color(0x368E2436)
                val ribbonPath = Path().apply {
                    val rx = w * 0.90f
                    moveTo(rx, 0f)
                    lineTo(rx + 26f, 0f)
                    lineTo(rx + 26f, 92f)
                    lineTo(rx + 13f, 76f)
                    lineTo(rx, 92f)
                    close()
                }
                drawPath(ribbonPath, color = ribbonColor)
            }

            SectionAtmosphere.MAJESTIC_CREATION_EARTH,
            SectionAtmosphere.LABRE_PILGRIM_EARTH -> {
                // Dawn/aurora sky -> glowing sun -> layered misty alpine mountain ridges + pine silhouettes + living water shimmer
                val skyBrush = if (isDark) {
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF071D26), Color(0xFF0C2A24), Color(0xFF0A1A16))
                    )
                } else {
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFFD5F1F6), Color(0xFFE5F6EE), Color(0xFFF3FBF7))
                    )
                }
                drawRect(brush = skyBrush)

                val dawnGlow = if (isDark) Color(0x286EDCF2) else Color(0x45FBD38D)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(dawnGlow, Color.Transparent),
                        center = Offset(w * 0.5f, h * 0.14f),
                        radius = w * 0.75f
                    )
                )

                val starColor = if (isDark) Color(0x66FFF4CC) else Color(0x380D718C)
                val stars = listOf(
                    0.12f to 0.05f, 0.28f to 0.09f, 0.44f to 0.04f,
                    0.67f to 0.07f, 0.82f to 0.05f, 0.91f to 0.11f
                )
                stars.forEach { (sx, sy) ->
                    drawCircle(starColor, radius = 3.2f, center = Offset(w * sx, h * sy))
                }

                val farRidge = if (isDark) Color(0x381B4D46) else Color(0x26136348)
                val nearRidge = if (isDark) Color(0x46113B33) else Color(0x300D718C)
                val mountainPath1 = Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, h * 0.80f)
                    lineTo(w * 0.22f, h * 0.67f)
                    lineTo(w * 0.45f, h * 0.77f)
                    lineTo(w * 0.72f, h * 0.64f)
                    lineTo(w, h * 0.76f)
                    lineTo(w, h)
                    close()
                }
                val mountainPath2 = Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, h * 0.87f)
                    lineTo(w * 0.30f, h * 0.79f)
                    lineTo(w * 0.58f, h * 0.85f)
                    lineTo(w * 0.85f, h * 0.78f)
                    lineTo(w, h * 0.86f)
                    lineTo(w, h)
                    close()
                }
                drawPath(mountainPath1, color = farRidge)
                drawPath(mountainPath2, color = nearRidge)

                val waterColor = if (isDark) Color(0x246EDCF2) else Color(0x280D718C)
                drawRect(
                    color = waterColor,
                    topLeft = Offset(0f, h * 0.93f),
                    size = Size(w, h * 0.07f)
                )
            }

            SectionAtmosphere.GUADALUPE_CATECHISM -> {
                // Tepeyac Tilma jade-teal glow, golden sunburst rays & subtle Castilian rose starlight
                val bgBrush = if (isDark) {
                    Brush.verticalGradient(listOf(Color(0xFF0A2224), Color(0xFF111C1D), Color(0xFF0A1415)))
                } else {
                    Brush.verticalGradient(listOf(Color(0xFFE3F5F2), Color(0xFFF6F9F7), Color(0xFFFDF6F8)))
                }
                drawRect(brush = bgBrush)
                val sunColor = if (isDark) Color(0x28F1CA6E) else Color(0x38D4A22C)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(sunColor, Color.Transparent),
                        center = Offset(w * 0.5f, h * 0.14f),
                        radius = w * 0.72f
                    )
                )
                val starGold = if (isDark) Color(0x66F1CA6E) else Color(0x45B8861A)
                listOf(0.14f to 0.08f, 0.30f to 0.05f, 0.70f to 0.06f, 0.86f to 0.10f, 0.22f to 0.19f, 0.79f to 0.18f).forEach { (sx, sy) ->
                    drawCircle(starGold, radius = 4f, center = Offset(w * sx, h * sy))
                }
                val roseTint = if (isDark) Color(0x24FF9BB5) else Color(0x22B43B5C)
                drawCircle(roseTint, radius = w * 0.32f, center = Offset(w * 0.92f, h * 0.88f))
            }

            SectionAtmosphere.THERESE_HOMESCHOOL -> {
                // Little Flower soft sunlit rose petals, warm cream sky & gentle rainbow notebook dots
                val bgBrush = if (isDark) {
                    Brush.verticalGradient(listOf(Color(0xFF231319), Color(0xFF1B1115)))
                } else {
                    Brush.verticalGradient(listOf(Color(0xFFFFEDF2), Color(0xFFFFF7F8), Color(0xFFFFFBF0)))
                }
                drawRect(brush = bgBrush)
                val petalPink = if (isDark) Color(0x28FFA9C2) else Color(0x30D8668A)
                val petalGold = if (isDark) Color(0x24F6CB6D) else Color(0x30E4AF39)
                listOf(0.12f to 0.10f, 0.84f to 0.08f, 0.90f to 0.42f, 0.10f to 0.65f, 0.78f to 0.82f).forEachIndexed { i, (px, py) ->
                    drawCircle(
                        color = if (i % 2 == 0) petalPink else petalGold,
                        radius = if (i % 2 == 0) 24f else 18f,
                        center = Offset(w * px, h * py)
                    )
                }
            }

            SectionAtmosphere.BRIDGET_NORDIC_HOME -> {
                // Cozy Scandinavian birch & hearth candlelight glow with woven flax border accents
                val bgBrush = if (isDark) {
                    Brush.verticalGradient(listOf(Color(0xFF241A14), Color(0xFF18110D)))
                } else {
                    Brush.verticalGradient(listOf(Color(0xFFF9EFE1), Color(0xFFFAF5EC), Color(0xFFF3EBDE)))
                }
                drawRect(brush = bgBrush)
                val hearthGlow = if (isDark) Color(0x2AEEC570) else Color(0x38D99838)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(hearthGlow, Color.Transparent),
                        center = Offset(w * 0.82f, h * 0.12f),
                        radius = w * 0.65f
                    )
                )
                val flaxLine = if (isDark) Color(0x249AC9EE) else Color(0x242E5A7B)
                drawLine(flaxLine, Offset(24f, 0f), Offset(24f, h), strokeWidth = 3f)
                drawLine(flaxLine, Offset(w - 24f, 0f), Offset(w - 24f, h), strokeWidth = 3f)
            }

            SectionAtmosphere.ODILIA_CLARE_CATHEDRAL_LIBRARY,
            SectionAtmosphere.MAGDALENE_CATHEDRAL_MUSEUM -> {
                // Illuminated Cathedral Library / Museum vaulted gothic arch & burnished gold candlelight
                val isMuseum = atmosphere == SectionAtmosphere.MAGDALENE_CATHEDRAL_MUSEUM
                val archColor = if (isDark) {
                    if (isMuseum) Color(0x2AF2A4B4) else Color(0x2AA8C7F6)
                } else {
                    if (isMuseum) Color(0x227B2435) else Color(0x22294670)
                }
                val goldHalo = if (isDark) Color(0x26E7BE6A) else Color(0x30C7922E)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(goldHalo, Color.Transparent),
                        center = Offset(w * 0.5f, h * 0.08f),
                        radius = w * 0.85f
                    )
                )
                drawRoundRect(
                    color = archColor,
                    topLeft = Offset(w * 0.08f, -w * 0.15f),
                    size = Size(w * 0.84f, h * 0.48f),
                    cornerRadius = CornerRadius(w * 0.42f, w * 0.42f),
                    style = Stroke(width = 3.5f)
                )
                drawCircle(
                    color = archColor,
                    radius = w * 0.16f,
                    center = Offset(w * 0.5f, h * 0.11f),
                    style = Stroke(width = 2.5f)
                )
            }

            SectionAtmosphere.HEAVENLY_ANGELS_SANCTUARY -> {
                // Radiant celestial sky, golden halo light, soft pearlescent clouds & graceful arched wing contours
                val skyBrush = if (isDark) {
                    Brush.verticalGradient(listOf(Color(0xFF0A1429), Color(0xFF112140), Color(0xFF0D1628)))
                } else {
                    Brush.verticalGradient(listOf(Color(0xFFE1EEFF), Color(0xFFF6F9FF), Color(0xFFFFFBF0)))
                }
                drawRect(brush = skyBrush)
                val haloColor = if (isDark) Color(0x34F6D277) else Color(0x45E5BA4B)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(haloColor, Color.Transparent),
                        center = Offset(w * 0.5f, h * 0.10f),
                        radius = w * 0.80f
                    )
                )
                val wingLine = if (isDark) Color(0x289AC5FF) else Color(0x242B5B9E)
                val goldStar = if (isDark) Color(0x70F6D277) else Color(0x45C19225)
                // Concentric halo rings
                drawCircle(goldStar, radius = w * 0.22f, center = Offset(w * 0.5f, h * 0.10f), style = Stroke(width = 2.2f))
                drawCircle(wingLine, radius = w * 0.34f, center = Offset(w * 0.5f, h * 0.10f), style = Stroke(width = 1.6f))
                // Graceful wing curves sweeping left and right
                val leftWing = Path().apply {
                    moveTo(w * 0.36f, h * 0.16f)
                    quadraticTo(w * 0.08f, h * 0.06f, 0f, h * 0.26f)
                    quadraticTo(w * 0.14f, h * 0.28f, w * 0.32f, h * 0.22f)
                }
                val rightWing = Path().apply {
                    moveTo(w * 0.64f, h * 0.16f)
                    quadraticTo(w * 0.92f, h * 0.06f, w, h * 0.26f)
                    quadraticTo(w * 0.86f, h * 0.28f, w * 0.68f, h * 0.22f)
                }
                drawPath(leftWing, color = wingLine, style = Stroke(width = 3f))
                drawPath(rightWing, color = wingLine, style = Stroke(width = 3f))
                listOf(0.10f to 0.06f, 0.24f to 0.12f, 0.76f to 0.12f, 0.90f to 0.06f, 0.15f to 0.42f, 0.85f to 0.48f, 0.50f to 0.86f).forEach { (sx, sy) ->
                    drawCircle(goldStar, radius = 3.5f, center = Offset(w * sx, h * sy))
                }
            }
        }
    }
}
