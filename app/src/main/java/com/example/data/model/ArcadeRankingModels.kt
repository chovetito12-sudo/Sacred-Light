package com.example.data.model

import androidx.compose.ui.graphics.Color

enum class ArcadeRankTier(
    val minPoints: Int,
    val titleEn: String,
    val titleEs: String,
    val badgeColor: Color
) {
    PILGRIM_SEEKER(0, "Pilgrim Seeker", "Peregrino Buscador", Color(0xFF7B9E87)),
    GARDEN_EXPLORER(1_500, "Garden Explorer", "Explorador del Jardín", Color(0xFF4CA67A)),
    STARLIGHT_VOYAGER(4_000, "Starlight Voyager", "Navegante de Estrellas", Color(0xFF3E8EC7)),
    VIRTUE_KNIGHT(8_000, "Virtue Knight", "Caballero de Virtud", Color(0xFF7C66C7)),
    GUARDIAN_OF_PEACE(14_000, "Guardian of Peace", "Guardián de la Paz", Color(0xFFD9784E)),
    SERAPH_CHAMPION(22_000, "Golden Seraph Champion", "Campeón Serafín Dorado", Color(0xFFE5A732)),
    GRAND_MASTER_LIGHT(35_000, "Grand Master of Sacred Light", "Gran Maestro de Luz Sagrada", Color(0xFFE65375));

    companion object {
        fun forPoints(points: Int): ArcadeRankTier =
            entries.lastOrNull { points >= it.minPoints } ?: PILGRIM_SEEKER

        fun nextTierFor(points: Int): ArcadeRankTier? =
            entries.firstOrNull { it.minPoints > points }

        fun progressToNext(points: Int): Float {
            val current = forPoints(points)
            val next = nextTierFor(points) ?: return 1f
            val span = (next.minPoints - current.minPoints).coerceAtLeast(1)
            return ((points - current.minPoints).toFloat() / span.toFloat()).coerceIn(0f, 1f)
        }
    }
}
