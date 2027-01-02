package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.model.UnifiedCompanionAndLiaisonCatalog
import com.example.data.model.UnifiedCompanionPersona
import com.example.data.repository.FloatingGuideAndParentalState
import com.example.media.VoiceProfile
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.random.Random

private data class FairyDustSparkle(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    var radius: Float,
    var age: Float,
    var maxAge: Float,
    var color: Color,
    var isStar: Boolean,
    var phase: Float
)

private data class SectionGuideTour(
    val titleEn: String,
    val titleEs: String,
    val stepsEn: List<String>,
    val stepsEs: List<String>
)

private fun tourForSection(sectionKey: String): SectionGuideTour = when (sectionKey) {
    "today" -> SectionGuideTour(
        titleEn = "Today's Sanctuary Tour",
        titleEs = "Recorrido del Santuario de Hoy",
        stepsEn = listOf(
            "1. Read or listen to today's Prayer, Devotional, Daily Gospel & Reflection with matched sacred artwork.",
            "2. Tap A-/A+ inside any card for Large-Font Reader mode or Save to your Cozy Library Journal.",
            "3. Use the Quick-Launch cards below to jump straight into Rosary, Bible, Kids Garden, or Music!"
        ),
        stepsEs = listOf(
            "1. Lee o escucha la Oración, Devocional, Evangelio del Día y Reflexión con arte sacro armonizado.",
            "2. Toca A-/A+ para Lectura Grande o guarda tu reflexión en el Diario de Biblioteca.",
            "3. Usa las tarjetas de Acceso Rápido para ir al Rosario, Biblia, Jardín Infantil o Música."
        )
    )
    "converse" -> SectionGuideTour(
        titleEn = "Converse AI Studio Tour",
        titleEs = "Recorrido del Estudio de Conversación IA",
        stepsEn = listOf(
            "1. Pick any of our 54+ Saints, Angels, Biblical Heroes, Floating Guides, or Kids Friends—100% offline!",
            "2. Tap a quick conversation starter or hold the microphone to speak hands-free in English or Spanish.",
            "3. Tap Save to Journal on any reply to treasure encouraging Scripture and prayers forever."
        ),
        stepsEs = listOf(
            "1. Elige entre más de 54 Santos, Ángeles, Héroes Bíblicos, Guías o Amigos Infantiles—¡100% sin internet!",
            "2. Toca una pregunta rápida o usa el micrófono para conversar manos libres en español o inglés.",
            "3. Guarda cualquier respuesta en tu Diario para atesorar sus versículos y oraciones."
        )
    )
    "treasury" -> SectionGuideTour(
        titleEn = "29-Tab Sacred Treasury Tour",
        titleEs = "Recorrido del Tesoro Sagrado (29 Pestañas)",
        stepsEn = listOf(
            "1. Scroll the top tabs to explore Offline Bibles, Original-Language Prayers, 2,564+ Museum Artworks & 36 Amulets.",
            "2. Visit Sacred Music for Live Radio, 52 Real Choirs, Playable Instruments, and the 64-Step MIDI Sequencer.",
            "3. Explore the 115+ Faith Video Games Archive with St. Carlo Acutis (automatically hidden in Kids Mode!)."
        ),
        stepsEs = listOf(
            "1. Desliza las pestañas para explorar Biblias Offline, Oraciones en Idioma Original, Museo (2,564+) y 36 Amuletos.",
            "2. Visita Música Sagrada para Radio en Vivo, 52 Coros, Instrumentos y el Secuenciador MIDI de 64 pasos.",
            "3. Explora el Archivo de 115+ Videojuegos de Fe con San Carlo Acutis (¡oculto en Modo Infantil!)."
        )
    )
    "kids" -> SectionGuideTour(
        titleEn = "Kids Garden Adventure Tour!",
        titleEs = "¡Recorrido del Jardín Infantil!",
        stepsEn = listOf(
            "1. Tap any of our 9 Kids Friends (Infant Jesus, Leo, Maya, Rosita, Priscilly Lilly & more) to hear their cheerful voice!",
            "2. Open Games to ride the 4-track Roller Coaster, race Go-Karts, play 8 Faith Arcade Games & 20 Mini-Games!",
            "3. Open Art Studio to color 50 sacred pages OR make cartoons in the new Frame-by-Frame Animation Studio!"
        ),
        stepsEs = listOf(
            "1. ¡Toca a cualquiera de los 9 Amigos (Divino Niño, Leo, Maya, Rosita, Priscilly Lilly y más) para oír su voz!",
            "2. Abre Juegos para la Montaña Rusa de 4 pistas, Carreras Go-Kart, 8 Arcade de Fe y 20 Mini-Juegos.",
            "3. ¡Abre Estudio de Arte para colorear 50 páginas o crear dibujos animados cuadro por cuadro!"
        )
    )
    "journal" -> SectionGuideTour(
        titleEn = "Cozy Library Journal Tour",
        titleEs = "Recorrido del Diario de Biblioteca",
        stepsEn = listOf(
            "1. Record gratitude notes, saved Scripture reflections, and AI companion replies completely offline.",
            "2. Filter entries by category, search keywords, or listen with gentle read-aloud narration.",
            "3. Sign in with Google optionally to sync your private journal safely across devices."
        ),
        stepsEs = listOf(
            "1. Guarda notas de gratitud, reflexiones bíblicas y respuestas de tus compañeros IA sin internet.",
            "2. Filtra por categoría, busca palabras clave o escucha tus entradas en voz alta.",
            "3. Inicia sesión con Google opcionalmente para sincronizar tu diario privado en la nube."
        )
    )
    else -> SectionGuideTour(
        titleEn = "Studio Settings & Parental Controls Tour",
        titleEs = "Recorrido de Ajustes y Control Parental",
        stepsEn = listOf(
            "1. Switch between 6 Sanctuary Themes, English/Español, Faith Scope, and your Floating Angel/Cherub Guide.",
            "2. Protect children with a 4-digit Parental PIN, daily screen-time limits, bedtime quiet hours & Kids-Only Mode.",
            "3. Check the Offline Vault Status panel anytime to see all bundled offline Bibles, portraits & audio."
        ),
        stepsEs = listOf(
            "1. Cambia entre 6 Temas, Español/Inglés, Tradición de Fe y tu Ángel o Querubín Guía Flotante.",
            "2. Protege a los niños con PIN Parental de 4 dígitos, límite diario, horario nocturno y Modo Infantil.",
            "3. Revisa el Estado de la Bóveda Offline para ver todas tus Biblias, retratos y audios guardados."
        )
    )
}

/**
 * Active Floating Interactive Tutorial Guide overlay across EVERY Sacred Light screen:
 * - Main Sanctuary: Mary (radiant wings) or Sarah (gold-rimmed glasses)
 * - Kids Mode / Kids Garden: Charlie (curly-haired cherub) or Mike (blond cherub)
 * Draggable across safe screen margins, pinnable, hideable, with 1-tap spoken section tour & chat handoff.
 */
@Composable
fun FloatingInteractiveGuideOverlay(
    guideState: FloatingGuideAndParentalState,
    isKidsContext: Boolean,
    activeSectionKey: String,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onSwitchGuide: (String) -> Unit,
    onTogglePinned: (Boolean) -> Unit,
    onHideGuide: () -> Unit,
    onChatWithGuide: (UnifiedCompanionPersona) -> Unit,
    modifier: Modifier = Modifier
) {
    if (!guideState.floatingGuideEnabled) return

    val activeGuide = remember(guideState.selectedMainGuideId, guideState.selectedKidsCherubId, isKidsContext) {
        if (isKidsContext) {
            UnifiedCompanionAndLiaisonCatalog.floatingKidsCherubs
                .firstOrNull { it.id == guideState.selectedKidsCherubId }
                ?: UnifiedCompanionAndLiaisonCatalog.floatingKidsCherubs.first()
        } else {
            UnifiedCompanionAndLiaisonCatalog.floatingMainGuides
                .firstOrNull { it.id == guideState.selectedMainGuideId }
                ?: UnifiedCompanionAndLiaisonCatalog.floatingMainGuides.first()
        }
    }
    val alternateGuide = remember(activeGuide, isKidsContext) {
        val pool = if (isKidsContext) UnifiedCompanionAndLiaisonCatalog.floatingKidsCherubs
        else UnifiedCompanionAndLiaisonCatalog.floatingMainGuides
        pool.firstOrNull { it.id != activeGuide.id } ?: activeGuide
    }

    var expanded by remember { mutableStateOf(false) }
    var dragOffsetX by remember(guideState.floatingGuidePinned) { mutableFloatStateOf(0f) }
    var dragOffsetY by remember(guideState.floatingGuidePinned) { mutableFloatStateOf(0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "floating_guide_bob")
    val bobDp by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bob_y"
    )
    val driftXDp by infiniteTransition.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2700, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "drift_x"
    )

    val accent = Color(activeGuide.accentHex)
    val sparklePalette = remember(isKidsContext, activeGuide.id) {
        if (isKidsContext) {
            listOf(
                Color(0xFFFFD54F), // Starlight gold
                Color(0xFFFF80AB), // Joyful pink
                Color(0xFF80D8FF), // Sky blue
                Color(0xFFB9F6CA), // Mint sparkle
                Color(0xFFFFFFFF), // Pure light
                Color(0xFFEA80FC)  // Lavender fairy dust
            )
        } else {
            listOf(
                Color(0xFFFFE082), // Celestial gold
                Color(0xFFFFF8E1), // Warm ivory starlight
                Color(0xFFFFD54F), // Radiant gold
                accent.copy(alpha = 0.95f),
                Color(0xFFB3E5FC), // Soft heaven blue
                Color(0xFFFFFFFF)  // Pure sparkle
            )
        }
    }

    val particles = remember { mutableListOf<FairyDustSparkle>() }
    var sparkleFrameTick by remember { mutableIntStateOf(0) }
    var currentGuideCenterX by remember { mutableFloatStateOf(0f) }
    var currentGuideCenterY by remember { mutableFloatStateOf(0f) }

    fun emitFairyDust(cx: Float, cy: Float, count: Int, burstSpeed: Float) {
        if (cx <= 0f && cy <= 0f) return
        repeat(count) {
            if (particles.size >= 56) {
                particles.removeAt(0)
            }
            val angle = Random.nextFloat() * (2f * PI.toFloat())
            val speed = (0.35f + Random.nextFloat() * 0.65f) * burstSpeed
            particles.add(
                FairyDustSparkle(
                    x = cx + (Random.nextFloat() - 0.5f) * 28f,
                    y = cy + (Random.nextFloat() - 0.5f) * 28f,
                    vx = cos(angle) * speed,
                    vy = sin(angle) * speed + 18f, // gentle dreamy downward float
                    radius = 2.6f + Random.nextFloat() * 4.4f,
                    age = 0f,
                    maxAge = 0.65f + Random.nextFloat() * 0.75f,
                    color = sparklePalette[Random.nextInt(sparklePalette.size)],
                    isStar = Random.nextFloat() < 0.62f,
                    phase = Random.nextFloat() * 6.28f
                )
            )
        }
    }

    LaunchedEffect(guideState.floatingGuideEnabled, guideState.floatingGuidePinned, activeGuide.id) {
        var lastNanos = 0L
        var ambientAccum = 0f
        while (true) {
            withFrameNanos { frameNanos ->
                val dt = if (lastNanos == 0L) 0.016f else ((frameNanos - lastNanos) / 1_000_000_000f).coerceIn(0.004f, 0.05f)
                lastNanos = frameNanos

                // Ambient fairy-dust trail while hovering/floating
                ambientAccum += dt
                val spawnInterval = if (guideState.floatingGuidePinned) 0.24f else 0.11f
                if (ambientAccum >= spawnInterval) {
                    ambientAccum = 0f
                    emitFairyDust(currentGuideCenterX, currentGuideCenterY, if (guideState.floatingGuidePinned) 1 else 2, 26f)
                }

                val iter = particles.iterator()
                while (iter.hasNext()) {
                    val p = iter.next()
                    p.age += dt
                    if (p.age >= p.maxAge) {
                        iter.remove()
                    } else {
                        p.x += p.vx * dt
                        p.y += p.vy * dt
                        p.vx *= 0.96f
                        p.vy *= 0.97f
                    }
                }
                sparkleFrameTick++
            }
        }
    }

    val preview = if (LocalInspectionMode.current) painterResource(activeGuide.portraitRes) else null
    val tour = remember(activeSectionKey) { tourForSection(activeSectionKey) }
    val density = LocalDensity.current

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .padding(end = 12.dp, bottom = 14.dp, start = 12.dp, top = 12.dp)
    ) {
        val maxDragX = with(density) { (maxWidth - 76.dp).toPx().coerceAtLeast(0f) }
        val maxDragY = with(density) { (maxHeight - 100.dp).toPx().coerceAtLeast(0f) }
        val containerWidthPx = with(density) { maxWidth.toPx() }
        val containerHeightPx = with(density) { maxHeight.toPx() }
        val bubbleHalfPx = with(density) { 31.dp.toPx() }
        val floatXPx = if (guideState.floatingGuidePinned) 0f else with(density) { driftXDp.dp.toPx() }
        val floatYPx = if (guideState.floatingGuidePinned) 0f else with(density) { bobDp.dp.toPx() }

        currentGuideCenterX = (containerWidthPx - bubbleHalfPx) + dragOffsetX + floatXPx
        currentGuideCenterY = (containerHeightPx - bubbleHalfPx) + dragOffsetY + floatYPx

        // 60fps Non-Intercepting Fairy Dust & Starlight Sparkle Trail Canvas
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .testTag("floating_guide_sparkle_trail_canvas")
        ) {
            // Read frame tick so Compose redraws smoothly each animation frame
            val tick = sparkleFrameTick
            if (tick >= 0) {
                particles.forEach { p ->
                    val progress = (p.age / p.maxAge).coerceIn(0f, 1f)
                    val twinkle = 0.65f + 0.35f * sin(p.age * 11f + p.phase)
                    val alpha = ((1f - progress) * twinkle).coerceIn(0f, 1f)
                    val r = p.radius * (1f - progress * 0.35f)
                    val center = Offset(p.x, p.y)

                    // Soft glowing fairy-dust halo
                    drawCircle(
                        color = p.color.copy(alpha = alpha * 0.28f),
                        radius = r * 2.4f,
                        center = center
                    )

                    if (p.isStar) {
                        val arm = r * 1.95f
                        val diag = r * 0.95f
                        drawLine(
                            color = p.color.copy(alpha = alpha),
                            start = Offset(center.x - arm, center.y),
                            end = Offset(center.x + arm, center.y),
                            strokeWidth = 2.2f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = p.color.copy(alpha = alpha),
                            start = Offset(center.x, center.y - arm),
                            end = Offset(center.x, center.y + arm),
                            strokeWidth = 2.2f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = Color.White.copy(alpha = alpha * 0.85f),
                            start = Offset(center.x - diag, center.y - diag),
                            end = Offset(center.x + diag, center.y + diag),
                            strokeWidth = 1.4f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = Color.White.copy(alpha = alpha * 0.85f),
                            start = Offset(center.x + diag, center.y - diag),
                            end = Offset(center.x - diag, center.y + diag),
                            strokeWidth = 1.4f,
                            cap = StrokeCap.Round
                        )
                    } else {
                        drawCircle(
                            color = p.color.copy(alpha = alpha),
                            radius = r,
                            center = center
                        )
                    }
                }
            }
        }

        // Expanded interactive bilingual tutorial popover card
        AnimatedVisibility(
            visible = expanded,
            enter = fadeIn() + scaleIn(initialScale = 0.92f),
            exit = fadeOut() + scaleOut(targetScale = 0.92f),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 74.dp)
        ) {
            val tourSpeakId = "floating_tour_${activeGuide.id}_$activeSectionKey"
            val isSpeakingTour = speakingId == tourSpeakId
            val tourSpokenText = remember(activeGuide.id, activeSectionKey, isEs) {
                val greet = if (isEs) activeGuide.greetingEs else activeGuide.greetingEn
                val steps = (if (isEs) tour.stepsEs else tour.stepsEn).joinToString(" ")
                "$greet $steps"
            }

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(2.dp, accent.copy(alpha = 0.65f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .testTag("floating_guide_popover")
            ) {
                Column(
                    modifier = Modifier
                        .background(
                            Brush.verticalGradient(
                                listOf(accent.copy(alpha = 0.14f), MaterialTheme.colorScheme.surface)
                            )
                        )
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(CircleShape)
                                .border(2.5.dp, accent, CircleShape)
                        ) {
                            AsyncImage(
                                model = activeGuide.portraitRes,
                                contentDescription = if (isEs) activeGuide.nameEs else activeGuide.nameEn,
                                placeholder = preview,
                                error = preview,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${activeGuide.emoji} ${if (isEs) activeGuide.nameEs else activeGuide.nameEn}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (isEs) tour.titleEs else tour.titleEn,
                                style = MaterialTheme.typography.labelMedium,
                                color = accent
                            )
                        }
                        IconButton(
                            onClick = { expanded = false },
                            modifier = Modifier.testTag("floating_guide_close_popover")
                        ) {
                            Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Cerrar" else "Close")
                        }
                    }

                    Text(
                        text = if (isEs) activeGuide.greetingEs else activeGuide.greetingEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            (if (isEs) tour.stepsEs else tour.stepsEn).forEach { step ->
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                onSpeak(tourSpeakId, tourSpokenText, activeGuide.toVoiceProfile(isEs))
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("floating_guide_listen_btn")
                        ) {
                            Icon(
                                imageVector = if (isSpeakingTour) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = if (isSpeakingTour) (if (isEs) "Parar" else "Stop") else (if (isEs) "Escuchar" else "Tour"),
                                maxLines = 1
                            )
                        }
                        OutlinedButton(
                            onClick = {
                                expanded = false
                                onChatWithGuide(activeGuide)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("floating_guide_chat_btn")
                        ) {
                            Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isEs) "Conversar" else "Chat", maxLines = 1)
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { onSwitchGuide(alternateGuide.id) },
                            modifier = Modifier.testTag("floating_guide_switch_btn")
                        ) {
                            Icon(Icons.Rounded.SwapHoriz, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = (if (isEs) alternateGuide.nameEs else alternateGuide.nameEn).substringBefore(" •"),
                                maxLines = 1
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                            IconButton(
                                onClick = {
                                    onTogglePinned(!guideState.floatingGuidePinned)
                                    dragOffsetX = 0f
                                    dragOffsetY = 0f
                                },
                                modifier = Modifier.testTag("floating_guide_pin_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PushPin,
                                    contentDescription = if (guideState.floatingGuidePinned) "Unpin" else "Pin",
                                    tint = if (guideState.floatingGuidePinned) accent else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            IconButton(
                                onClick = {
                                    expanded = false
                                    onHideGuide()
                                },
                                modifier = Modifier.testTag("floating_guide_hide_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.VisibilityOff,
                                    contentDescription = if (isEs) "Ocultar guía" else "Hide guide"
                                )
                            }
                        }
                    }
                }
            }
        }

        // Floating / Pinned interactive portrait avatar bubble with fairy-dust drag emitter
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset {
                    IntOffset(
                        x = (dragOffsetX + floatXPx).roundToInt(),
                        y = (dragOffsetY + floatYPx).roundToInt()
                    )
                }
                .pointerInput(guideState.floatingGuidePinned, maxDragX, maxDragY) {
                    if (!guideState.floatingGuidePinned) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            dragOffsetX = (dragOffsetX + dragAmount.x).coerceIn(-maxDragX, 0f)
                            dragOffsetY = (dragOffsetY + dragAmount.y).coerceIn(-maxDragY, 0f)
                            val trailX = (containerWidthPx - bubbleHalfPx) + dragOffsetX + floatXPx
                            val trailY = (containerHeightPx - bubbleHalfPx) + dragOffsetY + floatYPx
                            emitFairyDust(trailX, trailY, count = 3, burstSpeed = 48f)
                        }
                    }
                }
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(3.dp, accent),
                modifier = Modifier
                    .size(62.dp)
                    .shadow(8.dp, CircleShape)
                    .clip(CircleShape)
                    .clickable { expanded = !expanded }
                    .testTag("floating_guide_bubble_${activeGuide.id}")
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        model = activeGuide.portraitRes,
                        contentDescription = if (isEs) "Guía flotante ${activeGuide.nameEs}" else "Floating guide ${activeGuide.nameEn}",
                        placeholder = preview,
                        error = preview,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Surface(
                        shape = CircleShape,
                        color = accent,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(2.dp)
                            .size(20.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = activeGuide.emoji,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
        }
    }
}
