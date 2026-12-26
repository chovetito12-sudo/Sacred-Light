package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ai.AiPrayerParameters
import com.example.data.ai.PrayerCircumstance
import com.example.data.ai.PrayerLengthTone
import com.example.data.ai.PrayerSourceBasis

private val quickScripturePicks = listOf(
    "Psalm 23",
    "Psalm 91",
    "Isaiah 41:10",
    "Philippians 4:6-7",
    "John 14:27",
    "Romans 8:28",
    "Matthew 11:28-30",
    "Proverbs 3:5-6"
)

private val quickSaintPicksEn = listOf(
    "St. Jude Thaddeus",
    "St. Francis of Assisi",
    "St. Padre Pio",
    "St. Rita of Cascia",
    "St. Joseph",
    "St. Teresa of Ávila",
    "St. Juan Diego",
    "St. Thérèse of Lisieux"
)

private val quickSaintPicksEs = listOf(
    "San Judas Tadeo",
    "San Francisco de Asís",
    "San Padre Pío",
    "Santa Rita de Casia",
    "San José",
    "Santa Teresa de Ávila",
    "San Juan Diego",
    "Santa Teresita del Niño Jesús"
)

/**
 * Interactive Custom AI Prayer Studio allowing users to specify exact
 * parameters—circumstance, life situation, specific petition, Sacred Source
 * (Directly Scripture, Saints' Stories, All Known Sources, Names of God /
 * El Elyon, Marian Liturgy, or Ecumenical), optional Bible Verse & Patron
 * Saint, and Prayer Tone/Length—to craft a one-of-a-kind prayer online or offline.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiPrayerStudioSheet(
    isEs: Boolean,
    isResponding: Boolean,
    onDismiss: () -> Unit,
    onCraftPrayer: (AiPrayerParameters) -> Unit
) {
    var circumstance by remember { mutableStateOf(PrayerCircumstance.PEACE_ANXIETY) }
    var customSituation by remember { mutableStateOf("") }
    var specificPetition by remember { mutableStateOf("") }
    var sourceBasis by remember { mutableStateOf(PrayerSourceBasis.ALL_SACRED_SOURCES) }
    var scriptureFocus by remember { mutableStateOf("") }
    var saintInspiration by remember { mutableStateOf("") }
    var lengthTone by remember { mutableStateOf(PrayerLengthTone.HEARTFELT_FULL) }
    var includeSaintStory by remember { mutableStateOf(true) }
    var includeScriptureCitations by remember { mutableStateOf(true) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp)
                .testTag("ai_prayer_studio_sheet"),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.VolunteerActivism,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Column {
                    Text(
                        text = if (isEs) "Estudio de Oración Única con IA" else "AI One-of-a-Kind Prayer Studio",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEs) {
                            "Crea una oración única según tu circunstancia, situación y petición—basada en la Escritura, historias de Santos y todas las fuentes sagradas."
                        } else {
                            "Craft a one-of-a-kind prayer tailored to your circumstance, situation & petition—grounded in Scripture, Saints' stories & all sacred sources."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 1. Circumstance
            Text(
                text = if (isEs) "1. Circunstancia o Necesidad" else "1. Circumstance or Life Season",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(PrayerCircumstance.entries) { item ->
                    FilterChip(
                        selected = circumstance == item,
                        onClick = { circumstance = item },
                        label = { Text(if (isEs) item.labelEs else item.labelEn) },
                        modifier = Modifier.testTag("prayer_studio_circumstance_${item.name.lowercase()}")
                    )
                }
            }

            // 2. Situation & Specific Petition
            Text(
                text = if (isEs) "2. Tu Situación y Petición Específica" else "2. Your Situation & Specific Petition",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            OutlinedTextField(
                value = customSituation,
                onValueChange = { if (it.length <= 400) customSituation = it },
                label = {
                    Text(
                        if (isEs) "Describe brevemente lo que estás viviendo (opcional)"
                        else "Describe your current situation (optional)"
                    )
                },
                placeholder = {
                    Text(
                        if (isEs) "ej. Mi madre tiene una cirugía mañana y estamos nerviosos…"
                        else "e.g., My mother has surgery tomorrow and our family feels anxious…"
                    )
                },
                minLines = 2,
                maxLines = 4,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("prayer_studio_situation_input")
            )
            OutlinedTextField(
                value = specificPetition,
                onValueChange = { if (it.length <= 400) specificPetition = it },
                label = {
                    Text(
                        if (isEs) "Tu petición o intención especial"
                        else "Your specific petition or intention"
                    )
                },
                placeholder = {
                    Text(
                        if (isEs) "ej. Pido sanación, paz para los médicos y fortaleza para nuestra familia"
                        else "e.g., Praying for gentle healing, skilled doctors, and deep family peace"
                    )
                },
                minLines = 2,
                maxLines = 4,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("prayer_studio_petition_input")
            )

            // 3. Source Basis
            Text(
                text = if (isEs) "3. Base Sagrada de la Oración" else "3. Sacred Source Foundation",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(PrayerSourceBasis.entries) { basis ->
                    FilterChip(
                        selected = sourceBasis == basis,
                        onClick = { sourceBasis = basis },
                        label = { Text(if (isEs) basis.labelEs else basis.labelEn) },
                        modifier = Modifier.testTag("prayer_studio_source_${basis.name.lowercase()}")
                    )
                }
            }
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isEs) sourceBasis.descriptionEs else sourceBasis.descriptionEn,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(10.dp)
                )
            }

            // 4. Optional Scripture Focus
            Text(
                text = if (isEs) "4. Versículo o Libro Bíblico (Opcional)" else "4. Scripture Focus (Optional)",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            OutlinedTextField(
                value = scriptureFocus,
                onValueChange = { if (it.length <= 120) scriptureFocus = it },
                label = {
                    Text(
                        if (isEs) "Cita bíblica deseada (ej. Salmo 91, Juan 14:27)"
                        else "Desired Scripture passage (e.g., Psalm 91, John 14:27)"
                    )
                },
                singleLine = true,
                leadingIcon = { Icon(Icons.Rounded.MenuBook, contentDescription = null) },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("prayer_studio_scripture_input")
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(quickScripturePicks) { ref ->
                    AssistChip(
                        onClick = { scriptureFocus = ref },
                        label = { Text(ref) }
                    )
                }
            }

            // 5. Optional Patron Saint Story
            Text(
                text = if (isEs) "5. Santo o Historia de Santo (Opcional)" else "5. Patron Saint & Story Inspiration (Optional)",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            OutlinedTextField(
                value = saintInspiration,
                onValueChange = { if (it.length <= 120) saintInspiration = it },
                label = {
                    Text(
                        if (isEs) "Santo, Beato o Mártir (ej. San Judas, Santa Rita, San Padre Pío)"
                        else "Saint, Blessed, or Martyr (e.g., St. Jude, St. Rita, St. Padre Pio)"
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("prayer_studio_saint_input")
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(if (isEs) quickSaintPicksEs else quickSaintPicksEn) { saint ->
                    AssistChip(
                        onClick = { saintInspiration = saint },
                        label = { Text(saint) }
                    )
                }
            }

            // 6. Length & Style + Toggles
            Text(
                text = if (isEs) "6. Estilo y Extensión" else "6. Prayer Style & Length",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(PrayerLengthTone.entries) { tone ->
                    FilterChip(
                        selected = lengthTone == tone,
                        onClick = { lengthTone = tone },
                        label = { Text(if (isEs) tone.labelEs else tone.labelEn) }
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isEs) "Incluir historia breve de un Santo" else "Weave in a Saint's life story",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = includeSaintStory,
                    onCheckedChange = { includeSaintStory = it }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isEs) "Incluir citas bíblicas exactas" else "Include exact Scripture citations",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = includeScriptureCitations,
                    onCheckedChange = { includeScriptureCitations = it }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (isEs) "Cancelar" else "Cancel")
                }
                Button(
                    enabled = !isResponding,
                    onClick = {
                        onCraftPrayer(
                            AiPrayerParameters(
                                circumstance = circumstance,
                                customSituation = customSituation.trim(),
                                specificPetition = specificPetition.trim(),
                                sourceBasis = sourceBasis,
                                scriptureFocus = scriptureFocus.trim(),
                                saintInspiration = saintInspiration.trim(),
                                lengthTone = lengthTone,
                                includeSaintStory = includeSaintStory,
                                includeScriptureCitations = includeScriptureCitations
                            )
                        )
                        onDismiss()
                    },
                    modifier = Modifier
                        .weight(1.4f)
                        .testTag("prayer_studio_craft_button")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "Crear Oración Única" else "Craft Unique Prayer")
                }
            }

            Spacer(Modifier.height(22.dp))
        }
    }
}
