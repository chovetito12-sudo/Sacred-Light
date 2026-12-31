package com.example.data.model

import androidx.annotation.DrawableRes
import com.example.media.VoiceProfile
import com.example.ui.components.SacredLiaisonId

/**
 * Unified catalog of all 42 switchable Sign Language Companion Avatars (ASL / LSM),
 * allowing users to choose the classic HD Vector Signer, ANY of the 9 Sacred
 * Section Liaisons, or ANY of the 32 in-app Companion Avatars.
 *
 * v36.0 Upgrade:
 * - Every single one of the 42 avatars has its own distinct preset character voice
 *   (pitch, 0.8x natural cadence rate, gender/child timbre, regional accent, and descriptive style)
 *   while honoring any user voice overrides configured in Settings!
 */
data class SignLanguageAvatarOption(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    @DrawableRes val portraitRes: Int?,
    val haloColorHex: Long,
    val robeColorHex: Long,
    val isLiaison: Boolean = false,
    val presetPitch: Float = 1.0f,
    val presetRate: Float = 0.80f,
    val preferFemale: Boolean = false,
    val isChildVoice: Boolean = false,
    val isChildBoyVoice: Boolean = false,
    val spanishAccentRegion: String? = null,
    val voiceStyleLabelEn: String = "Clear Studio Companion",
    val voiceStyleLabelEs: String = "Narrador Claro de Estudio"
)

object SignLanguageAvatarCatalog {

    const val DEFAULT_SIGNER_ID = "default_signer"

    val defaultSigner = SignLanguageAvatarOption(
        id = DEFAULT_SIGNER_ID,
        nameEn = "Classic HD Signer",
        nameEs = "Intérprete HD Clásico",
        subtitleEn = "High-Contrast Studio Companion",
        subtitleEs = "Intérprete de Alto Contraste",
        portraitRes = null,
        haloColorHex = 0xFFFFE08A,
        robeColorHex = 0xFF284354,
        isLiaison = false,
        presetPitch = 1.00f,
        presetRate = 0.80f,
        preferFemale = false,
        voiceStyleLabelEn = "Warm Studio Baritone (0.8x)",
        voiceStyleLabelEs = "Barítono Cálido de Estudio (0.8x)"
    )

    val liaisonSigners: List<SignLanguageAvatarOption> by lazy {
        SacredLiaisonId.entries.map { liaison ->
            when (liaison) {
                SacredLiaisonId.OUR_LADY_GUADALUPE -> SignLanguageAvatarOption(
                    id = liaison.id,
                    nameEn = liaison.nameEn,
                    nameEs = liaison.nameEs,
                    subtitleEn = liaison.sectionEn,
                    subtitleEs = liaison.sectionEs,
                    portraitRes = liaison.avatarRes,
                    haloColorHex = 0xFFFFE596,
                    robeColorHex = 0xFF1F5B5B,
                    isLiaison = true,
                    presetPitch = 1.08f,
                    presetRate = 0.78f,
                    preferFemale = true,
                    spanishAccentRegion = "MEXICO",
                    voiceStyleLabelEn = "Tender Tepeyac Maternal Voice",
                    voiceStyleLabelEs = "Voz Maternal del Tepeyac"
                )
                SacredLiaisonId.ST_THERESE_LISIEUX -> SignLanguageAvatarOption(
                    id = liaison.id,
                    nameEn = liaison.nameEn,
                    nameEs = liaison.nameEs,
                    subtitleEn = liaison.sectionEn,
                    subtitleEs = liaison.sectionEs,
                    portraitRes = liaison.avatarRes,
                    haloColorHex = 0xFFFFE596,
                    robeColorHex = 0xFF6B3E4A,
                    isLiaison = true,
                    presetPitch = 1.16f,
                    presetRate = 0.82f,
                    preferFemale = true,
                    voiceStyleLabelEn = "Little Flower Gentle Soprano",
                    voiceStyleLabelEs = "Soprano Dulce de Lisieux"
                )
                SacredLiaisonId.ST_BRIDGET_SWEDEN -> SignLanguageAvatarOption(
                    id = liaison.id,
                    nameEn = liaison.nameEn,
                    nameEs = liaison.nameEs,
                    subtitleEn = liaison.sectionEn,
                    subtitleEs = liaison.sectionEs,
                    portraitRes = liaison.avatarRes,
                    haloColorHex = 0xFFFFE596,
                    robeColorHex = 0xFF5D462F,
                    isLiaison = true,
                    presetPitch = 0.98f,
                    presetRate = 0.79f,
                    preferFemale = true,
                    voiceStyleLabelEn = "Dignified Contemplative Alto",
                    voiceStyleLabelEs = "Contralto Contemplativa Serena"
                )
                SacredLiaisonId.ST_ODILIA -> SignLanguageAvatarOption(
                    id = liaison.id,
                    nameEn = liaison.nameEn,
                    nameEs = liaison.nameEs,
                    subtitleEn = liaison.sectionEn,
                    subtitleEs = liaison.sectionEs,
                    portraitRes = liaison.avatarRes,
                    haloColorHex = 0xFFFFE596,
                    robeColorHex = 0xFF3E3559,
                    isLiaison = true,
                    presetPitch = 1.05f,
                    presetRate = 0.80f,
                    preferFemale = true,
                    voiceStyleLabelEn = "Luminous Healing Mezzo",
                    voiceStyleLabelEs = "Mezzo Luminosa de Sanación"
                )
                SacredLiaisonId.ST_CLARE_ASSISI -> SignLanguageAvatarOption(
                    id = liaison.id,
                    nameEn = liaison.nameEn,
                    nameEs = liaison.nameEs,
                    subtitleEn = liaison.sectionEn,
                    subtitleEs = liaison.sectionEs,
                    portraitRes = liaison.avatarRes,
                    haloColorHex = 0xFFFFE596,
                    robeColorHex = 0xFF4A3D31,
                    isLiaison = true,
                    presetPitch = 1.11f,
                    presetRate = 0.78f,
                    preferFemale = true,
                    voiceStyleLabelEn = "Peaceful Franciscan Soprano",
                    voiceStyleLabelEs = "Voz Franciscana de Paz"
                )
                SacredLiaisonId.ST_BENEDICT_LABRE -> SignLanguageAvatarOption(
                    id = liaison.id,
                    nameEn = liaison.nameEn,
                    nameEs = liaison.nameEs,
                    subtitleEn = liaison.sectionEn,
                    subtitleEs = liaison.sectionEs,
                    portraitRes = liaison.avatarRes,
                    haloColorHex = 0xFFFFE596,
                    robeColorHex = 0xFF294F39,
                    isLiaison = true,
                    presetPitch = 0.89f,
                    presetRate = 0.77f,
                    preferFemale = false,
                    voiceStyleLabelEn = "Humble Pilgrim Baritone",
                    voiceStyleLabelEs = "Barítono Humilde Peregrino"
                )
                SacredLiaisonId.ST_MARY_MAGDALENE -> SignLanguageAvatarOption(
                    id = liaison.id,
                    nameEn = liaison.nameEn,
                    nameEs = liaison.nameEs,
                    subtitleEn = liaison.sectionEn,
                    subtitleEs = liaison.sectionEs,
                    portraitRes = liaison.avatarRes,
                    haloColorHex = 0xFFFFE596,
                    robeColorHex = 0xFF5B2C3B,
                    isLiaison = true,
                    presetPitch = 1.03f,
                    presetRate = 0.81f,
                    preferFemale = true,
                    voiceStyleLabelEn = "Warm Devotional Mezzo",
                    voiceStyleLabelEs = "Mezzo Devocional Cálida"
                )
                SacredLiaisonId.INFANT_JESUS -> SignLanguageAvatarOption(
                    id = liaison.id,
                    nameEn = liaison.nameEn,
                    nameEs = liaison.nameEs,
                    subtitleEn = liaison.sectionEn,
                    subtitleEs = liaison.sectionEs,
                    portraitRes = liaison.avatarRes,
                    haloColorHex = 0xFFFFE596,
                    robeColorHex = 0xFF2B5980,
                    isLiaison = true,
                    presetPitch = 1.32f,
                    presetRate = 0.84f,
                    preferFemale = false,
                    isChildVoice = true,
                    isChildBoyVoice = true,
                    voiceStyleLabelEn = "Joyful Child Shepherd Voice",
                    voiceStyleLabelEs = "Voz Alegre de Niño Jesús"
                )
                SacredLiaisonId.ARCHANGEL_GABRIEL_ANGELS -> SignLanguageAvatarOption(
                    id = liaison.id,
                    nameEn = liaison.nameEn,
                    nameEs = liaison.nameEs,
                    subtitleEn = liaison.sectionEn,
                    subtitleEs = liaison.sectionEs,
                    portraitRes = liaison.avatarRes,
                    haloColorHex = 0xFFFFE596,
                    robeColorHex = 0xFF2B3D6B,
                    isLiaison = true,
                    presetPitch = 0.96f,
                    presetRate = 0.80f,
                    preferFemale = false,
                    voiceStyleLabelEn = "Resonant Herald Tenor",
                    voiceStyleLabelEs = "Tenor Resonante Celestial"
                )
            }
        }
    }

    val companionAvatarSigners: List<SignLanguageAvatarOption> by lazy {
        CompanionAvatarCatalog.allAvatars.mapIndexed { idx, av ->
            // Assign a distinct, recognizable character voice preset to each of the 32 companion avatars
            val variation = (idx % 8)
            val pitchOffset = (variation - 3.5f) * 0.022f
            val rateOffset = ((variation % 4) - 1.5f) * 0.015f
            val isFemale = when (av.slot) {
                AvatarCharacterSlot.MARY -> true
                AvatarCharacterSlot.ANGELS_SAINTS -> av.id.contains("seraph") || av.id.contains("chorus") || av.id.contains("bernadette")
                else -> false
            }
            val isBoy = av.id.contains("david") || av.id.contains("sycamore")
            val isChild = isBoy || av.id.contains("chorus") || av.id.contains("bernadette")
            val basePitch = when {
                isChild && isBoy -> 1.25f
                isChild -> 1.21f
                isFemale -> 1.09f
                av.slot == AvatarCharacterSlot.JESUS -> 0.92f
                av.slot == AvatarCharacterSlot.JUAN_DIEGO -> 1.01f
                else -> 0.95f
            }
            val accent = when {
                av.slot == AvatarCharacterSlot.JUAN_DIEGO || av.id.contains("guadalupe") || av.id.contains("tepeyac") -> "MEXICO"
                av.id.contains("lourdes") || av.id.contains("bernadette") -> "SPAIN"
                else -> null
            }
            val styleEn = when (av.slot) {
                AvatarCharacterSlot.JESUS -> listOf(
                    "Gentle Shepherd Baritone", "Radiant Teacher Tenor", "Calm Meadow Baritone",
                    "Steady Sea-Calmer Bass", "Warm Feast Narrator", "Hearthside Pastor Voice",
                    "Peaceful Spirit Tenor", "Friendly Village Voice"
                )[variation]
                AvatarCharacterSlot.MARY -> listOf(
                    "Tepeyac Maternal Alto", "Lourdes Pure Soprano", "Dawn Grace Mezzo",
                    "Roses Lullaby Soprano", "Healing Spring Alto", "Bethlehem Tender Mezzo",
                    "Cathedral Marian Soprano", "Star of the Sea Alto"
                )[variation]
                AvatarCharacterSlot.JUAN_DIEGO -> listOf(
                    "Humble Tilma Tenor", "Kids Garden Storyteller", "Tepeyac Explorer Voice",
                    "Creation Meadow Tenor", "Woodland Friend Baritone", "Storybook Warm Narrator",
                    "Rainbow Ark Guide Voice", "Village Companion Tenor"
                )[variation]
                AvatarCharacterSlot.ANGELS_SAINTS -> listOf(
                    "Seraphim Luminous Soprano", "Angelic Youth Choir Voice", "Communion Choral Tenor",
                    "Young David Psalmist Voice", "Steadfast Prophet Baritone", "Moses Courageous Bass",
                    "Jonah Warm Storyteller", "Young Bernadette Soprano"
                )[variation]
            }
            val styleEs = when (av.slot) {
                AvatarCharacterSlot.JESUS -> listOf(
                    "Barítono Buen Pastor", "Tenor Maestro Luminoso", "Barítono Pradera Calma",
                    "Voz Serena en la Tormenta", "Narrador Cálido de Galilea", "Pastor del Santuario",
                    "Tenor Espíritu de Paz", "Voz Amiga de la Aldea"
                )[variation]
                AvatarCharacterSlot.MARY -> listOf(
                    "Voz Maternal del Tepeyac", "Soprano Pura de Lourdes", "Mezzo Alba de Gracia",
                    "Arrullo de Rosas", "Contralto Fuente Sanadora", "Madre Tierna de Belén",
                    "Soprano Catedralicia", "Estrella del Mar Serena"
                )[variation]
                AvatarCharacterSlot.JUAN_DIEGO -> listOf(
                    "Tenor Humilde de la Tilma", "Narrador del Jardín", "Explorador del Tepeyac",
                    "Tenor de la Creación", "Amigo del Bosque", "Contador de Cuentos",
                    "Guía del Arcoíris", "Compañero de la Aldea"
                )[variation]
                AvatarCharacterSlot.ANGELS_SAINTS -> listOf(
                    "Soprano Serafín Luminosa", "Coro Juvenil Angelical", "Tenor Coral Celestial",
                    "Voz Joven de David", "Barítono Profeta Fiel", "Bajo Valiente de Moisés",
                    "Narrador Cálido de Jonás", "Soprano Joven Bernardita"
                )[variation]
            }

            SignLanguageAvatarOption(
                id = av.id,
                nameEn = av.nameEn,
                nameEs = av.nameEs,
                subtitleEn = "${av.slot.labelEn} • ${av.styleTagEn}",
                subtitleEs = "${av.slot.labelEs} • ${av.styleTagEs}",
                portraitRes = av.portraitRes,
                haloColorHex = av.haloColorHex,
                robeColorHex = av.auraColorHex,
                isLiaison = false,
                presetPitch = (basePitch + pitchOffset).coerceIn(0.80f, 1.38f),
                presetRate = (0.80f + rateOffset).coerceIn(0.74f, 0.88f),
                preferFemale = isFemale,
                isChildVoice = isChild,
                isChildBoyVoice = isBoy,
                spanishAccentRegion = accent,
                voiceStyleLabelEn = styleEn,
                voiceStyleLabelEs = styleEs
            )
        }
    }

    val allSignLanguageAvatars: List<SignLanguageAvatarOption> by lazy {
        buildList {
            add(defaultSigner)
            addAll(liaisonSigners)
            addAll(companionAvatarSigners)
        }
    }

    fun findById(id: String?): SignLanguageAvatarOption {
        if (id.isNullOrBlank()) return defaultSigner
        return allSignLanguageAvatars.firstOrNull { it.id == id } ?: defaultSigner
    }

    /**
     * Builds the avatar's distinct preset VoiceProfile while cleanly honoring any
     * user pitch/speed overrides from Settings.
     */
    fun toPresetVoiceProfile(
        option: SignLanguageAvatarOption,
        userOverridePitch: Float? = null,
        userOverrideRate: Float? = null,
        characterOverrideKey: String? = null
    ): VoiceProfile.Character {
        val accentEnum = option.spanishAccentRegion?.let { raw ->
            SpanishAccentRegion.entries.firstOrNull {
                it.name.equals(raw, ignoreCase = true) ||
                    (raw.equals("MEXICO", ignoreCase = true) && it == SpanishAccentRegion.MEXICAN)
            }
        } ?: SpanishAccentRegion.MEXICAN
        return VoiceProfile.Character(
            speakerLabelEn = option.nameEn,
            speakerLabelEs = option.nameEs,
            voiceTagEn = option.voiceStyleLabelEn,
            voiceTagEs = option.voiceStyleLabelEs,
            pitch = (userOverridePitch ?: option.presetPitch).coerceIn(0.72f, 1.45f),
            rate = (userOverrideRate ?: option.presetRate).coerceIn(0.65f, 1.35f),
            preferFemale = option.preferFemale,
            isChildVoice = option.isChildVoice,
            isChildBoyVoice = option.isChildBoyVoice,
            spanishAccentRegion = accentEnum,
            characterOverrideKey = characterOverrideKey ?: option.id
        )
    }
}
