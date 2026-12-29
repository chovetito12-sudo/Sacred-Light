package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.offline.KidsAnimatedMovie
import com.example.data.offline.V33EnrichmentPackLoader
import com.example.media.MidiInstrument
import com.example.media.MidiSynthPlayer
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

private val CartoonInk = Color(0xFF2D2A5E)
private val CartoonPink = Color(0xFFFF5E7E)
private val CartoonGold = Color(0xFFFFB703)
private val CartoonSky = Color(0xFF38BDF8)
private val CartoonMint = Color(0xFF10B981)
private val CartoonCream = Color(0xFFFFF9E6)

/**
 * Complete 100% Offline Kids & Family Cinema, Mini-Ebooks, Interactive Exercises,
 * and Crafts Hub — built with joyful colorful cartoon borders, real animated canvas movies
 * with narration & harp/chime music, interactive quizzes with instant star rewards,
 * and hands-on family projects!
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KidsMoviesEbooksCraftsHub(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String) -> Unit,
    onStopSpeak: () -> Unit,
    initialSubTab: Int = 0,
    compactMode: Boolean = false
) {
    val pack = remember { V33EnrichmentPackLoader.enrichmentPack }
    var subTab by remember(initialSubTab) { mutableIntStateOf(initialSubTab.coerceIn(0, 3)) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("kids_movies_ebooks_crafts_hub"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Playful Cartoony Header Banner
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = CartoonCream,
            border = BorderStroke(3.dp, CartoonInk),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xFFFFF3C4), Color(0xFFFFE4EC), Color(0xFFE0F5FF))
                        )
                    )
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = if (isEs) {
                        "🎬✨ Cine Infantil, Mini-Ebooks, Retos y Manualidades (100% Offline)"
                    } else {
                        "🎬✨ Kids Cinema, Illustrated Mini-Ebooks, Quizzes & Crafts (100% Offline)"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = CartoonInk
                )
                Text(
                    text = if (isEs) {
                        "${pack.kidsAnimatedMovies.size} Películas Animadas con Voz y Música • ${pack.kidsMiniEbooks.size} Mini-Ebooks • ${pack.kidsInteractiveExercises.size} Ejercicios Interactivos • ${pack.kidsCraftsAndExercises.size} Manualidades Familiares"
                    } else {
                        "${pack.kidsAnimatedMovies.size} Animated Story Movies with Voice & Music • ${pack.kidsMiniEbooks.size} Mini-Ebooks • ${pack.kidsInteractiveExercises.size} Interactive Challenges • ${pack.kidsCraftsAndExercises.size} Family Crafts"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF473F78)
                )
            }
        }

        // Sub-Tab Selector
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val tabs = listOf(
                0 to (if (isEs) "🎬 Películas (${pack.kidsAnimatedMovies.size})" else "🎬 Movies (${pack.kidsAnimatedMovies.size})"),
                1 to (if (isEs) "🧩 Ejercicios (${pack.kidsInteractiveExercises.size})" else "🧩 Quizzes (${pack.kidsInteractiveExercises.size})"),
                2 to (if (isEs) "📖 Mini-Ebooks (${pack.kidsMiniEbooks.size})" else "📖 Mini-Ebooks (${pack.kidsMiniEbooks.size})"),
                3 to (if (isEs) "🎨 Manualidades (${pack.kidsCraftsAndExercises.size})" else "🎨 Crafts (${pack.kidsCraftsAndExercises.size})")
            )
            tabs.forEach { (idx, label) ->
                FilterChip(
                    selected = subTab == idx,
                    onClick = { subTab = idx },
                    label = {
                        Text(
                            text = label,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    modifier = Modifier.testTag("kids_hub_subtab_$idx")
                )
            }
        }

        when (subTab) {
            0 -> KidsAnimatedMovieTheater(
                movies = if (compactMode) pack.kidsAnimatedMovies.take(6) else pack.kidsAnimatedMovies,
                isEs = isEs,
                speakingId = speakingId,
                onSpeak = onSpeak,
                onStopSpeak = onStopSpeak
            )
            1 -> KidsInteractiveExercisesBoard(
                isEs = isEs,
                onSpeak = onSpeak
            )
            2 -> KidsIllustratedMiniEbooksReader(
                isEs = isEs,
                speakingId = speakingId,
                onSpeak = onSpeak,
                onStopSpeak = onStopSpeak
            )
            3 -> KidsCraftsAndFamilyExercisesSection(
                isEs = isEs,
                onSpeak = onSpeak
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun KidsAnimatedMovieTheater(
    movies: List<KidsAnimatedMovie>,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String) -> Unit,
    onStopSpeak: () -> Unit
) {
    if (movies.isEmpty()) return
    var selectedMovieIndex by remember { mutableIntStateOf(0) }
    val movie = movies[selectedMovieIndex.coerceIn(0, movies.lastIndex)]
    var sceneIndex by remember(movie.id) { mutableIntStateOf(0) }
    var isPlaying by remember(movie.id) { mutableStateOf(false) }

    // Auto-advance scenes with narration & gentle harp chime while playing
    LaunchedEffect(movie.id, sceneIndex, isPlaying) {
        if (isPlaying && movie.scenes.isNotEmpty()) {
            val sc = movie.scenes[sceneIndex.coerceIn(0, movie.scenes.lastIndex)]
            val note = movie.chimeNotes.getOrElse(sceneIndex % movie.chimeNotes.size) { 64 }
            runCatching { MidiSynthPlayer.playNote(note, MidiInstrument.CELESTIAL_HARP, 360) }
            val narration = if (isEs) "${sc.titleEs}. ${sc.narrationEs}" else "${sc.titleEn}. ${sc.narrationEn}"
            onSpeak("kmov_${movie.id}_$sceneIndex", narration)
            delay(8500L)
            if (isPlaying) {
                if (sceneIndex < movie.scenes.lastIndex) {
                    sceneIndex += 1
                } else {
                    isPlaying = false
                }
            }
        }
    }

    val currentScene = movie.scenes.getOrNull(sceneIndex) ?: movie.scenes.firstOrNull()

    // Cartoon Cinema Screen Card
    Card(
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(3.dp, CartoonInk),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("kids_movie_theater_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${movie.emoji} ${if (isEs) movie.titleEs else movie.titleEn}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = CartoonInk
                    )
                    Text(
                        text = "${movie.verseRef} • ${movie.duration} • ${if (isEs) "Escena ${sceneIndex + 1}/${movie.scenes.size}" else "Scene ${sceneIndex + 1}/${movie.scenes.size}"}",
                        style = MaterialTheme.typography.labelMedium,
                        color = CartoonPink,
                        fontWeight = FontWeight.Bold
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = CartoonGold,
                    border = BorderStroke(2.dp, CartoonInk)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Movie,
                        contentDescription = null,
                        tint = CartoonInk,
                        modifier = Modifier.padding(8.dp).size(20.dp)
                    )
                }
            }

            // Animated Cartoon Canvas Stage
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(CartoonInk)
            ) {
                AnimatedCartoonBibleCanvas(
                    sceneKey = movie.sceneKey,
                    sceneIndex = sceneIndex,
                    isPlaying = isPlaying,
                    modifier = Modifier.fillMaxSize()
                )
                Surface(
                    color = CartoonInk.copy(alpha = 0.82f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                ) {
                    Text(
                        text = currentScene?.let { if (isEs) it.titleEs else it.titleEn }.orEmpty(),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFFFE066),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            if (movie.scenes.isNotEmpty()) {
                LinearProgressIndicator(
                    progress = { (sceneIndex + 1f) / movie.scenes.size.coerceAtLeast(1) },
                    color = CartoonPink,
                    trackColor = Color(0xFFFFE4EC),
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(99.dp))
                )
            }

            // Scene Subtitle & Narration Box
            currentScene?.let { sc ->
                Surface(
                    color = CartoonCream,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(2.dp, CartoonInk.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isEs) sc.narrationEs else sc.narrationEn,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = CartoonInk,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            // Playback Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { if (sceneIndex > 0) sceneIndex -= 1 },
                    enabled = sceneIndex > 0,
                    modifier = Modifier.testTag("kids_movie_prev_scene")
                ) {
                    Icon(Icons.Rounded.SkipPrevious, contentDescription = if (isEs) "Anterior" else "Previous Scene")
                }

                Button(
                    onClick = {
                        if (isPlaying) {
                            isPlaying = false
                            onStopSpeak()
                        } else {
                            if (sceneIndex >= movie.scenes.lastIndex) sceneIndex = 0
                            isPlaying = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isPlaying) CartoonInk else CartoonPink,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.weight(1f).testTag("kids_movie_play_toggle")
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = null
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (isPlaying) {
                            if (isEs) "Pausar Película" else "Pause Movie"
                        } else {
                            if (isEs) "▶ Ver Película con Voz" else "▶ Play Animated Movie"
                        },
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                IconButton(
                    onClick = { if (sceneIndex < movie.scenes.lastIndex) sceneIndex += 1 },
                    enabled = sceneIndex < movie.scenes.lastIndex,
                    modifier = Modifier.testTag("kids_movie_next_scene")
                ) {
                    Icon(Icons.Rounded.SkipNext, contentDescription = if (isEs) "Siguiente" else "Next Scene")
                }
            }

            // Memory Lesson Pill
            Surface(
                color = Color(0xFFD1FAE5),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.5.dp, CartoonMint),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "💛 ${if (isEs) movie.lessonEs else movie.lessonEn}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF064E3B),
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }

    // Movie Picker Grid
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        movies.forEachIndexed { idx, item ->
            val selected = idx == selectedMovieIndex
            FilterChip(
                selected = selected,
                onClick = {
                    isPlaying = false
                    onStopSpeak()
                    selectedMovieIndex = idx
                    sceneIndex = 0
                },
                label = {
                    Text(
                        text = "${item.emoji} ${if (isEs) item.titleEs else item.titleEn}",
                        fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold
                    )
                },
                modifier = Modifier.testTag("kids_movie_pick_${item.id}")
            )
        }
    }
}

@Composable
private fun AnimatedCartoonBibleCanvas(
    sceneKey: String,
    sceneIndex: Int,
    isPlaying: Boolean,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "kids_movie_anim")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 6.283185f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = if (isPlaying) 3200 else 6400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "movie_phase"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val bob = sin(phase) * (h * 0.045f)
        val sway = cos(phase) * (w * 0.035f)

        // Sky gradient tailored per movie & scene
        val skyColors = when (sceneKey) {
            "bethlehem_star", "daniel_lions" -> listOf(Color(0xFF1E1B4B), Color(0xFF312E81), Color(0xFF4338CA))
            "easter_garden", "guadalupe_roses" -> listOf(Color(0xFFFFB5A7), Color(0xFFFFD6A5), Color(0xFFCAFFBF))
            "noah_ark_rainbow", "jonah_whale", "calm_storm" -> listOf(Color(0xFF38BDF8), Color(0xFF7DD3FC), Color(0xFFE0F2FE))
            else -> listOf(Color(0xFF60A5FA), Color(0xFFBAE6FD), Color(0xFFFEF9C3))
        }
        drawRect(brush = Brush.verticalGradient(skyColors))

        // Twinkling cartoon stars / sunbeams
        val sunCenter = Offset(w * 0.80f + sway * 0.4f, h * 0.24f + bob * 0.35f)
        drawCircle(
            color = Color(0xFFFFE066).copy(alpha = 0.38f),
            radius = h * (0.20f + 0.02f * sin(phase)),
            center = sunCenter
        )
        drawCircle(color = Color(0xFFFFB703), radius = h * 0.13f, center = sunCenter)
        for (i in 0 until 8) {
            val ang = phase * 0.4f + i * (Math.PI.toFloat() / 4f)
            val r1 = h * 0.16f
            val r2 = h * 0.23f
            drawLine(
                color = Color(0xFFFFE066),
                start = Offset(sunCenter.x + cos(ang) * r1, sunCenter.y + sin(ang) * r1),
                end = Offset(sunCenter.x + cos(ang) * r2, sunCenter.y + sin(ang) * r2),
                strokeWidth = 4f
            )
        }

        // Rainbow arc for Noah / Creation / Easter scenes
        if (sceneKey in listOf("noah_ark_rainbow", "creation_sky", "easter_garden") || sceneIndex == 4) {
            val rainbowColors = listOf(
                Color(0xFFFF5E7E),
                Color(0xFFFF9F1C),
                Color(0xFFFFE066),
                Color(0xFF34D399),
                Color(0xFF38BDF8),
                Color(0xFF818CF8)
            )
            rainbowColors.forEachIndexed { i, rc ->
                val inset = i * 9f
                drawArc(
                    color = rc.copy(alpha = 0.85f),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(w * 0.10f + inset, h * 0.18f + inset),
                    size = Size(w * 0.80f - inset * 2f, h * 1.10f - inset * 2f),
                    style = Stroke(width = 8f)
                )
            }
        }

        // Fluffy cartoon clouds
        listOf(0.18f, 0.52f).forEachIndexed { idx, cx ->
            val cloudX = (w * cx + sway * (if (idx == 0) 1f else -0.8f))
            val cloudY = h * (0.20f + idx * 0.08f)
            drawCircle(Color.White.copy(alpha = 0.92f), radius = h * 0.09f, center = Offset(cloudX, cloudY))
            drawCircle(Color.White.copy(alpha = 0.92f), radius = h * 0.11f, center = Offset(cloudX + h * 0.09f, cloudY - h * 0.02f))
            drawCircle(Color.White.copy(alpha = 0.92f), radius = h * 0.08f, center = Offset(cloudX + h * 0.18f, cloudY + h * 0.01f))
        }

        // Ground or Rolling Waves
        val isWater = sceneKey in listOf("noah_ark_rainbow", "jonah_whale", "calm_storm")
        if (isWater) {
            drawRect(
                brush = Brush.verticalGradient(listOf(Color(0xFF0284C7), Color(0xFF0369A1))),
                topLeft = Offset(0f, h * 0.64f),
                size = Size(w, h * 0.36f)
            )
            // Cartoon Boat / Ark bobbing on waves
            val boatX = w * 0.34f + sway * 0.6f
            val boatY = h * 0.46f + bob
            val hullPath = Path().apply {
                moveTo(boatX, boatY + h * 0.14f)
                lineTo(boatX + w * 0.32f, boatY + h * 0.14f)
                lineTo(boatX + w * 0.27f, boatY + h * 0.26f)
                lineTo(boatX + w * 0.05f, boatY + h * 0.26f)
                close()
            }
            drawPath(hullPath, color = Color(0xFFB45309))
            drawPath(hullPath, color = CartoonInk, style = Stroke(width = 4f))
            drawRoundRect(
                color = Color(0xFFFDE68A),
                topLeft = Offset(boatX + w * 0.07f, boatY),
                size = Size(w * 0.18f, h * 0.14f),
                cornerRadius = CornerRadius(12f, 12f)
            )
            drawRoundRect(
                color = CartoonInk,
                topLeft = Offset(boatX + w * 0.07f, boatY),
                size = Size(w * 0.18f, h * 0.14f),
                cornerRadius = CornerRadius(12f, 12f),
                style = Stroke(width = 4f)
            )
        } else {
            // Rolling sunlit green storybook hills
            drawOval(
                color = Color(0xFF34D399),
                topLeft = Offset(-w * 0.15f, h * 0.60f),
                size = Size(w * 0.85f, h * 0.70f)
            )
            drawOval(
                color = Color(0xFF10B981),
                topLeft = Offset(w * 0.30f, h * 0.56f),
                size = Size(w * 0.85f, h * 0.75f)
            )
            // Happy cartoon character emblem (smiling sheep/angel/flower) bobbing in center
            val charX = w * 0.48f
            val charY = h * 0.60f + bob * 0.7f
            drawCircle(color = Color.White, radius = h * 0.14f, center = Offset(charX, charY))
            drawCircle(color = CartoonInk, radius = h * 0.14f, center = Offset(charX, charY), style = Stroke(width = 4f))
            // Halo / Golden Crown
            drawOval(
                color = Color(0xFFFFE066),
                topLeft = Offset(charX - h * 0.11f, charY - h * 0.22f),
                size = Size(h * 0.22f, h * 0.06f),
                style = Stroke(width = 4.5f)
            )
            // Cute smiling eyes & blush
            drawCircle(CartoonInk, radius = 4.5f, center = Offset(charX - h * 0.045f, charY - h * 0.02f))
            drawCircle(CartoonInk, radius = 4.5f, center = Offset(charX + h * 0.045f, charY - h * 0.02f))
            drawArc(
                color = CartoonPink,
                startAngle = 15f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(charX - h * 0.055f, charY - h * 0.01f),
                size = Size(h * 0.11f, h * 0.08f),
                style = Stroke(width = 4.5f)
            )
            // Blooming roses / flowers around meadow
            listOf(0.16f, 0.28f, 0.72f, 0.84f).forEachIndexed { idx, fx ->
                val fColor = if (idx % 2 == 0) CartoonPink else CartoonGold
                drawCircle(fColor, radius = 10f, center = Offset(w * fx, h * 0.80f + sin(phase + idx) * 4f))
                drawCircle(Color.White, radius = 4f, center = Offset(w * fx, h * 0.80f + sin(phase + idx) * 4f))
            }
        }
    }
}

@Composable
private fun KidsInteractiveExercisesBoard(
    isEs: Boolean,
    onSpeak: (id: String, text: String) -> Unit
) {
    val exercises = remember { V33EnrichmentPackLoader.enrichmentPack.kidsInteractiveExercises }
    val selectedAnswers = remember { mutableStateMapOf<String, Int>() }
    val correctCount = exercises.count { ex -> selectedAnswers[ex.id] == ex.answerIndex }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFFFFF0B8),
        border = BorderStroke(2.5.dp, CartoonInk),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = Color(0xFFD97706))
                Text(
                    text = if (isEs) {
                        "⭐ Estrellas Ganadas: $correctCount / ${exercises.size}"
                    } else {
                        "⭐ Gold Stars Earned: $correctCount / ${exercises.size}"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = CartoonInk
                )
            }
            if (selectedAnswers.isNotEmpty()) {
                OutlinedButton(
                    onClick = { selectedAnswers.clear() },
                    modifier = Modifier.testTag("kids_exercises_reset_btn")
                ) {
                    Text(if (isEs) "Reiniciar" else "Play Again", fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    exercises.forEachIndexed { idx, ex ->
        val chosen = selectedAnswers[ex.id]
        val isCorrect = chosen == ex.answerIndex
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.5.dp, if (chosen != null && isCorrect) CartoonMint else CartoonInk),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("kids_exercise_card_${ex.id}")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "#${idx + 1} • ${if (isEs) ex.promptEs else ex.promptEn}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = CartoonInk,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = {
                            onSpeak("kex_${ex.id}", if (isEs) ex.promptEs else ex.promptEn)
                        }
                    ) {
                        Icon(
                            Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isEs) "Escuchar" else "Read Aloud",
                            tint = CartoonPink
                        )
                    }
                }

                val opts = if (isEs) ex.optionsEs else ex.optionsEn
                opts.forEachIndexed { optIdx, label ->
                    val picked = chosen == optIdx
                    val btnColor = when {
                        picked && optIdx == ex.answerIndex -> CartoonMint
                        picked && optIdx != ex.answerIndex -> CartoonPink
                        else -> Color(0xFFE0F5FF)
                    }
                    val txtColor = if (picked) Color.White else CartoonInk
                    Button(
                        onClick = {
                            selectedAnswers[ex.id] = optIdx
                            val note = if (optIdx == ex.answerIndex) 72 else 58
                            runCatching { MidiSynthPlayer.playNote(note, MidiInstrument.CELESTIAL_HARP, 220) }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = btnColor, contentColor = txtColor),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("kids_exercise_${ex.id}_opt_$optIdx")
                    ) {
                        Text(label, fontWeight = FontWeight.Bold)
                    }
                }

                if (chosen != null) {
                    Surface(
                        color = if (isCorrect) Color(0xFFD1FAE5) else Color(0xFFFFE4EC),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isCorrect) {
                                "🌟 ${if (isEs) ex.explainEs else ex.explainEn}"
                            } else {
                                if (isEs) "💡 ¡Casi! Intenta otra opción con alegría." else "💡 Almost! Try another cheerful answer!"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = CartoonInk,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun KidsIllustratedMiniEbooksReader(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String) -> Unit,
    onStopSpeak: () -> Unit
) {
    val ebooks = remember { V33EnrichmentPackLoader.enrichmentPack.kidsMiniEbooks }
    var openBookId by remember { mutableStateOf<String?>(ebooks.firstOrNull()?.id) }

    ebooks.forEach { book ->
        val expanded = openBookId == book.id
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.5.dp, CartoonInk),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("kids_mini_ebook_${book.id}")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${book.emoji} ${if (isEs) book.titleEs else book.titleEn}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = CartoonInk
                        )
                        Text(
                            text = "${book.ageRange} • ${book.verseRef} • ${book.chapters.size} ${if (isEs) "Capítulos" else "Chapters"}",
                            style = MaterialTheme.typography.labelMedium,
                            color = CartoonPink,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    FilledTonalButton(
                        onClick = { openBookId = if (expanded) null else book.id },
                        modifier = Modifier.testTag("kids_mini_ebook_toggle_${book.id}")
                    ) {
                        Icon(Icons.Rounded.AutoStories, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (expanded) (if (isEs) "Cerrar" else "Close") else (if (isEs) "Leer" else "Read"))
                    }
                }

                if (expanded) {
                    val fullNarration = book.chapters.joinToString(". ") { ch ->
                        if (isEs) "${ch.headingEs}. ${ch.bodyEs}" else "${ch.headingEn}. ${ch.bodyEn}"
                    }
                    val audioId = "kebook_${book.id}"
                    val isSpeaking = speakingId == audioId
                    Button(
                        onClick = {
                            if (isSpeaking) onStopSpeak() else onSpeak(audioId, fullNarration)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = CartoonSky, contentColor = Color.White),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (isSpeaking) {
                                if (isEs) "Detener Lectura" else "Stop Read-Aloud"
                            } else {
                                if (isEs) "🔊 Leer Ebook Completo en Voz Alta" else "🔊 Read Entire Mini-Ebook Aloud"
                            },
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    book.chapters.forEach { ch ->
                        Surface(
                            color = CartoonCream,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.5.dp, CartoonGold),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (isEs) ch.headingEs else ch.headingEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = CartoonInk
                                )
                                Text(
                                    text = if (isEs) ch.bodyEs else ch.bodyEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = CartoonInk
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KidsCraftsAndFamilyExercisesSection(
    isEs: Boolean,
    onSpeak: (id: String, text: String) -> Unit
) {
    val crafts = remember { V33EnrichmentPackLoader.enrichmentPack.kidsCraftsAndExercises }
    val completedCrafts = remember { mutableStateMapOf<String, Boolean>() }

    crafts.forEach { craft ->
        val done = completedCrafts[craft.id] == true
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = if (done) Color(0xFFECFDF5) else Color.White),
            border = BorderStroke(2.5.dp, if (done) CartoonMint else CartoonInk),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("kids_craft_card_${craft.id}")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${craft.emoji} ${if (isEs) craft.titleEs else craft.titleEn}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = CartoonInk
                        )
                        Text(
                            text = "⏱ ${craft.time} • 📖 ${craft.scriptureRef}",
                            style = MaterialTheme.typography.labelMedium,
                            color = CartoonPink,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    IconButton(
                        onClick = {
                            val steps = (if (isEs) craft.stepsEs else craft.stepsEn).joinToString(". ")
                            onSpeak("craft_${craft.id}", "${if (isEs) craft.titleEs else craft.titleEn}. $steps")
                        }
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = if (isEs) "Escuchar" else "Listen", tint = CartoonSky)
                    }
                }
                Text(
                    text = "${if (isEs) "Materiales: " else "Supplies: "}${if (isEs) craft.materialsEs else craft.materialsEn}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF473F78)
                )
                (if (isEs) craft.stepsEs else craft.stepsEn).forEachIndexed { idx, step ->
                    Text(
                        text = "${idx + 1}. $step",
                        style = MaterialTheme.typography.bodyMedium,
                        color = CartoonInk
                    )
                }
                Button(
                    onClick = { completedCrafts[craft.id] = !done },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (done) CartoonMint else CartoonGold,
                        contentColor = if (done) Color.White else CartoonInk
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(if (done) Icons.Rounded.CheckCircle else Icons.Rounded.Star, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (done) {
                            if (isEs) "¡Completado en Familia! ⭐" else "Family Craft Complete! ⭐"
                        } else {
                            if (isEs) "Marcar Manualidad Completada" else "Mark Activity Complete"
                        },
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}
