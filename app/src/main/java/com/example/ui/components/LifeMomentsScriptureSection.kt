package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BookmarkType
import com.example.data.model.UserPreferencesState
import com.example.data.offline.GuideSpeakerGroup
import com.example.data.offline.LifeMomentFeeling
import com.example.data.offline.LifeMomentScriptureEntry
import com.example.data.offline.OfflineLifeMomentsScriptureData
import com.example.data.offline.ScriptureBookKind
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldLight
import com.example.ui.theme.OliveSage
import com.example.ui.theme.OliveSageSoft
import com.example.ui.theme.RoseMary
import com.example.ui.theme.RoseMarySoft

@Composable
fun LifeMomentsScriptureSection(
    prefs: UserPreferencesState,
    isEs: Boolean,
    savedKeys: Set<String>,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: (itemId: String, type: BookmarkType, title: String, subtitle: String) -> Unit,
    onAskCompanion: (String) -> Unit,
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit,
    initialFeeling: LifeMomentFeeling? = null,
    modifier: Modifier = Modifier
) {
    var selectedFeeling by remember(initialFeeling) { mutableStateOf(initialFeeling) }
    var selectedBookKind by remember { mutableStateOf<ScriptureBookKind?>(null) }
    var selectedGuide by remember { mutableStateOf<GuideSpeakerGroup?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val allEntries = OfflineLifeMomentsScriptureData.entries
    val filteredEntries = remember(selectedFeeling, selectedBookKind, selectedGuide, searchQuery, isEs) {
        val q = searchQuery.trim()
        allEntries.filter { entry ->
            val matchesFeeling = selectedFeeling == null || entry.feeling == selectedFeeling
            val matchesBook = selectedBookKind == null || entry.bookKind == selectedBookKind
            val matchesGuide = selectedGuide == null || entry.speakerGroup == selectedGuide
            val matchesQuery = q.isEmpty() ||
                entry.referenceEn.contains(q, ignoreCase = true) ||
                entry.referenceEs.contains(q, ignoreCase = true) ||
                entry.verseTextEn.contains(q, ignoreCase = true) ||
                entry.verseTextEs.contains(q, ignoreCase = true) ||
                entry.speakerNameEn.contains(q, ignoreCase = true) ||
                entry.speakerNameEs.contains(q, ignoreCase = true) ||
                entry.commentaryEn.contains(q, ignoreCase = true) ||
                entry.commentaryEs.contains(q, ignoreCase = true) ||
                entry.feeling.labelEn.contains(q, ignoreCase = true) ||
                entry.feeling.labelEs.contains(q, ignoreCase = true)
            matchesFeeling && matchesBook && matchesGuide && matchesQuery
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Warm Emotional Check-In Header Card
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                CandleGoldLight.copy(alpha = 0.55f),
                                RoseMarySoft.copy(alpha = 0.45f)
                            )
                        )
                    )
                    .padding(18.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = RoseMary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = if (isEs) "Salmos, Proverbios y Escritura Para Cada Momento"
                            else "Psalms, Proverbs & Scripture for Every Moment",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Text(
                        text = if (isEs) {
                            "¿Cómo se siente tu corazón hoy? Elige tu momento o emoción y recibe un versículo bíblico con reflexiones de Jesús, la Santísima Madre María, San Juan Diego, los niños del jardín, los ángeles y los santos."
                        } else {
                            "How is your heart feeling today? Choose a life moment or emotion for a matching Psalm, Proverb, or Scripture with reflections by Jesus, Holy Mother Mary, St. Juan Diego, Kids Garden friends, Angels, and Saints."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar emoción, Salmo, Proverbio o guía (ej. ansiedad, María, Maya, Rafael)..."
                    else "Search feeling, Psalm, Proverb, or guide (e.g., anxious, Mary, Maya, Raphael)..."
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEs) "Limpiar búsqueda" else "Clear search"
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("life_moments_search_input")
        )

        // Row 1: Feeling / Life Moment Selector
        Text(
            text = if (isEs) "¿Cómo te sientes hoy?" else "How are you feeling right now?",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedFeeling == null,
                    onClick = { selectedFeeling = null },
                    label = {
                        Text(
                            if (isEs) "Todos los Momentos (${allEntries.size})"
                            else "All Moments (${allEntries.size})"
                        )
                    },
                    modifier = Modifier.testTag("feeling_chip_all")
                )
            }
            items(LifeMomentFeeling.entries) { feeling ->
                FilterChip(
                    selected = selectedFeeling == feeling,
                    onClick = {
                        selectedFeeling = if (selectedFeeling == feeling) null else feeling
                    },
                    label = { Text(if (isEs) feeling.labelEs else feeling.labelEn) },
                    modifier = Modifier.testTag("feeling_chip_${feeling.name.lowercase()}")
                )
            }
        }

        if (selectedFeeling in setOf(
                LifeMomentFeeling.ADDICTION_RECOVERY,
                LifeMomentFeeling.DEPRESSION_DARKNESS,
                LifeMomentFeeling.ANXIOUS_WORRIED,
                LifeMomentFeeling.SAD_GRIEVING
            )
        ) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("life_moments_compassionate_care_card")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isEs) "No Estás Solo — Apoyo Cariñoso y Confidencial" else "You Are Never Alone — Caring Support & Hope",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = if (isEs) {
                            "Dios te ama sin medida, un día a la vez. Además de la oración y las Escrituras, pedir apoyo humano es un gran acto de valentía: en EE. UU. y Canadá puedes llamar o enviar mensaje gratis y confidencial al 988 (Línea de Apoyo Emocional 24/7) o SAMHSA 1-800-662-4357 (Recuperación de Adicciones y Alcoholismo, español disponible)."
                        } else {
                            "You are deeply loved, one breath and one day at a time. Alongside prayer and Scripture, reaching out to caring people is an act of courage: in the US & Canada you can call or text 988 anytime (free 24/7 Crisis & Emotional Lifeline) or SAMHSA 1-800-662-4357 (free 24/7 confidential addiction & alcohol recovery support)."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Button(
                        onClick = {
                            val prompt = when (selectedFeeling) {
                                LifeMomentFeeling.ADDICTION_RECOVERY -> if (isEs) {
                                    "Estoy luchando con una adicción o el alcoholismo y necesito palabras muy tiernas de aliento, Salmos y esperanza sin juicio, paso a paso."
                                } else {
                                    "I am struggling with addiction or alcoholism right now and need deep, gentle, non-judgmental comfort, Psalms, and hope one day at a time."
                                }
                                LifeMomentFeeling.DEPRESSION_DARKNESS -> if (isEs) {
                                    "Hoy la depresión se siente muy pesada y oscura; por favor acompáñame con mucha ternura, calma y Salmos de consuelo."
                                } else {
                                    "Depression feels really heavy and dark today; please sit gently with me with tender love, comforting Psalms, and zero pressure."
                                }
                                LifeMomentFeeling.SAD_GRIEVING -> if (isEs) {
                                    "Estoy atravesando una pérdida y duelo profundo; por favor abrázame con consuelo de las Escrituras."
                                } else {
                                    "I am walking through deep grief and loss right now; please comfort my heart tenderly with Scripture."
                                }
                                else -> if (isEs) {
                                    "Siento mucha ansiedad ahora mismo; ayúdame a respirar en calma con Salmos de paz."
                                } else {
                                    "I am feeling very anxious right now; please help calm my heart gently with peaceful Psalms."
                                }
                            }
                            onAskCompanion(prompt)
                        },
                        modifier = Modifier.testTag("life_moments_talk_live_care_button")
                    ) {
                        Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Hablar en Vivo con Jesús y Madre María" else "Talk Live With Jesus & Mother Mary")
                    }
                }
            }
        }

        // Row 2: Scripture Type (Psalms / Proverbs / Gospels / Epistles)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedBookKind == null,
                    onClick = { selectedBookKind = null },
                    label = { Text(if (isEs) "Toda la Biblia" else "All Scripture") },
                    leadingIcon = {
                        Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                )
            }
            items(ScriptureBookKind.entries) { kind ->
                val count = allEntries.count { it.bookKind == kind }
                FilterChip(
                    selected = selectedBookKind == kind,
                    onClick = {
                        selectedBookKind = if (selectedBookKind == kind) null else kind
                    },
                    label = { Text("${if (isEs) kind.labelEs else kind.labelEn} ($count)") },
                    modifier = Modifier.testTag("book_kind_chip_${kind.name.lowercase()}")
                )
            }
        }

        // Row 3: Guide Speaker Filter (Jesus, Mary, St. Juan Diego, Garden Kids, Angels, Saints)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedGuide == null,
                    onClick = { selectedGuide = null },
                    label = { Text(if (isEs) "Todos los Guías" else "All Guides") }
                )
            }
            items(GuideSpeakerGroup.entries) { group ->
                FilterChip(
                    selected = selectedGuide == group,
                    onClick = {
                        selectedGuide = if (selectedGuide == group) null else group
                    },
                    label = { Text(if (isEs) group.labelEs else group.labelEn) },
                    modifier = Modifier.testTag("guide_chip_${group.name.lowercase()}")
                )
            }
        }

        // Active result summary + Quick clear
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isEs) {
                    "Mostrando ${filteredEntries.size} de ${allEntries.size} pasajes con comentarios"
                } else {
                    "Showing ${filteredEntries.size} of ${allEntries.size} passages with reflections"
                },
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            if (selectedFeeling != null || selectedBookKind != null || selectedGuide != null || searchQuery.isNotBlank()) {
                FilledTonalButton(
                    onClick = {
                        selectedFeeling = null
                        selectedBookKind = null
                        selectedGuide = null
                        searchQuery = ""
                    }
                ) {
                    Text(if (isEs) "Ver Todo" else "Show All")
                }
            }
        }

        if (filteredEntries.isEmpty()) {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MenuBook,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(32.dp)
                    )
                    Text(
                        text = if (isEs) {
                            "No encontramos coincidencias exactas con esos filtros. Toca 'Ver Todo' o conversa directamente con Jesús y Madre María sobre cómo te sientes."
                        } else {
                            "No exact matches for that filter combination. Tap 'Show All' or chat directly with Jesus & Holy Mother Mary about how you're feeling!"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = {
                            val feelingPrompt = if (isEs) {
                                "Me siento ${searchQuery.ifBlank { "buscando paz" }} hoy. ¿Pueden compartir un Salmo, Proverbio o versículo de la Biblia conmigo y acompañarme?"
                            } else {
                                "I am feeling ${searchQuery.ifBlank { "in need of peace" }} today. Can you share a fitting Psalm, Proverb, or Bible verse with me and talk it through?"
                            }
                            onAskCompanion(feelingPrompt)
                        }
                    ) {
                        Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Conversar Sobre Esto" else "Converse About This")
                    }
                }
            }
        } else {
            filteredEntries.forEach { entry ->
                LifeMomentCard(
                    entry = entry,
                    prefs = prefs,
                    isEs = isEs,
                    isSaved = savedKeys.contains("${BookmarkType.SCRIPTURE.name}:${entry.id}"),
                    speakingId = speakingId,
                    onSpeak = onSpeak,
                    onToggleBookmark = {
                        onToggleBookmark(
                            entry.id,
                            BookmarkType.SCRIPTURE,
                            "${entry.reference(isEs)} (${if (isEs) entry.feeling.shortTagEs else entry.feeling.shortTagEn})",
                            entry.speakerName(isEs)
                        )
                    },
                    onAskCompanion = onAskCompanion,
                    onReflectInJournal = onReflectInJournal
                )
            }
        }
    }
}

@Composable
private fun LifeMomentCard(
    entry: LifeMomentScriptureEntry,
    prefs: UserPreferencesState,
    isEs: Boolean,
    isSaved: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onToggleBookmark: () -> Unit,
    onAskCompanion: (String) -> Unit,
    onReflectInJournal: (scriptureRef: String, suggestedTitle: String) -> Unit
) {
    val ref = entry.reference(isEs)
    val verse = entry.verse(isEs)
    val speakerName = entry.speakerName(isEs)
    val speakerRole = entry.speakerRole(isEs)
    val commentary = entry.commentary(isEs)
    val gentleStep = entry.gentleStep(isEs)
    val feelingLabel = if (isEs) entry.feeling.labelEs else entry.feeling.labelEn
    val bookLabel = if (isEs) entry.bookKind.labelEs else entry.bookKind.labelEn

    val audioId = "life_moment_${entry.id}"
    val isSpeaking = speakingId == audioId

    val (accentColor, panelBg, speakerIcon) = when (entry.speakerGroup) {
        GuideSpeakerGroup.JESUS -> Triple(CandleGold, CandleGoldLight.copy(alpha = 0.50f), Icons.Rounded.WbSunny)
        GuideSpeakerGroup.MARY -> Triple(RoseMary, RoseMarySoft.copy(alpha = 0.55f), Icons.Rounded.Spa)
        GuideSpeakerGroup.JUAN_DIEGO -> Triple(OliveSage, OliveSageSoft.copy(alpha = 0.55f), Icons.Rounded.LocalFlorist)
        GuideSpeakerGroup.GARDEN_KID -> Triple(MaterialTheme.colorScheme.secondary, MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f), Icons.Rounded.ChildCare)
        GuideSpeakerGroup.ANGEL -> Triple(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), Icons.Rounded.AutoAwesome)
        GuideSpeakerGroup.SAINT -> Triple(MaterialTheme.colorScheme.tertiary, MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f), Icons.Rounded.MenuBook)
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.28f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("life_moment_card_${entry.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Top Pills + Bookmark
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.75f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = feelingLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = bookLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("bookmark_${entry.id}")
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (isSaved) {
                            if (isEs) "Quitar guardado" else "Remove bookmark"
                        } else {
                            if (isEs) "Guardar pasaje" else "Save passage"
                        },
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            // Scripture Reference & Illuminated Verse Box
            Surface(
                color = CandleGoldLight.copy(alpha = 0.42f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MenuBook,
                            contentDescription = null,
                            tint = CandleGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = ref,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        text = "“$verse”",
                        style = MaterialTheme.typography.bodyLarge,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Character / Saint / Angel / Kids Garden Reflection Panel
            Surface(
                color = panelBg,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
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
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.surface),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = speakerIcon,
                                    contentDescription = null,
                                    tint = accentColor,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = speakerName,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = speakerRole,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        IconButton(
                            onClick = {
                                val fullAudio = if (isEs) {
                                    "$ref. $verse Reflexión de $speakerName: $commentary"
                                } else {
                                    "$ref. $verse Reflection from $speakerName: $commentary"
                                }
                                onSpeak(
                                    audioId,
                                    fullAudio,
                                    entry.voiceProfile(prefs.jesusVoice, prefs.maryVoice)
                                )
                            },
                            modifier = Modifier.testTag("listen_${entry.id}")
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = if (isSpeaking) {
                                    if (isEs) "Detener audio" else "Stop audio"
                                } else {
                                    if (isEs) "Escuchar con la voz de $speakerName" else "Listen in $speakerName's voice"
                                },
                                tint = accentColor
                            )
                        }
                    }

                    Text(
                        text = commentary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(15.dp)
                        )
                        Text(
                            text = gentleStep,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Action Buttons: Converse Deeper + Save to Journal
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        val prompt = if (isEs) {
                            "Hoy me siento $feelingLabel. Leí $ref con la reflexión de $speakerName. ¿Pueden acompañarme y compartir más pasajes de la Biblia y consuelo sobre esto?"
                        } else {
                            "Right now I am feeling $feelingLabel. I just read $ref with $speakerName's reflection. Can you talk with me about this and share more helpful Scripture?"
                        }
                        onAskCompanion(prompt)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("converse_${entry.id}")
                ) {
                    Icon(Icons.Rounded.Forum, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "Conversar" else "Converse")
                }
                FilledTonalButton(
                    onClick = {
                        val title = if (isEs) "$feelingLabel — $ref" else "$feelingLabel — $ref"
                        onReflectInJournal(ref, title)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("journal_${entry.id}")
                ) {
                    Icon(Icons.Rounded.EditNote, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "Diario" else "Journal")
                }
            }
        }
    }
}
