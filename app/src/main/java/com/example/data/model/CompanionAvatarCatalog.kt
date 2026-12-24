package com.example.data.model

import androidx.annotation.DrawableRes
import com.example.R

enum class AvatarCharacterSlot(
    val key: String,
    val labelEn: String,
    val labelEs: String
) {
    JESUS("jesus", "Jesus", "Jesús"),
    MARY("mary", "Holy Mother Mary", "Madre María"),
    JUAN_DIEGO("juan_diego", "Saint Juan Diego", "San Juan Diego"),
    ANGELS_SAINTS("angels_saints", "Angels & Saints", "Ángeles y Santos")
}

data class CompanionAvatarOption(
    val id: String,
    val slot: AvatarCharacterSlot,
    val nameEn: String,
    val nameEs: String,
    val styleTagEn: String,
    val styleTagEs: String,
    @DrawableRes val portraitRes: Int,
    val haloColorHex: Long,
    val auraColorHex: Long
)

/**
 * 32 100%-offline bundled selectable avatars (8 rich variations for each character:
 * Jesus, Holy Mother Mary, Saint Juan Diego, and Angels & Saints).
 */
object CompanionAvatarCatalog {

    val allAvatars: List<CompanionAvatarOption> = listOf(
        // JESUS (8 selectable avatars)
        CompanionAvatarOption("jesus_shepherd", AvatarCharacterSlot.JESUS, "Good Shepherd", "Buen Pastor", "Warm Oil Portrait", "Óleo Cálido", R.drawable.img_avatar_jesus_shepherd_1798069984427, 0xFFFFDE7D, 0xFFE6A94C),
        CompanionAvatarOption("jesus_radiant", AvatarCharacterSlot.JESUS, "Radiant Stained Glass", "Vitral Luminoso", "Golden Sunbeams", "Rayos de Luz", R.drawable.img_avatar_jesus_radiant_1798070008345, 0xFFFFE58A, 0xFF4F8CC9),
        CompanionAvatarOption("jesus_classical_shepherd", AvatarCharacterSlot.JESUS, "Green Pastures", "Praderas Verdes", "Classical Fresco", "Fresco Clásico", R.drawable.img_classical_good_shepherd_1798037955611, 0xFFF7D57E, 0xFF5D9E6E),
        CompanionAvatarOption("jesus_calming_sea", AvatarCharacterSlot.JESUS, "Peace Over the Storm", "Paz en la Tormenta", "Rembrandt Light", "Luz de Rembrandt", R.drawable.img_classical_calming_storm_1798037956329, 0xFFFFE49E, 0xFF3E6F9E),
        CompanionAvatarOption("jesus_bread_life", AvatarCharacterSlot.JESUS, "Bread of Life", "Pan de Vida", "Galilee Feast", "Banquete en Galilea", R.drawable.img_story_loaves_fishes_1798067979215, 0xFFF9D876, 0xFFD98B4E),
        CompanionAvatarOption("jesus_sacred_hearth", AvatarCharacterSlot.JESUS, "Warm Sanctuary Light", "Luz del Santuario", "Candlelight Warmth", "Luz de Vela", R.drawable.img_sacred_hearth_1798035481162, 0xFFFFC966, 0xFFD96E3C),
        CompanionAvatarOption("jesus_spirit_dove", AvatarCharacterSlot.JESUS, "Spirit of Peace", "Espíritu de Paz", "Pentecost Glow", "Luz de Pentecostés", R.drawable.img_story_pentecost_dove_1798068006120, 0xFFFFE082, 0xFFE37E44),
        CompanionAvatarOption("jesus_sycamore_friend", AvatarCharacterSlot.JESUS, "Welcoming Friend", "Amigo Cercano", "Sunlit Village", "Aldea Soleada", R.drawable.img_story_sycamore_tree_1798068007621, 0xFFFFE184, 0xFF6DA362),

        // HOLY MOTHER MARY (8 selectable avatars)
        CompanionAvatarOption("mary_guadalupe", AvatarCharacterSlot.MARY, "Our Lady of Guadalupe", "Virgen de Guadalupe", "Starry Turquoise Mantle", "Manto Estrellado", R.drawable.img_avatar_mary_guadalupe_1798069984540, 0xFFFFE48A, 0xFF3D9C98),
        CompanionAvatarOption("mary_lourdes", AvatarCharacterSlot.MARY, "Our Lady of Lourdes", "Virgen de Lourdes", "White Veil & Blue Sash", "Velo Blanco y Azul", R.drawable.img_avatar_mary_lourdes_1798070007075, 0xFFFFEBA8, 0xFF5FA3D9),
        CompanionAvatarOption("mary_annunciation", AvatarCharacterSlot.MARY, "Dawn of Grace", "Alba de Gracia", "Fra Angelico Gold", "Oro Fra Angelico", R.drawable.img_classical_annunciation_1798037954451, 0xFFFFDF7C, 0xFFC77389),
        CompanionAvatarOption("mary_roses_tepeyac", AvatarCharacterSlot.MARY, "Queen of Castilian Roses", "Reina de las Rosas", "Tepeyac Blossoms", "Rosas del Tepeyac", R.drawable.img_classical_guadalupe_roses_1798052163654, 0xFFFFD873, 0xFFD95B7A),
        CompanionAvatarOption("mary_grotto_spring", AvatarCharacterSlot.MARY, "Spring of Healing", "Fuente de Sanación", "Pyrenean Grotto", "Gruta de los Pirineos", R.drawable.img_classical_lourdes_grotto_1798052167724, 0xFFFFE79E, 0xFF4E8FC2),
        CompanionAvatarOption("mary_bethlehem_star", AvatarCharacterSlot.MARY, "Mother of Bethlehem", "Madre en Belén", "Starlight Manger", "Estrella de Belén", R.drawable.img_story_nativity_bethlehem_1798067957102, 0xFFFFE585, 0xFF3A5F9E),
        CompanionAvatarOption("mary_eucharist_grace", AvatarCharacterSlot.MARY, "Mother of the Eucharist", "Madre Eucarística", "Cathedral Light", "Luz de Catedral", R.drawable.img_classical_holy_mass_1798052168275, 0xFFFFDC7A, 0xFFB87846),
        CompanionAvatarOption("mary_dawn_sanctuary", AvatarCharacterSlot.MARY, "Star of the Sea", "Estrella del Mar", "Peaceful Dawn", "Amanecer Sereno", R.drawable.img_hero_sanctuary_1798035482719, 0xFFFFE38E, 0xFF4C7FA8),

        // SAINT JUAN DIEGO (8 selectable avatars)
        CompanionAvatarOption("jd_roses_portrait", AvatarCharacterSlot.JUAN_DIEGO, "Keeper of Winter Roses", "Guardián de las Rosas", "Warm Tilma Portrait", "Retrato con Tilma", R.drawable.img_avatar_juan_diego_1798069985148, 0xFFFFDC7C, 0xFFD9536A),
        CompanionAvatarOption("jd_kids_garden", AvatarCharacterSlot.JUAN_DIEGO, "Kids Garden Guide", "Guía del Jardín", "With Kids & Angels", "Con Niños y Ángeles", R.drawable.img_juan_diego_garden_1798037980907, 0xFFFFDF82, 0xFF5EA36D),
        CompanionAvatarOption("jd_hd2d_tepeyac", AvatarCharacterSlot.JUAN_DIEGO, "HD-2D Tepeyac Hero", "Héroe HD-2D Tepeyac", "16-Bit Sunrise Quest", "Aventura 16-Bit", R.drawable.img_game_hd2d_tepeyac_1798069986898, 0xFFFFE17D, 0xFF4CA873),
        CompanionAvatarOption("jd_creation_bloom", AvatarCharacterSlot.JUAN_DIEGO, "Garden of Creation", "Jardín de la Creación", "Sunlit Meadow", "Pradera Soleada", R.drawable.img_story_creation_garden_1798067957974, 0xFFFFE28A, 0xFF64A854),
        CompanionAvatarOption("jd_earth_friend", AvatarCharacterSlot.JUAN_DIEGO, "Friend of Nature", "Amigo de la Naturaleza", "Woodland Peace", "Paz del Bosque", R.drawable.img_earth_garden_1798035484558, 0xFFFAD778, 0xFF4E9162),
        CompanionAvatarOption("jd_storyteller", AvatarCharacterSlot.JUAN_DIEGO, "Master Storyteller", "Contador de Historias", "Storybook Glow", "Luz de Cuento", R.drawable.img_kids_stories_banner_1798035484369, 0xFFFFDF85, 0xFFD9874E),
        CompanionAvatarOption("jd_rainbow_ark", AvatarCharacterSlot.JUAN_DIEGO, "Rainbow Explorer", "Explorador del Arcoíris", "Ark & Doves", "Arca y Palomas", R.drawable.img_kids_ark_wonder_1798037955431, 0xFFFFE485, 0xFF4298B8),
        CompanionAvatarOption("jd_galilee_village", AvatarCharacterSlot.JUAN_DIEGO, "Village RPG Guide", "Guía RPG de la Aldea", "HD-2D Village", "Aldea HD-2D", R.drawable.img_game_hd2d_galilee_rpg_1798069987803, 0xFFFFDE7A, 0xFF4E9E8B),

        // ANGELS & SAINTS (8 selectable avatars)
        CompanionAvatarOption("angel_seraph_aria", AvatarCharacterSlot.ANGELS_SAINTS, "Aria the Seraph & Cherub", "Aria Serafín y Querubín", "Six Golden Wings", "Seis Alas Doradas", R.drawable.img_avatar_angel_seraph_1798070007577, 0xFFFFE796, 0xFFE38B9B),
        CompanionAvatarOption("angel_chorus_garden", AvatarCharacterSlot.ANGELS_SAINTS, "Heavenly Angel Choir", "Coro de Ángeles", "Singing Starlight", "Luz Celestial", R.drawable.img_kids_angels_chorus_1798052168993, 0xFFFFE28A, 0xFF74A8DC),
        CompanionAvatarOption("saints_communion", AvatarCharacterSlot.ANGELS_SAINTS, "Communion of Saints", "Comunión de los Santos", "Fra Angelico Court", "Corte Celestial", R.drawable.img_classical_saints_communion_1798052165971, 0xFFFFDC76, 0xFFC79B4C),
        CompanionAvatarOption("saint_david_harp", AvatarCharacterSlot.ANGELS_SAINTS, "David's Golden Harp", "Arpa de David", "Psalmist Melody", "Melodía de Salmos", R.drawable.img_story_david_harp_1798067957855, 0xFFFFDF7A, 0xFF6B9E5C),
        CompanionAvatarOption("saint_daniel_lions", AvatarCharacterSlot.ANGELS_SAINTS, "Daniel & Peace Lions", "Daniel y los Leones", "Starlight Protection", "Protección Nocturna", R.drawable.img_story_daniel_lions_1798068002475, 0xFFFFDE82, 0xFF4F6B9C),
        CompanionAvatarOption("saint_moses_sea", AvatarCharacterSlot.ANGELS_SAINTS, "Moses & Pillar of Fire", "Moisés y el Mar Rojo", "Courage & Freedom", "Valentía y Libertad", R.drawable.img_story_red_sea_parting_1798067980189, 0xFFFFD86B, 0xFF3494A8),
        CompanionAvatarOption("saint_jonah_whale", AvatarCharacterSlot.ANGELS_SAINTS, "Jonah's Ocean Wonder", "Maravilla de Jonás", "Second Chances", "Segundas Oportunidades", R.drawable.img_story_jonah_whale_1798067977668, 0xFFFFE082, 0xFF397FA8),
        CompanionAvatarOption("saint_bernadette_lantern", AvatarCharacterSlot.ANGELS_SAINTS, "Lourdes Lantern Grotto", "Linterna de Lourdes", "HD-2D Starlight", "Luz HD-2D", R.drawable.img_game_hd2d_lourdes_grotto_1798070005256, 0xFFFFE590, 0xFF4B7BB0)
    )

    fun avatarsFor(slot: AvatarCharacterSlot): List<CompanionAvatarOption> =
        allAvatars.filter { it.slot == slot }

    fun selectedOrDefault(slot: AvatarCharacterSlot, savedMap: Map<String, String>): CompanionAvatarOption {
        val savedId = savedMap[slot.key]
        return allAvatars.firstOrNull { it.slot == slot && it.id == savedId }
            ?: avatarsFor(slot).first()
    }
}
