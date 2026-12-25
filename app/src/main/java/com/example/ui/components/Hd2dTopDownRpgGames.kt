package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.VideogameAsset
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import com.example.data.model.ArcadeRankTier
import com.example.media.GameSfxType
import com.example.media.GameSoundEffectsEngine
import com.example.media.SacredMusicEngine
import com.example.media.SacredMusicTrack
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

data class RpgChapterConfig(
    val stageNumber: Int,
    val titleEn: String,
    val titleEs: String,
    @DrawableRes val mapArtworkRes: Int,
    val tintColor: Color,
    val hazardCount: Int,
    val hazardSpeed: Float,
    val musicTrack: SacredMusicTrack
)

enum class TopDownRpgAdventure(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val virtueAwardEn: String,
    val virtueAwardEs: String,
    val visualStyle: GameVisualStyle,
    val difficulty: GameDifficultyTier,
    @DrawableRes val mapArtworkRes: Int,
    val chapters: List<RpgChapterConfig>
) {
    GALILEE_ASSISI_RPG(
        id = "rpg_galilee_assisi",
        titleEn = "Galilee & Assisi Quest (8-Chapter Realistic RPG)",
        titleEs = "Aldea de Galilea y Asís (RPG 8 Capítulos Realista)",
        subtitleEn = "Realistic Painterly Top-Down RPG • Complex 8-Chapter Story, Saints, NPCs & Peace Wave!",
        subtitleEs = "RPG Realista Top-Down • 8 Capítulos, Santos, Diálogos NPC y Onda de Paz",
        virtueAwardEn = "Galilee Grand Hero",
        virtueAwardEs = "Gran Héroe de Galilea",
        visualStyle = GameVisualStyle.REALISTIC,
        difficulty = GameDifficultyTier.COMPLEX,
        mapArtworkRes = R.drawable.img_game_hd2d_galilee_rpg_1798069987803,
        chapters = listOf(
            RpgChapterConfig(1, "Ch. 1: Galilee Village Meadow", "Cap. 1: Aldea de Galilea", R.drawable.img_game_hd2d_galilee_rpg_1798069987803, Color(0x16FFE299), 1, 0.85f, SacredMusicTrack.SNES_GALILEE_RPG),
            RpgChapterConfig(2, "Ch. 2: Sycamore Road of Zacchaeus", "Cap. 2: Camino del Sicómoro", R.drawable.img_story_sycamore_tree_1798068007621, Color(0x18B5F0B0), 2, 1.00f, SacredMusicTrack.SNES_GALILEE_RPG),
            RpgChapterConfig(3, "Ch. 3: Hill of Loaves & Fishes", "Cap. 3: Colina de Panes y Peces", R.drawable.img_story_loaves_fishes_1798067979215, Color(0x20FFBA7A), 2, 1.15f, SacredMusicTrack.AMAZING_GRACE_CHORALE),
            RpgChapterConfig(4, "Ch. 4: David's Harp Pasture", "Cap. 4: Pradera del Arpa de David", R.drawable.img_story_david_harp_1798067957855, Color(0x2088C9FF), 3, 1.28f, SacredMusicTrack.DAVID_GOLDEN_HARP),
            RpgChapterConfig(5, "Ch. 5: Assisi Woodland Chapel", "Cap. 5: Capilla del Bosque de Asís", R.drawable.img_saint_francis_assisi, Color(0x1888E0A0), 3, 1.38f, SacredMusicTrack.ASSISI_WOODLAND_FLUTE),
            RpgChapterConfig(6, "Ch. 6: Sea of Galilee Fishing Pier", "Cap. 6: Muelle del Mar de Galilea", R.drawable.img_classical_calming_storm_1798037956329, Color(0x205A9BE0), 4, 1.48f, SacredMusicTrack.SHEPHERD_FLUTE),
            RpgChapterConfig(7, "Ch. 7: Mount of the Beatitudes", "Cap. 7: Monte de las Bienaventuranzas", R.drawable.img_classical_good_shepherd_1798037955611, Color(0x1CFFE599), 4, 1.58f, SacredMusicTrack.BE_THOU_MY_VISION_HARP),
            RpgChapterConfig(8, "Ch. 8: Pentecost Upper Room", "Cap. 8: Cenáculo de Pentecostés", R.drawable.img_story_pentecost_dove_1798068006120, Color(0x22FFD76B), 5, 1.68f, SacredMusicTrack.JOYFUL_ODE_CREATION)
        )
    ),
    LOURDES_DANIEL_RPG(
        id = "rpg_lourdes_daniel",
        titleEn = "Lourdes & Daniel's Lantern (8-Chapter Anime RPG)",
        titleEs = "Lourdes y Linterna de Daniel (8 Capítulos Anime)",
        subtitleEn = "Anime Starlight Top-Down RPG • 8 Luminous Sanctuaries, Angels, Gentle Lions & Healing Springs!",
        subtitleEs = "RPG Anime de Luz • 8 Santuarios Luminosos, Ángeles, Leones Mansos y Fuentes",
        virtueAwardEn = "Master Lantern Keeper",
        virtueAwardEs = "Maestro de la Linterna",
        visualStyle = GameVisualStyle.ANIME,
        difficulty = GameDifficultyTier.MEDIUM,
        mapArtworkRes = R.drawable.img_game_hd2d_lourdes_grotto_1798070005256,
        chapters = listOf(
            RpgChapterConfig(1, "Ch. 1: Lourdes Starlight Grotto", "Cap. 1: Gruta de Lourdes", R.drawable.img_game_hd2d_lourdes_grotto_1798070005256, Color(0x1E234678), 1, 0.88f, SacredMusicTrack.PEACEFUL_LIONS_NIGHT),
            RpgChapterConfig(2, "Ch. 2: Daniel's Gentle Lions Sanctuary", "Cap. 2: Santuario de los Leones", R.drawable.img_story_daniel_lions_1798068002475, Color(0x243D2B5C), 2, 1.05f, SacredMusicTrack.PEACEFUL_LIONS_NIGHT),
            RpgChapterConfig(3, "Ch. 3: Pyrenean Healing Spring", "Cap. 3: Fuente de Sanación", R.drawable.img_classical_lourdes_grotto_1798052167724, Color(0x1E2A7094), 2, 1.18f, SacredMusicTrack.MARIAN_LULLABY),
            RpgChapterConfig(4, "Ch. 4: Silent Night Bethlehem Path", "Cap. 4: Sendero de Noche de Paz", R.drawable.img_story_nativity_bethlehem_1798067957102, Color(0x241B2D59), 3, 1.30f, SacredMusicTrack.SILENT_NIGHT_LULLABY),
            RpgChapterConfig(5, "Ch. 5: Rose Garden of Fatima", "Cap. 5: Jardín de Fátima", R.drawable.img_art_mary_star_sea, Color(0x1E4B7AA8), 3, 1.40f, SacredMusicTrack.GUADALUPE_SERENADE),
            RpgChapterConfig(6, "Ch. 6: Padre Pio's Friary Cloister", "Cap. 6: Claustro del Padre Pío", R.drawable.img_saint_padre_pio_friar, Color(0x206B4F35), 4, 1.50f, SacredMusicTrack.GREGORIAN_VESPERS),
            RpgChapterConfig(7, "Ch. 7: St. Patrick's Emerald Hill", "Cap. 7: Colina de San Patricio", R.drawable.img_saint_patrick_bishop, Color(0x1A2E7D54), 4, 1.60f, SacredMusicTrack.CELTIC_ABBEY_HARP),
            RpgChapterConfig(8, "Ch. 8: Court of Saints & Angels", "Cap. 8: Corte de Santos y Ángeles", R.drawable.img_classical_saints_communion_1798052165971, Color(0x22FFD870), 5, 1.70f, SacredMusicTrack.JOYFUL_ANGELS_CANTICLE)
        )
    ),
    GUARDIANS_OF_EARTH_RPG(
        id = "rpg_guardians_earth",
        titleEn = "Guardians of Sister Earth (8-Chapter Cartoony Eco-RPG)",
        titleEs = "Guardianes de la Hermana Tierra (RPG Caricatura)",
        subtitleEn = "Cartoony Bright Eco-RPG • Easy & Fun! Meet St. Francis, Rachel Carson, Jane Goodall & Heal 8 Biomes!",
        subtitleEs = "RPG Ecológico Caricatura • ¡Fácil y Divertido! Conoce a San Francisco, Jane Goodall y Sana 8 Biomas",
        virtueAwardEn = "Sister Earth Steward",
        virtueAwardEs = "Guardián de la Hermana Tierra",
        visualStyle = GameVisualStyle.CARTOONY,
        difficulty = GameDifficultyTier.EASY,
        mapArtworkRes = R.drawable.img_art_earth_canticle,
        chapters = listOf(
            RpgChapterConfig(1, "Ch. 1: Pollinator Wildflower Meadow", "Cap. 1: Pradera de Polinizadores", R.drawable.img_earth_garden_1798035484558, Color(0x169CE68A), 1, 0.78f, SacredMusicTrack.ASSISI_WOODLAND_FLUTE),
            RpgChapterConfig(2, "Ch. 2: Clean River Springs", "Cap. 2: Manantiales Limpios", R.drawable.img_art_earth_canticle, Color(0x186CE2F0), 1, 0.88f, SacredMusicTrack.DAWN_HARP),
            RpgChapterConfig(3, "Ch. 3: Coral Reef Sanctuary", "Cap. 3: Santuario de Arrecifes", R.drawable.img_game_hd2d_ocean_ark_1798070005447, Color(0x1C38C2D8), 2, 0.98f, SacredMusicTrack.SNES_OCEAN_VOYAGE),
            RpgChapterConfig(4, "Ch. 4: Ancient Redwood Grove", "Cap. 4: Bosque de Secuoyas", R.drawable.img_homeschool_earth_care, Color(0x1A3D8C56), 2, 1.06f, SacredMusicTrack.SHEPHERD_FLUTE),
            RpgChapterConfig(5, "Ch. 5: Solar & Wind Community", "Cap. 5: Comunidad Solar y Eólica", R.drawable.img_story_creation_garden_1798067957974, Color(0x1CFFE082), 2, 1.14f, SacredMusicTrack.JOYFUL_ODE_CREATION),
            RpgChapterConfig(6, "Ch. 6: Sea Turtle Nesting Beach", "Cap. 6: Playa de Tortugas Marinas", R.drawable.img_kids_ark_wonder_1798037955431, Color(0x1A62D4E8), 3, 1.22f, SacredMusicTrack.CELTIC_ABBEY_HARP),
            RpgChapterConfig(7, "Ch. 7: Monarch Migration Reserve", "Cap. 7: Reserva de Mariposas Monarca", R.drawable.img_juan_diego_garden_1798037980907, Color(0x1CFFB74D), 3, 1.30f, SacredMusicTrack.GUADALUPE_SERENADE),
            RpgChapterConfig(8, "Ch. 8: Starry Biosphere Celebration", "Cap. 8: Celebración de la Biósfera", R.drawable.img_art_god_father_creation, Color(0x20689BE8), 3, 1.38f, SacredMusicTrack.CATHEDRAL_CHORALE)
        )
    ),
    PARABLES_KINGDOM_RPG(
        id = "rpg_parables_kingdom",
        titleEn = "Parables of the Kingdom (8-Chapter Realistic RPG)",
        titleEs = "Parábolas del Reino (8 Capítulos Realista)",
        subtitleEn = "Realistic Storybook Bible RPG • Live 8 Beloved Parables of Jesus—Good Samaritan, Prodigal Son & More!",
        subtitleEs = "RPG Bíblico Realista • Vive 8 Parábolas de Jesús: Buen Samaritano, Hijo Pródigo y Más",
        virtueAwardEn = "Keeper of the Parables",
        virtueAwardEs = "Guardián de las Parábolas",
        visualStyle = GameVisualStyle.REALISTIC,
        difficulty = GameDifficultyTier.MEDIUM,
        mapArtworkRes = R.drawable.img_story_good_samaritan,
        chapters = listOf(
            RpgChapterConfig(1, "Ch. 1: Road of the Good Samaritan", "Cap. 1: Camino del Buen Samaritano", R.drawable.img_story_good_samaritan, Color(0x1CFFCC80), 1, 0.85f, SacredMusicTrack.SNES_GALILEE_RPG),
            RpgChapterConfig(2, "Ch. 2: Embrace of the Prodigal Son", "Cap. 2: Abrazo del Hijo Pródigo", R.drawable.img_story_prodigal_son_embrace, Color(0x1EFFB775), 2, 0.98f, SacredMusicTrack.AMAZING_GRACE_CHORALE),
            RpgChapterConfig(3, "Ch. 3: Hills of the Lost Sheep", "Cap. 3: Colinas de la Oveja Perdida", R.drawable.img_classical_good_shepherd_1798037955611, Color(0x1A9AE08C), 2, 1.10f, SacredMusicTrack.SHEPHERD_FLUTE),
            RpgChapterConfig(4, "Ch. 4: Mustard Seed Garden", "Cap. 4: Jardín del Grano de Mostaza", R.drawable.img_story_creation_garden_1798067957974, Color(0x1AA8E88C), 3, 1.22f, SacredMusicTrack.DAWN_HARP),
            RpgChapterConfig(5, "Ch. 5: Pearl of Great Price Harbor", "Cap. 5: Puerto de la Perla Preciosa", R.drawable.img_art_mary_star_sea, Color(0x1E62B0E8), 3, 1.32f, SacredMusicTrack.BE_THOU_MY_VISION_HARP),
            RpgChapterConfig(6, "Ch. 6: House Built on Solid Rock", "Cap. 6: Casa sobre la Roca Firme", R.drawable.img_classical_calming_storm_1798037956329, Color(0x224A6D9C), 3, 1.42f, SacredMusicTrack.HEROIC_RED_SEA),
            RpgChapterConfig(7, "Ch. 7: Sower's Golden Harvest Field", "Cap. 7: Campo del Sembrador", R.drawable.img_story_loaves_fishes_1798067979215, Color(0x1CFFE082), 4, 1.52f, SacredMusicTrack.ST_CECILIA_STRINGS),
            RpgChapterConfig(8, "Ch. 8: Joyful Banquet of the King", "Cap. 8: Banquete Alegre del Rey", R.drawable.img_art_jesus_sacred_heart, Color(0x20FFD56B), 4, 1.62f, SacredMusicTrack.JOYFUL_ODE_CREATION)
        )
    )
}

private data class RpgQuestNode(
    val id: String,
    val x: Float,
    val y: Float,
    val labelEn: String,
    val labelEs: String,
    val dialogueEn: String,
    val dialogueEs: String,
    val color: Color,
    val isAngelOrSaint: Boolean = false,
    val completed: Boolean = false
)

private data class RpgShadowOrb(
    val centerX: Float,
    val centerY: Float,
    val radiusX: Float,
    val radiusY: Float,
    val speed: Float,
    val phase: Float,
    val calmedTimer: Float = 0f
)

private fun buildRpgChapterNodes(adventure: TopDownRpgAdventure, stageNum: Int): List<RpgQuestNode> {
    val base = when (adventure) {
        TopDownRpgAdventure.GALILEE_ASSISI_RPG -> listOf(
            RpgQuestNode("n1", 0.22f, 0.26f, "St. Francis", "San Francisco", "Peace and All Good! Gather the barley loaves and guide our little lamb home!", "¡Paz y Bien! ¡Recoge los panes y guía a nuestra ovejita a casa!", Color(0xFF9C724A), isAngelOrSaint = true),
            RpgQuestNode("n2", 0.78f, 0.24f, "Lost Lamb", "Oveja Perdida", "Baa! You found the gentle lost lamb—it skips happily beside you! (+200 pts)", "¡Beee! ¡Encontraste la ovejita perdida y camina feliz contigo! (+200 pts)", Color(0xFFFFF8E8)),
            RpgQuestNode("n3", 0.24f, 0.76f, "5 Loaves & Fish", "5 Panes y Peces", "You shared fresh barley loaves and fish with the whole village! (+200 pts)", "¡Compartiste panes y peces frescos con toda la aldea! (+200 pts)", Color(0xFFF2B652)),
            RpgQuestNode("n4", 0.76f, 0.74f, "Village Shrine", "Santuario", "Jesus smiles warmly: 'Blessed are the peacemakers! Your kindness lit up the village!'", "Jesús sonríe con ternura: '¡Bienaventurados los que construyen la paz!'", Color(0xFFFFDC68), isAngelOrSaint = true)
        )
        TopDownRpgAdventure.LOURDES_DANIEL_RPG -> listOf(
            RpgQuestNode("l1", 0.22f, 0.28f, "St. Bernadette", "Sta. Bernardita", "Carry this warm lantern—Our Lady's spring shines in the heart of peace!", "¡Lleva esta linterna—la fuente de la Virgen brilla con paz!", Color(0xFF6BA6D9), isAngelOrSaint = true),
            RpgQuestNode("l2", 0.76f, 0.24f, "Gentle Lion", "León Manso", "Your Peace Wave made Daniel's lion purr like a cozy kitten under the stars! (+200 pts)", "¡Tu Onda de Paz hizo que el león de Daniel ronroneara feliz! (+200 pts)", Color(0xFFE09F43)),
            RpgQuestNode("l3", 0.24f, 0.76f, "Angel Lantern", "Linterna Ángel", "Lumi the Cherub lit the golden starlight lantern with a joyful melody! (+200 pts)", "¡Lumi el Querubín encendió la linterna dorada con música celestial! (+200 pts)", Color(0xFFFFE57D), isAngelOrSaint = true),
            RpgQuestNode("l4", 0.78f, 0.76f, "Healing Spring", "Fuente Viva", "Holy Mother Mary: 'Drink of God's peace and carry His gentle light everywhere!'", "Madre María: '¡Bebe de la paz de Dios y lleva Su luz a todas partes!'", Color(0xFF6CE5E8))
        )
        TopDownRpgAdventure.GUARDIANS_OF_EARTH_RPG -> listOf(
            RpgQuestNode("e1", 0.22f, 0.26f, "Rachel Carson", "Rachel Carson", "Every wildflower and songbird matters! Let's keep Sister Water sparkling clean.", "¡Cada flor silvestre y ave importa! Mantengamos limpia la Hermana Agua.", Color(0xFF4CAF50), isAngelOrSaint = true),
            RpgQuestNode("e2", 0.78f, 0.26f, "Endangered Turtle", "Tortuga Marina", "You cleared plastic from the reef and guided the baby sea turtle safely to the sea! (+200 pts)", "¡Limpiaste el arrecife y guiaste a la tortuguita al mar! (+200 pts)", Color(0xFF26A69A)),
            RpgQuestNode("e3", 0.24f, 0.74f, "Solar Sapling", "Brote Solar", "You planted native trees and activated a clean solar well for the whole valley! (+200 pts)", "¡Plantaste árboles nativos y activaste un pozo solar limpio! (+200 pts)", Color(0xFFFFCA28)),
            RpgQuestNode("e4", 0.76f, 0.74f, "Dr. Jane & St. Francis", "Jane y San Francisco", "Together faith and science protect all creatures great and small! Laudato Si'!", "¡Juntas la fe y la ciencia protegen a todas las criaturas! ¡Laudato Si'!", Color(0xFF81C784), isAngelOrSaint = true)
        )
        TopDownRpgAdventure.PARABLES_KINGDOM_RPG -> listOf(
            RpgQuestNode("p1", 0.22f, 0.26f, "Kind Samaritan", "Buen Samaritano", "Love your neighbor as yourself! Bring healing oil and warm hospitality to the traveler.", "¡Ama a tu prójimo como a ti mismo! Lleva alivio y hospitalidad al viajero.", Color(0xFFE09F43), isAngelOrSaint = true),
            RpgQuestNode("p2", 0.78f, 0.25f, "Mustard Seed", "Grano de Mostaza", "Even faith as tiny as a mustard seed grows into a giant tree welcoming every bird! (+200 pts)", "¡Hasta una fe pequeña como un grano de mostaza crece en un gran árbol! (+200 pts)", Color(0xFF8BC34A)),
            RpgQuestNode("p3", 0.24f, 0.75f, "Shining Pearl", "Perla Preciosa", "You found the Pearl of Great Price—God's boundless love and mercy! (+200 pts)", "¡Encontraste la Perla Preciosa—el amor infinito y misericordia de Dios! (+200 pts)", Color(0xFF80DEEA)),
            RpgQuestNode("p4", 0.76f, 0.75f, "Merciful Father", "Padre Misericordioso", "Welcome home, beloved child! Rejoice at the Banquet of Love and Forgiveness!", "¡Bienvenido a casa, hijo amado! ¡Alégrate en el Banquete del Amor y Perdón!", Color(0xFFFFD863), isAngelOrSaint = true)
        )
    }
    if (stageNum >= 3) {
        return base + RpgQuestNode(
            "bonus_$stageNum",
            0.50f,
            0.22f + (stageNum % 2) * 0.56f,
            "Golden Relic",
            "Reliquia Dorada",
            "Secret Chapter $stageNum Relic discovered! Extra +350 pts & Blessing Aura!",
            "¡Reliquia Secreta del Capítulo $stageNum descubierta! ¡+350 pts extra!",
            Color(0xFFFFD54F),
            isAngelOrSaint = true
        )
    }
    return base
}

private fun buildRpgHazards(chapter: RpgChapterConfig): List<RpgShadowOrb> =
    List(chapter.hazardCount) { i ->
        RpgShadowOrb(
            centerX = 0.30f + (i % 3) * 0.19f,
            centerY = 0.34f + (i % 2) * 0.32f,
            radiusX = 0.14f + (i % 2) * 0.05f,
            radiusY = 0.11f + (i % 3) * 0.04f,
            speed = (0.95f + i * 0.16f) * chapter.hazardSpeed,
            phase = i * 1.4f
        )
    }

@Composable
fun Hd2dTopDownRpgPlay(
    adventure: TopDownRpgAdventure,
    isEs: Boolean,
    initialChapterIndex: Int = 0,
    onStageClearedPoints: (gameId: String, pointsEarned: Int, runTotalScore: Int, stageNumber: Int) -> Unit,
    onWinVirtue: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalChapters = adventure.chapters.size
    val controlPrefsState = rememberGameControlPrefs()
    val controlPrefs = controlPrefsState.value
    var showCustomizer by remember { mutableStateOf(false) }

    var chapterIndex by remember(adventure) { mutableIntStateOf(initialChapterIndex.coerceIn(0, adventure.chapters.lastIndex)) }
    val chapter = adventure.chapters[chapterIndex]

    var heroX by remember(adventure, chapterIndex) { mutableFloatStateOf(0.50f) }
    var heroY by remember(adventure, chapterIndex) { mutableFloatStateOf(0.52f) }
    var facingX by remember(adventure, chapterIndex) { mutableFloatStateOf(0f) }
    var facingY by remember(adventure, chapterIndex) { mutableFloatStateOf(1f) }
    var upHeld by remember(adventure, chapterIndex) { mutableStateOf(false) }
    var downHeld by remember(adventure, chapterIndex) { mutableStateOf(false) }
    var leftHeld by remember(adventure, chapterIndex) { mutableStateOf(false) }
    var rightHeld by remember(adventure, chapterIndex) { mutableStateOf(false) }
    var auraPulse by remember(adventure, chapterIndex) { mutableFloatStateOf(0f) }
    var elapsedSec by remember(adventure, chapterIndex) { mutableFloatStateOf(0f) }
    var footstepTimer by remember(adventure, chapterIndex) { mutableFloatStateOf(0f) }
    var ambientTimer by remember(adventure, chapterIndex) { mutableFloatStateOf(5.0f) }
    var nodes by remember(adventure, chapterIndex) { mutableStateOf(buildRpgChapterNodes(adventure, chapter.stageNumber)) }
    var hazards by remember(adventure, chapterIndex) { mutableStateOf(buildRpgHazards(chapter)) }
    var speakerTitle by remember(adventure, chapterIndex) {
        mutableStateOf(if (isEs) "Guía de Misión" else "Quest Guide")
    }
    var dialogueBox by remember(adventure, chapterIndex) {
        mutableStateOf(
            if (isEs) {
                "Cap. ${chapter.stageNumber}/$totalChapters: Explora con las flechas y habla con cada personaje. ¡Usa Onda de Paz para calmar sombras!"
            } else {
                "Ch. ${chapter.stageNumber}/$totalChapters: Explore with the D-Pad and meet every NPC! Tap Peace Wave to calm drifting shadows for +150 pts!"
            }
        )
    }
    var runScore by remember(adventure) { mutableIntStateOf(0) }
    var chapterCleared by remember(adventure, chapterIndex) { mutableStateOf(false) }
    var allCleared by remember(adventure) { mutableStateOf(false) }
    var lastChapterBonus by remember(adventure, chapterIndex) { mutableIntStateOf(0) }

    val activeMusic by SacredMusicEngine.activeTrack.collectAsStateWithLifecycle()
    val musicPlaying by SacredMusicEngine.isPlaying.collectAsStateWithLifecycle()
    val playingMusic = musicPlaying && activeMusic == chapter.musicTrack

    DisposableEffect(adventure, chapterIndex) {
        SacredMusicEngine.play(chapter.musicTrack)
        onDispose {
            if (SacredMusicEngine.activeTrack.value == chapter.musicTrack) {
                SacredMusicEngine.stop()
            }
        }
    }

    val playSfx: (GameSfxType) -> Unit = { type ->
        if (controlPrefsState.value.sfxEnabled) {
            GameSoundEffectsEngine.play(type)
        }
    }

    LaunchedEffect(adventure, chapterIndex, chapterCleared) {
        if (chapterCleared) return@LaunchedEffect
        var lastNanos = 0L
        while (!chapterCleared) {
            withFrameNanos { now ->
                if (lastNanos == 0L) {
                    lastNanos = now
                    return@withFrameNanos
                }
                val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0.001f, 0.05f)
                lastNanos = now
                elapsedSec += dt
                if (auraPulse > 0f) auraPulse = (auraPulse - dt * 1.7f).coerceAtLeast(0f)

                if (controlPrefsState.value.ambientEnabled) {
                    ambientTimer -= dt
                    if (ambientTimer <= 0f) {
                        ambientTimer = 8.0f + (chapterIndex % 3) * 1.5f
                        GameSoundEffectsEngine.play(
                            if (chapterIndex % 2 == 0) GameSfxType.AMBIENT_BIRD else GameSfxType.AMBIENT_BELL
                        )
                    }
                }

                val speed = 0.32f
                var dx = 0f
                var dy = 0f
                if (leftHeld) dx -= 1f
                if (rightHeld) dx += 1f
                if (upHeld) dy -= 1f
                if (downHeld) dy += 1f
                if (dx != 0f || dy != 0f) {
                    val len = hypot(dx, dy)
                    facingX = dx / len
                    facingY = dy / len
                    heroX = (heroX + (dx / len) * speed * dt).coerceIn(0.08f, 0.92f)
                    heroY = (heroY + (dy / len) * speed * dt).coerceIn(0.10f, 0.90f)
                    footstepTimer -= dt
                    if (footstepTimer <= 0f) {
                        footstepTimer = 0.30f
                        playSfx(GameSfxType.FOOTSTEP)
                    }
                }

                var hazardsChanged = false
                val updatedHazards = hazards.map { hz ->
                    val hx = hz.centerX + cos(elapsedSec * hz.speed + hz.phase) * hz.radiusX
                    val hy = hz.centerY + sin(elapsedSec * hz.speed + hz.phase) * hz.radiusY
                    var nextTimer = (hz.calmedTimer - dt).coerceAtLeast(0f)
                    if (auraPulse > 0.45f && nextTimer <= 0f && hypot(heroX - hx, heroY - hy) < 0.24f) {
                        nextTimer = 5.5f
                        runScore += 150
                        playSfx(GameSfxType.BLESSING_CHIME)
                        hazardsChanged = true
                    } else if (nextTimer <= 0f && hypot(heroX - hx, heroY - hy) < 0.065f) {
                        heroX = (heroX + (0.5f - heroX) * 0.22f).coerceIn(0.1f, 0.9f)
                        heroY = (heroY + (0.5f - heroY) * 0.22f).coerceIn(0.1f, 0.9f)
                        playSfx(GameSfxType.GENTLE_BUMP)
                        speakerTitle = if (isEs) "Consejo de Luz" else "Light Tip"
                        dialogueBox = if (isEs) {
                            "¡Toca Onda de Paz para transformar las sombras en luz dorada y ganar +150 pts!"
                        } else {
                            "Tap Peace Wave to turn drifting shadows into golden light for +150 pts!"
                        }
                    }
                    if (nextTimer != hz.calmedTimer) hazardsChanged = true
                    hz.copy(calmedTimer = nextTimer)
                }
                if (hazardsChanged) hazards = updatedHazards

                var changed = false
                val updated = nodes.map { node ->
                    if (!node.completed && hypot(heroX - node.x, heroY - node.y) < 0.12f) {
                        changed = true
                        runScore += if (node.id.startsWith("bonus_")) 350 else 200
                        speakerTitle = if (isEs) node.labelEs else node.labelEn
                        dialogueBox = if (isEs) node.dialogueEs else node.dialogueEn
                        playSfx(if (node.isAngelOrSaint) GameSfxType.NPC_TALK else GameSfxType.COLLECT_ROSE)
                        node.copy(completed = true)
                    } else node
                }
                if (changed) {
                    nodes = updated
                    if (updated.all { it.completed }) {
                        val bonus = 600 + chapter.stageNumber * 300
                        lastChapterBonus = bonus
                        runScore += bonus
                        chapterCleared = true
                        playSfx(GameSfxType.VICTORY_FANFARE)
                        onStageClearedPoints(adventure.id, bonus + 400, runScore, chapter.stageNumber)
                        if (chapterIndex == adventure.chapters.lastIndex) {
                            allCleared = true
                            onWinVirtue(if (isEs) adventure.virtueAwardEs else adventure.virtueAwardEn)
                        }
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

    val doneCount = nodes.count { it.completed }
    val btnDp = controlPrefs.buttonSizeDp.dp

    val viewportBox: @Composable (Modifier) -> Unit = { mod ->
        Box(
            modifier = mod
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFF14243B))
        ) {
            Image(
                painter = painterResource(id = chapter.mapArtworkRes),
                contentDescription = chapter.titleEn,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        scaleX = 1.30f
                        scaleY = 1.30f
                        translationX = (0.5f - heroX) * 115f
                        translationY = (0.5f - heroY) * 85f
                    }
            )
            Box(modifier = Modifier.fillMaxSize().background(chapter.tintColor))
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.radialGradient(colors = listOf(Color.Transparent, Color(0x5C0B1526))))
            )

            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // Ambient fireflies & floating golden petals across top-down map
                for (i in 0 until 12) {
                    val fx = ((i * 83f + elapsedSec * (14f + (i % 3) * 4f)) % w)
                    val fy = ((i * 57f + sin(elapsedSec * 2.0f + i) * 18f) % h).coerceIn(10f, h - 10f)
                    drawCircle(color = Color(0x66FFF2A6), radius = 2.8f, center = Offset(fx, fy))
                }

                // Quest NPCs & Relics
                nodes.forEach { node ->
                    val nx = w * node.x
                    val ny = h * node.y
                    if (node.isAngelOrSaint) {
                        drawStylizedNpcSprite(
                            cx = nx,
                            footY = ny + 18f,
                            robeColor = node.color,
                            accentColor = Color(0xFFFFE57F),
                            talked = node.completed,
                            elapsedSec = elapsedSec,
                            style = adventure.visualStyle
                        )
                    } else {
                        val bob = sin(elapsedSec * 3.5f + node.x * 10f) * 4f
                        val ringColor = if (node.completed) Color(0x8862E39E) else Color(0xBBFFE478)
                        drawCircle(color = ringColor, radius = if (node.completed) 15f else 22f + bob * 0.4f, center = Offset(nx, ny))
                        drawCircle(color = node.color, radius = 11f, center = Offset(nx, ny + bob * 0.4f))
                        drawCircle(color = Color.White, radius = 3.5f, center = Offset(nx - 2f, ny - 2f + bob * 0.4f))
                    }
                }

                // Patrolling Shadow Orbs
                hazards.forEach { hz ->
                    val hx = w * (hz.centerX + cos(elapsedSec * hz.speed + hz.phase) * hz.radiusX)
                    val hy = h * (hz.centerY + sin(elapsedSec * hz.speed + hz.phase) * hz.radiusY)
                    if (hz.calmedTimer > 0f) {
                        drawCircle(color = Color(0x66FFE98A), radius = 18f, center = Offset(hx, hy))
                        drawCircle(color = Color(0xFFFFF4BD), radius = 7f, center = Offset(hx, hy))
                    } else {
                        drawCircle(color = Color(0x66241840), radius = 18f, center = Offset(hx, hy))
                        drawCircle(color = Color(0xFF473373), radius = 11f, center = Offset(hx, hy))
                        drawCircle(color = Color(0xFFFFD54F), radius = 2.5f, center = Offset(hx - 3.5f, hy - 1f))
                        drawCircle(color = Color(0xFFFFD54F), radius = 2.5f, center = Offset(hx + 3.5f, hy - 1f))
                    }
                }

                // Peace Aura Burst Ring
                val hx = w * heroX
                val hy = h * heroY
                if (auraPulse > 0f) {
                    val r = (1f - auraPulse) * 98f + 20f
                    drawCircle(
                        color = Color(0xFFFFE57F).copy(alpha = auraPulse * 0.72f),
                        radius = r,
                        center = Offset(hx, hy)
                    )
                }

                // Stylized Selected Playable Hero Sprite!
                drawStylizedHeroSprite(
                    cx = hx,
                    footY = hy + 18f,
                    facingRight = facingX >= -0.05f,
                    isMoving = upHeld || downHeld || leftHeld || rightHeld,
                    elapsedSec = elapsedSec,
                    avatar = controlPrefs.avatar,
                    style = adventure.visualStyle,
                    shieldActive = auraPulse > 0.2f
                )
            }

            if (chapterCleared) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xDD102138)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.Star, contentDescription = null, tint = Color(0xFFFFD863), modifier = Modifier.size(44.dp))
                        Text(
                            text = if (allCleared) {
                                if (isEs) "¡Todos los $totalChapters Capítulos Completados!" else "All $totalChapters RPG Chapters Completed!"
                            } else {
                                if (isEs) "¡Capítulo ${chapter.stageNumber}/$totalChapters Completado!" else "Chapter ${chapter.stageNumber}/$totalChapters Cleared!"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) "Bono: +$lastChapterBonus pts • Total: $runScore pts" else "Chapter Bonus: +$lastChapterBonus pts • Total: $runScore pts",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF6E7C8)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            if (!allCleared) {
                                Button(
                                    onClick = {
                                        chapterIndex += 1
                                        chapterCleared = false
                                    },
                                    modifier = Modifier.testTag("rpg_next_chapter_button")
                                ) {
                                    Text(if (isEs) "Siguiente (${chapterIndex + 2}/$totalChapters)" else "Next Chapter (${chapterIndex + 2}/$totalChapters)")
                                }
                            } else {
                                Button(
                                    onClick = {
                                        chapterIndex = 0
                                        runScore = 0
                                        allCleared = false
                                        chapterCleared = false
                                    }
                                ) {
                                    Text(if (isEs) "Jugar Otra Vez" else "Play All $totalChapters Again")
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

    val dpadControls: @Composable () -> Unit = {
        val compactSize = (controlPrefs.buttonSizeDp * 0.88f).coerceAtLeast(48f).dp
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
            ErgonomicHoldButton(Icons.Rounded.ArrowUpward, "Move Up", upHeld, { upHeld = it }, "rpg_dpad_up", compactSize, controlPrefs.buttonOpacity)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ErgonomicHoldButton(Icons.AutoMirrored.Rounded.ArrowBack, "Move Left", leftHeld, { leftHeld = it }, "rpg_dpad_left", compactSize, controlPrefs.buttonOpacity)
                ErgonomicHoldButton(Icons.AutoMirrored.Rounded.ArrowForward, "Move Right", rightHeld, { rightHeld = it }, "rpg_dpad_right", compactSize, controlPrefs.buttonOpacity)
            }
            ErgonomicHoldButton(Icons.Rounded.ArrowDownward, "Move Down", downHeld, { downHeld = it }, "rpg_dpad_down", compactSize, controlPrefs.buttonOpacity)
        }
    }

    val peaceWaveButton: @Composable () -> Unit = {
        Button(
            onClick = {
                auraPulse = 1f
                playSfx(GameSfxType.BLESSING_CHIME)
            },
            modifier = Modifier
                .height(btnDp.coerceAtLeast(52.dp))
                .testTag("rpg_peace_aura_button")
        ) {
            Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (isEs) "Onda de Paz" else "Peace Wave",
                fontWeight = FontWeight.Bold
            )
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isLandscape = maxWidth > maxHeight
        if (isLandscape) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                RpgCompactHeader(
                    chapter = chapter,
                    totalChapters = totalChapters,
                    adventure = adventure,
                    isEs = isEs,
                    doneCount = doneCount,
                    totalNodes = nodes.size,
                    runScore = runScore,
                    playingMusic = playingMusic,
                    onClose = onClose,
                    onOpenCustomizer = { showCustomizer = true },
                    onToggleMusic = { SacredMusicEngine.toggleTrack(chapter.musicTrack) },
                    onRestart = {
                        heroX = 0.50f; heroY = 0.52f
                        nodes = buildRpgChapterNodes(adventure, chapter.stageNumber)
                        hazards = buildRpgHazards(chapter)
                        chapterCleared = false
                    }
                )
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (controlPrefs.handedness == ControlHandedness.LEFT_HANDED) {
                        peaceWaveButton()
                    } else {
                        dpadControls()
                    }
                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                        viewportBox(Modifier.fillMaxSize())
                        GameNpcDialogueCard(
                            speakerName = speakerTitle,
                            dialogueText = dialogueBox,
                            isEs = isEs,
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(6.dp)
                        )
                    }
                    if (controlPrefs.handedness == ControlHandedness.LEFT_HANDED) {
                        dpadControls()
                    } else {
                        peaceWaveButton()
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RpgCompactHeader(
                    chapter = chapter,
                    totalChapters = totalChapters,
                    adventure = adventure,
                    isEs = isEs,
                    doneCount = doneCount,
                    totalNodes = nodes.size,
                    runScore = runScore,
                    playingMusic = playingMusic,
                    onClose = onClose,
                    onOpenCustomizer = { showCustomizer = true },
                    onToggleMusic = { SacredMusicEngine.toggleTrack(chapter.musicTrack) },
                    onRestart = {
                        heroX = 0.50f; heroY = 0.52f
                        nodes = buildRpgChapterNodes(adventure, chapter.stageNumber)
                        hazards = buildRpgHazards(chapter)
                        chapterCleared = false
                    }
                )

                viewportBox(
                    Modifier
                        .fillMaxWidth()
                        .height(310.dp)
                )

                GameNpcDialogueCard(
                    speakerName = speakerTitle,
                    dialogueText = dialogueBox,
                    isEs = isEs
                )

                Spacer(Modifier.height(controlPrefs.bottomLiftDp.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = if (controlPrefs.handedness == ControlHandedness.COMPACT_CENTER) {
                        Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
                    } else {
                        Arrangement.SpaceBetween
                    }
                ) {
                    if (controlPrefs.handedness == ControlHandedness.LEFT_HANDED) {
                        peaceWaveButton()
                        dpadControls()
                    } else {
                        dpadControls()
                        peaceWaveButton()
                    }
                }
            }
        }
    }
}

@Composable
private fun RpgCompactHeader(
    chapter: RpgChapterConfig,
    totalChapters: Int,
    adventure: TopDownRpgAdventure,
    isEs: Boolean,
    doneCount: Int,
    totalNodes: Int,
    runScore: Int,
    playingMusic: Boolean,
    onClose: () -> Unit,
    onOpenCustomizer: () -> Unit,
    onToggleMusic: () -> Unit,
    onRestart: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, adventure.visualStyle.badgeColor.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onClose, modifier = Modifier.testTag("rpg_close_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = if (isEs) "Volver a Juegos" else "Back to Arcade")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isEs) chapter.titleEs else chapter.titleEn,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (isEs) {
                        "Cap. ${chapter.stageNumber}/$totalChapters • Misiones: $doneCount/$totalNodes • $runScore pts"
                    } else {
                        "Ch. ${chapter.stageNumber}/$totalChapters • Quests: $doneCount/$totalNodes • $runScore pts"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            Row {
                IconButton(onClick = onOpenCustomizer, modifier = Modifier.testTag("rpg_open_customizer_button")) {
                    Icon(Icons.Rounded.Tune, contentDescription = if (isEs) "Personalizar controles y héroe" else "Customize controls and hero", tint = MaterialTheme.colorScheme.secondary)
                }
                IconButton(onClick = onToggleMusic) {
                    Icon(
                        imageVector = if (playingMusic) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                        contentDescription = if (isEs) "Música RPG" else "Toggle RPG music",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onRestart) {
                    Icon(Icons.Rounded.Refresh, contentDescription = if (isEs) "Reiniciar capítulo" else "Restart chapter")
                }
            }
        }
    }
}

sealed interface ActiveHd2dGame {
    data class SideScroller(val game: SideScrollerAdventure) : ActiveHd2dGame
    data class TopDownRpg(val game: TopDownRpgAdventure) : ActiveHd2dGame
}

/**
 * Full 100% Offline Multi-Style 8-Game Faith & Earth-Care Arcade Hub (Anime, Cartoony & Realistic)
 * with Hero Avatar Selector, Ergonomic Control Customizer, Difficulty Badges, and 7-Tier Rank Crest.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KidsHd2dArcadeHub(
    isEs: Boolean,
    totalPoints: Int,
    bestScores: Map<String, Int>,
    highestStages: Map<String, Int>,
    onLaunchGame: (ActiveHd2dGame) -> Unit,
    modifier: Modifier = Modifier
) {
    val rank = ArcadeRankTier.forPoints(totalPoints)
    val nextRank = ArcadeRankTier.nextTierFor(totalPoints)
    val progressToNext = ArcadeRankTier.progressToNext(totalPoints)
    val controlPrefsState = rememberGameControlPrefs()
    var showCustomizer by remember { mutableStateOf(false) }
    var selectedStyleFilter by remember { mutableStateOf<GameVisualStyle?>(null) }

    if (showCustomizer) {
        GameControlCustomizerDialog(
            isEs = isEs,
            prefs = controlPrefsState.value,
            onUpdate = { controlPrefsState.value = it },
            onDismiss = { showCustomizer = false }
        )
    }

    val filteredSideScrollers = remember(selectedStyleFilter) {
        SideScrollerAdventure.entries.filter { selectedStyleFilter == null || it.visualStyle == selectedStyleFilter }
    }
    val filteredRpgs = remember(selectedStyleFilter) {
        TopDownRpgAdventure.entries.filter { selectedStyleFilter == null || it.visualStyle == selectedStyleFilter }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Sacred Adventurer Ranking & Points Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
            ),
            border = BorderStroke(1.5.dp, rank.badgeColor.copy(alpha = 0.65f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("arcade_rank_card")
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = rank.badgeColor,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                        Column {
                            Text(
                                text = if (isEs) "Rango Sagrado Actual" else "Sacred Adventurer Rank",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                            Text(
                                text = if (isEs) rank.titleEs else rank.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primary) {
                        Text(
                            text = "$totalPoints pts",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }

                LinearProgressIndicator(
                    progress = { progressToNext },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (nextRank != null) {
                            val remaining = (nextRank.minPoints - totalPoints).coerceAtLeast(0)
                            if (isEs) "Próximo: ${nextRank.titleEs} ($remaining pts)" else "Next: ${nextRank.titleEn} ($remaining pts)"
                        } else {
                            if (isEs) "¡Rango Máximo Alcanzado!" else "Max Sacred Light Rank Reached!"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                    FilledTonalButton(
                        onClick = { showCustomizer = true },
                        modifier = Modifier.testTag("arcade_hub_customize_button")
                    ) {
                        Icon(Icons.Rounded.Tune, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = if (isEs) "Héroe: ${controlPrefsState.value.avatar.nameEs}" else "Hero: ${controlPrefsState.value.avatar.nameEn}",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(Icons.Rounded.VideogameAsset, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Column {
                Text(
                    text = if (isEs) {
                        "8 Aventuras de Fe, Biblia y Cuidado de la Tierra (64 Niveles Offline)"
                    } else {
                        "8 Faith, Bible & Earth-Care Adventures (64 Levels Offline)"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isEs) {
                        "Estilos Anime, Caricatura y Realista • Rotación horizontal/vertical, NPCs con historia, controles personalizables y SFX."
                    } else {
                        "Anime, Cartoony & Realistic styles • Rotate portrait/landscape, story NPCs, custom hand controls, music & SFX!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Visual Style Filter Chips (All / Anime / Cartoony / Realistic)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FilterChip(
                selected = selectedStyleFilter == null,
                onClick = { selectedStyleFilter = null },
                label = { Text(if (isEs) "Todos (8)" else "All Styles (8)") },
                modifier = Modifier.testTag("arcade_style_filter_all")
            )
            GameVisualStyle.entries.forEach { style ->
                FilterChip(
                    selected = selectedStyleFilter == style,
                    onClick = { selectedStyleFilter = style },
                    label = { Text(if (isEs) style.labelEs else style.labelEn) },
                    modifier = Modifier.testTag("arcade_style_filter_${style.name.lowercase()}")
                )
            }
        }

        // 2D Side-Scroller Cards (4 Games × 8 Levels)
        filteredSideScrollers.forEach { adv ->
            ArcadeGameLaunchCard(
                title = if (isEs) adv.titleEs else adv.titleEn,
                subtitle = if (isEs) adv.subtitleEs else adv.subtitleEn,
                styleBadge = if (isEs) adv.visualStyle.labelEs else adv.visualStyle.labelEn,
                styleColor = adv.visualStyle.badgeColor,
                difficultyBadge = if (isEs) adv.difficulty.labelEs else adv.difficulty.labelEn,
                genreBadge = if (isEs) "2D Plataformas • ${adv.stages.size} Niveles" else "Side-Scroller • ${adv.stages.size} Levels",
                bestScore = bestScores[adv.id] ?: 0,
                highestStage = highestStages[adv.id] ?: 0,
                maxStages = adv.stages.size,
                artRes = adv.bgArtworkRes,
                isEs = isEs,
                tag = "launch_${adv.id}",
                onPlay = { onLaunchGame(ActiveHd2dGame.SideScroller(adv)) }
            )
        }

        // Top-Down HD-2D RPG Cards (4 Games × 8 Chapters)
        filteredRpgs.forEach { rpg ->
            ArcadeGameLaunchCard(
                title = if (isEs) rpg.titleEs else rpg.titleEn,
                subtitle = if (isEs) rpg.subtitleEs else rpg.subtitleEn,
                styleBadge = if (isEs) rpg.visualStyle.labelEs else rpg.visualStyle.labelEn,
                styleColor = rpg.visualStyle.badgeColor,
                difficultyBadge = if (isEs) rpg.difficulty.labelEs else rpg.difficulty.labelEn,
                genreBadge = if (isEs) "RPG Top-Down • ${rpg.chapters.size} Capítulos" else "Top-Down RPG • ${rpg.chapters.size} Chapters",
                bestScore = bestScores[rpg.id] ?: 0,
                highestStage = highestStages[rpg.id] ?: 0,
                maxStages = rpg.chapters.size,
                artRes = rpg.mapArtworkRes,
                isEs = isEs,
                tag = "launch_${rpg.id}",
                onPlay = { onLaunchGame(ActiveHd2dGame.TopDownRpg(rpg)) }
            )
        }
    }
}

@Composable
private fun ArcadeGameLaunchCard(
    title: String,
    subtitle: String,
    styleBadge: String,
    styleColor: Color,
    difficultyBadge: String,
    genreBadge: String,
    bestScore: Int,
    highestStage: Int,
    maxStages: Int,
    @DrawableRes artRes: Int,
    isEs: Boolean,
    tag: String,
    onPlay: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onPlay)
            .testTag(tag)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(142.dp)
            ) {
                Image(
                    painter = painterResource(id = artRes),
                    contentDescription = title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(shape = RoundedCornerShape(50), color = styleColor.copy(alpha = 0.92f)) {
                        Text(
                            text = styleBadge,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                    Surface(shape = RoundedCornerShape(50), color = Color(0xCC13263E)) {
                        Text(
                            text = difficultyBadge,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFFE592),
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
                if (bestScore > 0 || highestStage > 0) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color(0xCC1F5C3E),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = if (isEs) "Mejor: $bestScore • Nv $highestStage/$maxStages" else "Best: $bestScore • Lv $highestStage/$maxStages",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color(0xCC13263E),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp)
                ) {
                    Text(
                        text = genreBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                FilledTonalButton(onClick = onPlay) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isEs) "Jugar" else "Play")
                }
            }
        }
    }
}
