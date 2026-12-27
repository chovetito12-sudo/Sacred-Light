package com.example.data.offline

import com.example.data.model.QuizQuestion

enum class SacramentTrack(val labelEn: String, val labelEs: String) {
    BAPTISM("Baptism", "Bautismo"),
    FIRST_COMMUNION("First Communion", "Primera Comunión"),
    CONFIRMATION("Confirmation", "Confirmación"),
    MARRIAGE("Marriage", "Matrimonio")
}

data class SacramentLesson(
    val id: String,
    val track: SacramentTrack,
    val stepNumber: Int,
    val titleEn: String,
    val titleEs: String,
    val scriptureRef: String,
    val summaryEn: String,
    val summaryEs: String,
    val keyStepsEn: List<String>,
    val keyStepsEs: List<String>,
    val guideSpeakerNameEn: String,
    val guideSpeakerNameEs: String,
    val guideLineEn: String,
    val guideLineEs: String,
    val liveChatPromptEn: String,
    val liveChatPromptEs: String
)

data class ConfirmationSaintSuggestion(
    val nameEn: String,
    val nameEs: String,
    val patronageEn: String,
    val patronageEs: String,
    val feastDay: String
)

/**
 * 100% Offline bilingual First Holy Communion & Confirmation preparation curriculum:
 * 12 detailed step-by-step lessons, practical checklists, Confirmation Saint Name suggestions,
 * live character encouragement & coaching prompts (Jesus, Mary, St. Juan Diego, Angels),
 * and two full interactive quizzes!
 */
object OfflineSacramentsPrepData {

    val lessons: List<SacramentLesson> = listOf(
        // FIRST HOLY COMMUNION TRACK (6 detailed steps)
        SacramentLesson(
            id = "fc_01_bread_of_life",
            track = SacramentTrack.FIRST_COMMUNION,
            stepNumber = 1,
            titleEn = "Jesus, the Living Bread of Life",
            titleEs = "Jesús, el Pan Vivo de la Vida",
            scriptureRef = "John 6:35 • Luke 22:19",
            summaryEn = "At the Last Supper, Jesus took bread and wine and gave Himself to His friends out of infinite love. In First Holy Communion, we welcome Jesus truly present in the Eucharist—Body, Blood, Soul, and Divinity.",
            summaryEs = "En la Última Cena, Jesús tomó el pan y el vino para entregarse por amor infinito. En la Primera Comunión recibimos a Jesús verdaderamente presente en la Eucaristía.",
            keyStepsEn = listOf(
                "Eucharist comes from a Greek word meaning 'Thanksgiving.'",
                "Even though it looks and tastes like bread, through Christ's words at Mass it becomes Jesus Himself.",
                "Every Communion deepens our friendship with Jesus and unites us with our parish family."
            ),
            keyStepsEs = listOf(
                "Eucaristía significa 'Acción de Gracias'.",
                "Aunque tiene apariencia de pan, por las palabras de Cristo en la Misa se convierte en Jesús mismo.",
                "Cada Comunión fortalece nuestra amistad con Jesús y nos une con toda la Iglesia."
            ),
            guideSpeakerNameEn = "Jesus",
            guideSpeakerNameEs = "Jesús",
            guideLineEn = "My dear friend, I have waited with so much joy to come close to your heart in Holy Communion! Never be nervous—just bring Me your love.",
            guideLineEs = "Querido amigo, ¡he esperado con tanta alegría acercarme a tu corazón en la Comunión! No tengas miedo—solo tráeme tu cariño.",
            liveChatPromptEn = "Lord Jesus, I am preparing for my First Holy Communion! Can You explain in a warm, simple way what happens when I receive You in the Eucharist?",
            liveChatPromptEs = "Señor Jesús, ¡me estoy preparando para mi Primera Comunión! ¿Puedes explicarme con ternura qué sucede cuando te recibo en la Eucaristía?"
        ),
        SacramentLesson(
            id = "fc_02_first_reconciliation",
            track = SacramentTrack.FIRST_COMMUNION,
            stepNumber = 2,
            titleEn = "Preparing a Peaceful Heart (First Reconciliation)",
            titleEs = "Preparando un Corazón en Paz (Primera Confesión)",
            scriptureRef = "Luke 15:20 • 1 John 1:9",
            summaryEn = "Before First Communion, Catholics celebrate First Reconciliation (Confession)—stepping into God's loving hug like the Good Shepherd welcoming His lamb home.",
            summaryEs = "Antes de la Primera Comunión celebramos la Reconciliación—un abrazo lleno de misericordia donde Dios perdona y renueva nuestro corazón.",
            keyStepsEn = listOf(
                "Reflect calmly: Where did I love well, and where can I say sorry and grow?",
                "Pray the Act of Contrition with honesty—God is always gentle and eager to forgive.",
                "Receive the priest's absolution and enjoy a fresh, bright beginning!"
            ),
            keyStepsEs = listOf(
                "Reflexiona con calma: ¿Dónde amé bien y en qué puedo pedir perdón para mejorar?",
                "Reza el Acto de Contrición con sinceridad—Dios siempre perdona con ternura.",
                "Recibe la absolución y disfruta un nuevo comienzo lleno de paz."
            ),
            guideSpeakerNameEn = "Holy Mother Mary",
            guideSpeakerNameEs = "Santísima Madre María",
            guideLineEn = "Sweet child, Reconciliation is not about fear—it is resting in my Son's mercy so your heart feels light, free, and full of sunshine!",
            guideLineEs = "Hijo querido, la Confesión no es para tener miedo—es descansar en la misericordia de mi Hijo para sentir tu corazón libre y luminoso.",
            liveChatPromptEn = "Holy Mother Mary, I'm getting ready for First Reconciliation before First Communion. Can you walk me through how to examine my conscience peacefully?",
            liveChatPromptEs = "Madre María, me preparo para mi Primera Confesión antes de la Comunión. ¿Me ayudas a hacer mi examen de conciencia con paz?"
        ),
        SacramentLesson(
            id = "fc_03_parts_of_mass",
            track = SacramentTrack.FIRST_COMMUNION,
            stepNumber = 3,
            titleEn = "Walking Through the Holy Mass",
            titleEs = "Conociendo las Partes de la Santa Misa",
            scriptureRef = "Luke 24:30–35 • Acts 2:42",
            summaryEn = "Every Sunday Mass has two beautiful tables: the Liturgy of the Word (listening to Scripture) and the Liturgy of the Eucharist (sharing the Bread of Life).",
            summaryEs = "Cada Misa tiene dos mesas hermosas: la Liturgia de la Palabra (escuchando la Biblia) y la Liturgia de la Eucaristía (compartiendo el Pan de Vida).",
            keyStepsEn = listOf(
                "Introductory Rites: Sign of the Cross, welcoming God's mercy, and singing Gloria.",
                "Liturgy of the Word: Bible readings, Responsorial Psalm, Gospel, Homily & Creed.",
                "Liturgy of the Eucharist: Offering gifts, Consecration, Our Father, Sign of Peace, and Holy Communion!"
            ),
            keyStepsEs = listOf(
                "Ritos Iniciales: Señal de la Cruz, acto penitencial y canto del Gloria.",
                "Liturgia de la Palabra: Lecturas bíblicas, Salmo, Evangelio, Homilía y Credo.",
                "Liturgia de la Eucaristía: Ofrendas, Consagración, Padre Nuestro, Paz y Santa Comunión."
            ),
            guideSpeakerNameEn = "Saint Juan Diego",
            guideSpeakerNameEs = "San Juan Diego",
            guideLineEn = "When I walked miles to Mass in Mexico, my heart sang with every prayer! Even the angels—Aria the Seraph and Lumi the Cherub—worship joyfully beside us at Mass!",
            guideLineEs = "Cuando caminaba temprano a Misa en México, ¡mi corazón cantaba en cada oración! ¡Hasta los ángeles adoran con alegría junto a nosotros!",
            liveChatPromptEn = "Saint Juan Diego, can you help me remember the main parts of the Mass so I feel confident on my First Communion day?",
            liveChatPromptEs = "San Juan Diego, ¿me ayudas a recordar las partes principales de la Misa para sentirme seguro el día de mi Primera Comunión?"
        ),
        SacramentLesson(
            id = "fc_04_how_to_receive",
            track = SacramentTrack.FIRST_COMMUNION,
            stepNumber = 4,
            titleEn = "How to Receive Communion Reverently",
            titleEs = "Cómo Recibir la Comunión con Amor y Reverencia",
            scriptureRef = "1 Corinthians 11:23–26",
            summaryEn = "Practicing the simple, respectful steps makes your First Communion morning joyful, calm, and deeply meaningful.",
            summaryEs = "Practicar estos pasos sencillos hace que la mañana de tu Primera Comunión sea tranquila, alegre e inolvidable.",
            keyStepsEn = listOf(
                "Fast gently from food and drinks (water and medicine are always okay!) for 1 hour before receiving.",
                "Bow your head reverently as the person ahead of you receives.",
                "Make a throne with your hands (left palm over right palm), look at the Host, and reply clearly: 'Amen!' (meaning 'Yes, I believe!').",
                "Consume the Host immediately, make the Sign of the Cross, and return to kneel or sit in quiet thank-you prayer with Jesus."
            ),
            keyStepsEs = listOf(
                "Guarda un ayuno sencillo de comida 1 hora antes de comulgar (¡el agua y las medicinas siempre están permitidas!).",
                "Haz una pequeña inclinación de cabeza con respeto antes de pasar.",
                "Forma un trono con tus manos (izquierda sobre derecha) y responde con claridad: '¡Amén!' ('¡Sí, creo!').",
                "Comulga de inmediato, persígnate y regresa a tu lugar para agradecer a Jesús en silencio."
            ),
            guideSpeakerNameEn = "Archangel Gabriel & St. Juan Diego",
            guideSpeakerNameEs = "Arcángel Gabriel y San Juan Diego",
            guideLineEn = "Remember Saint Cyril's lovely image: 'Make your left hand a throne for your right, to welcome the King of Love!' Practice saying a clear, joyful 'Amen!'",
            guideLineEs = "Recuerda la hermosa imagen de San Cirilo: '¡Haz de tus manos un trono para recibir al Rey del Amor!' Practica decir con alegría: '¡Amén!'",
            liveChatPromptEn = "Jesus and Saint Juan Diego, can we practice the steps for walking up and receiving First Holy Communion together right now?",
            liveChatPromptEs = "Jesús y San Juan Diego, ¿podemos practicar juntos los pasos para pasar a recibir mi Primera Comunión?"
        ),
        SacramentLesson(
            id = "fc_05_prayers_and_thanksgiving",
            track = SacramentTrack.FIRST_COMMUNION,
            stepNumber = 5,
            titleEn = "Essential Prayers & After-Communion Thanksgiving",
            titleEs = "Oraciones Esenciales y Acción de Gracias",
            scriptureRef = "Matthew 6:9–13 • Psalm 34:8",
            summaryEn = "Right after receiving Jesus, you have a priceless quiet moment to talk with Him from your own heart—just like talking with your closest friend.",
            summaryEs = "Justo después de comulgar tienes un momento precioso para conversar con Jesús desde tu corazón, como con tu mejor amigo.",
            keyStepsEn = listOf(
                "Know by heart: Sign of the Cross, Our Father, Hail Mary, Glory Be, and Act of Contrition.",
                "After Communion, tell Jesus 'Thank You for coming into my heart!' and pray for your family, friends, and the whole world.",
                "Carry Jesus's kindness outside church all week long!"
            ),
            keyStepsEs = listOf(
                "Aprende de memoria: Señal de la Cruz, Padre Nuestro, Ave María, Gloria y Acto de Contrición.",
                "Después de comulgar dile a Jesús '¡Gracias por venir a mi corazón!' y pídele por tu familia y el mundo.",
                "¡Lleva la bondad de Jesús fuera del templo toda la semana!"
            ),
            guideSpeakerNameEn = "Jesus & Holy Mother Mary",
            guideSpeakerNameEs = "Jesús y Madre María",
            guideLineEn = "Your very own heartfelt words after Communion are the sweetest prayer in heaven. Say 'Jesus, I love You—help me shine Your light today!'",
            guideLineEs = "Tus propias palabras sinceras después de comulgar son la oración más dulce del cielo. Di: '¡Jesús, te amo, ayúdame a llevar tu luz hoy!'",
            liveChatPromptEn = "Jesus and Mother Mary, can you pray a short First Communion thanksgiving prayer with me right now?",
            liveChatPromptEs = "Jesús y Madre María, ¿podemos rezar juntos una oración corta de acción de gracias para la Primera Comunión?"
        ),
        SacramentLesson(
            id = "fc_06_parish_checklist",
            track = SacramentTrack.FIRST_COMMUNION,
            stepNumber = 6,
            titleEn = "Parish Registration & Family Readiness Steps",
            titleEs = "Pasos Prácticos en Tu Parroquia y Familia",
            scriptureRef = "Colossians 3:16–17",
            summaryEn = "Practical steps for families and adults preparing through a local Catholic parish or OCIA/CCD faith formation program.",
            summaryEs = "Pasos prácticos para familias y adultos que se preparan en su parroquia local o catequesis.",
            keyStepsEn = listOf(
                "Contact your local parish office (use our Local Churches tab!) to enroll in Religious Education / First Communion prep or OCIA (for teens & adults).",
                "Locate your Baptism certificate (your parish can help request a copy if needed).",
                "Attend Sunday Mass together as a family and celebrate with gratitude and humility!"
            ),
            keyStepsEs = listOf(
                "Comunícate con tu parroquia local (¡usa nuestra pestaña Iglesias Locales!) para inscribirte en catequesis de Primera Comunión o RICA.",
                "Ten a la mano tu acta de Bautismo (tu parroquia puede ayudarte a conseguir copia si hace falta).",
                "Participen juntos en la Misa dominical y celebren con gratitud y sencillez."
            ),
            guideSpeakerNameEn = "Saint Juan Diego",
            guideSpeakerNameEs = "San Juan Diego",
            guideLineEn = "Whether you are 7 years old or 70 years old, Holy Communion is a joyful homecoming! Check the Local Churches tab anytime to connect with a welcoming parish.",
            guideLineEs = "Tengas 7 años o 70, ¡la Primera Comunión es una fiesta del corazón! Usa la pestaña de Iglesias Locales cuando necesites encontrar parroquia.",
            liveChatPromptEn = "Saint Juan Diego, what practical steps should my family take with our parish to prepare for First Holy Communion?",
            liveChatPromptEs = "San Juan Diego, ¿qué pasos prácticos debemos seguir con nuestra parroquia para prepararnos para la Primera Comunión?"
        ),

        // CONFIRMATION TRACK (6 detailed steps)
        SacramentLesson(
            id = "cf_01_pentecost_spirit",
            track = SacramentTrack.CONFIRMATION,
            stepNumber = 1,
            titleEn = "Your Personal Pentecost: Sealed with the Holy Spirit",
            titleEs = "Tu Pentecostés Personal: Sellado con el Espíritu Santo",
            scriptureRef = "Acts 2:1–4 • Ephesians 1:13",
            summaryEn = "Confirmation completes the grace of Baptism. Just as the Holy Spirit filled Mary and the disciples at Pentecost with courage and joy, Confirmation strengthens you to live as an active witness of Christ's love.",
            summaryEs = "La Confirmación plenifica la gracia del Bautismo. Así como el Espíritu Santo llenó a María y los apóstoles en Pentecostés, te fortalece para vivir como testigo valiente del amor de Cristo.",
            keyStepsEn = listOf(
                "Confirmation is one of the 3 Sacraments of Christian Initiation (Baptism, Confirmation, Eucharist).",
                "You freely say 'Yes!' to the faith promised for you at Baptism.",
                "The Bishop (or delegated priest) anoints your forehead with Sacred Chrism oil—marking you permanently as Christ's ambassador of peace."
            ),
            keyStepsEs = listOf(
                "La Confirmación es uno de los 3 Sacramentos de Iniciación Cristiana (Bautismo, Confirmación y Eucaristía).",
                "Tú respondes libremente '¡Sí!' a la fe recibida en el Bautismo.",
                "El Obispo unge tu frente con el Santo Crisma, sellándote como mensajero de paz de Cristo."
            ),
            guideSpeakerNameEn = "Jesus",
            guideSpeakerNameEs = "Jesús",
            guideLineEn = "I promised never to leave you alone—My Holy Spirit dwells within you to give you courage, wisdom, and peace wherever your life leads!",
            guideLineEs = "Prometí nunca dejarte solo: ¡Mi Espíritu Santo habita en ti para darte valentía, sabiduría y paz en cada paso de tu vida!",
            liveChatPromptEn = "Lord Jesus, I am preparing for Confirmation! How does the Holy Spirit work in my everyday life after I am confirmed?",
            liveChatPromptEs = "Señor Jesús, ¡me preparo para mi Confirmación! ¿Cómo actúa el Espíritu Santo en mi vida diaria después de confirmarme?"
        ),
        SacramentLesson(
            id = "cf_02_seven_gifts",
            track = SacramentTrack.CONFIRMATION,
            stepNumber = 2,
            titleEn = "The 7 Gifts of the Holy Spirit",
            titleEs = "Los 7 Dones del Espíritu Santo",
            scriptureRef = "Isaiah 11:2–3 • CCC 1831",
            summaryEn = "Learn the seven radiant gifts strengthened in Confirmation: Wisdom, Understanding, Counsel (Right Judgment), Fortitude (Courage), Knowledge, Piety (Reverence), and Fear of the Lord (Wonder & Awe).",
            summaryEs = "Conoce los siete dones fortalecidos en la Confirmación: Sabiduría, Entendimiento, Consejo, Fortaleza, Ciencia, Piedad y Temor de Dios (Asombro reverente).",
            keyStepsEn = listOf(
                "Wisdom & Understanding: Seeing life, people, and Scripture through God's loving eyes.",
                "Counsel & Fortitude: Knowing the right path and having steady courage to stand up for kindness and truth.",
                "Knowledge, Piety & Wonder/Awe: Honoring God, caring for creation, and loving every neighbor with reverence."
            ),
            keyStepsEs = listOf(
                "Sabiduría y Entendimiento: Mirar la vida, a los demás y la Escritura con los ojos amorosos de Dios.",
                "Consejo y Fortaleza: Discernir el bien y tener valentía serena para defender la justicia y la bondad.",
                "Ciencia, Piedad y Asombro de Dios: Honrar al Señor, cuidar la creación y amar a cada prójimo."
            ),
            guideSpeakerNameEn = "Holy Mother Mary",
            guideSpeakerNameEs = "Santísima Madre María",
            guideLineEn = "At Pentecost I prayed right beside the disciples as the Spirit descended! Ask the Holy Spirit which of the seven gifts you need most this week.",
            guideLineEs = "¡En Pentecostés oré junto a los discípulos al bajar el Espíritu! Pídele hoy cuál de los siete dones necesitas más esta semana.",
            liveChatPromptEn = "Holy Mother Mary, can you help me understand the 7 Gifts of the Holy Spirit and how I can practice Fortitude and Wisdom in my daily life?",
            liveChatPromptEs = "Madre María, ¿me ayudas a comprender los 7 Dones del Espíritu Santo y cómo practicar la Fortaleza y Sabiduría cada día?"
        ),
        SacramentLesson(
            id = "cf_03_twelve_fruits",
            track = SacramentTrack.CONFIRMATION,
            stepNumber = 3,
            titleEn = "The 12 Fruits of the Holy Spirit",
            titleEs = "Los 12 Frutos del Espíritu Santo",
            scriptureRef = "Galatians 5:22–23 • CCC 1832",
            summaryEn = "When the Spirit's gifts take root in our hearts, they bloom into visible everyday fruits: Charity (Love), Joy, Peace, Patience, Kindness, Goodness, Generosity, Gentleness, Faithfulness, Modesty, Self-Control, and Chastity.",
            summaryEs = "Cuando los dones del Espíritu crecen en nosotros, florecen frutos visibles: Caridad, Alegría, Paz, Paciencia, Longanimidad, Bondad, Benignidad, Mansedumbre, Fidelidad, Modestia, Continencia y Castidad.",
            keyStepsEn = listOf(
                "People recognize the Holy Spirit not by loud arguments, but by patience, warmth, joy, and mercy.",
                "Pick one Fruit of the Spirit to practice intentionally each week during your Confirmation prep!",
                "Serve your community—feeding the hungry, welcoming outsiders, and caring for Earth."
            ),
            keyStepsEs = listOf(
                "El Espíritu Santo se reconoce no en discusiones duras, sino en la paciencia, alegría y misericordia.",
                "¡Elige un Fruto del Espíritu para practicar intencionalmente cada semana de tu preparación!",
                "Sirve a tu comunidad ayudando al necesitado, acompañando a quien está solo y cuidando la Tierra."
            ),
            guideSpeakerNameEn = "Aria the Seraph & St. Francis",
            guideSpeakerNameEs = "Aria la Serafín y San Francisco",
            guideLineEn = "Every act of patience, generosity, and peacemaking makes the fruits of the Spirit bloom like sunlit roses in the world!",
            guideLineEs = "¡Cada gesto de paciencia, generosidad y paz hace florecer los frutos del Espíritu como rosas iluminadas por el sol!",
            liveChatPromptEn = "Jesus and Mother Mary, how can I grow more Joy, Peace, and Patience—the Fruits of the Holy Spirit—as I prepare for Confirmation?",
            liveChatPromptEs = "Jesús y Madre María, ¿cómo puedo cultivar más Alegría, Paz y Paciencia—los Frutos del Espíritu—mientras me preparo para Confirmarme?"
        ),
        SacramentLesson(
            id = "cf_04_confirmation_saint_sponsor",
            track = SacramentTrack.CONFIRMATION,
            stepNumber = 4,
            titleEn = "Choosing Your Confirmation Saint Name & Sponsor",
            titleEs = "Elegir Tu Santo de Confirmación y Padrino/Madrina",
            scriptureRef = "Hebrews 12:1 • CCC 1311",
            summaryEn = "Two meaningful traditions enrich Confirmation: choosing a patron Saint whose life inspires you, and inviting a faithful Confirmed Catholic sponsor to walk beside you.",
            summaryEs = "Dos tradiciones hermosas enriquecen la Confirmación: elegir un Santo patrono que te inspire e invitar a un padrino o madrina confirmado que te acompañe en la fe.",
            keyStepsEn = listOf(
                "Explore our 365-Day Santoral tab to discover a Saint who shares your passions (music, nature, healing, justice, family, courage!).",
                "Your Sponsor should be a confirmed, practicing Catholic (at least 16 years old, not a parent) who models warmth and prayer.",
                "Share why you chose your Saint with your sponsor and ask them to pray with you!"
            ),
            keyStepsEs = listOf(
                "Explora nuestro Santoral de 365 días para descubrir un Santo afín a tus dones (música, naturaleza, sanación, justicia, familia).",
                "Tu Padrino o Madrina debe ser católico confirmado y practicante que te acompañe con ejemplo de fe y cariño.",
                "Comparte con tu padrino por qué elegiste a ese Santo y oren juntos."
            ),
            guideSpeakerNameEn = "Saint Juan Diego",
            guideSpeakerNameEs = "San Juan Diego",
            guideLineEn = "You have hundreds of heavenly friends cheering you on—from Saint Francis and Saint Cecilia to Saint Josephine Bakhita, Saint Kateri, and even humble me!",
            guideLineEs = "¡Tienes cientos de amigos en el cielo animándote—desde San Francisco y Santa Cecilia hasta Santa Bakhita, Santa Kateri o tu amigo Juan Diego!",
            liveChatPromptEn = "Saint Juan Diego, can you help me choose a Confirmation Saint Name based on my interests and strengths?",
            liveChatPromptEs = "San Juan Diego, ¿me ayudas a elegir un Santo de Confirmación según mis talentos y lo que me apasiona?"
        ),
        SacramentLesson(
            id = "cf_05_rite_of_confirmation",
            track = SacramentTrack.CONFIRMATION,
            stepNumber = 5,
            titleEn = "Inside the Rite of Confirmation (What to Expect)",
            titleEs = "El Rito de la Confirmación (Qué Esperar)",
            scriptureRef = "Acts 8:14–17 • CCC 1300",
            summaryEn = "Knowing each sacred moment of the Confirmation Mass helps you step forward with calm joy and awe.",
            summaryEs = "Conocer cada momento de la Misa de Confirmación te permitirá pasar al frente con calma, alegría y emoción.",
            keyStepsEn = listOf(
                "1. Renewal of Baptismal Promises: You answer 'I do!' aloud before the whole parish.",
                "2. Laying On of Hands: The Bishop stretches out his hands praying for the 7 Gifts of the Holy Spirit.",
                "3. Anointing with Chrism: Your sponsor places a hand on your shoulder; the Bishop traces a cross of fragrant Chrism on your forehead saying: '[Saint Name], be sealed with the Gift of the Holy Spirit.' You reply: 'Amen!'",
                "4. Sign of Peace: The Bishop says 'Peace be with you,' and you reply: 'And with your spirit!'"
            ),
            keyStepsEs = listOf(
                "1. Renovación de las Promesas Bautismales: Respondes con firmeza '¡Sí, creo!'",
                "2. Imposición de Manos: El Obispo ora pidiendo los 7 Dones del Espíritu Santo.",
                "3. Unción con el Crisma: Tu padrino coloca su mano en tu hombro; el Obispo unge tu frente diciendo: 'Recibe por esta señal el Don del Espíritu Santo'. Tú respondes: '¡Amén!'",
                "4. Saludo de Paz: El Obispo dice 'La paz esté contigo', y respondes: 'Y con tu espíritu'."
            ),
            guideSpeakerNameEn = "Jesus & Holy Mother Mary",
            guideSpeakerNameEs = "Jesús y Madre María",
            guideLineEn = "When the fragrant Chrism oil touches your forehead, remember: you are deeply loved, chosen, and sent out with heaven's peace!",
            guideLineEs = "Cuando el Crisma perfumado toque tu frente, recuerda siempre: ¡eres profundamente amado, elegido y enviado con la paz del cielo!",
            liveChatPromptEn = "Jesus and Holy Mother Mary, can we rehearse the exact words and responses of the Rite of Confirmation together?",
            liveChatPromptEs = "Jesús y Madre María, ¿podemos repasar juntos las palabras y respuestas exactas del Rito de la Confirmación?"
        ),
        SacramentLesson(
            id = "cf_06_mission_service",
            track = SacramentTrack.CONFIRMATION,
            stepNumber = 6,
            titleEn = "Living Your Mission & Parish Prep Checklist",
            titleEs = "Viviendo Tu Misión y Lista Práctica Parroquial",
            scriptureRef = "Matthew 5:14–16 • Micah 6:8",
            summaryEn = "Confirmation isn't graduation from faith—it's your joyful launch into serving others, seeking justice, and sharing compassionate light!",
            summaryEs = "La Confirmación no es una graduación de la fe—¡es el inicio alegre de tu misión de servicio, justicia y luz compasiva!",
            keyStepsEn = listOf(
                "Enroll in your parish Confirmation class (Youth Confirmation or Adult Confirmation / OCIA—check Local Churches tab!).",
                "Write a sincere letter to your Bishop or pastor sharing why you desire Confirmation.",
                "Complete a meaningful service project helping neighbors, elders, animals, or the environment.",
                "Celebrate Reconciliation before Confirmation Mass to welcome the Spirit with a refreshed heart!"
            ),
            keyStepsEs = listOf(
                "Inscríbete en el curso parroquial de Confirmación (jóvenes o adultos / RICA—mira la pestaña Iglesias Locales).",
                "Escribe una carta sincera compartiendo por qué deseas recibir la Confirmación.",
                "Realiza un proyecto de servicio ayudando a vecinos, abuelitos o cuidando el planeta.",
                "Acércate a la Reconciliación antes de tu Misa de Confirmación para recibir al Espíritu con paz."
            ),
            guideSpeakerNameEn = "Saint Juan Diego & Archangel Gabriel",
            guideSpeakerNameEs = "San Juan Diego y Arcángel Gabriel",
            guideLineEn = "You are ready to shine! Even small everyday kindnesses—listening to a lonely classmate or forgiving quickly—change the world.",
            guideLineEs = "¡Estás listo para brillar! Incluso los gestos pequeños—escuchar a quien está solo o perdonar pronto—transforman el mundo.",
            liveChatPromptEn = "Jesus, Mother Mary, and Saint Juan Diego, help me brainstorm a meaningful service project and prayer intention for my Confirmation!",
            liveChatPromptEs = "Jesús, Madre María y San Juan Diego, ¡ayúdenme a pensar en un proyecto de servicio y una intención de oración para mi Confirmación!"
        )
    ) + OfflineSacramentsExpandedData.baptismAndMarriageLessons

    val confirmationSaintIdeas: List<ConfirmationSaintSuggestion> = listOf(
        ConfirmationSaintSuggestion("St. Francis of Assisi", "San Francisco de Asís", "Peace, Animals & Creation", "Paz, Animales y Creación", "Oct 4"),
        ConfirmationSaintSuggestion("St. Cecilia", "Santa Cecilia", "Music & Singers", "Música y Cantores", "Nov 22"),
        ConfirmationSaintSuggestion("St. Juan Diego", "San Juan Diego", "Humility, Indigenous Peoples & Unity", "Humildad y Unidad", "Dec 9"),
        ConfirmationSaintSuggestion("St. Joan of Arc", "Santa Juana de Arco", "Courage & Youth Leadership", "Valentía y Jóvenes", "May 30"),
        ConfirmationSaintSuggestion("St. Carlo Acutis", "San Carlo Acutis", "Technology, Youth & the Eucharist", "Tecnología, Jóvenes y Eucaristía", "Oct 12"),
        ConfirmationSaintSuggestion("St. Josephine Bakhita", "Santa Josefina Bakhita", "Freedom, Forgiveness & Dignity", "Libertad y Perdón", "Feb 8"),
        ConfirmationSaintSuggestion("St. Luke", "San Lucas", "Doctors, Artists & Storytellers", "Médicos y Artistas", "Oct 18"),
        ConfirmationSaintSuggestion("St. Thérèse of Lisieux", "Santa Teresita de Lisieux", "The Little Way of Everyday Love", "El Caminito del Amor", "Oct 1")
    )

    val firstCommunionQuiz: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "fc_q1",
            promptEn = "What does the word 'Eucharist' mean?",
            promptEs = "¿Qué significa la palabra 'Eucaristía'?",
            optionsEn = listOf("Thanksgiving", "Long Journey", "Quiet Mountain", "Golden Crown"),
            optionsEs = listOf("Acción de Gracias", "Viaje Largo", "Montaña Silenciosa", "Corona Dorada"),
            correctIndex = 0,
            explanationEn = "Eucharist comes from the Greek 'eucharistia,' meaning joyful Thanksgiving for Jesus's gift of Himself!",
            explanationEs = "¡Eucaristía viene del griego 'eucharistia' y significa alegre Acción de Gracias por el amor de Jesús!",
            speakerNoteEn = "Jesus smiles: Every Mass is our joyful thanksgiving table together.",
            speakerNoteEs = "Jesús sonríe: Cada Misa es nuestra mesa alegre de acción de gracias."
        ),
        QuizQuestion(
            id = "fc_q2",
            promptEn = "When the minister holds up the Host and says 'The Body of Christ,' what do we reply?",
            promptEs = "Cuando el ministro dice 'El Cuerpo de Cristo', ¿qué respondemos?",
            optionsEn = listOf("Thank you very much", "Amen!", "Good morning", "Hallelujah"),
            optionsEs = listOf("Muchas gracias", "¡Amén!", "Buenos días", "Aleluya"),
            correctIndex = 1,
            explanationEn = "'Amen' means 'Yes, I truly believe!' — welcoming Jesus into our hearts.",
            explanationEs = "'Amén' significa '¡Sí, lo creo con todo mi corazón!' al recibir a Jesús.",
            speakerNoteEn = "Holy Mother Mary: Your 'Amen' echoes my 'Yes' to God with love!",
            speakerNoteEs = "Madre María: Tu 'Amén' hace eco de mi 'Sí' a Dios con amor."
        ),
        QuizQuestion(
            id = "fc_q3",
            promptEn = "At which special meal did Jesus first give us the Eucharist?",
            promptEs = "¿En qué cena especial nos dio Jesús la Eucaristía por primera vez?",
            optionsEn = listOf("Wedding at Cana", "The Last Supper", "Breakfast in Nazareth", "Picnic on Mount Tabor"),
            optionsEs = listOf("Bodas de Caná", "La Última Cena", "Desayuno en Nazaret", "Cena en el Tabor"),
            correctIndex = 1,
            explanationEn = "At the Last Supper on Holy Thursday, Jesus blessed bread and wine saying, 'Do this in memory of Me.'",
            explanationEs = "En la Última Cena el Jueves Santo, Jesús bendijo el pan y el vino diciendo: 'Hagan esto en memoria mía'.",
            speakerNoteEn = "Jesus: I longed to share that meal with My friends—and now with you!",
            speakerNoteEs = "Jesús: ¡Cuánto deseaba compartir esa cena con mis amigos y ahora contigo!"
        ),
        QuizQuestion(
            id = "fc_q4",
            promptEn = "How long is the gentle Eucharistic fast from food before receiving Holy Communion?",
            promptEs = "¿Cuánto dura el ayuno eucarístico de alimentos antes de comulgar?",
            optionsEn = listOf("24 hours", "1 hour (water & medicine are always okay!)", "6 hours", "No fast at all"),
            optionsEs = listOf("24 horas", "1 hora (¡agua y medicinas siempre se permiten!)", "6 horas", "Ningún tiempo"),
            correctIndex = 1,
            explanationEn = "Just 1 hour before receiving Communion—and water and needed medicine never break the fast!",
            explanationEs = "Solo 1 hora antes de comulgar, y ¡el agua y las medicinas nunca rompen el ayuno!",
            speakerNoteEn = "St. Juan Diego: That gentle hour helps our hearts feel excited to welcome Jesus!",
            speakerNoteEs = "San Juan Diego: ¡Esa hora suave ayuda a nuestro corazón a esperar a Jesús con alegría!"
        ),
        QuizQuestion(
            id = "fc_q5",
            promptEn = "Which joyful sacrament of God's forgiveness do we usually celebrate before First Communion?",
            promptEs = "¿Qué sacramento alegre del perdón de Dios solemos celebrar antes de la Primera Comunión?",
            optionsEn = listOf("First Reconciliation (Confession)", "Anointing of the Sick", "Holy Orders", "Matrimony"),
            optionsEs = listOf("Primera Reconciliación (Confesión)", "Unción de los Enfermos", "Orden Sacerdotal", "Matrimonio"),
            correctIndex = 0,
            explanationEn = "First Reconciliation prepares our hearts with God's gentle mercy and fresh peace!",
            explanationEs = "¡La Primera Reconciliación prepara nuestro corazón con la dulce misericordia y paz de Dios!",
            speakerNoteEn = "Jesus: Never be afraid of Reconciliation—it is a warm hug of mercy!",
            speakerNoteEs = "Jesús: Nunca temas a la Reconciliación; ¡es un abrazo cálido de misericordia!"
        )
    )

    val confirmationQuiz: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "cf_q1",
            promptEn = "Which sacred fragrant oil does the Bishop use to trace a cross on your forehead at Confirmation?",
            promptEs = "¿Qué aceite sagrado perfumado usa el Obispo para ungir tu frente en la Confirmación?",
            optionsEn = listOf("Olive Blossom", "Sacred Chrism", "Cedar Balm", "Rose Water"),
            optionsEs = listOf("Aceite de Olivo", "Santo Crisma", "Bálsamo de Cedro", "Agua de Rosas"),
            correctIndex = 1,
            explanationEn = "Sacred Chrism—consecrated olive oil blended with fragrant balsam—seals us with the Gift of the Holy Spirit!",
            explanationEs = "¡El Santo Crisma—aceite consagrado con bálsamo perfumado—nos sella con el Don del Espíritu Santo!",
            speakerNoteEn = "Holy Mother Mary: May the fragrance of Christ's love stay with you always.",
            speakerNoteEs = "Madre María: Que la fragancia del amor de Cristo permanezca siempre contigo."
        ),
        QuizQuestion(
            id = "cf_q2",
            promptEn = "How many Gifts of the Holy Spirit (from Isaiah 11) are strengthened in Confirmation?",
            promptEs = "¿Cuántos Dones del Espíritu Santo (de Isaías 11) se fortalecen en la Confirmación?",
            optionsEn = listOf("3 Gifts", "5 Gifts", "7 Gifts", "10 Gifts"),
            optionsEs = listOf("3 Dones", "5 Dones", "7 Dones", "10 Dones"),
            correctIndex = 2,
            explanationEn = "Seven Gifts: Wisdom, Understanding, Counsel, Fortitude, Knowledge, Piety, and Fear of the Lord (Wonder & Awe)!",
            explanationEs = "Siete Dones: Sabiduría, Entendimiento, Consejo, Fortaleza, Ciencia, Piedad y Temor de Dios.",
            speakerNoteEn = "Jesus: Ask the Holy Spirit for these seven gifts every morning!",
            speakerNoteEs = "Jesús: ¡Pide al Espíritu Santo estos siete dones cada mañana!"
        ),
        QuizQuestion(
            id = "cf_q3",
            promptEn = "Which biblical feast is remembered as the birthday of the Church when the Holy Spirit filled Mary and the apostles?",
            promptEs = "¿Qué fiesta bíblica recuerda el día en que el Espíritu Santo llenó a María y los apóstoles?",
            optionsEn = listOf("Pentecost", "Epiphany", "Palm Sunday", "Transfiguration"),
            optionsEs = listOf("Pentecostés", "Epifanía", "Domingo de Ramos", "Transfiguración"),
            correctIndex = 0,
            explanationEn = "Pentecost (Acts 2)—and Confirmation is often called your own personal Pentecost!",
            explanationEs = "¡Pentecostés (Hechos 2)—y la Confirmación se llama a menudo tu Pentecostés personal!",
            speakerNoteEn = "Holy Mother Mary: I prayed in the Upper Room at Pentecost, and I pray with you today!",
            speakerNoteEs = "Madre María: Yo oré en el Cenáculo en Pentecostés, ¡y oro contigo hoy!"
        ),
        QuizQuestion(
            id = "cf_q4",
            promptEn = "When the Bishop says '[Saint Name], be sealed with the Gift of the Holy Spirit,' what do you answer?",
            promptEs = "Cuando el Obispo dice 'Recibe por esta señal el Don del Espíritu Santo', ¿qué respondes?",
            optionsEn = listOf("I promise", "Amen!", "Thank you Bishop", "Peace forever"),
            optionsEs = listOf("Lo prometo", "¡Amén!", "Gracias Obispo", "Paz siempre"),
            correctIndex = 1,
            explanationEn = "You respond 'Amen!'—and when the Bishop says 'Peace be with you,' you answer 'And with your spirit!'",
            explanationEs = "Respondes '¡Amén!', y cuando el Obispo dice 'La paz esté contigo', respondes '¡Y con tu espíritu!'",
            speakerNoteEn = "St. Juan Diego: Speak your 'Amen!' with a brave, joyful smile!",
            speakerNoteEs = "San Juan Diego: ¡Di tu '¡Amén!' con una sonrisa valiente y alegre!"
        ),
        QuizQuestion(
            id = "cf_q5",
            promptEn = "Which three sacraments together make up the Sacraments of Christian Initiation?",
            promptEs = "¿Qué tres sacramentos forman los Sacramentos de la Iniciación Cristiana?",
            optionsEn = listOf(
                "Baptism, Confirmation & Eucharist",
                "Baptism, Matrimony & Confession",
                "Confirmation, Rosary & Novena",
                "Eucharist, Anointing & Baptism"
            ),
            optionsEs = listOf(
                "Bautismo, Confirmación y Eucaristía",
                "Bautismo, Matrimonio y Confesión",
                "Confirmación, Rosario y Novena",
                "Eucaristía, Unción y Bautismo"
            ),
            correctIndex = 0,
            explanationEn = "Baptism gives new life in Christ, Confirmation strengthens us with the Spirit, and Eucharist nourishes us for life!",
            explanationEs = "¡El Bautismo nos da vida nueva, la Confirmación nos fortalece con el Espíritu y la Eucaristía nos alimenta siempre!",
            speakerNoteEn = "Jesus & Mary: You are deeply loved, strengthened, and sent to bring light to the world!",
            speakerNoteEs = "Jesús y María: ¡Eres profundamente amado, fortalecido y enviado a llevar luz al mundo!"
        )
    )
}
