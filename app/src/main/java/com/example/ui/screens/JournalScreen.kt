package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkRemove
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.example.data.community.CommunityBoardRepository
import com.example.data.community.CommunityWritingType
import com.example.data.model.BookmarkType
import com.example.data.model.JournalCategory
import com.example.data.model.JournalEntry
import com.example.data.model.JournalMood
import com.example.data.model.SavedBookmark
import com.example.data.offline.AppStrings
import com.example.media.VoiceProfile
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.AssistChip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.ui.theme.LocalKidsCartoonMode
import com.example.ui.theme.SectionAtmosphere
import com.example.ui.theme.SectionAtmosphereContainer
import com.example.ui.theme.SectionAtmosphereCrestBanner
import com.example.viewmodel.DataUiState
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

data class JournalDraftPrefill(
    val title: String = "",
    val scriptureRef: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JournalScreen(
    journalState: DataUiState<List<JournalEntry>>,
    bookmarksState: DataUiState<List<SavedBookmark>>,
    strings: AppStrings,
    prefillDraft: JournalDraftPrefill?,
    speakingId: String?,
    onConsumePrefill: () -> Unit,
    onSaveEntry: (
        existingId: String?,
        title: String,
        content: String,
        category: JournalCategory,
        mood: JournalMood,
        scriptureRef: String?,
        familyShared: Boolean,
        onDone: () -> Unit
    ) -> Unit,
    onDeleteEntry: (String) -> Unit,
    onRemoveBookmark: (SavedBookmark) -> Unit,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanionAboutEntry: (JournalEntry) -> Unit,
    onRequestSignIn: () -> Unit = {},
    onOpenCommunityPrayers: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val communityRepo = remember(context) { CommunityBoardRepository(context) }
    val isKidsCartoonMode = LocalKidsCartoonMode.current

    var selectedTab by remember { mutableIntStateOf(0) }
    var filterFamilyOnly by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<JournalCategory?>(null) }

    var showEditorSheet by remember { mutableStateOf(false) }
    var editingEntry by remember { mutableStateOf<JournalEntry?>(null) }
    var draftTitle by remember { mutableStateOf("") }
    var draftContent by remember { mutableStateOf("") }
    var draftCategory by remember { mutableStateOf(JournalCategory.GRATITUDE) }
    var draftMood by remember { mutableStateOf(JournalMood.PEACEFUL) }
    var draftScriptureRef by remember { mutableStateOf("") }
    var draftFamilyShared by remember { mutableStateOf(false) }
    var entryToDelete by remember { mutableStateOf<JournalEntry?>(null) }
    var entryToShareCommunity by remember { mutableStateOf<JournalEntry?>(null) }
    var shareWritingType by remember { mutableStateOf(CommunityWritingType.PERSONAL_PRAYER) }
    var isSharingToCommunity by remember { mutableStateOf(false) }
    var communityShareFeedback by remember { mutableStateOf<Pair<String, Boolean>?>(null) }

    LaunchedEffect(prefillDraft) {
        if (prefillDraft != null) {
            editingEntry = null
            draftTitle = prefillDraft.title
            draftContent = ""
            draftCategory = JournalCategory.REFLECTION
            draftMood = JournalMood.GRATEFUL
            draftScriptureRef = prefillDraft.scriptureRef
            draftFamilyShared = false
            showEditorSheet = true
            onConsumePrefill()
        }
    }

    if (entryToDelete != null) {
        val target = entryToDelete!!
        AlertDialog(
            onDismissRequest = { entryToDelete = null },
            title = {
                Text(if (strings.isEs) "¿Eliminar esta reflexión?" else "Delete this reflection?")
            },
            text = {
                Text(
                    if (strings.isEs) {
                        "“${target.title}” se eliminará de tu diario espiritual."
                    } else {
                        "“${target.title}” will be removed from your spiritual journal."
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        entryToDelete = null
                        onDeleteEntry(target.id)
                    }
                ) {
                    Text(strings.delete, color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { entryToDelete = null }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    if (entryToShareCommunity != null) {
        val target = entryToShareCommunity!!
        val signedIn = Firebase.auth.currentUser != null
        AlertDialog(
            onDismissRequest = { if (!isSharingToCommunity) entryToShareCommunity = null },
            title = {
                Text(
                    if (strings.isEs) "Publicar en la Comunidad" else "Post to Community Board"
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (!signedIn) {
                        Text(
                            text = if (strings.isEs) {
                                "Inicia sesión con Google para publicar tu oración o reflexión de tu diario en la sección de Oraciones y Testimonios de la Comunidad."
                            } else {
                                "Sign in with Google to share your journal prayer, testimony, or writing on the Community Prayers & Testimonies board."
                            },
                            style = MaterialTheme.typography.bodyMedium
                        )
                    } else {
                        Text(
                            text = if (strings.isEs) {
                                "Elige la categoría para publicar “${target.title}” en Oraciones y Testimonios (se verifica automáticamente antes de publicar):"
                            } else {
                                "Choose a category to post “${target.title}” to Community Prayers & Testimonies (auto-moderated before upload):"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(CommunityWritingType.entries) { wt ->
                                FilterChip(
                                    selected = shareWritingType == wt,
                                    onClick = { shareWritingType = wt },
                                    label = { Text(if (strings.isEs) wt.labelEs else wt.labelEn) },
                                    modifier = Modifier.testTag("journal_share_type_${wt.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                if (!signedIn) {
                    Button(
                        onClick = {
                            entryToShareCommunity = null
                            onRequestSignIn()
                        },
                        modifier = Modifier.testTag("journal_share_signin_button")
                    ) {
                        Text(if (strings.isEs) "Iniciar Sesión con Google" else "Sign In with Google")
                    }
                } else {
                    Button(
                        enabled = !isSharingToCommunity,
                        onClick = {
                            isSharingToCommunity = true
                            scope.launch {
                                communityRepo.postWriting(
                                    writingType = shareWritingType,
                                    title = target.title,
                                    body = target.content.take(3000),
                                    scriptureRef = target.scriptureRef.orEmpty(),
                                    isEs = strings.isEs
                                ).onSuccess {
                                    communityShareFeedback = Pair(
                                        if (strings.isEs) "✓ ¡Publicado en Oraciones y Testimonios de la Comunidad!"
                                        else "✓ Published from your Journal to Community Prayers & Testimonies!",
                                        false
                                    )
                                    entryToShareCommunity = null
                                }.onFailure { err ->
                                    communityShareFeedback = Pair(
                                        err.message ?: (if (strings.isEs) "No se pudo publicar." else "Could not post to community."),
                                        true
                                    )
                                    entryToShareCommunity = null
                                }
                                isSharingToCommunity = false
                            }
                        },
                        modifier = Modifier.testTag("journal_confirm_post_community_button")
                    ) {
                        Text(
                            if (isSharingToCommunity) (if (strings.isEs) "Publicando..." else "Publishing...")
                            else (if (strings.isEs) "Publicar Ahora" else "Publish Now")
                        )
                    }
                }
            },
            dismissButton = {
                TextButton(
                    enabled = !isSharingToCommunity,
                    onClick = { entryToShareCommunity = null }
                ) {
                    Text(strings.cancel)
                }
            }
        )
    }

    val journalAtmosphere = if (isKidsCartoonMode) {
        SectionAtmosphere.CARTOONY_KIDS_GARDEN
    } else {
        SectionAtmosphere.COZY_LIBRARY_JOURNAL
    }

    SectionAtmosphereContainer(
        atmosphere = journalAtmosphere,
        modifier = modifier
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column {
                        Text(
                            text = if (isKidsCartoonMode) {
                                if (strings.isEs) "⭐ Mi Diario de Alegría y Gracias" else "⭐ My Sunshine Gratitude Diary"
                            } else {
                                strings.journalTitle
                            },
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontFamily = FontFamily.Serif
                            ),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = if (isKidsCartoonMode) {
                                if (strings.isEs) "¡Guarda tus momentos felices, dibujos de palabras y oraciones de gracias!" else "Keep your happy moments, kindness stars, and thank-you prayers!"
                            } else {
                                strings.journalSubtitle
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (isKidsCartoonMode) {
                        val kidStarters = if (strings.isEs) {
                            listOf(
                                "🌈 Algo increíble que Dios creó hoy" to "Hoy vi algo hermoso que Dios creó: ",
                                "💛 Alguien a quien ayudé hoy" to "Hoy ayudé con alegría a: ",
                                "🙏 Mi oración de gracias por mi familia" to "Gracias Dios por mi familia porque "
                            )
                        } else {
                            listOf(
                                "🌈 Something awesome God made today!" to "Today I saw something wonderful God made: ",
                                "💛 Someone I helped today!" to "Today I happily helped: ",
                                "🙏 My thank-you prayer for my family!" to "Thank You God for my family because "
                            )
                        }
                        Surface(
                            color = Color(0xFFFFF2B2),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(2.5.dp, Color(0xFF2D2A5E)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("journal_kids_sunshine_starters")
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (strings.isEs) "✨ ¡Toca una idea para escribir en tu diario!" else "✨ Tap a fun idea to start your diary entry!",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF2D2A5E)
                                )
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(kidStarters) { (titlePrompt, bodyPrompt) ->
                                        AssistChip(
                                            onClick = {
                                                editingEntry = null
                                                draftTitle = titlePrompt
                                                draftContent = bodyPrompt
                                                draftCategory = JournalCategory.GRATITUDE
                                                draftMood = JournalMood.GRATEFUL
                                                draftScriptureRef = ""
                                                draftFamilyShared = true
                                                showEditorSheet = true
                                            },
                                            label = { Text(titlePrompt) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                    SectionAtmosphereCrestBanner(
                        atmosphere = journalAtmosphere,
                        isEs = strings.isEs
                    )
                    communityShareFeedback?.let { (msg, isError) ->
                        Surface(
                            color = if (isError) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("journal_community_share_feedback")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = msg,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (isError) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.weight(1f)
                                )
                                if (!isError) {
                                    TextButton(onClick = {
                                        communityShareFeedback = null
                                        onOpenCommunityPrayers()
                                    }) {
                                        Text(if (strings.isEs) "Ver" else "View")
                                    }
                                }
                                TextButton(onClick = { communityShareFeedback = null }) {
                                    Text("✕")
                                }
                            }
                        }
                    }
                }

                PrimaryTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.86f)
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text(strings.tabJournal) },
                        modifier = Modifier.testTag("journal_tab_entries")
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text(strings.tabBookmarks) },
                        modifier = Modifier.testTag("journal_tab_bookmarks")
                    )
                }

            if (selectedTab == 0) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = filterFamilyOnly,
                            onClick = { filterFamilyOnly = !filterFamilyOnly },
                            label = { Text(strings.familyCircle) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.FamilyRestroom,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        )
                    }
                    items(JournalCategory.entries) { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = {
                                selectedCategory = if (selectedCategory == category) null else category
                            },
                            label = { Text(strings.journalCategoryLabel(category)) }
                        )
                    }
                }

                when (journalState) {
                    is DataUiState.Loading -> {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }

                    is DataUiState.Error -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = journalState.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }

                    is DataUiState.Success -> {
                        val filtered = journalState.data
                            .sortedByDescending { it.createdAt ?: Timestamp(0, 0) }
                            .filter { entry ->
                                val matchesFamily = !filterFamilyOnly || entry.familyShared
                                val matchesCategory = selectedCategory == null || entry.category == selectedCategory?.name
                                matchesFamily && matchesCategory
                            }

                        if (filtered.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(28.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.EditNote,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(48.dp)
                                    )
                                    Text(
                                        text = if (strings.isEs) "Tu Diario de Paz Te Espera" else "Your Peaceful Journal Awaits",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                    Text(
                                        text = if (strings.isEs) {
                                            "Guarda agradecimientos diarios, bendiciones familiares, acciones por la tierra u oraciones silenciosas."
                                        } else {
                                            "Record daily gratitudes, family blessings, earth care moments, or quiet prayers."
                                        },
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(
                                    start = 16.dp,
                                    end = 16.dp,
                                    top = 4.dp,
                                    bottom = 112.dp
                                ),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(filtered, key = { it.id }) { entry ->
                                    JournalEntryCard(
                                        entry = entry,
                                        strings = strings,
                                        speakingId = speakingId,
                                        onSpeak = onSpeak,
                                        onEdit = {
                                            editingEntry = entry
                                            draftTitle = entry.title
                                            draftContent = entry.content
                                            draftCategory = JournalCategory.fromName(entry.category)
                                            draftMood = JournalMood.fromName(entry.mood)
                                            draftScriptureRef = entry.scriptureRef.orEmpty()
                                            draftFamilyShared = entry.familyShared
                                            showEditorSheet = true
                                        },
                                        onDelete = { entryToDelete = entry },
                                        onReflectWithAi = { onAskCompanionAboutEntry(entry) },
                                        showPostToCommunity = !isKidsCartoonMode,
                                        onPostToCommunity = {
                                            shareWritingType = when (JournalCategory.fromName(entry.category)) {
                                                JournalCategory.PRAYER -> CommunityWritingType.PERSONAL_PRAYER
                                                JournalCategory.GRATITUDE -> CommunityWritingType.TESTIMONY_MIRACLE
                                                JournalCategory.FAMILY -> CommunityWritingType.FAITH_EXPERIENCE
                                                else -> CommunityWritingType.SPIRITUAL_WRITING
                                            }
                                            entryToShareCommunity = entry
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                when (bookmarksState) {
                    is DataUiState.Loading -> {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }

                    is DataUiState.Error -> {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(
                                text = bookmarksState.message,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }

                    is DataUiState.Success -> {
                        val items = bookmarksState.data
                        if (items.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(28.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (strings.isEs) {
                                        "Toca el ícono de guardar en cualquier devocional, escritura, santo, aparición o historia infantil para tenerlo aquí."
                                    } else {
                                        "Tap the bookmark icon on any devotional, scripture, saint, apparition, or kids story to keep it here."
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                items(items, key = { it.id }) { bookmark ->
                                    Card(
                                        shape = RoundedCornerShape(18.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = MaterialTheme.colorScheme.surface
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 16.dp, vertical = 12.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = strings.bookmarkTypeLabel(BookmarkType.fromName(bookmark.itemType)).uppercase(),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.secondary
                                                )
                                                Text(
                                                    text = bookmark.title,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (bookmark.subtitle.isNotBlank()) {
                                                    Text(
                                                        text = bookmark.subtitle,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                            IconButton(onClick = { onRemoveBookmark(bookmark) }) {
                                                Icon(
                                                    imageVector = Icons.Rounded.BookmarkRemove,
                                                    contentDescription = if (strings.isEs) "Quitar guardado" else "Remove bookmark",
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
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
        }

        if (selectedTab == 0) {
            ExtendedFloatingActionButton(
                onClick = {
                    editingEntry = null
                    draftTitle = ""
                    draftContent = ""
                    draftCategory = JournalCategory.GRATITUDE
                    draftMood = JournalMood.PEACEFUL
                    draftScriptureRef = ""
                    draftFamilyShared = false
                    showEditorSheet = true
                },
                icon = { Icon(Icons.Rounded.Add, contentDescription = null) },
                text = { Text(strings.newReflection) },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(18.dp)
                    .testTag("new_journal_fab")
            )
        }
    }
    }

    if (showEditorSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showEditorSheet = false },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (editingEntry == null) strings.newReflection else strings.editReflection,
                    style = MaterialTheme.typography.headlineSmall
                )

                OutlinedTextField(
                    value = draftTitle,
                    onValueChange = { if (it.length <= 120) draftTitle = it },
                    label = { Text(if (strings.isEs) "Título" else "Title") },
                    placeholder = {
                        Text(if (strings.isEs) "Gratitud de hoy, bendición familiar…" else "Morning gratitude, family blessing…")
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("journal_title_input")
                )

                Text(
                    text = if (strings.isEs) "Tema" else "Theme",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(JournalCategory.entries) { cat ->
                        FilterChip(
                            selected = draftCategory == cat,
                            onClick = { draftCategory = cat },
                            label = { Text(strings.journalCategoryLabel(cat)) }
                        )
                    }
                }

                Text(
                    text = if (strings.isEs) "Estado del Corazón" else "Heart Posture",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(JournalMood.entries) { mood ->
                        FilterChip(
                            selected = draftMood == mood,
                            onClick = { draftMood = mood },
                            label = { Text(strings.journalMoodLabel(mood)) }
                        )
                    }
                }

                OutlinedTextField(
                    value = draftContent,
                    onValueChange = { if (it.length <= 5000) draftContent = it },
                    label = { Text(if (strings.isEs) "Reflexión u Oración" else "Reflection or Prayer") },
                    placeholder = { Text(if (strings.isEs) "Escribe libremente desde el corazón…" else "Write freely from the heart…") },
                    minLines = 4,
                    maxLines = 8,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("journal_content_input")
                )

                OutlinedTextField(
                    value = draftScriptureRef,
                    onValueChange = { if (it.length <= 120) draftScriptureRef = it },
                    label = { Text(if (strings.isEs) "Referencia Bíblica o Santo (Opcional)" else "Scripture or Saint Reference (Optional)") },
                    placeholder = { Text(if (strings.isEs) "ej. Salmo 23, San Francisco" else "e.g., Psalm 23, St. Francis") },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (strings.isEs) "Destacar para Círculo Familiar" else "Tag for Family Circle",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = if (strings.isEs) {
                                "Guarda esta reflexión para compartir en familia"
                            } else {
                                "Highlight this reflection for family evening sharing"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = draftFamilyShared,
                        onCheckedChange = { draftFamilyShared = it }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { showEditorSheet = false },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(strings.cancel)
                    }
                    Button(
                        onClick = {
                            onSaveEntry(
                                editingEntry?.id,
                                draftTitle,
                                draftContent,
                                draftCategory,
                                draftMood,
                                draftScriptureRef.ifBlank { null },
                                draftFamilyShared
                            ) {
                                showEditorSheet = false
                            }
                        },
                        enabled = draftTitle.isNotBlank() && draftContent.isNotBlank(),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("save_journal_entry_button")
                    ) {
                        Text(strings.saveEntry)
                    }
                }
                Spacer(Modifier.height(22.dp))
            }
        }
    }
}

@Composable
private fun JournalEntryCard(
    entry: JournalEntry,
    strings: AppStrings,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onReflectWithAi: () -> Unit,
    showPostToCommunity: Boolean = true,
    onPostToCommunity: () -> Unit
) {
    val locale = remember(strings.lang) { Locale.forLanguageTag(strings.lang.localeTag) }
    val formatter = remember(locale) { SimpleDateFormat("MMM d, yyyy • h:mm a", locale) }
    val displayTimestamp = entry.updatedAt ?: entry.createdAt ?: Timestamp.now()
    val dateLabel = remember(displayTimestamp, formatter) { formatter.format(displayTimestamp.toDate()) }
    val category = JournalCategory.fromName(entry.category)
    val mood = JournalMood.fromName(entry.mood)
    val audioId = "journal_${entry.id}"
    val isSpeaking = speakingId == audioId

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = strings.journalCategoryLabel(category),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = strings.journalMoodLabel(mood),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    if (entry.familyShared) {
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (strings.isEs) "Familia" else "Family",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            Text(
                text = entry.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = dateLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = entry.content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (!entry.scriptureRef.isNullOrBlank()) {
                Text(
                    text = if (strings.isEs) "Cita: ${entry.scriptureRef}" else "Linked: ${entry.scriptureRef}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(onClick = onReflectWithAi) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.reflectWithAi)
                }

                Row {
                    IconButton(
                        onClick = {
                            onSpeak(audioId, "${entry.title}. ${entry.content}", VoiceProfile.Narrator)
                        }
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isSpeaking) strings.stop else strings.listen,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (showPostToCommunity) {
                        IconButton(
                            onClick = onPostToCommunity,
                            modifier = Modifier.testTag("journal_post_community_btn_${entry.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Public,
                                contentDescription = if (strings.isEs) "Publicar en Comunidad" else "Post to Community",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                    IconButton(onClick = onEdit) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = strings.editReflection,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onDelete) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteOutline,
                            contentDescription = strings.delete,
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}
