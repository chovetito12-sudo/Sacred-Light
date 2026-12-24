package com.example.data.offline

import com.example.data.model.CompanionMode
import com.example.data.model.JesusVoicePreset
import com.example.data.model.MaryVoicePreset
import com.example.data.model.SaintVoiceCatalog
import com.example.media.VoiceProfile

/**
 * Character/personality reader options for listening to Daily Bible Readings,
 * Daily Prayers, and Daily Reflections — each paired with its distinct VoiceProfile
 * and live AI Voice Companion mode for Q&A about any verse or passage.
 */
enum class BibleReaderCharacter(
    val key: String,
    val labelEn: String,
    val labelEs: String,
    val roleTagEn: String,
    val roleTagEs: String,
    val companionMode: CompanionMode
) {
    JESUS(
        "JESUS", "Jesus", "Jesús",
        "Warm Shepherd Voice", "Voz Cálida del Pastor",
        CompanionMode.JESUS
    ),
    MARY(
        "MARY", "Holy Mother Mary", "Madre María",
        "Tender Motherly Voice", "Voz Tierna Maternal",
        CompanionMode.MARY
    ),
    JUAN_DIEGO(
        "JUAN_DIEGO", "St. Juan Diego", "San Juan Diego",
        "Humble Tepeyac Messenger", "Mensajero del Tepeyac",
        CompanionMode.JUAN_DIEGO
    ),
    ARCHANGEL_MICHAEL(
        "ARCHANGEL_MICHAEL", "Archangel Michael", "San Miguel Arcángel",
        "Strong Guardian Voice", "Voz Firme Protectora",
        CompanionMode.BOTH
    ),
    ST_FRANCIS(
        "ST_FRANCIS", "St. Francis of Assisi", "San Francisco de Asís",
        "Joyful Troubadour", "Trovador Alegre",
        CompanionMode.BOTH
    ),
    ST_TERESA(
        "ST_TERESA", "St. Teresa of Ávila", "Santa Teresa de Ávila",
        "Wise Mystic Companion", "Compañera Sabia",
        CompanionMode.BOTH
    ),
    STORYTELLER(
        "STORYTELLER", "Warm Narrator", "Narrador Sereno",
        "Classic Scripture Reader", "Lector Bíblico Clásico",
        CompanionMode.BOTH
    );

    fun toVoiceProfile(
        jesusPreset: JesusVoicePreset,
        maryPreset: MaryVoicePreset,
        isEs: Boolean
    ): VoiceProfile = when (this) {
        JESUS -> VoiceProfile.Jesus(jesusPreset)
        MARY -> VoiceProfile.Mary(maryPreset)
        JUAN_DIEGO -> VoiceProfile.Saint(
            signature = SaintVoiceCatalog.forSaint("saint_juan_diego"),
            saintName = if (isEs) "San Juan Diego" else "Saint Juan Diego"
        )
        ARCHANGEL_MICHAEL -> VoiceProfile.Character(
            speakerLabelEn = "Archangel Michael",
            speakerLabelEs = "San Miguel Arcángel",
            voiceTagEn = "Guardian Archangel",
            voiceTagEs = "Arcángel Protector",
            pitch = 0.84f,
            rate = 0.92f,
            preferFemale = false
        )
        ST_FRANCIS -> VoiceProfile.Saint(
            signature = SaintVoiceCatalog.forSaint("saint_francis"),
            saintName = if (isEs) "San Francisco de Asís" else "Saint Francis of Assisi"
        )
        ST_TERESA -> VoiceProfile.Saint(
            signature = SaintVoiceCatalog.forSaint("saint_teresa_avila"),
            saintName = if (isEs) "Santa Teresa de Ávila" else "Saint Teresa of Ávila"
        )
        STORYTELLER -> VoiceProfile.Narrator
    }

    companion object {
        fun fromKey(key: String?): BibleReaderCharacter =
            entries.firstOrNull { it.key == key } ?: JESUS
    }
}

data class DailyBibleVerseSegment(
    val verseLabel: String,
    val textEn: String,
    val textEs: String
)

data class DailyBibleReadingDay(
    val dayNumber: Int,
    val titleEn: String,
    val titleEs: String,
    val referenceEn: String,
    val referenceEs: String,
    val testamentTagEn: String,
    val testamentTagEs: String,
    val segments: List<DailyBibleVerseSegment>,
    val dailyReflectionEn: String,
    val dailyReflectionEs: String,
    val dailyPrayerEn: String,
    val dailyPrayerEs: String
)

/**
 * 30-Day Guided Daily Bible Reading Journey (100% offline-ready, Genesis to Revelation)
 * with segmented verses for exact pause & continue later, plus paired Daily Prayers
 * and Daily Reflections for every single day!
 */
object OfflineDailyBiblePlanData {

    val readingPlan: List<DailyBibleReadingDay> = listOf(
        DailyBibleReadingDay(
            dayNumber = 1,
            titleEn = "In the Beginning: God Speaks Light",
            titleEs = "En el Principio: Dios Crea la Luz",
            referenceEn = "Genesis 1:1–5, 26–31",
            referenceEs = "Génesis 1:1–5, 26–31",
            testamentTagEn = "Old Testament • Creation",
            testamentTagEs = "Antiguo Testamento • Creación",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Gen 1:1–3",
                    "In the beginning God created the heavens and the earth. Now the earth was formless and empty, and the Spirit of God was hovering over the waters. And God said, 'Let there be light,' and there was light.",
                    "En el principio creó Dios los cielos y la tierra. El Espíritu de Dios se movía sobre la faz de las aguas. Y dijo Dios: 'Sea la luz', y fue la luz."
                ),
                DailyBibleVerseSegment(
                    "Gen 1:4–5",
                    "God saw that the light was good, and He separated the light from the darkness. God called the light 'day,' and the darkness He called 'night.' And there was evening, and there was morning—the first day.",
                    "Y vio Dios que la luz era buena; y separó Dios la luz de las tinieblas. Llamó Dios a la luz Día, y a las tinieblas llamó Noche. Y fue la tarde y la mañana un día."
                ),
                DailyBibleVerseSegment(
                    "Gen 1:27, 31",
                    "So God created mankind in His own image, in the image of God He created them. God saw all that He had made, and it was very good.",
                    "Y creó Dios al ser humano a su imagen, a imagen de Dios lo creó. Y vio Dios todo lo que había hecho, y he aquí que era bueno en gran manera."
                )
            ),
            dailyReflectionEn = "Every dawn reminds us that God's very first word over emptiness was light. Whatever feels unfinished in your life today, the Creator still hovers tenderly over it, calling beauty and dignity into being.",
            dailyReflectionEs = "Cada amanecer recuerda que la primera palabra de Dios sobre el vacío fue la luz. Incluso en lo que hoy parece incompleto, el Creador sigue obrando con ternura y belleza.",
            dailyPrayerEn = "Creator of light and life, thank You for crafting this earth and breathing Your goodness into every human heart. Shine Your gentle light into my steps today. Amen.",
            dailyPrayerEs = "Creador de la luz y la vida, gracias por formar la tierra y sembrar tu bondad en cada corazón. Haz brillar tu luz serena sobre mis pasos hoy. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 2,
            titleEn = "Abraham Looks Up at the Stars",
            titleEs = "Abraham Contempla las Estrellas",
            referenceEn = "Genesis 12:1–3; 15:1, 5–6",
            referenceEs = "Génesis 12:1–3; 15:1, 5–6",
            testamentTagEn = "Old Testament • Faith",
            testamentTagEs = "Antiguo Testamento • Fe",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Gen 12:1–2",
                    "The Lord said to Abram, 'Go from your country to the land I will show you. I will bless you, and you will be a blessing; and all peoples on earth will be blessed through you.'",
                    "El Señor dijo a Abram: 'Sal de tu tierra hacia el país que te mostraré. Te bendeciré y serás una bendición para todas las familias de la tierra.'"
                ),
                DailyBibleVerseSegment(
                    "Gen 15:1",
                    "After this, the word of the Lord came to Abram in a vision: 'Do not be afraid, Abram. I am your shield, your very great reward.'",
                    "Después vino la palabra del Señor a Abram en visión: 'No temas, Abram; yo soy tu escudo y tu galardón será muy grande.'"
                ),
                DailyBibleVerseSegment(
                    "Gen 15:5–6",
                    "He took him outside and said, 'Look up at the sky and count the stars—if indeed you can count them.' Abram believed the Lord, and He credited it to him as righteousness.",
                    "Lo llevó afuera y le dijo: 'Mira ahora los cielos y cuenta las estrellas, si las puedes contar.' Y creyó al Señor, y le fue contado por justicia."
                )
            ),
            dailyReflectionEn = "God invited Abraham to step outside his small tent and look up at the vast starlit sky. Trust grows whenever we lift our eyes beyond our worries to God's faithful promises.",
            dailyReflectionEs = "Dios invitó a Abraham a salir de su tienda y mirar el cielo estrellado. La confianza florece cuando alzamos la vista más allá de nuestras preocupaciones hacia las promesas de Dios.",
            dailyPrayerEn = "Faithful God, be my shield today. When the road ahead feels uncertain, help me look upward in calm trust and become a quiet blessing to everyone I meet. Amen.",
            dailyPrayerEs = "Dios fiel, sé mi escudo hoy. Cuando el camino parezca incierto, ayúdame a mirar al cielo con confianza y ser una bendición para quienes me rodean. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 3,
            titleEn = "Moses & the Parting of the Red Sea",
            titleEs = "Moisés y el Paso del Mar Rojo",
            referenceEn = "Exodus 14:13–14, 21–22",
            referenceEs = "Éxodo 14:13–14, 21–22",
            testamentTagEn = "Old Testament • Deliverance",
            testamentTagEs = "Antiguo Testamento • Liberación",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Exod 14:13–14",
                    "Moses answered the people, 'Do not be afraid. Stand firm and you will see the deliverance the Lord will bring you today. The Lord will fight for you; you need only to be still.'",
                    "Moisés dijo al pueblo: 'No teman; estén firmes y vean la salvación que el Señor hará hoy con ustedes. El Señor peleará por ustedes, y ustedes estarán tranquilos.'"
                ),
                DailyBibleVerseSegment(
                    "Exod 14:21–22",
                    "Then Moses stretched out his hand over the sea, and all that night the Lord drove the sea back with a strong east wind and turned it into dry land. The waters were divided, and the people went through on dry ground.",
                    "Y extendió Moisés su mano sobre el mar, e hizo el Señor que el mar se retirase por recio viento oriental toda aquella noche; y las aguas quedaron divididas, y cruzaron en seco."
                ),
                DailyBibleVerseSegment(
                    "Exod 15:2",
                    "The Lord is my strength and my song; He has become my salvation. He is my God, and I will praise Him.",
                    "El Señor es mi fortaleza y mi cántico, y ha sido mi salvación. Este es mi Dios, y lo alabaré."
                )
            ),
            dailyReflectionEn = "What looks like an impassable sea to human eyes is an open pathway in God's hands. Breathe deeply today and remember: you do not have to carry every battle alone.",
            dailyReflectionEs = "Lo que parece un mar imposible ante ojos humanos es un camino abierto en las manos de Dios. Respira en paz hoy: no caminas solo en ninguna batalla.",
            dailyPrayerEn = "Lord of deliverance, calm my anxious heart and open dry pathways of peace where I see only obstacles. You are my strength and my song. Amen.",
            dailyPrayerEs = "Señor de liberación, calma mi corazón inquieto y abre caminos de paz donde solo veo obstáculos. Tú eres mi fuerza y mi canto. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 4,
            titleEn = "The Lord Is My Shepherd",
            titleEs = "El Señor Es Mi Pastor",
            referenceEn = "Psalm 23:1–6",
            referenceEs = "Salmo 23:1–6",
            testamentTagEn = "Psalms • Peace & Comfort",
            testamentTagEs = "Salmos • Paz y Consuelo",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Ps 23:1–3",
                    "The Lord is my shepherd; I shall not want. He makes me lie down in green pastures; He leads me beside still waters. He restores my soul and guides me in paths of righteousness for His name's sake.",
                    "El Señor es mi pastor; nada me faltará. En lugares de delicados pastos me hará descansar; junto a aguas de reposo me pastoreará. Confortará mi alma."
                ),
                DailyBibleVerseSegment(
                    "Ps 23:4",
                    "Even though I walk through the darkest valley, I will fear no evil, for You are with me; Your rod and Your staff, they comfort me.",
                    "Aunque ande en valle de sombra de muerte, no temeré mal alguno, porque tú estarás conmigo; tu vara y tu cayado me infundirán aliento."
                ),
                DailyBibleVerseSegment(
                    "Ps 23:5–6",
                    "You prepare a table before me; You anoint my head with oil; my cup overflows. Surely goodness and mercy shall follow me all the days of my life, and I will dwell in the house of the Lord forever.",
                    "Aderezas mesa delante de mí; unges mi cabeza con aceite; mi copa está rebosando. Ciertamente el bien y la misericordia me seguirán todos los días de mi vida."
                )
            ),
            dailyReflectionEn = "Notice that in the dark valley the psalm shifts from speaking 'about' God ('He leads') to speaking directly 'to' God ('You are with me'). In every shadow, the Shepherd walks right beside you.",
            dailyReflectionEs = "En el valle oscuro el salmo pasa de hablar 'de' Dios a hablarle 'a' Él: 'Tú estás conmigo'. En cada sombra, el Buen Pastor camina justo a tu lado.",
            dailyPrayerEn = "Good Shepherd, restore my tired soul beside still waters today. Let Your goodness and mercy surround my family and overflow to everyone in need. Amen.",
            dailyPrayerEs = "Buen Pastor, restaura mi alma cansada junto a aguas tranquilas hoy. Que tu bondad y misericordia rodeen a mi familia y rebosen hacia los demás. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 5,
            titleEn = "Trust in the Lord with All Your Heart",
            titleEs = "Confía en el Señor de Todo Corazón",
            referenceEn = "Proverbs 3:5–8, 27",
            referenceEs = "Proverbios 3:5–8, 27",
            testamentTagEn = "Wisdom • Proverbs",
            testamentTagEs = "Sabiduría • Proverbios",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Prov 3:5–6",
                    "Trust in the Lord with all your heart and lean not on your own understanding; in all your ways acknowledge Him, and He will make your paths straight.",
                    "Confía en el Señor de todo corazón, y no te apoyes en tu propia prudencia. Reconócelo en todos tus caminos, y Él enderezará tus veredas."
                ),
                DailyBibleVerseSegment(
                    "Prov 3:7–8",
                    "Do not be wise in your own eyes; reverence the Lord and turn away from harm. This will bring health to your body and nourishment to your bones.",
                    "No seas sabio en tu propia opinión; honra al Señor y apártate del mal, porque será medicina para tu cuerpo y alivio para tus huesos."
                ),
                DailyBibleVerseSegment(
                    "Prov 3:27",
                    "Do not withhold good from those to whom it is due, when it is in your power to act.",
                    "No te niegues a hacer el bien a quien es debido, cuando tuvieres poder para hacerlo."
                )
            ),
            dailyReflectionEn = "True biblical wisdom is both deeply humble and wonderfully practical: surrender your plans to God in prayer, and never delay a small kindness that is already within your reach.",
            dailyReflectionEs = "La sabiduría bíblica es humilde y práctica: confía tus planes a Dios en oración y no pospongas ningún gesto de bondad que hoy esté en tus manos.",
            dailyPrayerEn = "Source of all wisdom, steady my mind when I overthink, make my path clear, and help me recognize someone I can encourage today. Amen.",
            dailyPrayerEs = "Fuente de toda sabiduría, serena mi mente, ilumina mi camino y muéstrame hoy a quién puedo ayudar con amor. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 6,
            titleEn = "Soaring on Wings Like Eagles",
            titleEs = "Alas Como las Águilas",
            referenceEn = "Isaiah 40:28–31; 41:10",
            referenceEs = "Isaías 40:28–31; 41:10",
            testamentTagEn = "Prophets • Renewal",
            testamentTagEs = "Profetas • Renovación",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Isa 40:28–29",
                    "Do you not know? Have you not heard? The Lord is the everlasting God, the Creator of the ends of the earth. He gives strength to the weary and increases the power of the weak.",
                    "¿No has sabido, no has oído que el Dios eterno es el Señor, creador de los confines de la tierra? Él da esfuerzo al cansado y multiplica las fuerzas al que no tiene ningunas."
                ),
                DailyBibleVerseSegment(
                    "Isa 40:31",
                    "Those who hope in the Lord will renew their strength. They will soar on wings like eagles; they will run and not grow weary, they will walk and not be faint.",
                    "Los que esperan en el Señor tendrán nuevas fuerzas; levantarán alas como las águilas; correrán y no se cansarán; caminarán y no se fatigarán."
                ),
                DailyBibleVerseSegment(
                    "Isa 41:10",
                    "So do not fear, for I am with you; do not be dismayed, for I am your God. I will strengthen you and help you; I will uphold you with My righteous right hand.",
                    "No temas, porque yo estoy contigo; no desmayes, porque yo soy tu Dios que te esfuerzo; siempre te ayudaré y te sustentaré con mi diestra."
                )
            ),
            dailyReflectionEn = "Weariness is never a sign of failure—it is an invitation to lean into God's renewal. Even quiet endurance—simply walking forward one faithful step at a time—is upheld by God's own hand.",
            dailyReflectionEs = "El cansancio no es fracaso, sino una invitación a recibir fuerzas nuevas de Dios. Cada paso fiel de hoy está sostenido por Su mano amorosa.",
            dailyPrayerEn = "Everlasting God, renew my strength today. Lift my spirit above fatigue and hold my loved ones safely in Your steadfast hand. Amen.",
            dailyPrayerEs = "Dios eterno, renueva mis fuerzas hoy. Levanta mi espíritu del cansancio y sostén a mi familia en tus manos firmes. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 7,
            titleEn = "The Annunciation & Mary's Magnificat",
            titleEs = "La Anunciación y el Magníficat de María",
            referenceEn = "Luke 1:26–38, 46–49",
            referenceEs = "Lucas 1:26–38, 46–49",
            testamentTagEn = "Gospels • Luke",
            testamentTagEs = "Evangelios • Lucas",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Luke 1:28–30",
                    "The angel Gabriel went to Mary and said, 'Greetings, full of grace! The Lord is with you.' And the angel told her, 'Do not be afraid, Mary; you have found favor with God.'",
                    "Entrando el ángel Gabriel donde estaba María, dijo: '¡Alégrate, llena de gracia! El Señor es contigo. No temas, María, porque has hallado gracia delante de Dios.'"
                ),
                DailyBibleVerseSegment(
                    "Luke 1:37–38",
                    "'For nothing will be impossible with God.' 'I am the Lord's servant,' Mary answered. 'May Your word to me be fulfilled.'",
                    "'Porque nada hay imposible para Dios.' Entonces María dijo: 'He aquí la sierva del Señor; hágase conmigo conforme a tu palabra.'"
                ),
                DailyBibleVerseSegment(
                    "Luke 1:46–49",
                    "And Mary said: 'My soul magnifies the Lord, and my spirit rejoices in God my Savior, for the Mighty One has done great things for me—holy is His name.'",
                    "Entonces María dijo: 'Proclama mi alma la grandeza del Señor, y se alegra mi espíritu en Dios mi Salvador, porque el Poderoso ha hecho obras grandes por mí.'"
                )
            ),
            dailyReflectionEn = "Mary's joyful 'yes' opened the door for Heaven to dwell among us. Whenever we whisper 'Let it be done according to Your word,' ordinary rooms become sacred places of grace.",
            dailyReflectionEs = "El 'sí' confiado de María abrió la puerta para que el Cielo habitara entre nosotros. Cuando confiamos nuestra jornada a Dios, cada hogar se llena de gracia.",
            dailyPrayerEn = "Holy Mother Mary, teach my heart your calm trust and joyful gratitude. Lord, let my life magnify Your goodness today. Amen.",
            dailyPrayerEs = "Madre María, enseña a mi corazón tu confianza serena y tu gratitud alegre. Señor, que mi vida proclame hoy tu bondad. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 8,
            titleEn = "Glory to God in the Highest: Bethlehem",
            titleEs = "Gloria a Dios en las Alturas: Belén",
            referenceEn = "Luke 2:8–20",
            referenceEs = "Lucas 2:8–20",
            testamentTagEn = "Gospels • Nativity",
            testamentTagEs = "Evangelios • Natividad",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Luke 2:10–11",
                    "The angel said to the shepherds, 'Do not be afraid. I bring you good news that will cause great joy for all the people. Today in the town of David a Savior has been born to you; He is Christ the Lord.'",
                    "El ángel dijo a los pastores: 'No teman; porque he aquí les doy nuevas de gran gozo que serán para todo el pueblo: que les ha nacido hoy un Salvador, que es Cristo el Señor.'"
                ),
                DailyBibleVerseSegment(
                    "Luke 2:13–14",
                    "Suddenly a great company of the heavenly host appeared with the angel, praising God and saying, 'Glory to God in the highest heaven, and on earth peace to those on whom His favor rests.'",
                    "Y repentinamente apareció una multitud de las huestes celestiales que alababan a Dios diciendo: '¡Gloria a Dios en las alturas, y en la tierra paz a los hombres de buena voluntad!'"
                ),
                DailyBibleVerseSegment(
                    "Luke 2:19",
                    "But Mary treasured up all these things and pondered them in her heart.",
                    "Pero María guardaba todas estas cosas, meditándolas en su corazón."
                )
            ),
            dailyReflectionEn = "Heaven announced its greatest miracle first to humble night-shift shepherds, and Mary responded by quietly treasuring every moment in her heart. Pause today to treasure one quiet blessing.",
            dailyReflectionEs = "El Cielo anunció su mayor milagro primero a humildes pastores, y María guardaba cada instante en su corazón. Detente hoy a atesorar una bendición sencilla.",
            dailyPrayerEn = "Prince of Peace, dwell tenderly in our home as You did in Bethlehem. Fill our hearts with the angels' joy and Mary's contemplative wonder. Amen.",
            dailyPrayerEs = "Príncipe de Paz, habita con ternura en nuestro hogar como en Belén. Llena nuestro corazón del gozo de los ángeles y la paz de María. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 9,
            titleEn = "The Beatitudes: Kingdom of Mercy & Peace",
            titleEs = "Las Bienaventuranzas: Reino de Misericordia",
            referenceEn = "Matthew 5:1–12",
            referenceEs = "Mateo 5:1–12",
            testamentTagEn = "Gospels • Sermon on the Mount",
            testamentTagEs = "Evangelios • Sermón del Monte",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Matt 5:3–6",
                    "Blessed are the poor in spirit, for theirs is the kingdom of heaven. Blessed are those who mourn, for they will be comforted. Blessed are the meek, for they will inherit the earth. Blessed are those who hunger and thirst for righteousness, for they will be filled.",
                    "Bienaventurados los pobres en espíritu, porque de ellos es el reino de los cielos. Bienaventurados los que lloran, porque ellos recibirán consolación. Bienaventurados los mansos, porque heredarán la tierra."
                ),
                DailyBibleVerseSegment(
                    "Matt 5:7–9",
                    "Blessed are the merciful, for they will be shown mercy. Blessed are the pure in heart, for they will see God. Blessed are the peacemakers, for they will be called children of God.",
                    "Bienaventurados los misericordiosos, porque alcanzarán misericordia. Bienaventurados los de limpio corazón, porque verán a Dios. Bienaventurados los pacificadores, porque serán llamados hijos de Dios."
                ),
                DailyBibleVerseSegment(
                    "Matt 5:14–16",
                    "You are the light of the world. Let your light shine before others, that they may see your good deeds and glorify your Father in heaven.",
                    "Ustedes son la luz del mundo. Así alumbre su luz delante de los hombres, para que vean sus buenas obras y glorifiquen a su Padre que está en los cielos."
                )
            ),
            dailyReflectionEn = "Jesus turns the world's idea of greatness upside down: true happiness belongs to the gentle, the merciful, the pure of heart, and the peacemakers. Which single Beatitude can you practice today?",
            dailyReflectionEs = "Jesús transforma la medida de la grandeza: la verdadera dicha pertenece a los mansos, misericordiosos, limpios de corazón y constructores de paz. ¿Cuál vivirás hoy?",
            dailyPrayerEn = "Lord Jesus, shape my heart by Your Beatitudes. Make me a gentle peacemaker and a quiet lamp of Your mercy wherever I go today. Amen.",
            dailyPrayerEs = "Señor Jesús, moldea mi corazón con tus Bienaventuranzas. Hazme constructor de paz y luz humilde de tu misericordia hoy. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 10,
            titleEn = "The Lord's Prayer & Trusting Like Birds of the Air",
            titleEs = "El Padre Nuestro y los Lirios del Campo",
            referenceEn = "Matthew 6:9–13, 26–34",
            referenceEs = "Mateo 6:9–13, 26–34",
            testamentTagEn = "Gospels • Prayer & Trust",
            testamentTagEs = "Evangelios • Oración y Confianza",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Matt 6:9–13",
                    "Our Father in heaven, hallowed be Your name, Your kingdom come, Your will be done, on earth as it is in heaven. Give us today our daily bread. Forgive us our debts, as we also have forgiven our debtors.",
                    "Padre nuestro que estás en los cielos, santificado sea tu nombre. Venga tu reino. Hágase tu voluntad, como en el cielo, así también en la tierra. El pan nuestro de cada día, dánoslo hoy."
                ),
                DailyBibleVerseSegment(
                    "Matt 6:26–29",
                    "Look at the birds of the air; they do not sow or reap or store away in barns, and yet your heavenly Father feeds them. See how the flowers of the field grow—not even Solomon in all his splendor was dressed like one of these.",
                    "Miren las aves del cielo, que no siembran ni siegan, y vuestro Padre celestial las alimenta. Consideren los lirios del campo, cómo crecen: ni aun Salomón con toda su gloria se vistió como uno de ellos."
                ),
                DailyBibleVerseSegment(
                    "Matt 6:33–34",
                    "Seek first His kingdom and His righteousness, and all these things will be given to you as well. Therefore do not worry about tomorrow, for tomorrow will worry about itself.",
                    "Busquen primeramente el reino de Dios y su justicia, y todas estas cosas les serán añadidas. Así que no se afanen por el día de mañana."
                )
            ),
            dailyReflectionEn = "Jesus invites us to notice songbirds and wildflowers as living sermons of God's tender care. Pray the Our Father slowly today, entrusting tomorrow into your Father's hands.",
            dailyReflectionEs = "Jesús nos invita a mirar las aves y los lirios como pruebas vivas del cuidado del Padre. Reza el Padre Nuestro despacio hoy, entregando el mañana en Sus manos.",
            dailyPrayerEn = "Heavenly Father, thank You for our daily bread and for watching over every bird, flower, and child. Free my heart from worry and teach me to forgive freely. Amen.",
            dailyPrayerEs = "Padre celestial, gracias por el pan de cada día y por cuidar de cada ave, flor y persona. Libera mi corazón de la angustia y enséñame a perdonar. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 11,
            titleEn = "Jesus Calms the Storm on Galilee",
            titleEs = "Jesús Calma la Tempestad en Galilea",
            referenceEn = "Mark 4:35–41",
            referenceEs = "Marcos 4:35–41",
            testamentTagEn = "Gospels • Peace in Storms",
            testamentTagEs = "Evangelios • Paz en la Tormenta",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Mark 4:37–38",
                    "A furious squall came up, and the waves broke over the boat. Jesus was in the stern, sleeping on a cushion. The disciples woke Him and said, 'Teacher, don't You care if we drown?'",
                    "Se levantó una gran tempestad de viento y las olas golpeaban la barca. Jesús dormía en la popa sobre un cabezal; y lo despertaron diciendo: 'Maestro, ¿no te importa que perezcamos?'"
                ),
                DailyBibleVerseSegment(
                    "Mark 4:39",
                    "He got up, rebuked the wind and said to the waves, 'Quiet! Be still!' Then the wind died down and it was completely calm.",
                    "Levantándose, reprendió al viento y dijo al mar: '¡Calla, enmudece!' Y cesó el viento y se hizo grande bonanza."
                ),
                DailyBibleVerseSegment(
                    "Mark 4:40–41",
                    "He said to His disciples, 'Why are you so afraid? Do you still have no faith?' They were filled with awe and asked, 'Who is this? Even the wind and the waves obey Him!'",
                    "Y les dijo: '¿Por qué están así amedrentados? ¿Cómo no tienen fe?' Y llenos de asombro decían: '¿Quién es éste, que aun el viento y el mar le obedecen?'"
                )
            ),
            dailyReflectionEn = "Even when waves crash around us, Jesus is already inside the boat with us. Whisper His words—'Peace, be still'—over any storm swirling in your thoughts today.",
            dailyReflectionEs = "Incluso cuando las olas golpean fuerte, Jesús ya está dentro de nuestra barca. Repite Sus palabras —'Paz, enmudece'— sobre cualquier tormenta de tu mente hoy.",
            dailyPrayerEn = "Lord Jesus, speak 'Peace, be still' over every anxious wave in my heart and my home today. I place my whole trust in You. Amen.",
            dailyPrayerEs = "Señor Jesús, pronuncia 'Paz, enmudece' sobre toda ola de inquietud en mi corazón y en mi hogar hoy. En Ti confío. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 12,
            titleEn = "The Parable of the Good Samaritan",
            titleEs = "La Parábola del Buen Samaritano",
            referenceEn = "Luke 10:25–37",
            referenceEs = "Lucas 10:25–37",
            testamentTagEn = "Gospels • Compassion",
            testamentTagEs = "Evangelios • Compasión",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Luke 10:27",
                    "Love the Lord your God with all your heart and with all your soul and with all your strength and with all your mind; and, love your neighbor as yourself.",
                    "Amarás al Señor tu Dios con todo tu corazón, con toda tu alma, con todas tus fuerzas y con toda tu mente; y a tu prójimo como a ti mismo."
                ),
                DailyBibleVerseSegment(
                    "Luke 10:33–34",
                    "A Samaritan, as he traveled, came where the injured man was; and when he saw him, he took pity on him. He bandaged his wounds, pouring on oil and wine, and cared for him.",
                    "Un samaritano que iba de camino vino cerca de él y, viéndole, fue movido a misericordia; vendó sus heridas echándoles aceite y vino, y cuidó de él."
                ),
                DailyBibleVerseSegment(
                    "Luke 10:36–37",
                    "'Which of these three do you think was a neighbor?' The expert replied, 'The one who had mercy on him.' Jesus told him, 'Go and do likewise.'",
                    "'¿Quién de estos tres fue el prójimo?' Él dijo: 'El que usó de misericordia con él.' Entonces Jesús le dijo: 'Ve, y haz tú lo mismo.'"
                )
            ),
            dailyReflectionEn = "Compassion crosses every boundary of background or busyness. Being a neighbor means pausing long enough to see someone who hurts and offering gentle, practical mercy.",
            dailyReflectionEs = "La compasión cruza toda frontera y prisa. Ser prójimo es detenerse a mirar con ternura a quien sufre y tenderle una mano concreta.",
            dailyPrayerEn = "Merciful Jesus, open my eyes so I never walk past someone in need. Give me a generous heart ready to bind wounds with kindness. Amen.",
            dailyPrayerEs = "Jesús misericordioso, abre mis ojos para nunca pasar de largo ante quien sufre. Dame un corazón generoso pronto para consolar. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 13,
            titleEn = "The Father's Embrace: The Prodigal Son",
            titleEs = "El Abrazo del Padre: El Hijo Pródigo",
            referenceEn = "Luke 15:11–24",
            referenceEs = "Lucas 15:11–24",
            testamentTagEn = "Gospels • Forgiveness",
            testamentTagEs = "Evangelios • Perdón",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Luke 15:17–18",
                    "When he came to his senses, he said, 'I will set out and go back to my father and say to him: Father, I have sinned against heaven and against you.'",
                    "Volviendo en sí, dijo: 'Me levantaré e iré a mi padre, y le diré: Padre, he pecado contra el cielo y contra ti.'"
                ),
                DailyBibleVerseSegment(
                    "Luke 15:20",
                    "While he was still a long way off, his father saw him and was filled with compassion for him; he ran to his son, threw his arms around him and kissed him.",
                    "Cuando aún estaba lejos, lo vio su padre y fue movido a misericordia, y corrió, y se echó sobre su cuello, y le besó."
                ),
                DailyBibleVerseSegment(
                    "Luke 15:22–24",
                    "The father said, 'Bring the best robe and put it on him. For this son of mine was dead and is alive again; he was lost and is found.' So they began to celebrate.",
                    "Dijo el padre: 'Saquen el mejor vestido y vístanlo; porque este mi hijo muerto era y ha revivido; se había perdido y es hallado.' Y comenzaron a regocijarse."
                )
            ),
            dailyReflectionEn = "God never waits for us with folded arms—He watches the horizon and runs to meet us while we are still a long way off. No mistake is bigger than the Father's joyful embrace.",
            dailyReflectionEs = "Dios nunca nos espera con reproches: vigila el horizonte y corre a abrazarnos cuando todavía estamos lejos. Ningún error es más grande que Su misericordia.",
            dailyPrayerEn = "Loving Father, thank You for running to meet us with forgiveness and joy. Heal any distance in my heart and in my family today. Amen.",
            dailyPrayerEs = "Padre amoroso, gracias por salir corriendo a nuestro encuentro con perdón y alegría. Sana hoy toda distancia en mi corazón y mi familia. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 14,
            titleEn = "I Am the Good Shepherd",
            titleEs = "Yo Soy el Buen Pastor",
            referenceEn = "John 10:11–16, 27–28",
            referenceEs = "Juan 10:11–16, 27–28",
            testamentTagEn = "Gospels • John",
            testamentTagEs = "Evangelios • Juan",
            segments = listOf(
                DailyBibleVerseSegment(
                    "John 10:10–11",
                    "I have come that they may have life, and have it to the full. I am the good shepherd. The good shepherd lays down His life for the sheep.",
                    "Yo he venido para que tengan vida, y la tengan en abundancia. Yo soy el buen pastor; el buen pastor su vida da por las ovejas."
                ),
                DailyBibleVerseSegment(
                    "John 10:14–15",
                    "I am the good shepherd; I know My sheep and My sheep know Me—just as the Father knows Me and I know the Father.",
                    "Yo soy el buen pastor; y conozco mis ovejas, y las mías me conocen, así como el Padre me conoce y yo conozco al Padre."
                ),
                DailyBibleVerseSegment(
                    "John 10:27–28",
                    "My sheep listen to My voice; I know them, and they follow Me. I give them eternal life, and no one will snatch them out of My hand.",
                    "Mis ovejas oyen mi voz, y yo las conozco, y me siguen, y yo les doy vida eterna; y nadie las arrebatará de mi mano."
                )
            ),
            dailyReflectionEn = "Jesus knows your name, your story, and every quiet prayer in your heart. Today, listen for His gentle voice amid the noise—a voice that always brings peace, never panic.",
            dailyReflectionEs = "Jesús conoce tu nombre, tu historia y cada oración silenciosa de tu corazón. Hoy escucha Su voz serena entre el ruido: Su voz siempre trae paz.",
            dailyPrayerEn = "Good Shepherd, help me recognize Your gentle voice today and rest safely in the shelter of Your hands. Amen.",
            dailyPrayerEs = "Buen Pastor, ayúdame a reconocer tu voz tierna hoy y a descansar seguro en el refugio de tus manos. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 15,
            titleEn = "I Am the Bread of Life",
            titleEs = "Yo Soy el Pan de Vida",
            referenceEn = "John 6:35, 48–51",
            referenceEs = "Juan 6:35, 48–51",
            testamentTagEn = "Gospels • Eucharist",
            testamentTagEs = "Evangelios • Eucaristía",
            segments = listOf(
                DailyBibleVerseSegment(
                    "John 6:35",
                    "Then Jesus declared, 'I am the bread of life. Whoever comes to Me will never go hungry, and whoever believes in Me will never be thirsty.'",
                    "Jesús les dijo: 'Yo soy el pan de vida; el que a mí viene nunca tendrá hambre, y el que en mí cree no tendrá sed jamás.'"
                ),
                DailyBibleVerseSegment(
                    "John 6:48–50",
                    "I am the bread of life. This is the bread that comes down from heaven, which anyone may eat and not die.",
                    "Yo soy el pan de vida. Este es el pan que desciende del cielo, para que el que de él come, no muera."
                ),
                DailyBibleVerseSegment(
                    "John 6:51",
                    "I am the living bread that came down from heaven. Whoever eats this bread will live forever.",
                    "Yo soy el pan vivo que descendió del cielo; si alguno comiere de este pan, vivirá para siempre."
                )
            ),
            dailyReflectionEn = "Just as our bodies need daily bread, our spirits hunger for living communion with Christ. Come to Him simply today—He delights to nourish empty hands.",
            dailyReflectionEs = "Así como nuestro cuerpo necesita pan cada día, nuestra alma tiene sed de comunión viva con Cristo. Acércate hoy con sencillez a Él.",
            dailyPrayerEn = "Jesus, Living Bread from Heaven, satisfy the deepest hunger of my soul and make my life bread shared in love with others. Amen.",
            dailyPrayerEs = "Jesús, Pan Vivo bajado del cielo, sacia el hambre más profunda de mi alma y haz de mi vida pan compartido con amor. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 16,
            titleEn = "Abide in the True Vine",
            titleEs = "Permanezcan en la Vid Verdadera",
            referenceEn = "John 15:1–12",
            referenceEs = "Juan 15:1–12",
            testamentTagEn = "Gospels • Love & Joy",
            testamentTagEs = "Evangelios • Amor y Gozo",
            segments = listOf(
                DailyBibleVerseSegment(
                    "John 15:4–5",
                    "Remain in Me, as I also remain in you. I am the vine; you are the branches. If you remain in Me and I in you, you will bear much fruit.",
                    "Permanezcan en mí, y yo en ustedes. Yo soy la vid, ustedes los pámpanos; el que permanece en mí y yo en él, éste lleva mucho fruto."
                ),
                DailyBibleVerseSegment(
                    "John 15:9–11",
                    "As the Father has loved Me, so have I loved you. Now remain in My love. I have told you this so that My joy may be in you and that your joy may be complete.",
                    "Como el Padre me ha amado, así también yo los he amado; permanezcan en mi amor. Estas cosas les he hablado para que mi gozo esté en ustedes y su gozo sea cumplido."
                ),
                DailyBibleVerseSegment(
                    "John 15:12",
                    "My command is this: Love each other as I have loved you.",
                    "Este es mi mandamiento: Que se amen unos a otros, como yo los he amado."
                )
            ),
            dailyReflectionEn = "A branch does not strain to produce grapes—it simply stays connected to the vine. Remaining close to Jesus in quiet prayer lets joy and kindness blossom naturally.",
            dailyReflectionEs = "Una rama no se esfuerza con angustia por dar fruto: simplemente permanece unida a la vid. Estar cerca de Jesús hace florecer el gozo y la bondad.",
            dailyPrayerEn = "Lord Jesus, keep my heart rooted in Your love today so Your complete joy may flow gently through my words and actions. Amen.",
            dailyPrayerEs = "Señor Jesús, mantén mi corazón arraigado en tu amor hoy para que tu gozo pleno fluya en mis palabras y obras. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 17,
            titleEn = "Peace I Leave with You",
            titleEs = "Mi Paz Les Dejo",
            referenceEn = "John 14:1–6, 27",
            referenceEs = "Juan 14:1–6, 27",
            testamentTagEn = "Gospels • Comfort",
            testamentTagEs = "Evangelios • Consuelo",
            segments = listOf(
                DailyBibleVerseSegment(
                    "John 14:1–2",
                    "Do not let your hearts be troubled. You believe in God; believe also in Me. My Father's house has many rooms; I am going there to prepare a place for you.",
                    "No se turbe su corazón; creen en Dios, crean también en mí. En la casa de mi Padre muchas moradas hay; voy, pues, a preparar lugar para ustedes."
                ),
                DailyBibleVerseSegment(
                    "John 14:6",
                    "Jesus answered, 'I am the way and the truth and the life.'",
                    "Jesús le dijo: 'Yo soy el camino, y la verdad, y la vida.'"
                ),
                DailyBibleVerseSegment(
                    "John 14:27",
                    "Peace I leave with you; My peace I give you. I do not give to you as the world gives. Do not let your hearts be troubled and do not be afraid.",
                    "La paz les dejo, mi paz les doy; yo no la doy como el mundo la da. No se turbe su corazón, ni tenga miedo."
                )
            ),
            dailyReflectionEn = "Christ's peace is not the absence of challenges—it is the deep steadiness of knowing you belong forever in the Father's house.",
            dailyReflectionEs = "La paz de Cristo no depende de que falten pruebas, sino de la certeza serena de que tenemos hogar eterno en la casa del Padre.",
            dailyPrayerEn = "Jesus, Way, Truth, and Life, pour Your unshakable peace into my troubled thoughts today and guard my family in calm hope. Amen.",
            dailyPrayerEs = "Jesús, Camino, Verdad y Vida, derrama tu paz inquebrantable en mis pensamientos hoy y guarda a mi familia en esperanza. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 18,
            titleEn = "The Resurrection Morning in the Garden",
            titleEs = "La Mañana de Resurrección en el Jardín",
            referenceEn = "John 20:11–18",
            referenceEs = "Juan 20:11–18",
            testamentTagEn = "Gospels • Easter Hope",
            testamentTagEs = "Evangelios • Pascua",
            segments = listOf(
                DailyBibleVerseSegment(
                    "John 20:14–15",
                    "Mary Magdalene turned around and saw Jesus standing there, but she did not realize that it was Jesus. He asked her, 'Woman, why are you crying? Who is it you are looking for?'",
                    "María Magdalena se volvió y vio a Jesús que estaba allí, pero no sabía que era Jesús. Jesús le dijo: 'Mujer, ¿por qué lloras? ¿A quién buscas?'"
                ),
                DailyBibleVerseSegment(
                    "John 20:16",
                    "Jesus said to her, 'Mary.' She turned toward Him and cried out in Aramaic, 'Rabboni!' (which means 'Teacher').",
                    "Jesús le dijo: '¡María!' Volviéndose ella, le dijo: '¡Raboni!' (que quiere decir, Maestro)."
                ),
                DailyBibleVerseSegment(
                    "John 20:18",
                    "Mary Magdalene went to the disciples with the news: 'I have seen the Lord!'",
                    "Fue entonces María Magdalena para dar a los discípulos las nuevas de que había visto al Señor."
                )
            ),
            dailyReflectionEn = "All it took was one gentle word—Jesus calling Mary by her own name—to turn tears into Easter joy. The Risen Lord still speaks your name with tender affection.",
            dailyReflectionEs = "Bastó una sola palabra —Jesús llamando a María por su nombre— para transformar el llanto en alegría pascual. El Señor Resucitado también te llama por tu nombre.",
            dailyPrayerEn = "Risen Lord, call my heart by name today and turn every sorrow into quiet Easter hope. Alleluia! Amen.",
            dailyPrayerEs = "Señor Resucitado, llama hoy a mi corazón por su nombre y transforma toda tristeza en esperanza pascual. ¡Aleluya! Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 19,
            titleEn = "The Road to Emmaus",
            titleEs = "El Camino de Emaús",
            referenceEn = "Luke 24:13–16, 28–32",
            referenceEs = "Lucas 24:13–16, 28–32",
            testamentTagEn = "Gospels • Companion on the Road",
            testamentTagEs = "Evangelios • Compañero de Camino",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Luke 24:15–16",
                    "As they talked and discussed these things with each other, Jesus Himself came up and walked along with them; but they were kept from recognizing Him.",
                    "Mientras hablaban y discutían entre sí, Jesús mismo se acercó y caminaba con ellos."
                ),
                DailyBibleVerseSegment(
                    "Luke 24:29–31",
                    "They urged Him strongly, 'Stay with us, for it is nearly evening.' When He was at the table with them, He took bread, gave thanks, broke it and began to give it to them. Then their eyes were opened and they recognized Him.",
                    "Ellos le rogaron: 'Quédate con nosotros, porque se hace tarde.' Y sentado a la mesa con ellos, tomó el pan y lo bendijo, lo partió y les dio. Entonces les fueron abiertos los ojos y le reconocieron."
                ),
                DailyBibleVerseSegment(
                    "Luke 24:32",
                    "They asked each other, 'Were not our hearts burning within us while He talked with us on the road and opened the Scriptures to us?'",
                    "Y se decían el uno al otro: '¿No ardía nuestro corazón en nosotros mientras nos hablaba en el camino y nos abría las Escrituras?'"
                )
            ),
            dailyReflectionEn = "Jesus walks patiently beside disappointed hearts, listening first, opening Scripture gently, and revealing Himself in the breaking of bread. Whisper today's timeless prayer: 'Stay with us, Lord.'",
            dailyReflectionEs = "Jesús camina con paciencia junto a los corazones cansados, escucha, abre las Escrituras y se revela al partir el pan. Repite hoy: 'Quédate con nosotros, Señor.'",
            dailyPrayerEn = "Stay with us, Lord, as evening comes and as morning breaks. Warm our hearts with Your Word and open our eyes to recognize You in every neighbor. Amen.",
            dailyPrayerEs = "Quédate con nosotros, Señor, al caer la tarde y al despertar el día. Enciende nuestro corazón con tu Palabra y ábrenos los ojos para reconocerte. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 20,
            titleEn = "Pentecost: The Spirit of Courage & Unity",
            titleEs = "Pentecostés: El Espíritu de Fortaleza y Unidad",
            referenceEn = "Acts 2:1–4, 17",
            referenceEs = "Hechos 2:1–4, 17",
            testamentTagEn = "Acts • Holy Spirit",
            testamentTagEs = "Hechos • Espíritu Santo",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Acts 2:1–3",
                    "When the day of Pentecost came, they were all together in one place. Suddenly a sound like the blowing of a violent wind came from heaven, and tongues of fire rested on each of them.",
                    "Cuando llegó el día de Pentecostés, estaban todos unánimes juntos. De repente vino del cielo un estruendo como de un viento recio, y se les aparecieron lenguas como de fuego sobre cada uno."
                ),
                DailyBibleVerseSegment(
                    "Acts 2:4",
                    "All of them were filled with the Holy Spirit and began to speak in other tongues as the Spirit enabled them.",
                    "Y fueron todos llenos del Espíritu Santo y comenzaron a hablar en otras lenguas según el Espíritu les daba que hablasen."
                ),
                DailyBibleVerseSegment(
                    "Gal 5:22–23",
                    "The fruit of the Spirit is love, joy, peace, patience, kindness, goodness, faithfulness, gentleness and self-control.",
                    "El fruto del Espíritu es amor, gozo, paz, paciencia, benignidad, bondad, fe, mansedumbre y templanza."
                )
            ),
            dailyReflectionEn = "The Holy Spirit never divides—He unites people of every language in love, joy, peace, and gentleness. Ask the Spirit to breathe fresh courage into your life today.",
            dailyReflectionEs = "El Espíritu Santo nunca divide: une a todos los pueblos en amor, gozo, paz y mansedumbre. Pídele hoy que renueve tu valentía interior.",
            dailyPrayerEn = "Come, Holy Spirit, fill the hearts of Your faithful and kindle in us the fire of Your love. Grow Your gentle fruit within our home today. Amen.",
            dailyPrayerEs = "Ven, Espíritu Santo, llena los corazones de tus fieles y enciende en nosotros el fuego de tu amor. Haz crecer tu fruto sereno en nuestro hogar. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 21,
            titleEn = "The Great Hymn of Love",
            titleEs = "El Gran Himno del Amor",
            referenceEn = "1 Corinthians 13:1–8, 13",
            referenceEs = "1 Corintios 13:1–8, 13",
            testamentTagEn = "Epistles • Love",
            testamentTagEs = "Cartas • Amor",
            segments = listOf(
                DailyBibleVerseSegment(
                    "1 Cor 13:4–5",
                    "Love is patient, love is kind. It does not envy, it does not boast, it is not proud. It does not dishonor others, it is not self-seeking, it is not easily angered, it keeps no record of wrongs.",
                    "El amor es sufrido, es benigno; el amor no tiene envidia, no es jactancioso, no se envanece; no busca lo suyo, no se irrita, no guarda rencor."
                ),
                DailyBibleVerseSegment(
                    "1 Cor 13:6–7",
                    "Love does not delight in evil but rejoices with the truth. It always protects, always trusts, always hopes, always perseveres.",
                    "No se goza de la injusticia, mas se goza de la verdad. Todo lo sufre, todo lo cree, todo lo espera, todo lo soporta."
                ),
                DailyBibleVerseSegment(
                    "1 Cor 13:8, 13",
                    "Love never fails. And now these three remain: faith, hope and love. But the greatest of these is love.",
                    "El amor nunca deja de ser. Y ahora permanecen la fe, la esperanza y el amor, estos tres; pero el mayor de ellos es el amor."
                )
            ),
            dailyReflectionEn = "Try replacing the word 'Love' with your own name as you pray through these verses—letting Jesus gently show you one place where patience or kindness can shine brighter today.",
            dailyReflectionEs = "Prueba leer estos versículos despacio pidiéndole a Jesús que haga brillar hoy la paciencia, la ternura y el perdón en tus palabras.",
            dailyPrayerEn = "God of Love, teach my heart to be patient, kind, and quick to forgive. Let Your never-failing love guide every conversation today. Amen.",
            dailyPrayerEs = "Dios de Amor, enséñame a ser paciente, bondadoso y pronto para perdonar. Que tu amor que nunca falla guíe cada conversación hoy. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 22,
            titleEn = "Nothing Can Separate Us from God's Love",
            titleEs = "Nada Nos Separará del Amor de Dios",
            referenceEn = "Romans 8:28, 35–39",
            referenceEs = "Romanos 8:28, 35–39",
            testamentTagEn = "Epistles • Assurance",
            testamentTagEs = "Cartas • Seguridad",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Rom 8:28",
                    "And we know that in all things God works for the good of those who love Him, who have been called according to His purpose.",
                    "Y sabemos que a los que aman a Dios, todas las cosas les ayudan a bien."
                ),
                DailyBibleVerseSegment(
                    "Rom 8:38–39",
                    "For I am convinced that neither death nor life, neither angels nor rulers, neither the present nor the future, nor height nor depth, nor anything else in all creation, will be able to separate us from the love of God that is in Christ Jesus our Lord.",
                    "Por lo cual estoy seguro de que ni la muerte, ni la vida, ni ángeles, ni lo presente, ni lo por venir, ni ninguna otra cosa creada nos podrá separar del amor de Dios, que es en Cristo Jesús Señor nuestro."
                )
            ),
            dailyReflectionEn = "There is no valley so deep and no mistake so tangled that it can cut you off from God's steadfast love in Christ. Walk today as someone deeply cherished.",
            dailyReflectionEs = "No existe valle tan profundo ni tropiezo tan grande que pueda apartarte del amor fiel de Dios en Cristo. Camina hoy sabiéndote profundamente amado.",
            dailyPrayerEn = "Faithful Lord, anchor my heart in the unbreakable certainty of Your love. Turn even my hardest moments toward good. Amen.",
            dailyPrayerEs = "Señor fiel, ancla mi corazón en la certeza inquebrantable de tu amor y transforma hacia el bien incluso mis momentos difíciles. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 23,
            titleEn = "Rejoice Always & Peace Beyond Understanding",
            titleEs = "Alégrense Siempre y Paz Que Sobrepasa Todo",
            referenceEn = "Philippians 4:4–9, 13",
            referenceEs = "Filipenses 4:4–9, 13",
            testamentTagEn = "Epistles • Joy & Peace",
            testamentTagEs = "Cartas • Gozo y Paz",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Phil 4:4–6",
                    "Rejoice in the Lord always. Let your gentleness be evident to all. The Lord is near. Do not be anxious about anything, but in every situation, by prayer and petition, with thanksgiving, present your requests to God.",
                    "Regocíjense en el Señor siempre. Que su bondad sea conocida por todos. El Señor está cerca. Por nada estén afanosos, sino presenten sus peticiones a Dios en oración con acción de gracias."
                ),
                DailyBibleVerseSegment(
                    "Phil 4:7–8",
                    "And the peace of God, which transcends all understanding, will guard your hearts and your minds in Christ Jesus. Whatever is true, noble, right, pure, lovely, admirable—think about such things.",
                    "Y la paz de Dios, que sobrepasa todo entendimiento, guardará sus corazones y sus pensamientos en Cristo Jesús. Todo lo verdadero, honesto, justo, puro y amable, en esto piensen."
                ),
                DailyBibleVerseSegment(
                    "Phil 4:13",
                    "I can do all things through Christ who strengthens me.",
                    "Todo lo puedo en Cristo que me fortalece."
                )
            ),
            dailyReflectionEn = "Saint Paul gives a simple recipe for peace: trade worry for thankful prayer, and fill your mind with what is true, lovely, and pure. Peace stands guard over a grateful heart.",
            dailyReflectionEs = "San Pablo ofrece un camino sencillo hacia la paz: cambia la ansiedad por oración agradecida y alimenta tu mente con lo verdadero, noble y hermoso.",
            dailyPrayerEn = "Lord, You are near. Guard my mind with Your peace beyond understanding and strengthen me for everything today holds. Amen.",
            dailyPrayerEs = "Señor, Tú estás cerca. Guarda mi mente con tu paz que sobrepasa todo entendimiento y fortaléceme hoy. Amén."
        ),
        DailyBibleReadingDay(
            dayNumber = 24,
            titleEn = "All Things Made New: River of the Water of Life",
            titleEs = "Todas las Cosas Nuevas: Río de Agua de Vida",
            referenceEn = "Revelation 21:3–5; 22:1–5",
            referenceEs = "Apocalipsis 21:3–5; 22:1–5",
            testamentTagEn = "Revelation • Eternal Hope",
            testamentTagEs = "Apocalipsis • Esperanza Eterna",
            segments = listOf(
                DailyBibleVerseSegment(
                    "Rev 21:3–4",
                    "Look! God's dwelling place is now among the people, and He will dwell with them. He will wipe every tear from their eyes. There will be no more death or mourning or crying or pain.",
                    "He aquí el tabernáculo de Dios con los hombres, y Él morará con ellos. Enjugará Dios toda lágrima de los ojos de ellos; y ya no habrá muerte, ni llanto, ni clamor, ni dolor."
                ),
                DailyBibleVerseSegment(
                    "Rev 21:5",
                    "He who was seated on the throne said, 'I am making everything new!'",
                    "Y el que estaba sentado en el trono dijo: 'He aquí, yo hago nuevas todas las cosas.'"
                ),
                DailyBibleVerseSegment(
                    "Rev 22:1–2",
                    "Then the angel showed me the river of the water of life, as clear as crystal, flowing from the throne of God, with the tree of life whose leaves are for the healing of the nations.",
                    "Después me mostró un río limpio de agua de vida, resplandeciente como cristal, que salía del trono de Dios, y el árbol de la vida cuyas hojas eran para la sanidad de las naciones."
                )
            ),
            dailyReflectionEn = "The entire Bible ends not in fear, but in a radiant garden-city where God wipes away every tear and heals every nation. Live today with the quiet joy of people who know how the story ends!",
            dailyReflectionEs = "Toda la Biblia culmina no en temor, sino en un jardín luminoso donde Dios enjuga cada lágrima y sana a las naciones. Vive hoy con esa esperanza luminosa.",
            dailyPrayerEn = "Alpha and Omega, thank You for promising to wipe away every tear and make all things new. Fill our lives with healing, light, and eternal hope. Amen.",
            dailyPrayerEs = "Alfa y Omega, gracias por prometer enjugar toda lágrima y hacer nuevas todas las cosas. Llena nuestra vida de sanación, luz y esperanza. Amén."
        )
    )
}
