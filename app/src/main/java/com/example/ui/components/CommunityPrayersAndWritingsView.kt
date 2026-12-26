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
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.community.CommunityBoardRepository
import com.example.data.community.CommunityWriting
import com.example.data.community.CommunityWritingAmen
import com.example.data.community.CommunityWritingType
import kotlinx.coroutines.launch

/**
 * Message Board section where community members compose and share their own
 * Prayers, Testimonies & Miracles, Spiritual Writings/Poems, Faith Experiences,
 * and Intercession Requests—with strict pre-upload safety checks and live
 * "Amen / Praying With You" fellowship support.
 */
@Composable
fun CommunityPrayersAndWritingsView(
    writings: List<CommunityWriting>,
    myUid: String,
    repo: CommunityBoardRepository,
    isEs: Boolean,
    onStartDirectChat: (otherUid: String, otherName: String) -> Unit,
    onNotice: (String, Boolean) -> Unit,
    onSaveToJournal: (title: String, content: String, scriptureRef: String?, isPrayer: Boolean) -> Unit = { _, _, _, _ -> },
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()
    var filterType by remember { mutableStateOf<CommunityWritingType?>(null) }
    var composeType by remember { mutableStateOf(CommunityWritingType.PERSONAL_PRAYER) }
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var scriptureRef by remember { mutableStateOf("") }
    var posting by remember { mutableStateOf(false) }

    val filteredWritings = remember(writings, filterType) {
        if (filterType == null) writings
        else writings.filter { it.writingType == filterType!!.name }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("community_prayers_writings_view"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Compose Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.AutoStories, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Column {
                        Text(
                            text = if (isEs) "Comparte Tu Oración, Escrito o Testimonio" else "Share Your Prayer, Writing or Testimony",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isEs) {
                                "Publica tus propias oraciones, testimonios, poemas espirituales o experiencias de fe (verificación automática antes de publicar)."
                            } else {
                                "Post your personal prayers, answered-prayer testimonies, spiritual writings, faith experiences, or intercession needs (auto-checked before upload)."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(CommunityWritingType.entries) { wt ->
                        FilterChip(
                            selected = composeType == wt,
                            onClick = { composeType = wt },
                            label = { Text(if (isEs) wt.labelEs else wt.labelEn) },
                            modifier = Modifier.testTag("writing_compose_type_${wt.name.lowercase()}")
                        )
                    }
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { if (it.length <= 120) title = it },
                    label = { Text(if (isEs) "Título de tu oración o testimonio" else "Title of your prayer, writing, or testimony") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("writing_title_input")
                )

                OutlinedTextField(
                    value = scriptureRef,
                    onValueChange = { if (it.length <= 100) scriptureRef = it },
                    label = { Text(if (isEs) "Versículo o Santo de inspiración (opcional)" else "Scripture or Patron Saint (optional)") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("writing_ref_input")
                )

                OutlinedTextField(
                    value = body,
                    onValueChange = { if (it.length <= 3000) body = it },
                    label = { Text(if (isEs) "Escribe tu oración, testimonio o experiencia de fe..." else "Write your prayer, testimony, poem, or faith experience...") },
                    minLines = 4,
                    maxLines = 8,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("writing_body_input")
                )

                Button(
                    onClick = {
                        if (posting) return@Button
                        posting = true
                        scope.launch {
                            repo.postWriting(composeType, title, body, scriptureRef, isEs)
                                .onSuccess {
                                    title = ""
                                    body = ""
                                    scriptureRef = ""
                                    onNotice(
                                        if (isEs) "¡Tu oración/testimonio fue publicado con bendición en la comunidad!"
                                        else "Your prayer, writing, or testimony is now shared with the community!",
                                        false
                                    )
                                }
                                .onFailure { e ->
                                    onNotice(e.message ?: "Could not publish entry.", true)
                                }
                            posting = false
                        }
                    },
                    enabled = !posting,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("writing_publish_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        if (posting) (if (isEs) "Verificando y publicando..." else "Checking & Publishing...")
                        else (if (isEs) "Publicar en la Comunidad" else "Publish to Community")
                    )
                }
            }
        }

        // Filter Bar
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = filterType == null,
                    onClick = { filterType = null },
                    label = { Text(if (isEs) "Todos (${writings.size})" else "All (${writings.size})") }
                )
            }
            items(CommunityWritingType.entries) { wt ->
                val count = writings.count { it.writingType == wt.name }
                FilterChip(
                    selected = filterType == wt,
                    onClick = { filterType = wt },
                    label = { Text("${if (isEs) wt.labelEs else wt.labelEn} ($count)") },
                    modifier = Modifier.testTag("writing_filter_${wt.name.lowercase()}")
                )
            }
        }

        if (filteredWritings.isEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isEs) {
                        "Aún no hay escritos en esta categoría. ¡Sé el primero en compartir una oración, testimonio o experiencia de fe arriba!"
                    } else {
                        "No entries in this category yet. Be the first to share a prayer, testimony, or faith experience above!"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            filteredWritings.forEach { entry ->
                CommunityWritingFeedCard(
                    entry = entry,
                    myUid = myUid,
                    repo = repo,
                    isEs = isEs,
                    onStartDirectChat = onStartDirectChat,
                    onNotice = onNotice,
                    onSaveToJournal = onSaveToJournal
                )
            }
        }
    }
}

@Composable
private fun CommunityWritingFeedCard(
    entry: CommunityWriting,
    myUid: String,
    repo: CommunityBoardRepository,
    isEs: Boolean,
    onStartDirectChat: (otherUid: String, otherName: String) -> Unit,
    onNotice: (String, Boolean) -> Unit,
    onSaveToJournal: (title: String, content: String, scriptureRef: String?, isPrayer: Boolean) -> Unit
) {
    val scope = rememberCoroutineScope()
    var amens by remember(entry.id) { mutableStateOf<List<CommunityWritingAmen>>(emptyList()) }
    var savedToJournal by remember(entry.id) { mutableStateOf(false) }

    LaunchedEffect(entry.id) {
        repo.observeWritingAmens(entry.id).collect { res ->
            res.onSuccess { amens = it }
        }
    }

    val iPrayed = amens.any { it.voterId == myUid || it.id == myUid }
    val typeEnum = CommunityWritingType.entries.firstOrNull { it.name == entry.writingType }
        ?: CommunityWritingType.PERSONAL_PRAYER

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("writing_card_${entry.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            Icons.Rounded.VolunteerActivism,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (isEs) typeEnum.labelEs else typeEnum.labelEn,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }

                if (entry.authorId == myUid) {
                    IconButton(
                        onClick = {
                            scope.launch {
                                repo.deleteWriting(entry.id)
                                    .onSuccess {
                                        onNotice(if (isEs) "Publicación eliminada." else "Entry deleted.", false)
                                    }
                                    .onFailure { e ->
                                        onNotice(e.message ?: "Delete failed", true)
                                    }
                            }
                        }
                    ) {
                        Icon(
                            Icons.Rounded.Delete,
                            contentDescription = if (isEs) "Eliminar" else "Delete",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }

            Text(
                text = entry.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = (if (isEs) "Compartido por " else "Shared by ") + entry.authorName.ifBlank { "Faith Friend" },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )

            if (entry.scriptureRef.isNotBlank()) {
                Text(
                    text = entry.scriptureRef,
                    style = MaterialTheme.typography.labelMedium,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            Text(
                text = entry.body,
                style = MaterialTheme.typography.bodyMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilledTonalButton(
                    onClick = {
                        scope.launch {
                            repo.toggleWritingAmen(entry.id, iPrayed)
                                .onFailure { e -> onNotice(e.message ?: "Could not update Amen", true) }
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("writing_amen_btn_${entry.id}")
                ) {
                    Icon(
                        imageVector = if (iPrayed) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isEs) {
                            if (iPrayed) "Amén • Orando (${amens.size})" else "Amén / Orar (${amens.size})"
                        } else {
                            if (iPrayed) "Amen • Praying (${amens.size})" else "Amen / Pray (${amens.size})"
                        }
                    )
                }

                if (entry.authorId.isNotBlank() && entry.authorId != myUid) {
                    OutlinedButton(
                        onClick = { onStartDirectChat(entry.authorId, entry.authorName) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Alentar" else "Encourage")
                    }
                }
            }

            OutlinedButton(
                onClick = {
                    val authorLabel = entry.authorName.ifBlank { if (isEs) "Amigo de Fe" else "Faith Friend" }
                    val attribution = if (isEs) {
                        "Compartido en Comunidad por $authorLabel (${typeEnum.labelEs})\n\n${entry.body}"
                    } else {
                        "Saved from Community • Shared by $authorLabel (${typeEnum.labelEn})\n\n${entry.body}"
                    }
                    val isPrayerType = typeEnum == CommunityWritingType.PERSONAL_PRAYER ||
                        typeEnum == CommunityWritingType.INTERCESSION_REQUEST
                    onSaveToJournal(
                        entry.title,
                        attribution,
                        entry.scriptureRef.ifBlank { null },
                        isPrayerType
                    )
                    savedToJournal = true
                    onNotice(
                        if (isEs) "✓ Guardado en tu Diario Espiritual (pestaña Diario)."
                        else "✓ Downloaded & saved to your Spiritual Journal!",
                        false
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("writing_save_journal_btn_${entry.id}")
            ) {
                Icon(
                    imageVector = if (savedToJournal) Icons.Rounded.BookmarkAdded else Icons.Rounded.BookmarkAdd,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    if (savedToJournal) {
                        if (isEs) "Guardado en Diario ✓" else "Saved to Journal ✓"
                    } else {
                        if (isEs) "Descargar y Guardar en Diario" else "Download & Save to Journal"
                    }
                )
            }
        }
    }
}
