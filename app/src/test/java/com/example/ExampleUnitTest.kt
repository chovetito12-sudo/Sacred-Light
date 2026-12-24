package com.example

import com.example.data.model.AppLanguage
import com.example.data.model.ArcadeRankTier
import com.example.data.model.AvatarCharacterSlot
import com.example.data.model.CompanionAvatarCatalog
import com.example.data.model.InterpretationLens
import com.example.data.museum.MuseumArtCategory
import com.example.data.offline.BibleReaderCharacter
import com.example.data.offline.HomeschoolGrade
import com.example.data.offline.HomeschoolSubject
import com.example.data.offline.LifeMomentFeeling
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.OfflineCatechismAndStoriesData
import com.example.data.offline.OfflineClassicalMegaStories
import com.example.data.offline.OfflineDailyBiblePlanData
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
import com.example.media.SacredMusicTrack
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
    fun v2_5_offline_compendiums_world_bibles_homeschool_library_and_games_are_loaded() {
        assertEquals("2.5", BuildConfig.VERSION_NAME)
        assertEquals("chovetito12@gmail.com", AppUpdateAndSupportHelper.DEVELOPER_CONTACT_EMAIL)
        assertTrue("Expected 300+ saints", OfflineSaintsCompendium.allSaints.size >= 300)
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

        // v2.5 World Bibles (50+ EN, 30+ ES, Aramaic, Greek, Latin, Ethiopian 81-Book, Book of Mormon LDS) & Bible History
        assertTrue(
            "Expected 50+ English Bible translations",
            OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.ENGLISH).size >= 50
        )
        assertTrue(
            "Expected 30+ Spanish Bible translations",
            OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.SPANISH).size >= 30
        )
        assertTrue(
            "Expected Aramaic, Greek, Latin, Ethiopian & Book of Mormon editions",
            OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.ARAMAIC).isNotEmpty() &&
                OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.GREEK).isNotEmpty() &&
                OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.LATIN).isNotEmpty() &&
                OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.ETHIOPIAN).isNotEmpty() &&
                OfflineWorldBiblesAndHistoryData.editionsForGroup(WorldBibleGroup.BOOK_OF_MORMON).isNotEmpty()
        )
        assertTrue("Expected 95+ total world Bible editions", OfflineWorldBiblesAndHistoryData.allWorldEditions.size >= 95)
        assertTrue("Expected 4+ Ethiopian canon books", OfflineWorldBiblesAndHistoryData.ethiopianUniqueBooks.size >= 4)
        assertTrue("Expected 6+ Book of Mormon passages", OfflineWorldBiblesAndHistoryData.bookOfMormonPassages.size >= 6)
        assertTrue("Expected 5+ Bible history chapters", OfflineWorldBiblesAndHistoryData.bibleHistoryChapters.size >= 5)
        assertTrue(
            "Expected Ethiopian Orthodox and Latter-day Saint interpretation lenses",
            InterpretationLens.entries.contains(InterpretationLens.ETHIOPIAN_ORTHODOX) &&
                InterpretationLens.entries.contains(InterpretationLens.LATTER_DAY_SAINT)
        )

        // v2.5 Grand Sacred Art Museum & 18 Historic Manuscripts (incl. Garima Gospels, Rabbula, Peshitta, Alexandrinus, Amiatinus)
        assertTrue(
            "Expected 25+ curated offline museum works",
            OfflineSacredMuseumAndManuscriptsData.curatedArtworks.size >= 25
        )
        assertTrue(
            "Expected 8+ curated sacred relics",
            OfflineSacredMuseumAndManuscriptsData.curatedArtworks.count { it.category == MuseumArtCategory.RELICS } >= 8
        )
        assertTrue(
            "Expected 8+ curated sacred statues",
            OfflineSacredMuseumAndManuscriptsData.curatedArtworks.count { it.category == MuseumArtCategory.STATUES } >= 8
        )
        assertEquals(18, OfflineSacredMuseumAndManuscriptsData.historicalManuscripts.size)

        // v2.5 30-Book Offline Saints & Christian Classics Literature Library
        assertEquals(30, OfflineSacredLiteratureData.books.size)

        // v2.5 Complete K–6 Faith-Based Homeschool Academy (7 Grades × 7 Subjects = 49 Offline Lessons)
        assertEquals(7, HomeschoolGrade.entries.size)
        assertEquals(7, HomeschoolSubject.entries.size)
        assertEquals(49, OfflineHomeschoolCurriculumData.allLessons.size)
        HomeschoolGrade.entries.forEach { grade ->
            assertEquals("Expected 7 subjects for ${grade.name}", 7, OfflineHomeschoolCurriculumData.lessonsFor(grade).size)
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
        assertTrue("Expected 32+ EN kids stories, got ${kidsEn.size}", kidsEn.size >= 32)
        assertTrue("Expected 32+ ES kids stories, got ${kidsEs.size}", kidsEs.size >= 32)
        assertEquals("All EN kids story IDs must be unique", kidsEn.size, kidsEn.map { it.id }.toSet().size)
        assertEquals("All ES kids story IDs must be unique", kidsEs.size, kidsEs.map { it.id }.toSet().size)

        // Sacred Music & Free-Access Catholic/Christian Library
        assertEquals(14, SacredMusicTrack.entries.size)
        assertTrue("Expected 24+ free-access Catholic & Christian music entries", OfflineSacredMusicLibraryData.publicAccessHymns.size >= 24)
        assertEquals(
            SacredMusicTrack.HEROIC_RED_SEA,
            SacredMusicTrack.forStoryOrMood("Moses parts the Red Sea with courage", isKids = false)
        )

        // 5-Level HD-2D Retro Side-Scrollers, 5-Chapter Top-Down RPGs & Ranking Ladder
        assertEquals(2, SideScrollerAdventure.entries.size)
        SideScrollerAdventure.entries.forEach { adventure ->
            assertEquals("Expected 5 stages for ${adventure.id}", 5, adventure.stages.size)
        }
        assertEquals(2, TopDownRpgAdventure.entries.size)
        TopDownRpgAdventure.entries.forEach { rpg ->
            assertEquals("Expected 5 chapters for ${rpg.id}", 5, rpg.chapters.size)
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
}
