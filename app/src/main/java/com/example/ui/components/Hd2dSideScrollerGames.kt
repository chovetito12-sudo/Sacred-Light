package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.media.GameSfxType
import com.example.media.GameSoundEffectsEngine
import com.example.media.SacredMusicEngine
import com.example.media.SacredMusicTrack
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

data class SideScrollerStageNpc(
    val nameEn: String,
    val nameEs: String,
    val dialogueEn: String,
    val dialogueEs: String,
    val robeColor: Color,
    val accentColor: Color,
    val worldXRatio: Float = 0.48f
)

data class SideScrollerStageConfig(
    val stageNumber: Int,
    val nameEn: String,
    val nameEs: String,
    @DrawableRes val bgArtworkRes: Int,
    val skyOverlayColor: Color,
    val groundTopColor: Color,
    val groundDeepColor: Color,
    val particleColor: Color,
    val worldWidth: Float,
    val obstacleSpeedScale: Float,
    val movingPlatforms: Boolean,
    val musicTrack: SacredMusicTrack,
    val npc: SideScrollerStageNpc
)

enum class SideScrollerAdventure(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val collectibleLabelEn: String,
    val collectibleLabelEs: String,
    val victoryTitleEn: String,
    val victoryTitleEs: String,
    val victoryStoryEn: String,
    val victoryStoryEs: String,
    val virtueAwardEn: String,
    val virtueAwardEs: String,
    val visualStyle: GameVisualStyle,
    val difficulty: GameDifficultyTier,
    @DrawableRes val bgArtworkRes: Int,
    val collectibleColor: Color,
    val stages: List<SideScrollerStageConfig>
) {
    TEPEYAC_ROSE_QUEST(
        id = "game_tepeyac_roses",
        titleEn = "Tepeyac Rose Quest (8-Level Anime HD-2D)",
        titleEs = "Aventura de Rosas del Tepeyac (8 Niveles Anime)",
        subtitleEn = "Anime Cel-Shaded Side-Scroller • 8 Radiant Levels, NPCs, Grace Dash, Double-Jump & SFX!",
        subtitleEs = "Plataformas Estilo Anime • 8 Niveles, Personajes NPC, Impulso de Gracia y Doble Salto",
        collectibleLabelEn = "Roses",
        collectibleLabelEs = "Rosas",
        victoryTitleEn = "Grand Champion of Tepeyac!",
        victoryTitleEs = "¡Gran Campeón del Tepeyac!",
        victoryStoryEn = "Through all 8 radiant chapters—from Tepeyac Dawn to the Cathedral of Heaven's Angels—you carried winter roses with Saint Juan Diego and shared Our Lady's tenderness!",
        victoryStoryEs = "¡A través de 8 capítulos luminosos—del Alba del Tepeyac a la Cima Celestial—llevaste rosas de invierno con San Juan Diego y compartiste el amor de la Virgen!",
        virtueAwardEn = "Tepeyac Rose Legend",
        virtueAwardEs = "Leyenda de las Rosas",
        visualStyle = GameVisualStyle.ANIME,
        difficulty = GameDifficultyTier.MEDIUM,
        bgArtworkRes = R.drawable.img_game_hd2d_tepeyac_1798069986898,
        collectibleColor = Color(0xFFE53955),
        stages = listOf(
            SideScrollerStageConfig(
                1, "Lv 1: Tepeyac Sunrise Meadow", "Nv 1: Pradera del Tepeyac",
                R.drawable.img_game_hd2d_tepeyac_1798069986898,
                Color(0x18FFE599), Color(0xFF478A4E), Color(0xFF6B4C35), Color(0xFFFFB6C1),
                2400f, 0.95f, false, SacredMusicTrack.SNES_TEPEYAC_QUEST,
                SideScrollerStageNpc("Our Lady of Guadalupe", "Virgen de Guadalupe", "Am I not here, who am your Mother? Gather Castilian roses in winter and fear no storm!", "¿No estoy yo aquí que soy tu Madre? ¡Recoge rosas de Castilla y no temas!", Color(0xFF23726B), Color(0xFFFFD863), 0.38f)
            ),
            SideScrollerStageConfig(
                2, "Lv 2: Garden of Creation Blossoms", "Nv 2: Jardín de la Creación",
                R.drawable.img_story_creation_garden_1798067957974,
                Color(0x1680E0B0), Color(0xFF3E9159), Color(0xFF5A402A), Color(0xFFFFE585),
                2650f, 1.08f, false, SacredMusicTrack.GUADALUPE_SERENADE,
                SideScrollerStageNpc("Uncle Juan Bernardino", "Tío Juan Bernardino", "Our Lady healed me at dawn! Carry these blossoms over the hill with a joyful heart.", "¡La Virgen me sanó al amanecer! Lleva estas flores con un corazón alegre.", Color(0xFF8C6239), Color(0xFFF4E2C6), 0.45f)
            ),
            SideScrollerStageConfig(
                3, "Lv 3: Golden Rose Ridge", "Nv 3: Cumbre de Rosas Doradas",
                R.drawable.img_classical_guadalupe_roses_1798052163654,
                Color(0x22FF9E7A), Color(0xFF8C5A46), Color(0xFF4E3028), Color(0xFFFF85A2),
                2900f, 1.22f, true, SacredMusicTrack.JOYFUL_ODE_CREATION,
                SideScrollerStageNpc("Lumi the Songbird Angel", "Ángel Cantor Lumi", "Watch the moving golden ledges! Tap Dash in mid-air to glide gracefully across wide gaps.", "¡Observa las plataformas móviles! Usa Impulso en el aire para cruzar con gracia.", Color(0xFFF3F8FF), Color(0xFF62C4F5), 0.50f)
            ),
            SideScrollerStageConfig(
                4, "Lv 4: Starlight Bethlehem Valley", "Nv 4: Valle Estrellado de Belén",
                R.drawable.img_story_nativity_bethlehem_1798067957102,
                Color(0x281B2F5E), Color(0xFF4C6A8C), Color(0xFF283754), Color(0xFFFFEC9E),
                3100f, 1.32f, true, SacredMusicTrack.SILENT_NIGHT_LULLABY,
                SideScrollerStageNpc("Shepherd Boy Amos", "Pastor Amós", "Follow the bright Star of Peace—every shield star protects you from storm clouds!", "¡Sigue la Estrella de Paz—cada estrella azul te protege de las nubes!", Color(0xFF7D5A38), Color(0xFFFFE082), 0.46f)
            ),
            SideScrollerStageConfig(
                5, "Lv 5: Cedar Forest of St. Thérèse", "Nv 5: Bosque de Santa Teresita",
                R.drawable.img_saint_therese_roses,
                Color(0x1CFFB5C5), Color(0xFF3A7D56), Color(0xFF4A3326), Color(0xFFFFB8D0),
                3250f, 1.42f, true, SacredMusicTrack.MARIAN_LULLABY,
                SideScrollerStageNpc("St. Thérèse of Lisieux", "Santa Teresita", "Do small things with great love! I will shower your path with roses from heaven.", "¡Haz cosas pequeñas con gran amor! Haré caer una lluvia de rosas sobre tu camino.", Color(0xFF6B4834), Color(0xFFFFD1DC), 0.52f)
            ),
            SideScrollerStageConfig(
                6, "Lv 6: Guadalupe Mountain Waterfall", "Nv 6: Cascada del Tepeyac",
                R.drawable.img_juan_diego_garden_1798037980907,
                Color(0x186CE2F0), Color(0xFF2E857D), Color(0xFF1D4F54), Color(0xFFB5F8FF),
                3400f, 1.52f, true, SacredMusicTrack.CELTIC_ABBEY_HARP,
                SideScrollerStageNpc("Bishop Zumárraga's Messenger", "Mensajero del Obispo", "The Bishop awaits the miraculous sign in your tilma—keep climbing toward the shrine!", "¡El Obispo espera la señal milagrosa en tu tilma—sigue avanzando al santuario!", Color(0xFF6C3B78), Color(0xFFFFD863), 0.48f)
            ),
            SideScrollerStageConfig(
                7, "Lv 7: Cloud Bridge of the Saints", "Nv 7: Puente de Nubes de los Santos",
                R.drawable.img_classical_saints_communion_1798052165971,
                Color(0x20B6D5FF), Color(0xFF5D78A8), Color(0xFF33476E), Color(0xFFFFF4B8),
                3550f, 1.62f, true, SacredMusicTrack.JOYFUL_ANGELS_CANTICLE,
                SideScrollerStageNpc("St. Michael the Archangel", "San Miguel Arcángel", "Be courageous and gentle! Let the light of love guide every leap across the clouds.", "¡Sé valiente y manso! Deja que la luz del amor guíe cada salto en las nubes.", Color(0xFF2A5B9E), Color(0xFFFFD54F), 0.50f)
            ),
            SideScrollerStageConfig(
                8, "Lv 8: Summit of Heaven's Angels", "Nv 8: Cima de los Ángeles",
                R.drawable.img_kids_angels_chorus_1798052168993,
                Color(0x22FFD775), Color(0xFFC49945), Color(0xFF6E5020), Color(0xFFFFF4B8),
                3750f, 1.72f, true, SacredMusicTrack.CATHEDRAL_CHORALE,
                SideScrollerStageNpc("Archangel Gabriel", "Arcángel Gabriel", "Rejoice! The golden Cathedral Shrine lies just ahead—your tilma shines with heaven's roses!", "¡Alégrate! El Santuario Dorado está delante—¡tu tilma brilla con rosas del cielo!", Color(0xFFFFF8E8), Color(0xFFFFD863), 0.55f)
            )
        )
    ),
    NOAH_JONAH_VOYAGE(
        id = "game_noah_jonah_voyage",
        titleEn = "Noah's Ark & Sea Voyagers (8-Level Cartoony)",
        titleEs = "Arca de Noé y Mares Bíblicos (8 Niveles Caricatura)",
        subtitleEn = "Cartoony Storybook Side-Scroller • Easy-Friendly 8 Sea Worlds, Friendly Whales & NPCs!",
        subtitleEs = "Estilo Caricatura • 8 Mundos Marinos Fáciles, Ballenas Amigables, Doves y NPCs",
        collectibleLabelEn = "Rescued",
        collectibleLabelEs = "Rescatados",
        victoryTitleEn = "Master Navigator of the Rainbow!",
        victoryTitleEs = "¡Gran Navegante del Arcoíris!",
        victoryStoryEn = "You sailed across all 8 joyful seas—guiding Noah's doves, Jonah's cheerful whale, Moses's parted Red Sea, and landing beneath God's rainbow promise!",
        victoryStoryEs = "¡Navegaste los 8 mares alegres—guiando las palomas de Noé, la ballena de Jonás y el Mar Rojo hasta el arcoíris de la promesa!",
        virtueAwardEn = "Rainbow Sea Legend",
        virtueAwardEs = "Leyenda del Arcoíris",
        visualStyle = GameVisualStyle.CARTOONY,
        difficulty = GameDifficultyTier.EASY,
        bgArtworkRes = R.drawable.img_game_hd2d_ocean_ark_1798070005447,
        collectibleColor = Color(0xFFF7D55E),
        stages = listOf(
            SideScrollerStageConfig(
                1, "Lv 1: Turquoise Ark Harbor", "Nv 1: Puerto del Arca",
                R.drawable.img_game_hd2d_ocean_ark_1798070005447,
                Color(0x1470E4FF), Color(0xFF2FA8C8), Color(0xFF155D82), Color(0xFFE8FAFF),
                2350f, 0.85f, false, SacredMusicTrack.SNES_OCEAN_VOYAGE,
                SideScrollerStageNpc("Captain Noah", "Capitán Noé", "Ahoy, friend! Help gather two-by-two olive branches and guide our little doves safely!", "¡Hola amigo! ¡Ayuda a recoger ramas de olivo y guiar a nuestras palomas!", Color(0xFF8C5B34), Color(0xFF3E7CB1), 0.36f)
            ),
            SideScrollerStageConfig(
                2, "Lv 2: Jonah's Friendly Whale Lagoon", "Nv 2: Laguna de la Ballena",
                R.drawable.img_story_jonah_whale_1798067977668,
                Color(0x1E185B80), Color(0xFF2485B0), Color(0xFF0E3C5C), Color(0xFFB3F0FF),
                2550f, 0.95f, false, SacredMusicTrack.SNES_OCEAN_VOYAGE,
                SideScrollerStageNpc("Prophet Jonah", "Profeta Jonás", "God's mercy is wider than the ocean! Even this giant whale is helping us reach Nineveh in peace.", "¡La misericordia de Dios es más grande que el mar! Incluso esta gran ballena nos ayuda.", Color(0xFF3E6F8C), Color(0xFFFFD863), 0.44f)
            ),
            SideScrollerStageConfig(
                3, "Lv 3: Moses & The Parted Red Sea", "Nv 3: Moisés y el Mar Rojo",
                R.drawable.img_story_red_sea_parting_1798067980189,
                Color(0x20FF9E59), Color(0xFFC79B58), Color(0xFF7D5829), Color(0xFFFFD885),
                2750f, 1.05f, true, SacredMusicTrack.HEROIC_RED_SEA,
                SideScrollerStageNpc("Moses", "Moisés", "Stand strong and watch the Lord open a dry path right through the waves!", "¡Mantente firme y mira cómo el Señor abre un camino seco entre las olas!", Color(0xFF9C4B3B), Color(0xFFF3DFBA), 0.48f)
            ),
            SideScrollerStageConfig(
                4, "Lv 4: Dolphin Coral Cove", "Nv 4: Cala de Delfines y Coral",
                R.drawable.img_art_earth_canticle,
                Color(0x1652E5D0), Color(0xFF29A89B), Color(0xFF155C64), Color(0xFFB5FFF6),
                2900f, 1.12f, true, SacredMusicTrack.SHEPHERD_FLUTE,
                SideScrollerStageNpc("Miriam the Musician", "Miriam la Música", "Every ocean creature praises the Creator! Keep the coral reefs sparkling and clean!", "¡Cada criatura marina alaba al Creador! ¡Mantengamos limpios los arrecifes!", Color(0xFF8C3E7A), Color(0xFFFFE082), 0.50f)
            ),
            SideScrollerStageConfig(
                5, "Lv 5: Galilee Storm & Peace", "Nv 5: Tormenta y Paz en Galilea",
                R.drawable.img_classical_calming_storm_1798037956329,
                Color(0x28132445), Color(0xFF2F5E8C), Color(0xFF122645), Color(0xFF9CD4FF),
                3050f, 1.22f, true, SacredMusicTrack.AMAZING_GRACE_CHORALE,
                SideScrollerStageNpc("St. Peter the Fisherman", "San Pedro Pescador", "Jesus spoke 'Peace, be still!' and the wind obeyed. Keep your eyes on Him!", "Jesús dijo '¡Paz, cálmate!' y el viento obedeció. ¡Mantén tu mirada en Él!", Color(0xFF5D6B82), Color(0xFFE0A952), 0.46f)
            ),
            SideScrollerStageConfig(
                6, "Lv 6: Mount Ararat Olive Trail", "Nv 6: Sendero del Monte Ararat",
                R.drawable.img_earth_garden_1798035484558,
                Color(0x189CE085), Color(0xFF479C5B), Color(0xFF4F3A26), Color(0xFFFFF0A6),
                3200f, 1.30f, true, SacredMusicTrack.ASSISI_WOODLAND_FLUTE,
                SideScrollerStageNpc("Little Olive Dove", "Paloma del Olivo", "Coo-coo! I spotted green olive leaves on Mount Ararat—the earth is blooming anew!", "¡Cu-cú! ¡Encontré hojas verdes de olivo en el Monte Ararat—la tierra florece!", Color(0xFFFDFEFE), Color(0xFF4CAF50), 0.52f)
            ),
            SideScrollerStageConfig(
                7, "Lv 7: Star of the Sea Lighthouse", "Nv 7: Faro Estrella del Mar",
                R.drawable.img_art_mary_star_sea,
                Color(0x22264673), Color(0xFF3E6CA6), Color(0xFF1B3359), Color(0xFFFFF3B0),
                3350f, 1.38f, true, SacredMusicTrack.MARIAN_LULLABY,
                SideScrollerStageNpc("Stella Maris Keeper", "Guardián Estrella del Mar", "Mary, Star of the Sea, guides every sailor gently home through the night!", "¡María, Estrella del Mar, guía a cada marinero suavemente a casa!", Color(0xFF29568F), Color(0xFFFFD863), 0.48f)
            ),
            SideScrollerStageConfig(
                8, "Lv 8: Rainbow Covenant Shore", "Nv 8: Costa del Arcoíris",
                R.drawable.img_kids_ark_wonder_1798037955431,
                Color(0x1CFFE98A), Color(0xFF479C6F), Color(0xFF235C44), Color(0xFFFFF1A8),
                3550f, 1.45f, true, SacredMusicTrack.JOYFUL_ODE_CREATION,
                SideScrollerStageNpc("Noah & Family", "Noé y su Familia", "Look at the seven-colored rainbow! God's promise of love covers every creature on Earth!", "¡Mira el arcoíris de siete colores! ¡La promesa de amor de Dios cubre toda la Tierra!", Color(0xFF7B4E2D), Color(0xFFFFD54F), 0.56f)
            )
        )
    ),
    PROPHETS_HEROES_LIGHT(
        id = "game_prophets_heroes",
        titleEn = "Prophets & Heroes of Light (8-Level Anime Epic)",
        titleEs = "Profetas y Héroes de la Luz (8 Niveles Anime)",
        subtitleEn = "Anime Heroic Action-Platformer • Complex Challenge, Moving Ledges, Grace Dash & Bible Heroes!",
        subtitleEs = "Plataformas Heroicas Anime • Reto Complejo, Impulso de Gracia y Héroes Bíblicos",
        collectibleLabelEn = "Scrolls",
        collectibleLabelEs = "Pergaminos",
        victoryTitleEn = "Champion of the Biblical Heroes!",
        victoryTitleEs = "¡Campeón de los Héroes Bíblicos!",
        victoryStoryEn = "From Young David's harp valley and Daniel's starlight den to Queen Esther's courage and New Jerusalem, you carried the torch of faith across 8 heroic chapters!",
        victoryStoryEs = "Desde el valle de David y Daniel hasta la valentía de la Reina Ester y la Nueva Jerusalén, ¡llevaste la antorcha de la fe en 8 capítulos heroicos!",
        virtueAwardEn = "Torchbearer of Courage",
        virtueAwardEs = "Portador de la Valentía",
        visualStyle = GameVisualStyle.ANIME,
        difficulty = GameDifficultyTier.COMPLEX,
        bgArtworkRes = R.drawable.img_story_david_harp_1798067957855,
        collectibleColor = Color(0xFFFFC107),
        stages = listOf(
            SideScrollerStageConfig(
                1, "Lv 1: David's Golden Harp Valley", "Nv 1: Valle del Arpa de David",
                R.drawable.img_story_david_harp_1798067957855,
                Color(0x1CFFE082), Color(0xFF56944B), Color(0xFF5B432C), Color(0xFFFFF1A6),
                2750f, 1.15f, false, SacredMusicTrack.DAVID_GOLDEN_HARP,
                SideScrollerStageNpc("Young David", "Joven David", "God looks at the heart, not at size! Play a brave song and leap across the shepherd cliffs!", "¡Dios mira el corazón, no el tamaño! ¡Avanza con valentía!", Color(0xFF3E7CB1), Color(0xFFFFD863), 0.42f)
            ),
            SideScrollerStageConfig(
                2, "Lv 2: Daniel's Starlight Lions Den", "Nv 2: Foso Estrellado de Daniel",
                R.drawable.img_story_daniel_lions_1798068002475,
                Color(0x28291E4D), Color(0xFF6B5387), Color(0xFF2B2042), Color(0xFFFFE57F),
                2950f, 1.28f, true, SacredMusicTrack.PEACEFUL_LIONS_NIGHT,
                SideScrollerStageNpc("Prophet Daniel", "Profeta Daniel", "An angel shut the lions' mouths in gentle peace—stay faithful in prayer even in the dark!", "¡Un ángel trajo paz a los leones—mantente fiel en la oración!", Color(0xFF5B3B8C), Color(0xFFFFDC75), 0.46f)
            ),
            SideScrollerStageConfig(
                3, "Lv 3: Queen Esther's Starlight Court", "Nv 3: Palacio de la Reina Ester",
                R.drawable.img_museum_stained_glass_cathedral,
                Color(0x229C3B80), Color(0xFF8C467A), Color(0xFF421C3C), Color(0xFFFFD6F0),
                3150f, 1.38f, true, SacredMusicTrack.BYZANTINE_CHERUBIC,
                SideScrollerStageNpc("Queen Esther", "Reina Ester", "Perhaps you were created for such a time as this! Speak up for the innocent with wisdom.", "¡Quizá fuiste creado para un momento como este! Defiende al inocente con sabiduría.", Color(0xFF7B2C6F), Color(0xFFFFD863), 0.48f)
            ),
            SideScrollerStageConfig(
                4, "Lv 4: Elijah on Mount Carmel", "Nv 4: Elías en el Monte Carmelo",
                R.drawable.img_art_god_father_creation,
                Color(0x24FF8A50), Color(0xFFA85C3A), Color(0xFF542819), Color(0xFFFFD180),
                3350f, 1.50f, true, SacredMusicTrack.HEROIC_RED_SEA,
                SideScrollerStageNpc("Prophet Elijah", "Profeta Elías", "Listen for God not only in thunder, but in the tiny whispering breeze of peace.", "Escucha a Dios no solo en el trueno, sino en la brisa suave de paz.", Color(0xFF7A4B2E), Color(0xFFFFA726), 0.50f)
            ),
            SideScrollerStageConfig(
                5, "Lv 5: Ruth's Golden Barley Fields", "Nv 5: Campos Dorados de Rut",
                R.drawable.img_story_loaves_fishes_1798067979215,
                Color(0x1CFFD56B), Color(0xFF9C8438), Color(0xFF5C471E), Color(0xFFFFF5B8),
                3500f, 1.60f, true, SacredMusicTrack.BE_THOU_MY_VISION_HARP,
                SideScrollerStageNpc("Ruth of Moab", "Rut la Fiel", "Where you go, I will go! Loyalty and family kindness turn every harvest into a blessing.", "¡Adonde tú vayas, iré yo! La lealtad y bondad convierten la cosecha en bendición.", Color(0xFFC27D38), Color(0xFFF6E7C8), 0.48f)
            ),
            SideScrollerStageConfig(
                6, "Lv 6: St. Joan's Silver Banner", "Nv 6: Estandarte de Santa Juana",
                R.drawable.img_saint_joan_of_arc,
                Color(0x204A70B5), Color(0xFF536F9C), Color(0xFF283A59), Color(0xFFD6EAFF),
                3650f, 1.70f, true, SacredMusicTrack.CATHEDRAL_ORGAN_TOCCATA,
                SideScrollerStageNpc("St. Joan of Arc", "Santa Juana de Arco", "I am not afraid—I was born to do this! Use Grace Dash to soar past dark clouds!", "¡No tengo miedo—nací para esto! ¡Usa Impulso de Gracia para volar sobre las nubes!", Color(0xFFCBD5E1), Color(0xFF2B59A2), 0.52f)
            ),
            SideScrollerStageConfig(
                7, "Lv 7: St. Peter & St. Paul's Road", "Nv 7: Camino de Pedro y Pablo",
                R.drawable.img_saint_peter_paul,
                Color(0x20FF9966), Color(0xFF8C533E), Color(0xFF47251A), Color(0xFFFFE0A3),
                3800f, 1.80f, true, SacredMusicTrack.ST_CECILIA_STRINGS,
                SideScrollerStageNpc("St. Paul the Apostle", "San Pablo Apóstol", "Run the good race with perseverance! Nothing can separate us from the love of Christ!", "¡Corre la buena carrera con perseverancia! ¡Nada nos separará del amor de Cristo!", Color(0xFF8E2B3B), Color(0xFFFFD863), 0.50f)
            ),
            SideScrollerStageConfig(
                8, "Lv 8: Gates of the New Jerusalem", "Nv 8: Puertas de la Nueva Jerusalén",
                R.drawable.img_art_holy_spirit_glory,
                Color(0x22FFF0A6), Color(0xFFD4A742), Color(0xFF6B4F19), Color(0xFFFFFFFF),
                4000f, 1.90f, true, SacredMusicTrack.CATHEDRAL_CHORALE,
                SideScrollerStageNpc("St. John the Evangelist", "San Juan Evangelista", "Behold, God makes all things new! Step into the Radiant Gates of Eternal Peace!", "¡Mira, Dios hace nuevas todas las cosas! ¡Entra en las Puertas de la Paz!", Color(0xFFFDF8EA), Color(0xFFFFD54F), 0.56f)
            )
        )
    ),
    EARTH_RANGERS_RESCUE(
        id = "game_earth_rangers",
        titleEn = "Earth Rangers Wildlife Rescue (8-Level Realistic)",
        titleEs = "Guardianes de la Tierra y Fauna (8 Niveles Realista)",
        subtitleEn = "Realistic Painterly Eco-Platformer • 8 Real Biomes, Endangered Species, Solar Energy & Earth Heroes!",
        subtitleEs = "Plataformas Realista Ecológico • 8 Biomas, Especies en Peligro, Energía Limpia y Héroes de la Tierra",
        collectibleLabelEn = "Seedlings",
        collectibleLabelEs = "Árboles",
        victoryTitleEn = "Grand Steward of Planet Earth!",
        victoryTitleEs = "¡Gran Guardián del Planeta Tierra!",
        victoryStoryEn = "Across 8 breathtaking biomes—from Redwood canopies and coral reefs to solar hills and starry observatories—you protected endangered wildlife and honored God's Creation!",
        victoryStoryEs = "A través de 8 biomas asombrosos—de secuoyas y corales a colinas solares—protegiste especies en peligro y honraste la Creación de Dios!",
        virtueAwardEn = "Creation Care Guardian",
        virtueAwardEs = "Guardián de la Creación",
        visualStyle = GameVisualStyle.REALISTIC,
        difficulty = GameDifficultyTier.MEDIUM,
        bgArtworkRes = R.drawable.img_homeschool_earth_care,
        collectibleColor = Color(0xFF43B56E),
        stages = listOf(
            SideScrollerStageConfig(
                1, "Lv 1: Giant Redwood Canopy", "Nv 1: Bosque de Secuoyas",
                R.drawable.img_homeschool_earth_care,
                Color(0x186CE09A), Color(0xFF2E7D4F), Color(0xFF4F3421), Color(0xFFB5FFCE),
                2500f, 0.95f, false, SacredMusicTrack.ASSISI_WOODLAND_FLUTE,
                SideScrollerStageNpc("John Muir (Naturalist)", "John Muir (Naturalista)", "When we tug at a single thing in nature, we find it attached to the rest of the world. Plant seedlings!", "Todo en la naturaleza está unido en armonía. ¡Planta nuevos árboles!", Color(0xFF4A6B42), Color(0xFFD9C398), 0.40f)
            ),
            SideScrollerStageConfig(
                2, "Lv 2: Coral Reef Sea Turtle Lagoon", "Nv 2: Arrecife de Tortugas Marinas",
                R.drawable.img_game_hd2d_ocean_ark_1798070005447,
                Color(0x1A3FD5E6), Color(0xFF2196A6), Color(0xFF104F61), Color(0xFFC2FAFF),
                2750f, 1.08f, false, SacredMusicTrack.SHEPHERD_FLUTE,
                SideScrollerStageNpc("Dr. Sylvia Earle", "Dra. Sylvia Earle", "No blue, no green! Every coral reef shelters thousands of endangered marine species.", "¡Sin mar azul no hay tierra verde! Cada arrecife protege miles de especies.", Color(0xFF1C6B8A), Color(0xFF80F0E0), 0.45f)
            ),
            SideScrollerStageConfig(
                3, "Lv 3: Monarch Butterfly Meadow", "Nv 3: Pradera de Mariposas Monarca",
                R.drawable.img_earth_garden_1798035484558,
                Color(0x1CFFB74D), Color(0xFF4B9449), Color(0xFF5A4024), Color(0xFFFFB74D),
                2950f, 1.18f, true, SacredMusicTrack.DAWN_HARP,
                SideScrollerStageNpc("Rachel Carson", "Rachel Carson", "Planting native milkweed feeds Monarch butterflies on their 3,000-mile journey!", "¡Plantar algodoncillo nativo alimenta a las mariposas Monarca en su gran viaje!", Color(0xFF3E6B5C), Color(0xFFFFC107), 0.48f)
            ),
            SideScrollerStageConfig(
                4, "Lv 4: Wangari's Green Belt Hills", "Nv 4: Colinas del Cinturón Verde",
                R.drawable.img_art_earth_canticle,
                Color(0x1A9CE67E), Color(0xFF3A8F4A), Color(0xFF6B4226), Color(0xFFD4FFAE),
                3150f, 1.28f, true, SacredMusicTrack.ETHIOPIAN_KRAR_HYMN,
                SideScrollerStageNpc("Wangari Maathai", "Wangari Maathai", "Like the little hummingbird, do the best you can—planting one tree heals soil, rain, and villages!", "Como el colibrí, haz tu parte: ¡plantar un árbol sana la tierra y las aldeas!", Color(0xFF2D7A4D), Color(0xFFFFD54F), 0.50f)
            ),
            SideScrollerStageConfig(
                5, "Lv 5: Alpine Glacier Freshwater Stream", "Nv 5: Arroyo de Glaciar Alpino",
                R.drawable.img_classical_lourdes_grotto_1798052167724,
                Color(0x1EA6E3FF), Color(0xFF4A859C), Color(0xFF274759), Color(0xFFE0F7FF),
                3300f, 1.38f, true, SacredMusicTrack.CELTIC_ABBEY_HARP,
                SideScrollerStageNpc("St. Francis of Assisi", "San Francisco de Asís", "Praised be You, my Lord, through Sister Water, who is so useful, humble, precious and pure!", "¡Alabado seas, mi Señor, por la Hermana Agua, útil, humilde, preciosa y pura!", Color(0xFF7A5638), Color(0xFFE8D8B5), 0.46f)
            ),
            SideScrollerStageConfig(
                6, "Lv 6: Solar & Wind Valley Village", "Nv 6: Aldea Solar y Eólica",
                R.drawable.img_story_creation_garden_1798067957974,
                Color(0x1EFFE082), Color(0xFF5D9C4B), Color(0xFF4B3C27), Color(0xFFFFF59D),
                3450f, 1.48f, true, SacredMusicTrack.JOYFUL_ODE_CREATION,
                SideScrollerStageNpc("Eco-Engineer Elena", "Ingeniera Solar Elena", "Brother Sun and Sister Wind give clean renewable energy without polluting the sky!", "¡El Hermano Sol y la Hermana Brisa nos regalan energía limpia sin contaminar!", Color(0xFF2E6B8A), Color(0xFFFFD863), 0.50f)
            ),
            SideScrollerStageConfig(
                7, "Lv 7: Gombe Wildlife Sanctuary", "Nv 7: Santuario de Fauna Gombe",
                R.drawable.img_saint_francis_assisi,
                Color(0x1A73C26E), Color(0xFF3E7A3C), Color(0xFF4D3220), Color(0xFFC8FFB8),
                3600f, 1.58f, true, SacredMusicTrack.ETHIOPIAN_KRAR_HYMN,
                SideScrollerStageNpc("Dr. Jane Goodall", "Dra. Jane Goodall", "Only if we understand, can we care; only if we care, will we help save endangered animals!", "Solo si comprendemos cuidaremos; ¡cada día puedes hacer una diferencia bondadosa!", Color(0xFF6B5B45), Color(0xFF81C784), 0.52f)
            ),
            SideScrollerStageConfig(
                8, "Lv 8: Starry Creation Observatory", "Nv 8: Observatorio Estelar",
                R.drawable.img_art_god_father_creation,
                Color(0x26152447), Color(0xFF3B5A8C), Color(0xFF192847), Color(0xFFFFF0A6),
                3800f, 1.68f, true, SacredMusicTrack.MIDNIGHT_MASS_BELLS,
                SideScrollerStageNpc("Vatican Astronomer", "Astrónomo del Vaticano", "From space, Earth is a tiny luminous blue oasis—let us love and steward our common home!", "Desde el espacio, la Tierra es un oasis azul luminoso—¡cuidemos nuestra casa común!", Color(0xFF2B3E63), Color(0xFFFFD54F), 0.55f)
            )
        )
    )
}

private data class PlatformBlock(
    val baseX: Float,
    val baseY: Float,
    val w: Float,
    val moveAmpX: Float = 0f,
    val moveAmpY: Float = 0f,
    val moveSpeed: Float = 0f,
    val phase: Float = 0f
) {
    fun xAt(t: Float): Float = baseX + sin(t * moveSpeed + phase) * moveAmpX
    fun yAt(t: Float): Float = baseY + cos(t * moveSpeed + phase) * moveAmpY
}

private data class CollectibleItem(
    val x: Float,
    val y: Float,
    val isShieldStar: Boolean = false,
    val collected: Boolean = false
)

private data class CloudObstacle(
    val baseX: Float,
    val y: Float,
    val range: Float,
    val speed: Float,
    val isAerial: Boolean = false
)

private fun buildSideScrollerLevel(stage: SideScrollerStageConfig): Triple<List<PlatformBlock>, List<CollectibleItem>, List<CloudObstacle>> {
    val platforms = mutableListOf<PlatformBlock>()
    val items = mutableListOf<CollectibleItem>()
    val obstacles = mutableListOf<CloudObstacle>()

    val stepX = (238f - stage.stageNumber * 5.5f).coerceAtLeast(185f)
    var x = 215f
    var idx = 0
    while (x < stage.worldWidth - 260f) {
        val tier = when (idx % 4) {
            0 -> 0.62f
            1 -> 0.48f
            2 -> 0.56f
            else -> 0.41f
        }
        val width = (158f - stage.stageNumber * 4.5f).coerceAtLeast(116f)
        val moves = stage.movingPlatforms && idx % 2 == 1
        platforms += PlatformBlock(
            baseX = x,
            baseY = tier,
            w = width,
            moveAmpX = if (moves && idx % 4 == 1) 42f else 0f,
            moveAmpY = if (moves && idx % 4 == 3) 0.052f else 0f,
            moveSpeed = 1.18f + stage.stageNumber * 0.12f,
            phase = idx * 0.9f
        )
        items += CollectibleItem(
            x = x + width * 0.5f,
            y = tier - 0.095f,
            isShieldStar = idx == 4 || idx == 9 || idx == 13
        )
        if (idx % 2 == 1) {
            obstacles += CloudObstacle(
                baseX = x + width * 0.5f + 75f,
                y = if (stage.stageNumber >= 3 && idx % 4 == 3) 0.44f else 0.72f,
                range = 82f + stage.stageNumber * 9f,
                speed = (1.10f + (idx % 3) * 0.20f) * stage.obstacleSpeedScale,
                isAerial = stage.stageNumber >= 3 && idx % 4 == 3
            )
        }
        x += stepX
        idx++
    }
    items += CollectibleItem(stage.worldWidth - 170f, 0.66f, isShieldStar = false)
    return Triple(platforms, items, obstacles)
}

internal fun SideScrollerAdventure.genreTag(): GameGenreTag = when (this) {
    SideScrollerAdventure.TEPEYAC_ROSE_QUEST -> GameGenreTag.SIDE_SCROLLER
    SideScrollerAdventure.NOAH_JONAH_VOYAGE -> GameGenreTag.PLATFORMER
    SideScrollerAdventure.PROPHETS_HEROES_LIGHT -> GameGenreTag.METROIDVANIA
    SideScrollerAdventure.EARTH_RANGERS_RESCUE -> GameGenreTag.ROGUELITE
}

internal fun SideScrollerAdventure.biomeForStage(stageIndex: Int): ParallaxBiomeTheme = when (this) {
    SideScrollerAdventure.TEPEYAC_ROSE_QUEST -> when (stageIndex % 4) {
        0 -> ParallaxBiomeTheme.TEPEYAC_SUNRISE
        1 -> ParallaxBiomeTheme.GALILEE_VALLEY
        2 -> ParallaxBiomeTheme.STARLIGHT_NIGHT
        else -> ParallaxBiomeTheme.CELESTIAL_CLOUDS
    }
    SideScrollerAdventure.NOAH_JONAH_VOYAGE -> when (stageIndex % 3) {
        0 -> ParallaxBiomeTheme.OCEAN_ARK_HARBOR
        1 -> ParallaxBiomeTheme.SOLAR_MEADOW
        else -> ParallaxBiomeTheme.CELESTIAL_CLOUDS
    }
    SideScrollerAdventure.PROPHETS_HEROES_LIGHT -> when (stageIndex % 3) {
        0 -> ParallaxBiomeTheme.DESERT_CANYON
        1 -> ParallaxBiomeTheme.STARLIGHT_NIGHT
        else -> ParallaxBiomeTheme.GALILEE_VALLEY
    }
    SideScrollerAdventure.EARTH_RANGERS_RESCUE -> when (stageIndex % 3) {
        0 -> ParallaxBiomeTheme.REDWOOD_FOREST
        1 -> ParallaxBiomeTheme.SOLAR_MEADOW
        else -> ParallaxBiomeTheme.OCEAN_ARK_HARBOR
    }
}

@Composable
fun Hd2dSideScrollerGamePlay(
    adventure: SideScrollerAdventure,
    isEs: Boolean,
    initialStageIndex: Int = 0,
    onStageClearedPoints: (gameId: String, pointsEarned: Int, runTotalScore: Int, stageNumber: Int) -> Unit,
    onWinVirtue: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalStages = adventure.stages.size
    val groundY = 0.79f
    val controlPrefsState = rememberGameControlPrefs()
    val controlPrefs = controlPrefsState.value
    val activeAvatar = controlPrefs.resolveAvatarForGame(adventure.id)
    val genreTag = remember(adventure) { adventure.genreTag() }
    var showCustomizer by remember { mutableStateOf(false) }

    var stageIndex by remember(adventure) { mutableIntStateOf(initialStageIndex.coerceIn(0, adventure.stages.lastIndex)) }
    val stage = adventure.stages[stageIndex]
    val stageBiome = remember(adventure, stageIndex) { adventure.biomeForStage(stageIndex) }

    val levelData = remember(adventure, stageIndex) { buildSideScrollerLevel(stage) }
    val platforms = levelData.first
    val obstacles = levelData.third
    val npcWorldX = remember(stage) { (stage.worldWidth * stage.npc.worldXRatio).coerceIn(320f, stage.worldWidth - 360f) }

    // Genre-specific interactive world landmarks
    val springPadXs = remember(adventure, stageIndex) {
        if (genreTag == GameGenreTag.PLATFORMER) {
            listOf(stage.worldWidth * 0.28f, stage.worldWidth * 0.56f, stage.worldWidth * 0.78f)
        } else emptyList()
    }
    val metroidRelicX = remember(adventure, stageIndex) { stage.worldWidth * 0.52f }
    val sanctumGateX = remember(adventure, stageIndex) { stage.worldWidth - 210f }

    var playerX by remember(adventure, stageIndex) { mutableFloatStateOf(90f) }
    var playerY by remember(adventure, stageIndex) { mutableFloatStateOf(groundY) }
    var velX by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var velY by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var coyoteTimer by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var jumpBufferTimer by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var dashTimer by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var dashCooldown by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var jumpsRemaining by remember(adventure, stageIndex) { mutableIntStateOf(2) }
    var facingRight by remember(adventure, stageIndex) { mutableStateOf(true) }

    // CRITICAL FIX: key movement holds on `adventure` (NOT stageIndex) and reset cleanly on stage change!
    var movingLeft by remember(adventure) { mutableStateOf(false) }
    var movingRight by remember(adventure) { mutableStateOf(false) }
    LaunchedEffect(stageIndex) {
        movingLeft = false
        movingRight = false
    }

    // Metroidvania Relic Key / Triple-Jump Unlock + Roguelite Stacking Run Boons
    var metroidRelicFound by remember(adventure, stageIndex) { mutableStateOf(genreTag != GameGenreTag.METROIDVANIA) }
    var rogueSpeedTier by remember(adventure) { mutableIntStateOf(0) }
    var rogueMagnetTier by remember(adventure) { mutableIntStateOf(0) }
    var rogueBonusMult by remember(adventure) { mutableIntStateOf(1) }
    var pendingBoonChoice by remember(adventure, stageIndex) { mutableStateOf(false) }

    var collectibles by remember(adventure, stageIndex) { mutableStateOf(levelData.second) }
    var hearts by remember(adventure) { mutableIntStateOf(4) }
    var shieldTimer by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var invulnTimer by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var stageWon by remember(adventure, stageIndex) { mutableStateOf(false) }
    var allCleared by remember(adventure) { mutableStateOf(false) }
    var comboCount by remember(adventure, stageIndex) { mutableIntStateOf(0) }
    var comboTimer by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var runScore by remember(adventure) { mutableIntStateOf(0) }
    var lastStageBonus by remember(adventure, stageIndex) { mutableIntStateOf(0) }
    var elapsedSec by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var restartKey by remember(adventure, stageIndex) { mutableIntStateOf(0) }
    var npcTalked by remember(adventure, stageIndex) { mutableStateOf(false) }
    var activeNpcBanner by remember(adventure, stageIndex) { mutableStateOf(false) }
    var footstepTimer by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var ambientTimer by remember(adventure, stageIndex) { mutableFloatStateOf(4.5f) }

    val activeMusic by SacredMusicEngine.activeTrack.collectAsStateWithLifecycle()
    val musicPlaying by SacredMusicEngine.isPlaying.collectAsStateWithLifecycle()
    val playingGameMusic = musicPlaying && activeMusic == stage.musicTrack

    DisposableEffect(adventure, stageIndex) {
        SacredMusicEngine.play(stage.musicTrack)
        onDispose {
            if (SacredMusicEngine.activeTrack.value == stage.musicTrack) {
                SacredMusicEngine.stop()
            }
        }
    }

    val playSfx: (GameSfxType) -> Unit = { type ->
        if (controlPrefsState.value.sfxEnabled) {
            GameSoundEffectsEngine.play(type)
        }
    }

    val triggerTalkOrDash: () -> Unit = {
        if (abs(playerX - npcWorldX) < 115f) {
            activeNpcBanner = true
            if (!npcTalked) {
                npcTalked = true
                runScore += 300
                playSfx(GameSfxType.NPC_TALK)
            } else {
                playSfx(GameSfxType.BLESSING_CHIME)
            }
        } else if (dashCooldown <= 0f) {
            dashTimer = 0.22f
            dashCooldown = 1.15f
            velY = velY.coerceAtMost(0.05f)
            playSfx(GameSfxType.DASH_WHOOSH)
        }
    }

    LaunchedEffect(adventure, stageIndex, restartKey, stageWon) {
        if (stageWon) return@LaunchedEffect
        var lastNanos = 0L
        while (!stageWon) {
            withFrameNanos { now ->
                if (lastNanos == 0L) {
                    lastNanos = now
                    return@withFrameNanos
                }
                val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0.001f, 0.05f)
                lastNanos = now
                elapsedSec += dt
                if (invulnTimer > 0f) invulnTimer = (invulnTimer - dt).coerceAtLeast(0f)
                if (shieldTimer > 0f) shieldTimer = (shieldTimer - dt).coerceAtLeast(0f)
                if (jumpBufferTimer > 0f) jumpBufferTimer = (jumpBufferTimer - dt).coerceAtLeast(0f)
                if (dashTimer > 0f) dashTimer = (dashTimer - dt).coerceAtLeast(0f)
                if (dashCooldown > 0f) dashCooldown = (dashCooldown - dt).coerceAtLeast(0f)
                if (comboTimer > 0f) {
                    comboTimer = (comboTimer - dt).coerceAtLeast(0f)
                    if (comboTimer == 0f) comboCount = 0
                }

                // Ambient environmental nature chimes/birds!
                if (controlPrefsState.value.ambientEnabled) {
                    ambientTimer -= dt
                    if (ambientTimer <= 0f) {
                        ambientTimer = 7.5f + (stageIndex % 3) * 1.8f
                        GameSoundEffectsEngine.play(
                            if (stageIndex % 2 == 0) GameSfxType.AMBIENT_BIRD else GameSfxType.AMBIENT_BELL
                        )
                    }
                }

                // Responsive horizontal physics with smooth acceleration, friction & Grace Dash!
                val maxSpeed = (275f + stageIndex * 8f) * (1f + rogueSpeedTier * 0.18f)
                val targetVelX = when {
                    dashTimer > 0f -> (if (facingRight) 1f else -1f) * (maxSpeed * 1.95f)
                    movingLeft && !movingRight -> {
                        facingRight = false
                        -maxSpeed
                    }
                    movingRight && !movingLeft -> {
                        facingRight = true
                        maxSpeed
                    }
                    else -> 0f
                }
                val accelRate = if (targetVelX != 0f) 15f else 13f
                velX += (targetVelX - velX) * (accelRate * dt).coerceAtMost(1f)
                val maxWorldRight = if (genreTag == GameGenreTag.METROIDVANIA && !metroidRelicFound) {
                    sanctumGateX - 18f
                } else {
                    stage.worldWidth - 40f
                }
                playerX = (playerX + velX * dt).coerceIn(36f, maxWorldRight)

                var floorY = groundY
                var ridingDx = 0f
                for (p in platforms) {
                    val px = p.xAt(elapsedSec)
                    val py = p.yAt(elapsedSec)
                    if (playerX in (px - 18f)..(px + p.w + 18f) && playerY <= py + 0.038f && velY >= 0f) {
                        if (py < floorY) {
                            floorY = py
                            val prevPx = p.xAt(elapsedSec - dt)
                            ridingDx = px - prevPx
                        }
                    }
                }

                val maxJumpsAllowed = if (genreTag == GameGenreTag.METROIDVANIA && metroidRelicFound) 3 else 2
                val grounded = abs(playerY - floorY) < 0.026f && velY >= 0f
                if (grounded) {
                    jumpsRemaining = maxJumpsAllowed
                    coyoteTimer = 0.12f
                    playerX = (playerX + ridingDx).coerceIn(36f, maxWorldRight)
                    if (abs(velX) > 45f) {
                        footstepTimer -= dt
                        if (footstepTimer <= 0f) {
                            footstepTimer = 0.28f
                            playSfx(GameSfxType.FOOTSTEP)
                        }
                    }
                } else {
                    coyoteTimer = (coyoteTimer - dt).coerceAtLeast(0f)
                }

                // Precision Platformer Golden Spring Geysers launch hero sky-high!
                if (springPadXs.isNotEmpty() && velY >= -0.05f && abs(playerY - groundY) < 0.045f) {
                    if (springPadXs.any { abs(playerX - it) < 34f }) {
                        velY = -1.85f
                        jumpsRemaining = maxJumpsAllowed
                        runScore += 75
                        playSfx(GameSfxType.BLESSING_CHIME)
                    }
                }

                // Metroidvania Relic Pedestal unlocks Triple-Jump & unseals Sanctum Gate!
                if (genreTag == GameGenreTag.METROIDVANIA && !metroidRelicFound && abs(playerX - metroidRelicX) < 42f && abs(playerY - 0.56f) < 0.22f) {
                    metroidRelicFound = true
                    jumpsRemaining = 3
                    runScore += 450
                    playSfx(GameSfxType.VICTORY_FANFARE)
                }

                // Forgiving jump buffer + coyote time + double/triple jump!
                if (jumpBufferTimer > 0f && (jumpsRemaining > 0 || coyoteTimer > 0f)) {
                    val isFirstJump = grounded || coyoteTimer > 0f || jumpsRemaining == maxJumpsAllowed
                    velY = if (isFirstJump) -1.32f else -1.18f
                    jumpsRemaining = (jumpsRemaining - 1).coerceAtLeast(0)
                    coyoteTimer = 0f
                    jumpBufferTimer = 0f
                    playSfx(GameSfxType.JUMP)
                }

                val gravity = if (dashTimer > 0f) 0.55f else 3.10f
                velY += gravity * dt
                playerY += velY * dt
                if (playerY >= floorY) {
                    playerY = floorY
                    velY = 0f
                }

                // Auto-greet friendly NPC when walking right up to them!
                if (!npcTalked && abs(playerX - npcWorldX) < 58f && abs(playerY - groundY) < 0.16f) {
                    npcTalked = true
                    activeNpcBanner = true
                    runScore += 300 * rogueBonusMult
                    playSfx(GameSfxType.NPC_TALK)
                }

                // Collect items with combo points, Roguelite magnet reach, shield stars & chime SFX
                val reachX = 38f + rogueMagnetTier * 36f
                val reachY = 0.12f + rogueMagnetTier * 0.07f
                var changed = false
                val updated = collectibles.map { item ->
                    if (!item.collected && abs(playerX - item.x) < reachX && abs(playerY - item.y) < reachY) {
                        changed = true
                        comboCount = (comboCount + 1).coerceAtMost(5)
                        comboTimer = 3.8f
                        val pts = if (item.isShieldStar) {
                            shieldTimer = 6.8f
                            playSfx(GameSfxType.BLESSING_CHIME)
                            250 * comboCount * rogueBonusMult
                        } else {
                            playSfx(GameSfxType.COLLECT_ROSE)
                            100 * comboCount * rogueBonusMult
                        }
                        runScore += pts
                        item.copy(collected = true)
                    } else item
                }
                if (changed) collectibles = updated

                // Gentle obstacles (shield or dash safely absorbs!)
                if (invulnTimer <= 0f) {
                    for (ob in obstacles) {
                        val obX = ob.baseX + sin(elapsedSec * ob.speed) * ob.range
                        if (abs(playerX - obX) < 28f && abs(playerY - ob.y) < 0.085f) {
                            if (shieldTimer > 0f || dashTimer > 0f) {
                                if (shieldTimer > 0f) shieldTimer = 0f
                                invulnTimer = 0.9f
                                runScore += 200 * rogueBonusMult
                                playSfx(GameSfxType.BLESSING_CHIME)
                            } else {
                                invulnTimer = 1.4f
                                comboCount = 0
                                hearts = (hearts - 1).coerceAtLeast(1)
                                velY = -0.62f
                                playerX = (playerX - 55f).coerceAtLeast(40f)
                                playSfx(GameSfxType.GENTLE_BUMP)
                            }
                            break
                        }
                    }
                }

                // Reach golden finish shrine at right end
                if (playerX >= stage.worldWidth - 115f) {
                    val stageBonus = (500 + (stage.stageNumber * 250) + (hearts * 120)) * rogueBonusMult
                    lastStageBonus = stageBonus
                    runScore += stageBonus
                    stageWon = true
                    if (genreTag == GameGenreTag.ROGUELITE && stageIndex < adventure.stages.lastIndex) {
                        pendingBoonChoice = true
                    }
                    playSfx(GameSfxType.VICTORY_FANFARE)
                    onStageClearedPoints(adventure.id, stageBonus + 300, runScore, stage.stageNumber)
                    if (stageIndex == adventure.stages.lastIndex) {
                        allCleared = true
                        onWinVirtue(if (isEs) adventure.virtueAwardEs else adventure.virtueAwardEn)
                    }
                }
            }
        }
    }

    if (showCustomizer) {
        GameControlCustomizerDialog(
            isEs = isEs,
            prefs = controlPrefs,
            onUpdate = { controlPrefsState.value = it },
            onDismiss = { showCustomizer = false }
        )
    }

    val collectedCount = collectibles.count { it.collected }
    val progressPct = ((playerX / (stage.worldWidth - 115f)) * 100f).toInt().coerceIn(0, 100)
    val nearNpc = abs(playerX - npcWorldX) < 115f

    val viewportContent: @Composable (Modifier, Boolean) -> Unit = { boxMod, isEdgeToEdge ->
        Box(
            modifier = boxMod
                .then(if (isEdgeToEdge) Modifier else Modifier.clip(RoundedCornerShape(20.dp)))
                .background(Color(0xFF102038))
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val camX = (playerX - w * 0.34f).coerceIn(0f, (stage.worldWidth - w).coerceAtLeast(0f))

                // 5-Layer Multi-Depth Scrolling Scenic Parallax Biome (NO awkward portrait backdrops!)
                drawMultiLayerParallaxBiome(
                    biome = stageBiome,
                    elapsedSec = elapsedSec,
                    camX = camX,
                    groundYNorm = groundY,
                    style = adventure.visualStyle,
                    particleColor = stage.particleColor
                )

                // Textured Ground Layer with Grass Blades / Pebbles
                val gY = h * groundY
                drawRect(color = stage.groundDeepColor, topLeft = Offset(0f, gY), size = Size(w, h - gY))
                drawRect(color = stage.groundTopColor, topLeft = Offset(0f, gY), size = Size(w, 13.dp.toPx()))
                val tuftStep = 72f
                val firstTuft = ((camX / tuftStep).toInt() - 1) * tuftStep
                var gx = firstTuft
                while (gx < camX + w + tuftStep) {
                    val sx = gx - camX
                    drawOval(color = stage.groundTopColor.copy(alpha = 0.85f), topLeft = Offset(sx, gY - 5f), size = Size(24f, 10f))
                    drawCircle(color = Color(0x33FFFFFF), radius = 4f, center = Offset(sx + 26f, gY + 26f))
                    gx += tuftStep
                }

                // Precision Platformer Spring Geysers
                springPadXs.forEach { spx ->
                    val screenSpX = spx - camX
                    if (screenSpX > -40f && screenSpX < w + 40f) {
                        val bounceGlow = 0.7f + 0.3f * sin(elapsedSec * 7f)
                        drawCircle(Color(0x667EE8FF).copy(alpha = bounceGlow), radius = 24f, center = Offset(screenSpX, gY - 12f))
                        drawRoundRect(Color(0xFFFFD54F), Offset(screenSpX - 18f, gY - 12f), Size(36f, 12f), CornerRadius(6f, 6f))
                        drawRoundRect(Color(0xFF00ACC1), Offset(screenSpX - 12f, gY - 20f), Size(24f, 8f), CornerRadius(4f, 4f))
                    }
                }

                // Metroidvania Relic Pedestal & Sanctum Gate Barrier
                if (genreTag == GameGenreTag.METROIDVANIA) {
                    val rx = metroidRelicX - camX
                    if (!metroidRelicFound && rx > -50f && rx < w + 50f) {
                        val ry = h * 0.56f + sin(elapsedSec * 4f) * 6f
                        drawCircle(Color(0x88CE93D8), radius = 30f, center = Offset(rx, ry))
                        drawCircle(Color(0xFFFFE066), radius = 14f, center = Offset(rx, ry))
                        drawCircle(Color.White, radius = 6f, center = Offset(rx, ry))
                    }
                    val gxGate = sanctumGateX - camX
                    if (!metroidRelicFound && gxGate > -30f && gxGate < w + 30f) {
                        drawRoundRect(
                            brush = Brush.verticalGradient(listOf(Color(0xCCAB47BC), Color(0xEEFFD54F))),
                            topLeft = Offset(gxGate - 8f, gY - 150f),
                            size = Size(16f, 150f),
                            cornerRadius = CornerRadius(8f, 8f)
                        )
                    }
                }

                // Platforms
                platforms.forEach { p ->
                    val px = p.xAt(elapsedSec) - camX
                    if (px + p.w > -40f && px < w + 40f) {
                        val py = h * p.yAt(elapsedSec)
                        val isMoving = p.moveAmpX != 0f || p.moveAmpY != 0f
                        drawRoundRect(
                            color = Color(0x50000000),
                            topLeft = Offset(px + 4f, py + 7f),
                            size = Size(p.w, 17.dp.toPx()),
                            cornerRadius = CornerRadius(8f, 8f)
                        )
                        drawRoundRect(
                            color = if (isMoving) Color(0xFF4A7AA8) else stage.groundDeepColor,
                            topLeft = Offset(px, py),
                            size = Size(p.w, 16.dp.toPx()),
                            cornerRadius = CornerRadius(8f, 8f)
                        )
                        drawRoundRect(
                            color = if (isMoving) Color(0xFFFFD86B) else stage.groundTopColor,
                            topLeft = Offset(px, py),
                            size = Size(p.w, 6.dp.toPx()),
                            cornerRadius = CornerRadius(6f, 6f)
                        )
                    }
                }

                // Friendly Level NPC standing on ground
                val npcScreenX = npcWorldX - camX
                if (npcScreenX > -60f && npcScreenX < w + 60f) {
                    drawStylizedNpcSprite(
                        cx = npcScreenX,
                        footY = gY,
                        robeColor = stage.npc.robeColor,
                        accentColor = stage.npc.accentColor,
                        talked = npcTalked,
                        elapsedSec = elapsedSec,
                        style = adventure.visualStyle
                    )
                }

                // Collectibles & Shield Stars
                collectibles.forEach { item ->
                    if (!item.collected) {
                        val cx = item.x - camX
                        if (cx > -30f && cx < w + 30f) {
                            val cy = h * item.y + sin(elapsedSec * 4.5f + item.x * 0.02f) * 6f
                            if (item.isShieldStar) {
                                drawCircle(color = Color(0x557EE8FF), radius = 21f, center = Offset(cx, cy))
                                drawCircle(color = Color(0xFF33C7F2), radius = 12f, center = Offset(cx, cy))
                                drawCircle(color = Color(0xFFFFF5B8), radius = 6f, center = Offset(cx, cy))
                            } else {
                                drawCircle(color = Color(0x44FFE57F), radius = 17f, center = Offset(cx, cy))
                                drawCircle(color = adventure.collectibleColor, radius = 9.5f, center = Offset(cx, cy))
                                drawCircle(color = Color(0xFFFFF7D1), radius = 3.5f, center = Offset(cx - 2f, cy - 2f))
                            }
                        }
                    }
                }

                // Obstacles
                obstacles.forEach { ob ->
                    val obX = (ob.baseX + sin(elapsedSec * ob.speed) * ob.range) - camX
                    if (obX > -50f && obX < w + 50f) {
                        val obY = h * ob.y + if (ob.isAerial) sin(elapsedSec * 3.5f) * 8f else 0f
                        val bodyCol = if (ob.isAerial) Color(0xFF5A4C8C) else Color(0xFF475775)
                        drawCircle(color = bodyCol, radius = 15f, center = Offset(obX - 9f, obY))
                        drawCircle(color = bodyCol.copy(alpha = 0.92f), radius = 17f, center = Offset(obX + 7f, obY - 3f))
                        drawCircle(color = Color(0xFFFFE066), radius = 3.5f, center = Offset(obX - 3f, obY))
                        drawCircle(color = Color(0xFFFFE066), radius = 3.5f, center = Offset(obX + 7f, obY))
                    }
                }

                // Finish Shrine Portal
                val goalX = (stage.worldWidth - 95f) - camX
                if (goalX < w + 80f) {
                    val pulse = 0.85f + 0.15f * sin(elapsedSec * 4.5f)
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xD8FFF3B0), Color(0x55FFCA45), Color.Transparent),
                            center = Offset(goalX, gY - 52f),
                            radius = 66f * pulse
                        ),
                        radius = 66f * pulse,
                        center = Offset(goalX, gY - 52f)
                    )
                    drawRect(color = Color(0xFFE8D7B4), topLeft = Offset(goalX - 24f, gY - 76f), size = Size(9f, 76f))
                    drawRect(color = Color(0xFFE8D7B4), topLeft = Offset(goalX + 15f, gY - 76f), size = Size(9f, 76f))
                    drawRoundRect(
                        color = Color(0xFFFFD863),
                        topLeft = Offset(goalX - 28f, gY - 84f),
                        size = Size(56f, 11f),
                        cornerRadius = CornerRadius(5f, 5f)
                    )
                    drawRect(color = Color(0xFFFFF4BD), topLeft = Offset(goalX - 2.5f, gY - 102f), size = Size(5f, 20f))
                    drawRect(color = Color(0xFFFFF4BD), topLeft = Offset(goalX - 8f, gY - 96f), size = Size(16f, 4.5f))
                }

                // Larger, Richly Textured Story-Matched Playable Hero Sprite!
                val sx = playerX - camX
                val sy = h * playerY
                val blink = invulnTimer > 0f && ((elapsedSec * 16f).toInt() % 2 == 0)
                if (!blink) {
                    drawStylizedHeroSprite(
                        cx = sx,
                        footY = sy,
                        facingRight = facingRight,
                        isMoving = abs(velX) > 20f,
                        elapsedSec = elapsedSec,
                        avatar = activeAvatar,
                        style = adventure.visualStyle,
                        shieldActive = shieldTimer > 0f,
                        dashActive = dashTimer > 0f
                    )
                }
            }

            // Metroidvania Relic Hint Pill when gate is still sealed
            if (genreTag == GameGenreTag.METROIDVANIA && !metroidRelicFound && !stageWon) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color(0xCC5E248C),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = if (isEdgeToEdge) 52.dp else 8.dp, end = 10.dp)
                ) {
                    Text(
                        text = if (isEs) "Busca la Reliquia (Triple Salto + Llave)" else "Find Relic Orb (Triple-Jump + Gate Key)",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFFFF2B2),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // NPC Story Dialogue Banner Floating Inside Viewport
            if (activeNpcBanner && !stageWon) {
                GameNpcDialogueCard(
                    speakerName = if (isEs) stage.npc.nameEs else stage.npc.nameEn,
                    dialogueText = if (isEs) stage.npc.dialogueEs else stage.npc.dialogueEn,
                    isEs = isEs,
                    onDismiss = { activeNpcBanner = false },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(8.dp)
                )
            }

            // Stage Clear / Roguelite Grace Boon Draft / Grand Victory Overlay
            if (stageWon) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xE0102138)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.Star, contentDescription = null, tint = Color(0xFFFFD863), modifier = Modifier.size(40.dp))
                        Text(
                            text = if (allCleared) {
                                if (isEs) adventure.victoryTitleEs else adventure.victoryTitleEn
                            } else if (pendingBoonChoice) {
                                if (isEs) "¡Elige 1 de 3 Bendiciones Roguelite!" else "Roguelite Boon • Pick 1 of 3 Upgrades!"
                            } else {
                                if (isEs) "¡Nivel ${stage.stageNumber}/$totalStages Completado!" else "Stage ${stage.stageNumber}/$totalStages Cleared!"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (allCleared) {
                                if (isEs) adventure.victoryStoryEs else adventure.victoryStoryEn
                            } else {
                                if (isEs) "Bono: +$lastStageBonus pts • Total: $runScore pts" else "Stage Bonus: +$lastStageBonus pts • Total: $runScore pts"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF6E7C8)
                        )
                        if (pendingBoonChoice && !allCleared) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = {
                                        rogueSpeedTier++
                                        pendingBoonChoice = false
                                        stageIndex += 1
                                        stageWon = false
                                    }
                                ) {
                                    Text(if (isEs) "Botas +Velocidad" else "Zephyr Speed+")
                                }
                                Button(
                                    onClick = {
                                        rogueMagnetTier++
                                        pendingBoonChoice = false
                                        stageIndex += 1
                                        stageWon = false
                                    }
                                ) {
                                    Text(if (isEs) "Imán de Luz" else "Magnet Halo+")
                                }
                                Button(
                                    onClick = {
                                        rogueBonusMult = (rogueBonusMult + 1).coerceAtMost(4)
                                        hearts = (hearts + 1).coerceAtMost(4)
                                        pendingBoonChoice = false
                                        stageIndex += 1
                                        stageWon = false
                                    }
                                ) {
                                    Text(if (isEs) "2x Puntos +Vida" else "2x Pts +Heart")
                                }
                            }
                        } else {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                if (!allCleared) {
                                    Button(
                                        onClick = {
                                            stageIndex += 1
                                            stageWon = false
                                        },
                                        modifier = Modifier.testTag("game_next_stage_button")
                                    ) {
                                        Text(if (isEs) "Siguiente (${stageIndex + 2}/$totalStages)" else "Next Level (${stageIndex + 2}/$totalStages)")
                                        Spacer(Modifier.width(4.dp))
                                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                                    }
                                } else {
                                    Button(
                                        onClick = {
                                            stageIndex = 0
                                            runScore = 0
                                            hearts = 4
                                            rogueSpeedTier = 0
                                            rogueMagnetTier = 0
                                            rogueBonusMult = 1
                                            allCleared = false
                                            stageWon = false
                                            restartKey++
                                        }
                                    ) {
                                        Text(if (isEs) "Jugar Otra Vez" else "Play All $totalStages Again")
                                    }
                                }
                                OutlinedButton(onClick = onClose) {
                                    Text(if (isEs) "Salir" else "Arcade", color = Color.White)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    val moveButtons: @Composable () -> Unit = {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            ErgonomicHoldButton(
                icon = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDesc = if (isEs) "Mover izquierda" else "Move Left",
                isPressed = movingLeft,
                onPressChanged = { movingLeft = it },
                tag = "snes_btn_left",
                buttonSize = controlPrefs.buttonSizeDp.dp,
                opacity = controlPrefs.buttonOpacity
            )
            ErgonomicHoldButton(
                icon = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDesc = if (isEs) "Mover derecha" else "Move Right",
                isPressed = movingRight,
                onPressChanged = { movingRight = it },
                tag = "snes_btn_right",
                buttonSize = controlPrefs.buttonSizeDp.dp,
                opacity = controlPrefs.buttonOpacity
            )
        }
    }

    val actionButtons: @Composable () -> Unit = {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            FilledTonalButton(
                onClick = triggerTalkOrDash,
                modifier = Modifier
                    .height(controlPrefs.buttonSizeDp.dp.coerceAtLeast(48.dp))
                    .testTag("snes_btn_dash_or_talk")
            ) {
                Icon(
                    imageVector = if (nearNpc) Icons.Rounded.ChatBubbleOutline else Icons.Rounded.Bolt,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = when {
                        nearNpc -> if (isEs) "HABLAR" else "TALK"
                        else -> if (isEs) "IMPULSO" else "DASH"
                    },
                    fontWeight = FontWeight.Bold
                )
            }
            Button(
                onClick = { jumpBufferTimer = 0.14f },
                modifier = Modifier
                    .height(controlPrefs.buttonSizeDp.dp.coerceAtLeast(48.dp))
                    .testTag("snes_btn_jump")
            ) {
                Icon(Icons.Rounded.ArrowUpward, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text(if (isEs) "SALTAR" else "JUMP", fontWeight = FontWeight.Bold)
            }
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isLandscape = maxWidth > maxHeight
        if (isLandscape) {
            // TRUE Full-Screen Unclipped Landscape Mode: Edge-to-Edge Viewport + Sleek Translucent Floating Top HUD Pill!
            Box(modifier = Modifier.fillMaxSize()) {
                viewportContent(Modifier.fillMaxSize(), true)

                // Compact translucent single-row floating HUD overlaid cleanly at top (ZERO cut-off!)
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color(0xB80E1C33),
                    border = BorderStroke(1.dp, Color(0x55FFE082)),
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(onClick = onClose, modifier = Modifier.testTag("game_close_button")) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = if (isEs) "Volver" else "Back", tint = Color.White)
                        }
                        Text(
                            text = if (isEs) "Nv ${stage.stageNumber}/$totalStages • $runScore pts • $progressPct%" else "Lv ${stage.stageNumber}/$totalStages • $runScore pts • $progressPct%",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFFF3C4)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                            repeat(4) { i ->
                                Icon(
                                    imageVector = Icons.Rounded.Favorite,
                                    contentDescription = null,
                                    tint = if (i < hearts) Color(0xFFFF4D6D) else Color(0x44FFFFFF),
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                        IconButton(onClick = { showCustomizer = true }, modifier = Modifier.testTag("game_open_customizer_button")) {
                            Icon(Icons.Rounded.Tune, contentDescription = if (isEs) "Ajustes" else "Customize", tint = Color(0xFFFFE082))
                        }
                        IconButton(onClick = { SacredMusicEngine.toggleTrack(stage.musicTrack) }) {
                            Icon(
                                imageVector = if (playingGameMusic) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                                contentDescription = if (isEs) "Música" else "Music",
                                tint = Color.White
                            )
                        }
                        IconButton(onClick = {
                            playerX = 90f; playerY = groundY; velX = 0f; velY = 0f
                            hearts = 4; shieldTimer = 0f; comboCount = 0
                            collectibles = levelData.second; stageWon = false; npcTalked = false
                            activeNpcBanner = false; restartKey++
                        }) {
                            Icon(Icons.Rounded.Refresh, contentDescription = if (isEs) "Reiniciar" else "Restart", tint = Color.White)
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = (6f + controlPrefs.bottomLiftDp * 0.4f).dp),
                    horizontalArrangement = if (controlPrefs.handedness == ControlHandedness.COMPACT_CENTER) {
                        Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally)
                    } else {
                        Arrangement.SpaceBetween
                    },
                    verticalAlignment = Alignment.Bottom
                ) {
                    if (controlPrefs.handedness == ControlHandedness.LEFT_HANDED) {
                        actionButtons()
                        moveButtons()
                    } else {
                        moveButtons()
                        actionButtons()
                    }
                }
            }
        } else {
            // Portrait Mode: Comfortable vertical layout with customizable bottom cushion
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SideScrollerCompactHud(
                    stage = stage,
                    totalStages = totalStages,
                    adventure = adventure,
                    isEs = isEs,
                    collectedCount = collectedCount,
                    totalCollectibles = collectibles.size,
                    progressPct = progressPct,
                    runScore = runScore,
                    comboCount = comboCount,
                    shieldTimer = shieldTimer,
                    hearts = hearts,
                    playingGameMusic = playingGameMusic,
                    onClose = onClose,
                    onToggleMusic = { SacredMusicEngine.toggleTrack(stage.musicTrack) },
                    onOpenCustomizer = { showCustomizer = true },
                    onRestart = {
                        playerX = 90f; playerY = groundY; velX = 0f; velY = 0f
                        hearts = 4; shieldTimer = 0f; comboCount = 0
                        collectibles = levelData.second; stageWon = false; npcTalked = false
                        activeNpcBanner = false; restartKey++
                    }
                )

                viewportContent(
                    Modifier
                        .fillMaxWidth()
                        .height(340.dp),
                    false
                )

                Spacer(Modifier.height(controlPrefs.bottomLiftDp.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (controlPrefs.handedness == ControlHandedness.COMPACT_CENTER) {
                        Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
                    } else {
                        Arrangement.SpaceBetween
                    },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (controlPrefs.handedness == ControlHandedness.LEFT_HANDED) {
                        actionButtons()
                        moveButtons()
                    } else {
                        moveButtons()
                        actionButtons()
                    }
                }

                Text(
                    text = if (isEs) {
                        "Consejo: Gira tu teléfono para pantalla panorámica. Acércate a los personajes NPC para diálogos de historia (+300 pts), o toca el botón de ajustes para elegir héroe y tamaño de botones."
                    } else {
                        "Tip: Rotate your phone anytime for landscape widescreen! Meet NPCs for story dialogue (+300 pts), use Double-Jump + Grace Dash, or tap Tune to customize Hero & controls."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun SideScrollerCompactHud(
    stage: SideScrollerStageConfig,
    totalStages: Int,
    adventure: SideScrollerAdventure,
    isEs: Boolean,
    collectedCount: Int,
    totalCollectibles: Int,
    progressPct: Int,
    runScore: Int,
    comboCount: Int,
    shieldTimer: Float,
    hearts: Int,
    playingGameMusic: Boolean,
    onClose: () -> Unit,
    onToggleMusic: () -> Unit,
    onOpenCustomizer: () -> Unit,
    onRestart: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, adventure.visualStyle.badgeColor.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("game_close_button")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = if (isEs) "Volver a Juegos" else "Back to Arcade"
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) stage.nameEs else stage.nameEn,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (isEs) {
                            "Nivel ${stage.stageNumber}/$totalStages • ${adventure.collectibleLabelEs}: $collectedCount/$totalCollectibles • $progressPct%"
                        } else {
                            "Level ${stage.stageNumber}/$totalStages • ${adventure.collectibleLabelEn}: $collectedCount/$totalCollectibles • $progressPct%"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onOpenCustomizer, modifier = Modifier.testTag("game_open_customizer_button")) {
                        Icon(
                            imageVector = Icons.Rounded.Tune,
                            contentDescription = if (isEs) "Personalizar controles y héroe" else "Customize controls and hero",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                    IconButton(onClick = onToggleMusic) {
                        Icon(
                            imageVector = if (playingGameMusic) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                            contentDescription = if (isEs) "Música" else "Toggle music",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = onRestart) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = if (isEs) "Reiniciar nivel" else "Restart level"
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primaryContainer) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                            Text(
                                text = "$runScore pts",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    Surface(shape = RoundedCornerShape(50), color = adventure.visualStyle.badgeColor.copy(alpha = 0.16f)) {
                        Text(
                            text = if (isEs) adventure.visualStyle.labelEs else adventure.visualStyle.labelEn,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = adventure.visualStyle.badgeColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (comboCount > 1) {
                        Surface(shape = RoundedCornerShape(50), color = Color(0xFFFFE082)) {
                            Text(
                                text = "x$comboCount!",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF4A2C00),
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                            )
                        }
                    }
                    if (shieldTimer > 0f) {
                        Surface(shape = RoundedCornerShape(50), color = Color(0xFF8CE6FF)) {
                            Row(
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Icon(Icons.Rounded.Shield, contentDescription = null, tint = Color(0xFF0A3D62), modifier = Modifier.size(12.dp))
                                Text("${shieldTimer.toInt()}s", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Color(0xFF0A3D62))
                            }
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    repeat(4) { i ->
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = if (i < hearts) Color(0xFFE53955) else Color(0x44888888),
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun SnesHoldButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDesc: String,
    isPressed: Boolean,
    onPressChanged: (Boolean) -> Unit,
    tag: String
) {
    ErgonomicHoldButton(
        icon = icon,
        contentDesc = contentDesc,
        isPressed = isPressed,
        onPressChanged = onPressChanged,
        tag = tag
    )
}
