package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Stop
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.ui.platform.LocalContext
import com.example.R
import com.example.data.model.PrayerCategory
import com.example.data.model.RosaryMysterySet
import com.example.data.model.UserPreferencesState
import com.example.data.offline.OfflineConsecrationsAndFullRosariesData
import com.example.data.offline.OfflinePrayersAndRosaryData
import com.example.data.offline.UniqueSacredArtworkResolver
import com.example.media.SacredMusicTrack
import com.example.media.VoiceProfile
import com.example.ui.theme.CandleGold
import com.example.ui.theme.CandleGoldLight
import com.example.ui.theme.RoseMary
import com.example.ui.theme.RoseMarySoft

@Composable
fun PrayersRosaryNovenaContent(
    prefs: UserPreferencesState,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var subMode by remember { mutableIntStateOf(0) } // 0 = Prayers, 1 = Holy Rosary & Chaplets, 2 = 9-Day Novenas, 3 = All Consecrations, 4 = Latin Treasury
    var globalOriginalLanguage by remember { mutableStateOf(false) }
    val prayerCount = OfflinePrayersAndRosaryData.prayers.size
    val novenaCount = OfflinePrayersAndRosaryData.novenas.size
    val consecrationCount = OfflineConsecrationsAndFullRosariesData.allConsecrations.size

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        OriginalLanguageGlobalToggleBar(
            enabled = globalOriginalLanguage,
            onToggle = { globalOriginalLanguage = it },
            isEs = isEs
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = subMode == 0,
                    onClick = { subMode = 0 },
                    label = {
                        Text(
                            if (isEs) "Oraciones ($prayerCount)" else "Prayers ($prayerCount)"
                        )
                    },
                    leadingIcon = { Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("prayers_subtab_prayers")
                )
            }
            item {
                FilterChip(
                    selected = subMode == 1,
                    onClick = { subMode = 1 },
                    label = { Text(if (isEs) "Rosarios y Coronillas" else "Rosaries & Chaplets") },
                    leadingIcon = { Icon(Icons.Rounded.Spa, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("prayers_subtab_rosary")
                )
            }
            item {
                FilterChip(
                    selected = subMode == 2,
                    onClick = { subMode = 2 },
                    label = { Text(if (isEs) "Novenas ($novenaCount)" else "9-Day Novenas ($novenaCount)") },
                    leadingIcon = { Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("prayers_subtab_novenas")
                )
            }
            item {
                FilterChip(
                    selected = subMode == 3,
                    onClick = { subMode = 3 },
                    label = { Text(if (isEs) "Consagraciones ($consecrationCount)" else "Consecrations ($consecrationCount)") },
                    leadingIcon = { Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("prayers_subtab_consecrations")
                )
            }
            item {
                FilterChip(
                    selected = subMode == 4,
                    onClick = { subMode = 4 },
                    label = { Text(if (isEs) "Tesoro en Latín (6 Consagr.)" else "Latin Treasury (6 Consecr.)") },
                    leadingIcon = { Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("prayers_subtab_latin_treasury")
                )
            }
        }

        CompactMoodMusicBar(
            recommendedTrack = when (subMode) {
                1 -> SacredMusicTrack.MARIAN_LULLABY
                2 -> SacredMusicTrack.CATHEDRAL_CHORALE
                3, 4 -> SacredMusicTrack.MARIAN_LULLABY
                else -> SacredMusicTrack.DAWN_HARP
            },
            isEs = isEs
        )

        when (subMode) {
            0 -> PrayersLibraryList(
                isEs = isEs,
                globalOriginalLanguage = globalOriginalLanguage,
                speakingId = speakingId,
                onSpeak = onSpeak
            )
            1 -> InteractiveRosaryCompanion(
                prefs = prefs,
                isEs = isEs,
                globalOriginalLanguage = globalOriginalLanguage,
                speakingId = speakingId,
                onSpeak = onSpeak
            )
            2 -> InteractiveNovenasList(
                prefs = prefs,
                isEs = isEs,
                globalOriginalLanguage = globalOriginalLanguage,
                speakingId = speakingId,
                onSpeak = onSpeak
            )
            3 -> ConsecrationsLibrarySection(
                isEs = isEs,
                globalOriginalLanguage = globalOriginalLanguage,
                speakingId = speakingId,
                onSpeak = onSpeak
            )
            else -> LatinPrayersTreasurySubTab(
                isEs = isEs,
                speakingId = speakingId,
                onSpeak = onSpeak
            )
        }
    }
}

@Composable
private fun InteractiveRosaryCompanion(
    prefs: UserPreferencesState,
    isEs: Boolean,
    globalOriginalLanguage: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit
) {
    var selectedSet by remember { mutableStateOf(RosaryMysterySet.JOYFUL) }
    var decadeIndex by remember(selectedSet) { mutableIntStateOf(0) } // 0..4
    var beadStep by remember(selectedSet, decadeIndex) { mutableIntStateOf(0) } // 0=Our Father, 1..10=Hail Mary, 11=Glory Be

    val mysteries = remember(selectedSet) {
        OfflinePrayersAndRosaryData.rosaryMysteries.filter { it.set == selectedSet }
    }
    val currentMystery = mysteries[decadeIndex]
    val mysteryTitle = if (isEs) currentMystery.titleEs else currentMystery.titleEn
    val fruitLabel = if (isEs) currentMystery.fruitEs else currentMystery.fruitEn
    val reflection = if (isEs) currentMystery.reflectionEs else currentMystery.reflectionEn

    val ourFather = OfflinePrayersAndRosaryData.prayers.first { it.id == "pr_our_father" }
    val hailMary = OfflinePrayersAndRosaryData.prayers.first { it.id == "pr_hail_mary" }
    val gloryBe = OfflinePrayersAndRosaryData.prayers.first { it.id == "pr_glory_be" }

    val activeBeadTitle = when (beadStep) {
        0 -> if (isEs) "Padre Nuestro (Cuenta Grande)" else "Our Father (Opening Bead)"
        in 1..10 -> if (isEs) "Ave María $beadStep de 10" else "Hail Mary $beadStep of 10"
        else -> if (isEs) "Gloria al Padre" else "Glory Be"
    }
    val activePrayerBody = when (beadStep) {
        0 -> if (isEs) ourFather.bodyEs else ourFather.bodyEn
        in 1..10 -> if (isEs) hailMary.bodyEs else hailMary.bodyEn
        else -> if (isEs) gloryBe.bodyEs else gloryBe.bodyEn
    }

    val context = LocalContext.current
    var showFullscreenRosary by remember { mutableStateOf(false) }
    val beadArtUri = remember(selectedSet, decadeIndex, beadStep) {
        UniqueSacredArtworkResolver.uniqueArtForRosaryBead(context, selectedSet, decadeIndex, beadStep)
    }
    val beadMeditationCue = remember(selectedSet, decadeIndex, beadStep, isEs) {
        UniqueSacredArtworkResolver.rosaryBeadMeditationCue(selectedSet, decadeIndex, beadStep, isEs)
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(RosaryMysterySet.entries) { set ->
                FilterChip(
                    selected = selectedSet == set,
                    onClick = { selectedSet = set },
                    label = { Text(if (isEs) set.titleEs else set.titleEn) },
                    modifier = Modifier.testTag("rosary_set_${set.name.lowercase()}")
                )
            }
        }

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    BundledOfflineAssetImage(
                        imageUriOrPath = beadArtUri,
                        fallbackDrawableRes = R.drawable.img_classical_guadalupe_roses_1798052163654,
                        contentDescription = "$mysteryTitle — $activeBeadTitle",
                        contentScale = ContentScale.Crop,
                        enableFullscreenOnClick = true,
                        fullscreenTitle = "${decadeIndex + 1}. $mysteryTitle — $activeBeadTitle",
                        fullscreenSubtitle = beadMeditationCue,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(176.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .testTag("rosary_bead_artwork_image")
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = if (isEs) {
                                "$activeBeadTitle • Arte ${beadStep + 1}/12 • Toca para ampliar"
                            } else {
                                "$activeBeadTitle • Bead Art ${beadStep + 1}/12 • Tap to Zoom"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
                Text(
                    text = beadMeditationCue,
                    style = MaterialTheme.typography.labelMedium,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.secondary
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${if (isEs) selectedSet.titleEs else selectedSet.titleEn} • ${if (isEs) selectedSet.daysEs else selectedSet.daysEn}",
                            style = MaterialTheme.typography.labelMedium,
                            color = RoseMary
                        )
                        Text(
                            text = "${decadeIndex + 1}. $mysteryTitle",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${currentMystery.scriptureRef} • ${if (isEs) "Fruto: $fruitLabel" else "Fruit: $fruitLabel"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    val audioId = "rosary_${selectedSet.name}_$decadeIndex"
                    val isSpeaking = speakingId == audioId
                    IconButton(
                        onClick = {
                            val full = "$mysteryTitle. $reflection $activePrayerBody"
                            onSpeak(audioId, full, VoiceProfile.Mary(prefs.maryVoice))
                        },
                        modifier = Modifier.testTag("rosary_listen_button")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isSpeaking) "Stop" else "Listen",
                            tint = RoseMary
                        )
                    }
                }

                // Decade Selector (1 to 5)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    mysteries.forEachIndexed { idx, _ ->
                        val active = idx == decadeIndex
                        Surface(
                            color = if (active) RoseMary else RoseMarySoft,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .clickable { decadeIndex = idx }
                        ) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                color = if (active) MaterialTheme.colorScheme.onPrimary else RoseMary,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp)
                            )
                        }
                    }
                }

                Text(
                    text = reflection,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Interactive Visual Rosary Decade Beads (1 Our Father + 10 Hail Marys + 1 Glory Be)
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = activeBeadTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    LazyRow(
                        contentPadding = PaddingValues(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        items((0..11).toList()) { step ->
                            val isLarge = step == 0 || step == 11
                            val isCompleted = step < beadStep
                            val isCurrent = step == beadStep
                            val beadColor = when {
                                isCurrent -> RoseMary
                                isCompleted -> CandleGold
                                isLarge -> MaterialTheme.colorScheme.primaryContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .size(if (isLarge) 34.dp else 28.dp)
                                    .clip(CircleShape)
                                    .background(beadColor)
                                    .clickable { beadStep = step }
                            ) {
                                Text(
                                    text = when (step) {
                                        0 -> if (isEs) "P" else "F"
                                        11 -> "G"
                                        else -> "$step"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isCurrent || isCompleted) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                Surface(
                    color = CandleGoldLight.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = activePrayerBody,
                        style = MaterialTheme.typography.bodyMedium,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(14.dp)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { beadStep = 0 },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (isEs) "Reiniciar Decena" else "Reset Decade")
                    }
                    Button(
                        onClick = {
                            if (beadStep < 11) {
                                beadStep += 1
                            } else {
                                beadStep = 0
                                decadeIndex = (decadeIndex + 1) % mysteries.size
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("rosary_next_bead_button")
                    ) {
                        Text(
                            if (beadStep < 11) {
                                if (isEs) "Siguiente Cuenta" else "Next Bead"
                            } else {
                                if (isEs) "Siguiente Misterio" else "Next Mystery"
                            }
                        )
                        Spacer(Modifier.width(4.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
                val activeBeadKey = when (beadStep) {
                    0 -> "pr_our_father"
                    in 1..10 -> "pr_hail_mary"
                    else -> "pr_glory_be"
                }
                OriginalLanguagePerCardSection(
                    itemId = "rosary_bead_${selectedSet.name}_${decadeIndex}_$beadStep",
                    titleEn = "$activeBeadKey ${currentMystery.titleEn}",
                    titleEs = currentMystery.titleEs,
                    categoryHint = activeBeadKey,
                    globalOriginalEnabled = globalOriginalLanguage,
                    isEs = isEs,
                    speakingId = speakingId,
                    onSpeak = onSpeak
                )
                OutlinedButton(
                    onClick = { showFullscreenRosary = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("rosary_fullscreen_reader_button")
                ) {
                    Icon(Icons.Rounded.Fullscreen, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEs) "Pantalla Completa / Letra Grande" else "Full Screen / Large Font")
                }
            }
        }

        if (showFullscreenRosary) {
            val audioId = "rosary_${selectedSet.name}_$decadeIndex"
            val activeBeadKey = when (beadStep) {
                0 -> "pr_our_father"
                in 1..10 -> "pr_hail_mary"
                else -> "pr_glory_be"
            }
            FullscreenPrayerReaderDialog(
                title = "${decadeIndex + 1}. $mysteryTitle",
                subtitle = "${if (isEs) selectedSet.titleEs else selectedSet.titleEn} • ${currentMystery.scriptureRef} • $activeBeadTitle",
                bodyText = "$beadMeditationCue\n\n$reflection\n\n$activeBeadTitle:\n$activePrayerBody",
                artworkUri = beadArtUri,
                fallbackArtworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654,
                isEs = isEs,
                isSpeaking = speakingId == audioId,
                onToggleSpeak = {
                    onSpeak(audioId, "$mysteryTitle. $reflection $activePrayerBody", VoiceProfile.Mary(prefs.maryVoice))
                },
                onDismiss = { showFullscreenRosary = false },
                extraNote = if (isEs) "Fruto del Misterio: $fruitLabel" else "Fruit of the Mystery: $fruitLabel",
                originalLanguageContent = {
                    OriginalLanguagePerCardSection(
                        itemId = "rosary_modal_${selectedSet.name}_${decadeIndex}_$beadStep",
                        titleEn = "$activeBeadKey ${currentMystery.titleEn}",
                        titleEs = currentMystery.titleEs,
                        categoryHint = activeBeadKey,
                        globalOriginalEnabled = globalOriginalLanguage,
                        isEs = isEs,
                        speakingId = speakingId,
                        onSpeak = onSpeak
                    )
                }
            )
        }

        FullRosaryGuideAndChapletsPanel(
            isEs = isEs,
            globalOriginalLanguage = globalOriginalLanguage,
            speakingId = speakingId,
            onSpeak = onSpeak
        )
    }
}

@Composable
private fun InteractiveNovenasList(
    prefs: UserPreferencesState,
    isEs: Boolean,
    globalOriginalLanguage: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var filterMode by remember { mutableIntStateOf(0) } // 0 = All, 1 = Classic/Well-Known, 2 = Lesser-Known / Hidden Gems
    val allNovenas = OfflinePrayersAndRosaryData.novenas
    val classicCount = remember(allNovenas) { allNovenas.count { !it.isLesserKnown } }
    val hiddenCount = remember(allNovenas) { allNovenas.count { it.isLesserKnown } }

    val filteredNovenas = remember(searchQuery, filterMode, isEs, allNovenas) {
        val q = searchQuery.trim()
        allNovenas.filter { n ->
            val matchesFilter = when (filterMode) {
                1 -> !n.isLesserKnown
                2 -> n.isLesserKnown
                else -> true
            }
            val matchesQuery = q.isEmpty() ||
                n.titleEn.contains(q, ignoreCase = true) ||
                n.titleEs.contains(q, ignoreCase = true) ||
                n.patronEn.contains(q, ignoreCase = true) ||
                n.patronEs.contains(q, ignoreCase = true) ||
                n.overviewEn.contains(q, ignoreCase = true) ||
                n.overviewEs.contains(q, ignoreCase = true) ||
                n.feastDayEn.contains(q, ignoreCase = true) ||
                n.feastDayEs.contains(q, ignoreCase = true)
            matchesFilter && matchesQuery
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        FullNovenaInstructionsBanner(
            isEs = isEs,
            speakingId = speakingId,
            onSpeak = onSpeak
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar entre ${allNovenas.size} novenas conocidas y menos conocidas (ej. San Expedito, Santa Dimpna, Guadalupe)..."
                    else "Search ${allNovenas.size} known & hidden-gem novenas (e.g., Expeditus, Dymphna, Guadalupe, healing)..."
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar" else "Clear")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("novenas_search_input")
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = filterMode == 0,
                    onClick = { filterMode = 0 },
                    label = { Text(if (isEs) "Todas (${allNovenas.size})" else "All (${allNovenas.size})") },
                    modifier = Modifier.testTag("novena_filter_all")
                )
            }
            item {
                FilterChip(
                    selected = filterMode == 1,
                    onClick = { filterMode = 1 },
                    label = { Text(if (isEs) "Clásicas ($classicCount)" else "Well-Known Classics ($classicCount)") },
                    modifier = Modifier.testTag("novena_filter_classic")
                )
            }
            item {
                FilterChip(
                    selected = filterMode == 2,
                    onClick = { filterMode = 2 },
                    label = { Text(if (isEs) "Joyas Poco Conocidas ($hiddenCount)" else "Lesser-Known Gems ($hiddenCount)") },
                    modifier = Modifier.testTag("novena_filter_hidden")
                )
            }
        }

        Text(
            text = if (isEs) "Mostrando ${filteredNovenas.size} de ${allNovenas.size} novenas completas de 9 días (100% sin conexión)"
            else "Showing ${filteredNovenas.size} of ${allNovenas.size} complete 9-day novenas (100% offline)",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.secondary
        )

        val novenaContext = LocalContext.current
        filteredNovenas.forEach { novena ->
            var selectedDay by remember(novena.id) { mutableIntStateOf(0) } // 0..8
            var showFullscreenNovena by remember(novena.id) { mutableStateOf(false) }
            val title = if (isEs) novena.titleEs else novena.titleEn
            val patron = if (isEs) novena.patronEs else novena.patronEn
            val overview = if (isEs) novena.overviewEs else novena.overviewEn
            val intentions = if (isEs) novena.dailyIntentionsEs else novena.dailyIntentionsEn
            val closing = if (isEs) novena.closingPrayerEs else novena.closingPrayerEn
            val feastDay = if (isEs) novena.feastDayEs else novena.feastDayEn
            val uniqueNovenaUri = remember(novena.id) {
                UniqueSacredArtworkResolver.uniqueArtForNovena(
                    context = novenaContext,
                    novenaId = novena.id,
                    titleEn = novena.titleEn,
                    patronEn = novena.patronEn
                )
            }
            val novenaDayArtUri = remember(novena.id, selectedDay) {
                UniqueSacredArtworkResolver.uniqueArtForNovenaDay(
                    context = novenaContext,
                    novenaId = novena.id,
                    dayIndex = selectedDay,
                    titleEn = novena.titleEn,
                    patronEn = novena.patronEn
                )
            }
            val thumbRes = if (novena.artworkRes != 0) novena.artworkRes else when {
                novena.id.contains("guadalupe") || novena.id.contains("mary") || novena.id.contains("lady") || novena.id.contains("fatima") || novena.id.contains("lourdes") || novena.id.contains("carmel") || novena.id.contains("knot") -> R.drawable.img_classical_guadalupe_roses_1798052163654
                novena.id.contains("francis") || novena.id.contains("earth") || novena.id.contains("isidore") || novena.id.contains("fiacre") -> R.drawable.img_saint_francis_assisi
                novena.id.contains("joseph") -> R.drawable.img_story_nativity_bethlehem_1798067957102
                novena.id.contains("therese") -> R.drawable.img_saint_therese_roses
                novena.id.contains("michael") || novena.id.contains("angel") || novena.id.contains("raphael") -> R.drawable.img_saint_michael_archangel
                novena.id.contains("heart") || novena.id.contains("mercy") || novena.id.contains("infant") || novena.id.contains("jesus") -> R.drawable.img_classical_good_shepherd_1798037955611
                else -> R.drawable.img_hero_sanctuary_1798035482719
            }
            val audioId = "novena_${novena.id}_$selectedDay"
            val isSpeaking = speakingId == audioId

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("novena_card_${novena.id}")
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = uniqueNovenaUri,
                            fallbackDrawableRes = thumbRes,
                            contentDescription = title,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = title,
                            fullscreenSubtitle = patron,
                            modifier = Modifier
                                .size(68.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = if (novena.isLesserKnown) {
                                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.85f)
                                    } else {
                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f)
                                    },
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = if (novena.isLesserKnown) {
                                            if (isEs) "Joya Poco Conocida" else "Hidden Gem"
                                        } else {
                                            if (isEs) "Novena Clásica" else "Classic Novena"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (novena.isLesserKnown) {
                                            MaterialTheme.colorScheme.onTertiaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.onPrimaryContainer
                                        },
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                if (feastDay.isNotBlank()) {
                                    Text(
                                        text = feastDay,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = patron,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        FilledTonalButton(
                            onClick = {
                                val profile = if (novena.id == "nov_guadalupe") {
                                    VoiceProfile.Mary(prefs.maryVoice)
                                } else {
                                    VoiceProfile.Narrator
                                }
                                onSpeak(audioId, "$title. ${intentions[selectedDay]} $closing", profile)
                            }
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (isSpeaking) (if (isEs) "Detener" else "Stop") else (if (isEs) "Orar" else "Pray"))
                        }
                    }

                    Text(
                        text = overview,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items((0 until 9).toList()) { dayIdx ->
                            FilterChip(
                                selected = selectedDay == dayIdx,
                                onClick = { selectedDay = dayIdx },
                                label = { Text(if (isEs) "Día ${dayIdx + 1}" else "Day ${dayIdx + 1}") }
                            )
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                BundledOfflineAssetImage(
                                    imageUriOrPath = novenaDayArtUri,
                                    fallbackDrawableRes = thumbRes,
                                    contentDescription = "$title — ${if (isEs) "Día ${selectedDay + 1}" else "Day ${selectedDay + 1}"}",
                                    contentScale = ContentScale.Crop,
                                    enableFullscreenOnClick = true,
                                    fullscreenTitle = "$title — ${if (isEs) "Día ${selectedDay + 1} de 9" else "Day ${selectedDay + 1} of 9"}",
                                    fullscreenSubtitle = intentions[selectedDay],
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(142.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .testTag("novena_day_art_${novena.id}_${selectedDay + 1}")
                                )
                                Surface(
                                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(8.dp)
                                ) {
                                    Text(
                                        text = if (isEs) "Día ${selectedDay + 1} de 9 • Arte único • Toca para ampliar" else "Day ${selectedDay + 1} of 9 • Unique Art • Tap to Zoom",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Text(
                                text = intentions[selectedDay],
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = closing,
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    NovenaCompleteDailyPrayersDrawer(
                        novenaId = novena.id,
                        dayNumber = selectedDay + 1,
                        dayIntention = intentions[selectedDay],
                        closingPrayer = closing,
                        isEs = isEs,
                        speakingId = speakingId,
                        onSpeak = onSpeak
                    )

                    OriginalLanguagePerCardSection(
                        itemId = "novena_${novena.id}",
                        titleEn = novena.titleEn,
                        titleEs = novena.titleEs,
                        categoryHint = novena.patronEn,
                        globalOriginalEnabled = globalOriginalLanguage,
                        isEs = isEs,
                        speakingId = speakingId,
                        onSpeak = onSpeak
                    )

                    OutlinedButton(
                        onClick = { showFullscreenNovena = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("novena_fullscreen_reader_${novena.id}")
                    ) {
                        Icon(Icons.Rounded.Fullscreen, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Pantalla Completa / Letra Grande (Día ${selectedDay + 1})" else "Full Screen / Large Font (Day ${selectedDay + 1})")
                    }
                }
            }

            if (showFullscreenNovena) {
                val vocal = if (isEs) OfflineConsecrationsAndFullRosariesData.coreVocalPrayersFullEs else OfflineConsecrationsAndFullRosariesData.coreVocalPrayersFullEn
                val fullText = "${intentions[selectedDay]}\n\n$closing\n\n$vocal"
                FullscreenPrayerReaderDialog(
                    title = "$title — ${if (isEs) "Día ${selectedDay + 1}" else "Day ${selectedDay + 1}"}",
                    subtitle = "$patron${if (feastDay.isNotBlank()) " • $feastDay" else ""}",
                    bodyText = fullText,
                    artworkUri = novenaDayArtUri ?: uniqueNovenaUri,
                    fallbackArtworkRes = thumbRes,
                    isEs = isEs,
                    isSpeaking = isSpeaking,
                    onToggleSpeak = {
                        val profile = if (novena.id == "nov_guadalupe") {
                            VoiceProfile.Mary(prefs.maryVoice)
                        } else {
                            VoiceProfile.Narrator
                        }
                        onSpeak(audioId, "$title. ${intentions[selectedDay]} $closing", profile)
                    },
                    onDismiss = { showFullscreenNovena = false },
                    extraNote = overview
                )
            }
        }
    }
}

@Composable
private fun PrayersLibraryList(
    isEs: Boolean,
    globalOriginalLanguage: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit
) {
    var selectedCategory by remember { mutableStateOf<PrayerCategory?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    val filtered = remember(selectedCategory, searchQuery, isEs) {
        val q = searchQuery.trim()
        OfflinePrayersAndRosaryData.prayers.filter { prayer ->
            val matchesCat = selectedCategory == null || prayer.category == selectedCategory
            val matchesQ = q.isEmpty() ||
                prayer.titleEn.contains(q, ignoreCase = true) ||
                prayer.titleEs.contains(q, ignoreCase = true) ||
                prayer.originEn.contains(q, ignoreCase = true) ||
                prayer.originEs.contains(q, ignoreCase = true) ||
                prayer.bodyEn.contains(q, ignoreCase = true) ||
                prayer.bodyEs.contains(q, ignoreCase = true)
            matchesCat && matchesQ
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    if (isEs) "Buscar entre ${OfflinePrayersAndRosaryData.prayers.size} oraciones (ej. María, San Miguel, paz, sanación)..."
                    else "Search ${OfflinePrayersAndRosaryData.prayers.size} prayers (e.g., Mary, St. Michael, peace, healing)..."
                )
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = if (isEs) "Limpiar" else "Clear")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("prayers_search_input")
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text(if (isEs) "Todas (${OfflinePrayersAndRosaryData.prayers.size})" else "All (${OfflinePrayersAndRosaryData.prayers.size})") }
                )
            }
            items(PrayerCategory.entries) { cat ->
                val catCount = OfflinePrayersAndRosaryData.prayers.count { it.category == cat }
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                    label = { Text("${if (isEs) cat.labelEs else cat.labelEn} ($catCount)") }
                )
            }
        }

        Text(
            text = if (isEs) "Mostrando ${filtered.size} de ${OfflinePrayersAndRosaryData.prayers.size} oraciones sin conexión"
            else "Showing ${filtered.size} of ${OfflinePrayersAndRosaryData.prayers.size} offline prayers",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.secondary
        )

        val prayerContext = LocalContext.current
        filtered.forEach { prayer ->
            var showFullscreenPrayer by remember(prayer.id) { mutableStateOf(false) }
            val title = if (isEs) prayer.titleEs else prayer.titleEn
            val origin = if (isEs) prayer.originEs else prayer.originEn
            val body = if (isEs) prayer.bodyEs else prayer.bodyEn
            val audioId = "prayer_${prayer.id}"
            val isSpeaking = speakingId == audioId
            val uniquePrayerArt = remember(prayer.id) {
                UniqueSacredArtworkResolver.uniqueArtForPrayer(
                    context = prayerContext,
                    prayerId = prayer.id,
                    category = prayer.category,
                    titleEn = prayer.titleEn,
                    originEn = prayer.originEn
                )
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        BundledOfflineAssetImage(
                            imageUriOrPath = uniquePrayerArt,
                            fallbackDrawableRes = R.drawable.img_hero_sanctuary_1798035482719,
                            contentDescription = title,
                            contentScale = ContentScale.Crop,
                            enableFullscreenOnClick = true,
                            fullscreenTitle = title,
                            fullscreenSubtitle = origin,
                            modifier = Modifier
                                .size(62.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = origin,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        IconButton(
                            onClick = { onSpeak(audioId, "$title. $body", VoiceProfile.Narrator) }
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = if (isSpeaking) "Stop" else "Listen",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Text(
                        text = body,
                        style = MaterialTheme.typography.bodyMedium,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    OriginalLanguagePerCardSection(
                        itemId = prayer.id,
                        titleEn = prayer.titleEn,
                        titleEs = prayer.titleEs,
                        categoryHint = prayer.originEn,
                        globalOriginalEnabled = globalOriginalLanguage,
                        isEs = isEs,
                        speakingId = speakingId,
                        onSpeak = onSpeak
                    )
                    OutlinedButton(
                        onClick = { showFullscreenPrayer = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("prayer_fullscreen_reader_${prayer.id}")
                    ) {
                        Icon(Icons.Rounded.Fullscreen, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEs) "Pantalla Completa / Letra Grande" else "Full Screen / Large Font")
                    }
                }
            }

            if (showFullscreenPrayer) {
                FullscreenPrayerReaderDialog(
                    title = title,
                    subtitle = origin,
                    bodyText = body,
                    artworkUri = uniquePrayerArt,
                    fallbackArtworkRes = R.drawable.img_hero_sanctuary_1798035482719,
                    isEs = isEs,
                    isSpeaking = isSpeaking,
                    onToggleSpeak = { onSpeak(audioId, "$title. $body", VoiceProfile.Narrator) },
                    onDismiss = { showFullscreenPrayer = false },
                    originalLanguageContent = {
                        OriginalLanguagePerCardSection(
                            itemId = "modal_${prayer.id}",
                            titleEn = prayer.titleEn,
                            titleEs = prayer.titleEs,
                            categoryHint = prayer.originEn,
                            globalOriginalEnabled = globalOriginalLanguage,
                            isEs = isEs,
                            speakingId = speakingId,
                            onSpeak = onSpeak
                        )
                    }
                )
            }
        }
    }
}
