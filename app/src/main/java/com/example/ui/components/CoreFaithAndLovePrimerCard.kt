package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.media.VoiceProfile

data class CoreFaithPillar(
    val id: String,
    val chipEn: String,
    val chipEs: String,
    val headingEn: String,
    val headingEs: String,
    val summaryEn: String,
    val summaryEs: String,
    val scriptureEn: String,
    val scriptureEs: String
)

object CoreFaithAndLovePrimerData {
    val pillars: List<CoreFaithPillar> = listOf(
        CoreFaithPillar(
            id = "jesus_love_respect",
            chipEn = "1. Jesus' Message of Love",
            chipEs = "1. Amor de Jesús",
            headingEn = "Jesus' Core Message: Love & Respect Everyone & Everything",
            headingEs = "El Mensaje de Jesús: Amar y Respetar a Todos y a Toda la Creación",
            summaryEn = "At the heart of Jesus' Gospel stand two inseparable commands: love God with all your heart, and love every neighbor as yourself (Matthew 22:37–39). Through the Good Samaritan, the Golden Rule, and forgiving seventy-times-seven, Jesus calls us to treat people of every race, background, and belief with dignity, mercy, and peace—and to care gently for every sparrow, lily, creature, and inch of God's Earth.",
            summaryEs = "En el centro del Evangelio de Jesús están dos mandamientos inseparables: amar a Dios con todo el corazón y amar a cada prójimo como a uno mismo (Mateo 22:37–39). Jesús nos llama a tratar a toda persona de cualquier raza o creencia con dignidad, perdón y paz, y a cuidar con ternura cada criatura y rincón de la Tierra de Dios.",
            scriptureEn = "“By this everyone will know that you are My disciples, if you love one another.” — John 13:35 • Matthew 6:26",
            scriptureEs = "«En esto conocerán todos que son mis discípulos: si se tienen amor los unos a los otros.» — Juan 13:35 • Mateo 6:26"
        ),
        CoreFaithPillar(
            id = "adoration_latria",
            chipEn = "2. Adoration (Latria)",
            chipEs = "2. Adoración (Latría)",
            headingEn = "Adoration (Latria) — Worship Belongs to God Alone",
            headingEs = "Adoración (Latría) — Solo a Dios se Adora",
            summaryEn = "Adoration (Greek: latria) is supreme divine worship, sacrifice, and total surrender of heart—offered EXCLUSIVELY to the One True God (Father, Son, and Holy Spirit). No saint, no angel, and not even Holy Mother Mary is ever worshipped as God. Every Christian prayer and every saint's life points straight to God alone.",
            summaryEs = "La Adoración (latría) es el culto supremo y entrega total que pertenece EXCLUSIVAMENTE a Dios (Padre, Hijo y Espíritu Santo). Jamás se adora como Dios a ningún santo, ángel ni a la Virgen María: toda vida santa conduce únicamente hacia Dios.",
            scriptureEn = "“You shall worship the Lord your God, and Him only shall you serve.” — Matthew 4:10",
            scriptureEs = "«Al Señor tu Dios adorarás, y solo a Él darás culto.» — Mateo 4:10"
        ),
        CoreFaithPillar(
            id = "dulia_veneration",
            chipEn = "3. Veneration (Dulia)",
            chipEs = "3. Veneración (Dulía)",
            headingEn = "Veneration (Dulia) — Loving Honor for Saints & Angels",
            headingEs = "Veneración (Dulía) — Respeto y Cariño a Santos y Ángeles",
            summaryEn = "Veneration (Greek: dulia) simply means deep love, honor, and gratitude—NEVER divine worship. Just as we frame photos of beloved grandparents, honor brave heroes, and ask friends to pray for us, Christians venerate the Saints, Martyrs, and Angels as faithful friends of God who cheer us on and pray alongside us before Christ.",
            summaryEs = "La Veneración (dulía) significa respeto profundo, cariño y gratitud—NUNCA adoración divina. Así como guardamos fotos de seres queridos y pedimos oración a un amigo, honramos a los Santos, Mártires y Ángeles como hermanos mayores que reflejan la luz de Cristo y oran con nosotros.",
            scriptureEn = "“We are surrounded by so great a cloud of witnesses... looking to Jesus.” — Hebrews 12:1–2",
            scriptureEs = "«Estamos rodeados de tan gran nube de testigos... con los ojos fijos en Jesús.» — Hebreos 12:1–2"
        ),
        CoreFaithPillar(
            id = "hyperdulia_mary",
            chipEn = "4. Hyperdulia (Mary)",
            chipEs = "4. Hiperdulía (María)",
            headingEn = "Hyperdulia — Highest Honor (Still Not Worship) for Mary",
            headingEs = "Hiperdulía — Máxima Veneración (Nunca Adoración) a María",
            summaryEn = "Hyperdulia means 'above ordinary veneration'—a unique, affectionate honor reserved for Holy Mother Mary because God chose her to bring Jesus into the world. Yet hyperdulia is still infinitely below adoration (latria): Mary is a beloved creature, not a goddess. Like the moon reflecting the sun, her only message is: “Do whatever He tells you” (John 2:5).",
            summaryEs = "Hiperdulía significa una veneración especial y cariñosa reservada a la Virgen María porque Dios la eligió como Madre de Jesús. Sigue estando infinitamente por debajo de la adoración (latría): María no es una diosa, sino la humilde servidora que siempre nos señala a su Hijo: «Hagan lo que Él les diga» (Juan 2:5).",
            scriptureEn = "“From now on all generations will call me blessed, for the Mighty One has done great things for me.” — Luke 1:48–49",
            scriptureEs = "«Desde ahora me llamarán dichosa todas las generaciones, porque el Poderoso ha hecho obras grandes en mí.» — Lucas 1:48–49"
        ),
        CoreFaithPillar(
            id = "meaning_christian",
            chipEn = "5. Being Christian",
            chipEs = "5. Ser Cristiano",
            headingEn = "What It Means to Be Christian — Living Like Christ Every Day",
            headingEs = "Qué Significa Ser Cristiano — Vivir Como Cristo Cada Día",
            summaryEn = "The word “Christian” (Greek: Christianos, Acts 11:26) literally means “little Christ” or “follower of the Anointed One.” Being Christian is not merely a label or argument—it is walking daily in the footsteps of Jesus: loving God with humility, welcoming the poor and lonely, forgiving enemies, speaking truth with gentleness, protecting the vulnerable and God's creation, and trusting in Christ's saving grace, mercy, and resurrection.",
            summaryEs = "La palabra «cristiano» (griego Christianós, Hechos 11:26) significa «seguidor de Cristo» o «pequeño Cristo». Ser cristiano no es solo una etiqueta, sino caminar diariamente tras las huellas de Jesús: amar a Dios con humildad, acoger al pobre y al solitario, perdonar de corazón, hablar la verdad con ternura, proteger la vida y la creación de Dios, y confiar en la gracia, misericordia y resurrección de Cristo.",
            scriptureEn = "“The disciples were first called Christians in Antioch... Walk in love, just as Christ loved us.” — Acts 11:26 • Ephesians 5:2",
            scriptureEs = "«En Antioquía fue donde por primera vez se llamó cristianos a los discípulos... Caminen en el amor, como Cristo nos amó.» — Hechos 11:26 • Efesios 5:2"
        ),
        CoreFaithPillar(
            id = "meaning_catholic",
            chipEn = "6. Meaning of 'Catholic'",
            chipEs = "6. Significado de «Católico»",
            headingEn = "“Catholic” (Katholikos) Means “Universal — For All People”",
            headingEs = "«Católico» (Katholikós) Significa «Universal — Para Todos»",
            summaryEn = "The word “Catholic” comes from the ancient Greek katholikos (kat' holon), meaning “universal” or “according to the whole.” First written by St. Ignatius of Antioch around 107 AD, it celebrates a faith with open arms—not restricted to one nation, race, language, or tribe, but welcoming every single human family across the whole earth in love and unity.",
            summaryEs = "La palabra «católico» proviene del griego antiguo katholikós (kat' holon), que significa «universal» o «según el todo». Usada ya por San Ignacio de Antioquía hacia el año 107 d.C., expresa una fe con brazos abiertos a toda nación, cultura, idioma y familia humana en unidad y respeto.",
            scriptureEn = "“There is neither Jew nor Greek... for you are all one in Christ Jesus.” — Galatians 3:28",
            scriptureEs = "«Ya no hay judío ni griego... porque todos ustedes son uno en Cristo Jesús.» — Gálatas 3:28"
        ),
        CoreFaithPillar(
            id = "ecumenism_unity",
            chipEn = "7. Ecumenism",
            chipEs = "7. Ecumenismo",
            headingEn = "Ecumenism — Walking Together in Christ's Prayer for Unity",
            headingEs = "Ecumenismo — Caminando Juntos en la Oración de Jesús por la Unidad",
            summaryEn = "Ecumenism (from the Greek oikoumenē, “the whole inhabited world”) is the joyful, humble effort among Catholic, Orthodox, Protestant, Anglican, Evangelical, Ethiopian Tewahedo, and all Christian communities—as well as respectful dialogue with neighbors of every faith—to heal divisions, listen with charity, pray together, and serve the poor and Earth side by side. Ecumenism never forces uniformity or abandons truth; instead it honors what unites us in Christ's love and fulfills Jesus' own prayer on the night before the Cross: “that they may all be one.”",
            summaryEs = "El Ecumenismo (del griego oikoumenē, «toda la tierra habitada») es el esfuerzo alegre y humilde entre comunidades católicas, ortodoxas, protestantes, anglicanas, evangélicas, etíopes y todos los cristianos—junto al diálogo respetuoso con personas de toda fe—para sanar divisiones, escucharse con caridad, orar unidos y servir juntos a los pobres y a la Tierra. El ecumenismo no borra la verdad ni la identidad, sino que celebra lo que nos une en el amor de Cristo y cumple la oración de Jesús: «que todos sean uno».",
            scriptureEn = "“Father, may they all be one, as You are in Me and I am in You, so that the world may believe.” — John 17:21 • Ephesians 4:3–6",
            scriptureEs = "«Padre, que todos sean uno, como Tú en Mí y Yo en Ti, para que el mundo crea.» — Juan 17:21 • Efesios 4:3–6"
        ),
        CoreFaithPillar(
            id = "names_of_god_el_elyon",
            chipEn = "8. Names of God (El Elyon)",
            chipEs = "8. Nombres de Dios (El Elyón)",
            headingEn = "The Sacred Names of God — Starting with EL ELYON (God Most High)",
            headingEs = "Los Sagrados Nombres de Dios — Comenzando con EL ELYÓN (Dios Altísimo)",
            summaryEn = "In Scripture, a name reveals character, covenant, and loving presence. Beginning with EL ELYON (אֵל עֶלְיוֹן — “God Most High,” Creator of heaven and earth, blessed by Melchizedek and Abraham in Genesis 14:18–22), every sacred name of God unveils a facet of His infinite goodness: the Sovereign Most High (El Elyon), the Eternal Covenant “I AM” (YHWH / Yahweh / Jehovah), Creator (Elohim), Almighty Sustainer (El Shaddai), Healer (Yahweh Rapha), Peace (Yahweh Shalom), Good Shepherd (Yahweh Rohi), and tender Father (Abba). Tap any Sacred Name below to meditate and listen.",
            summaryEs = "En la Sagrada Escritura, cada nombre de Dios revela Su carácter, alianza y cercanía amorosa. Comenzando con EL ELYÓN (אֵל עֶלְיוֹן — «Dios Altísimo», Creador del cielo y la tierra, bendecido por Melquisedec y Abraham en Génesis 14:18–22), los nombres divinos nos muestran al Soberano Altísimo (El Elyón), al Eterno «YO SOY» (YHWH / Yahvé / Jehová), Creador (Elohim), Todopoderoso (El Shaddai), Sanador (Yahvé Rafa), Paz (Yahvé Shalom), Pastor (Yahvé Rohi) y Padre cercano (Abba). Toca cada Nombre Sagrado abajo para meditar.",
            scriptureEn = "“Blessed be Abram by God Most High (El Elyon), Creator of heaven and earth.” — Genesis 14:19 • Psalm 9:10",
            scriptureEs = "«Bendito sea Abram del Dios Altísimo (El Elyón), Creador de los cielos y de la tierra.» — Génesis 14:19 • Salmo 9:10"
        )
    )

    private val coreNamesOfGod: List<SacredNameOfGod> = listOf(
        SacredNameOfGod(
            id = "name_el_elyon",
            nameEn = "EL ELYON",
            nameEs = "EL ELYÓN",
            originalScript = "אֵל עֶלְיוֹן",
            meaningEn = "God Most High — Sovereign Creator Above All Powers",
            meaningEs = "Dios Altísimo — Creador Soberano Sobre Todo Poder",
            explanationEn = "First proclaimed by Melchizedek, King of Salem and Priest of God Most High, when blessing Abraham with bread and wine (Genesis 14:18–22). El Elyon reveals that no earthly ruler, storm, or trial stands above God's supreme authority and shelter.",
            explanationEs = "Proclamado por primera vez por Melquisedec, Rey de Salem y Sacerdote del Dios Altísimo, al bendecir a Abraham con pan y vino (Génesis 14:18–22). El Elyón revela que ningún poder ni tormenta está por encima de la soberanía y refugio de Dios.",
            scriptureRef = "Genesis 14:18–22 • Psalm 78:35 • Psalm 91:1 • Daniel 4:34",
            prayerEn = "El Elyon, God Most High, You own heaven and earth; keep our hearts safe under the shadow of Your wings. Amen.",
            prayerEs = "El Elyón, Dios Altísimo, Creador del cielo y la tierra, guarda nuestro corazón bajo la sombra de Tus alas. Amén."
        ),
        SacredNameOfGod(
            id = "name_yhwh_jehovah_yahweh",
            nameEn = "YHWH (Yahweh / Jehovah)",
            nameEs = "YHWH (Yahvé / Jehová)",
            originalScript = "יהוה",
            meaningEn = "I AM WHO I AM — The Self-Existent, Eternal Covenant God",
            meaningEs = "YO SOY EL QUE SOY — El Dios Eterno y Fiel de la Alianza",
            explanationEn = "The Sacred Tetragrammaton revealed to Moses at the burning bush (Exodus 3:14–15). Rendered in English as Yahweh, Jehovah, or LORD, it proclaims God's unchanging faithfulness across every generation—He always was, always is, and always keeps His promises.",
            explanationEs = "El Sagrado Tetragrámaton revelado a Moisés en la zarza ardiente (Éxodo 3:14–15). Traducido como Yahvé, Jehová o el SEÑOR, proclama la fidelidad eterna de Dios en toda generación.",
            scriptureRef = "Exodus 3:14–15 • Psalm 83:18 • Isaiah 42:8",
            prayerEn = "Eternal LORD, Faithful I AM, thank You for walking beside us yesterday, today, and forever. Amen.",
            prayerEs = "Señor Eterno, Fiel YO SOY, gracias por caminar con nosotros ayer, hoy y siempre. Amén."
        ),
        SacredNameOfGod(
            id = "name_elohim",
            nameEn = "ELOHIM",
            nameEs = "ELOHIM",
            originalScript = "אֱלֹהִים",
            meaningEn = "The Mighty Creator God of Infinite Majesty",
            meaningEs = "El Dios Creador Poderoso de Majestad Infinita",
            explanationEn = "The very first name of God in the Bible (Genesis 1:1): “In the beginning, Elohim created the heavens and the earth.” Its Hebrew plural-of-majesty form expresses fullness of creative power, wisdom, and splendor over the cosmos.",
            explanationEs = "El primer nombre de Dios en la Biblia (Génesis 1:1): «En el principio creó Elohim los cielos y la tierra». Expresa la plenitud del poder creador, sabiduría y hermosura sobre todo el universo.",
            scriptureRef = "Genesis 1:1 • Psalm 19:1 • Deuteronomy 10:17",
            prayerEn = "Elohim, Majestic Creator, teach us to marvel at Your heavens and care tenderly for Your earth. Amen.",
            prayerEs = "Elohim, Creador Majestuoso, enséñanos a admirar Tus cielos y cuidar con amor Tu tierra. Amén."
        ),
        SacredNameOfGod(
            id = "name_adonai",
            nameEn = "ADONAI",
            nameEs = "ADONAI",
            originalScript = "אֲדֹנָי",
            meaningEn = "My Lord & Gracious Master",
            meaningEs = "Mi Señor y Dueño Bondadoso",
            explanationEn = "Spoken with deep reverence whenever reading YHWH aloud in Jewish liturgy, Adonai honors God as loving Sovereign and Protector to whom we entrust our decisions, homes, and lives.",
            explanationEs = "Pronunciado con profunda reverencia en la liturgia bíblica, Adonai honra a Dios como Señor bondadoso y Protector a quien confiamos nuestras decisiones, familia y vida.",
            scriptureRef = "Psalm 8:1 • Isaiah 6:1 • Malachi 1:6",
            prayerEn = "Adonai, Lord of my life, guide my steps today in humility, honesty, and loving service. Amen.",
            prayerEs = "Adonai, Señor de mi vida, guía hoy mis pasos en humildad, rectitud y servicio amoroso. Amén."
        ),
        SacredNameOfGod(
            id = "name_el_shaddai",
            nameEn = "EL SHADDAI",
            nameEs = "EL SHADDAI",
            originalScript = "אֵל שַׁדַּי",
            meaningEn = "God Almighty — The All-Sufficient Nourisher",
            meaningEs = "Dios Todopoderoso — El Que Todo Lo Sustenta",
            explanationEn = "Revealed to Abraham at age ninety-nine (Genesis 17:1) when God's promise seemed humanly impossible. El Shaddai unites invincible strength with tender, nurturing provision—more than enough for every weakness.",
            explanationEs = "Revelado a Abraham (Génesis 17:1) cuando la promesa parecía imposible. El Shaddai une la fuerza invencible con la ternura que nutre y sostiene en toda debilidad.",
            scriptureRef = "Genesis 17:1 • Psalm 91:1 • Revelation 1:8",
            prayerEn = "El Shaddai, Almighty Sustainer, when my strength feels small, be my sufficiency and shield. Amen.",
            prayerEs = "El Shaddai, Todopoderoso, cuando mis fuerzas sean pequeñas, sé Tú mi sustento y escudo. Amén."
        ),
        SacredNameOfGod(
            id = "name_el_roi",
            nameEn = "EL ROI",
            nameEs = "EL ROI",
            originalScript = "אֵל רֳאִי",
            meaningEn = "The God Who Sees Me",
            meaningEs = "El Dios Que Me Ve",
            explanationEn = "Spoken in the desert by Hagar—an Egyptian servant feeling forgotten and alone—when the Angel of the LORD comforted her by a spring (Genesis 16:13). No hidden tear, lonely heart, or quiet prayer is ever unseen by El Roi.",
            explanationEs = "Proclamado en el desierto por Agar cuando se sentía sola y olvidada (Génesis 16:13). Ninguna lágrima oculta ni oración silenciosa pasa inadvertida ante El Roi.",
            scriptureRef = "Genesis 16:13 • Psalm 139:1–4 • Matthew 6:4",
            prayerEn = "El Roi, God Who sees every hidden tear, remind the lonely today that they are deeply loved. Amen.",
            prayerEs = "El Roi, Dios que ves cada lágrima oculta, recuerda hoy a quien se siente solo que es profundamente amado. Amén."
        ),
        SacredNameOfGod(
            id = "name_el_olam",
            nameEn = "EL OLAM",
            nameEs = "EL OLAM",
            originalScript = "אֵל עוֹלָם",
            meaningEn = "The Everlasting God — Beyond All Time",
            meaningEs = "El Dios Eterno — Más Allá del Tiempo",
            explanationEn = "Abraham planted a tamarisk tree at Beersheba and called on El Olam (Genesis 21:33). While empires rise and fade, God's mercy endures without beginning or end.",
            explanationEs = "Abraham plantó un tamarisco en Beerseba e invocó a El Olam (Génesis 21:33). Aunque pasen los siglos, la misericordia de Dios permanece sin principio ni fin.",
            scriptureRef = "Genesis 21:33 • Isaiah 40:28 • Psalm 90:2",
            prayerEn = "El Olam, Everlasting God, anchor my anxious heart in Your unshakable eternity. Amen.",
            prayerEs = "El Olam, Dios Eterno, ancla mi corazón inquieto en Tu eternidad inmutable. Amén."
        ),
        SacredNameOfGod(
            id = "name_yahweh_jireh",
            nameEn = "YAHWEH JIREH",
            nameEs = "YAHVÉ JIREH",
            originalScript = "יְהוָה יִרְאֶה",
            meaningEn = "The LORD Will Provide",
            meaningEs = "El Señor Proveerá",
            explanationEn = "Named by Abraham on Mount Moriah when God provided a ram in place of Isaac (Genesis 22:14)—foreshadowing God's ultimate provision of His beloved Son, the Lamb of God, and His daily care for our needs.",
            explanationEs = "Nombre dado por Abraham en el monte Moriah cuando Dios proveyó el carnero (Génesis 22:14), anunciando la provisión suprema de Jesús y el cuidado diario de nuestras necesidades.",
            scriptureRef = "Genesis 22:14 • Philippians 4:19 • Matthew 6:26–33",
            prayerEn = "Yahweh Jireh, faithful Provider, open our eyes to Your daily bread and make us generous to those in need. Amen.",
            prayerEs = "Yahvé Jireh, fiel Proveedor, danos hoy nuestro pan y haznos generosos con el necesitado. Amén."
        ),
        SacredNameOfGod(
            id = "name_yahweh_rapha",
            nameEn = "YAHWEH RAPHA",
            nameEs = "YAHVÉ RAFA",
            originalScript = "יְהוָה רֹפְאֶךָ",
            meaningEn = "The LORD Who Heals You",
            meaningEs = "El Señor Que Te Sana",
            explanationEn = "Revealed at the bitter waters of Marah when God made the water sweet and declared, “I am the LORD who heals you” (Exodus 15:26)—healer of body, mind, memories, and wounded relationships.",
            explanationEs = "Revelado en las aguas amargas de Mara cuando Dios las volvió dulces (Éxodo 15:26): Sanador del cuerpo, la mente, los recuerdos y las relaciones heridas.",
            scriptureRef = "Exodus 15:26 • Psalm 103:3 • Isaiah 53:5 • James 5:14–16",
            prayerEn = "Yahweh Rapha, Divine Physician, pour healing grace upon the sick, the grieving, and the brokenhearted. Amen.",
            prayerEs = "Yahvé Rafa, Médico Divino, derrama gracia sanadora sobre los enfermos y afligidos. Amén."
        ),
        SacredNameOfGod(
            id = "name_yahweh_nissi",
            nameEn = "YAHWEH NISSI",
            nameEs = "YAHVÉ NISI",
            originalScript = "יְהוָה נִסִּי",
            meaningEn = "The LORD Is My Banner",
            meaningEs = "El Señor Es Mi Estandarte",
            explanationEn = "Moses built an altar named Yahweh Nissi after Aaron and Hur held up his hands in intercessory prayer during battle (Exodus 17:15). God Himself is the rallying standard of courage and victory over despair.",
            explanationEs = "Moisés levantó un altar llamado Yahvé Nisi tras sostener sus brazos en oración intercesora (Éxodo 17:15). Dios mismo es nuestra bandera de valentía y esperanza.",
            scriptureRef = "Exodus 17:15 • Song of Songs 2:4 • Romans 8:37",
            prayerEn = "Yahweh Nissi, lift Your banner of love over our family when challenges arise. Amen.",
            prayerEs = "Yahvé Nisi, levanta Tu estandarte de amor sobre nuestra familia en toda dificultad. Amén."
        ),
        SacredNameOfGod(
            id = "name_yahweh_shalom",
            nameEn = "YAHWEH SHALOM",
            nameEs = "YAHVÉ SHALOM",
            originalScript = "יְהוָה שָׁלוֹם",
            meaningEn = "The LORD Is Peace",
            meaningEs = "El Señor Es Paz",
            explanationEn = "Gideon built this altar when God quieted his fear (Judges 6:24). Shalom means far more than absence of conflict—it is wholeness, harmony, justice, and deep rest of soul.",
            explanationEs = "Gedeón levantó este altar cuando Dios calmó su temor (Jueces 6:24). Shalom es plenitud, armonía, reconciliación y descanso profundo del alma.",
            scriptureRef = "Judges 6:24 • Isaiah 9:6 • John 14:27",
            prayerEn = "Yahweh Shalom, calm every storm within us and make us instruments of Your peace. Amen.",
            prayerEs = "Yahvé Shalom, calma toda tormenta interior y haznos instrumentos de Tu paz. Amén."
        ),
        SacredNameOfGod(
            id = "name_yahweh_rohi",
            nameEn = "YAHWEH ROHI",
            nameEs = "YAHVÉ ROHI",
            originalScript = "יְהוָה רֹעִי",
            meaningEn = "The LORD Is My Shepherd",
            meaningEs = "El Señor Es Mi Pastor",
            explanationEn = "King David sang, “The LORD is my shepherd; I shall not want” (Psalm 23:1), and Jesus fulfilled it: “I am the Good Shepherd” (John 10:11)—leading us beside still waters and never abandoning a single lost sheep.",
            explanationEs = "David cantó «El Señor es mi pastor, nada me falta» (Salmo 23:1), y Jesús dijo «Yo soy el Buen Pastor» (Juan 10:11), guiándonos junto a aguas tranquilas sin abandonar jamás a ninguna oveja.",
            scriptureRef = "Psalm 23:1–6 • John 10:11–14",
            prayerEn = "Yahweh Rohi, Good Shepherd, restore my soul and walk beside me through every valley. Amen.",
            prayerEs = "Yahvé Rohi, Buen Pastor, restaura mi alma y camina conmigo en cada valle. Amén."
        ),
        SacredNameOfGod(
            id = "name_yahweh_tsidkenu",
            nameEn = "YAHWEH TSIDKENU",
            nameEs = "YAHVÉ TSIDKENU",
            originalScript = "יְהוָה צִדְקֵנוּ",
            meaningEn = "The LORD Our Righteousness",
            meaningEs = "El Señor Justicia Nuestra",
            explanationEn = "Prophesied through Jeremiah (Jeremiah 23:6), revealing that true righteousness is not prideful perfectionism—it is God's merciful gift that makes our hearts clean, honest, and compassionate.",
            explanationEs = "Profetizado por Jeremías (Jeremías 23:6), revela que la verdadera justicia es un don misericordioso de Dios que renueva nuestro corazón con verdad y compasión.",
            scriptureRef = "Jeremiah 23:6 • 1 Corinthians 1:30",
            prayerEn = "Yahweh Tsidkenu, clothe us in Your mercy and guide us to act justly and love kindness. Amen.",
            prayerEs = "Yahvé Tsidkenu, revístenos de Tu misericordia y guíanos a obrar con justicia y bondad. Amén."
        ),
        SacredNameOfGod(
            id = "name_yahweh_shammah",
            nameEn = "YAHWEH SHAMMAH",
            nameEs = "YAHVÉ SHAMAH",
            originalScript = "יְהוָה שָׁמָּה",
            meaningEn = "The LORD Is There",
            meaningEs = "El Señor Está Allí",
            explanationEn = "The crowning final words of Ezekiel's vision (Ezekiel 48:35): the renewed city's name is “The LORD Is There.” Wherever two or three gather in love, and in every quiet kitchen or hospital room, God is present.",
            explanationEs = "Palabras finales de la visión de Ezequiel (Ezequiel 48:35): «El Señor está allí». Donde dos o tres se reúnen en amor, y en cada hogar o habitación, Dios habita contigo.",
            scriptureRef = "Ezekiel 48:35 • Matthew 28:20 • Revelation 21:3",
            prayerEn = "Yahweh Shammah, thank You that we are never truly alone—You dwell with us always. Amen.",
            prayerEs = "Yahvé Shamah, gracias porque jamás estamos solos: Tú habitas con nosotros siempre. Amén."
        ),
        SacredNameOfGod(
            id = "name_abba_emmanuel",
            nameEn = "ABBA & EMMANUEL",
            nameEs = "ABBA Y EMMANUEL",
            originalScript = "אַבָּא • עִמָּנוּאֵל",
            meaningEn = "Beloved Father • God With Us (Jesus Christ)",
            meaningEs = "Padre Querido • Dios Con Nosotros (Jesucristo)",
            explanationEn = "Jesus taught us to address the Creator of galaxies as “Abba” (beloved Father, Mark 14:36; Romans 8:15) and came among us as “Emmanuel” (“God with us,” Isaiah 7:14; Matthew 1:23), Alpha and Omega, the Light of the World.",
            explanationEs = "Jesús nos enseñó a llamar al Creador del universo «Abba» (Padre querido, Marcos 14:36) y vino a habitar entre nosotros como «Emmanuel» («Dios con nosotros», Mateo 1:23), Alfa y Omega, Luz del Mundo.",
            scriptureRef = "Isaiah 7:14 • Matthew 1:23 • Mark 14:36 • Revelation 22:13",
            prayerEn = "Abba Father, Emmanuel—God with us—let Your Holy Spirit fill our home with joy, humility, and love. Amen.",
            prayerEs = "Abba Padre, Emmanuel —Dios con nosotros—, llena nuestro hogar con Tu Espíritu de gozo, humildad y amor. Amén."
        )
    )

    val namesOfGod: List<SacredNameOfGod> by lazy {
        val seen = coreNamesOfGod.map { it.nameEn.lowercase().replace(Regex("[^a-z0-9]"), "") }.toHashSet()
        val extra = com.example.data.offline.WebAppCatalogSyncLoader.namesOfGodAll.filter { n ->
            seen.add(n.nameEn.lowercase().replace(Regex("[^a-z0-9]"), ""))
        }
        (coreNamesOfGod + extra).distinctBy { it.id }
    }
}

data class SacredNameOfGod(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val originalScript: String,
    val meaningEn: String,
    val meaningEs: String,
    val explanationEn: String,
    val explanationEs: String,
    val scriptureRef: String,
    val prayerEn: String,
    val prayerEs: String
)

/**
 * Welcoming front-of-app card on TodayScreen clearly explaining Jesus' message of love first,
 * followed by Adoration (Latria), Veneration (Dulia), Hyperdulia, What It Means to Be Christian,
 * the universal meaning of "Catholic", Ecumenism, and the Sacred Names of God starting with EL ELYON.
 */
@Composable
fun CoreFaithAndLovePrimerCard(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onOpenEarthCare: () -> Unit,
    onOpenConverse: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(true) }
    var selectedIdx by remember { mutableIntStateOf(0) }
    var selectedNameIdx by remember { mutableIntStateOf(0) }
    val active = CoreFaithAndLovePrimerData.pillars[selectedIdx]
    val activeName = CoreFaithAndLovePrimerData.namesOfGod[selectedNameIdx]
    val audioId = if (active.id == "names_of_god_el_elyon") {
        "core_faith_name_${activeName.id}"
    } else {
        "core_faith_primer_${active.id}"
    }
    val isSpeaking = speakingId == audioId

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("today_core_faith_primer_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = CircleShape,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) {
                            "Corazón de la Fe: Amor, Dulía, Ecumenismo y Nombres de Dios"
                        } else {
                            "Heart of the Faith: Love, Dulia, Ecumenism & Names of God"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isEs) {
                            "8 Pilares • Amor, Adoración, Cristiano, Católico, Ecumenismo y El Elyón"
                        } else {
                            "8 Pillars • Love, Worship, Christian, Catholic, Ecumenism & El Elyon"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        itemsIndexed(CoreFaithAndLovePrimerData.pillars) { idx, pillar ->
                            FilterChip(
                                selected = selectedIdx == idx,
                                onClick = { selectedIdx = idx },
                                label = { Text(if (isEs) pillar.chipEs else pillar.chipEn) },
                                modifier = Modifier.testTag("faith_primer_chip_${pillar.id}")
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (isEs) active.headingEs else active.headingEn,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isEs) active.summaryEs else active.summaryEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isEs) active.scriptureEs else active.scriptureEn,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }

                    // Interactive Sacred Names of God Explorer (starting with EL ELYON!)
                    if (active.id == "names_of_god_el_elyon") {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.testTag("names_of_god_explorer")
                        ) {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                itemsIndexed(CoreFaithAndLovePrimerData.namesOfGod) { nIdx, item ->
                                    FilterChip(
                                        selected = selectedNameIdx == nIdx,
                                        onClick = { selectedNameIdx = nIdx },
                                        label = {
                                            Text("${nIdx + 1}. ${if (isEs) item.nameEs else item.nameEn}")
                                        },
                                        modifier = Modifier.testTag("name_of_god_chip_${item.id}")
                                    )
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = if (isEs) activeName.nameEs else activeName.nameEn,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = MaterialTheme.colorScheme.surface
                                        ) {
                                            Text(
                                                text = activeName.originalScript,
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.secondary,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = if (isEs) activeName.meaningEs else activeName.meaningEn,
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                    Text(
                                        text = if (isEs) activeName.explanationEs else activeName.explanationEn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = activeName.scriptureRef,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = if (isEs) "Oración: ${activeName.prayerEs}" else "Prayer: ${activeName.prayerEn}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                val text = if (active.id == "names_of_god_el_elyon") {
                                    if (isEs) {
                                        "${activeName.nameEs}, ${activeName.meaningEs}. ${activeName.explanationEs} ${activeName.prayerEs}"
                                    } else {
                                        "${activeName.nameEn}, ${activeName.meaningEn}. ${activeName.explanationEn} ${activeName.prayerEn}"
                                    }
                                } else {
                                    if (isEs) {
                                        "${active.headingEs}. ${active.summaryEs} ${active.scriptureEs}"
                                    } else {
                                        "${active.headingEn}. ${active.summaryEn} ${active.scriptureEn}"
                                    }
                                }
                                onSpeak(audioId, text, VoiceProfile.Narrator)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("faith_primer_listen_button")
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                if (isSpeaking) (if (isEs) "Detener" else "Stop")
                                else (if (isEs) "Escuchar" else "Listen")
                            )
                        }
                        OutlinedButton(
                            onClick = onOpenEarthCare,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("faith_primer_earth_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Public,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Cuidar la Tierra" else "Love & Earth")
                        }
                    }
                }
            }
        }
    }
}
