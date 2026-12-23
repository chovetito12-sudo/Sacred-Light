package com.example

import com.example.data.model.AppLanguage
import com.example.data.offline.OfflineApparitionsCompendiumData
import com.example.data.offline.OfflineCatechismAndStoriesData
import com.example.data.offline.OfflineKidsGardenData
import com.example.data.offline.OfflineLifeMomentsScriptureData
import com.example.data.offline.OfflinePrayersAndRosaryData
import com.example.data.offline.OfflineSaintsCompendium
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun v2_compendiums_are_loaded_and_non_empty() {
        assertEquals("2.0", BuildConfig.VERSION_NAME)
        assertTrue("Expected 300+ saints", OfflineSaintsCompendium.allSaints.size >= 300)
        assertTrue("Expected today's saints non-empty", OfflineSaintsCompendium.todaysSaints().isNotEmpty())
        assertTrue("Expected 40+ apparitions", OfflineApparitionsCompendiumData.allApparitions.size >= 40)
        assertTrue("Expected 65+ prayers", OfflinePrayersAndRosaryData.prayers.size >= 65)
        assertTrue("Expected 10+ novenas", OfflinePrayersAndRosaryData.novenas.size >= 10)
        assertTrue("Expected 30+ life moments", OfflineLifeMomentsScriptureData.entries.size >= 30)
        assertTrue("Expected 14+ classical stories", OfflineCatechismAndStoriesData.classicalAnimatedStories.size >= 14)
        assertTrue("Expected 10+ EN kids stories", OfflineKidsGardenData.allKidsStoriesFor(AppLanguage.ENGLISH).size >= 10)
        assertTrue("Expected 10+ ES kids stories", OfflineKidsGardenData.allKidsStoriesFor(AppLanguage.SPANISH).size >= 10)
    }
}
