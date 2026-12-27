package com.example.data.model

import androidx.annotation.DrawableRes
import com.example.ui.components.SacredLiaisonId

/**
 * Unified catalog of switchable Sign Language Companion Avatars (ASL / LSM),
 * allowing users to choose the classic HD Vector Signer, ANY of the 9 Sacred
 * Section Liaisons, or ANY of the 32 in-app Companion Avatars.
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
    val isLiaison: Boolean = false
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
        isLiaison = false
    )

    val liaisonSigners: List<SignLanguageAvatarOption> by lazy {
        SacredLiaisonId.entries.map { liaison ->
            val robeHex = when (liaison) {
                SacredLiaisonId.OUR_LADY_GUADALUPE -> 0xFF1F5B5B
                SacredLiaisonId.ST_THERESE_LISIEUX -> 0xFF6B3E4A
                SacredLiaisonId.ST_BRIDGET_SWEDEN -> 0xFF5D462F
                SacredLiaisonId.ST_ODILIA -> 0xFF3E3559
                SacredLiaisonId.ST_CLARE_ASSISI -> 0xFF4A3D31
                SacredLiaisonId.ST_BENEDICT_LABRE -> 0xFF294F39
                SacredLiaisonId.ST_MARY_MAGDALENE -> 0xFF5B2C3B
                SacredLiaisonId.INFANT_JESUS -> 0xFF2B5980
                SacredLiaisonId.ARCHANGEL_GABRIEL_ANGELS -> 0xFF2B3D6B
            }
            SignLanguageAvatarOption(
                id = liaison.id,
                nameEn = liaison.nameEn,
                nameEs = liaison.nameEs,
                subtitleEn = liaison.sectionEn,
                subtitleEs = liaison.sectionEs,
                portraitRes = liaison.avatarRes,
                haloColorHex = 0xFFFFE596,
                robeColorHex = robeHex,
                isLiaison = true
            )
        }
    }

    val companionAvatarSigners: List<SignLanguageAvatarOption> by lazy {
        CompanionAvatarCatalog.allAvatars.map { av ->
            SignLanguageAvatarOption(
                id = av.id,
                nameEn = av.nameEn,
                nameEs = av.nameEs,
                subtitleEn = "${av.slot.labelEn} • ${av.styleTagEn}",
                subtitleEs = "${av.slot.labelEs} • ${av.styleTagEs}",
                portraitRes = av.portraitRes,
                haloColorHex = av.haloColorHex,
                robeColorHex = av.auraColorHex,
                isLiaison = false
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
}
