package com.example.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.OfflineAiCompanionEngine
import com.example.data.ai.SpiritualAiService
import com.example.data.model.AppGuiLayout
import com.example.data.model.AppLanguage
import com.example.data.model.AppThemeStyle
import com.example.data.model.BibleTranslation
import com.example.data.model.BookmarkType
import com.example.data.model.ChatMessageRecord
import com.example.data.model.CompanionMode
import com.example.data.model.DailyDevotional
import com.example.data.model.FeatureCustomizationPreset
import com.example.data.model.InterpretationLens
import com.example.data.model.JesusVoicePreset
import com.example.data.model.JournalCategory
import com.example.data.model.JournalEntry
import com.example.data.model.JournalMood
import com.example.data.model.MaryVoicePreset
import com.example.data.model.MessageSender
import com.example.data.model.SavedBookmark
import com.example.data.model.UserAgeGroup
import com.example.data.model.UserPreferencesState
import com.example.data.offline.OfflineScriptureData
import com.example.data.offline.OfflineTranslationsData
import com.example.data.repository.PreferencesRepository
import com.example.data.repository.SacredDataRepository
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "SacredLightVM"
private const val STOP_TIMEOUT_MS = 5000L

sealed interface DataUiState<out T> {
    data object Loading : DataUiState<Nothing>
    data class Success<T>(val data: T) : DataUiState<T>
    data class Error(val message: String) : DataUiState<Nothing>
}

class SacredLightViewModel(
    private val repository: SacredDataRepository,
    private val preferencesRepository: PreferencesRepository,
    private val aiService: SpiritualAiService,
    private val currentUserId: String,
    private val appContext: Context? = null
) : ViewModel() {

    // --- PREFERENCES (Language, Bible Translations, Voices, Accessibility) ---

    val preferences: StateFlow<UserPreferencesState> = preferencesRepository.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UserPreferencesState())

    private val _isPreferencesLoaded = MutableStateFlow(false)
    val isPreferencesLoaded: StateFlow<Boolean> = _isPreferencesLoaded.asStateFlow()

    private val _currentDevotional = MutableStateFlow(OfflineScriptureData.todaysDevotional())
    val currentDevotional: StateFlow<DailyDevotional> = _currentDevotional.asStateFlow()

    private val _devotionalIndex = MutableStateFlow(0)

    init {
        viewModelScope.launch {
            preferencesRepository.preferencesFlow.collect { prefs ->
                _isPreferencesLoaded.value = true
                if (!_currentDevotional.value.isAiGenerated) {
                    val list = OfflineTranslationsData.devotionalsFor(prefs.language)
                    val safeIdx = _devotionalIndex.value % list.size
                    _currentDevotional.value = list[safeIdx]
                }
            }
        }
    }

    fun toggleKidsMode(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setKidsMode(enabled) }
    }

    fun setKidsOnlyMode(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setKidsOnlyMode(enabled)
            if (enabled) {
                _companionMode.value = CompanionMode.JUAN_DIEGO
            }
        }
    }

    fun setUserAgeGroup(ageGroup: UserAgeGroup) {
        viewModelScope.launch { preferencesRepository.setUserAgeGroup(ageGroup) }
    }

    fun completeOnboarding(
        language: AppLanguage,
        ageGroup: UserAgeGroup,
        kidsOnlyMode: Boolean,
        subtitlesEnabled: Boolean,
        signLanguageEnabled: Boolean,
        dailyReminderEnabled: Boolean,
        dailyReminderHour: Int,
        dailyReminderMinute: Int
    ) {
        viewModelScope.launch {
            preferencesRepository.setLanguage(language)
            preferencesRepository.setUserAgeGroup(ageGroup)
            preferencesRepository.setKidsOnlyMode(kidsOnlyMode)
            preferencesRepository.setKidsMode(kidsOnlyMode || ageGroup == UserAgeGroup.KIDS_UNDER_12)
            preferencesRepository.setSubtitlesEnabled(subtitlesEnabled)
            preferencesRepository.setSignLanguageEnabled(signLanguageEnabled)
            preferencesRepository.setDailyReminder(
                enabled = dailyReminderEnabled,
                hour = dailyReminderHour,
                minute = dailyReminderMinute
            )
            preferencesRepository.setOnboardingCompleted(true, com.example.BuildConfig.VERSION_CODE)
            if (kidsOnlyMode) {
                _companionMode.value = CompanionMode.JUAN_DIEGO
            }
        }
    }

    fun skipOnboarding() {
        viewModelScope.launch {
            preferencesRepository.setOnboardingCompleted(true, com.example.BuildConfig.VERSION_CODE)
        }
    }

    fun setDailyReminder(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch {
            preferencesRepository.setDailyReminder(enabled, hour, minute)
        }
    }

    fun toggleAutoSpeak(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setAutoSpeak(enabled) }
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            preferencesRepository.setLanguage(language)
            if (!_currentDevotional.value.isAiGenerated) {
                val list = OfflineTranslationsData.devotionalsFor(language)
                _currentDevotional.value = list[_devotionalIndex.value % list.size]
            }
        }
    }

    fun setTranslation(translation: BibleTranslation) {
        viewModelScope.launch { preferencesRepository.setTranslation(translation) }
    }

    fun setInterpretationLens(lens: InterpretationLens) {
        viewModelScope.launch { preferencesRepository.setInterpretationLens(lens) }
    }

    fun setJesusVoice(preset: JesusVoicePreset) {
        viewModelScope.launch { preferencesRepository.setJesusVoice(preset) }
    }

    fun setMaryVoice(preset: MaryVoicePreset) {
        viewModelScope.launch { preferencesRepository.setMaryVoice(preset) }
    }

    fun setCustomVoiceOverride(characterKey: String, language: AppLanguage, voiceId: String?) {
        viewModelScope.launch {
            preferencesRepository.setCustomVoiceOverride(characterKey, language, voiceId)
        }
    }

    fun setSelectedAvatar(slotKey: String, avatarId: String) {
        viewModelScope.launch {
            preferencesRepository.setSelectedAvatar(slotKey, avatarId)
        }
    }

    fun recordArcadeProgress(gameId: String, pointsEarned: Int, runTotalScore: Int, stageCleared: Int) {
        viewModelScope.launch {
            preferencesRepository.recordArcadeProgress(gameId, pointsEarned, runTotalScore, stageCleared)
        }
    }

    fun setAutoCheckUpdatesOnline(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setAutoCheckUpdatesOnline(enabled)
        }
    }

    fun setAutoUpdateEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setAutoUpdateEnabled(enabled)
        }
    }

    fun markWhatsNewSeen() {
        viewModelScope.launch {
            preferencesRepository.markWhatsNewSeen(com.example.BuildConfig.VERSION_CODE)
        }
    }

    fun saveDailyBibleProgress(dayIndex: Int, segmentIndex: Int) {
        viewModelScope.launch {
            preferencesRepository.saveDailyBibleProgress(dayIndex, segmentIndex)
        }
    }

    fun setDailyBibleReaderCharacter(characterKey: String) {
        viewModelScope.launch {
            preferencesRepository.setDailyBibleReaderCharacter(characterKey)
        }
    }

    fun markDailyBibleDayCompleted(dayIndex: Int) {
        viewModelScope.launch {
            preferencesRepository.markDailyBibleDayCompleted(dayIndex)
        }
    }

    fun setSelectedWorldBibleId(worldBibleId: String) {
        viewModelScope.launch {
            preferencesRepository.setSelectedWorldBibleId(worldBibleId)
        }
    }

    fun setSelectedHomeschoolGrade(gradeIndex: Int) {
        viewModelScope.launch {
            preferencesRepository.setSelectedHomeschoolGrade(gradeIndex)
        }
    }

    fun setThemeStyle(style: AppThemeStyle) {
        viewModelScope.launch {
            preferencesRepository.setThemeStyle(style)
        }
    }

    fun setGuiLayout(layout: AppGuiLayout) {
        viewModelScope.launch {
            preferencesRepository.setGuiLayout(layout)
        }
    }

    fun setFeatureEnabled(featureId: String, enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setFeatureEnabled(featureId, enabled)
        }
    }

    fun applyCustomizationPreset(preset: FeatureCustomizationPreset) {
        viewModelScope.launch {
            preferencesRepository.applyCustomizationPreset(preset)
        }
    }

    fun setShowSectionLiaisons(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setShowSectionLiaisons(enabled)
        }
    }

    fun setLiaisonEnabled(liaisonId: String, enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setLiaisonEnabled(liaisonId, enabled)
        }
    }

    fun toggleHomeschoolLessonCompleted(lessonId: String) {
        viewModelScope.launch {
            preferencesRepository.toggleHomeschoolLessonCompleted(lessonId)
        }
    }

    fun toggleSubtitles(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setSubtitlesEnabled(enabled) }
    }

    fun toggleSignLanguage(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setSignLanguageEnabled(enabled) }
    }

    fun setSignLanguageAvatar(avatarId: String) {
        viewModelScope.launch { preferencesRepository.setSignLanguageAvatar(avatarId) }
    }

    fun toggleContinuousListening(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setContinuousListeningEnabled(enabled)
            if (enabled) {
                preferencesRepository.setAutoSpeak(true)
            }
        }
    }

    // --- DAILY DEVOTIONAL ---

    private val _isGeneratingDevotional = MutableStateFlow(false)
    val isGeneratingDevotional: StateFlow<Boolean> = _isGeneratingDevotional.asStateFlow()

    private val _devotionalError = MutableStateFlow<String?>(null)
    val devotionalError: StateFlow<String?> = _devotionalError.asStateFlow()

    fun nextOfflineDevotional() {
        val list = OfflineTranslationsData.devotionalsFor(preferences.value.language)
        val next = (_devotionalIndex.value + 1) % list.size
        _devotionalIndex.value = next
        _currentDevotional.value = list[next]
        _devotionalError.value = null
    }

    fun generateAiDevotional(theme: String) {
        if (_isGeneratingDevotional.value) return
        val prefs = preferences.value
        val isEs = prefs.language == AppLanguage.SPANISH
        viewModelScope.launch {
            _isGeneratingDevotional.value = true
            _devotionalError.value = null
            try {
                val fresh = aiService.generateDailyDevotional(
                    theme = theme,
                    kidsMode = prefs.kidsMode,
                    language = prefs.language,
                    translation = prefs.activeTranslation,
                    interpretationLens = prefs.interpretationLens
                )
                _currentDevotional.value = fresh
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI devotional generation timed out", e)
                _devotionalError.value = if (isEs) {
                    "La reflexión tardó demasiado. Inténtalo de nuevo."
                } else {
                    "The prayer reflection took too long. Please try again."
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI devotional generation failed", e)
                _devotionalError.value = e.localizedMessage ?: if (isEs) {
                    "No se pudo crear el devocional en este momento."
                } else {
                    "Unable to craft a fresh devotional right now."
                }
            } finally {
                _isGeneratingDevotional.value = false
            }
        }
    }

    // --- COMPANION CHAT ---

    private val _companionMode = MutableStateFlow(CompanionMode.BOTH)
    val companionMode: StateFlow<CompanionMode> = _companionMode.asStateFlow()

    private val _isAiResponding = MutableStateFlow(false)
    val isAiResponding: StateFlow<Boolean> = _isAiResponding.asStateFlow()

    private val _isDeviceOnline = MutableStateFlow(true)
    private val _offlineChatMode = MutableStateFlow(false)
    val offlineChatMode: StateFlow<Boolean> = _offlineChatMode.asStateFlow()

    private val _chatError = MutableStateFlow<String?>(null)
    val chatError: StateFlow<String?> = _chatError.asStateFlow()

    private val _latestSpokenTurns = MutableStateFlow<List<Pair<MessageSender, String>>?>(null)
    val latestSpokenTurns: StateFlow<List<Pair<MessageSender, String>>?> = _latestSpokenTurns.asStateFlow()

    val chatMessagesState: StateFlow<DataUiState<List<ChatMessageRecord>>> =
        repository.observeChatMessages(currentUserId)
            .map<List<ChatMessageRecord>, DataUiState<List<ChatMessageRecord>>> { DataUiState.Success(it) }
            .catch { error -> emit(unwrapFirestoreFlowError(error, "Failed to load conversation history")) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), DataUiState.Loading)

    fun setCompanionMode(mode: CompanionMode) {
        _companionMode.value = mode
    }

    fun updateOnlineStatus(online: Boolean) {
        _isDeviceOnline.value = online
    }

    fun setOfflineChatMode(enabled: Boolean) {
        _offlineChatMode.value = enabled
    }

    fun clearChatError() {
        _chatError.value = null
    }

    fun consumeLatestSpokenTurns() {
        _latestSpokenTurns.value = null
    }

    fun handleSpokenVoiceInput(rawSpoken: String) {
        val text = rawSpoken.trim()
        if (text.isEmpty()) return
        val lower = text.lowercase()

        val mentionsJuanDiego = lower.contains("juan diego") ||
            lower.contains("kids garden") ||
            lower.contains("jardín infantil") ||
            lower.contains("jardin infantil")
        val mentionsJesus = lower.contains("jesus") || lower.contains("jesús") || lower.contains("lord") || lower.contains("señor")
        val mentionsMary = lower.contains("mary") || lower.contains("maría") || lower.contains("maria") ||
            lower.contains("our lady") || lower.contains("virgen") || lower.contains("madre")
        val mentionsBoth = (mentionsJesus && mentionsMary) ||
            lower.contains("holy family") ||
            lower.contains("sagrada familia") ||
            lower.contains("both of you") ||
            lower.contains("los dos")

        when {
            mentionsJuanDiego -> _companionMode.value = CompanionMode.JUAN_DIEGO
            mentionsBoth -> _companionMode.value = CompanionMode.BOTH
            mentionsMary && !mentionsJesus -> _companionMode.value = CompanionMode.MARY
            mentionsJesus && !mentionsMary -> _companionMode.value = CompanionMode.JESUS
        }

        sendChatMessage(text)
    }

    fun sendChatMessage(rawText: String) {
        val text = rawText.trim()
        if (text.isEmpty() || _isAiResponding.value) return

        val activeMode = _companionMode.value
        val prefs = preferences.value
        val isEs = prefs.language == AppLanguage.SPANISH
        val recentHistory = (chatMessagesState.value as? DataUiState.Success)?.data.orEmpty()

        viewModelScope.launch {
            _chatError.value = null
            _isAiResponding.value = true

            val userWrite = repository.addChatMessage(
                userId = currentUserId,
                sender = MessageSender.USER,
                text = text,
                mode = activeMode,
                scriptureRef = null,
                kidsFriendly = prefs.kidsMode
            )
            if (userWrite.isFailure) {
                _chatError.value = userWrite.exceptionOrNull()?.localizedMessage
                    ?: if (isEs) "No se pudo guardar tu mensaje." else "Could not save your message."
                _isAiResponding.value = false
                return@launch
            }

            try {
                val useOfflineEngine = !_isDeviceOnline.value || _offlineChatMode.value
                val turns = if (useOfflineEngine) {
                    OfflineAiCompanionEngine.generateReplyAsync(
                        context = appContext,
                        userMessage = text,
                        mode = activeMode,
                        kidsMode = prefs.kidsMode,
                        language = prefs.language,
                        translation = prefs.activeTranslation
                    )
                } else {
                    aiService.generateCompanionReply(
                        userMessage = text,
                        recentHistory = recentHistory,
                        mode = activeMode,
                        kidsMode = prefs.kidsMode,
                        language = prefs.language,
                        translation = prefs.activeTranslation,
                        interpretationLens = prefs.interpretationLens
                    )
                }
                val spokenPairs = mutableListOf<Pair<MessageSender, String>>()
                for (turn in turns) {
                    val saveResult = repository.addChatMessage(
                        userId = currentUserId,
                        sender = turn.sender,
                        text = turn.message,
                        mode = activeMode,
                        scriptureRef = turn.reference,
                        kidsFriendly = prefs.kidsMode
                    )
                    if (saveResult.isFailure) {
                        _chatError.value = saveResult.exceptionOrNull()?.localizedMessage
                            ?: if (isEs) "No se pudo guardar la respuesta." else "Could not store reply."
                    }
                    spokenPairs.add(turn.sender to turn.message)
                }
                if (prefs.autoSpeakReplies && spokenPairs.isNotEmpty()) {
                    _latestSpokenTurns.value = spokenPairs
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Companion AI reply timed out", e)
                _chatError.value = if (isEs) {
                    "La respuesta tardó demasiado. Intenta enviar tu pregunta de nuevo."
                } else {
                    "Response timed out. Please try sending your question again."
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Companion AI reply failed", e)
                _chatError.value = e.localizedMessage ?: if (isEs) {
                    "No se pudo conectar con la compañía espiritual ahora. Inténtalo de nuevo."
                } else {
                    "Could not reach the AI companion right now. Please try again."
                }
            } finally {
                _isAiResponding.value = false
            }
        }
    }

    fun sendCustomPrayerRequest(params: com.example.data.ai.AiPrayerParameters) {
        if (_isAiResponding.value) return
        val activeMode = _companionMode.value
        val prefs = preferences.value
        val isEs = prefs.language == AppLanguage.SPANISH
        val summaryText = params.userRequestSummary(isEs)

        viewModelScope.launch {
            _chatError.value = null
            _isAiResponding.value = true

            val userWrite = repository.addChatMessage(
                userId = currentUserId,
                sender = MessageSender.USER,
                text = summaryText,
                mode = activeMode,
                scriptureRef = params.scriptureFocus.ifBlank { null },
                kidsFriendly = prefs.kidsMode
            )
            if (userWrite.isFailure) {
                _chatError.value = userWrite.exceptionOrNull()?.localizedMessage
                    ?: if (isEs) "No se pudo guardar tu petición de oración." else "Could not save your prayer request."
                _isAiResponding.value = false
                return@launch
            }

            try {
                val useOfflineEngine = !_isDeviceOnline.value || _offlineChatMode.value
                val turns = if (useOfflineEngine) {
                    com.example.data.ai.OfflineAiPrayerComposer.composeOfflinePrayer(
                        params = params,
                        mode = activeMode,
                        language = prefs.language,
                        translation = prefs.activeTranslation
                    )
                } else {
                    try {
                        aiService.generateCustomPrayer(
                            params = params,
                            mode = activeMode,
                            kidsMode = prefs.kidsMode,
                            language = prefs.language,
                            translation = prefs.activeTranslation,
                            interpretationLens = prefs.interpretationLens
                        )
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        Log.w(TAG, "Online custom prayer failed; falling back to offline prayer composer", e)
                        com.example.data.ai.OfflineAiPrayerComposer.composeOfflinePrayer(
                            params = params,
                            mode = activeMode,
                            language = prefs.language,
                            translation = prefs.activeTranslation
                        )
                    }
                }
                val spokenPairs = mutableListOf<Pair<MessageSender, String>>()
                for (turn in turns) {
                    repository.addChatMessage(
                        userId = currentUserId,
                        sender = turn.sender,
                        text = turn.message,
                        mode = activeMode,
                        scriptureRef = turn.reference,
                        kidsFriendly = prefs.kidsMode
                    )
                    spokenPairs.add(turn.sender to turn.message)
                }
                if (prefs.autoSpeakReplies && spokenPairs.isNotEmpty()) {
                    _latestSpokenTurns.value = spokenPairs
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Custom prayer crafting failed", e)
                _chatError.value = e.localizedMessage ?: if (isEs) {
                    "No se pudo crear la oración ahora. Inténtalo de nuevo."
                } else {
                    "Could not craft your custom prayer right now. Please try again."
                }
            } finally {
                _isAiResponding.value = false
            }
        }
    }

    fun clearConversation() {
        viewModelScope.launch {
            val result = repository.clearChatHistory(currentUserId)
            if (result.isFailure) {
                _chatError.value = result.exceptionOrNull()?.localizedMessage
                    ?: "Unable to clear conversation."
            }
        }
    }

    // --- JOURNAL ENTRIES ---

    val journalState: StateFlow<DataUiState<List<JournalEntry>>> =
        repository.observeJournalEntries(currentUserId)
            .map<List<JournalEntry>, DataUiState<List<JournalEntry>>> { DataUiState.Success(it) }
            .catch { error -> emit(unwrapFirestoreFlowError(error, "Failed to load journal entries")) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), DataUiState.Loading)

    private val _journalFeedback = MutableStateFlow<String?>(null)
    val journalFeedback: StateFlow<String?> = _journalFeedback.asStateFlow()

    fun clearJournalFeedback() {
        _journalFeedback.value = null
    }

    fun saveJournalEntry(
        existingId: String?,
        title: String,
        content: String,
        category: JournalCategory,
        mood: JournalMood,
        scriptureRef: String?,
        familyShared: Boolean,
        onSaved: () -> Unit
    ) {
        val isEs = preferences.value.language == AppLanguage.SPANISH
        viewModelScope.launch {
            val result = if (existingId.isNullOrBlank()) {
                repository.addJournalEntry(
                    userId = currentUserId,
                    title = title,
                    content = content,
                    category = category,
                    mood = mood,
                    scriptureRef = scriptureRef,
                    familyShared = familyShared
                )
            } else {
                repository.updateJournalEntry(
                    userId = currentUserId,
                    entryId = existingId,
                    title = title,
                    content = content,
                    category = category,
                    mood = mood,
                    scriptureRef = scriptureRef,
                    familyShared = familyShared
                )
            }
            if (result.isSuccess) {
                _journalFeedback.value = if (existingId.isNullOrBlank()) {
                    if (isEs) "Reflexión guardada en tu diario." else "Journal reflection saved."
                } else {
                    if (isEs) "Reflexión actualizada." else "Journal reflection updated."
                }
                onSaved()
            } else {
                _journalFeedback.value = result.exceptionOrNull()?.localizedMessage
                    ?: if (isEs) "No se pudo guardar la entrada." else "Could not save journal entry."
            }
        }
    }

    fun deleteJournalEntry(entryId: String) {
        viewModelScope.launch {
            val result = repository.deleteJournalEntry(currentUserId, entryId)
            if (result.isFailure) {
                _journalFeedback.value = result.exceptionOrNull()?.localizedMessage
                    ?: "Could not delete journal entry."
            }
        }
    }

    // --- BOOKMARKS ---

    val bookmarksState: StateFlow<DataUiState<List<SavedBookmark>>> =
        repository.observeBookmarks(currentUserId)
            .map<List<SavedBookmark>, DataUiState<List<SavedBookmark>>> { DataUiState.Success(it) }
            .catch { error -> emit(unwrapFirestoreFlowError(error, "Failed to load bookmarks")) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), DataUiState.Loading)

    fun toggleBookmark(
        itemId: String,
        itemType: BookmarkType,
        title: String,
        subtitle: String
    ) {
        val currentList = (bookmarksState.value as? DataUiState.Success)?.data.orEmpty()
        val isSaved = currentList.any { it.itemId == itemId && it.itemType == itemType.name }
        viewModelScope.launch {
            val result = repository.toggleBookmark(
                userId = currentUserId,
                itemId = itemId,
                itemType = itemType,
                title = title,
                subtitle = subtitle,
                currentlySaved = isSaved
            )
            if (result.isFailure) {
                _journalFeedback.value = result.exceptionOrNull()?.localizedMessage
                    ?: "Could not update bookmark."
            }
        }
    }

    // --- KIDS INTERACTIVE VIRTUE STARS ---

    private val _earnedVirtues = MutableStateFlow<Set<String>>(emptySet())
    val earnedVirtues: StateFlow<Set<String>> = _earnedVirtues.asStateFlow()

    fun awardKidsVirtue(virtue: String) {
        _earnedVirtues.value = _earnedVirtues.value + virtue
    }

    private fun unwrapFirestoreFlowError(
        error: Throwable,
        fallbackMessage: String
    ): DataUiState.Error {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) {
            throw error
        }
        val root = firestoreError ?: error
        Log.w(TAG, fallbackMessage, root)
        return DataUiState.Error(root.localizedMessage ?: fallbackMessage)
    }
}
