package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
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
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Star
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
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.media.SacredMusicEngine
import com.example.media.SacredMusicTrack
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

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
    val musicTrack: SacredMusicTrack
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
    @DrawableRes val bgArtworkRes: Int,
    val heroRobeColor: Color,
    val heroMantleColor: Color,
    val heroAccentColor: Color,
    val collectibleColor: Color,
    val stages: List<SideScrollerStageConfig>
) {
    TEPEYAC_ROSE_QUEST(
        id = "game_tepeyac_roses",
        titleEn = "Tepeyac Rose Quest (5-Level HD-2D)",
        titleEs = "Aventura de Rosas del Tepeyac (5 Niveles)",
        subtitleEn = "SNES 2D Side-Scroller • 5 Changing Environments, Double-Jump, Shields & Combos!",
        subtitleEs = "Plataformas 2D SNES • 5 Mundos Cambiantes, Doble Salto, Escudos y Combos",
        collectibleLabelEn = "Roses",
        collectibleLabelEs = "Rosas",
        victoryTitleEn = "Grand Champion of Tepeyac!",
        victoryTitleEs = "¡Gran Campeón del Tepeyac!",
        victoryStoryEn = "Through all 5 radiant lands—from Tepeyac Dawn to the Cathedral of Roses—you carried winter blooms with Saint Juan Diego and shared Our Lady of Guadalupe's love!",
        victoryStoryEs = "¡A través de 5 mundos luminosos—del Alba del Tepeyac a la Catedral de Rosas—llevaste flores de invierno con San Juan Diego y compartiste el amor de la Virgen!",
        virtueAwardEn = "Tepeyac Rose Legend",
        virtueAwardEs = "Leyenda de las Rosas",
        bgArtworkRes = R.drawable.img_game_hd2d_tepeyac_1798069986898,
        heroRobeColor = Color(0xFFF6E9D2),
        heroMantleColor = Color(0xFFD6B58B),
        heroAccentColor = Color(0xFFD93F5E),
        collectibleColor = Color(0xFFE53955),
        stages = listOf(
            SideScrollerStageConfig(
                1, "Stage 1: Tepeyac Sunrise Meadow", "Nivel 1: Pradera del Tepeyac",
                R.drawable.img_game_hd2d_tepeyac_1798069986898,
                Color(0x18FFE599), Color(0xFF478A4E), Color(0xFF6B4C35), Color(0xFFFFB6C1),
                2400f, 1.0f, false, SacredMusicTrack.SNES_TEPEYAC_QUEST
            ),
            SideScrollerStageConfig(
                2, "Stage 2: Garden of Creation Blossoms", "Nivel 2: Jardín de la Creación",
                R.drawable.img_story_creation_garden_1798067957974,
                Color(0x1680E0B0), Color(0xFF3E9159), Color(0xFF5A402A), Color(0xFFFFE585),
                2700f, 1.18f, false, SacredMusicTrack.SNES_TEPEYAC_QUEST
            ),
            SideScrollerStageConfig(
                3, "Stage 3: Golden Rose Ridge (Moving Ledges!)", "Nivel 3: Cumbre de Rosas (¡Plataformas Móviles!)",
                R.drawable.img_classical_guadalupe_roses_1798052163654,
                Color(0x22FF9E7A), Color(0xFF8C5A46), Color(0xFF4E3028), Color(0xFFFF85A2),
                3000f, 1.35f, true, SacredMusicTrack.JOYFUL_ODE_CREATION
            ),
            SideScrollerStageConfig(
                4, "Stage 4: Starlight Bethlehem Valley", "Nivel 4: Valle Estrellado de Belén",
                R.drawable.img_story_nativity_bethlehem_1798067957102,
                Color(0x281B2F5E), Color(0xFF4C6A8C), Color(0xFF283754), Color(0xFFFFEC9E),
                3250f, 1.52f, true, SacredMusicTrack.JOYFUL_ANGELS_CANTICLE
            ),
            SideScrollerStageConfig(
                5, "Stage 5: Summit of Heaven's Angels", "Nivel 5: Cima de los Ángeles Celestiales",
                R.drawable.img_kids_angels_chorus_1798052168993,
                Color(0x22FFD775), Color(0xFFC49945), Color(0xFF6E5020), Color(0xFFFFF4B8),
                3550f, 1.72f, true, SacredMusicTrack.SNES_TEPEYAC_QUEST
            )
        )
    ),
    NOAH_JONAH_VOYAGE(
        id = "game_noah_jonah_voyage",
        titleEn = "Noah's Ark & Moses Sea Epic (5-Level)",
        titleEs = "Arca de Noé y Mar Rojo (5 Niveles)",
        subtitleEn = "SNES 2D Sea & Red Sea Side-Scroller • 5 Worlds, Whales, Moving Waves & Combos!",
        subtitleEs = "Plataformas 2D Marinas • 5 Mundos, Ballenas, Olas Móviles y Combos",
        collectibleLabelEn = "Rescued",
        collectibleLabelEs = "Rescatados",
        victoryTitleEn = "Master Navigator of the Rainbow!",
        victoryTitleEs = "¡Gran Navegante del Arcoíris!",
        victoryStoryEn = "You sailed across all 5 wondrous seas—guiding Noah's doves, Jonah's friendly whale, Moses's parted waters, and reaching the golden rainbow covenant!",
        victoryStoryEs = "¡Navegaste los 5 mares maravillosos—guiando las palomas de Noé, la ballena de Jonás y el Mar Rojo hasta el arcoíris dorado de la promesa!",
        virtueAwardEn = "Rainbow Sea Legend",
        virtueAwardEs = "Leyenda del Arcoíris",
        bgArtworkRes = R.drawable.img_game_hd2d_ocean_ark_1798070005447,
        heroRobeColor = Color(0xFF9C6639),
        heroMantleColor = Color(0xFF2E6B8A),
        heroAccentColor = Color(0xFFFAD166),
        collectibleColor = Color(0xFFF7D55E),
        stages = listOf(
            SideScrollerStageConfig(
                1, "Stage 1: Turquoise Ark Harbor", "Nivel 1: Puerto del Arca",
                R.drawable.img_game_hd2d_ocean_ark_1798070005447,
                Color(0x1470E4FF), Color(0xFF2FA8C8), Color(0xFF155D82), Color(0xFFE8FAFF),
                2400f, 1.0f, false, SacredMusicTrack.SNES_OCEAN_VOYAGE
            ),
            SideScrollerStageConfig(
                2, "Stage 2: Jonah's Friendly Whale Lagoon", "Nivel 2: Laguna de la Ballena de Jonás",
                R.drawable.img_story_jonah_whale_1798067977668,
                Color(0x20185B80), Color(0xFF2485B0), Color(0xFF0E3C5C), Color(0xFFB3F0FF),
                2750f, 1.2f, false, SacredMusicTrack.SNES_OCEAN_VOYAGE
            ),
            SideScrollerStageConfig(
                3, "Stage 3: Moses & The Parted Red Sea", "Nivel 3: Moisés y el Mar Rojo",
                R.drawable.img_story_red_sea_parting_1798067980189,
                Color(0x24FF9E59), Color(0xFFC79B58), Color(0xFF7D5829), Color(0xFFFFD885),
                3050f, 1.38f, true, SacredMusicTrack.HEROIC_RED_SEA
            ),
            SideScrollerStageConfig(
                4, "Stage 4: Galilee Storm & Peace", "Nivel 4: Tormenta y Paz en Galilea",
                R.drawable.img_classical_calming_storm_1798037956329,
                Color(0x30132445), Color(0xFF2F5E8C), Color(0xFF122645), Color(0xFF9CD4FF),
                3300f, 1.56f, true, SacredMusicTrack.SNES_OCEAN_VOYAGE
            ),
            SideScrollerStageConfig(
                5, "Stage 5: Rainbow Covenant Shore", "Nivel 5: Costa del Arcoíris",
                R.drawable.img_kids_ark_wonder_1798037955431,
                Color(0x1CFFE98A), Color(0xFF479C6F), Color(0xFF235C44), Color(0xFFFFF1A8),
                3600f, 1.75f, true, SacredMusicTrack.JOYFUL_ODE_CREATION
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

    val stepX = 235f - (stage.stageNumber * 8f)
    var x = 210f
    var idx = 0
    while (x < stage.worldWidth - 260f) {
        val tier = when (idx % 4) {
            0 -> 0.62f
            1 -> 0.48f
            2 -> 0.56f
            else -> 0.40f
        }
        val width = (155f - stage.stageNumber * 6f).coerceAtLeast(112f)
        val moves = stage.movingPlatforms && idx % 2 == 1
        platforms += PlatformBlock(
            baseX = x,
            baseY = tier,
            w = width,
            moveAmpX = if (moves && idx % 4 == 1) 42f else 0f,
            moveAmpY = if (moves && idx % 4 == 3) 0.055f else 0f,
            moveSpeed = 1.25f + stage.stageNumber * 0.16f,
            phase = idx * 0.9f
        )
        items += CollectibleItem(
            x = x + width * 0.5f,
            y = tier - 0.095f,
            isShieldStar = idx == 4 || idx == 9
        )
        if (idx % 2 == 1) {
            obstacles += CloudObstacle(
                baseX = x + width * 0.5f + 75f,
                y = if (stage.stageNumber >= 3 && idx % 4 == 3) 0.44f else 0.72f,
                range = 85f + stage.stageNumber * 12f,
                speed = (1.15f + (idx % 3) * 0.22f) * stage.obstacleSpeedScale,
                isAerial = stage.stageNumber >= 3 && idx % 4 == 3
            )
        }
        x += stepX
        idx++
    }
    // Bonus golden collectible near finish shrine
    items += CollectibleItem(stage.worldWidth - 170f, 0.66f, isShieldStar = false)
    return Triple(platforms, items, obstacles)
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
    val groundY = 0.79f
    var stageIndex by remember(adventure) { mutableIntStateOf(initialStageIndex.coerceIn(0, adventure.stages.lastIndex)) }
    val stage = adventure.stages[stageIndex]

    val levelData = remember(adventure, stageIndex) { buildSideScrollerLevel(stage) }
    val platforms = levelData.first
    val obstacles = levelData.third

    var playerX by remember(adventure, stageIndex) { mutableFloatStateOf(90f) }
    var playerY by remember(adventure, stageIndex) { mutableFloatStateOf(groundY) }
    var velY by remember(adventure, stageIndex) { mutableFloatStateOf(0f) }
    var jumpsRemaining by remember(adventure, stageIndex) { mutableIntStateOf(2) }
    var facingRight by remember(adventure, stageIndex) { mutableStateOf(true) }
    var movingLeft by remember(adventure, stageIndex) { mutableStateOf(false) }
    var movingRight by remember(adventure, stageIndex) { mutableStateOf(false) }
    var jumpQueued by remember(adventure, stageIndex) { mutableStateOf(false) }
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
                if (comboTimer > 0f) {
                    comboTimer = (comboTimer - dt).coerceAtLeast(0f)
                    if (comboTimer == 0f) comboCount = 0
                }

                val moveSpeed = 255f + stageIndex * 10f
                if (movingLeft) {
                    playerX = (playerX - moveSpeed * dt).coerceAtLeast(36f)
                    facingRight = false
                }
                if (movingRight) {
                    playerX = (playerX + moveSpeed * dt).coerceAtMost(stage.worldWidth - 40f)
                    facingRight = true
                }

                var floorY = groundY
                var ridingDx = 0f
                for (p in platforms) {
                    val px = p.xAt(elapsedSec)
                    val py = p.yAt(elapsedSec)
                    if (playerX in (px - 16f)..(px + p.w + 16f) && playerY <= py + 0.035f && velY >= 0f) {
                        if (py < floorY) {
                            floorY = py
                            val prevPx = p.xAt(elapsedSec - dt)
                            ridingDx = px - prevPx
                        }
                    }
                }

                val grounded = abs(playerY - floorY) < 0.025f && velY >= 0f
                if (grounded) {
                    jumpsRemaining = 2
                    playerX = (playerX + ridingDx).coerceIn(36f, stage.worldWidth - 40f)
                }

                if (jumpQueued && jumpsRemaining > 0) {
                    velY = if (jumpsRemaining == 2) -1.30f else -1.16f
                    jumpsRemaining -= 1
                    jumpQueued = false
                } else {
                    jumpQueued = false
                }

                velY += 3.15f * dt
                playerY += velY * dt
                if (playerY >= floorY) {
                    playerY = floorY
                    velY = 0f
                }

                // Collect items with combo points & shield stars!
                var changed = false
                val updated = collectibles.map { item ->
                    if (!item.collected && abs(playerX - item.x) < 34f && abs(playerY - item.y) < 0.11f) {
                        changed = true
                        comboCount = (comboCount + 1).coerceAtMost(5)
                        comboTimer = 3.8f
                        val pts = if (item.isShieldStar) {
                            shieldTimer = 6.5f
                            250 * comboCount
                        } else {
                            100 * comboCount
                        }
                        runScore += pts
                        item.copy(collected = true)
                    } else item
                }
                if (changed) collectibles = updated

                // Gentle obstacles (shield absorbs safely & awards points!)
                if (invulnTimer <= 0f) {
                    for (ob in obstacles) {
                        val obX = ob.baseX + sin(elapsedSec * ob.speed) * ob.range
                        if (abs(playerX - obX) < 28f && abs(playerY - ob.y) < 0.085f) {
                            if (shieldTimer > 0f) {
                                shieldTimer = 0f
                                invulnTimer = 1.0f
                                runScore += 200
                            } else {
                                invulnTimer = 1.4f
                                comboCount = 0
                                hearts = (hearts - 1).coerceAtLeast(1)
                                velY = -0.62f
                                playerX = (playerX - 55f).coerceAtLeast(40f)
                            }
                            break
                        }
                    }
                }

                // Reach golden shrine at right end
                if (playerX >= stage.worldWidth - 115f) {
                    val stageBonus = 500 + (stage.stageNumber * 250) + (hearts * 120)
                    lastStageBonus = stageBonus
                    runScore += stageBonus
                    stageWon = true
                    onStageClearedPoints(adventure.id, stageBonus + 300, runScore, stage.stageNumber)
                    if (stageIndex == adventure.stages.lastIndex) {
                        allCleared = true
                        onWinVirtue(if (isEs) adventure.virtueAwardEs else adventure.virtueAwardEn)
                    }
                }
            }
        }
    }

    val collectedCount = collectibles.count { it.collected }
    val progressPct = ((playerX / (stage.worldWidth - 115f)) * 100f).toInt().coerceIn(0, 100)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Top HUD Header
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.testTag("game_close_button")
                    ) {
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
                                "Nivel ${stage.stageNumber}/5 • ${adventure.collectibleLabelEs}: $collectedCount/${collectibles.size} • $progressPct%"
                            } else {
                                "Level ${stage.stageNumber}/5 • ${adventure.collectibleLabelEn}: $collectedCount/${collectibles.size} • $progressPct%"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { SacredMusicEngine.toggleTrack(stage.musicTrack) }) {
                            Icon(
                                imageVector = if (playingGameMusic) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                                contentDescription = if (isEs) "Música 16-bit" else "Toggle 16-bit music",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(
                            onClick = {
                                playerX = 90f
                                playerY = groundY
                                velY = 0f
                                hearts = 4
                                shieldTimer = 0f
                                comboCount = 0
                                collectibles = levelData.second
                                stageWon = false
                                restartKey++
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = if (isEs) "Reiniciar nivel" else "Restart level"
                            )
                        }
                    }
                }

                // Score, Combo, Shield & Hearts Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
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
                        if (comboCount > 1) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color(0xFFFFE082)
                            ) {
                                Text(
                                    text = "x$comboCount COMBO!",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF4A2C00),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        if (shieldTimer > 0f) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color(0xFF8CE6FF)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Icon(Icons.Rounded.Shield, contentDescription = null, tint = Color(0xFF0A3D62), modifier = Modifier.size(13.dp))
                                    Text(
                                        text = "${shieldTimer.toInt()}s",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0A3D62)
                                    )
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
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }

        // HD-2D Viewport (Octopath Tilt-Shift Depth + Changing Stage Environment + Detailed Pixel Hero)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(310.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Color(0xFF102038))
        ) {
            val parallaxNorm = (playerX / stage.worldWidth).coerceIn(0f, 1f)
            Image(
                painter = painterResource(id = stage.bgArtworkRes),
                contentDescription = stage.nameEn,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        scaleX = 1.38f
                        scaleY = 1.18f
                        translationX = (0.5f - parallaxNorm) * 165f
                    }
            )

            // Changing atmospheric time-of-day tint + HD-2D tilt-shift vignette
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(stage.skyOverlayColor)
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0x440D1B2E),
                                Color.Transparent,
                                Color.Transparent,
                                Color(0x660D1B2E)
                            )
                        )
                    )
            )

            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val camX = (playerX - w * 0.34f).coerceIn(0f, (stage.worldWidth - w).coerceAtLeast(0f))

                // Golden Volumetric Sunbeams
                for (i in 0 until 3) {
                    val beamX = (w * (0.20f + i * 0.30f)) - (camX * 0.09f % w)
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0x2EFFEA9A), Color.Transparent)
                        ),
                        topLeft = Offset(beamX, 0f),
                        size = Size(w * 0.14f, h * 0.80f)
                    )
                }

                // Ground Layer with HD-2D beveled grass/waves
                val gY = h * groundY
                drawRect(color = stage.groundDeepColor, topLeft = Offset(0f, gY), size = Size(w, h - gY))
                drawRect(color = stage.groundTopColor, topLeft = Offset(0f, gY), size = Size(w, 12.dp.toPx()))
                val tileStep = 44f
                val firstTile = ((camX / tileStep).toInt() - 1) * tileStep
                var tx = firstTile
                while (tx < camX + w + tileStep) {
                    val sx = tx - camX
                    drawRect(
                        color = Color(0x28FFFFFF),
                        topLeft = Offset(sx, gY + 14.dp.toPx()),
                        size = Size(18f, 7f)
                    )
                    tx += tileStep
                }

                // Platforms (static + moving HD-2D ledges)
                platforms.forEach { p ->
                    val px = p.xAt(elapsedSec) - camX
                    if (px + p.w > -40f && px < w + 40f) {
                        val py = h * p.yAt(elapsedSec)
                        val isMoving = p.moveAmpX != 0f || p.moveAmpY != 0f
                        drawRoundRect(
                            color = Color(0x50000000),
                            topLeft = Offset(px + 4f, py + 7f),
                            size = Size(p.w, 18.dp.toPx()),
                            cornerRadius = CornerRadius(8f, 8f)
                        )
                        drawRoundRect(
                            color = if (isMoving) Color(0xFF4A7AA8) else stage.groundDeepColor,
                            topLeft = Offset(px, py),
                            size = Size(p.w, 17.dp.toPx()),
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

                // Collectibles & Golden Shield Stars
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

                // Patrol Obstacles (Storm Clouds / Whirlpools / Aerial Sparks)
                obstacles.forEach { ob ->
                    val obX = (ob.baseX + sin(elapsedSec * ob.speed) * ob.range) - camX
                    if (obX > -50f && obX < w + 50f) {
                        val obY = h * ob.y + if (ob.isAerial) sin(elapsedSec * 3.5f) * 8f else 0f
                        drawOval(
                            color = Color(0x44000000),
                            topLeft = Offset(obX - 20f, gY - 5f),
                            size = Size(40f, 10f)
                        )
                        val bodyCol = if (ob.isAerial) Color(0xFF5A4C8C) else Color(0xFF475775)
                        drawCircle(color = bodyCol, radius = 15f, center = Offset(obX - 9f, obY))
                        drawCircle(color = bodyCol.copy(alpha = 0.92f), radius = 17f, center = Offset(obX + 7f, obY - 3f))
                        drawCircle(color = Color(0xFFFFE066), radius = 3.5f, center = Offset(obX - 3f, obY))
                        drawCircle(color = Color(0xFFFFE066), radius = 3.5f, center = Offset(obX + 7f, obY))
                    }
                }

                // Glowing Finish Shrine Portal at right end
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
                    // Archway pillars & golden cross/star crest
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

                // DETAILED MULTI-LAYER PIXEL-ART HERO SPRITE (Animated Stride, Flowing Cape/Tilma, Halo, Eyes, Basket/Staff)
                val sx = playerX - camX
                val sy = h * playerY
                val blink = invulnTimer > 0f && ((elapsedSec * 16f).toInt() % 2 == 0)
                if (!blink) {
                    val isWalking = movingLeft || movingRight
                    val stride = if (isWalking) sin(elapsedSec * 16f) * 6f else 0f
                    val dir = if (facingRight) 1f else -1f

                    // Ground shadow
                    drawOval(
                        color = Color(0x55000000),
                        topLeft = Offset(sx - 18f, sy - 4f),
                        size = Size(36f, 10f)
                    )

                    // Active Golden Shield Bubble
                    if (shieldTimer > 0f) {
                        drawCircle(
                            color = Color(0x457EE8FF),
                            radius = 34f + sin(elapsedSec * 8f) * 2.5f,
                            center = Offset(sx, sy - 28f)
                        )
                    }

                    // Radiant Halo behind head
                    drawCircle(
                        color = Color(0x88FFE688),
                        radius = 16f,
                        center = Offset(sx, sy - 46f)
                    )

                    // Flowing Mantle / Cape behind hero
                    val capeFlutter = if (isWalking) sin(elapsedSec * 14f) * 4f else sin(elapsedSec * 3f) * 1.5f
                    drawRoundRect(
                        color = adventure.heroMantleColor,
                        topLeft = Offset(sx - 14f - dir * 7f, sy - 38f + capeFlutter * 0.3f),
                        size = Size(14f, 25f),
                        cornerRadius = CornerRadius(4f, 4f)
                    )

                    // Animated Walking Boots / Legs
                    drawRoundRect(
                        color = Color(0xFF4A2E1B),
                        topLeft = Offset(sx - 9f + stride, sy - 11f),
                        size = Size(7f, 11f),
                        cornerRadius = CornerRadius(2f, 2f)
                    )
                    drawRoundRect(
                        color = Color(0xFF4A2E1B),
                        topLeft = Offset(sx + 2f - stride, sy - 11f),
                        size = Size(7f, 11f),
                        cornerRadius = CornerRadius(2f, 2f)
                    )

                    // Detailed Tunic / Robe + Sash
                    drawRoundRect(
                        color = adventure.heroRobeColor,
                        topLeft = Offset(sx - 12f, sy - 37f),
                        size = Size(24f, 28f),
                        cornerRadius = CornerRadius(6f, 6f)
                    )
                    drawRect(
                        color = adventure.heroAccentColor,
                        topLeft = Offset(sx - 12f, sy - 23f),
                        size = Size(24f, 5.5f)
                    )

                    // Swinging Front Arm holding Rose Basket or Wooden Shepherd Staff
                    drawRoundRect(
                        color = Color(0xFFD9A679),
                        topLeft = Offset(sx + dir * 8f - 3f, sy - 30f - stride * 0.4f),
                        size = Size(6f, 12f),
                        cornerRadius = CornerRadius(3f, 3f)
                    )
                    // Wooden Pilgrim Staff / Rose Sprig
                    drawRect(
                        color = Color(0xFF6B4226),
                        topLeft = Offset(sx + dir * 13f, sy - 44f),
                        size = Size(3.5f, 36f)
                    )
                    drawCircle(
                        color = adventure.collectibleColor,
                        radius = 4.5f,
                        center = Offset(sx + dir * 14.5f, sy - 45f)
                    )

                    // Head, Hair & Expressive Pixel Eyes
                    drawCircle(color = Color(0xFFDCA87C), radius = 11f, center = Offset(sx, sy - 45f))
                    // Hair / Headband
                    drawArc(
                        color = Color(0xFF3A2417),
                        startAngle = 190f,
                        sweepAngle = 160f,
                        useCenter = true,
                        topLeft = Offset(sx - 11.5f, sy - 56.5f),
                        size = Size(23f, 18f)
                    )
                    // Eyes & gentle smile
                    drawCircle(color = Color(0xFF1F1612), radius = 2.1f, center = Offset(sx + dir * 3.5f, sy - 46f))
                    drawCircle(color = Color(0xFF1F1612), radius = 2.1f, center = Offset(sx + dir * 8f, sy - 46f))
                    drawCircle(color = Color.White, radius = 0.8f, center = Offset(sx + dir * 3.8f, sy - 46.6f))
                }

                // Atmospheric stage particles (rose petals / sea spray / fireflies / stars)
                for (i in 0 until 14) {
                    val fx = ((i * 89f + elapsedSec * (18f + stageIndex * 4f)) % w)
                    val fy = h * (0.14f + (i % 5) * 0.14f) + sin(elapsedSec * 2.4f + i) * 11f
                    drawCircle(color = stage.particleColor.copy(alpha = 0.85f), radius = 3.2f, center = Offset(fx, fy))
                }
            }

            // Stage Clear / Grand Victory Overlay
            if (stageWon) {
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
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = Color(0xFFFFD863),
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = if (allCleared) {
                                if (isEs) adventure.victoryTitleEs else adventure.victoryTitleEn
                            } else {
                                if (isEs) "¡Nivel ${stage.stageNumber} Completado!" else "Stage ${stage.stageNumber} Cleared!"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (allCleared) {
                                if (isEs) adventure.victoryStoryEs else adventure.victoryStoryEn
                            } else {
                                if (isEs) {
                                    "Bono de Nivel: +$lastStageBonus pts • Puntaje Total: $runScore pts"
                                } else {
                                    "Stage Bonus: +$lastStageBonus pts • Total Run Score: $runScore pts"
                                }
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF6E7C8)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            if (!allCleared) {
                                Button(
                                    onClick = {
                                        stageIndex += 1
                                        stageWon = false
                                    },
                                    modifier = Modifier.testTag("game_next_stage_button")
                                ) {
                                    Text(if (isEs) "Siguiente Nivel (${stageIndex + 2}/5)" else "Next Level (${stageIndex + 2}/5)")
                                    Spacer(Modifier.width(4.dp))
                                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                                }
                            } else {
                                Button(
                                    onClick = {
                                        stageIndex = 0
                                        runScore = 0
                                        hearts = 4
                                        allCleared = false
                                        stageWon = false
                                        restartKey++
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

        // SNES Tactile Controls (Hold Left / Hold Right / Double-Jump)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SnesHoldButton(
                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDesc = if (isEs) "Mover izquierda" else "Move Left",
                    isPressed = movingLeft,
                    onPressChanged = { movingLeft = it },
                    tag = "snes_btn_left"
                )
                SnesHoldButton(
                    icon = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDesc = if (isEs) "Mover derecha" else "Move Right",
                    isPressed = movingRight,
                    onPressChanged = { movingRight = it },
                    tag = "snes_btn_right"
                )
            }

            FilledTonalButton(
                onClick = { jumpQueued = true },
                modifier = Modifier
                    .height(58.dp)
                    .testTag("snes_btn_jump")
            ) {
                Icon(Icons.Rounded.ArrowUpward, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(
                    text = if (isEs) "SALTAR x2" else "JUMP x2",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Text(
            text = if (isEs) {
                "Consejo: Toca SALTAR dos veces en el aire para Doble Salto. ¡Recoge Estrellas Azules para Escudo!"
            } else {
                "Tip: Tap JUMP twice in mid-air for Double-Jump! Grab glowing blue Stars for a protective Shield & combo bonus!"
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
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
    Surface(
        shape = CircleShape,
        color = if (isPressed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
        tonalElevation = if (isPressed) 6.dp else 2.dp,
        modifier = Modifier
            .size(58.dp)
            .pointerInput(Unit) {
                while (true) {
                    awaitPointerEventScope {
                        awaitFirstDown(requireUnconsumed = false)
                        onPressChanged(true)
                        waitForUpOrCancellation()
                        onPressChanged(false)
                    }
                }
            }
            .testTag(tag)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDesc,
                tint = if (isPressed) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}
