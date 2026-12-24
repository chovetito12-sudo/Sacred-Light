package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.VideogameAsset
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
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
import com.example.data.model.ArcadeRankTier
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
    @DrawableRes val mapArtworkRes: Int,
    val chapters: List<RpgChapterConfig>
) {
    GALILEE_ASSISI_RPG(
        id = "rpg_galilee_assisi",
        titleEn = "Galilee & Assisi Quest (5-Chapter RPG)",
        titleEs = "Aldea de Galilea y Asís (RPG 5 Capítulos)",
        subtitleEn = "Link's Awakening / Octopath Top-Down RPG • 5 Changing Maps, Quests, Peace Wave & Combos!",
        subtitleEs = "RPG Top-Down SNES • 5 Mapas Cambiantes, Misiones, Onda de Paz y Combos",
        virtueAwardEn = "Galilee Grand Hero",
        virtueAwardEs = "Gran Héroe de Galilea",
        mapArtworkRes = R.drawable.img_game_hd2d_galilee_rpg_1798069987803,
        chapters = listOf(
            RpgChapterConfig(1, "Ch. 1: Galilee Village Meadow", "Cap. 1: Aldea de Galilea", R.drawable.img_game_hd2d_galilee_rpg_1798069987803, Color(0x16FFE299), 1, 0.85f, SacredMusicTrack.SNES_GALILEE_RPG),
            RpgChapterConfig(2, "Ch. 2: Sycamore Road of Zacchaeus", "Cap. 2: Camino del Sicómoro", R.drawable.img_story_sycamore_tree_1798068007621, Color(0x18B5F0B0), 2, 1.05f, SacredMusicTrack.SNES_GALILEE_RPG),
            RpgChapterConfig(3, "Ch. 3: Hill of Loaves & Fishes", "Cap. 3: Colina de Panes y Peces", R.drawable.img_story_loaves_fishes_1798067979215, Color(0x20FFBA7A), 3, 1.25f, SacredMusicTrack.AMAZING_GRACE_CHORALE),
            RpgChapterConfig(4, "Ch. 4: David's Harp Pasture", "Cap. 4: Pradera del Arpa de David", R.drawable.img_story_david_harp_1798067957855, Color(0x2088C9FF), 4, 1.45f, SacredMusicTrack.BE_THOU_MY_VISION_HARP),
            RpgChapterConfig(5, "Ch. 5: Pentecost Upper Room", "Cap. 5: Cenáculo de Pentecostés", R.drawable.img_story_pentecost_dove_1798068006120, Color(0x22FFD76B), 5, 1.65f, SacredMusicTrack.JOYFUL_ODE_CREATION)
        )
    ),
    LOURDES_DANIEL_RPG(
        id = "rpg_lourdes_daniel",
        titleEn = "Lourdes & Daniel's Lantern (5-Chapter RPG)",
        titleEs = "Lourdes y Linterna de Daniel (5 Capítulos)",
        subtitleEn = "HD-2D Starlight Top-Down RPG • 5 Sacred Sanctuaries, Angels, Gentle Lions & Healing Springs!",
        subtitleEs = "RPG HD-2D de Luz • 5 Santuarios, Ángeles, Leones Mansos y Fuentes",
        virtueAwardEn = "Master Lantern Keeper",
        virtueAwardEs = "Maestro de la Linterna",
        mapArtworkRes = R.drawable.img_game_hd2d_lourdes_grotto_1798070005256,
        chapters = listOf(
            RpgChapterConfig(1, "Ch. 1: Lourdes Starlight Grotto", "Cap. 1: Gruta de Lourdes", R.drawable.img_game_hd2d_lourdes_grotto_1798070005256, Color(0x1E234678), 1, 0.90f, SacredMusicTrack.PEACEFUL_LIONS_NIGHT),
            RpgChapterConfig(2, "Ch. 2: Daniel's Gentle Lions Sanctuary", "Cap. 2: Santuario de los Leones", R.drawable.img_story_daniel_lions_1798068002475, Color(0x243D2B5C), 2, 1.12f, SacredMusicTrack.PEACEFUL_LIONS_NIGHT),
            RpgChapterConfig(3, "Ch. 3: Pyrenean Healing Spring", "Cap. 3: Fuente de Sanación", R.drawable.img_classical_lourdes_grotto_1798052167724, Color(0x1E2A7094), 3, 1.32f, SacredMusicTrack.MARIAN_LULLABY),
            RpgChapterConfig(4, "Ch. 4: Silent Night Bethlehem Path", "Cap. 4: Sendero de Noche de Paz", R.drawable.img_story_nativity_bethlehem_1798067957102, Color(0x241B2D59), 4, 1.50f, SacredMusicTrack.SILENT_NIGHT_LULLABY),
            RpgChapterConfig(5, "Ch. 5: Court of Saints & Angels", "Cap. 5: Corte de Santos y Ángeles", R.drawable.img_classical_saints_communion_1798052165971, Color(0x22FFD870), 5, 1.72f, SacredMusicTrack.JOYFUL_ANGELS_CANTICLE)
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
    val base = if (adventure == TopDownRpgAdventure.GALILEE_ASSISI_RPG) {
        listOf(
            RpgQuestNode("n1", 0.22f, 0.26f, "St. Francis", "San Francisco", "St. Francis: 'Peace and All Good! Gather the loaves and guide our little lamb home!'", "San Francisco: '¡Paz y Bien! ¡Recoge los panes y guía a nuestra ovejita!'", Color(0xFF9C724A), isAngelOrSaint = true),
            RpgQuestNode("n2", 0.78f, 0.24f, "Lost Lamb", "Oveja Perdida", "Baa! You found the gentle lost lamb—it skips happily beside you! (+200 pts)", "¡Beee! ¡Encontraste la ovejita perdida y camina feliz contigo! (+200 pts)", Color(0xFFFFF8E8)),
            RpgQuestNode("n3", 0.24f, 0.76f, "5 Loaves", "5 Panes", "You gathered fresh barley loaves and fish to share with the whole village! (+200 pts)", "¡Recogiste panes y peces frescos para compartir con toda la aldea! (+200 pts)", Color(0xFFF2B652)),
            RpgQuestNode("n4", 0.76f, 0.74f, "Village Shrine", "Santuario", "Jesus smiles warmly: 'Blessed are the peacemakers! Your kindness lit up the village!'", "Jesús sonríe con ternura: '¡Bienaventurados los que construyen la paz!'", Color(0xFFFFDC68), isAngelOrSaint = true)
        )
    } else {
        listOf(
            RpgQuestNode("l1", 0.22f, 0.28f, "St. Bernadette", "Sta. Bernardita", "St. Bernadette: 'Carry this warm lantern—Our Lady's spring shines in the heart of peace!'", "Sta. Bernardita: '¡Lleva esta linterna—la fuente de la Virgen brilla con paz!'", Color(0xFF6BA6D9), isAngelOrSaint = true),
            RpgQuestNode("l2", 0.76f, 0.24f, "Gentle Lion", "León Manso", "Your Peace Wave made Daniel's lion purr like a cozy kitten under the stars! (+200 pts)", "¡Tu Onda de Paz hizo que el león de Daniel ronroneara feliz! (+200 pts)", Color(0xFFE09F43)),
            RpgQuestNode("l3", 0.24f, 0.76f, "Angel Lantern", "Linterna Ángel", "Lumi the Cherub lit the golden starlight lantern with a joyful melody! (+200 pts)", "¡Lumi el Querubín encendió la linterna dorada con música celestial! (+200 pts)", Color(0xFFFFE57D), isAngelOrSaint = true),
            RpgQuestNode("l4", 0.78f, 0.76f, "Healing Spring", "Fuente Viva", "Holy Mother Mary: 'Drink of God's peace and carry His gentle light everywhere!'", "Madre María: '¡Bebe de la paz de Dios y lleva Su luz a todas partes!'", Color(0xFF6CE5E8))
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
            centerX = 0.32f + (i % 3) * 0.18f,
            centerY = 0.34f + (i % 2) * 0.32f,
            radiusX = 0.14f + (i % 2) * 0.05f,
            radiusY = 0.11f + (i % 3) * 0.04f,
            speed = (1.0f + i * 0.18f) * chapter.hazardSpeed,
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
    var nodes by remember(adventure, chapterIndex) { mutableStateOf(buildRpgChapterNodes(adventure, chapter.stageNumber)) }
    var hazards by remember(adventure, chapterIndex) { mutableStateOf(buildRpgHazards(chapter)) }
    var dialogueBox by remember(adventure, chapterIndex) {
        mutableStateOf(
            if (isEs) {
                "Cap. ${chapter.stageNumber}/5: Explora con las flechas. Usa Onda de Paz para calmar sombras y ganar puntos!"
            } else {
                "Ch. ${chapter.stageNumber}/5: Explore with the D-Pad! Tap Peace Wave to calm drifting shadows for bonus points!"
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

                val speed = 0.30f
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
                }

                // Update calming timers & check Peace Aura Wave calming nearby shadows!
                var hazardsChanged = false
                val updatedHazards = hazards.map { hz ->
                    val hx = hz.centerX + cos(elapsedSec * hz.speed + hz.phase) * hz.radiusX
                    val hy = hz.centerY + sin(elapsedSec * hz.speed + hz.phase) * hz.radiusY
                    var nextTimer = (hz.calmedTimer - dt).coerceAtLeast(0f)
                    if (auraPulse > 0.45f && nextTimer <= 0f && hypot(heroX - hx, heroY - hy) < 0.22f) {
                        nextTimer = 5.0f
                        runScore += 150
                        hazardsChanged = true
                    } else if (nextTimer <= 0f && hypot(heroX - hx, heroY - hy) < 0.065f) {
                        // Gentle push back toward center if uncalmed shadow touches hero
                        heroX = (heroX + (0.5f - heroX) * 0.22f).coerceIn(0.1f, 0.9f)
                        heroY = (heroY + (0.5f - heroY) * 0.22f).coerceIn(0.1f, 0.9f)
                        dialogueBox = if (isEs) {
                            "¡Toca Onda de Paz para transformar las sombras en luz y ganar +150 pts!"
                        } else {
                            "Tap Peace Wave to turn drifting shadows into golden light for +150 pts!"
                        }
                    }
                    if (nextTimer != hz.calmedTimer) hazardsChanged = true
                    hz.copy(calmedTimer = nextTimer)
                }
                if (hazardsChanged) hazards = updatedHazards

                // Quest node proximity triggers
                var changed = false
                val updated = nodes.map { node ->
                    if (!node.completed && hypot(heroX - node.x, heroY - node.y) < 0.115f) {
                        changed = true
                        runScore += if (node.id.startsWith("bonus_")) 350 else 200
                        dialogueBox = if (isEs) node.dialogueEs else node.dialogueEn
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

    val doneCount = nodes.count { it.completed }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // RPG Chapter Header & Score HUD
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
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
                                "Capítulo ${chapter.stageNumber}/5 • Misiones: $doneCount/${nodes.size} • $runScore pts"
                            } else {
                                "Chapter ${chapter.stageNumber}/5 • Quests: $doneCount/${nodes.size} • $runScore pts"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Row {
                        IconButton(onClick = { SacredMusicEngine.toggleTrack(chapter.musicTrack) }) {
                            Icon(
                                imageVector = if (playingMusic) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                                contentDescription = if (isEs) "Música RPG" else "Toggle RPG music",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(
                            onClick = {
                                heroX = 0.50f
                                heroY = 0.52f
                                nodes = buildRpgChapterNodes(adventure, chapter.stageNumber)
                                hazards = buildRpgHazards(chapter)
                                chapterCleared = false
                            }
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = if (isEs) "Reiniciar capítulo" else "Restart chapter")
                        }
                    }
                }
            }
        }

        // HD-2D Top-Down Camera Viewport
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(310.dp)
                .clip(RoundedCornerShape(22.dp))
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
                    .background(
                        Brush.radialGradient(
                            colors = listOf(Color.Transparent, Color(0x660B1526))
                        )
                    )
            )

            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // Quest Nodes with detailed shrine/angel/lamb visuals
                nodes.forEach { node ->
                    val nx = w * node.x
                    val ny = h * node.y
                    val bob = sin(elapsedSec * 3.5f + node.x * 10f) * 4f
                    val ringColor = if (node.completed) Color(0x8862E39E) else Color(0xBBFFE478)
                    drawCircle(color = ringColor, radius = if (node.completed) 15f else 22f + bob * 0.4f, center = Offset(nx, ny))
                    if (node.isAngelOrSaint) {
                        // Mini wings/halo accent
                        drawOval(color = Color(0xCCFFF8DC), topLeft = Offset(nx - 17f, ny - 9f + bob * 0.4f), size = Size(10f, 14f))
                        drawOval(color = Color(0xCCFFF8DC), topLeft = Offset(nx + 7f, ny - 9f + bob * 0.4f), size = Size(10f, 14f))
                    }
                    drawCircle(color = node.color, radius = 11f, center = Offset(nx, ny + bob * 0.4f))
                    drawCircle(color = Color.White, radius = 3.5f, center = Offset(nx - 2f, ny - 2f + bob * 0.4f))
                }

                // Patrolling Shadow Orbs (turn into golden peaceful fireflies when calmed!)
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
                    val r = (1f - auraPulse) * 95f + 20f
                    drawCircle(
                        color = Color(0xFFFFE57F).copy(alpha = auraPulse * 0.72f),
                        radius = r,
                        center = Offset(hx, hy)
                    )
                }

                // DETAILED TOP-DOWN HERO SPRITE (Walking Step, Cape, Lantern Glow, Halo, Eyes)
                val walking = upHeld || downHeld || leftHeld || rightHeld
                val step = if (walking) sin(elapsedSec * 15f) * 3.5f else 0f
                drawOval(color = Color(0x55000000), topLeft = Offset(hx - 15f, hy + 8f), size = Size(30f, 10f))
                drawCircle(color = Color(0x66FFF0A6), radius = 23f, center = Offset(hx, hy - 4f))

                // Boots
                drawRoundRect(color = Color(0xFF4A2E1B), topLeft = Offset(hx - 8f, hy + 2f + step), size = Size(6f, 9f), cornerRadius = CornerRadius(2f, 2f))
                drawRoundRect(color = Color(0xFF4A2E1B), topLeft = Offset(hx + 2f, hy + 2f - step), size = Size(6f, 9f), cornerRadius = CornerRadius(2f, 2f))

                // Tunic + Mantle Sash
                drawRoundRect(color = Color(0xFF3E7CB1), topLeft = Offset(hx - 11f, hy - 12f), size = Size(22f, 18f), cornerRadius = CornerRadius(6f, 6f))
                drawRect(color = Color(0xFFFFD863), topLeft = Offset(hx - 11f, hy - 3f), size = Size(22f, 4f))

                // Glowing Lantern in hero's hand
                val lx = hx + facingX * 14f
                val ly = hy - 4f + facingY * 8f
                drawCircle(color = Color(0x88FFE066), radius = 10f, center = Offset(lx, ly))
                drawCircle(color = Color(0xFFFFF8D6), radius = 4.5f, center = Offset(lx, ly))

                // Head, Hair & Directional Eyes
                drawCircle(color = Color(0xFFDDA97C), radius = 10f, center = Offset(hx, hy - 20f))
                drawArc(
                    color = Color(0xFF3B2416),
                    startAngle = 185f,
                    sweepAngle = 170f,
                    useCenter = true,
                    topLeft = Offset(hx - 10.5f, hy - 30.5f),
                    size = Size(21f, 16f)
                )
                drawCircle(color = Color(0xFF1D1410), radius = 1.9f, center = Offset(hx - 3f + facingX * 2.5f, hy - 20f + facingY * 1.5f))
                drawCircle(color = Color(0xFF1D1410), radius = 1.9f, center = Offset(hx + 3f + facingX * 2.5f, hy - 20f + facingY * 1.5f))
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
                                if (isEs) "¡Todos los 5 Capítulos Completados!" else "All 5 RPG Chapters Completed!"
                            } else {
                                if (isEs) "¡Capítulo ${chapter.stageNumber} Completado!" else "Chapter ${chapter.stageNumber} Cleared!"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) {
                                "Bono de Capítulo: +$lastChapterBonus pts • Puntaje Total: $runScore pts"
                            } else {
                                "Chapter Bonus: +$lastChapterBonus pts • Total Run Score: $runScore pts"
                            },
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
                                    Text(if (isEs) "Siguiente Capítulo (${chapterIndex + 2}/5)" else "Next Chapter (${chapterIndex + 2}/5)")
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
                                    Text(if (isEs) "Jugar Otra Vez" else "Play All 5 Again")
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

        // Classic RPG Dialogue Box
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFF152640),
            border = BorderStroke(1.5.dp, Color(0xFFFFDC75)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = dialogueBox,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFFFF7E1),
                modifier = Modifier.padding(14.dp)
            )
        }

        // 4-Way D-Pad + Peace Aura Action Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                SnesHoldButton(Icons.Rounded.ArrowUpward, "Move Up", upHeld, { upHeld = it }, "rpg_dpad_up")
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    SnesHoldButton(Icons.AutoMirrored.Rounded.ArrowBack, "Move Left", leftHeld, { leftHeld = it }, "rpg_dpad_left")
                    SnesHoldButton(Icons.AutoMirrored.Rounded.ArrowForward, "Move Right", rightHeld, { rightHeld = it }, "rpg_dpad_right")
                }
                SnesHoldButton(Icons.Rounded.ArrowDownward, "Move Down", downHeld, { downHeld = it }, "rpg_dpad_down")
            }

            FilledTonalButton(
                onClick = { auraPulse = 1f },
                modifier = Modifier
                    .height(60.dp)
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
    }
}

sealed interface ActiveHd2dGame {
    data class SideScroller(val game: SideScrollerAdventure) : ActiveHd2dGame
    data class TopDownRpg(val game: TopDownRpgAdventure) : ActiveHd2dGame
}

/**
 * Full 100% Offline HD-2D SNES / Octopath / Link's Awakening Kids Arcade Selector Hub
 * with Sacred Adventurer 7-Tier Ranking Crest, Points Leaderboard & Personal Bests.
 * Launching a game delegates to `onLaunchGame` so KidsStoriesScreen renders it FULL-SCREEN
 * (eliminating any scroll-jump inside LazyColumn!).
 */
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
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primary
                    ) {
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

                Text(
                    text = if (nextRank != null) {
                        val remaining = (nextRank.minPoints - totalPoints).coerceAtLeast(0)
                        if (isEs) {
                            "Próximo rango: ${nextRank.titleEs} (faltan $remaining pts)"
                        } else {
                            "Next rank: ${nextRank.titleEn} ($remaining pts to go)"
                        }
                    } else {
                        if (isEs) "¡Has alcanzado el rango máximo de Luz Sagrada!" else "You reached the highest Sacred Light Rank!"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.VideogameAsset,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Column {
                Text(
                    text = if (isEs) {
                        "Juegos HD-2D Retro de 5 Niveles (100% Offline)"
                    } else {
                        "5-Level HD-2D Retro Arcade & RPGs (100% Offline)"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isEs) {
                        "5 escenarios cambiantes por juego, dificultad progresiva, personajes detallados, combos y música 16-bit."
                    } else {
                        "5 changing worlds per game, rising difficulty, detailed pixel heroes, shield power-ups & catchy 16-bit music!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // 2D Side-Scroller Cards
        SideScrollerAdventure.entries.forEach { adv ->
            ArcadeGameLaunchCard(
                title = if (isEs) adv.titleEs else adv.titleEn,
                subtitle = if (isEs) adv.subtitleEs else adv.subtitleEn,
                badge = if (isEs) "2D Plataformas • 5 Niveles" else "2D Side-Scroller • 5 Levels",
                bestScore = bestScores[adv.id] ?: 0,
                highestStage = highestStages[adv.id] ?: 0,
                artRes = adv.bgArtworkRes,
                isEs = isEs,
                tag = "launch_${adv.id}",
                onPlay = { onLaunchGame(ActiveHd2dGame.SideScroller(adv)) }
            )
        }

        // Top-Down HD-2D RPG Cards
        TopDownRpgAdventure.entries.forEach { rpg ->
            ArcadeGameLaunchCard(
                title = if (isEs) rpg.titleEs else rpg.titleEn,
                subtitle = if (isEs) rpg.subtitleEs else rpg.subtitleEn,
                badge = if (isEs) "RPG Top-Down • 5 Capítulos" else "HD-2D Top-Down RPG • 5 Chapters",
                bestScore = bestScores[rpg.id] ?: 0,
                highestStage = highestStages[rpg.id] ?: 0,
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
    badge: String,
    bestScore: Int,
    highestStage: Int,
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
                    .height(136.dp)
            ) {
                Image(
                    painter = painterResource(id = artRes),
                    contentDescription = title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color(0xCC13263E),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFFFE592),
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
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
                            text = if (isEs) "Mejor: $bestScore • Nv $highestStage/5" else "Best: $bestScore • Lv $highestStage/5",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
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
