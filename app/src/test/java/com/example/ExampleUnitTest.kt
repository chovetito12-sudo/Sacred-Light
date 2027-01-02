package com.example

import com.example.data.ai.OfflineAiCompanionEngine
import com.example.data.model.AppFeatureModule
import com.example.data.model.AppGuiLayout
import com.example.data.model.AppLanguage
import com.example.data.model.AppThemeStyle
import com.example.data.model.ArcadeRankTier
import com.example.data.model.AvatarCharacterSlot
import com.example.data.model.BibleTranslation
import com.example.data.model.CanonizationStatus
import com.example.data.model.CompanionAvatarCatalog
import com.example.data.model.CompanionMode
import com.example.data.model.FeatureCustomizationPreset
import com.example.data.model.InterpretationLens
import com.example.data.model.MessageSender
import com.example.data.model.SignConcept
import com.example.data.museum.MuseumArtCategory
import com.example.data.offline.BibleReaderCharacter
import com.example.data.offline.HomeschoolGrade
import com.example.data.offline.HomeschoolSubject
import com.example.data.offline.LifeMomentFeeling
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.OfflineCatechismAndStoriesData
import com.example.data.offline.OfflineClassicalMegaStories
import com.example.data.offline.OfflineDailyBiblePlanData
import com.example.data.offline.OfflineDeepSaintChronicles
import com.example.data.offline.OfflineHomeschoolCurriculumData
import com.example.data.offline.OfflineKidsGardenData
import com.example.data.offline.OfflineLifeMomentsScriptureData
import com.example.data.offline.OfflinePrayersAndRosaryData
import com.example.data.offline.OfflineSacramentsPrepData
import com.example.data.offline.OfflineSacredLiteratureData
import com.example.data.offline.OfflineSacredMuseumAndManuscriptsData
import com.example.data.offline.OfflineSacredMusicLibraryData
import com.example.data.offline.OfflineSaintsCompendium
import com.example.data.offline.OfflineWorldBiblesAndHistoryData
import com.example.data.offline.WorldBibleGroup
import com.example.media.AudioCompanionManager
import com.example.media.DialogueVoiceParser
import com.example.media.SacredMusicTrack
import com.example.media.VoiceGenderClassifier
import com.example.media.VoiceProfile
import com.example.ui.components.CompanionEmotion
import com.example.ui.components.SideScrollerAdventure
import com.example.ui.components.StoryActorKind
import com.example.ui.components.StorySceneChoreographer
import com.example.ui.components.TopDownRpgAdventure
import com.example.util.AppUpdateAndSupportHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun v11_offline_compendiums_world_bibles_homeschool_library_and_games_are_loaded() {
        assertTrue("Expected versionCode >= 11", BuildConfig.VERSION_CODE >= 11)
        assertTrue("Expected non-blank versionName", BuildConfig.VERSION_NAME.isNotBlank())
        assertEquals("chovetito12@gmail.com", AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL)
        assertTrue("Expected 420+ saints/blessed/venerables", OfflineSaintsCompendium.allSaints.size >= 420)
        assertTrue(
            "Expected canonized, beatified, and non-canonized entries",
            OfflineSaintsCompendium.allSaints.count { it.canonizationStatus == CanonizationStatus.CANONIZED } >= 300 &&
                OfflineSaintsCompendium.allSaints.count { it.canonizationStatus == CanonizationStatus.BEATIFIED } >= 30 &&
                OfflineSaintsCompendium.allSaints.count { it.canonizationStatus == CanonizationStatus.NON_CANONIZED } >= 50
        )
        assertTrue("Expected today's saints non-empty", OfflineSaintsCompendium.todaysSaints().isNotEmpty())
        assertTrue("Expected 40+ apparitions", OfflineApparitionsCompendiumData.allApparitions.size >= 40)
        assertTrue("Expected 65+ prayers", OfflinePrayersAndRosaryData.prayers.size >= 65)
        assertTrue("Expected 10+ novenas", OfflinePrayersAndRosaryData.novenas.size >= 10)
        assertTrue("Expected 42+ life moments", OfflineLifeMomentsScriptureData.entries.size >= 42)
        assertTrue(
            "Expected addiction/recovery comfort entries",
            OfflineLifeMomentsScriptureData.entries.count { it.feeling == LifeMomentFeeling.ADDICTION_RECOVERY } >= 4
        )
        assertTrue(
            "Expected depression/darkness comfort entries",
            OfflineLifeMomentsScriptureData.entries.count { it.feeling == LifeMomentFeeling.DEPRESSION_DARKNESS } >= 4
        )
        assertTrue("Expected 22+ classical stories incl. Book of Mormon", OfflineCatechismAndStoriesData.classicalAnimatedStories.size >= 22)
        assertTrue("Expected 8+ public domain museum works", OfflineClassicalMegaStories.publicDomainMasterworks.size >= 8)

        // Expanded World Bibles (65 EN, 38 ES, Aramaic, Greek, Latin, Ethiopian 81-Book, Book of Mormon LDS) + 16 Full Offline Chapters
        assertTrue(
            "Expected 60+ English Bible translations",
            OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.ENGLISH).size >= 60
        )
        assertTrue(
            "Expected 35+ Spanish Bible translations",
            OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.SPANISH).size >= 35
        )
        assertTrue(
            "Expected Aramaic, Greek, Latin, Ethiopian & Book of Mormon editions",
            OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.ARAMAIC).isNotEmpty() &&
                OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.GREEK).isNotEmpty() &&
                OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.LATIN).isNotEmpty() &&
                OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.ETHIOPIAN).isNotEmpty() &&
                OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.BOOK_OF_MORMON).isNotEmpty()
        )
        assertTrue("Expected 115+ total world Bible editions", OfflineWorldBiblesAndHistoryData.allWorldEditions.size >= 115)
        assertTrue("Expected 16 full offline Bible chapters", OfflineWorldBiblesAndHistoryData.offlineFullBibleChapters.size >= 16)
        assertTrue("Expected 4+ Ethiopian canon books", OfflineWorldBiblesAndHistoryData.ethiopianUniqueBooks.size >= 4)
        assertTrue("Expected 6+ Book of Mormon passages", OfflineWorldBiblesAndHistoryData.bookOfMormonPassages.size >= 6)
        assertTrue("Expected 5+ Bible history chapters", OfflineWorldBiblesAndHistoryData.bibleHistoryChapters.size >= 5)
        assertTrue(
            "Expected Ethiopian Orthodox and Latter-day Saint interpretation lenses",
            InterpretationLens.entries.contains(InterpretationLens.ETHIOPIAN_ORTHODOX) &&
                InterpretationLens.entries.contains(InterpretationLens.LATTER_DAY_SAINT)
        )

        // Expanded Grand Sacred Art Museum (60+ offline works) & 18 Historic Manuscripts
        assertTrue(
            "Expected 60+ curated offline museum works",
            OfflineSacredMuseumAndManuscriptsData.curatedArtworks.size >= 60
        )
        assertTrue(
            "Expected 12+ curated sacred relics",
            OfflineSacredMuseumAndManuscriptsData.curatedArtworks.count { it.category == MuseumArtCategory.RELICS } >= 12
        )
        assertTrue(
            "Expected 12+ curated sacred statues",
            OfflineSacredMuseumAndManuscriptsData.curatedArtworks.count { it.category == MuseumArtCategory.STATUES } >= 12
        )
        assertTrue("Expected 28+ historical manuscripts", OfflineSacredMuseumAndManuscriptsData.historicalManuscripts.size >= 28)

        // 45+ Book Offline Saints & Christian Classics Literature Library (30 core + 15 Web App synced)
        assertTrue("Expected 45+ books", OfflineSacredLiteratureData.books.size >= 45)

        // Complete K–6 Faith-Based Homeschool Academy (7 Grades × 7 Subjects × 4 Quarters = 224 Offline Lessons)
        assertEquals(7, HomeschoolGrade.entries.size)
        assertTrue("Expected >= 7 homeschool subjects, got ${HomeschoolSubject.entries.size}", HomeschoolSubject.entries.size >= 7)
        assertTrue("Expected 224+ K-6 homeschool lessons", OfflineHomeschoolCurriculumData.allLessons.size >= 224)
        HomeschoolGrade.entries.forEach { grade ->
            assertTrue("Expected 7+ subjects/lessons for ${grade.name}", OfflineHomeschoolCurriculumData.lessonsFor(grade).size >= 7)
        }

        // Daily Bible Reading Plan with Pause & Continue + Character Reader Voices
        assertEquals(24, OfflineDailyBiblePlanData.readingPlan.size)
        OfflineDailyBiblePlanData.readingPlan.forEach { day ->
            assertTrue("Expected segmented verses for Day ${day.dayNumber}", day.segments.size >= 2)
            assertTrue("Expected daily prayer for Day ${day.dayNumber}", day.dailyPrayerEn.isNotBlank())
            assertTrue("Expected daily reflection for Day ${day.dayNumber}", day.dailyReflectionEn.isNotBlank())
        }
        assertEquals(7, BibleReaderCharacter.entries.size)

        val kidsEn = OfflineKidsGardenData.allKidsStoriesFor(AppLanguage.ENGLISH)
        val kidsEs = OfflineKidsGardenData.allKidsStoriesFor(AppLanguage.SPANISH)
        assertTrue("Expected 42+ EN kids stories, got ${kidsEn.size}", kidsEn.size >= 42)
        assertTrue("Expected 42+ ES kids stories, got ${kidsEs.size}", kidsEs.size >= 42)
        assertEquals("All EN kids story IDs must be unique", kidsEn.size, kidsEn.map { it.id }.toSet().size)
        assertEquals("All ES kids story IDs must be unique", kidsEs.size, kidsEs.map { it.id }.toSet().size)
        assertTrue("All EN kids stories must have deeply detailed scenes", kidsEn.all { s -> s.scenes.all { it.narration.length >= 200 } })

        // Expanded Offline Sacred Music (24 procedural tracks & 38 hymns with offline lyrics)
        assertTrue("Expected 24+ procedural tracks, got ${SacredMusicTrack.entries.size}", SacredMusicTrack.entries.size >= 24)
        assertTrue("Expected 38+ offline/free-access Catholic & Christian music entries", OfflineSacredMusicLibraryData.publicAccessHymns.size >= 38)
        assertEquals(
            SacredMusicTrack.HEROIC_RED_SEA,
            SacredMusicTrack.forStoryOrMood("Moses parts the Red Sea with courage", isKids = false)
        )

        // 8-Level Multi-Style Retro Side-Scrollers (4 Games) & 8-Chapter Top-Down RPGs (4 Games)
        assertEquals(4, SideScrollerAdventure.entries.size)
        SideScrollerAdventure.entries.forEach { adventure ->
            assertEquals("Expected 8 stages for ${adventure.id}", 8, adventure.stages.size)
        }
        assertEquals(4, TopDownRpgAdventure.entries.size)
        TopDownRpgAdventure.entries.forEach { rpg ->
            assertEquals("Expected 8 chapters for ${rpg.id}", 8, rpg.chapters.size)
        }
        assertEquals(ArcadeRankTier.PILGRIM_SEEKER, ArcadeRankTier.forPoints(0))
        assertEquals(ArcadeRankTier.VIRTUE_KNIGHT, ArcadeRankTier.forPoints(8500))
        assertEquals(ArcadeRankTier.GRAND_MASTER_LIGHT, ArcadeRankTier.forPoints(40000))

        // First Communion & Confirmation Preparation Center
        assertTrue("Expected 12+ sacraments lessons", OfflineSacramentsPrepData.lessons.size >= 12)
        assertTrue("Expected 8+ confirmation saints", OfflineSacramentsPrepData.confirmationSaintIdeas.size >= 8)
        assertTrue("Expected 5+ First Communion quiz Qs", OfflineSacramentsPrepData.firstCommunionQuiz.size >= 5)
        assertTrue("Expected 5+ Confirmation quiz Qs", OfflineSacramentsPrepData.confirmationQuiz.size >= 5)

        // 32-Avatar Gallery & Emotion Detection
        assertEquals(32, CompanionAvatarCatalog.allAvatars.size)
        assertEquals(8, CompanionAvatarCatalog.avatarsFor(AvatarCharacterSlot.JESUS).size)
        assertEquals(8, CompanionAvatarCatalog.avatarsFor(AvatarCharacterSlot.MARY).size)
        assertEquals(8, CompanionAvatarCatalog.avatarsFor(AvatarCharacterSlot.JUAN_DIEGO).size)
        assertEquals(8, CompanionAvatarCatalog.avatarsFor(AvatarCharacterSlot.ANGELS_SAINTS).size)
        assertEquals(
            CompanionEmotion.COMPASSIONATE_COMFORT,
            CompanionEmotion.detect("I am feeling sad and worried today", "", isListening = false, isSpeaking = false)
        )
        assertEquals(
            CompanionEmotion.JOYFUL_SMILE,
            CompanionEmotion.detect("Thank you so much! I am so happy and blessed!", "", isListening = false, isSpeaking = false)
        )
    }

    @Test
    fun story_choreographer_animates_characters_from_scene_text() {
        val whalePlan = StorySceneChoreographer.planFor(
            sceneHeading = "Inside the Gentle Whale",
            sceneText = "Jonah sailed across the ocean waves until a huge whale lifted him safely!",
            isKidsStyle = true
        )
        assertEquals(StoryActorKind.WHALE_AND_WAVES, whalePlan.primaryActor)

        val redSeaPlan = StorySceneChoreographer.planFor(
            sceneHeading = "Moses Parts the Red Sea",
            sceneText = "Moses lifted his staff and the Red Sea walls parted into a dry pathway.",
            isKidsStyle = false
        )
        assertEquals(StoryActorKind.MOSES_RED_SEA, redSeaPlan.primaryActor)

        val lionPlan = StorySceneChoreographer.planFor(
            sceneHeading = "Daniel in the Lions' Den",
            sceneText = "An angel calmed the roaring lions so they purred gently beside Daniel.",
            isKidsStyle = true
        )
        assertEquals(StoryActorKind.GENTLE_LION_PRAYER, lionPlan.primaryActor)

        val rosesPlan = StorySceneChoreographer.planFor(
            sceneHeading = "San Juan Diego y las Rosas",
            sceneText = "San Juan Diego recogió rosas de invierno en su tilma en el Tepeyac.",
            isKidsStyle = true
        )
        assertEquals(StoryActorKind.JUAN_DIEGO_ROSES, rosesPlan.primaryActor)
    }

    @Test
    fun voice_gender_classifier_accurately_detects_male_and_female_voices() {
        assertEquals(AudioCompanionManager.VoiceGender.MALE, VoiceGenderClassifier.classify("en-us-x-iol"))
        assertEquals(AudioCompanionManager.VoiceGender.MALE, VoiceGenderClassifier.classify("en-us-x-iom-local"))
        assertEquals(AudioCompanionManager.VoiceGender.MALE, VoiceGenderClassifier.classify("en-us-x-tpd-network"))
        assertEquals(AudioCompanionManager.VoiceGender.MALE, VoiceGenderClassifier.classify("es-us-x-esd"))
        assertEquals(AudioCompanionManager.VoiceGender.MALE, VoiceGenderClassifier.classify("es-es-x-eef-local"))
        assertEquals(AudioCompanionManager.VoiceGender.MALE, VoiceGenderClassifier.classify("en-US-SMTm00"))

        assertEquals(AudioCompanionManager.VoiceGender.FEMALE, VoiceGenderClassifier.classify("en-us-x-sfg"))
        assertEquals(AudioCompanionManager.VoiceGender.FEMALE, VoiceGenderClassifier.classify("en-us-x-tpf-local"))
        assertEquals(AudioCompanionManager.VoiceGender.FEMALE, VoiceGenderClassifier.classify("es-us-x-sfb"))
        assertEquals(AudioCompanionManager.VoiceGender.FEMALE, VoiceGenderClassifier.classify("es-es-x-eea-local"))
        assertEquals(AudioCompanionManager.VoiceGender.FEMALE, VoiceGenderClassifier.classify("en-US-SMTf00"))
    }

    @Test
    fun offline_ai_companion_engine_responds_instantly_across_modes_and_topics() {
        val bothTurns = OfflineAiCompanionEngine.generateReply(
            userMessage = "I am feeling anxious and overwhelmed today",
            mode = CompanionMode.BOTH,
            kidsMode = false,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.DRA
        )
        assertEquals(2, bothTurns.size)
        assertEquals(MessageSender.JESUS, bothTurns[0].sender)
        assertEquals(MessageSender.MARY, bothTurns[1].sender)
        assertTrue(bothTurns[0].reference.orEmpty().contains("Offline"))

        val saintTurns = OfflineAiCompanionEngine.generateReply(
            userMessage = "Tell me about Blessed Carlo Acutis",
            mode = CompanionMode.JESUS,
            kidsMode = false,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.KJV
        )
        assertEquals(1, saintTurns.size)
        assertTrue(saintTurns[0].message.contains("Carlo Acutis"))

        val helpTurns = OfflineAiCompanionEngine.generateReply(
            userMessage = "¿Dónde cambio las voces y el avatar de lengua de señas en los ajustes?",
            mode = CompanionMode.JUAN_DIEGO,
            kidsMode = true,
            language = AppLanguage.SPANISH,
            translation = BibleTranslation.WEB
        )
        assertEquals(1, helpTurns.size)
        assertEquals(MessageSender.JUAN_DIEGO, helpTurns[0].sender)
        assertTrue(helpTurns[0].reference.orEmpty().contains("Sin internet"))
    }

    @Test
    fun multi_character_dialogue_parser_switches_voices_for_speaking_characters() {
        val storyText = "At sunrise on Tepeyac Hill, Holy Mother Mary said: \"Do not let your heart be troubled, my littlest son.\" Then Jesus smiled and answered: \"Peace I leave with you always!\""
        val segments = DialogueVoiceParser.parse(
            rawText = storyText,
            defaultProfile = VoiceProfile.Narrator,
            language = AppLanguage.ENGLISH
        )
        assertTrue("Expected multiple cast voice segments, got ${segments.size}", segments.size >= 3)
        assertTrue("Expected a Mary voice segment", segments.any { it.profile is VoiceProfile.Mary })
        assertTrue("Expected a Jesus voice segment", segments.any { it.profile is VoiceProfile.Jesus })

        val spanishText = "En el jardín, la Virgen María susurró: «Lleva estas rosas con alegría». Y San Juan Diego respondió: «Gracias, Madre mía»."
        val esSegments = DialogueVoiceParser.parse(
            rawText = spanishText,
            defaultProfile = VoiceProfile.Narrator,
            language = AppLanguage.SPANISH
        )
        assertTrue("Expected Spanish cast switching", esSegments.size >= 3)
        assertTrue("Expected Mary segment in Spanish", esSegments.any { it.profile is VoiceProfile.Mary })
    }

    @Test
    fun word_synced_sign_language_themes_layouts_customizer_and_deep_chronicles() {
        // 39 Sign Language concepts with exact word matching + fingerspelling fallback
        assertEquals(39, SignConcept.entries.size)
        assertEquals(SignConcept.PEACE, SignConcept.detectFromWordAndContext("peace", "May peace be with you").first)
        assertEquals(SignConcept.LOVE, SignConcept.detectFromWordAndContext("amor", "El amor es paciente").first)
        assertEquals(SignConcept.JESUS, SignConcept.detectFromWordAndContext("Jesus", "Jesus blessed the children").first)
        val spellResult = SignConcept.detectFromWordAndContext("Zacchaeus", "Zacchaeus walked along the road")
        assertEquals(SignConcept.FINGERSPELL, spellResult.first)
        assertEquals('Z', spellResult.second)

        // 11 Visual Themes (6 core + 5 optional Web App companion themes), 4 GUI Layouts, 14 Modular Feature Toggles, 4 Presets
        assertTrue("Expected 11+ visual themes", AppThemeStyle.entries.size >= 11)
        assertEquals(4, AppGuiLayout.entries.size)
        assertEquals(14, AppFeatureModule.entries.size)
        assertEquals(4, FeatureCustomizationPreset.entries.size)

        // Every single saint in the 420+ compendium has a rich multi-chapter DeepSaintChronicle
        OfflineSaintsCompendium.allSaints.forEach { saint ->
            val chronicle = OfflineDeepSaintChronicles.chronicleFor(saint)
            assertTrue("Expected deep earlyLife for ${saint.id}", chronicle.earlyLifeEn.length >= 100)
            assertTrue("Expected deep dialogueMoment for ${saint.id}", chronicle.dialogueMomentEn.length >= 80)
            assertTrue("Expected closing prayer for ${saint.id}", chronicle.prayerEn.isNotBlank())
        }
    }

    @Test
    fun complete_offline_bibles_encyclopedia_parser_and_saint_artworks() {
        // 12 complete public-domain offline Bibles bundled in assets/bibles/
        assertEquals(12, com.example.data.offline.CompleteOfflineBibleRepository.editions.size)
        val totalBundledVerses = com.example.data.offline.CompleteOfflineBibleRepository.editions.sumOf { it.verseCount }
        assertTrue("Expected 300,000+ complete offline Bible verses, got $totalBundledVerses", totalBundledVerses >= 300_000)
        assertEquals("cpdv", com.example.data.offline.CompleteOfflineBibleRepository.closestCompleteIdFor("en_nabre", false))
        assertEquals("spaplatense", com.example.data.offline.CompleteOfflineBibleRepository.closestCompleteIdFor("es_straubinger", true))
        assertEquals("peshitta", com.example.data.offline.CompleteOfflineBibleRepository.closestCompleteIdFor("ar_peshitta", false))
        assertEquals("bom", com.example.data.offline.CompleteOfflineBibleRepository.closestCompleteIdFor("lds_bom", false))

        // Wikipedia multi-section plaintext parser cleanly splits sections & drops boilerplate
        val sampleWiki = """
            Saint Francis of Assisi was an Italian mystic and Catholic friar who founded the Franciscans.

            == Early life ==
            Born Giovanni di Pietro di Bernardone in Assisi in 1181, he grew up in a prosperous silk merchant family before experiencing a profound spiritual conversion.

            == Ministry ==
            He rebuilt San Damiano, embraced the lepers, and wrote the Canticle of the Creatures celebrating all creation.

            == References ==
            1. Celano biography.
        """.trimIndent()
        val (lead, sections) = com.example.data.encyclopedia.SacredEncyclopediaService.parseWikiPlaintextSections(sampleWiki)
        assertTrue(lead.contains("Italian mystic"))
        assertEquals(2, sections.size)
        assertEquals("Early life", sections[0].heading)
        assertEquals("Ministry", sections[1].heading)

        // Authentic newly bundled saint portraits resolve properly offline
        val joan = OfflineSaintsCompendium.allSaints.first { it.nameEn.contains("Joan of Arc", ignoreCase = true) }
        assertEquals(R.drawable.img_saint_joan_of_arc, OfflineSaintsCompendium.bundledArtworkFallbackFor(joan))
        val patrick = OfflineSaintsCompendium.allSaints.first { it.nameEn.contains("Patrick", ignoreCase = true) && it.eraPlaceEn.contains("Ireland", ignoreCase = true) }
        assertEquals(R.drawable.img_saint_patrick_bishop, OfflineSaintsCompendium.bundledArtworkFallbackFor(patrick))
    }

    @Test
    fun offline_art_bundle_manifests_and_files_are_complete() {
        val assetsRoot = java.io.File("src/main/assets")
        val saintsManifest = java.io.File(assetsRoot, "offline_art/saints_manifest.json")
        val museumManifest = java.io.File(assetsRoot, "offline_art/museum_manifest.json")
        val manuscriptManifest = java.io.File(assetsRoot, "offline_art/manuscript_manifest.json")
        val kidsManifest = java.io.File(assetsRoot, "offline_art/kids_manifest.json")

        assertTrue("saints_manifest.json must exist", saintsManifest.exists())
        assertTrue("museum_manifest.json must exist", museumManifest.exists())
        assertTrue("manuscript_manifest.json must exist", manuscriptManifest.exists())
        assertTrue("kids_manifest.json must exist", kidsManifest.exists())

        val saintsFiles = java.io.File(assetsRoot, "offline_art/saints").listFiles { f -> f.extension == "jpg" } ?: emptyArray()
        val museumFiles = java.io.File(assetsRoot, "offline_art/museum").listFiles { f -> f.extension == "jpg" } ?: emptyArray()
        val manuscriptFiles = java.io.File(assetsRoot, "offline_art/manuscripts").listFiles { f -> f.extension == "jpg" } ?: emptyArray()
        val kidsFiles = java.io.File(assetsRoot, "offline_art/kids").listFiles { f -> f.extension == "jpg" } ?: emptyArray()

        assertTrue("Expected 480+ bundled offline saint/apparition portraits, got ${saintsFiles.size}", saintsFiles.size >= 480)
        assertTrue("Expected 70+ bundled offline museum artworks, got ${museumFiles.size}", museumFiles.size >= 70)
        assertTrue("Expected 80+ bundled offline distinct manuscript folio scans, got ${manuscriptFiles.size}", manuscriptFiles.size >= 80)
        assertTrue("Expected 40+ bundled offline classical kids story artworks, got ${kidsFiles.size}", kidsFiles.size >= 40)
        assertTrue("Every bundled offline image must be non-empty", (saintsFiles + museumFiles + manuscriptFiles + kidsFiles).all { it.length() > 1500 })
    }

    @Test
    fun glossary_kids_faith_books_deduped_kids_bible_stories_and_deep_dossiers() {
        // Complete bilingual A-Z Religious Glossary
        val glossaryTerms = com.example.data.offline.OfflineReligiousGlossaryData.allTerms
        assertTrue("Expected 100+ glossary terms, got ${glossaryTerms.size}", glossaryTerms.size >= 100)
        assertTrue(
            "Every glossary term must have bilingual title, etymology, and definition",
            glossaryTerms.all { it.termEn.isNotBlank() && it.termEs.isNotBlank() && it.etymology.isNotBlank() && it.definitionEn.length >= 60 }
        )

        // Expanded & deduplicated Kids Stories (includes 15 new full-length Bible stories, excludes removed duplicates)
        val kidsEn = OfflineKidsGardenData.allKidsStoriesFor(AppLanguage.ENGLISH)
        val kidsEs = OfflineKidsGardenData.allKidsStoriesFor(AppLanguage.SPANISH)
        assertTrue("Expected 50+ deduplicated EN kids stories, got ${kidsEn.size}", kidsEn.size >= 50)
        assertTrue("Expected 50+ deduplicated ES kids stories, got ${kidsEs.size}", kidsEs.size >= 50)
        assertTrue("Deprecated duplicate kids_loaves_fish must be removed", kidsEn.none { it.id == "kids_loaves_fish" })
        assertTrue("Deprecated duplicate kids_queen_esther must be removed", kidsEn.none { it.id == "kids_queen_esther" })
        assertTrue("New Abraham & Stars story must be included", kidsEn.any { it.id == "kids_abraham_stars_full" })
        assertTrue("New Paul & Silas story must be included", kidsEs.any { it.id == "kids_paul_silas_midnight_full" })

        // 11 Offline Public-Domain Children's Faith Books
        val faithBooks = com.example.data.offline.OfflineKidsFaithBooksData.allBooks
        assertTrue("Expected 10+ offline kids faith books, got ${faithBooks.size}", faithBooks.size >= 10)
        faithBooks.forEach { book ->
            assertTrue("Expected 5+ chapters in ${book.id}", book.chapters.size >= 5)
            assertTrue("Expected rich bilingual chapters in ${book.id}", book.chapters.all { it.bodyEn.length >= 120 && it.bodyEs.length >= 100 })
        }

        // Deep Museum, Manuscript, Music, and Apparition dossiers
        OfflineSacredMuseumAndManuscriptsData.historicalManuscripts.forEach { ms ->
            val dossier = com.example.data.offline.OfflineDeepMuseumAndManuscriptNotes.manuscriptDossierFor(ms)
            assertTrue("Expected deep codex history for ${ms.id}", dossier.historicalOriginEn.length >= 100)
        }
        OfflineSacredMuseumAndManuscriptsData.curatedArtworks.forEach { art ->
            val note = com.example.data.offline.OfflineDeepMuseumAndManuscriptNotes.museumDossierFor(art.toLiveArtwork(isEs = false))
            assertTrue("Expected deep curatorial note for ${art.id}", note.historicalOriginEn.length >= 80)
        }
        OfflineSacredMusicLibraryData.publicAccessHymns.forEach { hymn ->
            val history = com.example.data.offline.OfflineSacredMusicHistoryData.dossierForHymn(hymn)
            assertTrue("Expected rich music creation story for ${hymn.id}", history.creationStoryEn.length >= 100)
        }
        OfflineApparitionsCompendiumData.allApparitions.forEach { app ->
            val detail = com.example.data.offline.OfflineDeepApparitionDetails.chronicleFor(app)
            assertTrue("Expected rich apparition historical narrative for ${app.id}", detail.historicalSettingEn.length >= 100)
        }
    }

    @Test
    fun chronological_saints_weights_and_historical_maps_are_bundled_offline() {
        val assetsRoot = java.io.File("src/main/assets")

        // 1. Chronological Saints, Martyrs, Blessed & Venerables Offline Register (1st–21st c.)
        val chronoFile = java.io.File(assetsRoot, "offline_data/chronological_saints_index.json")
        assertTrue("chronological_saints_index.json must exist offline", chronoFile.exists())
        val rawChrono = chronoFile.readText(Charsets.UTF_8)
        assertTrue("Expected compact JSON > 250 KB", rawChrono.length > 250_000)
        // Quick structural verification without requiring Android org.json stubs in pure JVM tests
        val entryMatches = Regex("\"n\":\"").findAll(rawChrono).count()
        assertTrue("Expected 3,800+ chronological saints/martyrs/blesseds/venerables, got $entryMatches", entryMatches >= 3800)
        assertTrue("Expected 1st century entries", rawChrono.contains("\"c\":1"))
        assertTrue("Expected 21st century entries", rawChrono.contains("\"c\":21"))
        assertTrue("Expected Venerables included", rawChrono.contains("\"st\":\"V\""))
        assertTrue("Expected Martyrs included", rawChrono.contains("\"st\":\"M\""))
        assertTrue("Expected Blessed included", rawChrono.contains("\"st\":\"B\""))

        // 2. Biblical Weights, Measures, Coinage & Sacred Time Reference + Interactive Converter
        val units = com.example.data.offline.OfflineBiblicalWeightsAndMeasuresData.allUnits
        assertTrue("Expected 20+ Biblical measure units, got ${units.size}", units.size >= 20)
        assertTrue("Expected interactive converter units", com.example.data.offline.OfflineBiblicalWeightsAndMeasuresData.converterUnits.size >= 16)
        assertTrue("Expected famous Bible measurement presets", com.example.data.offline.OfflineBiblicalWeightsAndMeasuresData.famousPresets.size >= 8)
        assertTrue(
            "Every unit must have bilingual names, metric/imperial equivalents, and examples",
            units.all { it.nameEn.isNotBlank() && it.nameEs.isNotBlank() && it.explanationEn.length >= 50 && it.famousExampleEn.isNotBlank() }
        )

        // 3. 22 Original Historical Biblical Maps & Holy Land Paintings bundled offline
        val mapsManifest = java.io.File(assetsRoot, "offline_art/maps_manifest.json")
        assertTrue("maps_manifest.json must exist", mapsManifest.exists())
        val mapFiles = java.io.File(assetsRoot, "offline_art/maps").listFiles { f -> f.extension == "jpg" } ?: emptyArray()
        assertEquals("Expected all 22 bundled original historical maps & Holy Land paintings", 22, mapFiles.size)
        assertTrue("Every bundled historical map image must be valid (> 4 KB)", mapFiles.all { it.length() > 4000 })
        val mapsCatalog = com.example.data.offline.OfflineBiblicalMapsData.allMaps
        assertTrue("Expected 34+ historical maps (22 bundled + 12 Web App synced), got ${mapsCatalog.size}", mapsCatalog.size >= 34)
        mapsCatalog.take(22).forEach { m ->
            assertTrue("Missing asset file for ${m.id}", java.io.File(assetsRoot, "offline_art/maps/${m.id}.jpg").exists())
            assertTrue("Expected rich historical description for ${m.id}", m.descriptionEn.length >= 100 && m.descriptionEs.length >= 100)
        }
        mapsCatalog.forEach { m ->
            assertTrue("Expected non-blank bilingual description for ${m.id}", m.descriptionEn.isNotBlank() && m.descriptionEs.isNotBlank())
        }
    }

    @Test
    fun privacy_policy_in_app_and_google_play_html_are_complete() {
        assertEquals(
            "com.aistudio.sacredlight.vkpqrm",
            com.example.ui.components.SacredLightPrivacyPolicyContent.PACKAGE_ID
        )
        assertTrue(
            "Expected at least 7 privacy policy sections",
            com.example.ui.components.SacredLightPrivacyPolicyContent.sections.size >= 7
        )
        val plainEn = com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(isEs = false)
        val plainEs = com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(isEs = true)
        assertTrue(plainEn.contains("chovetito12@gmail.com"))
        assertTrue(plainEn.contains("com.aistudio.sacredlight.vkpqrm"))
        assertTrue(plainEs.contains("chovetito12@gmail.com"))

        val htmlFile = java.io.File("../docs/privacy-policy.html")
        assertTrue("Standalone docs/privacy-policy.html must exist for Google Play", htmlFile.exists())
        val htmlText = htmlFile.readText(Charsets.UTF_8)
        assertTrue(htmlText.contains("com.aistudio.sacredlight.vkpqrm"))
        assertTrue(htmlText.contains("chovetito12@gmail.com"))
        assertTrue(htmlText.contains("Privacy Policy"))
    }

    @Test
    fun ai_chat_bible_quote_lookup_saints_and_apparitions_prophecies() {
        // 1. "Where in the Bible does it say X?" quote lookup (EN & ES + non-biblical proverb)
        val loveLookup = OfflineAiCompanionEngine.generateReply(
            userMessage = "Where in the Bible does it say \"love is patient\"?",
            mode = CompanionMode.JESUS,
            kidsMode = false,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.KJV
        )
        assertEquals(1, loveLookup.size)
        assertTrue("Expected 1 Corinthians 13:4–7", loveLookup[0].message.contains("1 Corinthians 13"))
        assertTrue("Expected citation in reference", loveLookup[0].reference.orEmpty().contains("1 Corinthians 13"))

        val misattributed = OfflineAiCompanionEngine.generateReply(
            userMessage = "Where does the Bible say God helps those who help themselves?",
            mode = CompanionMode.JESUS,
            kidsMode = false,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.DRA
        )
        assertTrue(misattributed[0].message.contains("not verbatim in the Bible", ignoreCase = true))

        val spanishLookup = OfflineAiCompanionEngine.generateReply(
            userMessage = "¿Dónde dice la Biblia todo lo puedo en Cristo?",
            mode = CompanionMode.MARY,
            kidsMode = false,
            language = AppLanguage.SPANISH,
            translation = BibleTranslation.WEB
        )
        assertTrue(spanishLookup[0].message.contains("Filipenses 4:13"))

        // 2. Saints, Martyrs, Blessed & Venerables inquiry
        val saintHierarchy = OfflineAiCompanionEngine.generateReply(
            userMessage = "What is the difference between a venerable, blessed, martyr, and saint?",
            mode = CompanionMode.JESUS,
            kidsMode = false,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.KJV
        )
        assertTrue(saintHierarchy[0].message.contains("Venerable"))
        assertTrue(saintHierarchy[0].message.contains("Blessed"))
        assertTrue(saintHierarchy[0].message.contains("4,000+"))

        // 3. Apparitions, Visions & Prophecies inquiry
        val fatimaReply = OfflineAiCompanionEngine.generateReply(
            userMessage = "Tell me about Our Lady of Fatima",
            mode = CompanionMode.MARY,
            kidsMode = false,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.DRA
        )
        assertTrue(fatimaReply[0].message.contains("1917"))
        assertTrue(fatimaReply[0].reference.orEmpty().contains("Fatima", ignoreCase = true))

        val ezekielVision = OfflineAiCompanionEngine.generateReply(
            userMessage = "Tell me about Ezekiel's vision of the dry bones",
            mode = CompanionMode.JESUS,
            kidsMode = false,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.KJV
        )
        assertTrue(ezekielVision[0].message.contains("Ezekiel 37"))
        assertTrue(ezekielVision[0].reference.orEmpty().contains("Ezekiel 37"))
    }

    @Test
    fun v16_apparitions_stigmata_faith_primer_earth_space_and_daily_news_parser() {
        // 1. Expanded Apparitions (Marian, Jesus, Saints, Angels) & Stigmata (Known + Lesser-Known)
        val allApps = OfflineApparitionsCompendiumData.allApparitions
        assertTrue("Expected 60+ apparitions across all kinds, got ${allApps.size}", allApps.size >= 60)
        assertTrue(
            "Expected Marian, Jesus, Saint, and Angel apparitions",
            allApps.any { com.example.data.offline.OfflineApparitionsAndStigmataExpansion.subjectKindFor(it) == com.example.data.offline.ApparitionSubjectKind.MARIAN } &&
                allApps.any { com.example.data.offline.OfflineApparitionsAndStigmataExpansion.subjectKindFor(it) == com.example.data.offline.ApparitionSubjectKind.JESUS } &&
                allApps.any { com.example.data.offline.OfflineApparitionsAndStigmataExpansion.subjectKindFor(it) == com.example.data.offline.ApparitionSubjectKind.SAINT } &&
                allApps.any { com.example.data.offline.OfflineApparitionsAndStigmataExpansion.subjectKindFor(it) == com.example.data.offline.ApparitionSubjectKind.ANGEL }
        )
        val stigmata = com.example.data.offline.OfflineApparitionsAndStigmataExpansion.allStigmata
        assertTrue("Expected 15+ stigmata profiles, got ${stigmata.size}", stigmata.size >= 15)
        assertTrue(
            "Expected both canonized/well-known and lesser-known/reported stigmata",
            stigmata.any { it.recognition == com.example.data.offline.StigmataRecognition.KNOWN_RECOGNIZED } &&
                stigmata.any { it.recognition == com.example.data.offline.StigmataRecognition.LESSER_KNOWN_REPORTED }
        )

        // 2. Front-of-App Core Faith & Universal Love Primer (Jesus' Love FIRST, Christian before Catholic, Ecumenism AFTER Catholic, Names of God starting with El Elyon AFTER Ecumenism)
        val pillars = com.example.ui.components.CoreFaithAndLovePrimerData.pillars
        assertEquals(8, pillars.size)
        assertEquals("jesus_love_respect", pillars.first().id)
        assertEquals("meaning_catholic", pillars[5].id)
        assertEquals("ecumenism_unity", pillars[6].id)
        assertEquals("names_of_god_el_elyon", pillars.last().id)
        assertTrue(pillars.any { it.id == "adoration_latria" && it.summaryEn.contains("God", ignoreCase = true) })
        assertTrue(pillars.any { it.id == "dulia_veneration" })
        assertTrue(pillars.any { it.id == "hyperdulia_mary" })
        assertTrue(pillars.any { it.id == "meaning_christian" })
        assertTrue(pillars.any { it.id == "meaning_catholic" && it.summaryEn.contains("universal", ignoreCase = true) })
        assertTrue(pillars.any { it.id == "ecumenism_unity" && it.headingEn.contains("Unity", ignoreCase = true) && it.summaryEn.contains("oikoumen", ignoreCase = true) })

        // 3. Expanded Earth, Environment, Science, Medicine, Energy, Endangered Species, Space & Spirit Hub
        val earthEntries = com.example.data.offline.OfflineEarthStewardshipData.entries
        assertTrue("Expected 20+ Earth & Space entries, got ${earthEntries.size}", earthEntries.size >= 20)
        com.example.data.offline.EarthTopicCategory.entries.forEach { cat ->
            assertTrue("Expected entries for ${cat.name}", earthEntries.any { it.category == cat })
        }

        // 4. Daily News Hub Feeds, Offline Fallbacks & RSS/Atom XML Parser
        val feeds = com.example.data.news.SacredNewsRepository.trustedFeeds
        assertTrue("Expected feeds for both Earth/Space and Faith desks", feeds.any { it.desk == com.example.data.news.NewsDesk.EARTH_SCIENCE_SPACE } && feeds.any { it.desk == com.example.data.news.NewsDesk.RELIGIOUS_PERSPECTIVES })
        assertTrue("Expected curated offline news briefs", com.example.data.news.SacredNewsRepository.curatedOfflineFallbackArticles().size >= 8)

        val sampleRss = """
            <rss version="2.0"><channel>
              <item>
                <title><![CDATA[NASA Satellites Track Coral Reef Recovery]]></title>
                <link>https://earthobservatory.nasa.gov/images/sample</link>
                <description><![CDATA[<p>New open-access imagery reveals thriving reefs &amp; healthier waters.</p>]]></description>
                <pubDate>Fri, 25 Dec 2026 08:00:00 GMT</pubDate>
              </item>
            </channel></rss>
        """.trimIndent()
        val parsed = com.example.data.news.SacredNewsRepository.parseRssOrAtomXml(
            xml = sampleRss,
            sourceName = "NASA Earth Observatory",
            desk = com.example.data.news.NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = com.example.data.news.NewsPerspective.SPACE_TECH
        )
        assertEquals(1, parsed.size)
        assertEquals("NASA Satellites Track Coral Reef Recovery", parsed[0].title)
        assertEquals("https://earthobservatory.nasa.gov/images/sample", parsed[0].sourceUrl)
        assertTrue(parsed[0].summary.contains("thriving reefs & healthier waters"))

        // 5. Offline AI responds accurately to Dulia/Hyperdulia/Latria and Stigmata queries
        val duliaReply = OfflineAiCompanionEngine.generateReply(
            userMessage = "What is the difference between dulia, hyperdulia, and adoration?",
            mode = CompanionMode.JESUS,
            kidsMode = false,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.DRA
        )
        assertTrue(duliaReply[0].message.contains("latria", ignoreCase = true))
        assertTrue(duliaReply[0].message.contains("Hyperdulia", ignoreCase = true))

        val stigmataReply = OfflineAiCompanionEngine.generateReply(
            userMessage = "Tell me about religious stigmata",
            mode = CompanionMode.MARY,
            kidsMode = false,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.DRA
        )
        assertTrue(stigmataReply[0].message.contains("Padre Pio", ignoreCase = true))
    }

    @Test
    fun v17_expanded_novenas_gutenberg_archive_thumbnails_news_images_and_facebook_contact() {
        // 1. Expanded Novenas (Well-Known Classics + Lesser-Known Hidden Gems)
        val novenas = OfflinePrayersAndRosaryData.novenas
        assertTrue("Expected 40+ complete 9-day novenas, got ${novenas.size}", novenas.size >= 40)
        assertTrue(
            "Expected both classic and lesser-known novenas",
            novenas.count { !it.isLesserKnown } >= 15 && novenas.count { it.isLesserKnown } >= 15
        )
        assertTrue(
            "Every novena must have 9 bilingual intentions and closing prayers",
            novenas.all { it.dailyIntentionsEn.size == 9 && it.dailyIntentionsEs.size == 9 && it.closingPrayerEn.isNotBlank() }
        )

        // 2. Gutenberg.org & Archive.org Religious Resources with Thumbnails (Zero 'gutenburg' typos)
        val resources = OfflineCatechismAndStoriesData.externalResources
        assertTrue("Expected 20+ external faith resources, got ${resources.size}", resources.size >= 20)
        assertTrue("Expected Gutenberg.org religious links", resources.count { it.url.contains("gutenberg.org") } >= 6)
        assertTrue("Expected Archive.org religious links", resources.count { it.url.contains("archive.org") } >= 6)
        assertTrue("No 'gutenburg' typo allowed", resources.none { it.url.contains("gutenburg", ignoreCase = true) || it.titleEn.contains("gutenburg", ignoreCase = true) })
        assertTrue("Every external resource must have a visual thumbnail", resources.all { it.thumbnailRes != 0 })
        assertEquals("Archive.org", com.example.data.model.ResearchSource.INTERNET_ARCHIVE.labelEn)
        assertEquals("Gutenberg.org", com.example.data.model.ResearchSource.PROJECT_GUTENBERG.labelEn)

        // 3. News RSS/Atom Thumbnail Extraction & Fallback Artwork
        val rssWithImage = """
            <rss version="2.0" xmlns:media="http://search.yahoo.com/mrss/"><channel>
              <item>
                <title>Forest Wildlife Sanctuary Expands</title>
                <link>https://news.mongabay.com/example</link>
                <media:thumbnail url="https://images.example.org/forest_thumb.jpg" />
                <description>Protected corridors help endangered birds recover.</description>
              </item>
            </channel></rss>
        """.trimIndent()
        val parsed = com.example.data.news.SacredNewsRepository.parseRssOrAtomXml(
            xml = rssWithImage,
            sourceName = "Mongabay",
            desk = com.example.data.news.NewsDesk.EARTH_SCIENCE_SPACE,
            perspective = com.example.data.news.NewsPerspective.WILDLIFE_NATURE
        )
        assertEquals(1, parsed.size)
        assertEquals("https://images.example.org/forest_thumb.jpg", parsed[0].imageUrl)
        com.example.data.news.NewsPerspective.entries.forEach { p ->
            assertTrue("Expected fallback drawable for $p", com.example.data.news.SacredNewsRepository.fallbackArtworkResFor(p) != 0)
        }

        // 4. Developer Facebook Profile added to Contacts & Privacy Policy
        assertEquals(
            "https://www.facebook.com/profile.php?id=61585885597790",
            AppUpdateAndSupportHelper.DEVELOPER_FACEBOOK_URL
        )
        assertTrue(
            com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(false)
                .contains("61585885597790")
        )
        val htmlText = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(htmlText.contains("https://www.facebook.com/profile.php?id=61585885597790"))
    }

    @Test
    fun v19_consecrations_kids_singalong_midi_tabs_community_moderator_art_and_multi_style_games() {
        // 1. Full Consecrations, Rosaries/Chaplets & Complete Novena Instructions
        assertTrue(
            "Expected >= 12 consecrations",
            com.example.data.offline.OfflineConsecrationsAndFullRosariesData.allConsecrations.size >= 12
        )
        assertTrue(
            "Every consecration must have preparation steps and full prayer",
            com.example.data.offline.OfflineConsecrationsAndFullRosariesData.allConsecrations.all {
                it.instructionsEn.size >= 3 && it.fullPrayerEn.length >= 120 && it.fullPrayerEs.length >= 100
            }
        )
        assertTrue(
            "Expected >= 8 additional rosaries & chaplets",
            com.example.data.offline.OfflineConsecrationsAndFullRosariesData.allAdditionalRosariesAndChaplets.size >= 8
        )
        assertTrue(com.example.data.offline.OfflineConsecrationsAndFullRosariesData.fullNovenaInstructionsEn.size >= 6)

        // 2. Kids Prayers & Bouncing-Ball Sing-Along Songs/Hymns/Canticles with Tablature
        assertEquals(15, com.example.data.offline.OfflineKidsPrayersAndSongsData.kidsPrayers.size)
        assertTrue(
            "Expected 20+ kids sing-along songs/hymns/canticles",
            com.example.data.offline.OfflineKidsPrayersAndSongsData.kidsSingAlongSongs.size >= 20
        )
        assertTrue(
            "Every kids sing-along song must have beat-synced bouncing-ball steps and guitar/piano tabs",
            com.example.data.offline.OfflineKidsPrayersAndSongsData.kidsSingAlongSongs.all {
                it.steps.size >= 4 && it.guitarTab.isNotBlank() && it.pianoNotes.isNotBlank()
            }
        )

        // 3. Offline MIDI Sanctuary (65+ Works), Inline Hymn Tabs & Universal Tablature Studio (45+ Sheets)
        assertTrue(
            "Expected 65+ MIDI works, got ${com.example.data.offline.OfflineMidiAndTablatureData.sacredMidiLibrary.size}",
            com.example.data.offline.OfflineMidiAndTablatureData.sacredMidiLibrary.size >= 65
        )
        assertTrue(
            "Expected both known and lesser-known MIDI works with playable MIDI notes",
            com.example.data.offline.OfflineMidiAndTablatureData.sacredMidiLibrary.count { it.isLesserKnown } >= 15 &&
                com.example.data.offline.OfflineMidiAndTablatureData.sacredMidiLibrary.all { it.midiNotes.size >= 8 }
        )
        assertTrue(
            "Expected 45+ standalone tablature sheets, got ${com.example.data.offline.OfflineMidiAndTablatureData.standaloneTablatureLibrary.size}",
            com.example.data.offline.OfflineMidiAndTablatureData.standaloneTablatureLibrary.size >= 45
        )
        val transposed = com.example.data.offline.OfflineMidiAndTablatureData.transposeChords("C G Am F", 2)
        assertTrue("Expected C transposed +2 semitones to D, got $transposed", transposed.startsWith("D "))

        // 4. Community Pre-Upload Content Moderator (Blocks NSFW/profane/PII/off-topic, allows Faith)
        val allowedPost = com.example.data.community.CommunityContentModerator.moderateMessageOrReply(
            "Please pray for my grandmother's healing in Jesus' name. Peace and blessings!"
        )
        assertTrue("Faith prayer post must be allowed", allowedPost.allowed)

        val blockedExplicit = com.example.data.community.CommunityContentModerator.moderateMessageOrReply(
            "Check out this explicit porn sexting content"
        )
        assertTrue("Explicit/sexual content must be blocked", !blockedExplicit.allowed)

        val blockedPii = com.example.data.community.CommunityContentModerator.moderateMessageOrReply(
            "Please pray for me and call 555-867-5309 or email test@example.com"
        )
        assertTrue("Personal contact PII must be blocked", !blockedPii.allowed)

        val blockedOffTopic = com.example.data.community.CommunityContentModerator.moderateMessageOrReply(
            "Selling used lawnmower tires for fifty bucks pickup today only"
        )
        assertTrue("Non-faith off-topic classified ad must be blocked", !blockedOffTopic.allowed)

        // 5. Devotional Art Galleries (All 6 Sacred Themes Populated Offline)
        val galleryItems = com.example.data.offline.OfflineDevotionalArtGalleryData.allDevotionalArtworks
        assertTrue("Expected 50+ devotional artworks, got ${galleryItems.size}", galleryItems.size >= 50)
        com.example.data.offline.DevotionalArtTheme.entries
            .filter { it != com.example.data.offline.DevotionalArtTheme.ALL }
            .forEach { theme ->
                assertTrue("Expected artworks for ${theme.name}", galleryItems.count { it.theme == theme } >= 6)
            }

        // 6. Multi-Style Games (Anime, Cartoony & Realistic across 8 games × 8 levels = 64 levels!)
        val allStyles = SideScrollerAdventure.entries.map { it.visualStyle }.toSet() +
            TopDownRpgAdventure.entries.map { it.visualStyle }.toSet()
        assertEquals(
            "Expected Anime, Cartoony, and Realistic visual styles represented",
            com.example.ui.components.GameVisualStyle.entries.toSet(),
            allStyles
        )
        assertEquals(6, com.example.ui.components.PlayableHeroAvatar.entries.size)
        assertTrue(
            com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(false)
                .contains("Auto-Moderated", ignoreCase = true)
        )
    }

    @Test
    fun v20_feedback_polls_whats_new_auto_update_and_privacy_updates() {
        // 1. Suggestion / Petition Moderation allows constructive app ideas & blocks explicit/PII/spam
        val validSuggestion = com.example.data.community.CommunityContentModerator.moderateSuggestion(
            title = "Add Gregorian Chant Sleep Timer",
            body = "Please add an optional offline timer feature in Sacred Music so chants fade gently at bedtime."
        )
        assertTrue("Valid feature petition must be allowed", validSuggestion.allowed)

        val validSpanishSuggestion = com.example.data.community.CommunityContentModerator.moderateSuggestion(
            title = "Agregar más oraciones para niños",
            body = "Me gustaría sugerir agregar una nueva función de oraciones de la mañana en el jardín infantil."
        )
        assertTrue("Valid Spanish feature petition must be allowed", validSpanishSuggestion.allowed)

        val blockedExplicitSuggestion = com.example.data.community.CommunityContentModerator.moderateSuggestion(
            title = "Add explicit porn feature",
            body = "Please add nsfw adult sexting content to the app."
        )
        assertTrue("Explicit suggestion must be blocked", !blockedExplicitSuggestion.allowed)

        val blockedLinkSuggestion = com.example.data.community.CommunityContentModerator.moderateSuggestion(
            title = "Check my website feature",
            body = "Visit https://spam-example.com for more app ideas."
        )
        assertTrue("External link in suggestion must be blocked", !blockedLinkSuggestion.allowed)

        assertEquals(7, com.example.data.community.SuggestionCategory.entries.size)
        assertEquals(3, com.example.data.community.PollVoteChoice.entries.size)

        // 2. Automatic "What's New" Showcase & Update Detection Logic
        val changelog = com.example.ui.components.SacredLightReleaseChangelog.releases
        assertTrue("Expected at least 4 version releases in changelog", changelog.size >= 4)
        assertTrue(
            "Changelog must document permanent feedback polls and auto-update",
            changelog.any { rel ->
                rel.highlights.any { it.titleEn.contains("Poll", ignoreCase = true) } &&
                    rel.highlights.any { it.titleEn.contains("Auto-Update", ignoreCase = true) }
            }
        )

        val returningUserPrefs = com.example.data.model.UserPreferencesState(
            onboardingCompleted = true,
            tutorialVersionSeen = com.example.data.model.UserPreferencesState.CURRENT_TUTORIAL_VERSION,
            lastSeenAppVersionCode = 20,
            autoUpdateEnabled = true
        )
        assertTrue("Returning user upgrading to v21 must automatically see What's New", returningUserPrefs.shouldShowWhatsNew(21))
        val upToDateUserPrefs = returningUserPrefs.copy(lastSeenAppVersionCode = 21)
        assertTrue("User who already saw v21 What's New should not see it repeatedly", !upToDateUserPrefs.shouldShowWhatsNew(21))

        // 3. Play-Compliant Auto-Update Guidance & Updated Privacy Policy
        assertTrue(
            com.example.util.AppUpdateAndSupportHelper.getPlayAutoUpdateGuidance(false)
                .contains("Google Play", ignoreCase = true)
        )
        val policyEn = com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(false)
        assertTrue("Privacy policy must disclose Suggestion Polls", policyEn.contains("Petition Polls", ignoreCase = true))
        assertTrue("Privacy policy must disclose Play Auto-Update", policyEn.contains("Auto-Update", ignoreCase = true))
        assertTrue("Privacy policy must disclose What's New tracking", policyEn.contains("What's New", ignoreCase = true))

        val htmlFile = java.io.File("../docs/privacy-policy.html")
        val htmlText = htmlFile.readText(Charsets.UTF_8)
        assertTrue("HTML privacy policy must mention Petition Polls", htmlText.contains("Petition Polls", ignoreCase = true))
        assertTrue("HTML privacy policy must mention Auto-Update", htmlText.contains("Auto-Update", ignoreCase = true))
    }

    @Test
    fun v21_voices_120_bibles_spanish_music_midi_thumbnails_games_quiz_and_email_alerts() {
        // 1. Strict EN/ES Voice Genders + 8 Warm Natural Feminine Voices for Holy Mother Mary
        assertEquals(8, com.example.data.model.MaryVoicePreset.entries.size)
        assertEquals(4, com.example.data.model.JesusVoicePreset.entries.size)
        com.example.data.model.JesusVoicePreset.entries.forEach { preset ->
            assertTrue("Jesus preset ${preset.name} must have masculine pitch <= 0.95", preset.pitch <= 0.95f)
        }
        com.example.data.model.MaryVoicePreset.entries.forEach { preset ->
            assertTrue("Mary preset ${preset.name} must have natural warm pitch", preset.pitch in 0.96f..1.14f)
            assertTrue("Mary preset ${preset.name} must have fluid natural rate", preset.rate in 0.85f..1.02f)
        }
        val juanDiegoVoice = com.example.data.model.SaintVoiceCatalog.forSaint("saint_juan_diego")
        assertTrue("Saint Juan Diego must be strictly masculine", !juanDiegoVoice.isFemaleVoice && juanDiegoVoice.pitch <= 0.96f)
        // Strict Spanish & English male/female Google TTS voice ID checks
        assertEquals(AudioCompanionManager.VoiceGender.MALE, VoiceGenderClassifier.classify("es-es-x-eed-local"))
        assertEquals(AudioCompanionManager.VoiceGender.MALE, VoiceGenderClassifier.classify("es-us-x-esd-network"))
        assertEquals(AudioCompanionManager.VoiceGender.FEMALE, VoiceGenderClassifier.classify("es-es-x-eec-local"))
        assertEquals(AudioCompanionManager.VoiceGender.MALE, VoiceGenderClassifier.classify("es-us-x-esf-network"))
        assertEquals(AudioCompanionManager.VoiceGender.FEMALE, VoiceGenderClassifier.classify("es-us-x-sfb-network"))

        // 2. Synced 120 Offline World Bibles Everywhere (Zero Downloads Needed)
        assertTrue("Expected 120+ offline World Bibles, got ${OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount}", OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount >= 120)
        assertEquals(OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount, OfflineWorldBiblesAndHistoryData.allWorldEditions.size)

        // 3. Expanded 12+ Category Unified Museum (Holy Mother Mary, Jesus, Father, Holy Spirit, Saints, Earth, Relics, Statues, Paintings, Icons, Cathedrals, Stained Glass, Illuminated Manuscripts, Angels, All)
        assertTrue("Expected 12+ MuseumArtCategory entries", MuseumArtCategory.entries.size >= 12)
        assertTrue(MuseumArtCategory.entries.contains(MuseumArtCategory.HOLY_MOTHER_MARY))
        assertTrue(MuseumArtCategory.entries.contains(MuseumArtCategory.JESUS_CHRIST))
        assertTrue(MuseumArtCategory.entries.contains(MuseumArtCategory.GOD_THE_FATHER))
        assertTrue(MuseumArtCategory.entries.contains(MuseumArtCategory.THE_HOLY_SPIRIT))
        assertTrue(MuseumArtCategory.entries.contains(MuseumArtCategory.THE_SAINTS))
        assertTrue(MuseumArtCategory.entries.contains(MuseumArtCategory.RELICS))

        // 4. Massive Spanish Hymns, MIDI & Tablature Library
        assertTrue(
            "Expected 32+ Spanish hymns in OfflineSpanishSacredMusicExpansion",
            com.example.data.offline.OfflineSpanishSacredMusicExpansion.spanishCatholicAndChristianHymns.size >= 32
        )
        assertTrue(
            "Expected 70+ total offline hymns/canticles",
            OfflineSacredMusicLibraryData.publicAccessHymns.size >= 70
        )
        assertTrue(
            "Expected 65+ playable MIDI works",
            com.example.data.offline.OfflineMidiAndTablatureData.sacredMidiLibrary.size >= 65
        )
        assertTrue(
            "Expected 45+ standalone tablature sheets",
            com.example.data.offline.OfflineMidiAndTablatureData.standaloneTablatureLibrary.size >= 45
        )

        // 5. Real Remote Cover Thumbnail & og:image Extraction
        assertEquals(
            "https://www.gutenberg.org/cache/epub/1653/pg1653.cover.medium.jpg",
            com.example.data.offline.UniqueSacredArtworkResolver.resolveRemoteBookCoverUrl("https://www.gutenberg.org/ebooks/1653")
        )
        assertEquals(
            "https://archive.org/services/img/imitationofchris00thom",
            com.example.data.offline.UniqueSacredArtworkResolver.resolveRemoteBookCoverUrl("https://archive.org/details/imitationofchris00thom")
        )
        val sampleHtml = """<html><head><meta property="og:image" content="https://cdn.example.org/photo.jpg" /></head></html>"""
        assertEquals(
            "https://cdn.example.org/photo.jpg",
            com.example.data.news.SacredNewsRepository.extractMetaImageUrl(sampleHtml)
        )

        // 6. Distinct Per-Game Default Avatars & 12 Unique Cartoony Quiz Scenes (Zero Repeated Artwork!)
        val sideDefaults = SideScrollerAdventure.entries.map {
            com.example.ui.components.PlayableHeroAvatar.defaultForGame(it.id)
        }.toSet()
        assertTrue("Expected distinct default heroes across side-scrollers", sideDefaults.size >= 3)
        val quizQuestions = com.example.ui.components.CartoonyBibleQuizCatalog.allQuestions
        assertEquals(12, quizQuestions.size)
        assertEquals(
            "Every Cartoony Bible Quiz question must have a unique scene",
            12,
            quizQuestions.map { it.scene }.toSet().size
        )

        // 7. Suggestion Email Notification Policy & Release Notes v21+
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.first().versionCode >= 21)
        assertTrue(
            com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(false)
                .contains("chovetito12@gmail.com")
        )
        val htmlText = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue("HTML privacy policy must mention v21 email alerts", htmlText.contains("chovetito12@gmail.com"))
    }

    @Test
    fun v22_ecumenism_instruments_full_songs_4500_saints_and_matched_artwork() {
        // 1. Ecumenism pillar right after Catholic in Heart of the Faith
        val pillars = com.example.ui.components.CoreFaithAndLovePrimerData.pillars
        assertTrue(pillars.size >= 7)
        assertEquals("meaning_catholic", pillars[5].id)
        assertEquals("ecumenism_unity", pillars[6].id)
        assertTrue(pillars[6].scriptureEn.contains("John 17:21"))

        // 2. 18 Playable Instruments (expanded from 9) + Dynamic Instrument Tablature Renderer + 24 Full Multi-Verse Sing-Along Songs
        assertTrue("Expected 18+ instruments, got ${com.example.media.MidiInstrument.entries.size}", com.example.media.MidiInstrument.entries.size >= 18)
        com.example.media.MidiInstrument.entries.forEach { inst ->
            val rendered = com.example.data.offline.InstrumentTablatureRenderer.formatTablatureForInstrument(
                instrument = inst,
                guitarTab = "e|---0---3---0---1---|",
                chordsText = "C  G  Am  F",
                pianoNotes = "C4 E4 G4 | G4 B4 D5",
                isEs = false
            )
            assertTrue("Instrument ${inst.name} must render non-blank tablature", rendered.isNotBlank())
        }
        val singAlongSongs = com.example.data.offline.OfflineKidsPrayersAndSongsData.kidsSingAlongSongs
        assertTrue("Expected 24+ full kids sing-along songs, got ${singAlongSongs.size}", singAlongSongs.size >= 24)
        assertTrue(
            "Every kids sing-along song must be expanded to full multi-verse length (>= 8 bouncing-ball steps)",
            singAlongSongs.all { it.steps.size >= 8 }
        )

        // 3. Expanded Modern/Contemporary Saints + 4,000+ Chronological Offline Saints Engine
        val modernCount = com.example.data.offline.OfflineModernAndContemporarySaints.modernWitnesses.size
        assertTrue("Expected 50+ newly authored modern/contemporary saints/blessed/venerables, got $modernCount", modernCount >= 50)
        assertTrue(
            "Expected OfflineSaintsCompendium.allSaints to include newly merged modern saints (520+)",
            OfflineSaintsCompendium.allSaints.size >= 520
        )
        val chronoAssetFile = java.io.File("src/main/assets/offline_data/chronological_saints_index.json")
        assertTrue("Expected chronological_saints_index.json asset", chronoAssetFile.exists())
        val chronoCount = com.example.data.offline.OfflineFullSaintsExpansionEngine
            .countChronologicalEntriesInRawJson(chronoAssetFile.readText(Charsets.UTF_8))
        assertTrue("Expected 3,800+ chronological saints in offline asset, got $chronoCount", chronoCount >= 3800)
        assertEquals(2 to 14, com.example.data.offline.OfflineFullSaintsExpansionEngine.parseFeastDate("14 February", "valentine"))
        assertEquals(7 to 26, com.example.data.offline.OfflineFullSaintsExpansionEngine.parseFeastDate("July 26", "anne"))
        assertTrue(com.example.data.offline.OfflineFullSaintsExpansionEngine.inferIsFemale("Catherine of Siena", "Virgin and Doctor"))
        assertTrue(!com.example.data.offline.OfflineFullSaintsExpansionEngine.inferIsFemale("Francis of Assisi", "Friar and Founder"))

        // 4. Author/Subject-Matched Prayer Artwork, Distinct Per-Bead Rosary Artwork (12 per decade), and Distinct Per-Day Novena Artwork (9 per novena)
        assertEquals(
            "saint_francis",
            com.example.data.offline.UniqueSacredArtworkResolver.resolveAuthorOrSubjectArtKey(
                id = "pr_peace",
                titleEn = "Prayer of Saint Francis",
                authorOrSourceEn = "Attributed to St. Francis of Assisi"
            )
        )
        assertEquals(
            "saint_teresa_avila",
            com.example.data.offline.UniqueSacredArtworkResolver.resolveAuthorOrSubjectArtKey(
                id = "pr_teresa",
                titleEn = "Nada Te Turbe",
                authorOrSourceEn = "St. Teresa of Ávila"
            )
        )
        assertEquals(
            "statue_st_michael_rome",
            com.example.data.offline.UniqueSacredArtworkResolver.resolveAuthorOrSubjectArtKey(
                id = "pr_michael",
                titleEn = "Prayer to Saint Michael the Archangel",
                authorOrSourceEn = "Pope Leo XIII"
            )
        )
        assertEquals(
            "saint_faustina",
            com.example.data.offline.UniqueSacredArtworkResolver.resolveAuthorOrSubjectArtKey(
                id = "chaplet_divine_mercy",
                titleEn = "Chaplet of Divine Mercy",
                authorOrSourceEn = "St. Faustina Kowalska"
            )
        )

        // Verify EVERY Rosary Mystery (all 20!) has 12 DISTINCT per-bead artwork keys
        com.example.data.model.RosaryMysterySet.entries.forEach { set ->
            for (decade in 0..4) {
                val beadKeys = com.example.data.offline.UniqueSacredArtworkResolver.rosaryBeadArtworkKeys(set, decade)
                assertEquals("Expected 12 bead artworks for ${set.name} decade $decade", 12, beadKeys.size)
                assertEquals(
                    "All 12 beads in ${set.name} decade $decade must have DISTINCT artworks",
                    12,
                    beadKeys.toSet().size
                )
            }
        }

        // Verify EVERY 9-Day Novena has 9 DISTINCT per-day artwork keys
        OfflinePrayersAndRosaryData.novenas.forEach { nov ->
            val dayKeys = com.example.data.offline.UniqueSacredArtworkResolver.novenaDayArtworkKeys(
                novenaId = nov.id,
                titleEn = nov.titleEn,
                patronEn = nov.patronEn
            )
            assertEquals("Expected 9 daily artworks for ${nov.id}", 9, dayKeys.size)
            assertEquals("All 9 days of ${nov.id} must have DISTINCT artworks", 9, dayKeys.toSet().size)
        }

        // 5. Release Notes v22+
        assertTrue(
            "Expected release changelog versionCode >= 22",
            com.example.ui.components.SacredLightReleaseChangelog.releases.first().versionCode >= 22
        )
    }

    @Test
    fun v23_section_atmospheres_synced_tutorial_privacy_and_web_guide() {
        // 1. All 4 immersive full-section visual atmospheres exist with valid light & dark M3 color schemes
        val atmospheres = com.example.ui.theme.SectionAtmosphere.entries
        assertTrue("Expected 4+ section atmospheres, got ${atmospheres.size}", atmospheres.size >= 4)
        atmospheres.forEach { atmo ->
            assertTrue("Missing EN badge for ${atmo.name}", atmo.badgeEn.isNotBlank())
            assertTrue("Missing ES badge for ${atmo.name}", atmo.badgeEs.isNotBlank())
            assertTrue("Missing EN motto for ${atmo.name}", atmo.mottoEn.isNotBlank())
            assertTrue("Missing ES motto for ${atmo.name}", atmo.mottoEs.isNotBlank())
            val light = com.example.ui.theme.colorSchemeForAtmosphere(atmo, darkTheme = false)
            val dark = com.example.ui.theme.colorSchemeForAtmosphere(atmo, darkTheme = true)
            assertTrue(
                "Light & dark backgrounds must differ for ${atmo.name}",
                light.background != dark.background
            )
        }

        // 2. Privacy Policy (in-app & standalone HTML) synced with Ecumenism, 9 instruments, 4,400+ saints & 4 visual atmospheres
        val policyEn = com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(isEs = false)
        assertTrue(policyEn.contains("Ecumenism"))
        assertTrue(policyEn.contains("4,400+"))
        assertTrue(policyEn.contains("9 live playable instruments"))
        assertTrue(policyEn.contains("Cathedral-Museum"))
        assertTrue(policyEn.contains("Cartoony Kids Garden"))
        assertTrue(policyEn.contains("Cozy Library Journal"))
        assertTrue(policyEn.contains("Majestic Creation Earth"))

        val htmlPolicy = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(htmlPolicy.contains("Ecumenism"))
        assertTrue(htmlPolicy.contains("4,400+"))
        assertTrue(htmlPolicy.contains("Cathedral-Museum Library Treasury"))

        // 3. Cross-Platform Web App (PWA) & Sync Guide exists with Android, iOS, Windows & Linux guidance
        val webGuideFile = java.io.File("../docs/WEB_APP_CROSS_PLATFORM_GUIDE.md")
        assertTrue("Expected docs/WEB_APP_CROSS_PLATFORM_GUIDE.md to exist", webGuideFile.exists())
        val webGuide = webGuideFile.readText(Charsets.UTF_8)
        assertTrue(webGuide.contains("Android") && webGuide.contains("iOS") && webGuide.contains("Windows") && webGuide.contains("Linux"))
        assertTrue(webGuide.contains("Firebase"))

        // 4. Release Notes v23+
        assertTrue(
            "Expected release changelog versionCode >= 23",
            com.example.ui.components.SacredLightReleaseChangelog.releases.first().versionCode >= 23
        )
    }

    @Test
    fun v24_weekly_stories_ebooks_earth_family_howto_and_user_music_sharing() {
        // 1. Weekly Auto-Generated Stories (Classical & Kids) + permanent archive JSON round-trip
        val weekKey = com.example.data.ai.WeeklyAutoStoryRepository.currentWeekKey()
        assertTrue("Expected YYYY-Www weekKey, got $weekKey", Regex("""\d{4}-W\d{2}""").matches(weekKey))

        val sampleSaint = com.example.data.offline.OfflineSaintsCompendium.allSaints.first()
        val samplePassage = com.example.data.offline.OfflineScriptureData.offlineScriptures.first()
        val classicalWeekly = com.example.data.ai.WeeklyAutoStoryRepository.buildOfflineWeeklyStory(
            storyId = "weekly_classical_test_1",
            weekKey = weekKey,
            audience = com.example.data.ai.GeneratedStoryAudience.CLASSICAL,
            useSaint = true,
            saint = sampleSaint,
            scripture = samplePassage,
            artPathOrUri = null,
            artAttrEn = "Bundled Sacred Light Art",
            artAttrEs = "Arte incluido en Sacred Light"
        )
        val kidsWeekly = com.example.data.ai.WeeklyAutoStoryRepository.buildOfflineWeeklyStory(
            storyId = "weekly_kids_test_1",
            weekKey = weekKey,
            audience = com.example.data.ai.GeneratedStoryAudience.KIDS,
            useSaint = false,
            saint = sampleSaint,
            scripture = samplePassage,
            artPathOrUri = null,
            artAttrEn = "Bundled Sacred Light Art",
            artAttrEs = "Arte incluido en Sacred Light"
        )
        val classicalConverted = com.example.data.ai.WeeklyAutoStoryRepository.toClassicalStory(classicalWeekly)
        val kidsConverted = com.example.data.ai.WeeklyAutoStoryRepository.toKidsStory(kidsWeekly, isEs = false)
        assertTrue(classicalConverted.scenes.size >= 3)
        assertTrue(kidsConverted.scenes.size >= 3)
        assertEquals("SAINT", classicalWeekly.sourceCategory)
        assertEquals("BIBLE", kidsWeekly.sourceCategory)
        assertTrue(classicalConverted.subtitleEn.contains(weekKey))
        assertTrue(kidsConverted.subtitle.contains(weekKey))

        // 2. Archive.org & Gutenberg.org Christian/Catholic Ebooks + In-App Ebook parser & asset selector
        val curatedBooks = com.example.data.network.InAppEbookRepository.curatedChristianCatholicBooks
        assertTrue("Expected 25+ curated Gutenberg/Archive books, found ${curatedBooks.size}", curatedBooks.size >= 25)
        curatedBooks.forEach { book ->
            assertTrue("Book ${book.id} missing cover thumbnail", book.thumbnailUrl?.startsWith("https://") == true)
            assertTrue("Book ${book.id} missing readable asset", book.downloads.isNotEmpty())
            assertTrue(
                "Book ${book.id} must resolve a readable in-app asset",
                com.example.data.network.InAppEbookRepository.pickBestReadableAsset(book) != null
            )
        }
        val stripped = com.example.data.network.InAppEbookRepository.stripHtmlToReadableProse(
            "<h1>Chapter I</h1><p>Peace &amp; love to all creation.</p><script>alert(1)</script>"
        )
        assertTrue(stripped.contains("Peace & love"))
        org.junit.Assert.assertFalse(stripped.contains("alert"))
        val chapters = com.example.data.network.InAppEbookRepository.splitLongTextIntoChapters(
            "CHAPTER I\nThe Beginning\n\n" + "Grace and peace be with you always. ".repeat(60) +
                "\n\nCHAPTER II\nStewardship\n\n" + "Care for one another and the Earth. ".repeat(60),
            fallbackTitle = "Test Book"
        )
        assertTrue("Expected at least 2 chapters, got ${chapters.size}", chapters.size >= 2)
        assertEquals("1.0 MB", com.example.data.network.InAppEbookRepository.formatFileSize(1_048_576L))

        // 3. Expanded Earth Stewardship: Environmental Science, Climate Change & Medicine
        val earthEntries = com.example.data.offline.OfflineEarthStewardshipData.entries
        assertTrue(earthEntries.count { it.category == com.example.data.offline.EarthTopicCategory.SCIENCE_MEDICINE } >= 4)
        assertTrue(earthEntries.count { it.category == com.example.data.offline.EarthTopicCategory.CLIMATE_CHANGE } >= 4)
        assertTrue(earthEntries.count { it.category == com.example.data.offline.EarthTopicCategory.MEDICINE_WELLNESS } >= 3)

        // 4. Family, Home, Morals, Values, Ethics, Self-Help & Self-Sufficient How-To Workshop
        val howToGuides = com.example.data.offline.OfflineFamilyHomeHowToData.guides
        assertTrue("Expected 14+ family & how-to guides, found ${howToGuides.size}", howToGuides.size >= 14)
        com.example.data.offline.FamilyHowToCategory.entries.forEach { cat ->
            assertTrue("Category ${cat.name} must have at least one guide", howToGuides.any { it.category == cat })
        }
        val combinedHowToText = howToGuides.joinToString(" ") {
            "${it.titleEn} ${it.subtitleEn} ${it.stepsEn.joinToString(" ")}"
        }.lowercase()
        listOf(
            "moral", "ethic", "self-help", "knit", "sew", "cook", "garden",
            "fish", "carpentry", "weld", "science", "prospect", "engineering", "architecture"
        ).forEach { topic ->
            assertTrue("Family/How-To workshop missing requested topic '$topic'", combinedHowToText.contains(topic))
        }

        // 5. User Music Creator Studio & Auto-Generated 6-String Tablature + Ensemble Instruments
        val templates = com.example.data.music.UserCreatedMusicRepository.starterTemplates
        assertTrue(templates.size >= 3)
        val generatedTab = com.example.data.music.UserCreatedMusicRepository.autoGenerateGuitarTabFromNotesAndChords(
            melodyNotes = "C4 E4 G4 C5 A4 G4 E4 C4",
            chordsLine = "C - F - G - C",
            keySignature = "C Major"
        )
        listOf("e|", "B|", "G|", "D|", "A|", "E|").forEach { stringPrefix ->
            assertTrue("Generated guitar tab missing string $stringPrefix", generatedTab.contains(stringPrefix))
        }
        val customSong = com.example.data.music.UserCreatedSong(
            id = "song_test_1",
            title = "Morning Praise in the Garden",
            composerName = "Maria",
            lyrics = "Morning sun shines on the hills,\nLord of grace our spirit fills,\nPeace and love through every day,\nGuide our family on Your way.",
            instrument = com.example.media.MidiInstrument.ACOUSTIC_GUITAR.name,
            secondaryInstruments = listOf(com.example.media.MidiInstrument.CELESTIAL_HARP.name),
            bpm = 96,
            keySignature = "G Major",
            chordsLine = "G - C - D - G",
            melodyNotes = "G4 B4 D5 G5 E5 D5 B4 G4",
            tablature = generatedTab,
            sourceType = com.example.data.music.UserCreatedSong.SOURCE_DOWNLOADED,
            sharedPostId = "shared_post_42"
        )
        assertEquals("Morning Praise in the Garden", customSong.title)
        assertEquals(com.example.media.MidiInstrument.ACOUSTIC_GUITAR, customSong.primaryMidiInstrument())
        assertEquals(listOf(com.example.media.MidiInstrument.CELESTIAL_HARP), customSong.ensembleInstruments())
        assertEquals(com.example.data.music.UserCreatedSong.SOURCE_DOWNLOADED, customSong.sourceType)

        // 6. Community Shared Music pre-upload auto-moderation
        val allowedSong = com.example.data.community.CommunityContentModerator.moderateSharedSong(
            title = customSong.title,
            description = "A peaceful sunrise hymn for family prayer.",
            lyrics = customSong.lyrics,
            chordsLine = customSong.chordsLine,
            tablature = customSong.tablature,
            melodyNotes = customSong.melodyNotes
        )
        assertTrue("Wholesome praise song must be allowed", allowedSong.allowed)

        val blockedExplicitSong = com.example.data.community.CommunityContentModerator.moderateSharedSong(
            title = "Bad Song",
            description = "Explicit content",
            lyrics = "Some explicit porn lyrics with https://spam.example.com and email me@test.com",
            chordsLine = "C - G",
            tablature = generatedTab,
            melodyNotes = "C4 E4 G4"
        )
        org.junit.Assert.assertFalse("Explicit/link/PII song must be blocked", blockedExplicitSong.allowed)

        // 7. Synced Privacy Policy (in-app & HTML) + v24 Release Changelog
        val policyEn = com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(isEs = false)
        assertTrue(policyEn.contains("Music Creator Studio"))
        assertTrue(policyEn.contains("Shared Music"))
        assertTrue(policyEn.contains("In-App Ebook Viewer"))
        assertTrue(policyEn.contains("Climate Change"))
        assertTrue(policyEn.contains("How-To Workshop"))

        val htmlPolicy = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(htmlPolicy.contains("Music Creator Studio"))
        assertTrue(htmlPolicy.contains("Shared Music"))
        assertTrue(htmlPolicy.contains("In-App Ebook Viewer"))
        assertTrue(htmlPolicy.contains("Climate Change"))
        assertTrue(htmlPolicy.contains("How-To Workshop"))

        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.first().versionCode >= 24)
    }

    @Test
    fun v25_names_of_god_jw_revolving_daily_notif_glossary_history_intercessors_and_writings() {
        // 1. Names of God right after Ecumenism starting with EL ELYON
        val pillars = com.example.ui.components.CoreFaithAndLovePrimerData.pillars
        assertEquals("ecumenism_unity", pillars[6].id)
        assertEquals("names_of_god_el_elyon", pillars[7].id)
        val namesOfGod = com.example.ui.components.CoreFaithAndLovePrimerData.namesOfGod
        assertTrue("Expected 12+ sacred names of God, got ${namesOfGod.size}", namesOfGod.size >= 12)
        assertEquals("EL ELYON", namesOfGod.first().nameEn)
        assertTrue(namesOfGod.first().originalScript.isNotBlank())

        // 2. Jehovah's Witnesses perspective across InterpretationLens, OfflineTranslationsData, World Bibles & News
        assertTrue(com.example.data.model.InterpretationLens.entries.contains(com.example.data.model.InterpretationLens.JEHOVAHS_WITNESS))
        assertTrue(
            com.example.data.offline.OfflineTranslationsData.interpretationNote(
                com.example.data.model.InterpretationLens.JEHOVAHS_WITNESS,
                AppLanguage.ENGLISH
            ).contains("Jehovah", ignoreCase = true)
        )
        assertTrue(com.example.data.offline.OfflineExpandedBibleHistoryData.jehovahsWitnessTopics.size >= 5)
        assertTrue(com.example.data.news.NewsPerspective.entries.contains(com.example.data.news.NewsPerspective.JEHOVAHS_WITNESS))
        assertTrue(com.example.data.news.SacredNewsRepository.trustedFeeds.any { it.perspective == com.example.data.news.NewsPerspective.JEHOVAHS_WITNESS })

        // 3. Revolving Daily Prayer, Devotional & Reflection + Reliable Daily Notification Schedule Math
        val cycles = com.example.data.offline.OfflineDailyRevolvingDevotionsData.entries
        assertTrue("Expected 14+ rotating daily cycles, got ${cycles.size}", cycles.size >= 14)
        val dayA = com.example.data.offline.OfflineDailyRevolvingDevotionsData.entryForDayOfYear(100)
        val dayB = com.example.data.offline.OfflineDailyRevolvingDevotionsData.entryForDayOfYear(101)
        assertTrue("Consecutive days must revolve to distinct devotions", dayA.dayIndex != dayB.dayIndex)
        assertTrue(dayA.dailyPrayerEn.length >= 60 && dayA.devotionalBodyEn.length >= 60 && dayA.reflectionPromptEn.length >= 60)

        val fixedNow = java.util.Calendar.getInstance().apply {
            set(2026, java.util.Calendar.DECEMBER, 26, 9, 0, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }
        val nextPastTime = com.example.notifications.DailyReminderScheduler.computeNextTriggerCalendar(8, 0, fixedNow.timeInMillis)
        assertTrue("When target time already passed today, next trigger must be tomorrow", nextPastTime.timeInMillis > fixedNow.timeInMillis)
        assertEquals(27, nextPastTime.get(java.util.Calendar.DAY_OF_MONTH))
        val nextLaterToday = com.example.notifications.DailyReminderScheduler.computeNextTriggerCalendar(20, 30, fixedNow.timeInMillis)
        assertEquals(26, nextLaterToday.get(java.util.Calendar.DAY_OF_MONTH))

        // 4. Expanded Multi-Faith Glossary covering all perspectives in the app
        val glossaryTerms = com.example.data.offline.OfflineReligiousGlossaryData.allTerms
        assertTrue(glossaryTerms.any { it.id == "gl_el_elyon" })
        assertTrue(glossaryTerms.any { it.id == "gl_kingdom_hall" })
        assertTrue(glossaryTerms.any { it.id == "gl_theosis" })
        assertTrue(glossaryTerms.any { it.id == "gl_tewahedo_tabot" })
        assertTrue(glossaryTerms.any { it.id == "gl_five_solas" })
        assertTrue(glossaryTerms.any { it.id == "gl_book_of_mormon_term" })
        assertTrue(glossaryTerms.any { it.id == "gl_torah" })
        assertTrue(glossaryTerms.any { it.id == "gl_tawhid" })
        assertTrue(glossaryTerms.any { it.id == "gl_dharma" })

        // 5. Expanded 12-Chapter Detailed Bible History with full stories & Scripture/historical references
        val historyChapters = com.example.data.offline.OfflineWorldBiblesAndHistoryData.bibleHistoryChapters
        assertTrue("Expected 12+ detailed Bible history chapters, got ${historyChapters.size}", historyChapters.size >= 12)
        assertTrue(
            "Every Bible history chapter must include a full story, key figures, and Scripture/historical references",
            historyChapters.all {
                it.fullStoryEn.length >= 120 &&
                    it.fullStoryEs.length >= 100 &&
                    it.keyFiguresEn.isNotBlank() &&
                    it.scriptureAndHistoricalRefs.isNotBlank()
            }
        )

        // 6. Extensive Intercessors & Patron Saints Guide
        assertEquals(7, com.example.data.offline.OfflineIntercessorGuideData.howToBeIntercessorSteps.size)
        assertEquals(6, com.example.data.offline.OfflineIntercessorGuideData.howToAskForIntercessionSteps.size)
        val petitions = com.example.data.offline.OfflineIntercessorGuideData.allPetitions
        assertTrue("Expected 30+ life petitions & patron saints, got ${petitions.size}", petitions.size >= 30)
        assertTrue(
            "Every petition must include patron saints, why-go history, step-by-step instructions, and full bilingual prayer",
            petitions.all {
                it.patronSaintsEn.isNotBlank() &&
                    it.whyGoToThemEn.length >= 60 &&
                    it.howToPrayInstructionsEn.length >= 40 &&
                    it.fullPrayerEn.length >= 100 &&
                    it.fullPrayerEs.length >= 100
            }
        )

        // 7. Community Prayers, Writings & Testimonies pre-upload moderation
        val allowedWriting = com.example.data.community.CommunityContentModerator.moderatePrayerOrWriting(
            title = "Thanking El Elyon for Healing My Mother",
            body = "After nine days of praying with St. Peregrine and our parish, the scan came back clear. Praise God for His mercy!",
            scriptureRef = "Psalm 103:2-3"
        )
        assertTrue("Wholesome faith testimony must pass moderation", allowedWriting.allowed)

        val blockedWriting = com.example.data.community.CommunityContentModerator.moderatePrayerOrWriting(
            title = "Spam Link",
            body = "Click https://spam.example.org for porn and free crypto money now!",
            scriptureRef = ""
        )
        org.junit.Assert.assertFalse("Explicit/spam writing must be blocked", blockedWriting.allowed)

        // 8. Synced Privacy Policy & v25 Changelog
        val policyEn = com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(isEs = false)
        assertTrue(policyEn.contains("El Elyon"))
        assertTrue(policyEn.contains("Intercessors"))
        assertTrue(policyEn.contains("RECEIVE_BOOT_COMPLETED"))
        assertTrue(policyEn.contains("Prayers, Writings & Testimonies"))
        val htmlPolicy = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(htmlPolicy.contains("El Elyon"))
        assertTrue(htmlPolicy.contains("Intercessors"))
        assertTrue(htmlPolicy.contains("RECEIVE_BOOT_COMPLETED"))
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.first().versionCode >= 25)
    }

    @Test
    fun v26_spanish_mary_voices_howto_handbooks_ai_prayer_studio_and_synced_counts() {
        // 1. Feminine Spanish Holy Mother Mary voice presets (Guadalupe & Star of the Sea)
        val guadalupe = com.example.data.model.MaryVoicePreset.GUADALUPE_GRACE
        val starOfSea = com.example.data.model.MaryVoicePreset.STAR_OF_THE_SEA
        assertTrue("Guadalupe preset pitch must stay warm feminine >= 1.0f", guadalupe.pitch >= 1.0f)
        assertTrue("Star of the Sea preset pitch must stay warm feminine >= 1.0f", starOfSea.pitch >= 1.0f)
        assertTrue(
            "All 8 Mary presets must keep feminine pitch >= 1.0f",
            com.example.data.model.MaryVoicePreset.entries.all { it.pitch >= 1.0f }
        )

        // 2. Home How-To Deep Supplements (all 10 categories) + 22 Downloadable Handbooks
        com.example.data.offline.FamilyHowToCategory.entries.forEach { cat ->
            val sup = com.example.data.offline.OfflineFamilyHowToHandbooksData.supplements[cat]
            assertTrue("Expected deep supplement for $cat", sup != null)
            assertTrue("Expected rich prep steps for $cat", sup!!.prepChecklistEn.size >= 2 && sup.prepChecklistEs.size >= 2)
            assertTrue("Expected measurements/pro tips for $cat", sup.proTechniquesEn.size >= 2 && sup.proTechniquesEs.size >= 2)
            assertTrue("Expected troubleshooting fixes for $cat", sup.troubleshootingEn.size >= 2)
        }
        val handbooks = com.example.data.offline.OfflineFamilyHowToHandbooksData.handbooks
        assertTrue("Expected 20+ downloadable Home How-To handbooks, got ${handbooks.size}", handbooks.size >= 20)
        assertTrue(
            "Every handbook must provide valid downloadable Gutenberg/Archive ebook assets",
            handbooks.all { hb ->
                val item = hb.toPublicDomainItem(isEs = false)
                item.downloads.isNotEmpty() &&
                    item.pageUrl.startsWith("https://") &&
                    hb.summaryEn.length >= 40 &&
                    hb.summaryEs.length >= 40
            }
        )

        // 3. AI One-of-a-Kind Custom Prayer Studio (Offline Composer across Scripture, Saints & El Elyon)
        val paramsEn = com.example.data.ai.AiPrayerParameters(
            circumstance = com.example.data.ai.PrayerCircumstance.HEALING_SICKNESS,
            customSituation = "My father is recovering after heart surgery",
            specificPetition = "Complete recovery, peaceful sleep, and strength for our family",
            sourceBasis = com.example.data.ai.PrayerSourceBasis.ALL_SACRED_SOURCES,
            scriptureFocus = "Psalm 91",
            saintInspiration = "St. Padre Pio",
            lengthTone = com.example.data.ai.PrayerLengthTone.LITURGICAL_NOVENA,
            includeSaintStory = true,
            includeScriptureCitations = true
        )
        val prayerTurnsEn = com.example.data.ai.OfflineAiPrayerComposer.composeOfflinePrayer(
            params = paramsEn,
            mode = CompanionMode.BOTH,
            language = AppLanguage.ENGLISH,
            translation = BibleTranslation.KJV
        )
        assertEquals(2, prayerTurnsEn.size)
        assertTrue(prayerTurnsEn[0].message.contains("heart surgery"))
        assertTrue(prayerTurnsEn[0].message.contains("Complete recovery"))
        assertTrue(prayerTurnsEn[0].message.contains("Psalm 91"))
        assertTrue(prayerTurnsEn[0].message.contains("St. Padre Pio"))
        assertTrue(prayerTurnsEn[0].message.contains("El Elyon"))

        val spanishTranslation = BibleTranslation.entries.first { it.language == AppLanguage.SPANISH }
        val prayerTurnsEs = com.example.data.ai.OfflineAiPrayerComposer.composeOfflinePrayer(
            params = paramsEn.copy(sourceBasis = com.example.data.ai.PrayerSourceBasis.DIRECTLY_SCRIPTURE),
            mode = CompanionMode.MARY,
            language = AppLanguage.SPANISH,
            translation = spanishTranslation
        )
        assertEquals(1, prayerTurnsEs.size)
        assertTrue(prayerTurnsEs[0].message.contains("Psalm 91"))
        assertTrue(prayerTurnsEs[0].message.contains("Amén"))

        // 4. Unified Live Catalog Metrics (single source of truth matching real data lists)
        val m = com.example.data.offline.SacredLightCatalogMetrics
        assertEquals(OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount, m.offlineBiblesCount)
        assertEquals(OfflineSaintsCompendium.allSaints.size, m.santoralSaintsCount)
        assertEquals(OfflinePrayersAndRosaryData.prayers.size, m.prayersCount)
        assertEquals(OfflinePrayersAndRosaryData.novenas.size, m.novenasCount)
        assertEquals(com.example.data.offline.OfflineIntercessorGuideData.allPetitions.size, m.intercessorPetitionsCount)
        assertEquals(com.example.data.offline.OfflineReligiousGlossaryData.allTerms.size, m.glossaryTermsCount)
        assertEquals(com.example.data.offline.OfflineFamilyHomeHowToData.guides.size, m.familyHowToGuidesCount)
        assertEquals(com.example.data.offline.OfflineFamilyHowToHandbooksData.handbooks.size, m.familyHowToHandbooksCount)
        assertEquals(com.example.data.offline.OfflineScriptureData.offlineScriptures.size, m.scripturesPassagesCount)

        // 5. Synced Privacy Policy & v26 Release Changelog
        val policyEn = com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(isEs = false)
        assertTrue(policyEn.contains("Custom Prayer Studio"))
        assertTrue(policyEn.contains("handbooks"))
        assertTrue(policyEn.contains("Save AI Chats") || policyEn.contains("Saved AI Chats"))
        val htmlPolicy = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(htmlPolicy.contains("Custom Prayer Studio"))
        assertTrue(htmlPolicy.contains("handbooks"))
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.first().versionCode >= 26)
    }

    @Test
    fun v27_daily_gospel_angels_liaisons_catechism_sacraments_handbooks_bibles_and_sign_avatars() {
        // 1. Bible verse TTS pronunciation fix ("chapter X, verse Y" EN / "capítulo X, versículo Y" ES)
        val enSpoken = com.example.media.BibleSpeechFormatter.formatForSpeech("Read John 3:16 and Psalm 23:1-4", AppLanguage.ENGLISH)
        assertTrue("Expected English chapter/verse phrasing, got: $enSpoken", enSpoken.contains("chapter 3, verse 16", ignoreCase = true))
        assertTrue("Expected English verse range phrasing, got: $enSpoken", enSpoken.contains("chapter 23, verses 1 to 4", ignoreCase = true))
        val esSpoken = com.example.media.BibleSpeechFormatter.formatForSpeech("Lee Juan 3:16 y Salmos 23:1-4", AppLanguage.SPANISH)
        assertTrue("Expected Spanish capítulo/versículo phrasing, got: $esSpoken", esSpoken.contains("capítulo 3, versículo 16", ignoreCase = true))

        // 2. Daily Gospel Reading & Reflection (31 rotating days)
        val gospels = com.example.data.offline.OfflineDailyGospelData.entries
        assertEquals(31, gospels.size)
        assertTrue(
            "Every Daily Gospel must include bilingual text, reflection, living step & prayer",
            gospels.all {
                it.gospelTextEn.length >= 60 &&
                    it.gospelTextEs.length >= 60 &&
                    it.reflectionEn.length >= 40 &&
                    it.shortPrayerEn.isNotBlank() &&
                    it.shortPrayerEs.isNotBlank()
            }
        )
        assertEquals("gospel_day_01", com.example.data.offline.OfflineDailyGospelData.forDayOfMonth(1).id)

        // 3. Switchable Sign Language Avatars (Classic + 9 Liaisons + 32 Companion Avatars = 42)
        val signAvatars = com.example.data.model.SignLanguageAvatarCatalog.allSignLanguageAvatars
        assertEquals(42, signAvatars.size)
        assertEquals(9, com.example.data.model.SignLanguageAvatarCatalog.liaisonSigners.size)
        assertEquals(32, com.example.data.model.SignLanguageAvatarCatalog.companionAvatarSigners.size)
        assertEquals(
            "liaison_guadalupe",
            com.example.data.model.SignLanguageAvatarCatalog.findById("liaison_guadalupe").id
        )

        // 4. Angels Sanctuary (9 Choirs, 14 Named Angels, 12 Unnamed Biblical Angels, 14 Artworks)
        assertEquals(9, com.example.data.offline.OfflineAngelsCompendiumData.allEntries.count { it.group == com.example.data.offline.AngelEntryGroup.NINE_CHOIRS })
        assertTrue(com.example.data.offline.OfflineAngelsCompendiumData.allEntries.count { it.group == com.example.data.offline.AngelEntryGroup.KNOWN_NAMED } >= 14)
        assertTrue(com.example.data.offline.OfflineAngelsCompendiumData.allEntries.count { it.group == com.example.data.offline.AngelEntryGroup.UNNAMED_BIBLICAL } >= 12)
        assertTrue(com.example.data.offline.OfflineAngelsCompendiumData.angelArtworks.size >= 14)

        // 5. Complete 4-Part Catholic Catechism & 4 Sacraments Prep (Baptism, Communion, Confirmation, Marriage)
        assertEquals(4, com.example.data.offline.CatechismPillar.entries.size)
        assertTrue(com.example.data.offline.OfflineFullCatechismData.allSections.size >= 24)
        assertEquals(4, com.example.data.offline.SacramentTrack.entries.size)
        assertTrue(com.example.data.offline.OfflineSacramentsExpandedData.essentialSacramentPrayers.size >= 15)
        assertTrue(com.example.data.offline.OfflineSacramentsExpandedData.baptismQuiz.size >= 4)
        assertTrue(com.example.data.offline.OfflineSacramentsExpandedData.marriageQuiz.size >= 4)

        // 6. Expanded Home How-To Handbooks (42+) & 190+ Offline World Bibles
        assertTrue(
            "Expected 42+ Home How-To handbooks, got ${com.example.data.offline.OfflineFamilyHowToHandbooksData.handbooks.size}",
            com.example.data.offline.OfflineFamilyHowToHandbooksData.handbooks.size >= 42
        )
        assertTrue(
            "Expected 190+ offline World Bibles, got ${OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount}",
            OfflineWorldBiblesAndHistoryData.totalOfflineEditionsCount >= 190
        )

        // 7. 9 Removable Section Liaisons + Synced v27 Policy, Manifest & Version 27
        assertEquals(9, com.example.ui.components.SacredLiaisonId.entries.size)
        val policyEn = com.example.ui.components.SacredLightPrivacyPolicyContent.plainText(isEs = false)
        assertTrue(policyEn.contains("Daily Gospel"))
        assertTrue(policyEn.contains("Angels Sanctuary"))
        assertTrue(policyEn.contains("does NOT substitute"))
        val htmlPolicy = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(htmlPolicy.contains("Daily Gospel"))
        assertTrue(htmlPolicy.contains("Angels Sanctuary"))
        assertTrue(htmlPolicy.contains("Sign Language Avatar"))
        val manifest = java.io.File("../docs/sacred-light-manifest.json").readText(Charsets.UTF_8)
        assertTrue(manifest.contains("\"versionCode\":"))
        assertTrue(BuildConfig.VERSION_CODE >= 27)
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.first().versionCode >= 27)
    }

    @Test
    fun v28_kids_voices_spanish_accents_real_choirs_midi_sequencer_and_angel_paintings() {
        // 1. Mexican & American/US Spanish Accents (plus select Castilian European saints/voices)
        assertEquals("es-MX", AppLanguage.SPANISH.localeTag)
        val jesusRegions = com.example.data.model.JesusVoicePreset.entries.map { it.spanishAccentRegion }.toSet()
        assertTrue(com.example.data.model.SpanishAccentRegion.MEXICAN in jesusRegions)
        assertTrue(com.example.data.model.SpanishAccentRegion.US_LATAM in jesusRegions)
        assertTrue(com.example.data.model.SpanishAccentRegion.SPAIN_CASTILIAN in jesusRegions)
        val maryRegions = com.example.data.model.MaryVoicePreset.entries.map { it.spanishAccentRegion }.toSet()
        assertTrue(com.example.data.model.SpanishAccentRegion.MEXICAN in maryRegions)
        assertTrue(com.example.data.model.SpanishAccentRegion.SPAIN_CASTILIAN in maryRegions)

        // 2. Authentic Little Kids Voices (Boys, Girls & Infant Jesus — EN & ES)
        val infantJesusSig = com.example.data.model.SaintVoiceCatalog.forSaint("liaison_infant_jesus")
        assertTrue("Infant Jesus must use child voice tuning", infantJesusSig.isChildVoice)
        assertTrue("Infant Jesus must use child boy voice tuning", infantJesusSig.isChildBoyVoice)
        assertTrue("Infant Jesus pitch must be genuinely child-like (>= 1.36f), got ${infantJesusSig.pitch}", infantJesusSig.pitch >= 1.36f)

        val kidsFriends = com.example.data.offline.OfflineKidsGardenData.gardenCompanions
            .filter { it.group == com.example.data.model.GardenCastGroup.KID_FRIEND }
        assertTrue("Expected kids friends in Garden", kidsFriends.size >= 3)
        assertTrue(
            "All Kids Garden child friends must use child voice tuning",
            kidsFriends.all { it.voiceProfile.isChildVoice && it.voiceProfile.pitch >= 1.36f }
        )
        val dialogueKids = com.example.media.DialogueVoiceParser.parse(
            rawText = "Mateo: Look at the rainbow!\nMaya: God keeps His promises!",
            defaultProfile = com.example.media.VoiceProfile.Narrator,
            language = AppLanguage.ENGLISH
        )
        assertEquals(2, dialogueKids.size)
        val boyProfile = dialogueKids[0].profile as com.example.media.VoiceProfile.Character
        val girlProfile = dialogueKids[1].profile as com.example.media.VoiceProfile.Character
        assertTrue("Dialogue boy must use child voice", boyProfile.isChildVoice && boyProfile.isChildBoyVoice && boyProfile.pitch >= 1.36f)
        assertTrue("Dialogue girl must use child voice", girlProfile.isChildVoice && !girlProfile.isChildBoyVoice && girlProfile.pitch >= 1.48f)

        // 3. Real Choirs & Symphony Orchestras (Verified Special:FilePath URLs + 8-track Offline Pack)
        val realSources = com.example.data.network.OfflineRealMusicAudioRepository.curatedRealAudioSources
        assertTrue("Expected 20+ curated real choir/orchestra recordings, got ${realSources.size}", realSources.size >= 20)
        assertTrue(
            "All curated real audio primary URLs must use verified Special:FilePath endpoints",
            realSources.values.all { it.directUrl.startsWith("https://commons.wikimedia.org/wiki/Special:FilePath/") }
        )
        assertEquals(8, com.example.data.network.OfflineRealMusicAudioRepository.featuredChoirSymphonyIds.size)

        // 4. 18-Instrument 4-Track MIDI Sequencer, Orchestral Arranger & Standard .MID Binary Export
        assertEquals(18, com.example.media.MidiInstrument.entries.size)
        assertEquals(5, com.example.media.MidiArrangement.masterpiecePresets.size)
        val arranged = com.example.media.MidiArrangement.autoArrangeFromMelody(
            title = "Test Sacred Symphony",
            bpm = 104,
            keySignature = "C Major",
            melodySteps = listOf(60, 64, 67, 72, 71, 69, 67, 64, 65, 69, 72, 69, 67, 64, 62, 60)
        )
        assertEquals(4, arranged.tracks.size)
        assertTrue("All 4 tracks must contain generated notes", arranged.tracks.all { t -> t.steps.any { it > 0 } })
        assertEquals(com.example.media.MidiTrackRole.MELODY, arranged.tracks[0].role)
        assertEquals(com.example.media.MidiTrackRole.HARMONY, arranged.tracks[1].role)
        assertEquals(com.example.media.MidiTrackRole.BASS, arranged.tracks[2].role)
        assertEquals(com.example.media.MidiTrackRole.RHYTHM, arranged.tracks[3].role)
        val midiBytes = com.example.media.StandardMidiFileExporter.exportToMidiBytes(arranged)
        assertTrue("Exported .mid must have valid binary length", midiBytes.size > 80)
        assertEquals('M'.code.toByte(), midiBytes[0])
        assertEquals('T'.code.toByte(), midiBytes[1])
        assertEquals('h'.code.toByte(), midiBytes[2])
        assertEquals('d'.code.toByte(), midiBytes[3])
        assertTrue("Exported .mid must include MTrk chunks", String(midiBytes, Charsets.ISO_8859_1).contains("MTrk"))

        // 5. Angels Sanctuary: Every Angel & Gallery Item Uses Verified Special:FilePath Real Painting URLs
        assertTrue(
            "All Angel compendium entries must have verified Special:FilePath painting URLs",
            com.example.data.offline.OfflineAngelsCompendiumData.allEntries.all {
                it.remoteArtUrl?.startsWith("https://commons.wikimedia.org/wiki/Special:FilePath/") == true
            }
        )
        assertTrue(
            "All Angel gallery artworks must have verified Special:FilePath painting URLs",
            com.example.data.offline.OfflineAngelsCompendiumData.angelArtworks.all {
                it.remoteImageUrl?.startsWith("https://commons.wikimedia.org/wiki/Special:FilePath/") == true
            }
        )

        // 6. Synced Version, Manifest & Changelog (>= 28)
        val manifest = java.io.File("../docs/sacred-light-manifest.json").readText(Charsets.UTF_8)
        assertTrue(manifest.contains("\"versionCode\":"))
        assertTrue(BuildConfig.VERSION_CODE >= 28)
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.first().versionCode >= 28)
    }

    @Test
    fun v30_editorial_sanctuary_full_midi_songs_six_string_tabs_and_64_step_sequencer() {
        // 1. Every Sacred MIDI piece is a complete multi-section song with 6-string guitar tablature & piano score
        val midis = com.example.data.offline.OfflineMidiAndTablatureData.sacredMidiLibrary
        assertTrue("Expected 68+ sacred MIDI songs, got ${midis.size}", midis.size >= 68)
        midis.forEach { piece ->
            assertTrue(
                "Expected full song (>= 48 notes) for ${piece.id}, got ${piece.midiNotes.size}",
                piece.midiNotes.size >= 48
            )
            assertEquals(
                "midiNotes and noteBeats must match length for ${piece.id}",
                piece.midiNotes.size,
                piece.noteBeats.size
            )
            assertTrue("Expected multi-section chords for ${piece.id}", piece.chordsLine.contains("[Intro]") && piece.chordsLine.contains("[Verse 1]"))
            assertTrue(
                "Expected full 6-string guitar tablature for ${piece.id}",
                piece.guitarTab.contains("e|") && piece.guitarTab.contains("B|") &&
                    piece.guitarTab.contains("G|") && piece.guitarTab.contains("D|") &&
                    piece.guitarTab.contains("A|") && piece.guitarTab.contains("E|") &&
                    piece.guitarTab.contains("[Verse 1]") && piece.guitarTab.contains("[Chorus")
            )
            assertTrue("Expected multi-section piano notes for ${piece.id}", piece.pianoNotes.contains("[Intro]") && piece.pianoNotes.contains("[Finale"))
        }

        // 2. Every Standalone Guitar/Piano Tablature is a full multi-section 6-string song with >= 48 playable notes
        val tabs = com.example.data.offline.OfflineMidiAndTablatureData.standaloneTablatureLibrary
        assertTrue("Expected 46+ standalone tablatures, got ${tabs.size}", tabs.size >= 46)
        tabs.forEach { tab ->
            val playable = com.example.media.MidiSynthPlayer.parseNoteStringToMidi(tab.playableNoteString)
            assertTrue("Expected >= 48 playable notes for ${tab.id}, got ${playable.size}", playable.size >= 48)
            assertTrue(
                "Expected full 6-string multi-section guitar tab for ${tab.id}",
                tab.guitarTab.contains("e|") && tab.guitarTab.contains("E|") &&
                    tab.guitarTab.contains("[Intro]") && tab.guitarTab.contains("[Verse 1]") &&
                    tab.guitarTab.contains("[Finale")
            )
        }

        // 3. Every 4-Track Orchestral Sequencer preset is a complete 64-step (4 full measures) song exporting valid .MID
        val presets = com.example.media.MidiArrangement.masterpiecePresets
        assertEquals(5, presets.size)
        presets.forEach { preset ->
            assertEquals("Expected 64 steps for ${preset.id}", 64, preset.stepCount)
            assertEquals("Expected 4 tracks for ${preset.id}", 4, preset.tracks.size)
            preset.tracks.forEach { trk ->
                assertEquals("Expected 64 steps on ${preset.id}/${trk.id}", 64, trk.steps.size)
                assertTrue("Expected active notes on ${preset.id}/${trk.id}", trk.steps.count { it > 0 } >= 12)
            }
            val bytes = com.example.media.StandardMidiFileExporter.exportToMidiBytes(preset)
            assertTrue("Expected full multi-measure .mid (> 300 bytes) for ${preset.id}, got ${bytes.size}", bytes.size > 300)
            assertEquals('M'.code.toByte(), bytes[0])
            assertEquals('T'.code.toByte(), bytes[1])
            assertEquals('h'.code.toByte(), bytes[2])
            assertEquals('d'.code.toByte(), bytes[3])
        }

        // 4. Synced Version >= 30, Manifest & Changelog
        assertTrue(BuildConfig.VERSION_CODE >= 30)
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.any { it.versionCode == 30 })
    }

    @Test
    fun v31_webapp_full_sync_radio_kids_saints_manuscripts_themes_and_contacts() {
        // 1. All 12 Additive Web App Catalogs + 222 Names of God
        assertTrue("Expected 1,350+ core+WebApp saints, got ${OfflineSaintsCompendium.allSaints.size}", OfflineSaintsCompendium.allSaints.size >= 1350)
        assertTrue("Expected 200+ apparitions, got ${OfflineApparitionsCompendiumData.allApparitions.size}", OfflineApparitionsCompendiumData.allApparitions.size >= 200)
        assertTrue("Expected 120+ angels, got ${com.example.data.offline.OfflineAngelsCompendiumData.allEntries.size}", com.example.data.offline.OfflineAngelsCompendiumData.allEntries.size >= 120)
        assertTrue("Expected 28+ manuscripts & codices", OfflineSacredMuseumAndManuscriptsData.historicalManuscripts.size >= 28)
        assertTrue("Expected 60+ curated museum artworks, got ${OfflineSacredMuseumAndManuscriptsData.curatedArtworks.size}", OfflineSacredMuseumAndManuscriptsData.curatedArtworks.size >= 60)
        assertTrue("Expected 34+ ancient maps", com.example.data.offline.OfflineBiblicalMapsData.allMaps.size >= 34)
        assertTrue("Expected 220+ offline World Bibles", OfflineWorldBiblesAndHistoryData.allWorldEditions.size >= 220)
        assertTrue("Expected 45+ Books by Saints", OfflineSacredLiteratureData.books.size >= 45)
        assertTrue("Expected 224+ K-6 Homeschool lessons", OfflineHomeschoolCurriculumData.allLessons.size >= 224)
        assertTrue("Expected 200+ Sacred Names of God", com.example.ui.components.CoreFaithAndLovePrimerData.namesOfGod.size >= 200)

        // 2. All 9 Live 24/7 Sacred Radio Stations
        val stations = com.example.media.SacredRadioPlayerEngine.stations
        assertEquals(9, stations.size)
        assertTrue(stations.all { it.streamUrl.startsWith("https://sacred-light.ai.studio/api/radio/stream/") })

        // 3. Complete Kids Garden Web App Pack (24 Stories, 24 Angels, 14 Playable Games Data)
        val kids = com.example.data.offline.WebAppCatalogSyncLoader.kidsWebAppPack
        assertEquals(24, kids.stories.size)
        assertEquals(24, kids.angels.size)
        assertEquals(70, kids.quiz.size)
        assertEquals(4, kids.memoryDecks.size)
        assertEquals(7, kids.creationDays.size)
        assertEquals(30, kids.wordScramble.size)
        assertEquals(6, kids.wordSearches.size)
        assertEquals(30, kids.riddles.size)
        assertEquals(25, kids.verseBuilders.size)
        assertEquals(10, kids.storySequencers.size)
        assertEquals(5, kids.mazes.size)
        assertEquals(24, kids.symbolMatches.size)
        assertEquals(6, kids.kindnessTasks.size)

        // 4. Optional Web App Themes + Contacts Web App Link + GitHub Privacy Policy URL + v31.0 Sync
        assertEquals(AppThemeStyle.SANCTUARY_PARCHMENT, AppThemeStyle.fromName(null))
        assertTrue(AppThemeStyle.entries.any { it == AppThemeStyle.WEBAPP_HEAVENLY_GOLD })
        assertTrue(AppThemeStyle.entries.any { it == AppThemeStyle.WEBAPP_ROYAL_VESPERS })
        assertEquals("https://sacred-light.ai.studio/", com.example.util.AppUpdateAndSupportHelper.OFFICIAL_WEB_APP_URL)
        assertEquals(
            "https://chovetito12-sudo.github.io/Sacred-Light/privacy-policy.html",
            com.example.util.AppUpdateAndSupportHelper.OFFICIAL_PRIVACY_POLICY_URL
        )
        assertTrue(BuildConfig.VERSION_CODE >= 31)
        val manifest = java.io.File("../docs/sacred-light-manifest.json").readText(Charsets.UTF_8)
        assertTrue(manifest.contains("https://sacred-light.ai.studio/"))
        assertTrue(manifest.contains("https://chovetito12-sudo.github.io/Sacred-Light/privacy-policy.html"))
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.any { it.versionCode == 31 })
    }

    @Test
    fun v32_webapp_full_features_all_faiths_scripture_study_and_expanded_catalogs() {
        // 1. All 10 Multi-Faith Traditions Hub entries
        val traditions = com.example.data.offline.WebAppExpandedFeaturesLoader.multiFaithTraditions
        assertEquals("Expected 10 Multi-Faith Traditions", 10, traditions.size)
        assertTrue(traditions.any { it.id == "catholic" })
        assertTrue(traditions.any { it.id == "orthodox" })
        assertTrue(traditions.any { it.id == "ethiopian" })
        assertTrue(traditions.any { it.id == "jewish_interfaith" })
        traditions.forEach { t ->
            assertTrue("Expected history story for ${t.id}", t.historyStoryEn.isNotBlank())
            assertTrue("Expected tutorials for ${t.id}", t.tutorials.isNotEmpty())
        }

        // 2. 4-Tab Deep Scripture Study Suite (73 Books, 12 Hebrew/Greek Lexicon, 7 Covenants)
        val studyPack = com.example.data.offline.WebAppExpandedFeaturesLoader.scriptureStudyPack
        assertEquals("Expected all 73 Bible Books Study", 73, studyPack.books73.size)
        assertTrue("Expected >= 12 Hebrew/Greek Lexicon entries", studyPack.lexicon.size >= 12)
        assertEquals("Expected all 7 Biblical Covenants", 7, studyPack.covenants.size)

        // 3. All 9 Expanded Offline Catalogs & Updated Deltas
        assertTrue(
            "Expected >= 160 Intercessors, got ${com.example.data.offline.OfflineIntercessorGuideData.allPetitions.size}",
            com.example.data.offline.OfflineIntercessorGuideData.allPetitions.size >= 160
        )
        assertTrue(
            "Expected >= 85 Earth/Herbal topics, got ${com.example.data.offline.OfflineEarthStewardshipData.entries.size}",
            com.example.data.offline.OfflineEarthStewardshipData.entries.size >= 85
        )
        assertTrue(
            "Expected >= 28 Family Home guides, got ${com.example.data.offline.OfflineFamilyHomeHowToData.guides.size}",
            com.example.data.offline.OfflineFamilyHomeHowToData.guides.size >= 28
        )
        assertTrue(
            "Expected >= 90 Family Home handbooks, got ${com.example.data.offline.OfflineFamilyHowToHandbooksData.handbooks.size}",
            com.example.data.offline.OfflineFamilyHowToHandbooksData.handbooks.size >= 90
        )
        assertTrue(
            "Expected >= 30 Full Catechism sections, got ${com.example.data.offline.OfflineFullCatechismData.allSections.size}",
            com.example.data.offline.OfflineFullCatechismData.allSections.size >= 30
        )
        assertTrue(
            "Expected >= 20 Adult Catechism quiz questions, got ${OfflineCatechismAndStoriesData.adultQuizQuestions.size}",
            OfflineCatechismAndStoriesData.adultQuizQuestions.size >= 20
        )
        assertTrue(
            "Expected >= 35 Stigmata mystics, got ${com.example.data.offline.OfflineApparitionsAndStigmataExpansion.allStigmata.size}",
            com.example.data.offline.OfflineApparitionsAndStigmataExpansion.allStigmata.size >= 35
        )
        assertTrue(
            "Expected >= 18 Consecrations, got ${com.example.data.offline.OfflineConsecrationsAndFullRosariesData.allConsecrations.size}",
            com.example.data.offline.OfflineConsecrationsAndFullRosariesData.allConsecrations.size >= 18
        )
        assertTrue(
            "Expected >= 15 Full Rosaries & Chaplets, got ${com.example.data.offline.OfflineConsecrationsAndFullRosariesData.allAdditionalRosariesAndChaplets.size}",
            com.example.data.offline.OfflineConsecrationsAndFullRosariesData.allAdditionalRosariesAndChaplets.size >= 15
        )
        assertTrue(
            "Expected >= 300 Apparitions, got ${OfflineApparitionsCompendiumData.allApparitions.size}",
            OfflineApparitionsCompendiumData.allApparitions.size >= 300
        )
        assertTrue(
            "Expected >= 60 Books by Saints, got ${OfflineSacredLiteratureData.books.size}",
            OfflineSacredLiteratureData.books.size >= 60
        )
        assertTrue(
            "Expected >= 60 Prayers, got ${OfflinePrayersAndRosaryData.prayers.size}",
            OfflinePrayersAndRosaryData.prayers.size >= 60
        )
        assertTrue(
            "Expected >= 30 Novenas, got ${OfflinePrayersAndRosaryData.novenas.size}",
            OfflinePrayersAndRosaryData.novenas.size >= 30
        )

        // 4. Synced Version >= 32, Manifest, Privacy Policy & Release Changelog
        assertTrue(BuildConfig.VERSION_CODE >= 32)
        val manifest = java.io.File("../docs/sacred-light-manifest.json").readText(Charsets.UTF_8)
        assertTrue(manifest.contains("\"multiFaithTraditionsCount\": 10"))
        assertTrue(manifest.contains("\"scriptureBooksStudyCount\": 73"))
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.any { it.versionCode == 32 })
        val policyHtml = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(policyHtml.contains("All Faiths"))
        assertTrue(policyHtml.contains("Lectio Divina"))
    }

    @Test
    fun v33_kids_cartoon_mode_movies_ebooks_crafts_and_encyclopedia_sync() {
        // 1. Expanded Saints Delta (+218 more -> 1,000+ in saints_delta.json, 1,550+ in OfflineSaintsCompendium)
        assertTrue(
            "Expected >= 1,550 core+WebApp saints, got ${OfflineSaintsCompendium.allSaints.size}",
            OfflineSaintsCompendium.allSaints.size >= 1550
        )

        // 2. V33 Enrichment Pack (Relics, Authors, Translations, Kids Movies, Mini-Ebooks, Crafts & Exercises)
        val pack = com.example.data.offline.V33EnrichmentPackLoader.enrichmentPack
        assertTrue("Expected >= 18 Sacred Relics & Shrines, got ${pack.relicsAndShrines.size}", pack.relicsAndShrines.size >= 18)
        assertTrue("Expected >= 24 Great Sacred Authors, got ${pack.greatAuthorsAndTranslators.size}", pack.greatAuthorsAndTranslators.size >= 24)
        assertTrue("Expected >= 12 Bible Translation & Interpretation Guides, got ${pack.bibleTranslationsAndInterpretations.size}", pack.bibleTranslationsAndInterpretations.size >= 12)
        assertTrue("Expected >= 12 Offline Kids Animated Movies, got ${pack.kidsAnimatedMovies.size}", pack.kidsAnimatedMovies.size >= 12)
        assertTrue("Every kids movie must have >= 4 animated scenes", pack.kidsAnimatedMovies.all { it.scenes.size >= 4 })
        assertTrue("Expected >= 12 Kids Mini-Ebooks, got ${pack.kidsMiniEbooks.size}", pack.kidsMiniEbooks.size >= 12)
        assertTrue("Every kids mini-ebook must have >= 3 chapters", pack.kidsMiniEbooks.all { it.chapters.size >= 3 })
        assertTrue("Expected >= 12 Kids Crafts & Exercises, got ${pack.kidsCraftsAndExercises.size}", pack.kidsCraftsAndExercises.size >= 12)
        assertTrue("Expected >= 16 Kids Interactive Exercises, got ${pack.kidsInteractiveExercises.size}", pack.kidsInteractiveExercises.size >= 16)

        // 3. Music Composer Dossiers (28) & Ukulele/Mandolin/Piano Chords (72)
        val musicPack = com.example.data.offline.V33EnrichmentPackLoader.musicDossiersAndChords
        assertTrue("Expected >= 28 Composer Dossiers, got ${musicPack.creatorDossiers.size}", musicPack.creatorDossiers.size >= 28)
        assertTrue("Expected >= 24 Ukulele Chords, got ${musicPack.ukuleleChords.size}", musicPack.ukuleleChords.size >= 24)
        assertTrue("Expected >= 24 Mandolin Chords, got ${musicPack.mandolinChords.size}", musicPack.mandolinChords.size >= 24)
        assertTrue("Expected >= 24 Piano Chords, got ${musicPack.pianoChords.size}", musicPack.pianoChords.size >= 24)

        // 4. Synced Version >= 33, Manifest, Privacy Policy & Release Changelog
        assertTrue(BuildConfig.VERSION_CODE >= 33)
        val manifest = java.io.File("../docs/sacred-light-manifest.json").readText(Charsets.UTF_8)
        assertTrue(manifest.contains("\"kidsAnimatedMoviesCount\": 12"))
        assertTrue(manifest.contains("\"relicsAndShrinesCount\": 18"))
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.any { it.versionCode == 33 })
        val policyHtml = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(policyHtml.contains("12 Offline Animated Kids Movies"))
        assertTrue(policyHtml.contains("18 Sacred Relics"))
    }

    @Test
    fun v34_full_parity_kindness_moderation_strict_itchio_filter_and_qr_flyer() {
        // 1. Strictly Moderated itch.io Portal & Permanent GameJolt Removal
        val mod = com.example.data.kids.BrowserGameSafetyModerator
        assertTrue("GameJolt URL must be permanently blocked", !mod.isStrictlyFamilySafe("Faith Quest", "Fun adventure", "https://gamejolt.com/games/faith"))
        assertTrue("GameJolt mention must be permanently blocked", !mod.isStrictlyFamilySafe("Best GameJolt Picks", "Play online", "https://itch.io/games"))
        assertTrue("18+/NSFW content must be blocked", !mod.isStrictlyFamilySafe("Adult 18+ Romance", "NSFW visual novel", "https://itch.io/games/tag-family-friendly"))
        assertTrue("Violence/gore/horror must be blocked", !mod.isStrictlyFamilySafe("Bloody Zombie Shooter", "Violent gore survival horror", "https://itch.io/games/tag-wholesome"))
        assertTrue("Devils/demons/hell/occult must be blocked", !mod.isStrictlyFamilySafe("Demon Slayer in Hell", "Fight the devil and satan", "https://itch.io/games/tag-family-friendly"))
        assertTrue("Spanish devils/demons/hell must be blocked", !mod.isStrictlyFamilySafe("Aventura en el Infierno", "Escapa del diablo y demonios", "https://itch.io/games/tag-family-friendly"))
        assertTrue("Profanity must be blocked", !mod.isStrictlyFamilySafe("What the fuck adventure", "Bad language", "https://itch.io/games/tag-educational"))
        assertTrue("Wholesome family-friendly itch.io game must be allowed", mod.isStrictlyFamilySafe("Noah's Peaceful Ark Puzzle", "Cozy colorful animal matching puzzle for kids and families", "https://itch.io/games/free/tag-family-friendly"))

        // Verify bundled v34_browser_games_portal.json has ZERO GameJolt links
        val portalJson = java.io.File("src/main/assets/offline_data/webapp_sync/v34_browser_games_portal.json").readText(Charsets.UTF_8)
        assertTrue("v34_browser_games_portal.json must contain ZERO GameJolt entries", !portalJson.contains("gamejolt", ignoreCase = true))

        // 2. Verify all bundled v34.1 offline parity assets exist & are populated
        val assetsSync = java.io.File("src/main/assets/offline_data/webapp_sync")
        assertTrue("grand_museum_2564.json must exist", java.io.File(assetsSync, "grand_museum_2564.json").length() > 500_000)
        assertTrue("family_cinema_videos.json must exist", java.io.File(assetsSync, "family_cinema_videos.json").length() > 20_000)
        assertTrue("v34_real_choir_52.json must exist", java.io.File(assetsSync, "v34_real_choir_52.json").length() > 8_000)
        assertTrue("v34_kids_songs_and_stories.json must exist", java.io.File(assetsSync, "v34_kids_songs_and_stories.json").length() > 20_000)

        // 3. Real-Time Kindness & Anti-Bullying Community Moderator (1 Thess 5:11)
        val cm = com.example.data.community.CommunityContentModerator
        assertEquals(10, cm.cheerStickers.size)
        assertEquals("maria", cm.sanitizePublicDisplayName("maria@example.com"))
        assertEquals("Faith Friend", cm.sanitizePublicDisplayName("   "))
        val badInsult = cm.moderateEncouragement("art", "your drawing is ugly and stupid")
        assertTrue("Insulting encouragement must be blocked", !badInsult.allowed)
        assertTrue("Must gently coach with 1 Thess 5:11", badInsult.reasonEn.contains("5:11"))
        val spacedTease = cm.moderateEncouragement("art", "u g l y art")
        assertTrue("Spaced-letter evasion must be blocked", !spacedTease.allowed)
        val allCaps = cm.moderateEncouragement("art", "STOP POSTING RIGHT NOW PLEASE EVERYONE")
        assertTrue("ALL-CAPS shouting must be blocked", !allCaps.allowed)
        val demonBlocked = cm.moderateKindnessPost("kids-art", "Devil art", "Summon demons from hell", "Friend")
        assertTrue("Devils/demons/hell must be blocked in Community", !demonBlocked.allowed)
        val warmCheer = cm.moderateEncouragement("art", "What a joyful rainbow painting! God bless your creativity!")
        assertTrue("Warm encouragement must be allowed", warmCheer.allowed)

        // 4. Offline ISO/IEC 18004 QR Encoder & Bilingual 8.5x11 Printable Promo Flyer
        val qrMatrix = com.example.ui.components.OfflineQrCodeEncoder.encode(AppUpdateAndSupportHelper.OFFICIAL_WEB_APP_URL)
        assertEquals(33, qrMatrix.size)
        assertTrue("Top-left finder corner must be dark", qrMatrix[0][0] && qrMatrix[6][6] && qrMatrix[3][3])
        assertTrue("Dark module (25,8) must be set", qrMatrix[25][8])
        val flyerHtml = com.example.ui.components.buildBilingualPromoFlyerHtml()
        assertTrue(flyerHtml.contains("<svg"))
        assertTrue(flyerHtml.contains("https://sacred-light.ai.studio/"))
        assertTrue(flyerHtml.contains("chovetito12@gmail.com"))

        // 5. Synced Version >= 34.0, Metrics, Manifest, Privacy Policy & Release Changelog
        assertTrue(BuildConfig.VERSION_CODE >= 34)
        assertEquals(2564, com.example.data.offline.SacredLightCatalogMetrics.v34GrandMuseumArtworksCount)
        assertEquals(61, com.example.data.offline.SacredLightCatalogMetrics.v34FamilyCinemaVideosCount)
        assertEquals(52, com.example.data.offline.SacredLightCatalogMetrics.v34RealChoirsCount)
        assertEquals(8, com.example.data.offline.SacredLightCatalogMetrics.v34KidsFaithArcadeCount)
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.any { it.versionCode == 34 })
        val manifest = java.io.File("../docs/sacred-light-manifest.json").readText(Charsets.UTF_8)
        assertTrue(manifest.contains("\"grandMuseumArtworksCount\": 2564"))
        assertTrue(manifest.contains("\"gameJoltRemoved\": true"))
        assertTrue(manifest.contains("\"itchIoStrictlyModerated\": true"))
        val policyHtml = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(policyHtml.contains("Kids Art Studio"))
        assertTrue(policyHtml.contains("GameJolt"))
    }

    @Test
    fun v36_additive_parity_original_prayers_amulets_homeschool_art_music_racing_avatars_and_sync() {
        // 1. Original-Language Prayer Reader + 6 Solemn Latin Consecrations + Latin Treasury
        val origData = com.example.data.offline.OfflineOriginalLanguagePrayersData
        assertEquals(6, origData.solemnLatinConsecrations.size)
        assertTrue("Expected rich Latin Treasury entries", origData.latinTreasuryEntries.size >= 14)
        val ourFatherOrig = origData.resolveOriginalFor("our_father", "Our Father", "Padre Nuestro")
        assertTrue("Our Father must resolve to Koine Greek & Syriac-Aramaic", ourFatherOrig.languageNameEn.contains("Greek", ignoreCase = true))
        val shemaOrig = origData.resolveOriginalFor("shema_yisrael", "Shema Yisrael", "Shemá Israel")
        assertTrue("Hebrew prayer must enable RTL display", shemaOrig.isRtl)
        val divineMercyOrig = origData.resolveOriginalFor("divine_mercy", "Divine Mercy Chaplet", "Coronilla de la Divina Misericordia")
        assertTrue("Divine Mercy must resolve to Polish", divineMercyOrig.languageNameEn.contains("Polish", ignoreCase = true))
        val guadalupeOrig = origData.resolveOriginalFor("guadalupe", "Our Lady of Guadalupe", "Nuestra Señora de Guadalupe")
        assertTrue("Guadalupe must resolve to Classical Nahuatl", guadalupeOrig.languageNameEn.contains("Nahuatl", ignoreCase = true))

        // 2. Grand Museum 36 Known & Lesser-Known Sacred Amulets, Medals & Blessed Holy Items
        val amulets = com.example.data.offline.OfflineSacredAmuletsData.all36Amulets
        assertEquals(36, amulets.size)
        assertEquals("All 36 amulet IDs must be unique", 36, amulets.map { it.id }.toSet().size)
        assertTrue("Must include St. Benedict Medal with VRSNSMV inscription", amulets.any { it.inscriptionOriginal.contains("V.R.S.N.S.M.V.") })
        assertTrue("Must include lesser-known historical amulets like P.Oxy. 1077", amulets.any { it.isLesserKnown && it.titleEn.contains("1077") })

        // 3. Complete K-6 Homeschool (7 Grades x 8 Subjects = 224+ lessons, 8 Visual Diagrams, 36-Week Scope & Guide)
        assertEquals(7, HomeschoolGrade.entries.size)
        assertEquals(8, HomeschoolSubject.entries.size)
        assertTrue("Expected >= 224 lessons across 7x8 grid", OfflineHomeschoolCurriculumData.allLessons.size >= 224)
        assertEquals(8, com.example.data.offline.HomeschoolVisualDiagramsAndPdfExporter.all8VisualDiagrams.size)
        assertTrue("Expected 36-week scope coverage", com.example.data.offline.HomeschoolVisualDiagramsAndPdfExporter.scopeAndSequence36Weeks.size >= 4)

        // 4. Kids Art Studio (50 Coloring Pages across 8 Categories & 14 Art Tools)
        assertEquals(50, com.example.data.kids.KidsColoringPages50Catalog.all50Pages.size)
        assertEquals(8, com.example.data.kids.ColoringPageCategory.entries.size)
        assertEquals(14, com.example.data.offline.SacredLightCatalogMetrics.v36KidsArtToolsCount)

        // 5. Interactive Kids Music Studio (7 Playable Instruments, 4 Piano Voices, 96 Preset Songs)
        assertEquals(7, com.example.media.KidsStudioInstrument.entries.size)
        assertEquals(4, com.example.media.KidsPianoVoiceType.entries.size)
        assertEquals(96, com.example.data.offline.SacredLightCatalogMetrics.v36KidsMusicPresetSongsCount)

        // 6. 3 Smooth 2.5D Faith Racing Games -> 31 Total Kids Games
        assertEquals(3, com.example.ui.components.FaithRacingGameId.entries.size)
        assertEquals(31, com.example.data.offline.SacredLightCatalogMetrics.v36TotalKidsGamesCount)

        // 7. All 42 ASL/LSM Avatars with Distinct Preset Character Voices
        val avatars = com.example.data.model.SignLanguageAvatarCatalog.allSignLanguageAvatars
        assertEquals(42, avatars.size)
        assertTrue("Every avatar must have bilingual voice style label", avatars.all { it.voiceStyleLabelEn.isNotBlank() && it.voiceStyleLabelEs.isNotBlank() })
        val presetVoice = com.example.data.model.SignLanguageAvatarCatalog.toPresetVoiceProfile(avatars[1])
        assertTrue("Preset voice rate must be calm ~0.8x cadence", presetVoice.rate in 0.70f..0.90f)

        // 8. Synced Version >= 36.0, Release Notes, Manifest & Privacy Policy
        assertTrue(BuildConfig.VERSION_CODE >= 36)
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.any { it.versionCode == 36 })
        val manifest = java.io.File("../docs/sacred-light-manifest.json").readText(Charsets.UTF_8)
        assertTrue(manifest.contains("\"solemnLatinConsecrationsCount\": 6"))
        assertTrue(manifest.contains("\"sacredAmuletsAndMedalsCount\": 36"))
        assertTrue(manifest.contains("\"kidsColoringPagesCount\": 50"))
        assertTrue(manifest.contains("\"kidsTotalPlayableGamesCount\": 31"))
        val policyHtml = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(Regex("Version (3[6-9]|[4-9]\\d)\\.0").containsMatchIn(policyHtml))
        assertTrue(policyHtml.contains("36 Known &amp; Lesser-Known Sacred Amulets"))
        assertTrue(policyHtml.contains("Kids Music Studio"))
    }

    @Test
    fun v37_full_web_parity_guides_54_personas_115_faith_games_coaster_gokart_animation_parental_controls() {
        // 1. Floating Guides (Mary, Sarah, Charlie, Mike), 9 Kids Garden Friends (Priscilly Lilly, Rosita, Leo, Maya) & 30 Section Liaisons = 54+ Unified Personas
        val catalog = com.example.data.model.UnifiedCompanionAndLiaisonCatalog
        assertEquals(2, catalog.floatingMainGuides.size)
        assertEquals(2, catalog.floatingKidsCherubs.size)
        assertEquals(9, catalog.kidsGardenFriends.size)
        assertEquals(30, catalog.sectionPatronLiaisons.size)
        assertTrue("Expected >= 54 unique unified personas", catalog.all54Personas.size >= 54)
        assertEquals("All unified persona IDs must be unique", catalog.all54Personas.size, catalog.all54Personas.map { it.id }.toSet().size)
        assertTrue("Mary Guardian Angel guide required", catalog.findById("angel-mary") != null)
        assertTrue("Sarah Guardian Angel guide required", catalog.findById("angel-sarah") != null)
        assertTrue("Charlie Cherub guide required", catalog.findById("cherub-charlie") != null)
        assertTrue("Mike Cherub guide required", catalog.findById("cherub-mike") != null)
        assertTrue("Priscilly Lilly required", catalog.findById("priscilly-lilly") != null)
        assertTrue("Rosita the Pink Axolotl required", catalog.findById("pink-axolotl") != null)
        assertTrue("Leo in starry wheelchair required", catalog.findById("kids-leo-wheelchair") != null)
        assertTrue("Maya in butterfly wheelchair required", catalog.findById("kids-maya-wheelchair") != null)
        assertTrue("St. Carlo Acutis Faith Games Liaison required", catalog.findById("st-carlo-acutis") != null)

        // Verify strict voice calibration (child personas have higher pitch than elders, gender preserved)
        val leoVoice = catalog.findById("kids-leo-wheelchair")!!.toVoiceProfile(false)
        val elderVoice = catalog.findById("st-padre-pio")!!.toVoiceProfile(false)
        assertTrue("Child voice pitch (${leoVoice.pitch}) must exceed wise elder pitch (${elderVoice.pitch})", leoVoice.pitch > elderVoice.pitch)

        // 2. 100% Offline Companion AI Persona Engine (EN & ES)
        val rosita = catalog.findById("pink-axolotl")!!
        val rositaReplyEn = com.example.data.ai.OfflineCompanionAiPersonaEngine.generateReply(rosita, "I feel worried about school tomorrow", AppLanguage.ENGLISH, true)
        assertTrue(rositaReplyEn.fullMessage.isNotBlank() && rositaReplyEn.scriptureRef.isNotBlank())
        val maryReplyEs = com.example.data.ai.OfflineCompanionAiPersonaEngine.generateReply(catalog.findById("angel-mary")!!, "Necesito paz y oración por mi familia", AppLanguage.SPANISH, false)
        assertTrue(maryReplyEs.fullMessage.contains("Amén") || maryReplyEs.shortPrayer.contains("Amén"))

        // 3. Complete 115+ Faith Video Games Archive (zero GameJolt, zero 18+/horror/demons)
        val games = com.example.data.offline.OfflineFaithVideoGamesArchiveData.all115Games
        assertEquals(115, games.size)
        assertEquals("All 115 faith video game IDs must be unique", 115, games.map { it.id }.toSet().size)
        assertTrue("Zero GameJolt URLs permitted", games.none { it.infoUrl.contains("gamejolt", ignoreCase = true) })
        assertTrue("Every game must have bilingual descriptions", games.all { it.descriptionEn.isNotBlank() && it.descriptionEs.isNotBlank() })

        // 4. Theme Park Roller Coaster (4 Sacred Tracks) & Top-Down Go-Kart Championship (6 Avatar Palettes)
        assertEquals(4, com.example.ui.components.SacredCoasterTrack.entries.size)
        assertEquals(6, com.example.ui.components.GoKartRacerPalette.entries.size)
        assertEquals(33, com.example.data.offline.SacredLightCatalogMetrics.v37TotalKidsGamesCount)

        // 5. Parental Controls Bedtime Quiet Hours & PIN logic
        val bedtimeState = com.example.data.repository.FloatingGuideAndParentalState(
            bedtimeQuietHoursEnabled = true,
            bedtimeStartHour = 21,
            bedtimeEndHour = 7
        )
        assertTrue("22:00 must be inside 21:00–07:00 bedtime window", bedtimeState.isInBedtimeQuietHours(22))
        assertTrue("06:00 must be inside 21:00–07:00 bedtime window", bedtimeState.isInBedtimeQuietHours(6))
        assertTrue("14:00 must be outside 21:00–07:00 bedtime window", !bedtimeState.isInBedtimeQuietHours(14))

        // 6. Synced Version >= 37.0, Release Notes, Manifest & Privacy Policy
        assertTrue(BuildConfig.VERSION_CODE >= 37)
        assertTrue(com.example.ui.components.SacredLightReleaseChangelog.releases.any { it.versionCode == 37 })
        val manifest = java.io.File("../docs/sacred-light-manifest.json").readText(Charsets.UTF_8)
        assertTrue(manifest.contains("\"v37UnifiedPersonasCount\": 54"))
        assertTrue(manifest.contains("\"v37FaithVideoGamesCount\": 115"))
        assertTrue(manifest.contains("\"v37TotalKidsGamesCount\": 33"))
        assertTrue(manifest.contains("\"parentalControlsPinSupported\": true"))
        val policyHtml = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(policyHtml.contains("Parental Controls"))
        assertTrue(policyHtml.contains("Frame-by-Frame Kids Animation Studio"))
        assertTrue(policyHtml.contains("115+ Faith Video Games Archive"))
    }

    @Test
    fun v38_universal_34k_saints_bible_history_sarah_sparkles_download_everything_sync() {
        // 1. 34,250+ Offline Universal Saints, Blessed, Martyrs & Venerables GZIP Archive
        val gzFile = java.io.File("src/main/assets/offline_data/saints_34k_universal_register.tsv.gz")
        assertTrue("34k universal saints GZIP asset must exist", gzFile.exists())
        assertTrue("GZIP asset must stay compact (< 3 MB)", gzFile.length() < 3L * 1024L * 1024L)
        val stats = gzFile.inputStream().use {
            com.example.data.offline.OfflineChronologicalSaintsRepository.inspectUniversalRegisterGzip(it)
        }
        assertTrue("Universal saints archive must contain >= 34,000 entries", (stats["total"] ?: 0) >= 34000)
        assertTrue("Must cover all 21 centuries", (stats["centuries"] ?: 0) == 21)
        assertTrue("Must contain thousands of Saints", (stats["S"] ?: 0) >= 10000)
        assertTrue("Must contain thousands of Martyrs", (stats["M"] ?: 0) >= 10000)
        assertTrue("Must contain thousands of Blessed", (stats["B"] ?: 0) >= 5000)
        assertTrue("Must contain thousands of Venerables", (stats["V"] ?: 0) >= 2000)

        // 2. Full History, Details & Authors for EVERY Bible Translation & EVERY InterpretationLens
        val bibleData = com.example.data.offline.OfflineBibleTranslationsAndInterpretationsHistoryData
        com.example.data.model.BibleTranslation.entries.forEach { tr ->
            val d = bibleData.dossierForBibleTranslation(tr)
            assertTrue("${tr.name} must have English & Spanish authors", d.authorsAndTranslatorsEn.isNotBlank() && d.authorsAndTranslatorsEs.isNotBlank())
            assertTrue("${tr.name} must have source manuscripts", d.sourceManuscriptsEn.isNotBlank() && d.sourceManuscriptsEs.isNotBlank())
            assertTrue("${tr.name} must have full history", d.historyAndLegacyEn.isNotBlank() && d.historyAndLegacyEs.isNotBlank())
        }
        com.example.data.model.InterpretationLens.entries.forEach { lens ->
            val d = bibleData.dossierForInterpretationLens(lens)
            assertTrue("${lens.name} must have key authors/fathers", d.keyAuthorsAndFathersEn.isNotBlank() && d.keyAuthorsAndFathersEs.isNotBlank())
            assertTrue("${lens.name} must have method & history", d.methodEn.isNotBlank() && d.fullHistoryEn.isNotBlank())
        }
        // Every single one of the 229 World Bible editions must resolve cleanly to a full Authors & History dossier
        val allWorldEditions = com.example.data.offline.OfflineWorldBiblesAndHistoryData.allWorldEditions
        assertTrue("All 229 World Bibles must resolve a dossier", allWorldEditions.all {
            val d = bibleData.resolveDossierForWorldEdition(it)
            d.authorsAndTranslatorsEn.isNotBlank() && d.historyAndLegacyEn.isNotBlank()
        })

        // 3. Guardian Angel Sarah Redesign (Long Curly Blonde Hair & Big Round Glasses)
        val sarahDrawable = java.io.File("src/main/res/drawable/img_avatar_angel_sarah.jpg")
        assertTrue("Redesigned Guardian Angel Sarah portrait must exist", sarahDrawable.exists() && sarahDrawable.length() > 20_000L)
        val sarah = com.example.data.model.UnifiedCompanionAndLiaisonCatalog.findById("angel-sarah")!!
        assertTrue("Sarah description must reflect curly blonde hair & round glasses", sarah.greetingEn.contains("curly blonde", ignoreCase = true) && sarah.greetingEn.contains("round", ignoreCase = true))

        // 4. Synced Version 38.0 across BuildConfig, Release Notes, Manifest & Privacy Policy
        assertEquals(38, BuildConfig.VERSION_CODE)
        assertEquals("38.0", BuildConfig.VERSION_NAME)
        assertEquals(38, com.example.ui.components.SacredLightReleaseChangelog.releases.first().versionCode)
        val manifest = java.io.File("../docs/sacred-light-manifest.json").readText(Charsets.UTF_8)
        assertTrue(manifest.contains("\"versionCode\": 38"))
        assertTrue(manifest.contains("\"v38UniversalSaintsArchiveCount\": 34250"))
        assertTrue(manifest.contains("\"floatingGuideFairyDustSparkles\": true"))
        assertTrue(manifest.contains("\"downloadEverythingOfflineMasterOption\": true"))
        val policyHtml = java.io.File("../docs/privacy-policy.html").readText(Charsets.UTF_8)
        assertTrue(policyHtml.contains("Version 38.0"))
        assertTrue(policyHtml.contains("34,250+ offline Saints"))
        assertTrue(policyHtml.contains("Download EVERYTHING for Offline Viewing"))
    }
}
