package com.example.data.kids

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

enum class ColoringPageCategory(val emoji: String, val labelEn: String, val labelEs: String) {
    OUR_LORD_JESUS("✝️", "Our Lord Jesus", "Nuestro Señor Jesús"),
    HOLY_MOTHER_MARY("🌹", "Holy Mother Mary", "Santa Madre María"),
    SAINTS("🌟", "Saints", "Santos"),
    MARTYRS("🌴", "Martyrs", "Mártires"),
    BLESSED_VENERABLES("🕯️", "Blessed & Venerables", "Beatos y Venerables"),
    ANGELS("👼", "Angels", "Ángeles"),
    HEAVEN_GLORY("👑", "Heaven & Glory", "Cielo y Gloria"),
    CREATION_LANDSCAPES("🌈", "Creation Landscapes", "Paisajes de la Creación")
}

enum class ColoringMotif {
    GOOD_SHEPHERD, NATIVITY_STAR, SACRED_HEART, LOAVES_FISHES, CALMING_STORM, RESURRECTION_SUN, LAST_SUPPER_CHALICE,
    GUADALUPE_ROSES, IMMACULATE_HEART, FATIMA_SUN, LOURDES_GROTTO, STAR_OF_SEA, ROSARY_CROWN, ANNUNCIATION_LILY,
    ST_FRANCIS_BIRDS, ST_THERESE_ROSES, ST_JOSEPH_LILIES, ST_JUAN_DIEGO_TILMA, ST_PATRICK_SHAMROCK, ST_CLARE_MONSTRANCE, ST_NICHOLAS_GIFTS,
    ST_STEPHEN_PALM, ST_CECELIA_HARP, ST_LAWRENCE_LAMP, ST_AGNES_LAMB, ST_PERPETUA_LADDER, ST_MAXIMILIAN_CROWN,
    BL_CARLO_SUN, BL_PIER_GIORGIO_PEAK, BL_SOLANUS_VIOLIN, BL_CHIARA_LIGHT, VEN_FULTON_CROSS, VEN_AUGUSTUS_ANCHOR,
    GUARDIAN_ANGEL, ST_MICHAEL_SHIELD, ST_GABRIEL_TRUMPET, ST_RAPHAEL_FISH, CHERUB_CLOUD, ANGEL_CHOIR,
    NEW_JERUSALEM_GATE, ROSE_WINDOW, TREE_OF_LIFE, GOLDEN_CROWN_DOVE, CELESTIAL_HARP,
    NOAH_ARK_RAINBOW, CREATION_GARDEN, FRIENDLY_WHALE, MOUNTAIN_SUNRISE, PEACEFUL_MEADOW, STARRY_NIGHT_LAKE
}

data class SacredColoringPage(
    val id: String,
    val emoji: String,
    val titleEn: String,
    val titleEs: String,
    val category: ColoringPageCategory,
    val motif: ColoringMotif
)

/**
 * 50 Sacred Coloring Pages across 8 categories rendered with clean, thick, flood-fill-friendly
 * dark outlines on pure white drawing paper.
 */
object KidsColoringPages50Catalog {

    val all50Pages: List<SacredColoringPage> = listOf(
        // 1. Our Lord Jesus (7)
        SacredColoringPage("cp_jesus_shepherd", "🐑", "The Good Shepherd", "El Buen Pastor", ColoringPageCategory.OUR_LORD_JESUS, ColoringMotif.GOOD_SHEPHERD),
        SacredColoringPage("cp_jesus_nativity", "🌟", "Baby Jesus in Bethlehem", "El Niño Jesús en Belén", ColoringPageCategory.OUR_LORD_JESUS, ColoringMotif.NATIVITY_STAR),
        SacredColoringPage("cp_jesus_sacred_heart", "❤️", "Sacred Heart of Jesus", "Sagrado Corazón de Jesús", ColoringPageCategory.OUR_LORD_JESUS, ColoringMotif.SACRED_HEART),
        SacredColoringPage("cp_jesus_loaves", "🍞", "Five Loaves & Two Fish", "Cinco Panes y Dos Peces", ColoringPageCategory.OUR_LORD_JESUS, ColoringMotif.LOAVES_FISHES),
        SacredColoringPage("cp_jesus_storm", "⛵", "Jesus Calms the Sea", "Jesús Calma la Tormenta", ColoringPageCategory.OUR_LORD_JESUS, ColoringMotif.CALMING_STORM),
        SacredColoringPage("cp_jesus_easter", "🌅", "Easter Sunrise", "Amanecer de Pascua", ColoringPageCategory.OUR_LORD_JESUS, ColoringMotif.RESURRECTION_SUN),
        SacredColoringPage("cp_jesus_chalice", "🏆", "Living Bread & Chalice", "Pan de Vida y Cáliz", ColoringPageCategory.OUR_LORD_JESUS, ColoringMotif.LAST_SUPPER_CHALICE),

        // 2. Holy Mother Mary (7)
        SacredColoringPage("cp_mary_guadalupe", "🌹", "Our Lady of Guadalupe Roses", "Rosas de Guadalupe", ColoringPageCategory.HOLY_MOTHER_MARY, ColoringMotif.GUADALUPE_ROSES),
        SacredColoringPage("cp_mary_immaculate", "💖", "Immaculate Heart of Mary", "Corazón Inmaculado de María", ColoringPageCategory.HOLY_MOTHER_MARY, ColoringMotif.IMMACULATE_HEART),
        SacredColoringPage("cp_mary_fatima", "☀️", "Our Lady of Fatima", "Nuestra Señora de Fátima", ColoringPageCategory.HOLY_MOTHER_MARY, ColoringMotif.FATIMA_SUN),
        SacredColoringPage("cp_mary_lourdes", "💧", "Lourdes Healing Spring", "Fuente de Lourdes", ColoringPageCategory.HOLY_MOTHER_MARY, ColoringMotif.LOURDES_GROTTO),
        SacredColoringPage("cp_mary_star_sea", "⭐", "Mary, Star of the Sea", "María, Estrella del Mar", ColoringPageCategory.HOLY_MOTHER_MARY, ColoringMotif.STAR_OF_SEA),
        SacredColoringPage("cp_mary_rosary", "📿", "Crown of 12 Stars & Rosary", "Corona de 12 Estrellas y Rosario", ColoringPageCategory.HOLY_MOTHER_MARY, ColoringMotif.ROSARY_CROWN),
        SacredColoringPage("cp_mary_annunciation", "🌸", "Lily of the Annunciation", "Lirio de la Anunciación", ColoringPageCategory.HOLY_MOTHER_MARY, ColoringMotif.ANNUNCIATION_LILY),

        // 3. Saints (7)
        SacredColoringPage("cp_st_francis", "🐦", "St. Francis & Songbirds", "San Francisco y las Aves", ColoringPageCategory.SAINTS, ColoringMotif.ST_FRANCIS_BIRDS),
        SacredColoringPage("cp_st_therese", "🌷", "St. Thérèse Shower of Roses", "Santa Teresita y sus Rosas", ColoringPageCategory.SAINTS, ColoringMotif.ST_THERESE_ROSES),
        SacredColoringPage("cp_st_joseph", "🌿", "St. Joseph's Carpenter Lilies", "Lirios de San José", ColoringPageCategory.SAINTS, ColoringMotif.ST_JOSEPH_LILIES),
        SacredColoringPage("cp_st_juan_diego", "🌺", "St. Juan Diego's Tilma", "La Tilma de San Juan Diego", ColoringPageCategory.SAINTS, ColoringMotif.ST_JUAN_DIEGO_TILMA),
        SacredColoringPage("cp_st_patrick", "☘️", "St. Patrick's Shamrock", "Trébol de San Patricio", ColoringPageCategory.SAINTS, ColoringMotif.ST_PATRICK_SHAMROCK),
        SacredColoringPage("cp_st_clare", "✨", "St. Clare's Golden Light", "Luz Dorada de Santa Clara", ColoringPageCategory.SAINTS, ColoringMotif.ST_CLARE_MONSTRANCE),
        SacredColoringPage("cp_st_nicholas", "🎁", "St. Nicholas's Kind Gifts", "Regalos de San Nicolás", ColoringPageCategory.SAINTS, ColoringMotif.ST_NICHOLAS_GIFTS),

        // 4. Martyrs (6)
        SacredColoringPage("cp_martyr_stephen", "🌴", "St. Stephen's Palm of Peace", "Palma de Paz de San Esteban", ColoringPageCategory.MARTYRS, ColoringMotif.ST_STEPHEN_PALM),
        SacredColoringPage("cp_martyr_cecilia", "🎵", "St. Cecilia's Heavenly Harp", "Arpa de Santa Cecilia", ColoringPageCategory.MARTYRS, ColoringMotif.ST_CECELIA_HARP),
        SacredColoringPage("cp_martyr_lawrence", "🏮", "St. Lawrence Lamp of Charity", "Lámpara de San Lorenzo", ColoringPageCategory.MARTYRS, ColoringMotif.ST_LAWRENCE_LAMP),
        SacredColoringPage("cp_martyr_agnes", "🐑", "St. Agnes & Little White Lamb", "Santa Inés y su Corderito", ColoringPageCategory.MARTYRS, ColoringMotif.ST_AGNES_LAMB),
        SacredColoringPage("cp_martyr_perpetua", "🪜", "St. Perpetua's Golden Ladder", "Escalera de Santa Perpetua", ColoringPageCategory.MARTYRS, ColoringMotif.ST_PERPETUA_LADDER),
        SacredColoringPage("cp_martyr_kolbe", "👑", "St. Maximilian's Two Crowns", "Dos Coronas de San Maximiliano", ColoringPageCategory.MARTYRS, ColoringMotif.ST_MAXIMILIAN_CROWN),

        // 5. Blessed & Venerables (6)
        SacredColoringPage("cp_bl_carlo", "☀️", "St. Carlo Acutis Eucharist Sun", "Sol Eucarístico de Carlo Acutis", ColoringPageCategory.BLESSED_VENERABLES, ColoringMotif.BL_CARLO_SUN),
        SacredColoringPage("cp_bl_frassati", "⛰️", "St. Pier Giorgio Mountain Peak", "Cumbre de Pier Giorgio", ColoringPageCategory.BLESSED_VENERABLES, ColoringMotif.BL_PIER_GIORGIO_PEAK),
        SacredColoringPage("cp_bl_solanus", "🎻", "Bl. Solanus Casey's Violin", "Violín del Beato Solanus", ColoringPageCategory.BLESSED_VENERABLES, ColoringMotif.BL_SOLANUS_VIOLIN),
        SacredColoringPage("cp_bl_chiara", "🕯️", "Bl. Chiara Badano's Radiant Light", "Luz de la Beata Chiara", ColoringPageCategory.BLESSED_VENERABLES, ColoringMotif.BL_CHIARA_LIGHT),
        SacredColoringPage("cp_ven_sheen", "✝️", "Ven. Fulton Sheen's Cross of Hope", "Cruz del Ven. Fulton Sheen", ColoringPageCategory.BLESSED_VENERABLES, ColoringMotif.VEN_FULTON_CROSS),
        SacredColoringPage("cp_ven_tolton", "⚓", "Ven. Augustus Tolton Anchor of Faith", "Ancla del Ven. Augustus Tolton", ColoringPageCategory.BLESSED_VENERABLES, ColoringMotif.VEN_AUGUSTUS_ANCHOR),

        // 6. Angels (6)
        SacredColoringPage("cp_angel_guardian", "👼", "My Guardian Angel", "Mi Ángel de la Guarda", ColoringPageCategory.ANGELS, ColoringMotif.GUARDIAN_ANGEL),
        SacredColoringPage("cp_angel_michael", "🛡️", "St. Michael's Shield of Light", "Escudo de San Miguel", ColoringPageCategory.ANGELS, ColoringMotif.ST_MICHAEL_SHIELD),
        SacredColoringPage("cp_angel_gabriel", "🎺", "St. Gabriel's Joyful Trumpet", "Trompeta de San Gabriel", ColoringPageCategory.ANGELS, ColoringMotif.ST_GABRIEL_TRUMPET),
        SacredColoringPage("cp_angel_raphael", "🐟", "St. Raphael's Healing Journey", "Viaje de San Rafael", ColoringPageCategory.ANGELS, ColoringMotif.ST_RAPHAEL_FISH),
        SacredColoringPage("cp_angel_cherub", "☁️", "Little Cherub on a Cloud", "Querubín en una Nube", ColoringPageCategory.ANGELS, ColoringMotif.CHERUB_CLOUD),
        SacredColoringPage("cp_angel_choir", "🎶", "Choir of Singing Angels", "Coro de Ángeles Cantores", ColoringPageCategory.ANGELS, ColoringMotif.ANGEL_CHOIR),

        // 7. Heaven & Glory (5)
        SacredColoringPage("cp_heaven_gate", "🏰", "Pearly Gates of Heaven", "Puertas del Cielo", ColoringPageCategory.HEAVEN_GLORY, ColoringMotif.NEW_JERUSALEM_GATE),
        SacredColoringPage("cp_heaven_rose_window", "🪟", "Cathedral Rose Window", "Vitral de Catedral", ColoringPageCategory.HEAVEN_GLORY, ColoringMotif.ROSE_WINDOW),
        SacredColoringPage("cp_heaven_tree_life", "🌳", "Heaven's Tree of Life", "Árbol de la Vida", ColoringPageCategory.HEAVEN_GLORY, ColoringMotif.TREE_OF_LIFE),
        SacredColoringPage("cp_heaven_dove_crown", "🕊️", "Dove of Peace & Crown of Glory", "Paloma de Paz y Corona", ColoringPageCategory.HEAVEN_GLORY, ColoringMotif.GOLDEN_CROWN_DOVE),
        SacredColoringPage("cp_heaven_harp", "🎼", "Celestial Harp & Stars", "Arpa Celestial y Estrellas", ColoringPageCategory.HEAVEN_GLORY, ColoringMotif.CELESTIAL_HARP),

        // 8. Creation Landscapes (6)
        SacredColoringPage("cp_create_noah", "⛵", "Noah's Ark & Rainbow", "Arca de Noé y Arcoíris", ColoringPageCategory.CREATION_LANDSCAPES, ColoringMotif.NOAH_ARK_RAINBOW),
        SacredColoringPage("cp_create_garden", "🌻", "Sunflowers & Creation Garden", "Jardín de la Creación", ColoringPageCategory.CREATION_LANDSCAPES, ColoringMotif.CREATION_GARDEN),
        SacredColoringPage("cp_create_whale", "🐳", "Jonah's Friendly Whale", "Ballena Amiga de Jonás", ColoringPageCategory.CREATION_LANDSCAPES, ColoringMotif.FRIENDLY_WHALE),
        SacredColoringPage("cp_create_mountain", "🏔️", "Sunrise Over Holy Mountains", "Amanecer en las Montañas", ColoringPageCategory.CREATION_LANDSCAPES, ColoringMotif.MOUNTAIN_SUNRISE),
        SacredColoringPage("cp_create_meadow", "🦋", "Butterfly & Lamb Meadow", "Pradera de Mariposas", ColoringPageCategory.CREATION_LANDSCAPES, ColoringMotif.PEACEFUL_MEADOW),
        SacredColoringPage("cp_create_starry_lake", "🌙", "Starry Night Over Galilee Lake", "Noche Estrellada en Galilea", ColoringPageCategory.CREATION_LANDSCAPES, ColoringMotif.STARRY_NIGHT_LAKE)
    )

    fun byId(id: String): SacredColoringPage? = all50Pages.firstOrNull { it.id == id }

    /**
     * Renders crisp thick black-line coloring book templates onto any Canvas (e.g., 1000x660)
     * with closed regions ideal for Flood Fill Bucket coloring!
     */
    fun drawColoringPageOnto(canvas: Canvas, page: SacredColoringPage, w: Float, h: Float) {
        canvas.drawColor(Color.WHITE)
        val ink = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(24, 32, 48)
            style = Paint.Style.STROKE
            strokeWidth = 6f
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
        val thinInk = Paint(ink).apply { strokeWidth = 4f }

        // Decorative rounded coloring book frame
        canvas.drawRoundRect(RectF(22f, 22f, w - 22f, h - 22f), 26f, 26f, thinInk)

        fun drawStar(cx: Float, cy: Float, outerR: Float, innerR: Float, points: Int = 5) {
            val p = Path()
            for (i in 0 until points * 2) {
                val r = if (i % 2 == 0) outerR else innerR
                val a = (i * PI / points) - PI / 2
                val x = cx + cos(a).toFloat() * r
                val y = cy + sin(a).toFloat() * r
                if (i == 0) p.moveTo(x, y) else p.lineTo(x, y)
            }
            p.close()
            canvas.drawPath(p, ink)
        }

        fun drawHeart(cx: Float, cy: Float, s: Float) {
            val p = Path().apply {
                moveTo(cx, cy + s * 0.85f)
                cubicTo(cx - s * 1.4f, cy + s * 0.1f, cx - s * 1.1f, cy - s * 0.95f, cx, cy - s * 0.25f)
                cubicTo(cx + s * 1.1f, cy - s * 0.95f, cx + s * 1.4f, cy + s * 0.1f, cx, cy + s * 0.85f)
                close()
            }
            canvas.drawPath(p, ink)
        }

        fun drawCross(cx: Float, cy: Float, armW: Float, armH: Float, thick: Float) {
            val hw = thick / 2f
            val p = Path().apply {
                moveTo(cx - hw, cy - armH * 0.45f)
                lineTo(cx + hw, cy - armH * 0.45f)
                lineTo(cx + hw, cy - hw)
                lineTo(cx + armW / 2f, cy - hw)
                lineTo(cx + armW / 2f, cy + hw)
                lineTo(cx + hw, cy + hw)
                lineTo(cx + hw, cy + armH * 0.55f)
                lineTo(cx - hw, cy + armH * 0.55f)
                lineTo(cx - hw, cy + hw)
                lineTo(cx - armW / 2f, cy + hw)
                lineTo(cx - armW / 2f, cy - hw)
                lineTo(cx - hw, cy - hw)
                close()
            }
            canvas.drawPath(p, ink)
        }

        fun drawFlower(cx: Float, cy: Float, r: Float, petals: Int = 6) {
            for (i in 0 until petals) {
                val a = (i * 2.0 * PI / petals)
                canvas.drawCircle(cx + cos(a).toFloat() * r, cy + sin(a).toFloat() * r, r * 0.58f, ink)
            }
            canvas.drawCircle(cx, cy, r * 0.46f, ink)
        }

        fun drawCloud(cx: Float, cy: Float, s: Float) {
            canvas.drawCircle(cx - s * 0.65f, cy, s * 0.45f, ink)
            canvas.drawCircle(cx, cy - s * 0.25f, s * 0.58f, ink)
            canvas.drawCircle(cx + s * 0.65f, cy, s * 0.45f, ink)
            canvas.drawLine(cx - s * 0.9f, cy + s * 0.42f, cx + s * 0.9f, cy + s * 0.42f, ink)
        }

        fun drawAngelWingsAndHalo(cx: Float, cy: Float, scale: Float = 1f) {
            // Halo
            canvas.drawOval(RectF(cx - 55f * scale, cy - 165f * scale, cx + 55f * scale, cy - 135f * scale), ink)
            // Head
            canvas.drawCircle(cx, cy - 90f * scale, 48f * scale, ink)
            // Smiling face
            canvas.drawCircle(cx - 16f * scale, cy - 98f * scale, 5f * scale, ink)
            canvas.drawCircle(cx + 16f * scale, cy - 98f * scale, 5f * scale, ink)
            canvas.drawArc(RectF(cx - 18f * scale, cy - 86f * scale, cx + 18f * scale, cy - 62f * scale), 15f, 150f, false, thinInk)
            // Robe
            val robe = Path().apply {
                moveTo(cx - 32f * scale, cy - 42f * scale)
                lineTo(cx - 95f * scale, cy + 145f * scale)
                lineTo(cx + 95f * scale, cy + 145f * scale)
                lineTo(cx + 32f * scale, cy - 42f * scale)
                close()
            }
            canvas.drawPath(robe, ink)
            // Left & Right Wings
            val lw = Path().apply {
                moveTo(cx - 34f * scale, cy - 20f * scale)
                cubicTo(cx - 210f * scale, cy - 140f * scale, cx - 240f * scale, cy + 50f * scale, cx - 64f * scale, cy + 68f * scale)
                close()
            }
            val rw = Path().apply {
                moveTo(cx + 34f * scale, cy - 20f * scale)
                cubicTo(cx + 210f * scale, cy - 140f * scale, cx + 240f * scale, cy + 50f * scale, cx + 64f * scale, cy + 68f * scale)
                close()
            }
            canvas.drawPath(lw, ink)
            canvas.drawPath(rw, ink)
        }

        val cx = w / 2f
        val cy = h / 2f

        when (page.motif) {
            ColoringMotif.SACRED_HEART, ColoringMotif.IMMACULATE_HEART -> {
                drawHeart(cx, cy + 40f, 165f)
                // Crown of flame & cross/flowers above heart
                val flame = Path().apply {
                    moveTo(cx - 42f, cy - 60f)
                    cubicTo(cx - 60f, cy - 140f, cx - 10f, cy - 190f, cx, cy - 220f)
                    cubicTo(cx + 20f, cy - 180f, cx + 62f, cy - 135f, cx + 42f, cy - 60f)
                    close()
                }
                canvas.drawPath(flame, ink)
                if (page.motif == ColoringMotif.SACRED_HEART) {
                    drawCross(cx, cy - 215f, 80f, 95f, 18f)
                } else {
                    drawFlower(cx - 90f, cy + 20f, 26f)
                    drawFlower(cx + 90f, cy + 20f, 26f)
                    drawFlower(cx, cy + 95f, 28f)
                }
                for (i in 0 until 12) {
                    val a = i * 2.0 * PI / 12.0
                    canvas.drawLine(
                        cx + cos(a).toFloat() * 215f, cy + sin(a).toFloat() * 195f,
                        cx + cos(a).toFloat() * 270f, cy + sin(a).toFloat() * 245f,
                        thinInk
                    )
                }
            }
            ColoringMotif.ROSE_WINDOW -> {
                val r = 245f
                canvas.drawCircle(cx, cy, r, ink)
                canvas.drawCircle(cx, cy, r * 0.72f, ink)
                canvas.drawCircle(cx, cy, r * 0.35f, ink)
                for (i in 0 until 12) {
                    val a = i * 2.0 * PI / 12.0
                    canvas.drawLine(cx, cy, cx + cos(a).toFloat() * r, cy + sin(a).toFloat() * r, thinInk)
                    canvas.drawCircle(cx + cos(a).toFloat() * r * 0.54f, cy + sin(a).toFloat() * r * 0.54f, 34f, ink)
                    canvas.drawCircle(cx + cos(a).toFloat() * r * 0.86f, cy + sin(a).toFloat() * r * 0.86f, 24f, ink)
                }
            }
            ColoringMotif.NOAH_ARK_RAINBOW, ColoringMotif.CALMING_STORM -> {
                // Rainbow arcs
                for (i in 0..4) {
                    val rad = 360f - i * 34f
                    canvas.drawArc(RectF(cx - rad, cy + 40f - rad, cx + rad, cy + 40f + rad), 180f, 180f, false, ink)
                }
                // Ark hull
                val hull = Path().apply {
                    moveTo(cx - 250f, cy + 75f)
                    lineTo(cx + 250f, cy + 75f)
                    lineTo(cx + 185f, cy + 195f)
                    lineTo(cx - 185f, cy + 195f)
                    close()
                }
                canvas.drawPath(hull, ink)
                // Cabin & roof
                canvas.drawRect(RectF(cx - 150f, cy - 25f, cx + 150f, cy + 75f), ink)
                val roof = Path().apply {
                    moveTo(cx - 180f, cy - 25f)
                    lineTo(cx, cy - 105f)
                    lineTo(cx + 180f, cy - 25f)
                    close()
                }
                canvas.drawPath(roof, ink)
                canvas.drawCircle(cx - 80f, cy + 25f, 22f, ink)
                canvas.drawCircle(cx, cy + 25f, 22f, ink)
                canvas.drawCircle(cx + 80f, cy + 25f, 22f, ink)
                // Waves
                for (x in 60..900 step 90) {
                    canvas.drawArc(RectF(x.toFloat(), cy + 185f, x + 90f, cy + 235f), 0f, 180f, false, ink)
                }
            }
            ColoringMotif.GUARDIAN_ANGEL, ColoringMotif.ST_MICHAEL_SHIELD, ColoringMotif.ST_GABRIEL_TRUMPET,
            ColoringMotif.ST_RAPHAEL_FISH, ColoringMotif.CHERUB_CLOUD, ColoringMotif.ANGEL_CHOIR -> {
                drawAngelWingsAndHalo(cx, cy + 25f, 1.05f)
                drawStar(cx - 265f, cy - 170f, 36f, 16f)
                drawStar(cx + 265f, cy - 170f, 36f, 16f)
                drawCloud(cx - 260f, cy + 160f, 65f)
                drawCloud(cx + 260f, cy + 160f, 65f)
                if (page.motif == ColoringMotif.ST_MICHAEL_SHIELD) {
                    val shield = Path().apply {
                        moveTo(cx - 58f, cy + 10f)
                        lineTo(cx + 58f, cy + 10f)
                        lineTo(cx + 52f, cy + 95f)
                        lineTo(cx, cy + 135f)
                        lineTo(cx - 52f, cy + 95f)
                        close()
                    }
                    canvas.drawPath(shield, ink)
                    drawCross(cx, cy + 65f, 60f, 75f, 14f)
                }
            }
            ColoringMotif.GUADALUPE_ROSES, ColoringMotif.ST_THERESE_ROSES, ColoringMotif.ST_JUAN_DIEGO_TILMA,
            ColoringMotif.ANNUNCIATION_LILY, ColoringMotif.ST_JOSEPH_LILIES, ColoringMotif.CREATION_GARDEN -> {
                // Radiant rose wreath / flower bouquet
                drawFlower(cx, cy - 20f, 82f, 8)
                drawFlower(cx - 220f, cy + 50f, 52f, 6)
                drawFlower(cx + 220f, cy + 50f, 52f, 6)
                drawFlower(cx - 175f, cy - 150f, 40f, 6)
                drawFlower(cx + 175f, cy - 150f, 40f, 6)
                // Stems & leaves
                canvas.drawLine(cx, cy + 90f, cx, cy + 255f, ink)
                canvas.drawOval(RectF(cx - 95f, cy + 150f, cx - 5f, cy + 205f), ink)
                canvas.drawOval(RectF(cx + 5f, cy + 150f, cx + 95f, cy + 205f), ink)
                drawStar(cx, cy - 215f, 42f, 18f, 8)
            }
            ColoringMotif.GOOD_SHEPHERD, ColoringMotif.ST_AGNES_LAMB, ColoringMotif.PEACEFUL_MEADOW -> {
                // Rolling hills & happy wooly lamb
                canvas.drawArc(RectF(-100f, h * 0.65f, w * 0.65f, h * 1.25f), 180f, 180f, false, ink)
                canvas.drawArc(RectF(w * 0.35f, h * 0.60f, w * 1.15f, h * 1.25f), 180f, 180f, false, ink)
                // Fluffy lamb body (scalloped circles)
                val lx = cx
                val ly = cy + 60f
                for (i in 0 until 8) {
                    val a = i * 2.0 * PI / 8.0
                    canvas.drawCircle(lx + cos(a).toFloat() * 88f, ly + sin(a).toFloat() * 58f, 46f, ink)
                }
                // Lamb head
                canvas.drawOval(RectF(lx - 175f, ly - 75f, lx - 85f, ly + 15f), ink)
                canvas.drawOval(RectF(lx - 205f, ly - 55f, lx - 165f, ly - 25f), ink)
                canvas.drawCircle(lx - 140f, ly - 35f, 6f, ink)
                // Legs
                canvas.drawRect(RectF(lx - 65f, ly + 95f, lx - 38f, ly + 175f), ink)
                canvas.drawRect(RectF(lx + 38f, ly + 95f, lx + 65f, ly + 175f), ink)
                // Smiling sun
                canvas.drawCircle(w * 0.82f, h * 0.22f, 54f, ink)
                for (i in 0 until 10) {
                    val a = i * 2.0 * PI / 10.0
                    canvas.drawLine(
                        w * 0.82f + cos(a).toFloat() * 68f, h * 0.22f + sin(a).toFloat() * 68f,
                        w * 0.82f + cos(a).toFloat() * 98f, h * 0.22f + sin(a).toFloat() * 98f,
                        ink
                    )
                }
            }
            ColoringMotif.FRIENDLY_WHALE, ColoringMotif.LOAVES_FISHES -> {
                // Big smiling whale / fishes & loaves
                canvas.drawOval(RectF(cx - 240f, cy - 95f, cx + 190f, cy + 145f), ink)
                val tail = Path().apply {
                    moveTo(cx + 170f, cy + 25f)
                    lineTo(cx + 285f, cy - 65f)
                    lineTo(cx + 250f, cy + 30f)
                    lineTo(cx + 295f, cy + 115f)
                    close()
                }
                canvas.drawPath(tail, ink)
                canvas.drawCircle(cx - 145f, cy - 10f, 14f, ink)
                canvas.drawArc(RectF(cx - 215f, cy + 15f, cx - 80f, cy + 95f), 10f, 150f, false, ink)
                // Water spout drops
                canvas.drawLine(cx - 75f, cy - 95f, cx - 75f, cy - 195f, ink)
                canvas.drawCircle(cx - 115f, cy - 185f, 18f, ink)
                canvas.drawCircle(cx - 35f, cy - 185f, 18f, ink)
                for (x in 60..900 step 90) {
                    canvas.drawArc(RectF(x.toFloat(), cy + 165f, x + 90f, cy + 215f), 0f, 180f, false, ink)
                }
            }
            ColoringMotif.NATIVITY_STAR, ColoringMotif.STAR_OF_SEA, ColoringMotif.FATIMA_SUN,
            ColoringMotif.BL_CARLO_SUN, ColoringMotif.STARRY_NIGHT_LAKE -> {
                // Giant Star of Bethlehem / Radiant Sunburst over hills & manger/horizon
                drawStar(cx, cy - 75f, 145f, 52f, 8)
                drawStar(cx - 280f, cy - 140f, 44f, 18f, 5)
                drawStar(cx + 280f, cy - 140f, 44f, 18f, 5)
                // Stable roof / hills
                val stable = Path().apply {
                    moveTo(cx - 210f, cy + 125f)
                    lineTo(cx, cy + 15f)
                    lineTo(cx + 210f, cy + 125f)
                    close()
                }
                canvas.drawPath(stable, ink)
                canvas.drawRect(RectF(cx - 160f, cy + 125f, cx + 160f, cy + 235f), ink)
                canvas.drawOval(RectF(cx - 58f, cy + 165f, cx + 58f, cy + 225f), ink)
            }
            ColoringMotif.MOUNTAIN_SUNRISE, ColoringMotif.BL_PIER_GIORGIO_PEAK, ColoringMotif.RESURRECTION_SUN -> {
                // Majestic mountain peaks & rising sun with cross at summit
                canvas.drawCircle(cx, cy - 35f, 105f, ink)
                for (i in 0 until 12) {
                    val a = i * 2.0 * PI / 12.0
                    canvas.drawLine(
                        cx + cos(a).toFloat() * 120f, cy - 35f + sin(a).toFloat() * 120f,
                        cx + cos(a).toFloat() * 175f, cy - 35f + sin(a).toFloat() * 175f,
                        thinInk
                    )
                }
                val m1 = Path().apply {
                    moveTo(40f, h - 40f)
                    lineTo(cx - 140f, cy - 40f)
                    lineTo(cx + 80f, h - 40f)
                    close()
                }
                val m2 = Path().apply {
                    moveTo(cx - 60f, h - 40f)
                    lineTo(cx + 160f, cy - 75f)
                    lineTo(w - 40f, h - 40f)
                    close()
                }
                canvas.drawPath(m1, ink)
                canvas.drawPath(m2, ink)
                drawCross(cx + 160f, cy - 135f, 65f, 80f, 14f)
            }
            ColoringMotif.NEW_JERUSALEM_GATE, ColoringMotif.TREE_OF_LIFE, ColoringMotif.ST_CLARE_MONSTRANCE,
            ColoringMotif.LAST_SUPPER_CHALICE -> {
                // Cathedral arch / Monstrance / Chalice & Host
                canvas.drawArc(RectF(cx - 220f, cy - 235f, cx + 220f, cy + 165f), 180f, 180f, false, ink)
                canvas.drawLine(cx - 220f, cy - 35f, cx - 220f, cy + 245f, ink)
                canvas.drawLine(cx + 220f, cy - 35f, cx + 220f, cy + 245f, ink)
                canvas.drawLine(cx - 255f, cy + 245f, cx + 255f, cy + 245f, ink)
                canvas.drawCircle(cx, cy - 60f, 75f, ink)
                drawCross(cx, cy - 60f, 72f, 92f, 16f)
                // Chalice cup
                val cup = Path().apply {
                    moveTo(cx - 95f, cy + 35f)
                    lineTo(cx + 95f, cy + 35f)
                    cubicTo(cx + 85f, cy + 145f, cx - 85f, cy + 145f, cx - 95f, cy + 35f)
                    close()
                }
                canvas.drawPath(cup, ink)
                canvas.drawRect(RectF(cx - 18f, cy + 135f, cx + 18f, cy + 205f), ink)
                canvas.drawOval(RectF(cx - 95f, cy + 200f, cx + 95f, cy + 240f), ink)
            }
            else -> {
                // Classic Sacred Cross, Crown, Dove & Stars coloring template (Saints, Martyrs, Blessed & Venerables)
                drawCross(cx, cy + 20f, 220f, 320f, 52f)
                // Crown of glory above cross
                val crown = Path().apply {
                    moveTo(cx - 95f, cy - 175f)
                    lineTo(cx - 75f, cy - 235f)
                    lineTo(cx - 30f, cy - 195f)
                    lineTo(cx, cy - 250f)
                    lineTo(cx + 30f, cy - 195f)
                    lineTo(cx + 75f, cy - 235f)
                    lineTo(cx + 95f, cy - 175f)
                    close()
                }
                canvas.drawPath(crown, ink)
                drawFlower(cx - 240f, cy + 125f, 44f, 6)
                drawFlower(cx + 240f, cy + 125f, 44f, 6)
                drawStar(cx - 250f, cy - 120f, 42f, 18f)
                drawStar(cx + 250f, cy - 120f, 42f, 18f)
                canvas.drawCircle(cx, cy + 20f, 195f, thinInk)
            }
        }
    }
}
