package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material.icons.rounded.OpenInBrowser
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.kids.ModeratedItchGameEntry
import com.example.data.kids.V34KidsContentLoader
import com.example.media.MidiInstrument
import com.example.media.MidiSynthPlayer
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.MarianIndigo
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

enum class FaithArcadeGameId(
    val id: String,
    val emoji: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val instructionsEn: String,
    val instructionsEs: String,
    val virtueEn: String,
    val virtueEs: String,
    val accentColor: Color
) {
    NOAH_ARK(
        id = "noah_ark",
        emoji = "⛵",
        titleEn = "Noah's Ark Animal Rescue",
        titleEs = "Rescate del Arca de Noé",
        subtitleEn = "Steer the wooden ark to catch paired animals & dodge driftwood!",
        subtitleEs = "¡Dirige el arca para rescatar animales y esquivar troncos!",
        instructionsEn = "Move Left/Right with D-Pad, Gamepad Stick, or drag on screen. Catch 🦁🐘🦒🕊️🐑 for points!",
        instructionsEs = "Muévete Izquierda/Derecha con D-Pad, Mando o deslizando. ¡Atrapa animales para ganar puntos!",
        virtueEn = "Stewardship",
        virtueEs = "Cuidado de la Creación",
        accentColor = Color(0xFF0284C7)
    ),
    DAVID_SLING(
        id = "david_sling",
        emoji = "🪨",
        titleEn = "David & Goliath Sling Quest",
        titleEs = "Honda de David y Goliat",
        subtitleEn = "Aim smooth river stones at golden shields with courage!",
        subtitleEs = "¡Lanza piedras lisas del río a los escudos dorados con valentía!",
        instructionsEn = "Move David Left/Right and press A (or Tap canvas) to sling smooth river stones upward!",
        instructionsEs = "Mueve a David y presiona A (o toca la pantalla) para lanzar piedras hacia los objetivos.",
        virtueEn = "Courage",
        virtueEs = "Valentía",
        accentColor = Color(0xFFD97706)
    ),
    JONAH_OCEAN(
        id = "jonah_ocean",
        emoji = "🐳",
        titleEn = "Jonah & the Great Fish Ocean Swim",
        titleEs = "Jonás y el Gran Pez en el Océano",
        subtitleEn = "Swim through glowing reefs gathering pearls of mercy!",
        subtitleEs = "¡Nada por arrecifes luminosos recogiendo perlas de misericordia!",
        instructionsEn = "Swim Up/Down/Left/Right with D-Pad, Gamepad, or drag. Collect glowing pearls and avoid whirlpools!",
        instructionsEs = "Nada Arriba/Abajo/Izquierda/Derecha. ¡Recoge perlas brillantes y evita remolinos!",
        virtueEn = "Mercy",
        virtueEs = "Misericordia",
        accentColor = Color(0xFF0891B2)
    ),
    GOOD_SHEPHERD(
        id = "good_shepherd",
        emoji = "🐑",
        titleEn = "Good Shepherd Meadow Runner",
        titleEs = "El Buen Pastor en la Pradera",
        subtitleEn = "Leap over fences & streams to rescue lost lambs!",
        subtitleEs = "¡Salta cercas y arroyos para rescatar ovejitas perdidas!",
        instructionsEn = "Press A / Up / Tap screen to jump over stone fences and rescue every little lamb 🐑!",
        instructionsEs = "Presiona A / Arriba / Toca la pantalla para saltar cercas y rescatar cada ovejita 🐑.",
        virtueEn = "Kindness",
        virtueEs = "Bondad",
        accentColor = Color(0xFF16A34A)
    ),
    BETHLEHEM_STAR(
        id = "bethlehem_star",
        emoji = "⭐",
        titleEn = "Star of Bethlehem Wise Men Voyage",
        titleEs = "Viaje de los Reyes Magos y la Estrella",
        subtitleEn = "Follow the golden star beam across starry desert dunes!",
        subtitleEs = "¡Sigue el rayo dorado de la estrella sobre las dunas estrelladas!",
        instructionsEn = "Steer Left/Right under the radiant Star of Bethlehem collecting 👑🌿✨ gifts while dodging gusts!",
        instructionsEs = "Dirige a los Reyes Magos bajo la Estrella recogiendo tesoros y esquivando nubes de arena.",
        virtueEn = "Wisdom",
        virtueEs = "Sabiduría",
        accentColor = Color(0xFF4F46E5)
    ),
    DANIEL_STARLIGHT(
        id = "daniel_starlight",
        emoji = "🦁",
        titleEn = "Daniel's Courageous Starlight Catch",
        titleEs = "Luz Estelar Valiente de Daniel",
        subtitleEn = "Catch angel prayer stars & bless sleepy lions with peace!",
        subtitleEs = "¡Atrapa estrellas de oración y bendice a los leones dormidos!",
        instructionsEn = "Move Daniel to catch golden stars & angel feathers. Press A to shine a peaceful blessing halo!",
        instructionsEs = "Mueve a Daniel para atrapar estrellas y plumas de ángel. ¡Presiona A para enviar luz de paz!",
        virtueEn = "Faithfulness",
        virtueEs = "Fidelidad",
        accentColor = Color(0xFF9333EA)
    ),
    ANGEL_HARP(
        id = "angel_harp",
        emoji = "🎵",
        titleEn = "Angels' Heavenly Harp Rhythm Hero",
        titleEs = "Arpa Celestial de los Ángeles (Ritmo)",
        subtitleEn = "4-lane real melody rhythm game with heavenly harp chimes!",
        subtitleEs = "¡Juego musical de 4 cuerdas con melodías reales de arpa celestial!",
        instructionsEn = "Tap the 4 glowing lanes (or press Y / X / B / A or D-Pad) when golden notes cross the halo bar!",
        instructionsEs = "Toca los 4 carriles (o presiona Y / X / B / A o D-Pad) cuando las notas crucen la barra dorada.",
        virtueEn = "Joyful Praise",
        virtueEs = "Alabanza Alegre",
        accentColor = Color(0xFFEC4899)
    ),
    FRANCIS_GARDEN(
        id = "francis_garden",
        emoji = "🐦",
        titleEn = "St. Francis Garden & Bird Sanctuary",
        titleEs = "Jardín y Santuario de Aves de San Francisco",
        subtitleEn = "Feed joyful songbirds & bloom Assisi roses across the meadow!",
        subtitleEs = "¡Alimenta pajaritos cantores y haz florecer rosas en Asís!",
        instructionsEn = "Walk St. Francis in all 4 directions (or drag). Visit hungry birds 🐦 and press A near buds to bloom roses 🌸!",
        instructionsEs = "Camina en las 4 direcciones. ¡Visita pajaritos 🐦 y presiona A junto a los brotes para florecer rosas 🌸!",
        virtueEn = "Gentle Peace",
        virtueEs = "Paz y Humildad",
        accentColor = Color(0xFF059669)
    );

    companion object {
        fun fromId(id: String): FaithArcadeGameId =
            entries.firstOrNull { it.id == id } ?: NOAH_ARK
    }
}

private object FaithArcadeHighScores {
    private const val PREFS = "sacred_light_v34_arcade_scores"

    fun loadBest(context: Context, gameId: String): Int =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(gameId, 0)

    fun saveIfHigher(context: Context, gameId: String, score: Int): Int {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val best = prefs.getInt(gameId, 0)
        return if (score > best) {
            prefs.edit().putInt(gameId, score).apply()
            score
        } else best
    }
}

/**
 * Hub displaying all 8 Built-In 100% Offline 60fps Canvas Faith Arcade Games +
 * Strictly Moderated Free Family Browser Games Portal (itch.io Kid-Safe Curated & Internet Archive;
 * GameJolt permanently removed).
 */
@Composable
fun KidsEightFaithArcadeGamesHub(
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (gameId: String, pointsEarned: Int, runTotalScore: Int, stageCleared: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var activeGame by remember { mutableStateOf<FaithArcadeGameId?>(null) }
    var scoreRefreshTick by remember { mutableIntStateOf(0) }

    // Moderated External Browser Games Portal (GameJolt removed; itch.io strictly curated)
    val staticPortalItems = remember(context) { V34KidsContentLoader.loadBrowserGamesPortal(context) }
    var liveItchTag by remember { mutableStateOf("family-friendly") }
    var liveItchGames by remember { mutableStateOf<List<ModeratedItchGameEntry>>(emptyList()) }
    var isLoadingItch by remember { mutableStateOf(false) }
    var hasLoadedItch by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 3 Smooth 60fps 2.5D Faith Racing Games (Chariot of Light, Bethlehem Star Dash, Noah's Ark River Run)
        KidsFaithRacingShowcaseSection(
            isEs = isEs,
            onEarnVirtue = onEarnVirtue,
            onRecordPoints = onRecordPoints
        )

        // Header Card for the 8 Built-in 60fps Faith Arcade Games
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)),
            border = BorderStroke(1.5.dp, CandleGoldBright.copy(alpha = 0.75f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("eight_faith_arcade_hub_header")
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SportsEsports,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (isEs) "🎮 8 Juegos Arcade de Fe 100% Sin Conexión (60fps)" else "🎮 8 Built-In 100% Offline Faith Arcade Games (60fps)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (isEs) {
                        "Gráficos alegres tipo caricatura, sonidos suaves de arpa, puntajes guardados, pantalla completa, controles táctiles D-Pad + ABXY y soporte hasta para 4 mandos Bluetooth/USB (Xbox, PlayStation, Switch, Backbone)."
                    } else {
                        "Bright cartoon visuals, gentle harp/celesta chimes, saved high scores, Fullscreen play, On-Screen D-Pad + ABXY, and up to 4 simultaneous Bluetooth/USB gamepads (Xbox, PlayStation, Switch, Backbone/Kishi)!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        // 8 Game Cards (2-column compact rows or single full cards)
        FaithArcadeGameId.entries.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { game ->
                    val best = remember(game.id, scoreRefreshTick) {
                        FaithArcadeHighScores.loadBest(context, game.id)
                    }
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.5.dp, game.accentColor.copy(alpha = 0.55f)),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { activeGame = game }
                            .testTag("faith_arcade_card_${game.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(game.emoji, style = MaterialTheme.typography.headlineMedium)
                                if (best > 0) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = CandleGoldBright.copy(alpha = 0.35f)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                                        ) {
                                            Icon(
                                                Icons.Rounded.EmojiEvents,
                                                contentDescription = null,
                                                tint = Color(0xFFB45309),
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Text(
                                                text = "$best",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFF78350F)
                                            )
                                        }
                                    }
                                }
                            }
                            Text(
                                text = if (isEs) game.titleEs else game.titleEn,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isEs) game.subtitleEs else game.subtitleEn,
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Button(
                                onClick = { activeGame = game },
                                colors = ButtonDefaults.buttonColors(containerColor = game.accentColor),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("faith_arcade_play_${game.id}")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = if (isEs) "Jugar" else "Play",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        // Strictly Moderated Free Family Browser Games Portal (itch.io Curated + Internet Archive; NO GameJolt)
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)),
            border = BorderStroke(1.5.dp, Color(0xFF059669).copy(alpha = 0.5f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("moderated_browser_games_portal_card")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.VerifiedUser,
                        contentDescription = null,
                        tint = Color(0xFF047857)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "🌐 Portal Moderado de Juegos Web Familiares (itch.io + Archive)" else "🌐 Strictly Moderated Family Browser Games (itch.io + Archive)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = if (isEs) {
                                "Escudo Familiar Activo: se bloquean automáticamente contenido +18, sexual, violencia, terror, diablos, demonios, infierno y lenguaje inapropiado. GameJolt eliminado permanentemente."
                            } else {
                                "Family Safety Shield Active: strictly blocks 18+, sexual content, violence, horror, devils, demons, hell, and inappropriate language. GameJolt permanently removed."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF065F46)
                        )
                    }
                }

                // Live Moderated itch.io Discovery Section
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isEs) "✨ Explorador Moderado de itch.io (Seguro para Niños)" else "✨ Live Moderated itch.io Kid-Safe Finder",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            FilledTonalButton(
                                onClick = {
                                    scope.launch {
                                        isLoadingItch = true
                                        liveItchGames = V34KidsContentLoader.fetchModeratedItchIoGames(liveItchTag)
                                        hasLoadedItch = true
                                        isLoadingItch = false
                                    }
                                },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                modifier = Modifier.testTag("itch_moderated_refresh_btn")
                            ) {
                                Icon(Icons.Rounded.Shield, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (isEs) "Buscar Seguros" else "Load Safe Picks")
                            }
                        }

                        val tags = listOf(
                            "family-friendly" to (if (isEs) "Familiar" else "Family"),
                            "wholesome" to (if (isEs) "Sanos" else "Wholesome"),
                            "educational" to (if (isEs) "Educativos" else "Educational"),
                            "cozy" to (if (isEs) "Tranquilos" else "Cozy"),
                            "music" to (if (isEs) "Música" else "Music")
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(tags) { (tagId, label) ->
                                FilterChip(
                                    selected = liveItchTag == tagId,
                                    onClick = {
                                        liveItchTag = tagId
                                        scope.launch {
                                            isLoadingItch = true
                                            liveItchGames = V34KidsContentLoader.fetchModeratedItchIoGames(tagId)
                                            hasLoadedItch = true
                                            isLoadingItch = false
                                        }
                                    },
                                    label = { Text(label) }
                                )
                            }
                        }

                        if (isLoadingItch) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                Text(
                                    text = if (isEs) "Moderando resultados de itch.io..." else "Moderating itch.io games for family safety...",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        } else if (hasLoadedItch && liveItchGames.isEmpty()) {
                            Text(
                                text = if (isEs) {
                                    "Sin conexión o todos los resultados fueron filtrados. ¡Disfruta los 8 Juegos Arcade 100% sin conexión arriba!"
                                } else {
                                    "Offline or no newly filtered items available right now. Enjoy our 8 Built-In 100% Offline Arcade Games above!"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else if (liveItchGames.isNotEmpty()) {
                            liveItchGames.take(6).forEach { entry ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = entry.title,
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = entry.summary,
                                                style = MaterialTheme.typography.bodySmall,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        OutlinedButton(
                                            onClick = {
                                                runCatching {
                                                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(entry.url)))
                                                }
                                            },
                                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                        ) {
                                            Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(15.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isEs) "Abrir" else "Open")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Curated Portal Cards (Each paired with a 1-tap Offline Built-In Equivalent!)
                staticPortalItems.forEach { portal ->
                    val offlineMatch = FaithArcadeGameId.fromId(portal.offlineEquivalentId)
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("portal_card_${portal.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isEs) portal.titleEs else portal.titleEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Color(0xFFD1FAE5)
                                ) {
                                    Text(
                                        text = portal.source,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF065F46),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Text(
                                text = "${portal.ageRating} • ${portal.controls}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isEs) portal.descriptionEs else portal.descriptionEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { activeGame = offlineMatch },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = if (isEs) "${offlineMatch.emoji} Jugar Offline" else "${offlineMatch.emoji} Play Offline",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                OutlinedButton(
                                    onClick = {
                                        runCatching {
                                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(portal.url)))
                                        }
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = if (isEs) "Web Seguro" else "Safe Web",
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Active 60fps Canvas Faith Arcade Game Fullscreen / Embedded Dialog
    activeGame?.let { game ->
        FaithArcadeGamePlayerDialog(
            game = game,
            isEs = isEs,
            onDismiss = {
                scoreRefreshTick++
                activeGame = null
            },
            onFinishScore = { finalScore ->
                FaithArcadeHighScores.saveIfHigher(context, game.id, finalScore)
                scoreRefreshTick++
                if (finalScore >= 30) {
                    onEarnVirtue(if (isEs) game.virtueEs else game.virtueEn)
                    onRecordPoints(game.id, finalScore, finalScore, (finalScore / 50).coerceAtLeast(1))
                }
            }
        )
    }
}

private data class ArcadeEntity(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    val good: Boolean,
    val emoji: String,
    val lane: Int = 0,
    val midiNote: Int = 60,
    var active: Boolean = true
)

@Composable
private fun FaithArcadeGamePlayerDialog(
    game: FaithArcadeGameId,
    isEs: Boolean,
    onDismiss: () -> Unit,
    onFinishScore: (Int) -> Unit
) {
    val context = LocalContext.current
    val controller = rememberMultiGamepadController()
    var isFullscreen by remember { mutableStateOf(true) }
    var showTouchPad by remember { mutableStateOf(true) }
    var soundEnabled by remember { mutableStateOf(true) }

    var score by remember(game) { mutableIntStateOf(0) }
    var bestScore by remember(game) { mutableIntStateOf(FaithArcadeHighScores.loadBest(context, game.id)) }
    var hearts by remember(game) { mutableIntStateOf(3) }
    var combo by remember(game) { mutableIntStateOf(0) }
    var gameOver by remember(game) { mutableStateOf(false) }
    var runKey by remember(game) { mutableIntStateOf(0) }
    var statusBanner by remember(game) {
        mutableStateOf(if (isEs) game.instructionsEs else game.instructionsEn)
    }

    // Normalized player position [0..1]
    var playerX by remember(game, runKey) { mutableFloatStateOf(0.5f) }
    var playerY by remember(game, runKey) {
        mutableFloatStateOf(
            when (game) {
                FaithArcadeGameId.GOOD_SHEPHERD -> 0.78f
                FaithArcadeGameId.JONAH_OCEAN, FaithArcadeGameId.FRANCIS_GARDEN -> 0.55f
                else -> 0.84f
            }
        )
    }
    var playerVy by remember(game, runKey) { mutableFloatStateOf(0f) }
    var haloFlash by remember(game, runKey) { mutableFloatStateOf(0f) }
    var animTime by remember(game, runKey) { mutableFloatStateOf(0f) }
    val entities = remember(game, runKey) { mutableStateListOf<ArcadeEntity>() }
    val projectiles = remember(game, runKey) { mutableStateListOf<ArcadeEntity>() }

    fun playNote(midi: Int, instrument: MidiInstrument = MidiInstrument.CELESTIAL_HARP) {
        if (!soundEnabled) return
        MidiSynthPlayer.playNote(midi, instrument)
    }

    fun awardPoints(pts: Int, note: Int = 72) {
        score += pts
        combo += 1
        if (score > bestScore) {
            bestScore = FaithArcadeHighScores.saveIfHigher(context, game.id, score)
        }
        playNote(note, if (game == FaithArcadeGameId.ANGEL_HARP) MidiInstrument.CELESTIAL_HARP else MidiInstrument.CELESTA_MUSIC_BOX)
    }

    fun loseHeart() {
        hearts -= 1
        combo = 0
        playNote(48, MidiInstrument.GRAND_PIANO)
        if (hearts <= 0) {
            gameOver = true
            onFinishScore(score)
        }
    }

    fun triggerActionA() {
        if (gameOver) {
            score = 0; hearts = 3; combo = 0; gameOver = false; runKey++
            return
        }
        when (game) {
            FaithArcadeGameId.DAVID_SLING -> {
                projectiles.add(ArcadeEntity(playerX, playerY - 0.05f, 0f, -1.15f, true, "🪨"))
                playNote(67, MidiInstrument.ACOUSTIC_GUITAR)
            }
            FaithArcadeGameId.GOOD_SHEPHERD -> {
                if (playerY >= 0.75f) {
                    playerVy = -1.25f
                    playNote(74, MidiInstrument.CELESTA_MUSIC_BOX)
                }
            }
            FaithArcadeGameId.DANIEL_STARLIGHT -> {
                haloFlash = 1f
                var calmed = 0
                entities.forEach { e ->
                    if (!e.good && e.active && abs(e.x - playerX) < 0.28f && abs(e.y - playerY) < 0.30f) {
                        e.active = false
                        calmed++
                    }
                }
                if (calmed > 0) {
                    awardPoints(calmed * 15, 79)
                    statusBanner = if (isEs) "✨ ¡Bendición de paz sobre los leones!" else "✨ Peaceful blessing calmed the lions!"
                } else {
                    playNote(76, MidiInstrument.CELESTIAL_HARP)
                }
            }
            FaithArcadeGameId.FRANCIS_GARDEN -> {
                haloFlash = 1f
                var bloomed = 0
                entities.forEach { e ->
                    if (e.active && abs(e.x - playerX) < 0.16f && abs(e.y - playerY) < 0.16f) {
                        e.active = false
                        bloomed++
                    }
                }
                if (bloomed > 0) {
                    awardPoints(bloomed * 20, 81)
                    statusBanner = if (isEs) "🌸 ¡Las rosas y aves cantan de alegría!" else "🌸 Assisi roses & songbirds rejoice!"
                } else {
                    playNote(72, MidiInstrument.WOODWIND_FLUTE)
                }
            }
            else -> {
                haloFlash = 0.7f
                playNote(76)
            }
        }
    }

    fun triggerHarpLane(lane: Int) {
        if (game != FaithArcadeGameId.ANGEL_HARP || gameOver) return
        val hitTargetY = 0.80f
        val melodyNotes = intArrayOf(60, 64, 67, 72)
        val match = entities.firstOrNull { it.active && it.lane == lane && abs(it.y - hitTargetY) < 0.14f }
        if (match != null) {
            match.active = false
            val perfect = abs(match.y - hitTargetY) < 0.06f
            awardPoints(if (perfect) 25 else 15, match.midiNote)
            statusBanner = if (perfect) {
                if (isEs) "🌟 ¡PERFECTO! Combo x$combo" else "🌟 PERFECT! Combo x$combo"
            } else {
                if (isEs) "🎵 ¡Bien! Combo x$combo" else "🎵 Good! Combo x$combo"
            }
        } else {
            playNote(melodyNotes[lane.coerceIn(0, 3)], MidiInstrument.CELESTIAL_HARP)
        }
    }

    DisposableEffect(controller, game, runKey) {
        controller.onPressA = { triggerActionA() }
        controller.onPressLane = { lane ->
            if (game == FaithArcadeGameId.ANGEL_HARP) triggerHarpLane(lane)
        }
        onDispose {
            controller.onPressA = null
            controller.onPressLane = null
        }
    }

    // 60fps Game Loop using Compose withFrameNanos
    LaunchedEffect(game, runKey, gameOver) {
        if (gameOver) return@LaunchedEffect
        var lastNanos = 0L
        var spawnTimer = 0f
        var harpNoteIndex = 0
        val harpSong = intArrayOf(60, 64, 67, 72, 69, 67, 64, 62, 60, 64, 67, 71, 72, 67, 64, 60)

        while (!gameOver) {
            withFrameNanos { frameTime ->
                if (lastNanos == 0L) {
                    lastNanos = frameTime
                    return@withFrameNanos
                }
                val dt = ((frameTime - lastNanos) / 1_000_000_000f).coerceIn(0.001f, 0.05f)
                lastNanos = frameTime
                animTime += dt
                if (haloFlash > 0f) haloFlash = (haloFlash - dt * 2.5f).coerceAtLeast(0f)

                val moveSpeed = 0.78f
                when (game) {
                    FaithArcadeGameId.GOOD_SHEPHERD -> {
                        if (controller.up && playerY >= 0.75f) {
                            playerVy = -1.25f
                            playNote(74)
                        }
                        playerVy += 3.1f * dt
                        playerY += playerVy * dt
                        if (playerY > 0.78f) {
                            playerY = 0.78f
                            playerVy = 0f
                        }
                        playerX = 0.22f
                    }
                    FaithArcadeGameId.JONAH_OCEAN, FaithArcadeGameId.FRANCIS_GARDEN -> {
                        if (controller.left) playerX -= moveSpeed * dt
                        if (controller.right) playerX += moveSpeed * dt
                        if (controller.up) playerY -= moveSpeed * dt
                        if (controller.down) playerY += moveSpeed * dt
                        playerX = playerX.coerceIn(0.08f, 0.92f)
                        playerY = playerY.coerceIn(0.16f, 0.88f)
                    }
                    FaithArcadeGameId.ANGEL_HARP -> {
                        // Rhythm lanes handled by triggers
                    }
                    else -> {
                        if (controller.left) playerX -= moveSpeed * dt
                        if (controller.right) playerX += moveSpeed * dt
                        playerX = playerX.coerceIn(0.10f, 0.90f)
                    }
                }

                // Spawning per game mode
                spawnTimer += dt
                val spawnInterval = when (game) {
                    FaithArcadeGameId.ANGEL_HARP -> 0.58f
                    FaithArcadeGameId.GOOD_SHEPHERD -> 1.15f
                    FaithArcadeGameId.FRANCIS_GARDEN -> 1.1f
                    else -> (0.95f - (score / 600f)).coerceIn(0.45f, 0.95f)
                }

                if (spawnTimer >= spawnInterval) {
                    spawnTimer = 0f
                    when (game) {
                        FaithArcadeGameId.NOAH_ARK -> {
                            val isGood = Random.nextFloat() < 0.76f
                            val animals = listOf("🦁", "🐘", "🦒", "🕊️", "🐑", "🐢")
                            entities.add(
                                ArcadeEntity(
                                    x = Random.nextFloat() * 0.80f + 0.10f,
                                    y = 0.06f,
                                    vx = 0f,
                                    vy = 0.34f + (score / 1200f).coerceAtMost(0.25f),
                                    good = isGood,
                                    emoji = if (isGood) animals.random() else "🪵"
                                )
                            )
                        }
                        FaithArcadeGameId.DAVID_SLING -> {
                            val isGood = Random.nextFloat() < 0.72f
                            entities.add(
                                ArcadeEntity(
                                    x = Random.nextFloat() * 0.80f + 0.10f,
                                    y = 0.08f,
                                    vx = (Random.nextFloat() - 0.5f) * 0.22f,
                                    vy = if (isGood) 0.22f else 0.34f,
                                    good = isGood,
                                    emoji = if (isGood) "🛡️" else "☄️"
                                )
                            )
                        }
                        FaithArcadeGameId.JONAH_OCEAN -> {
                            val isGood = Random.nextFloat() < 0.72f
                            entities.add(
                                ArcadeEntity(
                                    x = 0.96f,
                                    y = Random.nextFloat() * 0.72f + 0.16f,
                                    vx = -(0.34f + (score / 1400f).coerceAtMost(0.25f)),
                                    vy = sin(animTime * 3f) * 0.06f,
                                    good = isGood,
                                    emoji = if (isGood) "🫧" else "🌀"
                                )
                            )
                        }
                        FaithArcadeGameId.GOOD_SHEPHERD -> {
                            val isLamb = Random.nextFloat() < 0.58f
                            entities.add(
                                ArcadeEntity(
                                    x = 0.98f,
                                    y = if (isLamb) (if (Random.nextBoolean()) 0.56f else 0.76f) else 0.79f,
                                    vx = -(0.46f + (score / 1500f).coerceAtMost(0.25f)),
                                    vy = 0f,
                                    good = isLamb,
                                    emoji = if (isLamb) "🐑" else "🪨"
                                )
                            )
                        }
                        FaithArcadeGameId.BETHLEHEM_STAR -> {
                            val isGift = Random.nextFloat() < 0.75f
                            val gifts = listOf("⭐", "👑", "✨", "🌿")
                            entities.add(
                                ArcadeEntity(
                                    x = Random.nextFloat() * 0.80f + 0.10f,
                                    y = 0.06f,
                                    vx = 0f,
                                    vy = 0.35f,
                                    good = isGift,
                                    emoji = if (isGift) gifts.random() else "💨"
                                )
                            )
                        }
                        FaithArcadeGameId.DANIEL_STARLIGHT -> {
                            val isStar = Random.nextFloat() < 0.74f
                            entities.add(
                                ArcadeEntity(
                                    x = Random.nextFloat() * 0.80f + 0.10f,
                                    y = 0.06f,
                                    vx = if (isStar) 0f else (Random.nextFloat() - 0.5f) * 0.15f,
                                    vy = 0.30f,
                                    good = isStar,
                                    emoji = if (isStar) (if (Random.nextBoolean()) "🌟" else "🪶") else "🦁"
                                )
                            )
                        }
                        FaithArcadeGameId.ANGEL_HARP -> {
                            val note = harpSong[harpNoteIndex % harpSong.size]
                            harpNoteIndex++
                            val lane = when {
                                note <= 62 -> 0
                                note <= 65 -> 1
                                note <= 69 -> 2
                                else -> 3
                            }
                            entities.add(
                                ArcadeEntity(
                                    x = 0.16f + lane * 0.226f,
                                    y = 0.06f,
                                    vx = 0f,
                                    vy = 0.44f,
                                    good = true,
                                    emoji = "🎵",
                                    lane = lane,
                                    midiNote = note
                                )
                            )
                        }
                        FaithArcadeGameId.FRANCIS_GARDEN -> {
                            if (entities.size < 7) {
                                val items = listOf("🐦", "🌸", "🌻", "🦋")
                                entities.add(
                                    ArcadeEntity(
                                        x = Random.nextFloat() * 0.78f + 0.11f,
                                        y = Random.nextFloat() * 0.64f + 0.18f,
                                        vx = (Random.nextFloat() - 0.5f) * 0.06f,
                                        vy = (Random.nextFloat() - 0.5f) * 0.06f,
                                        good = true,
                                        emoji = items.random()
                                    )
                                )
                            }
                        }
                    }
                }

                // Update projectiles (David & Goliath)
                projectiles.forEach { p ->
                    p.x += p.vx * dt
                    p.y += p.vy * dt
                    if (p.y < 0f) p.active = false
                    entities.forEach { e ->
                        if (e.active && p.active && abs(e.x - p.x) < 0.09f && abs(e.y - p.y) < 0.09f) {
                            e.active = false
                            p.active = false
                            awardPoints(if (e.good) 20 else 10, if (e.good) 76 else 69)
                        }
                    }
                }
                projectiles.removeAll { !it.active }

                // Update entities & check collisions
                entities.forEach { e ->
                    if (!e.active) return@forEach
                    e.x += e.vx * dt
                    e.y += e.vy * dt

                    if (game == FaithArcadeGameId.FRANCIS_GARDEN) {
                        if (e.x < 0.08f || e.x > 0.92f) e.vx = -e.vx
                        if (e.y < 0.16f || e.y > 0.86f) e.vy = -e.vy
                        if (abs(e.x - playerX) < 0.09f && abs(e.y - playerY) < 0.09f) {
                            e.active = false
                            awardPoints(15, 76 + (combo % 5))
                        }
                    } else if (game == FaithArcadeGameId.ANGEL_HARP) {
                        if (e.y > 0.96f) {
                            e.active = false
                            combo = 0
                        }
                    } else {
                        val hitDist = 0.095f
                        if (abs(e.x - playerX) < hitDist && abs(e.y - playerY) < hitDist) {
                            e.active = false
                            if (e.good) {
                                awardPoints(15, 72 + ((combo % 6) * 2))
                            } else {
                                loseHeart()
                            }
                        } else if (e.y > 1.02f || e.x < -0.06f) {
                            e.active = false
                        }
                    }
                }
                entities.removeAll { !it.active }
            }
        }
    }

    val stageBody: @Composable () -> Unit = {
        Surface(
            color = Color(0xFF0F172A),
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .bindArcadeHardwareGamepad(controller)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Compact Top HUD Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(game.emoji, style = MaterialTheme.typography.titleLarge)
                        Column {
                            Text(
                                text = if (isEs) game.titleEs else game.titleEn,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "⭐ $score  •  🏆 $bestScore  •  ${"❤️".repeat(hearts.coerceAtLeast(0))}",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFFFFE082),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { soundEnabled = !soundEnabled },
                            modifier = Modifier.testTag("arcade_sound_toggle")
                        ) {
                            Icon(
                                imageVector = if (soundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                                contentDescription = if (soundEnabled) "Mute SFX" else "Enable SFX",
                                tint = Color.White
                            )
                        }
                        IconButton(
                            onClick = { showTouchPad = !showTouchPad },
                            modifier = Modifier.testTag("arcade_touchpad_toggle")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SportsEsports,
                                contentDescription = "Toggle Touch Gamepad",
                                tint = if (showTouchPad) Color(0xFFFFD54F) else Color.White.copy(alpha = 0.6f)
                            )
                        }
                        IconButton(
                            onClick = { isFullscreen = !isFullscreen },
                            modifier = Modifier.testTag("arcade_fullscreen_toggle")
                        ) {
                            Icon(
                                imageVector = if (isFullscreen) Icons.Rounded.FullscreenExit else Icons.Rounded.Fullscreen,
                                contentDescription = "Toggle Fullscreen",
                                tint = Color.White
                            )
                        }
                        IconButton(
                            onClick = {
                                onFinishScore(score)
                                onDismiss()
                            },
                            modifier = Modifier.testTag("arcade_close_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = if (isEs) "Salir" else "Close",
                                tint = Color.White
                            )
                        }
                    }
                }

                // Live 60fps Cartoon Canvas Arena
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .pointerInput(game, gameOver) {
                            detectTapGestures { offset ->
                                if (gameOver) {
                                    score = 0; hearts = 3; combo = 0; gameOver = false; runKey++
                                } else if (game == FaithArcadeGameId.ANGEL_HARP) {
                                    val lane = ((offset.x / size.width.coerceAtLeast(1)) * 4f).toInt().coerceIn(0, 3)
                                    triggerHarpLane(lane)
                                } else {
                                    triggerActionA()
                                }
                            }
                        }
                        .pointerInput(game, gameOver) {
                            detectDragGestures { change, _ ->
                                change.consume()
                                if (!gameOver && game != FaithArcadeGameId.ANGEL_HARP) {
                                    val nx = (change.position.x / size.width.coerceAtLeast(1)).coerceIn(0.08f, 0.92f)
                                    val ny = (change.position.y / size.height.coerceAtLeast(1)).coerceIn(0.16f, 0.88f)
                                    if (game != FaithArcadeGameId.GOOD_SHEPHERD) {
                                        playerX = nx
                                    }
                                    if (game == FaithArcadeGameId.JONAH_OCEAN || game == FaithArcadeGameId.FRANCIS_GARDEN) {
                                        playerY = ny
                                    }
                                }
                            }
                        }
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawArcadeBackground(game, animTime)

                        // Harp Rhythm 4-Lane Track & Hit Bar
                        if (game == FaithArcadeGameId.ANGEL_HARP) {
                            val laneLabels = listOf("Y", "X", "B", "A")
                            val laneColors = listOf(Color(0xFFF59E0B), Color(0xFF3B82F6), Color(0xFFEF4444), Color(0xFF10B981))
                            val hitY = size.height * 0.80f
                            drawRoundRect(
                                color = Color(0x66FFD54F),
                                topLeft = Offset(size.width * 0.04f, hitY - 18.dp.toPx()),
                                size = Size(size.width * 0.92f, 36.dp.toPx()),
                                cornerRadius = CornerRadius(14.dp.toPx())
                            )
                            for (i in 0..3) {
                                val lx = size.width * (0.16f + i * 0.226f)
                                drawLine(
                                    color = laneColors[i].copy(alpha = 0.65f),
                                    start = Offset(lx, 0f),
                                    end = Offset(lx, size.height),
                                    strokeWidth = 4.dp.toPx()
                                )
                                drawCircle(
                                    color = laneColors[i],
                                    radius = 20.dp.toPx(),
                                    center = Offset(lx, hitY)
                                )
                                drawEmojiCentered(laneLabels[i], lx, hitY + 7.dp.toPx(), 18.dp.toPx(), Color.White)
                            }
                        }

                        // Projectiles
                        projectiles.forEach { p ->
                            drawEmojiCentered(p.emoji, p.x * size.width, p.y * size.height, 26.dp.toPx())
                        }

                        // Entities
                        entities.forEach { e ->
                            val cx = e.x * size.width
                            val cy = e.y * size.height
                            if (e.good) {
                                drawCircle(
                                    color = Color(0x44FFD54F),
                                    radius = 24.dp.toPx(),
                                    center = Offset(cx, cy)
                                )
                            }
                            drawEmojiCentered(e.emoji, cx, cy + 8.dp.toPx(), 32.dp.toPx())
                        }

                        // Player Character (skip in Angel Harp lane mode)
                        if (game != FaithArcadeGameId.ANGEL_HARP) {
                            val px = playerX * size.width
                            val py = playerY * size.height
                            if (haloFlash > 0f) {
                                drawCircle(
                                    color = Color(0xFFFFE082).copy(alpha = haloFlash * 0.55f),
                                    radius = (42f + (1f - haloFlash) * 48f).dp.toPx(),
                                    center = Offset(px, py)
                                )
                            }
                            drawCircle(
                                color = Color(0x55FFFFFF),
                                radius = 28.dp.toPx(),
                                center = Offset(px, py)
                            )
                            val playerEmoji = when (game) {
                                FaithArcadeGameId.NOAH_ARK -> "⛵"
                                FaithArcadeGameId.DAVID_SLING -> "🧑‍🌾"
                                FaithArcadeGameId.JONAH_OCEAN -> "🐳"
                                FaithArcadeGameId.GOOD_SHEPHERD -> "🧑‍🦯"
                                FaithArcadeGameId.BETHLEHEM_STAR -> "🐪"
                                FaithArcadeGameId.DANIEL_STARLIGHT -> "🙏"
                                FaithArcadeGameId.FRANCIS_GARDEN -> "🌿"
                                FaithArcadeGameId.ANGEL_HARP -> "👼"
                            }
                            drawEmojiCentered(playerEmoji, px, py + 11.dp.toPx(), 38.dp.toPx())
                        }
                    }

                    // Status Hint Ribbon
                    Surface(
                        color = Color(0x99000000),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = 8.dp)
                    ) {
                        Text(
                            text = statusBanner,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }

                    // Game Over Overlay
                    if (gameOver) {
                        Surface(
                            color = Color(0xDD0F172A),
                            shape = RoundedCornerShape(24.dp),
                            border = BorderStroke(2.dp, CandleGoldBright),
                            modifier = Modifier
                                .align(Alignment.Center)
                                .padding(24.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(22.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(game.emoji, style = MaterialTheme.typography.displaySmall)
                                Text(
                                    text = if (isEs) "¡Gran Aventura de Fe!" else "Great Faith Adventure!",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = CandleGoldBright
                                )
                                Text(
                                    text = if (isEs) "Puntaje: $score  •  Récord: $bestScore" else "Score: $score  •  Best: $bestScore",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Button(
                                        onClick = {
                                            score = 0; hearts = 3; combo = 0; gameOver = false; runKey++
                                        },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = CandleGoldBright,
                                            contentColor = MarianIndigo
                                        )
                                    ) {
                                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text(if (isEs) "Jugar Otra Vez" else "Play Again", fontWeight = FontWeight.Bold)
                                    }
                                    OutlinedButton(onClick = onDismiss) {
                                        Text(if (isEs) "Salir" else "Exit", color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }

                // Universal On-Screen Touchscreen D-Pad + ABXY Controller + Multi-Gamepad Pill
                if (showTouchPad) {
                    UniversalTouchGamepadOverlay(
                        controller = controller,
                        isEs = isEs,
                        aLabel = when (game) {
                            FaithArcadeGameId.DAVID_SLING -> "🪨"
                            FaithArcadeGameId.GOOD_SHEPHERD -> "⬆️"
                            FaithArcadeGameId.ANGEL_HARP -> "A"
                            else -> "A"
                        }
                    )
                }
            }
        }
    }

    if (isFullscreen) {
        Dialog(
            onDismissRequest = {
                onFinishScore(score)
                onDismiss()
            },
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                decorFitsSystemWindows = false
            )
        ) {
            stageBody()
        }
    } else {
        BackHandler {
            onFinishScore(score)
            onDismiss()
        }
        Dialog(
            onDismissRequest = {
                onFinishScore(score)
                onDismiss()
            },
            properties = DialogProperties(usePlatformDefaultWidth = true)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(540.dp)
                    .clip(RoundedCornerShape(24.dp))
            ) {
                stageBody()
            }
        }
    }
}

private fun DrawScope.drawArcadeBackground(game: FaithArcadeGameId, animTime: Float) {
    val colors = when (game) {
        FaithArcadeGameId.NOAH_ARK -> listOf(Color(0xFF38BDF8), Color(0xFF0284C7), Color(0xFF0369A1))
        FaithArcadeGameId.DAVID_SLING -> listOf(Color(0xFFFDE68A), Color(0xFFF59E0B), Color(0xFF65A30D))
        FaithArcadeGameId.JONAH_OCEAN -> listOf(Color(0xFF0E7490), Color(0xFF155E75), Color(0xFF083344))
        FaithArcadeGameId.GOOD_SHEPHERD -> listOf(Color(0xFF7DD3FC), Color(0xFFBAE6FD), Color(0xFF4ADE80))
        FaithArcadeGameId.BETHLEHEM_STAR -> listOf(Color(0xFF1E1B4B), Color(0xFF312E81), Color(0xFF92400E))
        FaithArcadeGameId.DANIEL_STARLIGHT -> listOf(Color(0xFF3B0764), Color(0xFF581C87), Color(0xFF1E1B4B))
        FaithArcadeGameId.ANGEL_HARP -> listOf(Color(0xFF1E293B), Color(0xFF4338CA), Color(0xFF701A75))
        FaithArcadeGameId.FRANCIS_GARDEN -> listOf(Color(0xFF86EFAC), Color(0xFF4ADE80), Color(0xFF15803D))
    }
    drawRect(brush = Brush.verticalGradient(colors))

    // Animated twinkling stars or gentle sunbeams
    for (i in 0..9) {
        val sx = ((i * 97f + animTime * 18f) % size.width)
        val sy = ((i * 61f) % (size.height * 0.45f))
        val pulse = (0.4f + 0.5f * abs(sin(animTime * 2f + i))).coerceIn(0.2f, 0.9f)
        drawCircle(
            color = Color.White.copy(alpha = pulse * 0.5f),
            radius = (3f + (i % 3) * 2f).dp.toPx(),
            center = Offset(sx, sy)
        )
    }

    // Ground/water horizon
    if (game == FaithArcadeGameId.GOOD_SHEPHERD) {
        drawRect(
            color = Color(0xFF16A34A),
            topLeft = Offset(0f, size.height * 0.84f),
            size = Size(size.width, size.height * 0.16f)
        )
    } else if (game == FaithArcadeGameId.NOAH_ARK) {
        val waveY = size.height * 0.86f
        for (i in 0..8) {
            val wx = (i / 8f) * size.width + cos(animTime * 2.5f + i) * 14f
            drawCircle(
                color = Color(0x55BAE6FD),
                radius = 28.dp.toPx(),
                center = Offset(wx, waveY)
            )
        }
    }
}

private fun DrawScope.drawEmojiCentered(
    text: String,
    cx: Float,
    cy: Float,
    textSizePx: Float,
    tint: Color? = null
) {
    val paint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
        textSize = textSizePx
        textAlign = android.graphics.Paint.Align.CENTER
        if (tint != null) {
            color = android.graphics.Color.argb(
                (tint.alpha * 255).toInt(),
                (tint.red * 255).toInt(),
                (tint.green * 255).toInt(),
                (tint.blue * 255).toInt()
            )
            isFakeBoldText = true
        }
    }
    drawContext.canvas.nativeCanvas.drawText(text, cx, cy, paint)
}
