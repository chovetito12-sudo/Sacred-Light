package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.HowToVote
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Poll
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.ThumbDown
import androidx.compose.material.icons.rounded.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.community.CommunityBoardRepository
import com.example.data.community.CommunitySuggestion
import com.example.data.community.PollVoteChoice
import com.example.data.community.SuggestionCategory
import com.example.data.community.SuggestionPollVote
import com.example.util.AppUpdateAndSupportHelper
import kotlinx.coroutines.launch

/**
 * Permanent pinned Feedback, Suggestions & Feature Petitions board with a live
 * per-suggestion community poll (1 vote per authenticated user, freely changeable).
 */
@Composable
fun PermanentFeedbackAndPollsView(
    suggestions: List<CommunitySuggestion>,
    myUid: String,
    repo: CommunityBoardRepository,
    isEs: Boolean,
    showBackHeader: Boolean,
    onBack: () -> Unit,
    onStartDirectChat: (otherUid: String, otherName: String) -> Unit,
    onNotice: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var titleDraft by remember { mutableStateOf("") }
    var bodyDraft by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(SuggestionCategory.NEW_FEATURE) }
    var filterCategory by remember { mutableStateOf<SuggestionCategory?>(null) }
    var notifyCreatorEmail by remember { mutableStateOf(true) }

    val visibleSuggestions = remember(suggestions, filterCategory) {
        if (filterCategory == null) suggestions
        else suggestions.filter { it.category == filterCategory!!.name }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Permanent Pinned Topic Header
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.72f)
            ),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.55f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("permanent_feedback_topic_header")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (showBackHeader) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("feedback_board_back_button")
                        ) {
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = if (isEs) "Volver al tablón" else "Back to Bulletin Board"
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.Rounded.PushPin,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(20.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isEs) "TEMA PERMANENTE • Sugerencias y Peticiones con Encuestas"
                            else "PERMANENT TOPIC • App Feedback, Suggestions & Feature Polls",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = if (isEs) "Propón nuevas funciones, oraciones, juegos, himnos o mejoras para Luz Sagrada. Cada petición incluye automáticamente su propia encuesta en vivo para que toda la comunidad vote."
                            else "Submit petitions and suggestions for new features, prayers, saints, games, hymns, or improvements to Sacred Light. Every suggestion automatically gets its own live community poll!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }
        }

        // Submit New Suggestion / Petition Composer
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("suggestion_composer_card")
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (isEs) "Proponer Nueva Sugerencia o Petición (Crea Encuesta Automática)"
                        else "Submit a Suggestion or Feature Petition (Auto-Creates Poll)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(SuggestionCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(if (isEs) cat.labelEs else cat.labelEn) },
                            modifier = Modifier.testTag("suggestion_category_${cat.name.lowercase()}")
                        )
                    }
                }

                OutlinedTextField(
                    value = titleDraft,
                    onValueChange = { titleDraft = it },
                    label = {
                        Text(
                            if (isEs) "Título de tu sugerencia (ej. Agregar modo canto gregoriano)"
                            else "Suggestion / Petition Title (e.g., Add Gregorian chant timer)"
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("suggestion_title_input")
                )

                OutlinedTextField(
                    value = bodyDraft,
                    onValueChange = { bodyDraft = it },
                    label = {
                        Text(
                            if (isEs) "Describe qué te gustaría agregar o mejorar en la app..."
                            else "Describe what you would love to see added or improved in Sacred Light..."
                        )
                    },
                    minLines = 2,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("suggestion_body_input")
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Email,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (isEs) "Notificar al creador por correo (${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL})"
                            else "Email creator alert (${AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL}) on submit",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = notifyCreatorEmail,
                        onCheckedChange = { notifyCreatorEmail = it },
                        modifier = Modifier.testTag("suggestion_notify_creator_email_switch")
                    )
                }

                Button(
                    onClick = {
                        val submittedTitle = titleDraft
                        val submittedBody = bodyDraft
                        val catLabel = if (isEs) selectedCategory.labelEs else selectedCategory.labelEn
                        scope.launch {
                            repo.createSuggestion(submittedTitle, submittedBody, selectedCategory, isEs)
                                .onSuccess {
                                    titleDraft = ""
                                    bodyDraft = ""
                                    onNotice(
                                        if (isEs) "✓ Sugerencia verificada y publicada con su encuesta en vivo."
                                        else "✓ Petition verified & published with a live community poll!",
                                        false
                                    )
                                    if (notifyCreatorEmail) {
                                        AppUpdateAndSupportHelper.notifyDeveloperOfSuggestion(
                                            context = context,
                                            title = submittedTitle,
                                            body = submittedBody,
                                            categoryLabel = catLabel,
                                            isEs = isEs
                                        )
                                    }
                                }
                                .onFailure { e ->
                                    onNotice(e.message ?: "Blocked by moderation.", true)
                                }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("suggestion_submit_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (isEs) "Verificar, Publicar y Notificar"
                        else "Auto-Check, Post Poll & Notify Creator"
                    )
                }
            }
        }

        // Category Filter Row
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            item {
                FilterChip(
                    selected = filterCategory == null,
                    onClick = { filterCategory = null },
                    label = { Text(if (isEs) "Todas (${suggestions.size})" else "All (${suggestions.size})") },
                    modifier = Modifier.testTag("suggestion_filter_all")
                )
            }
            items(SuggestionCategory.entries) { cat ->
                val count = suggestions.count { it.category == cat.name }
                FilterChip(
                    selected = filterCategory == cat,
                    onClick = { filterCategory = if (filterCategory == cat) null else cat },
                    label = { Text("${if (isEs) cat.labelEs else cat.labelEn} ($count)") }
                )
            }
        }

        if (visibleSuggestions.isEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = if (isEs) "Aún no hay peticiones en esta categoría."
                        else "No petitions in this category yet.",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = if (isEs) "¡Sé el primero en sugerir una nueva función, oración, juego o mejora para que la comunidad vote!"
                        else "Be the first to submit an idea or feature petition above so the community can vote on it!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        visibleSuggestions.forEach { suggestion ->
            SuggestionPollCard(
                suggestion = suggestion,
                myUid = myUid,
                repo = repo,
                isEs = isEs,
                onStartDirectChat = onStartDirectChat,
                onNotice = onNotice
            )
        }
    }
}

@Composable
private fun SuggestionPollCard(
    suggestion: CommunitySuggestion,
    myUid: String,
    repo: CommunityBoardRepository,
    isEs: Boolean,
    onStartDirectChat: (otherUid: String, otherName: String) -> Unit,
    onNotice: (String, Boolean) -> Unit
) {
    val scope = rememberCoroutineScope()
    var votes by remember(suggestion.id) { mutableStateOf<List<SuggestionPollVote>>(emptyList()) }
    var isVoting by remember(suggestion.id) { mutableStateOf(false) }

    LaunchedEffect(suggestion.id) {
        repo.observeSuggestionVotes(suggestion.id).collect { res ->
            res.onSuccess { votes = it }
        }
    }

    val cat = SuggestionCategory.entries.firstOrNull { it.name == suggestion.category }
        ?: SuggestionCategory.NEW_FEATURE
    val totalVotes = votes.size
    val myChoiceName = votes.firstOrNull { it.voterId == myUid }?.choice

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("suggestion_card_${suggestion.id}")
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
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = if (isEs) cat.labelEs else cat.labelEn,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(
                        imageVector = Icons.Rounded.Poll,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (isEs) "$totalVotes votos" else "$totalVotes vote${if (totalVotes == 1) "" else "s"}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (suggestion.authorId == myUid) {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    repo.deleteSuggestion(suggestion.id)
                                        .onSuccess {
                                            onNotice(
                                                if (isEs) "Sugerencia eliminada." else "Suggestion removed.",
                                                false
                                            )
                                        }
                                }
                            },
                            modifier = Modifier.testTag("delete_suggestion_${suggestion.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = if (isEs) "Eliminar sugerencia" else "Delete suggestion"
                            )
                        }
                    }
                }
            }

            Text(
                text = suggestion.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = suggestion.body,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Live Interactive Poll Options (1 vote per authenticated user, switchable anytime)
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.42f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.HowToVote,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isEs) "Encuesta de la Comunidad (Toca para votar o cambiar tu voto):"
                            else "Community Petition Poll (Tap to vote or change your vote):",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    PollVoteChoice.entries.forEach { choice ->
                        val count = votes.count { it.choice == choice.name }
                        val fraction = if (totalVotes > 0) count.toFloat() / totalVotes.toFloat() else 0f
                        val pct = (fraction * 100f).toInt()
                        val isSelected = myChoiceName == choice.name

                        val optionIcon = when (choice) {
                            PollVoteChoice.YES -> Icons.Rounded.ThumbUp
                            PollVoteChoice.MAYBE -> Icons.Rounded.Lightbulb
                            PollVoteChoice.NO -> Icons.Rounded.ThumbDown
                        }

                        Surface(
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
                                }
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable(enabled = !isVoting) {
                                    scope.launch {
                                        isVoting = true
                                        repo.castSuggestionVote(suggestion.id, choice)
                                            .onSuccess {
                                                onNotice(
                                                    if (isEs) "✓ Tu voto fue registrado: ${choice.labelEs}"
                                                    else "✓ Your poll vote was recorded: ${choice.labelEn}",
                                                    false
                                                )
                                            }
                                            .onFailure { e ->
                                                onNotice(e.message ?: "Could not submit vote.", true)
                                            }
                                        isVoting = false
                                    }
                                }
                                .testTag("poll_vote_${suggestion.id}_${choice.name.lowercase()}")
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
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
                                        Icon(
                                            imageVector = if (isSelected) Icons.Rounded.CheckCircle else optionIcon,
                                            contentDescription = null,
                                            tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = if (isEs) choice.labelEs else choice.labelEn,
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                            color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Text(
                                        text = "$pct% ($count)",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { fraction },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = when (choice) {
                                        PollVoteChoice.YES -> MaterialTheme.colorScheme.primary
                                        PollVoteChoice.MAYBE -> MaterialTheme.colorScheme.tertiary
                                        PollVoteChoice.NO -> MaterialTheme.colorScheme.secondary
                                    },
                                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            val cardContext = LocalContext.current
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${if (isEs) "Propuesto por" else "Petitioned by"} ${suggestion.authorName}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedButton(
                        onClick = {
                            AppUpdateAndSupportHelper.notifyDeveloperOfSuggestion(
                                context = cardContext,
                                title = suggestion.title,
                                body = suggestion.body,
                                categoryLabel = if (isEs) cat.labelEs else cat.labelEn,
                                isEs = isEs
                            )
                        },
                        modifier = Modifier.testTag("email_creator_suggestion_${suggestion.id}")
                    ) {
                        Icon(Icons.Rounded.Email, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isEs) "Enviar Correo" else "Email Alert")
                    }
                    if (suggestion.authorId != myUid) {
                        OutlinedButton(
                            onClick = { onStartDirectChat(suggestion.authorId, suggestion.authorName) }
                        ) {
                            Text(if (isEs) "Mensaje" else "Chat 1-on-1")
                        }
                    }
                }
            }
        }
    }
}
