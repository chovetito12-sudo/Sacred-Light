package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.offline.WebAppExpandedFeaturesLoader
import com.example.media.VoiceProfile

/**
 * Complete 4-Tab Deep Scripture Study Suite synced from https://sacred-light.ai.studio/:
 * 1. 73 Books Study (Full Old & New Testament Canon with theme, key verse & fulfillment)
 * 2. Guided 4-Step Lectio Divina (Lectio, Meditatio, Oratio, Contemplatio + Save to Journal)
 * 3. Hebrew & Greek Biblical Lexicon (Original script, transliteration, meaning & audio)
 * 4. 7 Biblical Covenants (Complete Salvation-History arc)
 */
@Composable
fun DeepScriptureStudySuiteSection(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val pack = remember { WebAppExpandedFeaturesLoader.scriptureStudyPack }
    var activeTab by remember { mutableIntStateOf(0) } // 0=73 Books, 1=Lectio, 2=Lexicon, 3=7 Covenants

    // 73 Books state
    var testamentFilter by remember { mutableStateOf("ALL") }
    var bookSearch by remember { mutableStateOf("") }
    var selectedBookId by remember(pack) { mutableStateOf("joh") }

    // Lectio Divina interactive state
    var lectioPassage by remember { mutableStateOf("John 15:9–12") }
    var lectioWord by remember { mutableStateOf("") }
    var lectioReflect by remember { mutableStateOf("") }
    var lectioPrayer by remember { mutableStateOf("") }

    val filteredBooks = remember(pack, testamentFilter, bookSearch) {
        val q = bookSearch.trim().lowercase()
        pack.books73.filter { b ->
            (testamentFilter == "ALL" || b.testament == testamentFilter) &&
                (q.isEmpty() || b.nameEn.lowercase().contains(q) || b.nameEs.lowercase().contains(q) ||
                    b.section.lowercase().contains(q) || b.themeEn.lowercase().contains(q) ||
                    b.themeEs.lowercase().contains(q))
        }
    }
    val selectedBook = remember(pack, selectedBookId, filteredBooks) {
        filteredBooks.firstOrNull { it.id == selectedBookId } ?: filteredBooks.firstOrNull() ?: pack.books73.firstOrNull()
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("deep_scripture_study_suite")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = if (isEs) "ESTUDIO BÍBLICO COMPLETO · CANON DE 73 LIBROS" else "COMPLETE BIBLE STUDY HUB · FULL 73-BOOK CANON",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (isEs) {
                        "Guía Libro por Libro, Lectio Divina, Léxico Hebreo/Griego y 7 Alianzas"
                    } else {
                        "Book-by-Book Guide, Lectio Divina, Hebrew & Greek Lexicon & 7 Covenants"
                    },
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // 4 Sub-Tabs
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        leadingIcon = { Icon(Icons.AutoMirrored.Rounded.MenuBook, null, Modifier.size(16.dp)) },
                        label = { Text(if (isEs) "73 Libros" else "73 Books Study") },
                        modifier = Modifier.testTag("scripture_study_tab_books")
                    )
                }
                item {
                    FilterChip(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        leadingIcon = { Icon(Icons.Rounded.AutoStories, null, Modifier.size(16.dp)) },
                        label = { Text("Lectio Divina") },
                        modifier = Modifier.testTag("scripture_study_tab_lectio")
                    )
                }
                item {
                    FilterChip(
                        selected = activeTab == 2,
                        onClick = { activeTab = 2 },
                        leadingIcon = { Icon(Icons.Rounded.Translate, null, Modifier.size(16.dp)) },
                        label = { Text(if (isEs) "Hebreo y Griego (${pack.lexicon.size})" else "Hebrew & Greek (${pack.lexicon.size})") },
                        modifier = Modifier.testTag("scripture_study_tab_lexicon")
                    )
                }
                item {
                    FilterChip(
                        selected = activeTab == 3,
                        onClick = { activeTab = 3 },
                        leadingIcon = { Icon(Icons.Rounded.HistoryEdu, null, Modifier.size(16.dp)) },
                        label = { Text(if (isEs) "7 Alianzas" else "7 Covenants") },
                        modifier = Modifier.testTag("scripture_study_tab_covenants")
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            when (activeTab) {
                0 -> {
                    // 73 Books Study
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(
                            "ALL" to (if (isEs) "Todos (73)" else "All (73)"),
                            "OT" to (if (isEs) "AT (46)" else "OT (46)"),
                            "NT" to (if (isEs) "NT (27)" else "NT (27)")
                        ).forEach { (code, label) ->
                            FilterChip(
                                selected = testamentFilter == code,
                                onClick = { testamentFilter = code },
                                label = { Text(label) }
                            )
                        }
                    }

                    OutlinedTextField(
                        value = bookSearch,
                        onValueChange = { bookSearch = it },
                        singleLine = true,
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        placeholder = { Text(if (isEs) "Buscar entre los 73 libros…" else "Search any of the 73 books…") },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(filteredBooks, key = { it.id }) { book ->
                            FilterChip(
                                selected = book.id == selectedBook?.id,
                                onClick = { selectedBookId = book.id },
                                label = { Text("${if (isEs) book.nameEs else book.nameEn} (${book.chapters})") }
                            )
                        }
                    }

                    if (selectedBook != null) {
                        val bName = if (isEs) selectedBook.nameEs else selectedBook.nameEn
                        val bTheme = if (isEs) selectedBook.themeEs else selectedBook.themeEn
                        val bVerse = if (isEs) selectedBook.keyVerseEs else selectedBook.keyVerseEn
                        val bFulfill = if (isEs) selectedBook.fulfillmentEs else selectedBook.fulfillmentEn
                        val bAudioId = "book_study_${selectedBook.id}"
                        val isSpeaking = speakingId == bAudioId

                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "${if (selectedBook.testament == "OT") (if (isEs) "Antiguo Testamento" else "Old Testament") else (if (isEs) "Nuevo Testamento" else "New Testament")} • ${selectedBook.section} • ${selectedBook.chapters} ${if (isEs) "Capítulos" else "Chapters"}",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = bName,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontFamily = FontFamily.Serif,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (selectedBook.era.isNotBlank()) {
                                    Text(
                                        text = selectedBook.era,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = bTheme,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "“$bVerse”",
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                fontFamily = FontFamily.Serif,
                                                fontStyle = FontStyle.Italic
                                            ),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "— ${selectedBook.keyVerseRef}",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                Text(
                                    text = if (isEs) "Plenitud en Cristo:" else "Christological & Salvation Connection:",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = bFulfill,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FilledTonalButton(
                                        onClick = {
                                            onSpeak(
                                                bAudioId,
                                                "$bName. $bTheme ${selectedBook.keyVerseRef}: $bVerse $bFulfill",
                                                VoiceProfile.Narrator
                                            )
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(
                                            if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                            null,
                                            Modifier.size(18.dp)
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            onReflectInJournal(
                                                selectedBook.keyVerseRef,
                                                if (isEs) "Estudio Bíblico: $bName" else "Bible Study: $bName"
                                            )
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(Icons.Rounded.EditNote, null, Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text(if (isEs) "Diario" else "Journal")
                                    }
                                }
                            }
                        }
                    }
                }

                1 -> {
                    // Guided 4-Step Lectio Divina
                    val steps = listOf(
                        (if (isEs) "1. Lectio (Leer)" else "1. Lectio (Read)") to
                            (if (isEs) "Lee despacio un pasaje breve dos veces, atento a una palabra o frase que toque tu corazón."
                            else "Read a short Scripture passage slowly twice, listening for a single phrase that shimmers."),
                        (if (isEs) "2. Meditatio (Meditar)" else "2. Meditatio (Reflect)") to
                            (if (isEs) "Pregúntate: ¿Qué me dice Dios hoy para mi familia, paz o camino?"
                            else "Ask: What is God speaking gently into my home, relationships, or decision today?"),
                        (if (isEs) "3. Oratio (Orar)" else "3. Oratio (Respond)") to
                            (if (isEs) "Responde a Dios con palabras sinceras de gratitud, confianza o súplica."
                            else "Answer God honestly in your own words with gratitude, trust, or petition."),
                        (if (isEs) "4. Contemplatio (Contemplar)" else "4. Contemplatio (Rest)") to
                            (if (isEs) "Descansa dos minutos en silencio sereno recibiendo el amor de Dios."
                            else "Sit peacefully in silence for two minutes simply receiving God’s love.")
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        steps.forEach { (stepTitle, stepDesc) ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(Modifier.padding(10.dp)) {
                                    Text(
                                        text = stepTitle,
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = stepDesc,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                        OutlinedTextField(
                            value = lectioPassage,
                            onValueChange = { lectioPassage = it },
                            label = { Text(if (isEs) "Pasaje Elegido" else "Selected Scripture Passage") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = lectioWord,
                            onValueChange = { lectioWord = it },
                            label = { Text(if (isEs) "1. Palabra que Resonó (Lectio)" else "1. Word That Stood Out (Lectio)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = lectioReflect,
                            onValueChange = { lectioReflect = it },
                            label = { Text(if (isEs) "2. Reflexión Personal (Meditatio)" else "2. Personal Reflection (Meditatio)") },
                            minLines = 2,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = lectioPrayer,
                            onValueChange = { lectioPrayer = it },
                            label = { Text(if (isEs) "3. Mi Oración (Oratio)" else "3. My Prayer Response (Oratio)") },
                            minLines = 2,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(
                            onClick = {
                                val ref = lectioPassage.ifBlank { "John 15:9–12" }
                                val summaryTitle = buildString {
                                    append(if (isEs) "Lectio Divina · $ref" else "Lectio Divina · $ref")
                                    if (lectioWord.isNotBlank()) append(" — ${lectioWord.trim()}")
                                }
                                onReflectInJournal(ref, summaryTitle)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("lectio_save_journal_button")
                        ) {
                            Icon(Icons.Rounded.EditNote, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Guardar Lectio Divina en Diario" else "Save Lectio Divina to Journal")
                        }
                    }
                }

                2 -> {
                    // Hebrew & Greek Biblical Lexicon
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        pack.lexicon.forEach { entry ->
                            val meaning = if (isEs) entry.meaningEs else entry.meaningEn
                            val audioId = "lexicon_${entry.term}"
                            val isSpeaking = speakingId == audioId
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = entry.langTag,
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = entry.original,
                                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Serif),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Text(
                                        text = entry.term,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontFamily = FontFamily.Serif,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = meaning,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = entry.refs,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.weight(1f)
                                        )
                                        FilledTonalButton(
                                            onClick = {
                                                onSpeak(audioId, "${entry.term}. $meaning", VoiceProfile.Narrator)
                                            }
                                        ) {
                                            Icon(
                                                if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = if (isEs) "Escuchar término" else "Listen to term",
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                3 -> {
                    // 7 Biblical Covenants
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        pack.covenants.forEach { cov ->
                            val cName = if (isEs) cov.nameEs else cov.nameEn
                            val cSign = if (isEs) cov.signEs else cov.signEn
                            val cSum = if (isEs) cov.summaryEs else cov.summaryEn
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = if (isEs) "Alianza ${cov.num}" else "Covenant ${cov.num}",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = cov.ref,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Text(
                                        text = cName,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontFamily = FontFamily.Serif,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "✦ $cSign",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        text = cSum,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
