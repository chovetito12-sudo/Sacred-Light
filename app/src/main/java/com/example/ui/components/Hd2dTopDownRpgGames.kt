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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.AutoAwesome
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
import androidx.compose.material3.MaterialTheme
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
import com.example.media.SacredMusicEngine
import com.example.media.SacredMusicTrack
import kotlin.math.hypot
import kotlin.math.sin

enum class TopDownRpgAdventure(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val virtueAwardEn: String,
    val virtueAwardEs: String,
    @DrawableRes val mapArtworkRes: Int,
    val musicTrack: SacredMusicTrack
) {
    GALILEE_ASSISI_RPG(
        id = "rpg_galilee_assisi",
        titleEn = "Village of Galilee & Assisi (HD-2D RPG)",
        titleEs = "Aldea de Galilea y Asís (RPG HD-2D)",
        subtitleEn = "Link's Awakening / Octopath Top-Down Quest • Meet Saints, Rescue the Lost Lamb & Share Loaves!",
        subtitleEs = "RPG Top-Down estilo SNES • Habla con Santos, Rescata la Oveja Perdida y Comparte Panes",
        virtueAwardEn = "Galilee Quest Hero",
        virtueAwardEs = "Héroe de Galilea",
        mapArtworkRes = R.drawable.img_game_hd2d_galilee_rpg_1798069987803,
        musicTrack = SacredMusicTrack.SNES_GALILEE_RPG
    ),
    LOURDES_DANIEL_RPG(
        id = "rpg_lourdes_daniel",
        titleEn = "Lourdes Grotto & Daniel's Lantern RPG",
        titleEs = "Gruta de Lourdes y Linternas de Daniel",
        subtitleEn = "HD-2D Starlight Top-Down RPG • Light Prayer Lanterns, Calm Gentle Lions & Find the Healing Spring!",
        subtitleEs = "RPG HD-2D de Luz • Enciende Linternas, Calma Leones y Descubre la Fuente de Lourdes",
        virtueAwardEn = "Lantern of Peace",
        virtueAwardEs = "Linterna de Paz",
        mapArtworkRes = R.drawable.img_game_hd2d_lourdes_grotto_1798070005256,
        musicTrack = SacredMusicTrack.PEACEFUL_LIONS_NIGHT
    )
}

private data class RpgQuestNpc(
    val id: String,
    val x: Float,
    val y: Float,
    val nameEn: String,
    val nameEs: String,
    val lineEn: String,
    val lineEs: String,
    val cloakColor: Color,
    val completed: Boolean = false
)

@Composable
fun Hd2dTopDownRpgPlay(
    adventure: TopDownRpgAdventure,
    isEs: Boolean,
    onWinVirtue: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val initialNpcs = remember(adventure) {
        if (adventure == TopDownRpgAdventure.GALILEE_ASSISI_RPG) {
            listOf(
                RpgQuestNpc(
                    "francis", 0.22f, 0.30f, "St. Francis", "San Francisco",
                    "Peace & good! The woodland birds told me a little lamb wandered near the sunlit fountain!",
                    "¡Paz y bien! ¡Los pajaritos me contaron que un corderito se perdió cerca de la fuente!",
                    Color(0xFF8C5B35)
                ),
                RpgQuestNpc(
                    "lamb", 0.78f, 0.28f, "Lost Lamb", "Corderito Perdido",
                    "Baa! Thank you for finding me! Now let's bring the 5 loaves basket to the village feast!",
                    "¡Beee! ¡Gracias por encontrarme! ¡Llevemos la canasta de 5 panes a la fiesta!",
                    Color(0xFFF7F4EB)
                ),
                RpgQuestNpc(
                    "gabriel", 0.25f, 0.76f, "Archangel Gabriel", "Arcángel Gabriel",
                    "Rejoice, young explorer! Your joyful kindness makes the whole Galilee meadow sparkle!",
                    "¡Alégrate, explorador! ¡Tu amabilidad hace brillar toda la pradera de Galilea!",
                    Color(0xFFFAD772)
                ),
                RpgQuestNpc(
                    "loaves", 0.76f, 0.74f, "5 Loaves & 2 Fish", "5 Panes y 2 Peces",
                    "Jesus blesses the shared picnic basket—now every family in the village has plenty to eat!",
                    "¡Jesús bendice la canasta compartida y ahora todas las familias de la aldea tienen abundancia!",
                    Color(0xFF439A86)
                )
            )
        } else {
            listOf(
                RpgQuestNpc(
                    "bernadette", 0.22f, 0.32f, "St. Bernadette", "Sta. Bernardita",
                    "Welcome to Massabielle Grotto! Brush the moss gently and light the prayer lanterns with me!",
                    "¡Bienvenido a la Gruta de Lourdes! ¡Enciende conmigo las linternas de oración!",
                    Color(0xFF4F7EA8)
                ),
                RpgQuestNpc(
                    "lion", 0.78f, 0.30f, "Daniel's Gentle Lion", "León Manso de Daniel",
                    "Purrr... Your golden peace aura calmed my roar! I will guard the glowing rose garden!",
                    "Purrr... ¡Tu aura dorada de paz me calmó! ¡Cuidaré el jardín de rosas luminosas!",
                    Color(0xFFD9953B)
                ),
                RpgQuestNpc(
                    "raphael", 0.24f, 0.75f, "Archangel Raphael", "Arcángel Rafael",
                    "Look at the crystal spring shining beside the waterfall—God brings healing and hope!",
                    "¡Mira cómo brilla el manantial junto a la cascada—Dios trae sanación y esperanza!",
                    Color(0xFF56B8A6)
                ),
                RpgQuestNpc(
                    "lady_lourdes", 0.76f, 0.74f, "Our Lady of Lourdes", "Virgen de Lourdes",
                    "Sweet child, carry this lantern of peace and loving kindness to everyone you meet!",
                    "Querido niño, ¡lleva esta linterna de paz y ternura a todas las personas que encuentres!",
                    Color(0xFFF6F5F0)
                )
            )
        }
    }

    var playerX by remember(adventure) { mutableFloatStateOf(0.50f) }
    var playerY by remember(adventure) { mutableFloatStateOf(0.52f) }
    var moveX by remember(adventure) { mutableIntStateOf(0) }
    var moveY by remember(adventure) { mutableIntStateOf(0) }
    var npcs by remember(adventure) { mutableStateOf(initialNpcs) }
    var dialogueSpeaker by remember(adventure) {
        mutableStateOf(if (isEs) "San Juan Diego" else "St. Juan Diego")
    }
    var dialogueText by remember(adventure) {
        mutableStateOf(
            if (isEs) {
                "¡Usa las flechas para caminar por la aldea HD-2D y toca ACCIÓN cerca de cada personaje brillante!"
            } else {
                "Walk around the lush HD-2D world with the D-pad and tap ACTION near each glowing friend!"
            }
        )
    }
    var auraPulse by remember(adventure) { mutableFloatStateOf(0f) }
    var elapsedSec by remember(adventure) { mutableFloatStateOf(0f) }
    var won by remember(adventure) { mutableStateOf(false) }

    val activeMusic by SacredMusicEngine.activeTrack.collectAsStateWithLifecycle()
    val musicPlaying by SacredMusicEngine.isPlaying.collectAsStateWithLifecycle()
    val playingGameMusic = musicPlaying && activeMusic == adventure.musicTrack

    DisposableEffect(adventure) {
        SacredMusicEngine.play(adventure.musicTrack)
        onDispose {
            if (SacredMusicEngine.activeTrack.value == adventure.musicTrack) {
                SacredMusicEngine.stop()
            }
        }
    }

    LaunchedEffect(adventure, won) {
        var lastNanos = 0L
        while (true) {
            withFrameNanos { now ->
                if (lastNanos == 0L) {
                    lastNanos = now
                    return@withFrameNanos
                }
                val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0.001f, 0.05f)
                lastNanos = now
                elapsedSec += dt
                if (auraPulse > 0f) auraPulse = (auraPulse - dt * 1.8f).coerceAtLeast(0f)

                if (!won) {
                    val speed = 0.34f
                    playerX = (playerX + moveX * speed * dt).coerceIn(0.10f, 0.90f)
                    playerY = (playerY + moveY * speed * dt).coerceIn(0.16f, 0.86f)

                    // Auto-greet if walking right next to an unvisited NPC
                    val close = npcs.firstOrNull { !it.completed && hypot(playerX - it.x, playerY - it.y) < 0.11f }
                    if (close != null) {
                        auraPulse = 1f
                        dialogueSpeaker = if (isEs) close.nameEs else close.nameEn
                        dialogueText = if (isEs) close.lineEs else close.lineEn
                        npcs = npcs.map { if (it.id == close.id) it.copy(completed = true) else it }
                        if (npcs.all { it.completed }) {
                            won = true
                            onWinVirtue(if (isEs) adventure.virtueAwardEs else adventure.virtueAwardEn)
                        }
                    }
                }
            }
        }
    }

    val completedCount = npcs.count { it.completed }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("hd2d_rpg_${adventure.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    IconButton(onClick = onClose, modifier = Modifier.testTag("rpg_back_button")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = if (isEs) "Salir del RPG" else "Exit RPG"
                        )
                    }
                    Column {
                        Text(
                            text = if (isEs) adventure.titleEs else adventure.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) "Misiones: $completedCount/${npcs.size}" else "Quests: $completedCount/${npcs.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                IconButton(
                    onClick = { SacredMusicEngine.toggleTrack(adventure.musicTrack) },
                    modifier = Modifier.testTag("rpg_music_toggle")
                ) {
                    Icon(
                        imageVector = if (playingGameMusic) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                        contentDescription = if (isEs) "Música RPG" else "RPG music",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Lush Top-Down HD-2D Map Viewport with Dynamic Camera Focus & Depth Perception
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(248.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFF10202E))
            ) {
                Image(
                    painter = painterResource(id = adventure.mapArtworkRes),
                    contentDescription = if (isEs) adventure.titleEs else adventure.titleEn,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = 1.24f
                            scaleY = 1.24f
                            translationX = (0.5f - playerX) * 62f
                            translationY = (0.5f - playerY) * 44f
                        }
                )

                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Octopath-style sunbeam glow
                    drawRect(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x33FFE58A), Color.Transparent),
                            center = Offset(w * 0.25f, h * 0.2f),
                            radius = w * 0.7f
                        )
                    )

                    // Draw glowing quest NPCs with 16-bit pixel sprites + depth shadows
                    npcs.forEachIndexed { idx, npc ->
                        val nx = w * npc.x
                        val ny = h * npc.y
                        val bob = sin(elapsedSec * 3.5f + idx) * 2.5.dp.toPx()
                        val u = 3.5.dp.toPx()

                        // Quest beacon halo
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    if (npc.completed) Color(0x886FE8A5) else Color(0xBBFFE07A),
                                    Color.Transparent
                                ),
                                center = Offset(nx, ny - 2f * u),
                                radius = 22.dp.toPx()
                            ),
                            radius = 22.dp.toPx(),
                            center = Offset(nx, ny - 2f * u)
                        )
                        // Ground shadow
                        drawOval(Color(0x66000000), Offset(nx - 3.2f * u, ny + 1.5f * u), Size(6.4f * u, 2f * u))
                        // Pixel NPC body
                        drawRect(npc.cloakColor, Offset(nx - 2.4f * u, ny - 3.6f * u + bob), Size(4.8f * u, 5.4f * u))
                        drawRect(Color(0xFFE7BA97), Offset(nx - 1.9f * u, ny - 6.6f * u + bob), Size(3.8f * u, 3.2f * u))
                        // Quest sparkle icon above head
                        if (!npc.completed) {
                            drawCircle(Color(0xFFFFD859), radius = 3.2.dp.toPx(), center = Offset(nx, ny - 9.2f * u + bob))
                        }
                    }

                    // Peace / Kindness Aura Burst on action
                    val px = w * playerX
                    val py = h * playerY
                    if (auraPulse > 0f) {
                        val r = (1f - auraPulse) * 58.dp.toPx() + 14.dp.toPx()
                        drawCircle(
                            color = Color(0xFFFFE588).copy(alpha = auraPulse * 0.7f),
                            radius = r,
                            center = Offset(px, py - 8.dp.toPx())
                        )
                    }

                    // Hero Pixel Sprite (Top-Down Link's Awakening style)
                    val u = 3.8.dp.toPx()
                    val stepBob = if (moveX != 0 || moveY != 0) sin(elapsedSec * 14f) * 2.dp.toPx() else 0f
                    drawOval(Color(0x77000000), Offset(px - 3.4f * u, py + 1.8f * u), Size(6.8f * u, 2.2f * u))
                    // Luminous adventurer cape
                    drawRect(Color(0xFF2E7D5B), Offset(px - 2.6f * u, py - 4.0f * u + stepBob), Size(5.2f * u, 5.6f * u))
                    drawRect(Color(0xFFFFD76A), Offset(px - 2.6f * u, py - 1.5f * u + stepBob), Size(5.2f * u, 1.3f * u))
                    drawRect(Color(0xFFE2AD86), Offset(px - 2.1f * u, py - 7.2f * u + stepBob), Size(4.2f * u, 3.4f * u))
                    drawRect(Color(0xFF3E2723), Offset(px - 2.3f * u, py - 7.8f * u + stepBob), Size(4.6f * u, 1.4f * u))

                    // Tilt-Shift Depth-of-Field Vignette & Floating Golden Fireflies
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0x4C0A1727), Color.Transparent),
                            startY = 0f,
                            endY = h * 0.18f
                        )
                    )
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color(0x5A0A1727)),
                            startY = h * 0.82f,
                            endY = h
                        )
                    )
                    for (i in 0 until 12) {
                        val fx = ((i * 93f + elapsedSec * 15f) % w)
                        val fy = ((i * 61f + sin(elapsedSec * 2f + i) * 14f + h) % h)
                        drawCircle(Color(0xAAFFF0A6), radius = 2.2.dp.toPx(), center = Offset(fx, fy))
                    }
                }

                if (won) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xCC11243A)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Star, contentDescription = null, tint = Color(0xFFFFD86E), modifier = Modifier.size(34.dp))
                            Text(
                                text = if (isEs) "¡Misión Sagrada Completada!" else "Sacred RPG Quest Complete!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Button(
                                onClick = {
                                    playerX = 0.50f
                                    playerY = 0.52f
                                    npcs = initialNpcs
                                    won = false
                                }
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (isEs) "Explorar Otra Vez" else "Explore Again")
                            }
                        }
                    }
                }
            }

            // Classic JRPG / SNES Dialogue Box
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = dialogueSpeaker,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = dialogueText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            // 4-Way SNES D-Pad + Action/Peace Aura Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ArcadeHoldButton(
                        icon = Icons.Rounded.ArrowUpward,
                        contentDescription = if (isEs) "Caminar arriba" else "Walk up",
                        onHoldChanged = { moveY = if (it) -1 else 0 },
                        tag = "rpg_dpad_up"
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ArcadeHoldButton(
                            icon = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = if (isEs) "Caminar izquierda" else "Walk left",
                            onHoldChanged = { moveX = if (it) -1 else 0 },
                            tag = "rpg_dpad_left"
                        )
                        ArcadeHoldButton(
                            icon = Icons.Rounded.ArrowDownward,
                            contentDescription = if (isEs) "Caminar abajo" else "Walk down",
                            onHoldChanged = { moveY = if (it) 1 else 0 },
                            tag = "rpg_dpad_down"
                        )
                        ArcadeHoldButton(
                            icon = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = if (isEs) "Caminar derecha" else "Walk right",
                            onHoldChanged = { moveX = if (it) 1 else 0 },
                            tag = "rpg_dpad_right"
                        )
                    }
                }

                FilledTonalButton(
                    onClick = {
                        auraPulse = 1f
                        val nearest = npcs.minByOrNull { hypot(playerX - it.x, playerY - it.y) }
                        if (nearest != null && hypot(playerX - nearest.x, playerY - nearest.y) < 0.24f) {
                            dialogueSpeaker = if (isEs) nearest.nameEs else nearest.nameEn
                            dialogueText = if (isEs) nearest.lineEs else nearest.lineEn
                            npcs = npcs.map { if (it.id == nearest.id) it.copy(completed = true) else it }
                            if (npcs.all { it.completed } && !won) {
                                won = true
                                onWinVirtue(if (isEs) adventure.virtueAwardEs else adventure.virtueAwardEn)
                            }
                        } else {
                            dialogueSpeaker = if (isEs) "Luz de Paz" else "Peace Aura"
                            dialogueText = if (isEs) {
                                "¡Acércate a un personaje brillante con el pad para hablar y completar la misión!"
                            } else {
                                "Walk closer to a glowing friend on the map and tap ACTION to speak with them!"
                            }
                        }
                    },
                    modifier = Modifier
                        .height(54.dp)
                        .testTag("rpg_action_button")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "ACCIÓN" else "ACTION", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

private sealed interface ActiveHd2dGame {
    data class SideScroller(val game: SideScrollerAdventure) : ActiveHd2dGame
    data class TopDownRpg(val game: TopDownRpgAdventure) : ActiveHd2dGame
}

/**
 * Full 100% Offline HD-2D SNES / Octopath / Link's Awakening Kids Arcade Hub
 * featuring 2 Side-Scrollers + 2 Top-Down RPGs based on Bible Stories, Saints & Apparitions!
 */
@Composable
fun KidsHd2dArcadeHub(
    isEs: Boolean,
    onWinVirtueStar: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeGame by remember { mutableStateOf<ActiveHd2dGame?>(null) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when (val current = activeGame) {
            is ActiveHd2dGame.SideScroller -> {
                Hd2dSideScrollerGamePlay(
                    adventure = current.game,
                    isEs = isEs,
                    onWinVirtue = onWinVirtueStar,
                    onClose = { activeGame = null }
                )
            }
            is ActiveHd2dGame.TopDownRpg -> {
                Hd2dTopDownRpgPlay(
                    adventure = current.game,
                    isEs = isEs,
                    onWinVirtue = onWinVirtueStar,
                    onClose = { activeGame = null }
                )
            }
            null -> {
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
                                "Juegos HD-2D Retro (SNES / RPG • 100% Offline)"
                            } else {
                                "HD-2D Retro Arcade & RPGs (100% Offline)"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) {
                                "Plataformas 2D y RPGs inspirados en aventuras clásicas con música 16-bit de la Biblia, Santos y Apariciones."
                            } else {
                                "2D side-scrollers & top-down RPGs with lush HD-2D depth, pixel heroes & catchy 16-bit music!"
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
                        badge = if (isEs) "2D Plataformas • 16-Bit" else "2D Side-Scroller • 16-Bit",
                        artRes = adv.bgArtworkRes,
                        isEs = isEs,
                        tag = "launch_${adv.id}",
                        onPlay = { activeGame = ActiveHd2dGame.SideScroller(adv) }
                    )
                }

                // Top-Down HD-2D RPG Cards
                TopDownRpgAdventure.entries.forEach { rpg ->
                    ArcadeGameLaunchCard(
                        title = if (isEs) rpg.titleEs else rpg.titleEn,
                        subtitle = if (isEs) rpg.subtitleEs else rpg.subtitleEn,
                        badge = if (isEs) "RPG Top-Down HD-2D" else "HD-2D Top-Down RPG",
                        artRes = rpg.mapArtworkRes,
                        isEs = isEs,
                        tag = "launch_${rpg.id}",
                        onPlay = { activeGame = ActiveHd2dGame.TopDownRpg(rpg) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ArcadeGameLaunchCard(
    title: String,
    subtitle: String,
    badge: String,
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
