package com.example.data.offline

import com.example.data.model.CompendiumSaint
import com.example.data.model.SaintVoiceCatalog
import com.example.media.VoiceProfile
import java.util.Calendar

object OfflineSaintsCompendium {

    val allSaints: List<CompendiumSaint> by lazy {
        (OfflineSaintsCompendiumA.januaryToJune +
            OfflineSaintsCompendiumB.julyToDecember +
            OfflineSaintsCompendiumC.globalExpansion +
            OfflineSaintsCompendiumD.janToMarExtra +
            OfflineSaintsCompendiumE.aprToJunExtra +
            OfflineSaintsCompendiumF.julToSepExtra +
            OfflineSaintsCompendiumG.octToDecExtra)
            .distinctBy { it.id }
            .sortedWith(compareBy<CompendiumSaint> { it.month }.thenBy { it.day }.thenBy { it.nameEn })
    }

    val monthNamesEn = listOf(
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    )

    val monthNamesEs = listOf(
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    )

    fun formatFeastDate(month: Int, day: Int, isEs: Boolean): String {
        val safeMonth = month.coerceIn(1, 12)
        return if (isEs) {
            "$day de ${monthNamesEs[safeMonth - 1]}"
        } else {
            "${monthNamesEn[safeMonth - 1]} $day"
        }
    }

    fun todaysSaints(): List<CompendiumSaint> {
        val cal = Calendar.getInstance()
        val month = cal.get(Calendar.MONTH) + 1
        val day = cal.get(Calendar.DAY_OF_MONTH)
        return saintsForDate(month, day)
    }

    /**
     * Returns all saints celebrated on the exact (month, day). If a date has no exact match,
     * returns the nearest upcoming/same-month saint(s) so every day always has inspiring daily stories.
     */
    fun saintsForDate(month: Int, day: Int): List<CompendiumSaint> {
        val exact = allSaints.filter { it.month == month && it.day == day }
        if (exact.isNotEmpty()) return exact

        val inMonth = allSaints.filter { it.month == month }
        if (inMonth.isNotEmpty()) {
            val nearestDay = inMonth.minByOrNull { kotlin.math.abs(it.day - day) }?.day ?: inMonth.first().day
            return inMonth.filter { it.day == nearestDay }
        }
        return allSaints.take(2)
    }

    fun hasExactFeastOn(month: Int, day: Int): Boolean =
        allSaints.any { it.month == month && it.day == day }

    fun saintsForMonth(month: Int): List<CompendiumSaint> =
        allSaints.filter { it.month == month }.sortedWith(compareBy({ it.day }, { it.nameEn }))

    fun voiceProfileFor(saint: CompendiumSaint, isEs: Boolean): VoiceProfile {
        val existingSig = SaintVoiceCatalog.signatures[saint.id]
        if (existingSig != null) {
            return VoiceProfile.Saint(existingSig, saint.displayName(isEs))
        }
        // Warm, natural gender-specific voice tuned cleanly by character & era
        val seed = kotlin.math.abs(saint.id.hashCode())
        val pitchOffset = ((seed % 5) - 2) * 0.015f // gentle ±0.03 variation, never robotic
        val basePitch = if (saint.isFemale) 1.01f else 0.94f
        val baseRate = 0.95f + ((seed % 3) - 1) * 0.015f
        return VoiceProfile.Character(
            speakerLabelEn = saint.nameEn,
            speakerLabelEs = saint.nameEs,
            voiceTagEn = if (saint.isFemale) "Warm Female Voice • ${saint.titleEn}" else "Warm Male Voice • ${saint.titleEn}",
            voiceTagEs = if (saint.isFemale) "Voz Femenina Cálida • ${saint.titleEs}" else "Voz Masculina Cálida • ${saint.titleEs}",
            pitch = (basePitch + pitchOffset).coerceIn(0.89f, 1.05f),
            rate = baseRate.coerceIn(0.92f, 0.98f),
            preferFemale = saint.isFemale
        )
    }
}
