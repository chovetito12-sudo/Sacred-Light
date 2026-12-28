package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.offline.KidsWebAppPack
import com.example.ui.theme.CandleGoldBright
import com.example.ui.theme.MarianIndigo

// ==================== GAME 8: DAILY KINDNESS STAR CHART ====================
@Composable
internal fun DailyKindnessStarChartGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit
) {
    val tasks = pack.kindnessTasks
    var checkedIds by remember { mutableStateOf(emptySet<String>()) }

    Text(
        text = if (isEs) "⭐ Estrellas de Bondad Hoy: ${checkedIds.size} / ${tasks.size}" else "⭐ Today's Kindness Stars: ${checkedIds.size} / ${tasks.size}",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )
    tasks.forEach { task ->
        val done = task.id in checkedIds
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = if (done) Color(0xFFDFF4E1) else MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    checkedIds = if (done) checkedIds - task.id else checkedIds + task.id
                    if (checkedIds.size == tasks.size) onEarnVirtue("kindness_star_champion")
                }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Checkbox(
                    checked = done,
                    onCheckedChange = {
                        checkedIds = if (done) checkedIds - task.id else checkedIds + task.id
                        if (checkedIds.size == tasks.size) onEarnVirtue("kindness_star_champion")
                    }
                )
                Text(
                    text = if (isEs) task.labelEs else task.labelEn,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f)
                )
                Text(if (done) "🌟" else "☆", fontSize = 20.sp)
            }
        }
    }
}

// ==================== GAME 9: PLAYABLE WORD SEARCH (6 GRIDS) ====================
@Composable
internal fun PlayableWordSearchGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val puzzles = pack.wordSearches
    if (puzzles.isEmpty()) return
    var puzzleIdx by remember { mutableIntStateOf(0) }
    val puzzle = puzzles[puzzleIdx % puzzles.size]
    var selectedCells by remember(puzzleIdx) { mutableStateOf(emptySet<Pair<Int, Int>>()) }
    var foundWords by remember(puzzleIdx) { mutableStateOf(emptySet<String>()) }

    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        itemsIndexed(puzzles) { i, p ->
            FilterChip(
                selected = puzzleIdx == i,
                onClick = { puzzleIdx = i },
                label = { Text(if (isEs) p.titleEs else p.titleEn) }
            )
        }
    }
    Text(
        text = if (isEs) "Encuentra las palabras (toca las letras): ${foundWords.size}/${puzzle.words.size}" else "Find hidden words (tap letters): ${foundWords.size}/${puzzle.words.size}",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary
    )
    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        itemsIndexed(puzzle.words) { _, word ->
            val found = word in foundWords
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (found) Color(0xFFDFF4E1) else MaterialTheme.colorScheme.secondaryContainer,
                modifier = Modifier.clickable {
                    // Tap a word chip for a gentle check if all its letters are highlighted
                    val selectedLetters = selectedCells.mapNotNull { (r, c) ->
                        puzzle.grid.getOrNull(r)?.getOrNull(c)
                    }.joinToString("")
                    if (word.all { ch -> selectedLetters.contains(ch, ignoreCase = true) }) {
                        val next = foundWords + word
                        foundWords = next
                        onRecordPoints("webapp_word_search", 15, next.size * 15, puzzleIdx + 1)
                        if (next.size == puzzle.words.size) onEarnVirtue("word_search_explorer")
                    }
                }
            ) {
                Text(
                    text = if (found) "✓ $word" else word,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        puzzle.grid.forEachIndexed { r, rowStr ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                rowStr.forEachIndexed { c, ch ->
                    val cell = r to c
                    val isSel = cell in selectedCells
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isSel) CandleGoldBright else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .weight(1f)
                            .height(38.dp)
                            .clickable {
                                val nextSel = if (isSel) selectedCells - cell else selectedCells + cell
                                selectedCells = nextSel
                                // Auto-detect any target word formed by selected letters in same row or column
                                val newlyFound = puzzle.words.filter { w ->
                                    w !in foundWords && (
                                        puzzle.grid.indices.any { rr ->
                                            val rowLine = puzzle.grid[rr]
                                            val startIdx = rowLine.indexOf(w)
                                            startIdx >= 0 && (startIdx until startIdx + w.length).all { cc -> (rr to cc) in nextSel }
                                        } ||
                                            (0 until (puzzle.grid.firstOrNull()?.length ?: 0)).any { cc ->
                                                val colStr = puzzle.grid.map { it.getOrNull(cc) ?: ' ' }.joinToString("")
                                                val startIdx = colStr.indexOf(w)
                                                startIdx >= 0 && (startIdx until startIdx + w.length).all { rr -> (rr to cc) in nextSel }
                                            }
                                        )
                                }
                                if (newlyFound.isNotEmpty()) {
                                    val nextFound = foundWords + newlyFound
                                    foundWords = nextFound
                                    onRecordPoints("webapp_word_search", 15 * newlyFound.size, nextFound.size * 15, puzzleIdx + 1)
                                    if (nextFound.size == puzzle.words.size) onEarnVirtue("word_search_explorer")
                                }
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = ch.toString(),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (isSel) Color(0xFF1A2238) else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
    OutlinedButton(onClick = { selectedCells = emptySet() }, modifier = Modifier.fillMaxWidth()) {
        Text(if (isEs) "Limpiar Selección" else "Clear Letter Highlights")
    }
}

// ==================== GAME 10: 30 "WHO AM I?" RIDDLES ====================
@Composable
internal fun WhoAmIRiddlesGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val riddles = pack.riddles
    if (riddles.isEmpty()) return
    var idx by remember { mutableIntStateOf(0) }
    var showClue2 by remember(idx) { mutableStateOf(false) }
    var picked by remember(idx) { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    val item = riddles[idx % riddles.size]
    val opts = if (isEs) item.optionsEs else item.optionsEn

    Text(
        text = if (isEs) "Adivinanza ${idx + 1}/${riddles.size} • Puntos: $score" else "Riddle ${idx + 1}/${riddles.size} • Score: $score",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary
    )
    Surface(
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("🔍 ${if (isEs) item.clue1Es else item.clue1En}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            if (showClue2) {
                Text("💡 ${if (isEs) item.clue2Es else item.clue2En}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
    if (!showClue2) {
        OutlinedButton(onClick = { showClue2 = true }) {
            Text(if (isEs) "Mostrar Pista 2" else "Show Clue #2")
        }
    }
    opts.forEachIndexed { oIdx, opt ->
        val isCorrect = oIdx == item.answerIndex
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = when {
                picked == null -> MaterialTheme.colorScheme.surfaceVariant
                isCorrect -> Color(0xFFDFF4E1)
                picked == oIdx -> MaterialTheme.colorScheme.errorContainer
                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            },
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .clickable(enabled = picked == null) {
                    picked = oIdx
                    if (isCorrect) {
                        score += 10
                        onRecordPoints("webapp_riddles", 10, score, idx + 1)
                        if (score >= 40) onEarnVirtue("riddle_detective")
                    }
                }
        ) {
            Text(opt, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(14.dp))
        }
    }
    if (picked != null) {
        Button(onClick = { idx = (idx + 1) % riddles.size }, modifier = Modifier.fillMaxWidth()) {
            Text(if (isEs) "Siguiente Adivinanza →" else "Next Riddle →")
        }
    }
}

// ==================== GAME 11: 25 MEMORY VERSE BUILDERS ====================
@Composable
internal fun MemoryVerseBuilderGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val verses = pack.verseBuilders
    if (verses.isEmpty()) return
    var idx by remember { mutableIntStateOf(0) }
    var pickedWord by remember(idx) { mutableStateOf<String?>(null) }
    var score by remember { mutableIntStateOf(0) }
    val item = verses[idx % verses.size]
    val missing = if (isEs) item.missingEs else item.missingEn
    val choices = if (isEs) item.choicesEs else item.choicesEn

    Text(
        text = "${item.ref} • ${idx + 1}/${verses.size} • ⭐ $score",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary
    )
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        val before = if (isEs) item.beforeEs else item.beforeEn
        val after = if (isEs) item.afterEs else item.afterEn
        val blank = pickedWord ?: "______"
        Text(
            text = "$before [$blank] $after",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(14.dp)
        )
    }
    choices.forEach { choice ->
        val isCorrect = choice.equals(missing, ignoreCase = true)
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = when {
                pickedWord == null -> MaterialTheme.colorScheme.surfaceVariant
                isCorrect -> Color(0xFFDFF4E1)
                pickedWord == choice -> MaterialTheme.colorScheme.errorContainer
                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            },
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .clickable(enabled = pickedWord == null) {
                    pickedWord = choice
                    if (isCorrect) {
                        score += 10
                        onRecordPoints("webapp_verse_builder", 10, score, idx + 1)
                        if (score >= 40) onEarnVirtue("scripture_keeper")
                    }
                }
        ) {
            Text(choice, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(14.dp))
        }
    }
    if (pickedWord != null) {
        Button(onClick = { idx = (idx + 1) % verses.size }, modifier = Modifier.fillMaxWidth()) {
            Text(if (isEs) "Siguiente Versículo →" else "Next Memory Verse →")
        }
    }
}

// ==================== GAME 12: 10 ORDER THE BIBLE STORY ====================
@Composable
internal fun OrderBibleStoryGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val stories = pack.storySequencers
    if (stories.isEmpty()) return
    var idx by remember { mutableIntStateOf(0) }
    val item = stories[idx % stories.size]
    val correctSteps = if (isEs) item.stepsEs else item.stepsEn
    val shuffled = remember(idx, isEs) { correctSteps.shuffled() }
    var placedCount by remember(idx) { mutableIntStateOf(0) }

    Text(
        text = "${if (isEs) item.titleEs else item.titleEn} (${idx + 1}/${stories.size})",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold
    )
    Text(
        text = if (isEs) "Toca el paso #${(placedCount + 1).coerceAtMost(correctSteps.size)} en el orden correcto:" else "Tap Step #${(placedCount + 1).coerceAtMost(correctSteps.size)} in chronological order:",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.primary
    )
    shuffled.forEach { step ->
        val stepPos = correctSteps.indexOf(step)
        val done = stepPos < placedCount
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = if (done) Color(0xFFDFF4E1) else MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .clickable(enabled = !done) {
                    if (stepPos == placedCount) {
                        placedCount++
                        if (placedCount == correctSteps.size) {
                            onRecordPoints("webapp_story_order", 20, (idx + 1) * 20, idx + 1)
                            onEarnVirtue("bible_storyteller")
                        }
                    }
                }
        ) {
            Text(
                text = if (done) "✅ ${stepPos + 1}. $step" else step,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
    if (placedCount >= correctSteps.size) {
        Button(onClick = { idx = (idx + 1) % stories.size }, modifier = Modifier.fillMaxWidth()) {
            Text(if (isEs) "🎉 ¡Orden Perfecto! Siguiente Historia →" else "🎉 Perfect Order! Next Story →")
        }
    }
}

// ==================== GAME 13: 5 PARABLE LIGHT PATH MAZES ====================
@Composable
internal fun ParableLightMazeGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val mazes = pack.mazes
    if (mazes.isEmpty()) return
    var mazeIdx by remember { mutableIntStateOf(0) }
    val maze = mazes[mazeIdx % mazes.size]

    fun findChar(ch: Char): Pair<Int, Int> {
        maze.grid.forEachIndexed { r, line ->
            val c = line.indexOf(ch)
            if (c >= 0) return r to c
        }
        return 1 to 1
    }

    var playerPos by remember(mazeIdx) { mutableStateOf(findChar('S')) }
    val goalPos = remember(mazeIdx) { findChar('G') }
    val won = playerPos == goalPos

    fun tryMove(dr: Int, dc: Int) {
        if (won) return
        val nr = playerPos.first + dr
        val nc = playerPos.second + dc
        val cell = maze.grid.getOrNull(nr)?.getOrNull(nc) ?: '#'
        if (cell != '#') {
            playerPos = nr to nc
            if (nr to nc == goalPos) {
                onRecordPoints("webapp_light_maze", 25, (mazeIdx + 1) * 25, mazeIdx + 1)
                onEarnVirtue("light_path_navigator")
            }
        }
    }

    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        itemsIndexed(mazes) { i, m ->
            FilterChip(
                selected = mazeIdx == i,
                onClick = { mazeIdx = i },
                label = { Text("${m.heroEmoji} ${if (isEs) m.titleEs else m.titleEn}") }
            )
        }
    }
    Text(
        text = if (isEs) maze.subtitleEs else maze.subtitleEn,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        maze.grid.forEachIndexed { r, rowStr ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                rowStr.forEachIndexed { c, ch ->
                    val isPlayer = playerPos == (r to c)
                    val isGoal = goalPos == (r to c)
                    val bg = when {
                        ch == '#' -> MarianIndigo
                        isPlayer -> CandleGoldBright
                        isGoal -> Color(0xFFDFF4E1)
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(34.dp)
                            .background(bg, RoundedCornerShape(6.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = when {
                                isPlayer -> maze.heroEmoji
                                isGoal -> maze.goalEmoji
                                else -> ""
                            },
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
    // Accessible 48dp+ D-Pad Controls
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
        Button(onClick = { tryMove(-1, 0) }, modifier = Modifier.size(width = 72.dp, height = 48.dp)) {
            Text("▲")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { tryMove(0, -1) }, modifier = Modifier.size(width = 72.dp, height = 48.dp)) {
                Text("◀")
            }
            Button(onClick = { tryMove(1, 0) }, modifier = Modifier.size(width = 72.dp, height = 48.dp)) {
                Text("▼")
            }
            Button(onClick = { tryMove(0, 1) }, modifier = Modifier.size(width = 72.dp, height = 48.dp)) {
                Text("▶")
            }
        }
    }
    if (won) {
        Button(onClick = { mazeIdx = (mazeIdx + 1) % mazes.size }, modifier = Modifier.fillMaxWidth()) {
            Text(if (isEs) "🎉 ¡Llegaste a la Luz! Siguiente Laberinto →" else "🎉 Reached the Light! Next Maze →")
        }
    }
}

// ==================== GAME 14: 24 SAINT & ANGEL SYMBOL MATCH ====================
@Composable
internal fun SaintAngelSymbolMatchGame(
    pack: KidsWebAppPack,
    isEs: Boolean,
    onEarnVirtue: (String) -> Unit,
    onRecordPoints: (String, Int, Int, Int) -> Unit
) {
    val cards = pack.symbolMatches
    if (cards.isEmpty()) return
    var idx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var pickedId by remember(idx) { mutableStateOf<String?>(null) }
    val target = cards[idx % cards.size]
    val options = remember(idx) {
        val decoys = cards.filter { it.id != target.id }.shuffled().take(3)
        (decoys + target).shuffled()
    }

    Text(
        text = if (isEs) "Tarjeta ${idx + 1}/${cards.size} • Puntos: $score" else "Card ${idx + 1}/${cards.size} • Score: $score",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary
    )
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(target.emoji, fontSize = 36.sp)
            Text(
                text = if (isEs) target.symbolEs else target.symbolEn,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = if (isEs) "¿A qué Santo o Ángel pertenece este símbolo?" else "Which Saint or Angel belongs to this sacred symbol?",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    options.forEach { opt ->
        val isCorrect = opt.id == target.id
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = when {
                pickedId == null -> MaterialTheme.colorScheme.surfaceVariant
                isCorrect -> Color(0xFFDFF4E1)
                pickedId == opt.id -> MaterialTheme.colorScheme.errorContainer
                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            },
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .clickable(enabled = pickedId == null) {
                    pickedId = opt.id
                    if (isCorrect) {
                        score += 10
                        onRecordPoints("webapp_symbol_match", 10, score, idx + 1)
                        if (score >= 40) onEarnVirtue("saint_symbol_scholar")
                    }
                }
        ) {
            Text(
                text = if (isEs) opt.personEs else opt.personEn,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(14.dp)
            )
        }
    }
    if (pickedId != null) {
        Button(onClick = { idx = (idx + 1) % cards.size }, modifier = Modifier.fillMaxWidth()) {
            Text(if (isEs) "Siguiente Símbolo →" else "Next Symbol →")
        }
    }
}
