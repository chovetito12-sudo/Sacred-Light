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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PersonSearch
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.CompanionMode
import com.example.data.offline.BibleInterpretationAuthorDossier
import com.example.data.offline.BibleTranslationAuthorDossier
import com.example.data.offline.OfflineBibleTranslationsAndInterpretationsHistoryData
import com.example.data.offline.WorldBibleEdition
import com.example.media.VoiceProfile

/**
 * Interactive 100% offline bilingual panel showcasing the FULL History, Authors/Translators,
 * Source Manuscripts, Philosophy & Scholars behind EVERY Bible Translation and EVERY
 * Interpretation Perspective in Sacred Light.
 */
@Composable
fun BibleTranslationsAndInterpretationsHistoryPanel(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCharacterLive: (CompanionMode, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var mode by remember { mutableIntStateOf(0) } // 0 = Translations & Authors, 1 = Interpretations & Scholars
    var query by remember { mutableStateOf("") }

    val translations = remember(query) {
        val q = query.trim()
        OfflineBibleTranslationsAndInterpretationsHistoryData.translationDossiers.filter { d ->
            q.isEmpty() ||
                d.code.contains(q, true) ||
                d.nameEn.contains(q, true) ||
                d.nameEs.contains(q, true) ||
                d.authorsAndTranslatorsEn.contains(q, true) ||
                d.authorsAndTranslatorsEs.contains(q, true) ||
                d.historyAndLegacyEn.contains(q, true) ||
                d.historyAndLegacyEs.contains(q, true)
        }
    }

    val interpretations = remember(query) {
        val q = query.trim()
        OfflineBibleTranslationsAndInterpretationsHistoryData.interpretationDossiers.filter { d ->
            q.isEmpty() ||
                d.titleEn.contains(q, true) ||
                d.titleEs.contains(q, true) ||
                d.keyAuthorsAndFathersEn.contains(q, true) ||
                d.keyAuthorsAndFathersEs.contains(q, true) ||
                d.fullHistoryEn.contains(q, true) ||
                d.fullHistoryEs.contains(q, true)
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("bible_translations_interpretations_history_panel"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.PersonSearch, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isEs) "Autores, Traductores e Historia de Cada Biblia e Interpretación" else "Authors, Translators & History of Every Bible & Interpretation",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = if (isEs) {
                        "Explora 100% sin conexión quién tradujo cada Biblia (KJV, Reina-Valera, Douay-Rheims, Torres Amat, Biblia del Oso, Vulgata, Septuaginta, Peshitta, Etíope 81, NIV, ESV, NABRE y más) y los Padres de la Iglesia, eruditos y métodos detrás de cada interpretación."
                    } else {
                        "Explore 100% offline who translated each Bible (KJV, WEB, ASV, Douay-Rheims, Reina-Valera, Torres Amat, Vulgate, Septuagint, Peshitta, Ethiopian 81, NIV, ESV, NABRE & more) plus the Church Fathers, scholars & reading methods behind every interpretation."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = mode == 0,
                onClick = { mode = 0 },
                label = {
                    Text(
                        if (isEs) "Traducciones y Autores (${OfflineBibleTranslationsAndInterpretationsHistoryData.translationDossiers.size})"
                        else "Translations & Authors (${OfflineBibleTranslationsAndInterpretationsHistoryData.translationDossiers.size})"
                    )
                },
                modifier = Modifier.weight(1f).testTag("bible_dossier_tab_translations")
            )
            FilterChip(
                selected = mode == 1,
                onClick = { mode = 1 },
                label = {
                    Text(
                        if (isEs) "Interpretaciones (${OfflineBibleTranslationsAndInterpretationsHistoryData.interpretationDossiers.size})"
                        else "Interpretations (${OfflineBibleTranslationsAndInterpretationsHistoryData.interpretationDossiers.size})"
                    )
                },
                modifier = Modifier.weight(1f).testTag("bible_dossier_tab_interpretations")
            )
        }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar traductor, autor, San Jerónimo, Casiodoro, Lutero, Lectio Divina..."
                    else "Search translator, author, St. Jerome, Tyndale, Luther, Lectio Divina..."
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar" else "Clear")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("bible_dossier_search")
        )

        if (mode == 0) {
            translations.forEach { d ->
                TranslationAuthorDossierCard(
                    dossier = d,
                    isEs = isEs,
                    speakingId = speakingId,
                    onSpeak = onSpeak,
                    onAskCharacterLive = onAskCharacterLive
                )
            }
        } else {
            interpretations.forEach { d ->
                InterpretationAuthorDossierCard(
                    dossier = d,
                    isEs = isEs,
                    speakingId = speakingId,
                    onSpeak = onSpeak,
                    onAskCharacterLive = onAskCharacterLive
                )
            }
        }
    }
}

@Composable
private fun TranslationAuthorDossierCard(
    dossier: BibleTranslationAuthorDossier,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCharacterLive: (CompanionMode, String) -> Unit
) {
    val audioId = "tr_dossier_${dossier.id}"
    val isSpeaking = speakingId == audioId
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("translation_dossier_${dossier.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.primary) {
                    Text(
                        text = dossier.code,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) dossier.nameEs else dossier.nameEn,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = dossier.yearAndOrigin,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            DossierFieldRow(
                label = if (isEs) "Autores y Traductores" else "Authors & Translators",
                value = if (isEs) dossier.authorsAndTranslatorsEs else dossier.authorsAndTranslatorsEn
            )
            DossierFieldRow(
                label = if (isEs) "Manuscritos Fuente" else "Source Manuscripts",
                value = if (isEs) dossier.sourceManuscriptsEs else dossier.sourceManuscriptsEn
            )
            DossierFieldRow(
                label = if (isEs) "Filosofía de Traducción" else "Translation Philosophy",
                value = if (isEs) dossier.philosophyEs else dossier.philosophyEn
            )
            DossierFieldRow(
                label = if (isEs) "Historia y Legado" else "Full History & Legacy",
                value = if (isEs) dossier.historyAndLegacyEs else dossier.historyAndLegacyEn
            )
            DossierFieldRow(
                label = if (isEs) "Canon" else "Canon Scope",
                value = if (isEs) dossier.canonScopeEs else dossier.canonScopeEn
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(
                    onClick = {
                        val txt = if (isEs) {
                            "${dossier.nameEs}. ${dossier.yearAndOrigin}. Autores y traductores: ${dossier.authorsAndTranslatorsEs}. Historia y legado: ${dossier.historyAndLegacyEs}"
                        } else {
                            "${dossier.nameEn}. ${dossier.yearAndOrigin}. Authors and translators: ${dossier.authorsAndTranslatorsEn}. History and legacy: ${dossier.historyAndLegacyEn}"
                        }
                        onSpeak(audioId, txt, VoiceProfile.Narrator)
                    },
                    modifier = Modifier.testTag("tr_dossier_speak_${dossier.id}")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                }
                OutlinedButton(
                    onClick = {
                        val q = if (isEs) {
                            "Cuéntame más sobre los traductores y la historia de ${dossier.nameEs}."
                        } else {
                            "Tell me more about the translators and history of ${dossier.nameEn}."
                        }
                        onAskCharacterLive(CompanionMode.JESUS, q)
                    }
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(5.dp))
                    Text(if (isEs) "Preguntar" else "Ask Guide")
                }
            }
        }
    }
}

@Composable
private fun InterpretationAuthorDossierCard(
    dossier: BibleInterpretationAuthorDossier,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCharacterLive: (CompanionMode, String) -> Unit
) {
    val audioId = "int_dossier_${dossier.id}"
    val isSpeaking = speakingId == audioId
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("interpretation_dossier_${dossier.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Rounded.HistoryEdu, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) dossier.titleEs else dossier.titleEn,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = dossier.eraAndOrigin,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            DossierFieldRow(
                label = if (isEs) "Autores Clave, Padres y Eruditos" else "Key Authors, Church Fathers & Scholars",
                value = if (isEs) dossier.keyAuthorsAndFathersEs else dossier.keyAuthorsAndFathersEn
            )
            DossierFieldRow(
                label = if (isEs) "Método de Interpretación" else "Interpretation Method",
                value = if (isEs) dossier.methodEs else dossier.methodEn
            )
            DossierFieldRow(
                label = if (isEs) "Historia Completa" else "Historical Background",
                value = if (isEs) dossier.fullHistoryEs else dossier.fullHistoryEn
            )
            DossierFieldRow(
                label = if (isEs) "Cómo Leer con Esta Perspectiva" else "How to Read With This Lens",
                value = if (isEs) dossier.howToReadEs else dossier.howToReadEn
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(
                    onClick = {
                        val txt = if (isEs) {
                            "${dossier.titleEs}. Autores clave: ${dossier.keyAuthorsAndFathersEs}. Método: ${dossier.methodEs}. Historia: ${dossier.fullHistoryEs}"
                        } else {
                            "${dossier.titleEn}. Key authors: ${dossier.keyAuthorsAndFathersEn}. Method: ${dossier.methodEn}. History: ${dossier.fullHistoryEn}"
                        }
                        onSpeak(audioId, txt, VoiceProfile.Narrator)
                    },
                    modifier = Modifier.testTag("int_dossier_speak_${dossier.id}")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Escuchar" else "Listen"))
                }
                OutlinedButton(
                    onClick = {
                        val q = if (isEs) {
                            "Explícame cómo aplicar la perspectiva ${dossier.titleEs} al leer el Evangelio hoy."
                        } else {
                            "Explain how to apply the ${dossier.titleEn} perspective when reading the Gospel today."
                        }
                        onAskCharacterLive(CompanionMode.JESUS, q)
                    }
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(5.dp))
                    Text(if (isEs) "Preguntar" else "Ask Guide")
                }
            }
        }
    }
}

@Composable
private fun DossierFieldRow(label: String, value: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

/**
 * Compact inline Authors, Source Manuscripts & History card embedded right inside
 * EVERY expanded [WorldBibleEdition] card across all 229 World Bibles!
 */
@Composable
fun InlineBibleTranslationHistoryBox(
    edition: WorldBibleEdition,
    isEs: Boolean,
    modifier: Modifier = Modifier
) {
    val dossier = remember(edition.id) {
        OfflineBibleTranslationsAndInterpretationsHistoryData.resolveDossierForWorldEdition(edition)
    }
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("inline_bible_history_${edition.id}")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = if (isEs) "Historia, Autores y Manuscritos (${dossier.code})" else "Translators, Manuscripts & History (${dossier.code})",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
            Text(
                text = "${if (isEs) "Autores / Traductores: " else "Authors / Translators: "}${if (isEs) dossier.authorsAndTranslatorsEs else dossier.authorsAndTranslatorsEn}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
            Text(
                text = "${if (isEs) "Manuscritos: " else "Manuscripts: "}${if (isEs) dossier.sourceManuscriptsEs else dossier.sourceManuscriptsEn}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Text(
                text = "${if (isEs) "Historia: " else "History: "}${if (isEs) dossier.historyAndLegacyEs else dossier.historyAndLegacyEn}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}
