package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.media.GameSfxType
import com.example.media.GameSoundEffectsEngine
import kotlin.math.cos
import kotlin.math.sin

/**
 * 12 Completely Distinct Cartoony Bible & Saint Story Scenes — ZERO repeated artwork!
 */
enum class CartoonyBibleSceneId {
    CREATION_SUN_EARTH,
    NOAHS_RAINBOW_ARK,
    MOSES_NILE_BASKET,
    DAVID_HARP_MEADOW,
    DANIEL_SMILING_LIONS,
    JONAH_HAPPY_WHALE,
    BETHLEHEM_NATIVITY_STAR,
    GALILEE_CALM_SEA,
    LOAVES_AND_FISHES,
    GOOD_SHEPHERD_LAMB,
    ST_FRANCIS_SONGBIRDS,
    GUADALUPE_ROSES
}

@Immutable
data class CartoonyBibleQuizItem(
    val id: String,
    val scene: CartoonyBibleSceneId,
    val questionEn: String,
    val questionEs: String,
    val optionsEn: List<String>,
    val optionsEs: List<String>,
    val correctIndex: Int,
    val funFactEn: String,
    val funFactEs: String
)

object CartoonyBibleQuizCatalog {
    val allQuestions: List<CartoonyBibleQuizItem> = listOf(
        CartoonyBibleQuizItem(
            id = "cq_creation",
            scene = CartoonyBibleSceneId.CREATION_SUN_EARTH,
            questionEn = "In Genesis 1, what did God say after creating the sun, oceans, forests, and living creatures?",
            questionEs = "En Génesis 1, ¿qué dijo Dios después de crear el sol, los océanos, los bosques y los animales?",
            optionsEn = listOf("It was very good!", "It needs more rain", "Wait until tomorrow"),
            optionsEs = listOf("¡Era muy bueno!", "Necesita más lluvia", "Espera hasta mañana"),
            correctIndex = 0,
            funFactEn = "Genesis 1:31 celebrates all of Creation as 'very good' — inspiring us to love and care for Earth!",
            funFactEs = "Génesis 1:31 celebra toda la Creación como 'muy buena', invitándonos a cuidar la Tierra."
        ),
        CartoonyBibleQuizItem(
            id = "cq_noah",
            scene = CartoonyBibleSceneId.NOAHS_RAINBOW_ARK,
            questionEn = "Which bright sign did God place in the sky as a promise of peace to Noah and every creature?",
            questionEs = "¿Qué señal brillante puso Dios en el cielo como promesa de paz a Noé y a todas las criaturas?",
            optionsEn = listOf("A golden comet", "A colorful rainbow", "A silver bell"),
            optionsEs = listOf("Un cometa dorado", "Un arcoíris de colores", "Una campana de plata"),
            correctIndex = 1,
            funFactEn = "God placed the rainbow in the clouds as His covenant with humanity and every living creature (Genesis 9:13).",
            funFactEs = "Dios puso el arcoíris en las nubes como Su alianza con toda la humanidad y cada criatura viva."
        ),
        CartoonyBibleQuizItem(
            id = "cq_moses",
            scene = CartoonyBibleSceneId.MOSES_NILE_BASKET,
            questionEn = "How did baby Moses's mother keep him safe among the reeds of the Nile River?",
            questionEs = "¿Cómo protegió la mamá del bebé Moisés a su hijo entre los juncos del río Nilo?",
            optionsEn = listOf("In a woven reed basket", "Inside a tall lighthouse", "Under an olive tree"),
            optionsEs = listOf("En una canasta de juncos", "Dentro de un faro", "Bajo un olivo"),
            correctIndex = 0,
            funFactEn = "Miriam watched faithfully from the riverbank as Pharaoh's daughter rescued baby Moses safely!",
            funFactEs = "Miriam vigiló con fe desde la orilla mientras la hija del faraón rescataba a Moisés."
        ),
        CartoonyBibleQuizItem(
            id = "cq_david",
            scene = CartoonyBibleSceneId.DAVID_HARP_MEADOW,
            questionEn = "Which gentle musical instrument did young shepherd David play to write joyful Psalms?",
            questionEs = "¿Qué dulce instrumento musical tocaba el joven pastor David para cantar Salmos alegres?",
            optionsEn = listOf("A giant drum", "A golden harp (lyre)", "A brass horn"),
            optionsEs = listOf("Un tambor gigante", "Un arpa dorada (lira)", "Una trompeta"),
            correctIndex = 1,
            funFactEn = "David's peaceful harp songs calmed hearts and became timeless Psalms of praise.",
            funFactEs = "Las canciones del arpa de David traían paz y se convirtieron en hermosos Salmos."
        ),
        CartoonyBibleQuizItem(
            id = "cq_daniel",
            scene = CartoonyBibleSceneId.DANIEL_SMILING_LIONS,
            questionEn = "When Daniel kept praying faithfully, who kept the lions gentle and friendly all night?",
            questionEs = "Cuando Daniel siguió orando con fe, ¿quién mantuvo mansos y amigables a los leones toda la noche?",
            optionsEn = listOf("God sent His Angel", "A magic flute", "A snowstorm"),
            optionsEs = listOf("Dios envió a Su Ángel", "Una flauta mágica", "Una tormenta de nieve"),
            correctIndex = 0,
            funFactEn = "Daniel 6:22 says God sent His angel to protect Daniel so not a single scratch harmed him!",
            funFactEs = "Daniel 6:22 cuenta que Dios envió a Su ángel para cuidar a Daniel sin que sufriera daño."
        ),
        CartoonyBibleQuizItem(
            id = "cq_jonah",
            scene = CartoonyBibleSceneId.JONAH_HAPPY_WHALE,
            questionEn = "How many days did Jonah pray inside the great sea creature before arriving safely on shore?",
            questionEs = "¿Cuántos días oró Jonás dentro del gran pez antes de llegar sano y salvo a la orilla?",
            optionsEn = listOf("Three days and three nights", "Ten weeks", "One hour"),
            optionsEs = listOf("Tres días y tres noches", "Diez semanas", "Una hora"),
            correctIndex = 0,
            funFactEn = "Jonah learned that God's mercy reaches every city and every person who turns back to love.",
            funFactEs = "Jonás aprendió que la misericordia de Dios alcanza a toda ciudad que vuelve al amor."
        ),
        CartoonyBibleQuizItem(
            id = "cq_nativity",
            scene = CartoonyBibleSceneId.BETHLEHEM_NATIVITY_STAR,
            questionEn = "What guided the Wise Men across the starry sky to find Baby Jesus in Bethlehem?",
            questionEs = "¿Qué guió a los Reyes Magos a través del cielo estrellado para encontrar al Niño Jesús en Belén?",
            optionsEn = listOf("A bright shining star", "A floating lantern", "A snowbird"),
            optionsEs = listOf("Una estrella brillante", "Una linterna", "Un ave de nieve"),
            correctIndex = 0,
            funFactEn = "Angels sang 'Glory to God in the highest, and on earth peace!' on that joyful night.",
            funFactEs = "Los ángeles cantaron '¡Gloria a Dios en las alturas y paz en la tierra!' aquella noche santa."
        ),
        CartoonyBibleQuizItem(
            id = "cq_galilee",
            scene = CartoonyBibleSceneId.GALILEE_CALM_SEA,
            questionEn = "What words did Jesus speak to calm the roaring wind and waves on the Sea of Galilee?",
            questionEs = "¿Qué palabras dijo Jesús para calmar el viento y las olas en el Mar de Galilea?",
            optionsEn = listOf("Peace! Be still!", "Row faster!", "Drop anchor!"),
            optionsEs = listOf("¡Paz! ¡Cálmate!", "¡Remen más rápido!", "¡Echen el ancla!"),
            correctIndex = 0,
            funFactEn = "Immediately the sea turned glassy calm, reminding us that Jesus is always with us in every storm.",
            funFactEs = "Al instante el mar quedó en calma, recordándonos que Jesús siempre está con nosotros."
        ),
        CartoonyBibleQuizItem(
            id = "cq_loaves",
            scene = CartoonyBibleSceneId.LOAVES_AND_FISHES,
            questionEn = "What small lunch did a generous boy share that Jesus multiplied to feed over 5,000 people?",
            questionEs = "¿Qué pequeña comida compartió un niño generoso que Jesús multiplicó para más de 5,000 personas?",
            optionsEn = listOf("Five loaves and two fish", "Three apples and honey", "One jar of olives"),
            optionsEs = listOf("Cinco panes y dos peces", "Tres manzanas y miel", "Un frasco de aceitunas"),
            correctIndex = 0,
            funFactEn = "Even a small act of kindness shared with love can bless thousands!",
            funFactEs = "¡Incluso un pequeño gesto compartido con amor puede bendecir a miles!"
        ),
        CartoonyBibleQuizItem(
            id = "cq_shepherd",
            scene = CartoonyBibleSceneId.GOOD_SHEPHERD_LAMB,
            questionEn = "In Jesus's parable of the Good Shepherd, what does the shepherd do when one little lamb wanders off?",
            questionEs = "En la parábola del Buen Pastor, ¿qué hace el pastor cuando una ovejita se pierde?",
            optionsEn = listOf("Searches lovingly until he finds it", "Forgets about it", "Waits until next year"),
            optionsEs = listOf("La busca con amor hasta encontrarla", "Se olvida de ella", "Espera al otro año"),
            correctIndex = 0,
            funFactEn = "Every single person is deeply treasured and never forgotten by the Good Shepherd.",
            funFactEs = "Cada persona es profundamente amada y nunca olvidada por el Buen Pastor."
        ),
        CartoonyBibleQuizItem(
            id = "cq_francis",
            scene = CartoonyBibleSceneId.ST_FRANCIS_SONGBIRDS,
            questionEn = "What affectionate name did St. Francis of Assisi call the sun, moon, birds, and creatures of Earth?",
            questionEs = "¿Qué nombre cariñoso usaba San Francisco de Asís para el sol, la luna, las aves y las criaturas?",
            optionsEn = listOf("Brother Sun & Sister Moon", "Distant strangers", "Quiet stones"),
            optionsEs = listOf("Hermano Sol y Hermana Luna", "Extraños lejanos", "Piedras silenciosas"),
            correctIndex = 0,
            funFactEn = "St. Francis's Canticle of the Creatures reminds us that Earth is our shared family home.",
            funFactEs = "El Cántico de las Criaturas de San Francisco nos enseña a amar toda la creación."
        ),
        CartoonyBibleQuizItem(
            id = "cq_guadalupe",
            scene = CartoonyBibleSceneId.GUADALUPE_ROSES,
            questionEn = "Which miraculous winter flowers bloomed on Tepeyac Hill for St. Juan Diego to carry in his tilma?",
            questionEs = "¿Qué flores milagrosas de invierno florecieron en el Cerro del Tepeyac para San Juan Diego?",
            optionsEn = listOf("Castilian roses", "Blue snowflakes", "Golden wheat"),
            optionsEs = listOf("Rosas de Castilla", "Copos azules", "Trigo dorado"),
            correctIndex = 0,
            funFactEn = "Our Lady of Guadalupe spoke tenderly to Juan Diego: 'Am I not here, who am your Mother?'",
            funFactEs = "Nuestra Señora de Guadalupe dijo con ternura: '¿No estoy yo aquí, que soy tu Madre?'"
        )
    )
}

/**
 * Draws a vibrant, original, colorful cartoony storybook illustration for any of the 12 distinct
 * Bible & Saint scenes — ensuring ZERO repeated art across every quiz card and puzzle board!
 */
fun DrawScope.drawCartoonyBibleScene(scene: CartoonyBibleSceneId) {
    val w = size.width
    val h = size.height
    val ink = Color(0xFF1E1B2E)

    when (scene) {
        CartoonyBibleSceneId.CREATION_SUN_EARTH -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF36A9E1), Color(0xFFA2E8FF), Color(0xFF66D17B))))
            // Smiling Sun
            drawCircle(Color(0xFFFFE047), radius = h * 0.16f, center = Offset(w * 0.22f, h * 0.26f))
            drawCircle(ink, radius = h * 0.16f, center = Offset(w * 0.22f, h * 0.26f), style = Stroke(3f))
            // Earth Globe floating joyfully in bright meadow sky
            val cx = w * 0.62f; val cy = h * 0.54f; val r = h * 0.32f
            drawCircle(Color(0xFF288BE2), radius = r, center = Offset(cx, cy))
            drawOval(Color(0xFF4CD964), topLeft = Offset(cx - r * 0.62f, cy - r * 0.45f), size = Size(r * 0.72f, r * 0.62f))
            drawOval(Color(0xFF4CD964), topLeft = Offset(cx + r * 0.10f, cy - r * 0.10f), size = Size(r * 0.64f, r * 0.55f))
            drawCircle(ink, radius = r, center = Offset(cx, cy), style = Stroke(3.5f))
            // Cute eyes & smile on Earth
            drawCircle(ink, radius = 4f, center = Offset(cx - 14f, cy - 6f))
            drawCircle(ink, radius = 4f, center = Offset(cx + 14f, cy - 6f))
            drawArc(ink, 20f, 140f, false, Offset(cx - 12f, cy + 2f), Size(24f, 14f), style = Stroke(3f))
        }

        CartoonyBibleSceneId.NOAHS_RAINBOW_ARK -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF68C7F8), Color(0xFFD8F4FF))))
            // Vivid 5-band Rainbow
            val rbColors = listOf(Color(0xFFFF4D6D), Color(0xFFFF9E3B), Color(0xFFFFE44D), Color(0xFF4CD964), Color(0xFF3A9BFF))
            rbColors.forEachIndexed { idx, col ->
                val pad = 18f + idx * 10f
                drawArc(
                    color = col,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(w * 0.10f + pad, h * 0.10f + pad),
                    size = Size(w * 0.80f - pad * 2, h * 0.90f - pad * 2),
                    style = Stroke(width = 10f)
                )
            }
            // Cartoon Ocean Waves
            drawRect(Color(0xFF2288D8), topLeft = Offset(0f, h * 0.68f), size = Size(w, h * 0.32f))
            // Wooden Ark with Cabin
            drawRoundRect(Color(0xFF9C5E31), Offset(w * 0.25f, h * 0.56f), Size(w * 0.50f, h * 0.22f), CornerRadius(18f, 18f))
            drawRoundRect(ink, Offset(w * 0.25f, h * 0.56f), Size(w * 0.50f, h * 0.22f), CornerRadius(18f, 18f), style = Stroke(3.2f))
            drawRoundRect(Color(0xFFD69A58), Offset(w * 0.36f, h * 0.42f), Size(w * 0.28f, h * 0.16f), CornerRadius(8f, 8f))
            drawRoundRect(ink, Offset(w * 0.36f, h * 0.42f), Size(w * 0.28f, h * 0.16f), CornerRadius(8f, 8f), style = Stroke(3f))
            // White Dove carrying green olive leaf
            drawCircle(Color.White, radius = 11f, center = Offset(w * 0.78f, h * 0.28f))
            drawCircle(Color(0xFF3EC75E), radius = 5f, center = Offset(w * 0.84f, h * 0.30f))
        }

        CartoonyBibleSceneId.MOSES_NILE_BASKET -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFFFD485), Color(0xFFFFF2C2), Color(0xFF4DB8E8))))
            drawRect(Color(0xFF2E9ED6), topLeft = Offset(0f, h * 0.56f), size = Size(w, h * 0.44f))
            // Green river reeds
            for (r in 0 until 6) {
                val rx = w * (0.08f + r * 0.16f)
                drawLine(Color(0xFF2F8E47), Offset(rx, h), Offset(rx + (if (r % 2 == 0) 8f else -8f), h * 0.46f), strokeWidth = 7f)
            }
            // Cozy woven reed basket floating on Nile
            drawOval(Color(0xFFD99A4E), Offset(w * 0.32f, h * 0.54f), Size(w * 0.36f, h * 0.24f))
            drawOval(ink, Offset(w * 0.32f, h * 0.54f), Size(w * 0.36f, h * 0.24f), style = Stroke(3.2f))
            drawCircle(Color(0xFFF3C59B), radius = 16f, center = Offset(w * 0.50f, h * 0.58f))
            drawCircle(ink, radius = 2.6f, center = Offset(w * 0.46f, h * 0.56f))
            drawCircle(ink, radius = 2.6f, center = Offset(w * 0.54f, h * 0.56f))
        }

        CartoonyBibleSceneId.DAVID_HARP_MEADOW -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF74C9F5), Color(0xFFD6F7D0))))
            drawOval(Color(0xFF56C262), Offset(-40f, h * 0.58f), Size(w + 80f, h * 0.65f))
            // Giant Sparkling Golden Harp
            val hx = w * 0.50f; val hy = h * 0.52f
            drawOval(Color(0xFFFFD447), Offset(hx - 40f, hy - 54f), Size(80f, 102f), style = Stroke(11f))
            drawOval(ink, Offset(hx - 40f, hy - 54f), Size(80f, 102f), style = Stroke(2.5f))
            for (s in -2..2) {
                drawLine(Color(0xFFFFF6C7), Offset(hx + s * 11f, hy - 42f), Offset(hx + s * 11f, hy + 38f), strokeWidth = 2.8f)
            }
            // Floating musical notes
            drawCircle(Color(0xFF6B3FE4), radius = 7f, center = Offset(w * 0.24f, h * 0.34f))
            drawCircle(Color(0xFFE84C88), radius = 7f, center = Offset(w * 0.78f, h * 0.30f))
        }

        CartoonyBibleSceneId.DANIEL_SMILING_LIONS -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF3E3578), Color(0xFF7A5FA8), Color(0xFFE8B474))))
            // Radiant Angel Halo Glow in Center
            drawCircle(Color(0x88FFF0A6), radius = h * 0.28f, center = Offset(w * 0.50f, h * 0.32f))
            // Two Cute Smiling Cartoon Lions!
            listOf(w * 0.32f, w * 0.68f).forEach { lx ->
                val ly = h * 0.64f
                drawCircle(Color(0xFFD6782C), radius = 34f, center = Offset(lx, ly))
                drawCircle(Color(0xFFFFCA61), radius = 24f, center = Offset(lx, ly))
                drawCircle(ink, radius = 24f, center = Offset(lx, ly), style = Stroke(2.8f))
                drawCircle(ink, radius = 3.2f, center = Offset(lx - 8f, ly - 5f))
                drawCircle(ink, radius = 3.2f, center = Offset(lx + 8f, ly - 5f))
                drawArc(ink, 20f, 140f, false, Offset(lx - 9f, ly + 1f), Size(18f, 12f), style = Stroke(2.8f))
            }
        }

        CartoonyBibleSceneId.JONAH_HAPPY_WHALE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF66D1FF), Color(0xFF1F7DC2))))
            drawRect(Color(0xFF1B64A6), topLeft = Offset(0f, h * 0.62f), size = Size(w, h * 0.38f))
            // Cute Big Smiling Blue Whale + Water Spout!
            drawOval(Color(0xFF3B9BF0), Offset(w * 0.22f, h * 0.38f), Size(w * 0.56f, h * 0.38f))
            drawOval(ink, Offset(w * 0.22f, h * 0.38f), Size(w * 0.56f, h * 0.38f), style = Stroke(3.5f))
            drawCircle(Color.White, radius = 7f, center = Offset(w * 0.36f, h * 0.52f))
            drawCircle(ink, radius = 3.5f, center = Offset(w * 0.36f, h * 0.52f))
            drawArc(ink, 15f, 145f, false, Offset(w * 0.28f, h * 0.56f), Size(42f, 22f), style = Stroke(3.2f))
            // Water fountain spout
            drawLine(Color(0xFFE0F9FF), Offset(w * 0.48f, h * 0.38f), Offset(w * 0.42f, h * 0.18f), strokeWidth = 5f)
            drawLine(Color(0xFFE0F9FF), Offset(w * 0.48f, h * 0.38f), Offset(w * 0.54f, h * 0.18f), strokeWidth = 5f)
        }

        CartoonyBibleSceneId.BETHLEHEM_NATIVITY_STAR -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF101D47), Color(0xFF28428A), Color(0xFF495FA3))))
            // Giant Bright Star of Bethlehem with 4 golden beams
            val sx = w * 0.50f; val sy = h * 0.28f
            drawCircle(Color(0x66FFE885), radius = 48f, center = Offset(sx, sy))
            drawLine(Color(0xFFFFE57F), Offset(sx - 38f, sy), Offset(sx + 38f, sy), strokeWidth = 6f)
            drawLine(Color(0xFFFFE57F), Offset(sx, sy - 38f), Offset(sx, sy + 52f), strokeWidth = 6f)
            drawCircle(Color(0xFFFFF8D1), radius = 14f, center = Offset(sx, sy))
            // Cozy Wooden Manger Roof
            val roof = Path().apply {
                moveTo(w * 0.25f, h * 0.72f)
                lineTo(w * 0.50f, h * 0.50f)
                lineTo(w * 0.75f, h * 0.72f)
                close()
            }
            drawPath(roof, Color(0xFFA86A34))
            drawPath(roof, ink, style = Stroke(3f))
            drawRoundRect(Color(0xFFFFD863), Offset(w * 0.41f, h * 0.74f), Size(w * 0.18f, h * 0.14f), CornerRadius(8f, 8f))
        }

        CartoonyBibleSceneId.GALILEE_CALM_SEA -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF5FB8F5), Color(0xFFFFE3A3), Color(0xFF2882C8))))
            // Peaceful Golden Sunbeam over calm turquoise Galilee
            drawCircle(Color(0xFFFFEB8A), radius = 32f, center = Offset(w * 0.50f, h * 0.32f))
            drawRect(Color(0xFF2485C2), Offset(0f, h * 0.56f), Size(w, h * 0.44f))
            // Wooden Fishing Boat with crisp white sail
            drawArc(Color(0xFF9E5A2B), 0f, 180f, true, Offset(w * 0.28f, h * 0.52f), Size(w * 0.44f, h * 0.30f))
            drawArc(ink, 0f, 180f, true, Offset(w * 0.28f, h * 0.52f), Size(w * 0.44f, h * 0.30f), style = Stroke(3f))
            val sail = Path().apply {
                moveTo(w * 0.50f, h * 0.24f)
                lineTo(w * 0.68f, h * 0.62f)
                lineTo(w * 0.50f, h * 0.62f)
                close()
            }
            drawPath(sail, Color(0xFFFFFAF0))
            drawPath(sail, ink, style = Stroke(2.8f))
        }

        CartoonyBibleSceneId.LOAVES_AND_FISHES -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFFFE59D), Color(0xFF9FE098))))
            // Picnic Basket overflowing with 5 Golden Loaves & 2 Smiling Blue Fish
            drawOval(Color(0xFFC47A37), Offset(w * 0.24f, h * 0.50f), Size(w * 0.52f, h * 0.36f))
            drawOval(ink, Offset(w * 0.24f, h * 0.50f), Size(w * 0.52f, h * 0.36f), style = Stroke(3.2f))
            for (l in 0 until 5) {
                drawOval(Color(0xFFF5B756), Offset(w * (0.28f + l * 0.085f), h * 0.38f + (l % 2) * 8f), Size(28f, 19f))
                drawOval(ink, Offset(w * (0.28f + l * 0.085f), h * 0.38f + (l % 2) * 8f), Size(28f, 19f), style = Stroke(2.2f))
            }
            drawOval(Color(0xFF42A5F5), Offset(w * 0.33f, h * 0.24f), Size(38f, 18f))
            drawOval(Color(0xFF26C6DA), Offset(w * 0.54f, h * 0.26f), Size(38f, 18f))
        }

        CartoonyBibleSceneId.GOOD_SHEPHERD_LAMB -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF7FD4FF), Color(0xFFC6F4B8))))
            drawOval(Color(0xFF5DC467), Offset(-30f, h * 0.56f), Size(w + 60f, h * 0.62f))
            // Fluffy White Cartoon Lamb with Shepherd Staff!
            val lx = w * 0.52f; val ly = h * 0.58f
            drawCircle(Color.White, radius = 26f, center = Offset(lx - 14f, ly))
            drawCircle(Color.White, radius = 28f, center = Offset(lx + 12f, ly - 4f))
            drawCircle(Color.White, radius = 22f, center = Offset(lx + 26f, ly + 4f))
            drawCircle(Color(0xFF3E363B), radius = 16f, center = Offset(lx - 30f, ly - 6f))
            drawCircle(Color.White, radius = 4f, center = Offset(lx - 34f, ly - 9f))
            drawCircle(ink, radius = 2f, center = Offset(lx - 34f, ly - 9f))
            // Golden Shepherd Crook
            drawLine(Color(0xFF9C5E2D), Offset(w * 0.78f, h * 0.84f), Offset(w * 0.78f, h * 0.30f), strokeWidth = 6f)
            drawArc(Color(0xFF9C5E2D), 180f, 180f, false, Offset(w * 0.78f - 18f, h * 0.22f), Size(18f, 22f), style = Stroke(6f))
        }

        CartoonyBibleSceneId.ST_FRANCIS_SONGBIRDS -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF81D4FA), Color(0xFFFFF59D), Color(0xFF7CB342))))
            // Radiant Brother Sun + 3 Colorful Singing Woodland Birds
            drawCircle(Color(0xFFFFCA28), radius = 26f, center = Offset(w * 0.18f, h * 0.24f))
            val birdColors = listOf(Color(0xFF29B6F6), Color(0xFFFF7043), Color(0xFFFFCA28))
            birdColors.forEachIndexed { i, col ->
                val bx = w * (0.34f + i * 0.22f)
                val by = h * (0.48f - (i % 2) * 0.12f)
                drawCircle(col, radius = 18f, center = Offset(bx, by))
                drawCircle(ink, radius = 18f, center = Offset(bx, by), style = Stroke(2.6f))
                drawCircle(Color.White, radius = 4f, center = Offset(bx + 6f, by - 4f))
                drawCircle(ink, radius = 2f, center = Offset(bx + 7f, by - 4f))
                drawCircle(Color(0xFFFFB300), radius = 5f, center = Offset(bx + 20f, by))
            }
        }

        CartoonyBibleSceneId.GUADALUPE_ROSES -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF3E4B94), Color(0xFFD67A9E), Color(0xFFFFD699))))
            // Golden Sunburst & 5 Blooming Pink/Red Castilian Roses on Tepeyac Hill
            drawCircle(Color(0x55FFE885), radius = h * 0.36f, center = Offset(w * 0.50f, h * 0.44f))
            val roseSpots = listOf(
                Offset(0.32f, 0.52f), Offset(0.50f, 0.40f), Offset(0.68f, 0.52f),
                Offset(0.41f, 0.66f), Offset(0.59f, 0.66f)
            )
            roseSpots.forEachIndexed { idx, p ->
                val rx = w * p.x; val ry = h * p.y
                drawCircle(Color(0xFF34A853), radius = 22f, center = Offset(rx, ry + 8f))
                drawCircle(if (idx % 2 == 0) Color(0xFFE91E63) else Color(0xFFFF5C8D), radius = 19f, center = Offset(rx, ry))
                drawCircle(ink, radius = 19f, center = Offset(rx, ry), style = Stroke(2.5f))
                drawCircle(Color(0xFFFFB6C9), radius = 8f, center = Offset(rx, ry))
            }
        }
    }
}

/**
 * Colorful Cartoony Bible Story Puzzle Suite:
 * 3 distinct, vibrant, kid-friendly Bible puzzle games (Sliding Story Mosaic, Miracle Memory Match,
 * and Parable Light-Path Builder) with unique cartoony Canvas artwork!
 */
@Composable
fun CartoonyBiblePuzzleSuiteScreen(
    isEs: Boolean,
    onStageClearedPoints: (gameId: String, pointsEarned: Int, runTotalScore: Int, stageNumber: Int) -> Unit,
    onWinVirtue: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    var modeIndex by remember { mutableIntStateOf(0) } // 0 = Story Tile Swap, 1 = Miracle Memory Match, 2 = Light-Path Builder
    var totalScore by remember { mutableIntStateOf(0) }
    var solvedCount by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header Bar
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.5.dp, GameGenreTag.CARTOONY_PUZZLE.accentColor.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("cartoony_puzzle_close_button")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = if (isEs) "Volver" else "Back")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) "Rompecabezas Bíblicos de Caricatura" else "Cartoony Bible Story Puzzles",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = GameGenreTag.CARTOONY_PUZZLE.accentColor
                    )
                    Text(
                        text = if (isEs) "Puntos: $totalScore • Resueltos: $solvedCount" else "Score: $totalScore pts • Solved: $solvedCount",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(shape = RoundedCornerShape(50), color = Color(0xFFFFE57F)) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = Color(0xFF5D3A00), modifier = Modifier.size(16.dp))
                        Text("$totalScore", fontWeight = FontWeight.Bold, color = Color(0xFF5D3A00), style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }

        // Mode Selector Chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val modes = listOf(
                if (isEs) "Mosaico" else "Story Mosaic",
                if (isEs) "Memoria" else "Miracle Match",
                if (isEs) "Camino de Luz" else "Light Path"
            )
            modes.forEachIndexed { idx, label ->
                FilterChip(
                    selected = modeIndex == idx,
                    onClick = { modeIndex = idx },
                    label = { Text(label) },
                    modifier = Modifier.testTag("puzzle_mode_chip_$idx")
                )
            }
        }

        when (modeIndex) {
            0 -> StoryMosaicSwapPuzzle(
                isEs = isEs,
                onSolved = { stageNum ->
                    solvedCount++
                    totalScore += 450
                    GameSoundEffectsEngine.play(GameSfxType.VICTORY_FANFARE)
                    onStageClearedPoints("cartoony_bible_puzzles", 450, totalScore, stageNum)
                    onWinVirtue(if (isEs) "Paciencia y Sabiduría Bíblica" else "Patience & Biblical Wisdom")
                }
            )
            1 -> MiracleMemoryMatchPuzzle(
                isEs = isEs,
                onSolved = {
                    solvedCount++
                    totalScore += 500
                    GameSoundEffectsEngine.play(GameSfxType.VICTORY_FANFARE)
                    onStageClearedPoints("cartoony_bible_puzzles", 500, totalScore, solvedCount)
                    onWinVirtue(if (isEs) "Memoria de Milagros" else "Memory of Miracles")
                }
            )
            else -> ParableLightPathPuzzle(
                isEs = isEs,
                onSolved = { levelNum ->
                    solvedCount++
                    totalScore += 400
                    GameSoundEffectsEngine.play(GameSfxType.VICTORY_FANFARE)
                    onStageClearedPoints("cartoony_bible_puzzles", 400, totalScore, levelNum)
                    onWinVirtue(if (isEs) "Constructor de Paz" else "Builder of Peace")
                }
            )
        }
    }
}

@Composable
private fun StoryMosaicSwapPuzzle(
    isEs: Boolean,
    onSolved: (Int) -> Unit
) {
    val puzzleScenes = remember {
        listOf(
            CartoonyBibleSceneId.NOAHS_RAINBOW_ARK to ("Noah's Rainbow Ark" to "El Arca de Noé"),
            CartoonyBibleSceneId.BETHLEHEM_NATIVITY_STAR to ("Bethlehem Star" to "Estrella de Belén"),
            CartoonyBibleSceneId.JONAH_HAPPY_WHALE to ("Jonah & the Whale" to "Jonás y la Ballena"),
            CartoonyBibleSceneId.GUADALUPE_ROSES to ("Tepeyac Roses" to "Rosas del Tepeyac")
        )
    }
    var sceneIdx by remember { mutableIntStateOf(0) }
    val (scene, titles) = puzzleScenes[sceneIdx]

    var tiles by remember(sceneIdx) { mutableStateOf(listOf(3, 1, 2, 0, 5, 4, 6, 8, 7)) }
    var selectedTile by remember(sceneIdx) { mutableStateOf<Int?>(null) }
    var won by remember(sceneIdx) { mutableStateOf(false) }

    Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isEs) "${titles.second} (${sceneIdx + 1}/${puzzleScenes.size})" else "${titles.first} (${sceneIdx + 1}/${puzzleScenes.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                FilledTonalButton(
                    onClick = {
                        tiles = listOf(4, 2, 0, 7, 1, 5, 8, 3, 6)
                        selectedTile = null
                        won = false
                    }
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isEs) "Mezclar" else "Shuffle")
                }
            }

            Text(
                text = if (isEs) "Toca dos cuadros para intercambiarlos hasta ordenarlos del 1 al 9 y revelar la historia." else "Tap any two story tiles to swap them into order (1 to 9) and complete the Bible picture!",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Reference Cartoony Preview Banner
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                drawCartoonyBibleScene(scene)
            }

            // 3x3 Swappable Colorful Tile Grid
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                for (row in 0 until 3) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        for (col in 0 until 3) {
                            val idx = row * 3 + col
                            val pieceNum = tiles[idx]
                            val isCorrect = pieceNum == idx
                            val isSelected = selectedTile == idx
                            val tileColors = listOf(
                                Color(0xFFFF7043), Color(0xFFFFCA28), Color(0xFF66BB6A),
                                Color(0xFF26C6DA), Color(0xFF42A5F5), Color(0xFF7E57C2),
                                Color(0xFFEC407A), Color(0xFFFFA726), Color(0xFF26A69A)
                            )
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (isCorrect) tileColors[pieceNum] else tileColors[pieceNum].copy(alpha = 0.72f),
                                border = BorderStroke(
                                    width = if (isSelected) 3.5.dp else if (isCorrect) 2.dp else 1.dp,
                                    color = if (isSelected) Color(0xFFFFF176) else if (isCorrect) Color.White else Color(0x44000000)
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1.25f)
                                    .clickable {
                                        if (won) return@clickable
                                        val first = selectedTile
                                        if (first == null) {
                                            selectedTile = idx
                                            GameSoundEffectsEngine.play(GameSfxType.COLLECT_ROSE)
                                        } else if (first == idx) {
                                            selectedTile = null
                                        } else {
                                            val next = tiles.toMutableList()
                                            val tmp = next[first]
                                            next[first] = next[idx]
                                            next[idx] = tmp
                                            tiles = next
                                            selectedTile = null
                                            GameSoundEffectsEngine.play(GameSfxType.BLESSING_CHIME)
                                            if (next.indices.all { next[it] == it }) {
                                                won = true
                                                onSolved(sceneIdx + 1)
                                            }
                                        }
                                    }
                                    .testTag("mosaic_tile_$idx")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = "${pieceNum + 1}",
                                            style = MaterialTheme.typography.headlineSmall,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color.White
                                        )
                                        if (isCorrect) {
                                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (won) {
                Button(
                    onClick = { sceneIdx = (sceneIdx + 1) % puzzleScenes.size },
                    modifier = Modifier.fillMaxWidth().testTag("mosaic_next_story_button")
                ) {
                    Text(if (isEs) "¡Genial! Siguiente Historia" else "Awesome! Next Story Picture")
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun MiracleMemoryMatchPuzzle(
    isEs: Boolean,
    onSolved: () -> Unit
) {
    val pairScenes = remember {
        listOf(
            CartoonyBibleSceneId.CREATION_SUN_EARTH,
            CartoonyBibleSceneId.DAVID_HARP_MEADOW,
            CartoonyBibleSceneId.DANIEL_SMILING_LIONS,
            CartoonyBibleSceneId.GALILEE_CALM_SEA,
            CartoonyBibleSceneId.LOAVES_AND_FISHES,
            CartoonyBibleSceneId.ST_FRANCIS_SONGBIRDS
        )
    }
    var roundKey by remember { mutableIntStateOf(0) }
    val deck = remember(roundKey) { (pairScenes + pairScenes).shuffled() }
    var flipped by remember(roundKey) { mutableStateOf<List<Int>>(emptyList()) }
    var matched by remember(roundKey) { mutableStateOf<Set<Int>>(emptySet()) }
    var solved by remember(roundKey) { mutableStateOf(false) }

    Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isEs) "Parejas de Milagros (${matched.size / 2}/${pairScenes.size})" else "Miracle Art Match (${matched.size / 2}/${pairScenes.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                FilledTonalButton(onClick = { roundKey++ }) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isEs) "Nuevo" else "New Deck")
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                for (row in 0 until 3) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (col in 0 until 4) {
                            val idx = row * 4 + col
                            val revealed = idx in matched || idx in flipped
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (revealed) Color(0xFFFFF8E1) else Color(0xFF28559A),
                                border = BorderStroke(2.dp, if (idx in matched) Color(0xFF4CAF50) else Color(0xFFFFD54F)),
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f)
                                    .clickable {
                                        if (solved || idx in matched || idx in flipped) return@clickable
                                        val nextFlip = if (flipped.size == 2) listOf(idx) else flipped + idx
                                        if (nextFlip.size == 2 && deck[nextFlip[0]] == deck[nextFlip[1]]) {
                                            val nextMatched = matched + nextFlip[0] + nextFlip[1]
                                            matched = nextMatched
                                            flipped = emptyList()
                                            GameSoundEffectsEngine.play(GameSfxType.COLLECT_ROSE)
                                            if (nextMatched.size == deck.size) {
                                                solved = true
                                                onSolved()
                                            }
                                        } else {
                                            flipped = nextFlip
                                            GameSoundEffectsEngine.play(GameSfxType.JUMP)
                                        }
                                    }
                                    .testTag("memory_card_$idx")
                            ) {
                                if (revealed) {
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        drawCartoonyBibleScene(deck[idx])
                                    }
                                } else {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.Rounded.Star, contentDescription = null, tint = Color(0xFFFFE066), modifier = Modifier.size(28.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ParableLightPathPuzzle(
    isEs: Boolean,
    onSolved: (Int) -> Unit
) {
    var level by remember { mutableIntStateOf(1) }
    // 6-tile sunlit path from Sun Spring (0) to Chapel Garden (5); tap tiles to align all arrows to 0 degrees!
    var rotations by remember(level) { mutableStateOf(listOf(90, 180, 90, 270, 90, 180).mapIndexed { i, r -> (r + level * 90 * (i + 1)) % 360 }) }
    var solved by remember(level) { mutableStateOf(false) }

    Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = if (isEs) "Camino de Luz • Nivel $level" else "Sunlit Parable Path • Level $level",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (isEs) "Toca cada piedra del jardín para girar el rayo dorado hasta que todas brillen en verde conectando la fuente con la capilla." else "Tap each garden stone to rotate the golden light beam until all 6 stones align straight and glow emerald!",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                rotations.forEachIndexed { idx, deg ->
                    val aligned = deg % 180 == 0
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (aligned) Color(0xFF2E7D32) else Color(0xFF3949AB),
                        border = BorderStroke(2.dp, if (aligned) Color(0xFFFFE57F) else Color(0x66FFFFFF)),
                        modifier = Modifier
                            .weight(1f)
                            .height(64.dp)
                            .clickable {
                                if (solved) return@clickable
                                val updated = rotations.toMutableList()
                                updated[idx] = (updated[idx] + 90) % 360
                                rotations = updated
                                GameSoundEffectsEngine.play(GameSfxType.COLLECT_ROSE)
                                if (updated.all { it % 180 == 0 }) {
                                    solved = true
                                    onSolved(level)
                                }
                            }
                            .testTag("light_path_stone_$idx")
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val cx = size.width / 2f
                            val cy = size.height / 2f
                            val rad = Math.toRadians(deg.toDouble())
                            val dx = (cos(rad) * size.width * 0.40f).toFloat()
                            val dy = (sin(rad) * size.height * 0.40f).toFloat()
                            drawLine(
                                color = Color(0xFFFFE57F),
                                start = Offset(cx - dx, cy - dy),
                                end = Offset(cx + dx, cy + dy),
                                strokeWidth = 10f
                            )
                        }
                    }
                }
            }

            if (solved) {
                Button(
                    onClick = { level += 1 },
                    modifier = Modifier.fillMaxWidth().testTag("light_path_next_button")
                ) {
                    Text(if (isEs) "¡Camino Conectado! Nivel ${level + 1}" else "Path Connected! Play Level ${level + 1}")
                }
            }
        }
    }
}

/**
 * Colorful Cartoony Bible Story Quiz Adventure:
 * 12 illustrated trivia stages with a unique custom-drawn cartoony Canvas Bible scene per question!
 */
@Composable
fun CartoonyBibleQuizAdventureScreen(
    isEs: Boolean,
    onStageClearedPoints: (gameId: String, pointsEarned: Int, runTotalScore: Int, stageNumber: Int) -> Unit,
    onWinVirtue: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val questions = CartoonyBibleQuizCatalog.allQuestions
    var qIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember(qIndex) { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    val item = questions[qIndex]
    val options = if (isEs) item.optionsEs else item.optionsEn

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.5.dp, GameGenreTag.CARTOONY_QUIZ.accentColor.copy(alpha = 0.65f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("cartoony_quiz_close_button")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = if (isEs) "Volver" else "Back")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) "Aventura Quiz Bíblico Ilustrado" else "Cartoony Bible Story Quiz",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEs) "Historia ${qIndex + 1}/${questions.size} • Racha x$streak • $score pts" else "Story ${qIndex + 1}/${questions.size} • Streak x$streak • $score pts",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(Icons.Rounded.Quiz, contentDescription = null, tint = GameGenreTag.CARTOONY_QUIZ.accentColor, modifier = Modifier.padding(end = 8.dp))
            }
        }

        LinearProgressIndicator(
            progress = { (qIndex + 1f) / questions.size.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50))
        )

        if (finished) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = Color(0xFFF9A825), modifier = Modifier.size(56.dp))
                    Text(
                        text = if (isEs) "¡Campeón de Historias Bíblicas!" else "Bible Story Quiz Champion!",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = if (isEs) "Puntaje Total: $score puntos" else "Total Score: $score points",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(onClick = {
                            qIndex = 0; score = 0; streak = 0; finished = false
                        }) {
                            Text(if (isEs) "Jugar Otra Vez" else "Play Again")
                        }
                        OutlinedButton(onClick = onClose) {
                            Text(if (isEs) "Arcade" else "Arcade")
                        }
                    }
                }
            }
        } else {
            // Unique Custom-Drawn Cartoony Story Canvas (Never Repeats!)
            Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(175.dp)
                            .clip(RoundedCornerShape(18.dp))
                    ) {
                        drawCartoonyBibleScene(item.scene)
                    }

                    Text(
                        text = if (isEs) item.questionEs else item.questionEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    options.forEachIndexed { idx, opt ->
                        val answered = selectedAnswer != null
                        val isCorrect = idx == item.correctIndex
                        val isPicked = selectedAnswer == idx
                        val bg = when {
                            !answered -> MaterialTheme.colorScheme.secondaryContainer
                            isCorrect -> Color(0xFF2E7D32)
                            isPicked -> Color(0xFFC62828)
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        val fg = if (answered && (isCorrect || isPicked)) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = bg,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !answered) {
                                    selectedAnswer = idx
                                    if (isCorrect) {
                                        streak += 1
                                        val pts = 200 + streak * 50
                                        score += pts
                                        GameSoundEffectsEngine.play(GameSfxType.BLESSING_CHIME)
                                        onStageClearedPoints("cartoony_bible_quiz", pts, score, qIndex + 1)
                                    } else {
                                        streak = 0
                                        GameSoundEffectsEngine.play(GameSfxType.GENTLE_BUMP)
                                    }
                                }
                                .testTag("cartoony_quiz_opt_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = opt, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold, color = fg)
                                if (answered && isCorrect) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = Color.White)
                                }
                            }
                        }
                    }

                    if (selectedAnswer != null) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(
                                    text = if (isEs) item.funFactEs else item.funFactEn,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                        Button(
                            onClick = {
                                if (qIndex < questions.lastIndex) {
                                    qIndex += 1
                                } else {
                                    finished = true
                                    GameSoundEffectsEngine.play(GameSfxType.VICTORY_FANFARE)
                                    onWinVirtue(if (isEs) "Sabiduría de la Escritura" else "Scripture Story Wisdom")
                                }
                            },
                            modifier = Modifier.fillMaxWidth().testTag("cartoony_quiz_next_button")
                        ) {
                            Text(
                                if (qIndex < questions.lastIndex) {
                                    if (isEs) "Siguiente Historia (${qIndex + 2}/${questions.size})" else "Next Story (${qIndex + 2}/${questions.size})"
                                } else {
                                    if (isEs) "Ver Trofeo Final" else "See Grand Trophy"
                                }
                            )
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}
