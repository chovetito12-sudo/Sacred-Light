package com.example.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.R
import com.example.data.model.AppGuiLayout
import com.example.data.model.AppLanguage
import com.example.data.model.AppThemeStyle
import com.example.data.model.BibleTranslation
import com.example.data.model.BookmarkType
import com.example.data.model.ChatMessageRecord
import com.example.data.model.CompanionMode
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
import com.example.firebase.OperationType
import com.example.firebase.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

private val Context.sacredPrefsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "sacred_light_preferences"
)

class PreferencesRepository(private val context: Context) {
    private val kidsModeKey = booleanPreferencesKey("kids_mode_enabled")
    private val autoSpeakKey = booleanPreferencesKey("auto_speak_replies")
    private val languageKey = stringPreferencesKey("app_language")
    private val englishTranslationKey = stringPreferencesKey("english_bible_translation")
    private val spanishTranslationKey = stringPreferencesKey("spanish_bible_translation")
    private val interpretationKey = stringPreferencesKey("interpretation_lens")
    private val jesusVoiceKey = stringPreferencesKey("jesus_voice_preset")
    private val maryVoiceKey = stringPreferencesKey("mary_voice_preset")
    private val subtitlesKey = booleanPreferencesKey("subtitles_enabled")
    private val signLanguageKey = booleanPreferencesKey("sign_language_enabled")
    private val signLanguageAvatarKey = stringPreferencesKey("sign_language_avatar_id")
    private val continuousListeningKey = booleanPreferencesKey("continuous_listening_enabled")
    private val kidsOnlyModeKey = booleanPreferencesKey("kids_only_mode_enabled")
    private val userAgeGroupKey = stringPreferencesKey("user_age_group")
    private val onboardingCompletedKey = booleanPreferencesKey("onboarding_completed")
    private val tutorialVersionSeenKey = intPreferencesKey("tutorial_version_seen")
    private val dailyReminderEnabledKey = booleanPreferencesKey("daily_reminder_enabled")
    private val dailyReminderHourKey = intPreferencesKey("daily_reminder_hour")
    private val dailyReminderMinuteKey = intPreferencesKey("daily_reminder_minute")
    private val voiceOverrideKeys = listOf(
        "jesus_en", "jesus_es",
        "mary_en", "mary_es",
        "juan_diego_en", "juan_diego_es"
    ).associateWith { stringPreferencesKey("voice_override_$it") }
    private val avatarPrefKeys = listOf(
        "jesus", "mary", "juan_diego", "angels_saints"
    ).associateWith { stringPreferencesKey("selected_avatar_$it") }
    private val arcadeTotalPointsKey = intPreferencesKey("arcade_total_points")
    private val autoCheckUpdatesOnlineKey = booleanPreferencesKey("auto_check_updates_online")
    private val autoUpdateEnabledKey = booleanPreferencesKey("auto_update_enabled")
    private val lastSeenAppVersionCodeKey = intPreferencesKey("last_seen_app_version_code")
    private val dailyBibleDayIndexKey = intPreferencesKey("daily_bible_day_index")
    private val dailyBibleSegmentIndexKey = intPreferencesKey("daily_bible_segment_index")
    private val dailyBibleReaderCharacterKey = stringPreferencesKey("daily_bible_reader_character")
    private val completedBibleDaysKey = stringPreferencesKey("completed_bible_days_csv")
    private val selectedWorldBibleIdKey = stringPreferencesKey("selected_world_bible_id")
    private val selectedHomeschoolGradeKey = intPreferencesKey("selected_homeschool_grade")
    private val completedHomeschoolLessonsKey = stringPreferencesKey("completed_homeschool_lessons_csv")
    private val themeStyleKey = stringPreferencesKey("app_theme_style")
    private val guiLayoutKey = stringPreferencesKey("app_gui_layout")
    private val disabledFeaturesKey = stringPreferencesKey("disabled_features_csv")
    private val showSectionLiaisonsKey = booleanPreferencesKey("show_section_liaisons")
    private val disabledLiaisonsKey = stringPreferencesKey("disabled_liaisons_csv")
    private val arcadeGameIds = listOf(
        "game_tepeyac_roses",
        "game_noah_jonah_voyage",
        "game_prophets_heroes",
        "game_earth_rangers",
        "rpg_galilee_assisi",
        "rpg_lourdes_daniel",
        "rpg_guardians_earth",
        "rpg_parables_kingdom"
    )
    private val arcadeBestScoreKeys = arcadeGameIds.associateWith { intPreferencesKey("arcade_best_$it") }
    private val arcadeHighestStageKeys = arcadeGameIds.associateWith { intPreferencesKey("arcade_stage_$it") }

    val preferencesFlow: Flow<UserPreferencesState> =
        context.applicationContext.sacredPrefsDataStore.data.map { prefs ->
            val overrides = buildMap {
                voiceOverrideKeys.forEach { (slot, prefKey) ->
                    val value = prefs[prefKey]
                    if (!value.isNullOrBlank()) put(slot, value)
                }
            }
            val avatars = buildMap {
                avatarPrefKeys.forEach { (slot, prefKey) ->
                    val value = prefs[prefKey]
                    if (!value.isNullOrBlank()) put(slot, value)
                }
            }
            val bestScores = buildMap {
                arcadeBestScoreKeys.forEach { (gameId, prefKey) ->
                    val score = prefs[prefKey]
                    if (score != null && score > 0) put(gameId, score)
                }
            }
            val highestStages = buildMap {
                arcadeHighestStageKeys.forEach { (gameId, prefKey) ->
                    val stage = prefs[prefKey]
                    if (stage != null && stage > 0) put(gameId, stage)
                }
            }
            UserPreferencesState(
                kidsMode = prefs[kidsModeKey] ?: false,
                kidsOnlyMode = prefs[kidsOnlyModeKey] ?: false,
                userAgeGroup = UserAgeGroup.fromName(prefs[userAgeGroupKey]),
                onboardingCompleted = prefs[onboardingCompletedKey] ?: false,
                tutorialVersionSeen = prefs[tutorialVersionSeenKey] ?: 0,
                autoSpeakReplies = prefs[autoSpeakKey] ?: false,
                language = AppLanguage.fromCode(prefs[languageKey]),
                englishTranslation = BibleTranslation.fromName(
                    prefs[englishTranslationKey],
                    AppLanguage.ENGLISH
                ),
                spanishTranslation = BibleTranslation.fromName(
                    prefs[spanishTranslationKey],
                    AppLanguage.SPANISH
                ),
                interpretationLens = InterpretationLens.fromName(prefs[interpretationKey]),
                jesusVoice = JesusVoicePreset.fromName(prefs[jesusVoiceKey]),
                maryVoice = MaryVoicePreset.fromName(prefs[maryVoiceKey]),
                customVoiceOverrides = overrides,
                selectedAvatars = avatars,
                arcadeTotalPoints = prefs[arcadeTotalPointsKey] ?: 0,
                arcadeBestScores = bestScores,
                arcadeHighestStages = highestStages,
                autoCheckUpdatesOnline = prefs[autoCheckUpdatesOnlineKey] ?: true,
                autoUpdateEnabled = prefs[autoUpdateEnabledKey] ?: true,
                lastSeenAppVersionCode = prefs[lastSeenAppVersionCodeKey] ?: 0,
                dailyBibleDayIndex = prefs[dailyBibleDayIndexKey] ?: 0,
                dailyBibleSegmentIndex = prefs[dailyBibleSegmentIndexKey] ?: 0,
                dailyBibleReaderCharacter = prefs[dailyBibleReaderCharacterKey] ?: "JESUS",
                completedBibleDays = prefs[completedBibleDaysKey]
                    ?.split(",")
                    ?.mapNotNull { it.trim().toIntOrNull() }
                    ?.toSet()
                    ?: emptySet(),
                selectedWorldBibleId = prefs[selectedWorldBibleIdKey] ?: "en_web",
                selectedHomeschoolGrade = prefs[selectedHomeschoolGradeKey] ?: 0,
                completedHomeschoolLessons = prefs[completedHomeschoolLessonsKey]
                    ?.split(",")
                    ?.map { it.trim() }
                    ?.filter { it.isNotEmpty() }
                    ?.toSet()
                    ?: emptySet(),
                subtitlesEnabled = prefs[subtitlesKey] ?: true,
                signLanguageEnabled = prefs[signLanguageKey] ?: false,
                signLanguageAvatarId = prefs[signLanguageAvatarKey] ?: "default_signer",
                continuousListeningEnabled = prefs[continuousListeningKey] ?: false,
                dailyReminderEnabled = prefs[dailyReminderEnabledKey] ?: false,
                dailyReminderHour = prefs[dailyReminderHourKey] ?: 8,
                dailyReminderMinute = prefs[dailyReminderMinuteKey] ?: 0,
                themeStyle = AppThemeStyle.fromName(prefs[themeStyleKey]),
                guiLayout = AppGuiLayout.fromName(prefs[guiLayoutKey]),
                disabledFeatures = prefs[disabledFeaturesKey]
                    ?.split(",")
                    ?.map { it.trim() }
                    ?.filter { it.isNotEmpty() }
                    ?.toSet()
                    ?: emptySet(),
                showSectionLiaisons = prefs[showSectionLiaisonsKey] ?: true,
                disabledLiaisons = prefs[disabledLiaisonsKey]
                    ?.split(",")
                    ?.map { it.trim() }
                    ?.filter { it.isNotEmpty() }
                    ?.toSet()
                    ?: emptySet()
            )
        }

    suspend fun setKidsMode(enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { it[kidsModeKey] = enabled }
    }

    suspend fun setKidsOnlyMode(enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            prefs[kidsOnlyModeKey] = enabled
            if (enabled) {
                prefs[kidsModeKey] = true
            }
        }
    }

    suspend fun setUserAgeGroup(ageGroup: UserAgeGroup) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            prefs[userAgeGroupKey] = ageGroup.name
            if (ageGroup == UserAgeGroup.KIDS_UNDER_12) {
                prefs[kidsModeKey] = true
            }
        }
    }

    suspend fun setOnboardingCompleted(completed: Boolean, currentVersionCode: Int? = null) {
        context.applicationContext.sacredPrefsDataStore.edit {
            it[onboardingCompletedKey] = completed
            if (completed) {
                it[tutorialVersionSeenKey] = UserPreferencesState.CURRENT_TUTORIAL_VERSION
                if (currentVersionCode != null && (it[lastSeenAppVersionCodeKey] ?: 0) == 0) {
                    it[lastSeenAppVersionCodeKey] = currentVersionCode
                }
            }
        }
    }

    suspend fun setCustomVoiceOverride(characterKey: String, language: AppLanguage, voiceId: String?) {
        val prefKey = voiceOverrideKeys["${characterKey}_${language.code}"] ?: return
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            if (voiceId.isNullOrBlank()) {
                prefs.remove(prefKey)
            } else {
                prefs[prefKey] = voiceId
            }
        }
    }

    suspend fun setDailyReminder(enabled: Boolean, hour: Int, minute: Int) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            prefs[dailyReminderEnabledKey] = enabled
            prefs[dailyReminderHourKey] = hour.coerceIn(0, 23)
            prefs[dailyReminderMinuteKey] = minute.coerceIn(0, 59)
        }
    }

    suspend fun setAutoSpeak(enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { it[autoSpeakKey] = enabled }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.applicationContext.sacredPrefsDataStore.edit { it[languageKey] = language.code }
    }

    suspend fun setTranslation(translation: BibleTranslation) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            if (translation.language == AppLanguage.SPANISH) {
                prefs[spanishTranslationKey] = translation.name
            } else {
                prefs[englishTranslationKey] = translation.name
            }
        }
    }

    suspend fun setInterpretationLens(lens: InterpretationLens) {
        context.applicationContext.sacredPrefsDataStore.edit { it[interpretationKey] = lens.name }
    }

    suspend fun setJesusVoice(preset: JesusVoicePreset) {
        context.applicationContext.sacredPrefsDataStore.edit { it[jesusVoiceKey] = preset.name }
    }

    suspend fun setMaryVoice(preset: MaryVoicePreset) {
        context.applicationContext.sacredPrefsDataStore.edit { it[maryVoiceKey] = preset.name }
    }

    suspend fun setSubtitlesEnabled(enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { it[subtitlesKey] = enabled }
    }

    suspend fun setSignLanguageEnabled(enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { it[signLanguageKey] = enabled }
    }

    suspend fun setContinuousListeningEnabled(enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { it[continuousListeningKey] = enabled }
    }

    suspend fun setSelectedAvatar(slotKey: String, avatarId: String) {
        val prefKey = avatarPrefKeys[slotKey] ?: return
        context.applicationContext.sacredPrefsDataStore.edit { it[prefKey] = avatarId }
    }

    suspend fun recordArcadeProgress(gameId: String, pointsEarned: Int, runTotalScore: Int, stageCleared: Int) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            val prevTotal = prefs[arcadeTotalPointsKey] ?: 0
            prefs[arcadeTotalPointsKey] = prevTotal + pointsEarned.coerceAtLeast(0)
            arcadeBestScoreKeys[gameId]?.let { key ->
                val prevBest = prefs[key] ?: 0
                if (runTotalScore > prevBest) {
                    prefs[key] = runTotalScore
                }
            }
            arcadeHighestStageKeys[gameId]?.let { key ->
                val prevStage = prefs[key] ?: 0
                if (stageCleared > prevStage) {
                    prefs[key] = stageCleared
                }
            }
        }
    }

    suspend fun setAutoCheckUpdatesOnline(enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { it[autoCheckUpdatesOnlineKey] = enabled }
    }

    suspend fun setAutoUpdateEnabled(enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            prefs[autoUpdateEnabledKey] = enabled
            if (enabled) {
                prefs[autoCheckUpdatesOnlineKey] = true
            }
        }
    }

    suspend fun markWhatsNewSeen(versionCode: Int) {
        context.applicationContext.sacredPrefsDataStore.edit {
            it[lastSeenAppVersionCodeKey] = versionCode
        }
    }

    suspend fun saveDailyBibleProgress(dayIndex: Int, segmentIndex: Int) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            prefs[dailyBibleDayIndexKey] = dayIndex.coerceAtLeast(0)
            prefs[dailyBibleSegmentIndexKey] = segmentIndex.coerceAtLeast(0)
        }
    }

    suspend fun setDailyBibleReaderCharacter(characterKey: String) {
        context.applicationContext.sacredPrefsDataStore.edit {
            it[dailyBibleReaderCharacterKey] = characterKey
        }
    }

    suspend fun markDailyBibleDayCompleted(dayIndex: Int) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            val current = prefs[completedBibleDaysKey]
                ?.split(",")
                ?.mapNotNull { it.trim().toIntOrNull() }
                ?.toMutableSet()
                ?: mutableSetOf()
            current.add(dayIndex)
            prefs[completedBibleDaysKey] = current.sorted().joinToString(",")
        }
    }

    suspend fun setSelectedWorldBibleId(worldBibleId: String) {
        context.applicationContext.sacredPrefsDataStore.edit {
            it[selectedWorldBibleIdKey] = worldBibleId
        }
    }

    suspend fun setSelectedHomeschoolGrade(gradeIndex: Int) {
        context.applicationContext.sacredPrefsDataStore.edit {
            it[selectedHomeschoolGradeKey] = gradeIndex.coerceIn(0, 6)
        }
    }

    suspend fun toggleHomeschoolLessonCompleted(lessonId: String) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            val current = prefs[completedHomeschoolLessonsKey]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toMutableSet()
                ?: mutableSetOf()
            if (lessonId in current) current.remove(lessonId) else current.add(lessonId)
            prefs[completedHomeschoolLessonsKey] = current.sorted().joinToString(",")
        }
    }

    suspend fun setThemeStyle(style: AppThemeStyle) {
        context.applicationContext.sacredPrefsDataStore.edit {
            it[themeStyleKey] = style.name
        }
    }

    suspend fun setGuiLayout(layout: AppGuiLayout) {
        context.applicationContext.sacredPrefsDataStore.edit {
            it[guiLayoutKey] = layout.name
        }
    }

    suspend fun setFeatureEnabled(featureId: String, enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            val current = prefs[disabledFeaturesKey]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toMutableSet()
                ?: mutableSetOf()
            if (enabled) current.remove(featureId) else current.add(featureId)
            prefs[disabledFeaturesKey] = current.sorted().joinToString(",")
        }
    }

    suspend fun applyCustomizationPreset(preset: FeatureCustomizationPreset) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            prefs[guiLayoutKey] = preset.recommendedLayout.name
            prefs[disabledFeaturesKey] = preset.disabledFeatureIds.sorted().joinToString(",")
        }
    }

    suspend fun setShowSectionLiaisons(enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            prefs[showSectionLiaisonsKey] = enabled
        }
    }

    suspend fun setLiaisonEnabled(liaisonId: String, enabled: Boolean) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            val current = prefs[disabledLiaisonsKey]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toMutableSet()
                ?: mutableSetOf()
            if (enabled) current.remove(liaisonId) else current.add(liaisonId)
            prefs[disabledLiaisonsKey] = current.sorted().joinToString(",")
        }
    }

    suspend fun setSignLanguageAvatar(avatarId: String) {
        context.applicationContext.sacredPrefsDataStore.edit { prefs ->
            prefs[signLanguageAvatarKey] = avatarId.ifBlank { "default_signer" }
        }
    }
}

class SacredLightRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) : SacredDataRepository {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(expectedUserId: String): String {
        val uid = auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
        check(uid == expectedUserId) { "Signed-in user changed; refusing cross-user access." }
        return uid
    }

    // --- JOURNAL ENTRIES ---

    override fun observeJournalEntries(userId: String): Flow<List<JournalEntry>> = flow {
        val uid = requireUserId(userId)
        val path = "users/$uid/journalEntries"
        emitAll(
            db.collection("users").document(uid).collection("journalEntries")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        JournalEntry::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    logStreamErrorIfActive(error, uid, path)
                    throw error
                }
        )
    }

    override suspend fun addJournalEntry(
        userId: String,
        title: String,
        content: String,
        category: JournalCategory,
        mood: JournalMood,
        scriptureRef: String?,
        familyShared: Boolean
    ): Result<Unit> {
        var docPath = "users/$userId/journalEntries"
        return try {
            val uid = requireUserId(userId)
            val cleanTitle = title.trim().take(120)
            val cleanContent = content.trim().take(5000)
            require(cleanTitle.isNotEmpty()) { "Please enter a title for your journal entry." }
            require(cleanContent.isNotEmpty()) { "Please write a few words for your reflection." }
            val cleanRef = scriptureRef?.trim()?.take(120)?.takeIf { it.isNotEmpty() }

            val docRef = db.collection("users").document(uid).collection("journalEntries").document()
            docPath = docRef.path

            val payload = mutableMapOf<String, Any?>(
                "userId" to uid,
                "title" to cleanTitle,
                "content" to cleanContent,
                "category" to category.name,
                "mood" to mood.name,
                "scriptureRef" to cleanRef,
                "familyShared" to familyShared,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }

            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    override suspend fun updateJournalEntry(
        userId: String,
        entryId: String,
        title: String,
        content: String,
        category: JournalCategory,
        mood: JournalMood,
        scriptureRef: String?,
        familyShared: Boolean
    ): Result<Unit> {
        val docPath = "users/$userId/journalEntries/$entryId"
        return try {
            val uid = requireUserId(userId)
            require(entryId.isNotBlank()) { "Journal entry ID is required for update." }
            val cleanTitle = title.trim().take(120)
            val cleanContent = content.trim().take(5000)
            require(cleanTitle.isNotEmpty()) { "Please enter a title for your journal entry." }
            require(cleanContent.isNotEmpty()) { "Please write a few words for your reflection." }
            val cleanRef = scriptureRef?.trim()?.take(120)

            val docRef = db.collection("users").document(uid)
                .collection("journalEntries").document(entryId)

            val updatePayload = mutableMapOf<String, Any>(
                "title" to cleanTitle,
                "content" to cleanContent,
                "category" to category.name,
                "mood" to mood.name,
                "familyShared" to familyShared,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (cleanRef.isNullOrEmpty()) {
                updatePayload["scriptureRef"] = FieldValue.delete()
            } else {
                updatePayload["scriptureRef"] = cleanRef
            }

            docRef.update(updatePayload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    override suspend fun deleteJournalEntry(userId: String, entryId: String): Result<Unit> {
        val docPath = "users/$userId/journalEntries/$entryId"
        return try {
            val uid = requireUserId(userId)
            require(entryId.isNotBlank()) { "Journal entry ID is required for deletion." }
            db.collection("users").document(uid)
                .collection("journalEntries").document(entryId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    // --- CHAT MESSAGES ---

    override fun observeChatMessages(userId: String): Flow<List<ChatMessageRecord>> = flow {
        val uid = requireUserId(userId)
        val path = "users/$uid/chatMessages"
        emitAll(
            db.collection("users").document(uid).collection("chatMessages")
                .orderBy("createdAt", Query.Direction.ASCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        ChatMessageRecord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    logStreamErrorIfActive(error, uid, path)
                    throw error
                }
        )
    }

    override suspend fun addChatMessage(
        userId: String,
        sender: MessageSender,
        text: String,
        mode: CompanionMode,
        scriptureRef: String?,
        kidsFriendly: Boolean
    ): Result<Unit> {
        var docPath = "users/$userId/chatMessages"
        return try {
            val uid = requireUserId(userId)
            val cleanText = text.trim().take(6000)
            require(cleanText.isNotEmpty()) { "Message text cannot be empty." }
            val cleanRef = scriptureRef?.trim()?.take(160)?.takeIf { it.isNotEmpty() }

            val docRef = db.collection("users").document(uid).collection("chatMessages").document()
            docPath = docRef.path

            val payload = mutableMapOf<String, Any?>(
                "userId" to uid,
                "sender" to sender.name,
                "text" to cleanText,
                "conversationMode" to mode.name,
                "scriptureRef" to cleanRef,
                "kidsFriendly" to kidsFriendly,
                "createdAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }

            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    override suspend fun clearChatHistory(userId: String): Result<Unit> {
        val path = "users/$userId/chatMessages"
        return try {
            val uid = requireUserId(userId)
            val docs = db.collection("users").document(uid)
                .collection("chatMessages")
                .get()
                .await()
            if (docs.isEmpty) return Result.success(Unit)
            val batch = db.batch()
            docs.documents.forEach { doc -> batch.delete(doc.reference) }
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    // --- SAVED BOOKMARKS ---

    override fun observeBookmarks(userId: String): Flow<List<SavedBookmark>> = flow {
        val uid = requireUserId(userId)
        val path = "users/$uid/savedBookmarks"
        emitAll(
            db.collection("users").document(uid).collection("savedBookmarks")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        SavedBookmark::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    logStreamErrorIfActive(error, uid, path)
                    throw error
                }
        )
    }

    override suspend fun toggleBookmark(
        userId: String,
        itemId: String,
        itemType: BookmarkType,
        title: String,
        subtitle: String,
        currentlySaved: Boolean
    ): Result<Unit> {
        val safeDocId = "${itemType.name.lowercase()}_${itemId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")}".take(100)
        val docPath = "users/$userId/savedBookmarks/$safeDocId"
        return try {
            val uid = requireUserId(userId)
            val docRef = db.collection("users").document(uid)
                .collection("savedBookmarks").document(safeDocId)

            if (currentlySaved) {
                docRef.delete().await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "itemId" to itemId.take(100),
                    "itemType" to itemType.name,
                    "title" to title.trim().take(160).ifEmpty { "Saved Item" },
                    "subtitle" to subtitle.trim().take(240),
                    "createdAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(
                e,
                if (currentlySaved) OperationType.DELETE else OperationType.CREATE,
                docPath
            )
            Result.failure(e)
        }
    }

    private fun logStreamErrorIfActive(error: Throwable, uid: String, path: String) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(exceptionToLog, OperationType.LIST, path)
        }
    }
}
