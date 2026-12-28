package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.offline.KidsWebAppPack
import com.example.data.offline.WebAppCatalogSyncLoader
import com.example.media.MidiInstrument
import com.example.media.MidiSynthPlayer
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.MarianIndigo
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class KidsMiniGameEntry(val id: String, val labelEn: String, val labelEs: String)

private val ALL_14_KIDS_MINI_GAMES = listOf(
    KidsMiniGameEntry("g1", "1. Mega Quiz (70)", "1. Mega Quiz (70)"),
    KidsMiniGameEntry("g2", "2. Memory (48 Cards)", "2. Memoria (48 Cartas)"),
    KidsMiniGameEntry("g3", "3. David's Harp Echo", "3. Arpa de David"),
    KidsMiniGameEntry("g4", "4. 7 Days of Creation", "4. 7 Días Creación"),
    KidsMiniGameEntry("g5", "5. Word Scramble (30)", "5. Revueltas (30)"),
    KidsMiniGameEntry("g6", "6. 3×3 Sliding Puzzle", "6. Rompecabezas 3×3"),
    KidsMiniGameEntry("g7", "7. Praise Drawing", "7. Pizarra y Stickers"),
    KidsMiniGameEntry("g8", "8. Kindness Stars", "8. Estrellas Bondad"),
    KidsMiniGameEntry("g9", "9. Word Search (6)", "9. Sopa Letras (6)"),
    KidsMiniGameEntry("g10", "10. Who Am I? (30)", "10. Adivinanzas (30)"),
    KidsMiniGameEntry("g11", "11. Verse Builder (25)", "11. Versículos (25)"),
    KidsMiniGameEntry("g12", "12. Story Order (10)", "12. Orden Historia (10)"),
    KidsMiniGameEntry("g13", "13. Light Mazes (5)", "13. Laberintos (5)"),
    KidsMiniGameEntry("g14", "14. Symbol Match (24)", "14. Símbolos (24)")
)

/**
 * Complete 14-Game Kids Playable Suite synced 100% from https://sacred-light.ai.studio/.
 */
@Composable
fun KidsWebAppGamesSuiteSection(
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (gameId: String, points: Int, total: Int, stage: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val pack = remember { WebAppCatalogSyncLoader.kidsWebAppPack }
    var selectedGameIndex by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("kids_webapp_14_games_suite"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)),
            border = BorderStroke(1.2.dp, CandleGoldBright.copy(alpha = 0.7f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (isEs) "🎮 14 Juegos Bíblicos e Interactivos (Colección Completa)" else "🎮 14 Playable Kids Bible & Faith Mini-Games",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isEs) {
                        "Mega Quiz de 70 preguntas, Memoria de 48 cartas, Arpa de David real, Sopa de Letras, Laberintos, Pizarra de Dibujo y mucho más."
                    } else {
                        "70-Q Mega Quiz, 48-Card Memory Match, real David's Harp Melody Echo, Word Searches, Light Mazes, Praise Drawing Board & more!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    itemsIndexed(ALL_14_KIDS_MINI_GAMES) { idx, game ->
                        FilterChip(
                            selected = selectedGameIndex == idx,
                            onClick = { selectedGameIndex = idx },
                            label = { Text(if (isEs) game.labelEs else game.labelEn) },
                            modifier = Modifier.testTag("kids_mini_game_chip_${game.id}")
                        )
                    }
                }
            }
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (selectedGameIndex) {
                    0 -> MegaBibleQuizGame(pack, isEs, onEarnVirtue, onRecordPoints)
                    1 -> FourDeckMemoryMatchGame(pack, isEs, onEarnVirtue, onRecordPoints)
                    2 -> DavidsHarpMelodyEchoGame(isEs, onEarnVirtue, onRecordPoints)
                    3 -> SevenDaysCreationBuilderGame(pack, isEs, onEarnVirtue, onRecordPoints)
                    4 -> BibleWordScrambleGame(pack, isEs, onEarnVirtue, onRecordPoints)
                    5 -> SlidingStorybookPuzzleGame(isEs, onEarnVirtue, onRecordPoints)
                    6 -> KidsPraiseDrawingBoardGame(isEs, onEarnVirtue)
                    7 -> DailyKindnessStarChartGame(pack, isEs, onEarnVirtue)
                    8 -> PlayableWordSearchGame(pack, isEs, onEarnVirtue, onRecordPoints)
                    9 -> WhoAmIRiddlesGame(pack, isEs, onEarnVirtue, onRecordPoints)
                    10 -> MemoryVerseBuilderGame(pack, isEs, onEarnVirtue, onRecordPoints)
                    11 -> OrderBibleStoryGame(pack, isEs, onEarnVirtue, onRecordPoints)
                    12 -> ParableLightMazeGame(pack, isEs, onEarnVirtue, onRecordPoints)
                    else -> SaintAngelSymbolMatchGame(pack, isEs, onEarnVirtue, onRecordPoints)
                }
            }
        }
    }
}

// ==================== GAME 1: 70-Q MEGA QUIZ ====================
@Composable
private fun MegaBibleQuizGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val questions = pack.quiz
    if (questions.isEmpty()) return
    var qIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var picked by remember { mutableStateOf<Int?>(null) }
    val item = questions[qIndex % questions.size]
    val opts = if (isEs) item.optionsEs else item.optionsEn

    Text(
        text = if (isEs) "Pregunta ${qIndex + 1} de ${questions.size} • Puntos: $score" else "Question ${qIndex + 1} of ${questions.size} • Score: $score",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.Bold
    )
    Text(
        text = if (isEs) item.questionEs else item.questionEn,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold
    )
    opts.forEachIndexed { idx, opt ->
        val isCorrect = idx == item.answerIndex
        val containerColor = when {
            picked == null -> MaterialTheme.colorScheme.surfaceVariant
            isCorrect -> Color(0xFFDFF4E1)
            picked == idx -> MaterialTheme.colorScheme.errorContainer
            else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        }
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = containerColor,
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .clickable(enabled = picked == null) {
                    picked = idx
                    if (isCorrect) {
                        score += 10
                        onRecordPoints("webapp_mega_quiz", 10, score, qIndex + 1)
                        if (score >= 50) onEarnVirtue("mega_quiz_scholar")
                    }
                }
        ) {
            Text(
                text = "${('A' + idx)}. $opt",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(14.dp)
            )
        }
    }
    if (picked != null) {
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "✨ ${if (isEs) item.factEs else item.factEn}",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(12.dp)
            )
        }
        Button(
            onClick = {
                picked = null
                qIndex = (qIndex + 1) % questions.size
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isEs) "Siguiente Pregunta →" else "Next Question →")
        }
    }
}

// ==================== GAME 2: 4-DECK 48-CARD MEMORY MATCH ====================
@Composable
private fun FourDeckMemoryMatchGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    if (pack.memoryDecks.isEmpty()) return
    var deckIdx by remember { mutableIntStateOf(0) }
    val deck = pack.memoryDecks[deckIdx % pack.memoryDecks.size]
    val scope = rememberCoroutineScope()

    val tiles = remember(deckIdx) {
        (deck.cards.take(6) + deck.cards.take(6)).shuffled()
    }
    var flipped by remember(deckIdx) { mutableStateOf(emptyList<Int>()) }
    var matched by remember(deckIdx) { mutableStateOf(emptySet<String>()) }
    var moves by remember(deckIdx) { mutableIntStateOf(0) }

    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        itemsIndexed(pack.memoryDecks) { i, d ->
            FilterChip(
                selected = deckIdx == i,
                onClick = { deckIdx = i },
                label = { Text(if (isEs) d.titleEs else d.titleEn) }
            )
        }
    }
    Text(
        text = if (isEs) "Parejas: ${matched.size}/${tiles.size / 2} • Movimientos: $moves" else "Matches: ${matched.size}/${tiles.size / 2} • Moves: $moves",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary
    )
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        tiles.chunked(3).forEachIndexed { r, rowCards ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowCards.forEachIndexed { c, card ->
                    val idx = r * 3 + c
                    val isUp = idx in flipped || card.id in matched
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (card.id in matched) MaterialTheme.colorScheme.primaryContainer else if (isUp) MaterialTheme.colorScheme.tertiaryContainer else MarianIndigo,
                        border = BorderStroke(1.dp, CandleGoldBright.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .weight(1f)
                            .height(78.dp)
                            .clickable(enabled = !isUp && flipped.size < 2) {
                                val next = flipped + idx
                                flipped = next
                                if (next.size == 2) {
                                    moves++
                                    val c1 = tiles[next[0]]
                                    val c2 = tiles[next[1]]
                                    if (c1.id == c2.id) {
                                        val nextMatched = matched + c1.id
                                        matched = nextMatched
                                        flipped = emptyList()
                                        onRecordPoints("webapp_memory_match", 15, nextMatched.size * 15, deckIdx + 1)
                                        if (nextMatched.size == tiles.size / 2) onEarnVirtue("memory_master")
                                    } else {
                                        scope.launch {
                                            delay(650)
                                            flipped = emptyList()
                                        }
                                    }
                                }
                            }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = if (isUp) card.emoji else "✨",
                                fontSize = 24.sp
                            )
                            if (isUp) {
                                Text(
                                    text = if (isEs) card.labelEs else card.labelEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    textAlign = TextAlign.Center,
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

// ==================== GAME 3: DAVID'S HARP MELODY ECHO ====================
@Composable
private fun DavidsHarpMelodyEchoGame(
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val harpNotes = remember {
        listOf(
            Triple("C4", 60, "🎵 Do"),
            Triple("D4", 62, "🎶 Re"),
            Triple("E4", 64, "✨ Mi"),
            Triple("G4", 67, "🌟 Sol"),
            Triple("A4", 69, "💛 La"),
            Triple("C5", 72, "👑 Do+")
        )
    }
    val scope = rememberCoroutineScope()
    var sequence by remember { mutableStateOf(listOf(0, 2, 3)) }
    var userInput by remember { mutableStateOf(emptyList<Int>()) }
    var litNote by remember { mutableStateOf<Int?>(null) }
    var level by remember { mutableIntStateOf(1) }
    var statusText by remember { mutableStateOf("") }

    fun playPattern() {
        scope.launch {
            userInput = emptyList()
            for (idx in sequence) {
                litNote = idx
                MidiSynthPlayer.playNote(harpNotes[idx].second, MidiInstrument.CELESTIAL_HARP, 340)
                delay(420)
                litNote = null
                delay(120)
            }
        }
    }

    Text(
        text = if (isEs) "Arpa Celestial de David • Nivel $level" else "David's Celestial Harp • Level $level",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold
    )
    Text(
        text = if (isEs) "Escucha la melodía de David y repite las cuerdas tocando las notas." else "Listen to David's harp melody and echo the strings in order!",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Button(onClick = { playPattern() }, modifier = Modifier.fillMaxWidth()) {
        Text(if (isEs) "▶ Escuchar Melodía del Arpa" else "▶ Play Harp Melody")
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        harpNotes.forEachIndexed { idx, (_, midi, label) ->
            val isLit = litNote == idx
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (isLit) CandleGoldBright else MaterialTheme.colorScheme.primaryContainer,
                border = BorderStroke(1.5.dp, CandleGoldBright),
                modifier = Modifier
                    .weight(1f)
                    .height(68.dp)
                    .clickable {
                        MidiSynthPlayer.playNote(midi, MidiInstrument.CELESTIAL_HARP, 320)
                        val next = userInput + idx
                        userInput = next
                        val expected = sequence[next.lastIndex]
                        if (idx != expected) {
                            statusText = if (isEs) "¡Casi! Toca Escuchar e inténtalo de nuevo." else "Almost! Tap Play Melody and try again."
                            userInput = emptyList()
                        } else if (next.size == sequence.size) {
                            level++
                            statusText = if (isEs) "🎉 ¡Hermosa melodía! Subiste al Nivel $level." else "🎉 Beautiful harp song! Level $level unlocked!"
                            onRecordPoints("webapp_davids_harp", 20, level * 20, level)
                            if (level >= 3) onEarnVirtue("davids_harp_musician")
                            sequence = sequence + (0 until harpNotes.size).random()
                            userInput = emptyList()
                        }
                    }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
            }
        }
    }
    if (statusText.isNotBlank()) {
        Text(statusText, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
    }
}

// ==================== GAME 4: 7 DAYS OF CREATION BUILDER ====================
@Composable
private fun SevenDaysCreationBuilderGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val days = pack.creationDays
    if (days.isEmpty()) return
    var shuffled by remember { mutableStateOf(days.shuffled()) }
    var nextDayNeeded by remember { mutableIntStateOf(1) }

    Text(
        text = if (isEs) "Toca el Día $nextDayNeeded en orden (1 al 7)" else "Tap Creation Day $nextDayNeeded in order (1 to 7)",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )
    shuffled.forEach { d ->
        val placed = d.day < nextDayNeeded
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = if (placed) Color(0xFFDFF4E1) else MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .clickable(enabled = !placed) {
                    if (d.day == nextDayNeeded) {
                        nextDayNeeded++
                        onRecordPoints("webapp_creation_7days", 15, (nextDayNeeded - 1) * 15, nextDayNeeded - 1)
                        if (nextDayNeeded > 7) onEarnVirtue("creation_steward")
                    }
                }
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(d.icon, fontSize = 22.sp)
                Text(
                    text = if (placed) "✅ ${if (isEs) d.labelEs else d.labelEn}" else (if (isEs) d.labelEs else d.labelEn).replace(Regex("^(Day|Día) \\d+:\\s*"), ""),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
    if (nextDayNeeded > 7) {
        Button(onClick = { nextDayNeeded = 1; shuffled = days.shuffled() }, modifier = Modifier.fillMaxWidth()) {
            Text(if (isEs) "🎉 ¡Completado! Jugar de Nuevo" else "🎉 All 7 Days Built! Play Again")
        }
    }
}

// ==================== GAME 5: 30-WORD BIBLE SCRAMBLE ====================
@Composable
private fun BibleWordScrambleGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val words = pack.wordScramble
    if (words.isEmpty()) return
    var idx by remember { mutableIntStateOf(0) }
    val item = words[idx % words.size]
    var built by remember(idx) { mutableStateOf("") }
    var usedIndices by remember(idx) { mutableStateOf(emptySet<Int>()) }
    val solved = built.equals(item.word, ignoreCase = true)

    Text(
        text = if (isEs) "Palabra ${idx + 1} de ${words.size} • Pista: ${item.hintEs}" else "Word ${idx + 1} of ${words.size} • Hint: ${item.hintEn}",
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.SemiBold
    )
    Surface(
        color = if (solved) Color(0xFFDFF4E1) else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = built.ifEmpty { "_ ".repeat(item.word.length).trim() },
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(14.dp)
        )
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally)
    ) {
        item.scrambled.forEachIndexed { li, ch ->
            val used = li in usedIndices
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (used) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f) else CandleGoldBright,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clickable(enabled = !used && !solved) {
                        val next = built + ch
                        built = next
                        usedIndices = usedIndices + li
                        if (next.equals(item.word, ignoreCase = true)) {
                            onRecordPoints("webapp_scramble", 15, (idx + 1) * 15, idx + 1)
                            onEarnVirtue("bible_word_builder")
                        }
                    }
            ) {
                Box(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp), contentAlignment = Alignment.Center) {
                    Text(ch.toString(), fontWeight = FontWeight.Bold, color = Color(0xFF1A2238))
                }
            }
        }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick = { built = ""; usedIndices = emptySet() }, modifier = Modifier.weight(1f)) {
            Text(if (isEs) "Borrar" else "Clear")
        }
        Button(onClick = { idx = (idx + 1) % words.size }, modifier = Modifier.weight(1f)) {
            Text(if (solved) (if (isEs) "🎉 Siguiente →" else "🎉 Next Word →") else (if (isEs) "Saltar →" else "Skip →"))
        }
    }
}

// ==================== GAME 6: 3x3 SLIDING STORYBOOK PUZZLE ====================
@Composable
private fun SlidingStorybookPuzzleGame(
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val tileSymbols = remember { listOf("☀️", "🕊️", "⭐", "🐑", "⛵", "🌈", "🌿", "👑", "") }
    var board by remember { mutableStateOf(listOf(0, 1, 2, 3, 4, 5, 6, 8, 7)) }
    var moves by remember { mutableIntStateOf(0) }
    val solved = board == (0..8).toList()

    Text(
        text = if (isEs) "Ordena los 8 símbolos sagrados (Movimientos: $moves)" else "Slide tiles into order 1–8 (Moves: $moves)",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold
    )
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        for (r in 0..2) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                for (c in 0..2) {
                    val idx = r * 3 + c
                    val tileVal = board[idx]
                    val isEmpty = tileVal == 8
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isEmpty) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f) else MaterialTheme.colorScheme.primaryContainer,
                        border = if (!isEmpty) BorderStroke(1.dp, CandleGoldBright) else null,
                        modifier = Modifier
                            .weight(1f)
                            .height(68.dp)
                            .clickable(enabled = !isEmpty) {
                                val emptyIdx = board.indexOf(8)
                                val er = emptyIdx / 3
                                val ec = emptyIdx % 3
                                if (kotlin.math.abs(r - er) + kotlin.math.abs(c - ec) == 1) {
                                    val mutable = board.toMutableList()
                                    mutable[emptyIdx] = tileVal
                                    mutable[idx] = 8
                                    board = mutable
                                    moves++
                                    if (mutable == (0..8).toList()) {
                                        onRecordPoints("webapp_sliding_puzzle", 30, 30, 1)
                                        onEarnVirtue("storybook_puzzle_hero")
                                    }
                                }
                            }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            if (!isEmpty) {
                                Text(tileSymbols[tileVal], fontSize = 22.sp)
                                Text("${tileVal + 1}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(
            onClick = {
                // Guaranteed solvable shuffle via valid random moves from solved state
                val m = (0..8).toMutableList()
                var empty = 8
                repeat(24) {
                    val er = empty / 3
                    val ec = empty % 3
                    val neighbors = listOfNotNull(
                        if (er > 0) (er - 1) * 3 + ec else null,
                        if (er < 2) (er + 1) * 3 + ec else null,
                        if (ec > 0) er * 3 + (ec - 1) else null,
                        if (ec < 2) er * 3 + (ec + 1) else null
                    )
                    val pick = neighbors.random()
                    m[empty] = m[pick]
                    m[pick] = 8
                    empty = pick
                }
                board = m
                moves = 0
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (solved) (if (isEs) "🎉 ¡Resuelto! Mezclar de Nuevo" else "🎉 Solved! Shuffle Again") else (if (isEs) "Mezclar Tablero" else "Shuffle Board"))
        }
    }
}

// ==================== GAME 7: KIDS PRAISE DRAWING & STICKERS ====================
private data class PraiseStroke(val points: List<Offset>, val color: Color)
private data class PlacedSticker(val emoji: String, val xFrac: Float, val yFrac: Float)

@Composable
private fun KidsPraiseDrawingBoardGame(
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit
) {
    val palette = remember {
        listOf(Color(0xFFC89B3C), Color(0xFF2B4C8C), Color(0xFF2E7D32), Color(0xFFC62828), Color(0xFF6A1B9A), Color(0xFF1A2238))
    }
    val stickers = remember { listOf("✝️", "🕊️", "⭐", "🌈", "🐑", "🌹", "👼", "❤️") }
    var activeColor by remember { mutableStateOf(palette[0]) }
    val strokes = remember { mutableStateListOf<PraiseStroke>() }
    val placedStickers = remember { mutableStateListOf<PlacedSticker>() }

    Text(
        text = if (isEs) "Dibuja con tu dedo y añade calcomanías de alabanza:" else "Draw with your finger & stamp praise stickers:",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        palette.forEach { col ->
            Box(
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(col)
                    .border(if (activeColor == col) 3.dp else 1.dp, Color.White, CircleShape)
                    .clickable { activeColor = col }
            )
        }
    }
    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        itemsIndexed(stickers) { _, emoji ->
            FilledTonalButton(
                onClick = {
                    val x = 0.15f + (placedStickers.size * 0.13f) % 0.72f
                    val y = 0.2f + ((placedStickers.size / 4) * 0.28f) % 0.65f
                    placedStickers.add(PlacedSticker(emoji, x, y))
                    onEarnVirtue("praise_artist")
                }
            ) {
                Text(emoji, fontSize = 18.sp)
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFFFFCF5))
            .border(1.5.dp, CandleGoldBright, RoundedCornerShape(16.dp))
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(activeColor) {
                    detectDragGestures(
                        onDragStart = { start ->
                            strokes.add(PraiseStroke(listOf(start), activeColor))
                        },
                        onDrag = { change, _ ->
                            val last = strokes.lastOrNull() ?: return@detectDragGestures
                            strokes[strokes.lastIndex] = last.copy(points = last.points + change.position)
                        }
                    )
                }
        ) {
            strokes.forEach { stroke ->
                if (stroke.points.size > 1) {
                    val path = Path().apply {
                        moveTo(stroke.points.first().x, stroke.points.first().y)
                        for (i in 1 until stroke.points.size) {
                            lineTo(stroke.points[i].x, stroke.points[i].y)
                        }
                    }
                    drawPath(
                        path = path,
                        color = stroke.color,
                        style = Stroke(width = 8f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                    )
                }
            }
        }
        placedStickers.forEach { st ->
            Text(
                text = st.emoji,
                fontSize = 26.sp,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = (st.xFrac * 240).dp, top = (st.yFrac * 160).dp)
            )
        }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(
            onClick = { if (strokes.isNotEmpty()) strokes.removeAt(strokes.lastIndex) },
            modifier = Modifier.weight(1f)
        ) {
            Text(if (isEs) "Deshacer" else "Undo")
        }
        OutlinedButton(
            onClick = { strokes.clear(); placedStickers.clear() },
            modifier = Modifier.weight(1f)
        ) {
            Text(if (isEs) "Limpiar Pizarra" else "Clear Board")
        }
    }
}
