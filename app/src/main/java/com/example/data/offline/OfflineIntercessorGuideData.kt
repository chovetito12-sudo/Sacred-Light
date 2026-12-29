package com.example.data.offline

enum class IntercessionNeedCategory(val labelEn: String, val labelEs: String) {
    ALL("All Needs", "Todas"),
    HEALING_HEALTH("Healing & Health", "Salud y Sanación"),
    FAMILY_LOVE("Family, Marriage & Kids", "Familia y Matrimonio"),
    WORK_FINANCES("Work, Finances & Home", "Trabajo y Sustento"),
    PEACE_EMOTIONS("Peace, Anxiety & Grief", "Paz, Ansiedad y Duelo"),
    PROTECTION_GUIDANCE("Protection & Guidance", "Protección y Guía"),
    FAITH_VOCATION("Faith, Study & Vocation", "Fe, Estudio y Vocación"),
    CREATION_SERVICE("Earth, Justice & Service", "Tierra, Justicia y Servicio")
}

data class IntercessorGuideStep(
    val number: Int,
    val titleEn: String,
    val titleEs: String,
    val detailEn: String,
    val detailEs: String,
    val scriptureRef: String
)

data class IntercessionPetitionEntry(
    val id: String,
    val needTitleEn: String,
    val needTitleEs: String,
    val category: IntercessionNeedCategory,
    val patronSaintsEn: String,
    val patronSaintsEs: String,
    val feastDay: String,
    val patronageSummaryEn: String,
    val patronageSummaryEs: String,
    val whyGoToThemEn: String,
    val whyGoToThemEs: String,
    val howToPrayInstructionsEn: String,
    val howToPrayInstructionsEs: String,
    val scriptureRef: String,
    val fullPrayerEn: String,
    val fullPrayerEs: String
)

/**
 * Extensive 100% Offline Intercessors & Saints Intercession Guide:
 * - Complete How-To Guide on Becoming an Intercessor (7 detailed steps + Daily Intercessor Prayer)
 * - Complete How-To Guide on Asking Friends, Church & Saints for Intercession (6 steps + Latria/Dulia clarity)
 * - 36 Comprehensive Life Petitions & Needs Directory linked to Patron Saints in the app with full stories,
 *   instructions, Scripture references, and complete prayers (EN/ES).
 */
object OfflineIntercessorGuideData {

    val howToBeIntercessorSteps: List<IntercessorGuideStep> = listOf(
        IntercessorGuideStep(
            number = 1,
            titleEn = "Begin With Worship & Humility Before El Elyon (God Most High)",
            titleEs = "Comienza Adorando con Humildad a El Elyon (Dios Altísimo)",
            detailEn = "Intercession never starts with our own strength—it starts by remembering who God is: faithful, merciful, and sovereign. Pause for 30 seconds of quiet breath, adore God alone (Latria), and acknowledge Jesus Christ as our eternal High Priest who 'always lives to intercede for them' (Hebrews 7:25).",
            detailEs = "La intercesión nunca comienza con nuestras fuerzas, sino recordando quién es Dios: fiel, misericordioso y soberano. Respira en silencio 30 segundos, adora solo a Dios (Latría) y une tu corazón a Jesucristo, quien vive siempre para interceder.",
            scriptureRef = "Hebrews 7:25; 1 Timothy 2:1–5"
        ),
        IntercessorGuideStep(
            number = 2,
            titleEn = "Listen With Compassion to the Person's Real Need",
            titleEs = "Escucha con Compasión la Necesidad Real de la Persona",
            detailEn = "An intercessor stands in the gap with empathy rather than judgment. Ask the person (if appropriate): 'How can I pray specifically for you today?' Write down names, dates (surgeries, exams, court dates, anniversaries), and feelings—keeping every private detail strictly confidential.",
            detailEs = "Un intercesor se pone en la brecha con empatía y sin juzgar. Pregunta con ternura: «¿Cómo puedo orar específicamente por ti hoy?». Anota nombres y fechas importantes guardando siempre la discreción.",
            scriptureRef = "Galatians 6:2; Romans 12:15"
        ),
        IntercessorGuideStep(
            number = 3,
            titleEn = "Pray Scripture Directly Over Their Name",
            titleEs = "Ora la Sagrada Escritura Directamente Sobre Su Nombre",
            detailEn = "Insert the person's name into living biblical promises—for healing (Psalm 103:2–3), peace (Philippians 4:6–7), protection (Psalm 91), wisdom (James 1:5), or comfort (2 Corinthians 1:3–4). Praying God's own Word anchors intercession in truth and hope.",
            detailEs = "Incluye el nombre de la persona en promesas bíblicas vivas: sanación (Salmo 103:2–3), paz (Filipenses 4:6–7), protección (Salmo 91) o sabiduría (Santiago 1:5). Orar con la Palabra da firmeza y esperanza.",
            scriptureRef = "Isaiah 55:11; Ephesians 6:18"
        ),
        IntercessorGuideStep(
            number = 4,
            titleEn = "Unite Your Prayer With the Saints & Global Body of Christ",
            titleEs = "Une Tu Oración a los Santos y a Toda la Familia Cristiana",
            detailEn = "You never intercede alone! Invite a patron saint whose earthly life touched the same struggle to join you in lifting that person before God's throne, and invite trusted prayer partners or our app's Prayers & Writings board to say 'Amen' alongside you.",
            detailEs = "Nunca intercedes solo. Invita a un santo patrono cuya vida tocó esa misma lucha a orar contigo ante Dios, y comparte tu intención respetuosamente en la comunidad para que otros digan «Amén».",
            scriptureRef = "Matthew 18:19–20; Revelation 5:8"
        ),
        IntercessorGuideStep(
            number = 5,
            titleEn = "Offer Small Quiet Sacrifices, Fasting & Acts of Mercy",
            titleEs = "Ofrece Pequeños Sacrificios, Ayuno y Obras de Misericordia",
            detailEn = "Back up your spoken words with concrete love: fast from a distraction or snack, light a candle, deliver soup, send a gentle text, or give quietly to someone in need on behalf of the person you pray for. Prayer and charity are two wings of intercession.",
            detailEs = "Respalda tus palabras con amor concreto: renuncia a una distracción, enciende una vela, envía un mensaje cálido o realiza una obra de caridad silenciosa en favor de quien encomiendas.",
            scriptureRef = "James 2:15–17; Tobit 12:8"
        ),
        IntercessorGuideStep(
            number = 6,
            titleEn = "Persevere Faithfully & Surrender the Outcome to God's Wisdom",
            titleEs = "Persevera con Fe y Confía el Resultado a la Sabiduría de Dios",
            detailEn = "Jesus praised persistent prayer (the parable of the persistent widow, Luke 18:1). Commit to praying daily for a set rhythm—3 days, a 9-day Novena, or every morning—while peacefully ending with Jesus' words in Gethsemane: 'Not my will, but Yours be done.'",
            detailEs = "Jesús elogió la oración perseverante (Lucas 18:1). Comprométete a orar con ritmo fiel —3 días, una Novena de 9 días o cada mañana— concluyendo en paz: «Hágase Tu voluntad».",
            scriptureRef = "Luke 18:1–8; Luke 22:42"
        ),
        IntercessorGuideStep(
            number = 7,
            titleEn = "Follow Up, Celebrate Answered Prayers & Give Thanks",
            titleEs = "Da Seguimiento, Celebra las Respuestas y Da Gracias a Dios",
            detailEn = "Check back warmly with the person you prayed for—hearing 'I prayed for you this morning' already brings healing! Record answered prayers in your Prayer Journal so your faith remembers God's faithfulness during future storms.",
            detailEs = "Vuelve a preguntar con cariño por la persona; saber «hoy oré por ti» ya consuela el alma. Anota las respuestas recibidas en tu Diario de Oración para recordar siempre la fidelidad de Dios.",
            scriptureRef = "1 Thessalonians 5:16–18; Psalm 116:1–2"
        )
    )

    val howToAskForIntercessionSteps: List<IntercessorGuideStep> = listOf(
        IntercessorGuideStep(
            number = 1,
            titleEn = "Understand the Difference: Adoration (God Alone) vs. Asking Friends to Pray",
            titleEs = "Comprende la Diferencia: Adoración (Solo a Dios) vs. Pedir Oración",
            detailEn = "Asking a Christian friend on earth—or Holy Mother Mary and the Saints alive in Christ in heaven—to pray for you NEVER takes glory away from God or replaces Jesus. Worship (Latria) belongs to God alone. Asking a Saint for intercession is simply saying to an elder brother or sister in God's family: 'Please pray for me to our Father in heaven!'",
            detailEs = "Pedir a un amigo en la tierra —o a Santa María y a los Santos vivos en Cristo en el cielo— que oren por ti NUNCA quita gloria a Dios ni reemplaza a Jesús. La adoración (Latría) es solo para Dios; pedir intercesión es decir a un hermano mayor en el cielo: «¡Por favor, ora por mí ante nuestro Padre!».",
            scriptureRef = "Luke 20:38 ('God of the living'); Hebrews 12:1; Revelation 8:3–4"
        ),
        IntercessorGuideStep(
            number = 2,
            titleEn = "Name Your Intention Honestly & Specifically",
            titleEs = "Nombra Tu Intención con Sinceridad y Claridad",
            detailEn = "God and His friends do not require fancy language. Speak plainly from your heart: name the person, the medical diagnosis, the family tension, the financial bill, or the quiet fear you carry. Honesty opens the door to peace.",
            detailEs = "Dios y Sus amigos no exigen palabras complicadas. Habla con sinceridad desde el corazón: nombra a la persona, la enfermedad, el conflicto familiar, la necesidad económica o el temor que llevas.",
            scriptureRef = "Psalm 62:8; Philippians 4:6"
        ),
        IntercessorGuideStep(
            number = 3,
            titleEn = "Choose a Patron Saint Whose Life Matches Your Need (Optional & Deeply Encouraging)",
            titleEs = "Elige un Santo Patrono Cuya Vida Conecte con Tu Necesidad",
            detailEn = "Use the 36-Need Directory below! Every Saint faced real human trials—St. Peregrine survived cancer, St. Dymphna comforts anxiety, St. Joseph worked with his hands to feed his family, St. Monica wept and prayed 17 years for her son. Reading their story reminds you that holiness grows right inside ordinary struggle.",
            detailEs = "Usa el Directorio de 36 Necesidades abajo. Cada Santo vivió pruebas reales: San Peregrino padeció cáncer, Santa Dimpna consuela la ansiedad, San José trabajó para sostener su hogar, Santa Mónica oró 17 años por su hijo.",
            scriptureRef = "James 5:16 ('The prayer of a righteous person is powerful')"
        ),
        IntercessorGuideStep(
            number = 4,
            titleEn = "Ask Fellow Believers on Earth to Stand With You Too",
            titleEs = "Pide También a Hermanos en la Tierra que Oren Contigo",
            detailEn = "Don't carry heavy burdens alone! Ask your spouse, family, pastor, priest, small group, or post a safe faith-centered intercession request in Sacred Light's Community Board → Prayers & Writings tab so brothers and sisters worldwide can tap 'Amen / Praying With You.'",
            detailEs = "No cargues tus penas en soledad. Pide oración a tu familia, sacerdote, pastor o publica tu petición en la pestaña Comunidad → Oraciones y Escritos para que hermanos en todo el mundo oren contigo.",
            scriptureRef = "Matthew 18:19–20; Colossians 4:3"
        ),
        IntercessorGuideStep(
            number = 5,
            titleEn = "Address Your Request Clearly: Ask the Saint to Pray, and Ask God to Grant",
            titleEs = "Dirige Tu Súplica con Claridad: Pide al Santo que Ore, y a Dios que Conceda",
            detailEn = "A classic, biblically balanced pattern:\n1) 'Almighty God, El Elyon, I place [intention] in Your loving hands.'\n2) 'Holy [Saint Name], faithful friend of Christ, please intercede for me before the throne of Jesus.'\n3) 'Through Jesus Christ our Lord. Amen.'",
            detailEs = "Un esquema clásico y equilibrado:\n1) «Dios Todopoderoso, El Elyon, pongo [intención] en Tus manos amorosas».\n2) «Santo/a [Nombre], amigo fiel de Cristo, ruega por mí ante el trono de Jesús».\n3) «Por Jesucristo nuestro Señor. Amén».",
            scriptureRef = "John 14:13–14; Romans 15:30"
        ),
        IntercessorGuideStep(
            number = 6,
            titleEn = "Pair Intercession With Action, Gratitude & Trust",
            titleEs = "Acompaña la Intercesión con Acción, Gratitud y Confianza",
            detailEn = "While waiting for God's answer, take wise practical steps (visit doctors, apologize, study, apply for work), pray a 9-day Novena or Rosary decade for peace of heart, and remember that every sincere prayer is heard and treasured like golden incense before God.",
            detailEs = "Mientras esperas la respuesta de Dios, da pasos prácticos sabios (acudir al médico, dialogar, estudiar, trabajar), reza una Novena o un misterio del Rosario y confía en que toda oración sincera sube como incienso ante Dios.",
            scriptureRef = "Revelation 8:3–4; Proverbs 3:5–6"
        )
    )

    val intercessorConsecrationPrayerEn: String =
        "El Elyon, God Most High, Father of all mercies, I offer You my voice, my time, and my heart as a humble intercessor for my family, my neighbors, the lonely, the sick, and the whole world. Unite my small prayers with the eternal intercession of Your Son, Jesus Christ, with the maternal love of Holy Mother Mary, and with all the angels and saints in heaven. Teach me to listen without judging, to forgive quickly, to persevere in hope, and to love through concrete acts of kindness. May Your Kingdom come and Your healing peace rest upon every name I lift to You today. Through Christ our Lord. Amen."

    val intercessorConsecrationPrayerEs: String =
        "El Elyon, Dios Altísimo, Padre de toda misericordia, te ofrezco mi voz, mi tiempo y mi corazón como humilde intercesor por mi familia, mis vecinos, los enfermos, los solos y el mundo entero. Une mis pequeñas oraciones a la intercesión eterna de Tu Hijo Jesucristo, al amor maternal de Santa María y a todos los ángeles y santos del cielo. Enséñame a escuchar sin juzgar, perdonar pronto, perseverar en esperanza y amar con obras concretas. Venga Tu Reino y descanse Tu paz sobre cada nombre que hoy pongo ante Ti. Por Cristo nuestro Señor. Amén."

    private val petitionsPart1: List<IntercessionPetitionEntry> = listOf(
        IntercessionPetitionEntry(
            id = "pet_cancer_healing",
            needTitleEn = "Cancer, Tumors & Serious Illness",
            needTitleEs = "Cáncer, Tumores y Enfermedades Graves",
            category = IntercessionNeedCategory.HEALING_HEALTH,
            patronSaintsEn = "St. Peregrine Laziosi & Our Lady of Lourdes",
            patronSaintsEs = "San Peregrino Laziosi y Nuestra Señora de Lourdes",
            feastDay = "May 1 / Feb 11",
            patronageSummaryEn = "Patron of cancer patients, severe leg/bone illnesses, and miraculous bodily healing.",
            patronageSummaryEs = "Patrono de enfermos de cáncer, dolencias graves y sanación milagrosa.",
            whyGoToThemEn = "St. Peregrine developed a severe cancerous ulcer on his leg scheduled for amputation. The night before surgery he prayed before the Crucified Christ, fell asleep, and awoke completely healed! He knows firsthand the terror of a hard diagnosis.",
            whyGoToThemEs = "San Peregrino sufrió un tumor canceroso en la pierna a punto de ser amputada. La noche antes de la cirugía oró ante Cristo crucificado y despertó completamente sano. Comprende de cerca el miedo de un diagnóstico difícil.",
            howToPrayInstructionsEn = "1. Place your hand gently over the affected area or hold the person's hand. 2. Read Psalm 103:2–4 aloud. 3. Pray this prayer daily for 9 days alongside all recommended medical care.",
            howToPrayInstructionsEs = "1. Coloca tu mano suavemente con fe o toma la mano del enfermo. 2. Lee el Salmo 103:2–4. 3. Reza esta oración durante 9 días junto con el cuidado médico.",
            scriptureRef = "Psalm 103:2–3; Jeremiah 17:14; James 5:14–15",
            fullPrayerEn = "O loving God, Yahweh Rapha our Healer, You restored Your servant St. Peregrine from cancer when human hope seemed lost. Through the intercession of St. Peregrine and Our Lady of Lourdes, pour Your healing grace upon [Name]. Guide every doctor and nurse, shrink every malignant cell, ease all pain, and wrap their body and spirit in peace and strength. We trust our lives into Your merciful hands, through Jesus Christ our Lord. Amen.",
            fullPrayerEs = "Dios amoroso, Yahveh Rafa nuestro Sanador, Tú sanaste del cáncer a Tu siervo San Peregrino cuando parecía no haber esperanza humana. Por intercesión de San Peregrino y Nuestra Señora de Lourdes, derrama Tu gracia sanadora sobre [Nombre]. Guía a cada médico, alivia todo dolor y envuelve su cuerpo y espíritu en paz y fortaleza. Por Jesucristo nuestro Señor. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_impossible_desperate",
            needTitleEn = "Desperate, Urgent & Impossible Causes",
            needTitleEs = "Causas Imposibles, Urgentes y Desesperadas",
            category = IntercessionNeedCategory.PROTECTION_GUIDANCE,
            patronSaintsEn = "St. Jude Thaddeus & St. Rita of Cascia",
            patronSaintsEs = "San Judas Tadeo y Santa Rita de Casia",
            feastDay = "Oct 28 / May 22",
            patronageSummaryEn = "Patrons of hopeless cases, urgent emergencies, broken marriages, and seemingly impossible situations.",
            patronageSummaryEs = "Patronos de casos imposibles, emergencias urgentes y reconciliaciones difíciles.",
            whyGoToThemEn = "St. Jude—Apostle and cousin of Jesus—wrote a fearless letter urging believers to keep hope alive in dark hours. St. Rita endured an abusive marriage, lost her husband and sons, forgave her husband's killers, and received a miraculous blooming rose in winter before entering religious life.",
            whyGoToThemEs = "San Judas Tadeo, apóstol de Jesús, alentó a perseverar en tiempos oscuros. Santa Rita superó un matrimonio difícil, perdonó a los asesinos de su esposo y recibió rosas milagrosas en pleno invierno.",
            howToPrayInstructionsEn = "1. Speak your seemingly impossible burden aloud without hiding a single fear. 2. Ask St. Jude and St. Rita to walk beside you for 9 days (Novena). 3. Promise to share hope with someone else who feels stuck.",
            howToPrayInstructionsEs = "1. Nombra en voz alta tu situación sin ocultar ningún temor. 2. Pide a San Judas y Santa Rita acompañarte 9 días. 3. Comprométete a llevar esperanza a alguien más.",
            scriptureRef = "Luke 1:37 ('Nothing will be impossible with God'); Jude 1:20–21",
            fullPrayerEn = "Most faithful God, for whom nothing is impossible, I bring this overwhelming burden of [state need] to Your throne of mercy. Glorious Apostle St. Jude Thaddeus and courageous St. Rita of Cascia, helpers in hopeless hours, pray earnestly for me today. Obtain for me visible relief, wise doors opening where walls stand now, and unshakable trust in Christ's victory. Through Jesus Christ our Lord. Amen.",
            fullPrayerEs = "Dios fidelísimo, para quien nada es imposible, presento esta carga urgente de [nombrar necesidad] ante Tu trono de misericordia. Glorioso Apóstol San Judas Tadeo y valiente Santa Rita de Casia, auxilio en horas desesperadas, rueguen por mí hoy. Alcáncenme alivio visible, caminos abiertos y confianza firme en Cristo. Por Jesucristo nuestro Señor. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_anxiety_mental_health",
            needTitleEn = "Anxiety, Depression, Stress & Mental Health",
            needTitleEs = "Ansiedad, Depresión, Estrés y Salud Mental",
            category = IntercessionNeedCategory.PEACE_EMOTIONS,
            patronSaintsEn = "St. Dymphna & St. Benedict Joseph Labre",
            patronSaintsEs = "Santa Dimpna y San Benito José Labre",
            feastDay = "May 15 / Apr 16",
            patronageSummaryEn = "Patrons of emotional healing, anxiety, depression, trauma recovery, and mental health caregivers.",
            patronageSummaryEs = "Patronos de la paz mental, ansiedad, depresión, sanación de traumas y terapeutas.",
            whyGoToThemEn = "After St. Dymphna's martyrdom in Geel, Belgium, her shrine became the world's oldest compassionate family-care community for people with mental illness—proving for 700+ years that people struggling emotionally deserve warmth, dignity, and home.",
            whyGoToThemEs = "Tras el martirio de Santa Dimpna en Geel, Bélgica, su santuario se convirtió en el hogar comunitario más antiguo del mundo para acoger con dignidad y amor a personas con sufrimiento emocional y mental.",
            howToPrayInstructionsEn = "1. Slow your breathing: inhale 4 seconds ('Jesus is with me'), exhale 6 seconds ('I release my fear'). 2. Pray this gently aloud. 3. Reach out to a counselor, doctor, or loved one—God heals through both grace and care.",
            howToPrayInstructionsEs = "1. Respira despacio: inhala 4 segundos («Jesús está conmigo»), exhala 6 («Entrego mi miedo»). 2. Reza con calma. 3. Apóyate también en familia, médicos o consejeros.",
            scriptureRef = "Philippians 4:6–7; 1 Peter 5:7; Matthew 11:28–30",
            fullPrayerEn = "Lord Jesus, Prince of Peace, quiet the storm racing through my thoughts and chest. Gentle St. Dymphna, friend of every troubled mind and tender heart, intercede for me before God. Lift heavy shadows of anxiety and depression, restore restful sleep, guide wise counselors and loved ones to my side, and anchor my soul in the certainty that I am deeply loved. Amen.",
            fullPrayerEs = "Señor Jesús, Príncipe de Paz, calma la tormenta en mis pensamientos y mi pecho. Tierna Santa Dimpna, amiga de toda mente afligida, intercede por mí ante Dios. Disipa las sombras de ansiedad y tristeza, regálame descanso sereno, guía a quienes me cuidan y recuérdame siempre que soy profundamente amado. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_work_employment_finances",
            needTitleEn = "Employment, Career, Honest Provision & Financial Relief",
            needTitleEs = "Empleo, Trabajo Digno, Finanzas y Sustento del Hogar",
            category = IntercessionNeedCategory.WORK_FINANCES,
            patronSaintsEn = "St. Joseph the Worker & St. Cajetan",
            patronSaintsEs = "San José Obrero y San Cayetano",
            feastDay = "May 1 / Aug 7",
            patronageSummaryEn = "Patrons of workers, job seekers, breadwinners, families in financial strain, and daily bread.",
            patronageSummaryEs = "Patronos del pan y del trabajo, familias necesitadas y provisión honesta.",
            whyGoToThemEn = "St. Joseph was a skilled carpenter who worked with calloused hands—and even fled as a refugee into Egypt—to protect and feed Mary and Jesus. St. Cajetan founded interest-free community banks ('Monti di Pietà') to rescue poor families from predatory debt.",
            whyGoToThemEs = "San José trabajó con sus manos como carpintero e incluso migró para proteger y sostener a María y Jesús. San Cayetano fundó ayudas solidarias para rescatar a familias humildes de deudas injustas.",
            howToPrayInstructionsEn = "1. Lay your resume, work tools, or monthly budget before God in trust. 2. Pray this every morning before applying for jobs or starting work. 3. Thank God in advance as Yahweh Jireh ('The LORD Will Provide').",
            howToPrayInstructionsEs = "1. Encomienda tus herramientas, currículo o presupuesto familiar a Dios. 2. Reza cada mañana antes de buscar empleo o iniciar tu jornada. 3. Agradece a Yahveh Jireh («El Señor Proveerá»).",
            scriptureRef = "Philippians 4:19; Psalm 90:17; Matthew 6:11",
            fullPrayerEn = "Yahweh Jireh, Provider of every good gift, You know the bills, responsibilities, and hopes weighing on my family. St. Joseph the Worker and St. Cajetan, faithful stewards of daily bread, intercede for us today. Open the right door to honest, dignified, well-compensated work; grant us wisdom to manage what we have; and bless the labor of our hands so we may care for our home and share generously with others. Through Christ our Lord. Amen.",
            fullPrayerEs = "Yahveh Jireh, Proveedor de todo bien, Tú conoces las cuentas y anhelos de mi familia. San José Obrero y San Cayetano, intercesores del pan y el trabajo, rueguen por nosotros hoy. Abran la puerta a un empleo digno y justo, dennos sabiduría para administrar nuestros bienes y bendigan la obra de nuestras manos. Por Cristo nuestro Señor. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_lost_items_guidance",
            needTitleEn = "Lost Items, Lost Peace, Clarity & Finding the Way",
            needTitleEs = "Objetos Perdidos, Claridad y Encontrar el Camino",
            category = IntercessionNeedCategory.PROTECTION_GUIDANCE,
            patronSaintsEn = "St. Anthony of Padua",
            patronSaintsEs = "San Antonio de Padua",
            feastDay = "June 13",
            patronageSummaryEn = "Patron of lost items, lost people, missing peace, clarity of Scripture, and the poor.",
            patronageSummaryEs = "Patrono de las cosas perdidas, la paz extraviada, el estudio bíblico y los pobres.",
            whyGoToThemEn = "When a novice took St. Anthony's cherished handwritten Psalms notebook without permission, Anthony prayed earnestly—and the young man felt moved in conscience to return it safely! Beyond keys and documents, St. Anthony helps us recover lost hope and lost faith.",
            whyGoToThemEs = "Cuando un novicio se llevó sin permiso el preciado cuaderno de Salmos de San Antonio, él oró con fervor y el cuaderno fue devuelto sano y salvo. Más allá de objetos, ayuda a recuperar la paz y la fe extraviadas.",
            howToPrayInstructionsEn = "1. Pause rushing and take one calm breath so panic fades. 2. Pray to God asking St. Anthony's intercession. 3. Give a small coin or kindness to someone in need in gratitude ('St. Anthony's Bread').",
            howToPrayInstructionsEs = "1. Detén la prisa y respira en calma. 2. Ora a Dios pidiendo la intercesión de San Antonio. 3. Comparte un gesto de caridad con alguien necesitado en gratitud.",
            scriptureRef = "Luke 15:8–10; Proverbs 3:5–6",
            fullPrayerEn = "Merciful God, nothing is hidden from Your loving eyes. Dear St. Anthony of Padua, kind helper of the poor and finder of what is lost, pray for me now as I search for [item / clarity / peace]. Calm my mind, guide my steps to what is missing, and above all help me never lose sight of Jesus Christ my greatest treasure. Amen.",
            fullPrayerEs = "Dios misericordioso, nada se oculta a Tus ojos amorosos. Querido San Antonio de Padua, amigo de los pobres y hallador de lo perdido, ruega por mí mientras busco [objeto / claridad / paz]. Serena mi mente, guía mis pasos y ayúdame sobre todo a no perder nunca de vista a Jesucristo. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_marriage_family_peace",
            needTitleEn = "Marriage Healing, Family Unity & Untying Knots",
            needTitleEs = "Sanación del Matrimonio, Unidad Familiar y Desatar Nudos",
            category = IntercessionNeedCategory.FAMILY_LOVE,
            patronSaintsEn = "Mary Undoer of Knots, Sts. Louis & Zélie Martin, & St. Joseph",
            patronSaintsEs = "María Desatadora de Nudos, Santos Luis y Celia Martin y San José",
            feastDay = "July 12 / Sept 28",
            patronageSummaryEn = "Patrons of married couples, tangled family conflicts, parents, and peaceful homes.",
            patronageSummaryEs = "Patronos de los matrimonios, conflictos familiares enredados, padres y hogares en paz.",
            whyGoToThemEn = "Sts. Louis and Zélie Martin raised St. Thérèse amid business stress, grief, and daily parenting while writing tender love letters to one another. Mary, Undoer of Knots, inspired by St. Irenaeus's 2nd-century teaching, gently untangles misunderstandings without snapping the threads of love.",
            whyGoToThemEs = "Los Santos Luis y Celia Martin criaron a Santa Teresita entre trabajo y pruebas escribiéndose cartas llenas de amor. María Desatadora de Nudos deshace con delicadeza los enredos familiares sin romper los lazos.",
            howToPrayInstructionsEn = "1. Hold hands if possible—or pray quietly for your spouse/family if separated. 2. Release blame and ask for humility first. 3. Pray together before sleep.",
            howToPrayInstructionsEs = "1. Tómense de la mano si es posible, o intercede en silencio con humildad. 2. Suelta el rencor antes de pedir cambios. 3. Oren juntos antes de descansar.",
            scriptureRef = "Colossians 3:12–15; 1 Corinthians 13:4–7",
            fullPrayerEn = "Heavenly Father, Author of marriage and family, pour fresh tenderness, patience, and honest communication into our home. Holy Mother Mary, Undoer of Knots, and Sts. Louis and Zélie Martin, intercede for us. Untangle every knot of pride, hurt, or misunderstanding between us; renew our covenant of love; and make our home a gentle refuge of laughter, forgiveness, and grace. Through Christ our Lord. Amen.",
            fullPrayerEs = "Padre Celestial, Autor del matrimonio y la familia, derrama nueva ternura, paciencia y diálogo sincero en nuestro hogar. Santa María Desatadora de Nudos y Santos Luis y Celia Martin, intercedan por nosotros. Desaten todo nudo de orgullo o herida, renueven nuestro amor y hagan de nuestra casa un refugio de perdón y alegría. Por Cristo nuestro Señor. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_mothers_pregnancy_children",
            needTitleEn = "Expectant Mothers, Safe Childbirth, Fertility & Children",
            needTitleEs = "Madres Embarazadas, Parto Seguro, Fertilidad e Hijos",
            category = IntercessionNeedCategory.FAMILY_LOVE,
            patronSaintsEn = "St. Gerard Majella, St. Gianna Beretta Molla & Our Lady of Guadalupe",
            patronSaintsEs = "San Gerardo Mayela, Santa Gianna Beretta Molla y Virgen de Guadalupe",
            feastDay = "Oct 16 / Apr 28 / Dec 12",
            patronageSummaryEn = "Patrons of mothers, unborn babies, safe delivery, couples hoping for children, and pediatricians.",
            patronageSummaryEs = "Patronos de madres, bebés por nacer, partos seguros y parejas que anhelan hijos.",
            whyGoToThemEn = "Our Lady of Guadalupe appeared wearing the Indigenous maternity ribbon (cinta), blessing every expectant mother. St. Gianna was a joyful Italian mother and pediatrician who cherished her children heroically; St. Gerard's handkerchief miraculously saved a mother in dangerous labor.",
            whyGoToThemEs = "La Virgen de Guadalupe apareció con la cinta indígena de maternidad bendiciendo toda nueva vida. Santa Gianna fue pediatra y madre entregada, y San Gerardo intercedió milagrosamente por madres en peligro.",
            howToPrayInstructionsEn = "1. Place a hand gently in blessing over mother and baby (or pray together as a couple). 2. Read Psalm 139:13–16. 3. Pray with calm confidence in God's protective tenderness.",
            howToPrayInstructionsEs = "1. Bendice con ternura a la madre y al bebé (o recen juntos como pareja). 2. Lean el Salmo 139:13–16. 3. Confíen en el cuidado tierno de Dios.",
            scriptureRef = "Psalm 139:13–16; Luke 1:41–45",
            fullPrayerEn = "Creator of every heartbeat, El Shaddai, You knit every child together in love. Through the maternal care of Our Lady of Guadalupe and the intercession of St. Gerard Majella and St. Gianna Beretta Molla, guard [Name] and every precious child. Grant safe pregnancy, gentle childbirth, healthy growth, and wise, joyful parents filled with Your peace. Through Jesus Christ our Lord. Amen.",
            fullPrayerEs = "Creador de cada latido, El Shaddai, Tú tejes cada vida con amor. Por el cuidado maternal de la Virgen de Guadalupe y la intercesión de San Gerardo Mayela y Santa Gianna, protege a [Nombre] y a cada niño. Concede salud, parto seguro, alegría y sabiduría a los padres. Por Jesucristo nuestro Señor. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_wayward_loved_ones",
            needTitleEn = "Conversion, Healing & Return of Wayward Loved Ones",
            needTitleEs = "Conversión, Regreso y Bienestar de Hijos y Seres Queridos",
            category = IntercessionNeedCategory.FAMILY_LOVE,
            patronSaintsEn = "St. Monica & St. Augustine",
            patronSaintsEs = "Santa Mónica y San Agustín",
            feastDay = "Aug 27 / Aug 28",
            patronageSummaryEn = "Patrons of worried parents, prodigal children, patient prayer, and hearts seeking truth.",
            patronageSummaryEs = "Patronos de padres preocupados, hijos alejados, oración paciente y corazones que buscan la verdad.",
            whyGoToThemEn = "St. Monica prayed faithfully with tears for 17 long years while her brilliant son Augustine wandered far from God. A wise bishop told her: 'It is impossible that the child of so many tears should perish.' Augustine not only returned—he became one of history's greatest saints!",
            whyGoToThemEs = "Santa Mónica oró con paciencia durante 17 años por su hijo Agustín cuando andaba perdido. Un obispo le aseguró: «Es imposible que se pierda el hijo de tantas lágrimas». Agustín regresó y llegó a ser gran santo.",
            howToPrayInstructionsEn = "1. Speak more to God about your loved one than lecturing them. 2. Show warm unconditional love whenever they visit or call. 3. Pray St. Monica's prayer daily with patient hope.",
            howToPrayInstructionsEs = "1. Habla más a Dios sobre tu ser querido que reprochándole. 2. Recíbelo siempre con cariño sincero. 3. Ora cada día con la paciencia esperanzada de Santa Mónica.",
            scriptureRef = "Luke 15:20 (The Prodigal Son); Jeremiah 31:16–17",
            fullPrayerEn = "Patient Father of the Prodigal Son, You love [Name] even more deeply than I do. Faithful St. Monica and St. Augustine, who know the ache of waiting and the joy of coming home, intercede for [Name] today. Surround them with true friends, awaken a thirst for goodness and truth in their heart, keep them safe from harm, and lead them gently into the embrace of Your love. Amen.",
            fullPrayerEs = "Padre paciente del Hijo Pródigo, Tú amas a [Nombre] aún más que yo. Fiel Santa Mónica y San Agustín, que conocen la espera y la alegría del regreso, intercedan hoy por [Nombre]. Rodéenlo de buenos amigos, despierten sed de verdad en su corazón, guárdenlo de todo peligro y condúzcanlo a Tu abrazo de amor. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_students_exams_wisdom",
            needTitleEn = "Students, Exams, Learning & Wise Decisions",
            needTitleEs = "Estudiantes, Exámenes, Aprendizaje y Decisiones Sabias",
            category = IntercessionNeedCategory.FAITH_VOCATION,
            patronSaintsEn = "St. Thomas Aquinas & St. Joseph of Cupertino",
            patronSaintsEs = "Santo Tomás de Aquino y San José de Cupertino",
            feastDay = "Jan 28 / Sept 18",
            patronageSummaryEn = "Patrons of students, universities, test-takers, struggling learners, and clear thinking.",
            patronageSummaryEs = "Patronos de estudiantes, exámenes difíciles, universidades y claridad mental.",
            whyGoToThemEn = "St. Thomas Aquinas combined towering intellect with deep humility—always praying before studying. St. Joseph of Cupertino struggled terribly with exams and memory, yet God guided him gently through his oral exam—making him the beloved friend of every nervous student!",
            whyGoToThemEs = "Santo Tomás de Aquino oraba siempre antes de estudiar. San José de Cupertino batallaba mucho con sus exámenes y memoria, pero Dios lo auxilió maravillosamente; por eso es amigo inseparable de todo estudiante nervioso.",
            howToPrayInstructionsEn = "1. Study diligently first—God blesses faithful preparation! 2. Sleep well the night before. 3. Pray this calm prayer right before opening your books or exam paper.",
            howToPrayInstructionsEs = "1. Estudia con dedicación: Dios bendice el esfuerzo honesto. 2. Descansa bien la noche anterior. 3. Reza esta oración antes de estudiar o iniciar tu examen.",
            scriptureRef = "James 1:5; Proverbs 2:6",
            fullPrayerEn = "Ineffable Creator, Source of all true wisdom, grant me a keen mind, a retentive memory, calm focus, and clarity of expression. St. Thomas Aquinas and St. Joseph of Cupertino, pray for me as I study and take my exam. Help me recall what I have learned, answer truthfully and peacefully, and use my education to serve God and bless my community. Through Christ our Lord. Amen.",
            fullPrayerEs = "Creador inefable, Fuente de toda sabiduría, concédeme mente clara, buena memoria, serenidad y facilidad para expresarme. Santo Tomás de Aquino y San José de Cupertino, rueguen por mí al estudiar y presentar mi examen. Ayúdenme a recordar lo aprendido con paz y usar mi formación para servir con amor. Por Cristo nuestro Señor. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_addiction_recovery",
            needTitleEn = "Addiction Recovery, Sobriety & Breaking Bad Habits",
            needTitleEs = "Recuperación de Adicciones, Sobriedad y Libertad Interior",
            category = IntercessionNeedCategory.HEALING_HEALTH,
            patronSaintsEn = "Venerable Matt Talbot & St. Maximilian Kolbe",
            patronSaintsEs = "Venerable Matt Talbot y San Maximiliano Kolbe",
            feastDay = "June 19 / Aug 14",
            patronageSummaryEn = "Patrons of men and women fighting alcohol, drug, digital, or compulsive addictions.",
            patronageSummaryEs = "Patronos de quienes luchan por vencer adicciones y recuperar la libertad del alma.",
            whyGoToThemEn = "Matt Talbot was a Dublin laborer trapped in severe alcoholism from age 12 until 28. When friends wouldn't buy him a drink one day, he took a pledge—just three months at a time—attended daily prayer, stayed sober 40 years, and gave his wages to the poor!",
            whyGoToThemEs = "Matt Talbot fue un trabajador atrapado en el alcoholismo desde los 12 hasta los 28 años. Con gracia, oración diaria y pequeños pasos de sobriedad, vivió libre 40 años ayudando a los pobres.",
            howToPrayInstructionsEn = "1. Take recovery ONE day (or one hour) at a time—never give up after a stumble. 2. Connect with a support group, sponsor, or healthcare helper. 3. Pray this prayer every morning and whenever cravings strike.",
            howToPrayInstructionsEs = "1. Vive la recuperación UN día a la vez sin rendirte jamás. 2. Apóyate en comunidad, familia y profesionales. 3. Reza esta oración cada mañana y ante cualquier tentación.",
            scriptureRef = "John 8:36; 1 Corinthians 10:13; Philippians 4:13",
            fullPrayerEn = "Merciful Jesus, Liberator of captives, I cannot break this chain alone, so I place today's sobriety into Your strong hands. Venerable Matt Talbot and St. Maximilian Kolbe, walk beside [Name / me] hour by hour. Strengthen our resolve when cravings come, surround us with honest fellowship, heal the deeper pain beneath this habit, and lead us into lasting freedom and joy. Amen.",
            fullPrayerEs = "Jesús misericordioso, Libertador de los cautivos, solo no puedo romper esta cadena; pongo mi sobriedad de hoy en Tus manos fuertes. Venerable Matt Talbot y San Maximiliano Kolbe, caminen junto a [Nombre / mí] hora tras hora. Fortalezcan nuestra voluntad, sanen la herida profunda y llévennos a la libertad verdadera. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_safe_travel",
            needTitleEn = "Safe Travel, Drivers, Pilots & Journeys",
            needTitleEs = "Viajes Seguros, Conductores, Pilotos y Caminantes",
            category = IntercessionNeedCategory.PROTECTION_GUIDANCE,
            patronSaintsEn = "St. Christopher & St. Raphael the Archangel",
            patronSaintsEs = "San Cristóbal y San Rafael Arcángel",
            feastDay = "July 25 / Sept 29",
            patronageSummaryEn = "Patrons of travelers, motorists, sailors, pilots, commuters, and pilgrims.",
            patronageSummaryEs = "Patronos de viajeros, choferes, migrantes, pilotos y peregrinos.",
            whyGoToThemEn = "St. Christopher ('Christ-bearer') carried travelers safely across a dangerous raging river—until one night he carried the Christ Child himself! Archangel Raphael ('God Heals') walked step-by-step beside young Tobias through an entire perilous journey until he returned home safely.",
            whyGoToThemEs = "San Cristóbal («portador de Cristo») cruzaba viajeros por un río peligroso hasta cargar al mismo Niño Jesús. El Arcángel Rafael acompañó paso a paso al joven Tobías hasta devolverlo sano a casa.",
            howToPrayInstructionsEn = "1. Before starting the engine or boarding, pause 10 seconds together. 2. Pray Psalm 121:8 ('The LORD will guard your going out and your coming in'). 3. Drive patiently and kindly.",
            howToPrayInstructionsEs = "1. Antes de encender el vehículo o abordar, hagan una pausa de 10 segundos. 2. Reciten el Salmo 121:8. 3. Conduzcan con prudencia y serenidad.",
            scriptureRef = "Psalm 121:7–8; Tobit 5:16",
            fullPrayerEn = "God of every road, sea, and sky, watch over us on this journey. St. Christopher and Archangel St. Raphael, companions of travelers, intercede for our safe passage. Keep our minds alert, guard every driver and passenger around us, protect us from storms and accidents, and bring us joyfully to our destination and safely home again. Through Christ our Lord. Amen.",
            fullPrayerEs = "Dios de todo camino, mar y cielo, vela por nosotros en este viaje. San Cristóbal y San Rafael Arcángel, compañeros de los caminantes, intercedan por nuestra seguridad. Mantengan alerta nuestra mente, protejan a todos en el camino y llévennos sanos y alegres a nuestro destino. Por Cristo nuestro Señor. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_grief_bereavement",
            needTitleEn = "Grief, Loss of a Loved One & Comfort for the Bereaved",
            needTitleEs = "Duelo, Pérdida de un Ser Querido y Consuelo",
            category = IntercessionNeedCategory.PEACE_EMOTIONS,
            patronSaintsEn = "Our Lady of Sorrows, St. Elizabeth Ann Seton & St. Martha",
            patronSaintsEs = "Nuestra Señora de los Dolores, Santa Isabel Ana Seton y Santa Marta",
            feastDay = "Sept 15 / Jan 4 / July 29",
            patronageSummaryEn = "Patrons of widows, grieving parents, broken hearts, and hope in the Resurrection.",
            patronageSummaryEs = "Patronos de viudas, familias en luto, corazones rotos y esperanza en la Resurrección.",
            whyGoToThemEn = "Jesus wept openly at the tomb of his friend Lazarus alongside Martha and Mary. Holy Mother Mary stood beneath the Cross holding her dead Son, and St. Elizabeth Ann Seton buried her beloved husband and two daughters—they understand tears without rushing your grief.",
            whyGoToThemEs = "Jesús lloró ante la tumba de Lázaro junto a Marta y María. La Virgen María sostuvo a Su Hijo al pie de la Cruz y Santa Isabel Ana Seton sufrió la pérdida de su esposo e hijas: acompañan tu llanto con ternura.",
            howToPrayInstructionsEn = "1. Give yourself full permission to cry and speak your loved one's name aloud. 2. Light a candle in loving memory. 3. Read John 11:25–35 and rest in God's embrace.",
            howToPrayInstructionsEs = "1. Permítete llorar y nombrar a tu ser querido con amor. 2. Enciende una vela en su memoria. 3. Lee Juan 11:25–35 y descansa en el abrazo de Dios.",
            scriptureRef = "Psalm 34:18; John 11:25, 35; Revelation 21:4",
            fullPrayerEn = "Lord Jesus, You wept beside the tomb of Lazarus and promised to wipe away every tear. Hold [Deceased Name] forever in Your radiant peace. Tender Mother of Sorrows, St. Martha, and St. Elizabeth Ann Seton, sit quietly beside us in our grief. Comfort our aching hearts, preserve every precious memory in gratitude, and strengthen our hope until the joyful day we are reunited in heaven. Amen.",
            fullPrayerEs = "Señor Jesús, Tú lloraste junto a la tumba de Lázaro y prometiste enjugar toda lágrima. Recibe a [Nombre] en Tu paz radiante. Madre Dolorosa, Santa Marta y Santa Isabel Ana Seton, acompáñennos en nuestro duelo. Consuelen nuestro corazón herido y fortalezcan nuestra esperanza hasta el reencuentro eterno. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_spiritual_protection",
            needTitleEn = "Protection From Evil, Fear, Temptation & Spiritual Warfare",
            needTitleEs = "Protección Contra el Mal, Temor y Tentaciones",
            category = IntercessionNeedCategory.PROTECTION_GUIDANCE,
            patronSaintsEn = "St. Michael the Archangel, St. Benedict & Guardian Angels",
            patronSaintsEs = "San Miguel Arcángel, San Benito y Ángeles Custodios",
            feastDay = "Sept 29 / July 11 / Oct 2",
            patronageSummaryEn = "Patrons of spiritual defense, courage, peaceful homes, and protection against darkness.",
            patronageSummaryEs = "Patronos de defensa espiritual, valentía, hogares protegidos y victoria sobre la oscuridad.",
            whyGoToThemEn = "Michael's very name means 'Who is like God?'—reminding us that darkness has zero power over El Elyon! St. Benedict overcame jealousy, temptation, and even poison with the Sign of the Cross and serene monastic peace.",
            whyGoToThemEs = "El nombre de Miguel significa «¿Quién como Dios?», recordándonos que la oscuridad no tiene poder ante El Elyon. San Benito venció tentaciones y peligros con la señal de la Cruz y paz interior.",
            howToPrayInstructionsEn = "1. Read Psalm 91 aloud in your home. 2. Pray the Prayer to St. Michael calmly—without fear, standing in Christ's light. 3. Fill your mind afterward with gratitude and sacred music.",
            howToPrayInstructionsEs = "1. Lee el Salmo 91 en voz alta en tu hogar. 2. Reza a San Miguel con serenidad, confiando en la luz de Cristo. 3. Llena tu mente de gratitud y música sagrada.",
            scriptureRef = "Psalm 91:1–11; Ephesians 6:10–18; Revelation 12:7–11",
            fullPrayerEn = "El Elyon, God Most High, You are our fortress and shield. St. Michael the Archangel, defend us in battle; be our protection against every malice and snare of darkness. St. Benedict and our holy Guardian Angels, stand watch over our home, our sleep, and our loved ones. May the Cross of Christ be our light and peace forever. Amen.",
            fullPrayerEs = "El Elyon, Dios Altísimo, Tú eres nuestra fortaleza y escudo. San Miguel Arcángel, defiéndenos en la lucha y protégenos de toda acechanza del mal. San Benito y nuestros Ángeles Custodios, velen por nuestro hogar, nuestro descanso y nuestros seres queridos. Que la Cruz de Cristo sea nuestra luz y paz por siempre. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_earth_animals_nature",
            needTitleEn = "Animals, Pets, Creation Care & Environmental Healing",
            needTitleEs = "Animales, Mascotas, Cuidado de la Tierra y la Creación",
            category = IntercessionNeedCategory.CREATION_SERVICE,
            patronSaintsEn = "St. Francis of Assisi & St. Kateri Tekakwitha",
            patronSaintsEs = "San Francisco de Asís y Santa Kateri Tekakwitha",
            feastDay = "Oct 4 / July 14",
            patronageSummaryEn = "Patrons of ecology, animals, pets, forests, Indigenous peoples, and harmony with God's Earth.",
            patronageSummaryEs = "Patronos de la ecología, animales, mascotas, bosques y armonía con la Tierra de Dios.",
            whyGoToThemEn = "St. Francis sang the Canticle of Brother Sun and Sister Moon, rescued trapped doves, and made peace with the wolf of Gubbio. St. Kateri Tekakwitha—the 'Lily of the Mohawks'—prayed amidst forest rivers and carved crosses on trees to honor the Creator in nature.",
            whyGoToThemEs = "San Francisco compuso el Cántico de las Criaturas y cuidó con ternura a aves y animales. Santa Kateri Tekakwitha, «Lirio de los Mohawks», adoró al Creador entre bosques y ríos.",
            howToPrayInstructionsEn = "1. Step outdoors if possible, or place a gentle hand on your pet. 2. Thank God for air, water, soil, and living creatures. 3. Commit to one simple act of Earth care today.",
            howToPrayInstructionsEs = "1. Mira la naturaleza o acaricia con ternura a tu mascota. 2. Agradece a Dios el agua, el aire y cada criatura. 3. Realiza hoy una acción sencilla de cuidado ambiental.",
            scriptureRef = "Psalm 104:24; Matthew 10:29; Genesis 2:15",
            fullPrayerEn = "Creator of heaven and earth, not even a sparrow falls outside Your loving notice. St. Francis of Assisi and St. Kateri Tekakwitha, friends of every creature, intercede for our hurting planet and for [pet / animal / ecosystem]. Bless veterinarians, conservationists, and families who care for creation; heal our forests, oceans, and climate; and teach us to walk gently upon this sacred Earth. Amen.",
            fullPrayerEs = "Creador del cielo y la tierra, ni un gorrión cae sin Tu mirada amorosa. San Francisco de Asís y Santa Kateri Tekakwitha, amigos de toda criatura, intercedan por nuestro planeta y por [mascota / animal / naturaleza]. Bendigan a quienes cuidan la vida, sanen bosques y mares, y enséñennos a caminar con respeto sobre la Tierra. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_doctors_nurses_healing",
            needTitleEn = "Doctors, Nurses, Surgeons, Caregivers & Hospital Visits",
            needTitleEs = "Médicos, Enfermeros, Cirujanos, Cuidadores y Hospitales",
            category = IntercessionNeedCategory.HEALING_HEALTH,
            patronSaintsEn = "St. Luke the Physician, Sts. Cosmas & Damian, & St. Camillus de Lellis",
            patronSaintsEs = "San Lucas Médico, Santos Cosme y Damián y San Camilo de Lelis",
            feastDay = "Oct 18 / Sept 26 / July 14",
            patronageSummaryEn = "Patrons of physicians, surgeons, nurses, pharmacists, hospitals, and tender bedside care.",
            patronageSummaryEs = "Patronos de médicos, cirujanos, enfermeros, hospitales y cuidadores de enfermos.",
            whyGoToThemEn = "St. Luke was a compassionate physician who wrote the Gospel of Mercy. Twin brothers Sts. Cosmas and Damian treated the poor free of charge ('Unmercenaries'). St. Camillus revolutionized hospital hygiene and bedside compassion with the Red Cross emblem.",
            whyGoToThemEs = "San Lucas fue médico compasivo y evangelista de la misericordia. Los hermanos Cosme y Damián atendían gratis a los pobres, y San Camilo transformó los hospitales con cuidado humano y digno.",
            howToPrayInstructionsEn = "1. Pray before a shift, appointment, or surgery. 2. Speak the names of your medical team to God for steady hands and clear insight. 3. Thank a nurse or caregiver today.",
            howToPrayInstructionsEs = "1. Ora antes de una consulta, turno o cirugía. 2. Encomienda al equipo médico pidiendo manos firmes y sabiduría. 3. Agradece hoy a quien cuida enfermos.",
            scriptureRef = "Sirach 38:1–9; Colossians 4:14",
            fullPrayerEn = "Divine Physician, bless every doctor, nurse, therapist, and family caregiver serving with tired hands and compassionate hearts. St. Luke, Sts. Cosmas and Damian, and St. Camillus de Lellis, intercede for them and for every patient in hospital rooms today. Grant accurate diagnoses, steady surgical hands, gentle bedside warmth, and swift recovery. Through Christ our Lord. Amen.",
            fullPrayerEs = "Médico Divino, bendice a cada médico, enfermero, terapeuta y cuidador familiar que sirve con entrega. San Lucas, Santos Cosme y Damián y San Camilo de Lelis, intercedan por ellos y por cada paciente hospitalizado hoy. Concedan acierto clínico, manos firmes, trato cálido y pronta recuperación. Por Cristo nuestro Señor. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_artists_musicians_writers",
            needTitleEn = "Musicians, Singers, Artists, Writers & Creative Inspiration",
            needTitleEs = "Músicos, Cantores, Artistas, Escritores e Inspiración Creativa",
            category = IntercessionNeedCategory.CREATION_SERVICE,
            patronSaintsEn = "St. Cecilia, Bl. Fra Angelico & St. Francis de Sales",
            patronSaintsEs = "Santa Cecilia, Beato Fra Angélico y San Francisco de Sales",
            feastDay = "Nov 22 / Feb 18 / Jan 24",
            patronageSummaryEn = "Patrons of sacred music, composers, painters, journalists, writers, and beauty that uplifts souls.",
            patronageSummaryEs = "Patronos de la música, compositores, pintores, escritores y arte que eleva el alma.",
            whyGoToThemEn = "St. Cecilia sang quietly in her heart to God amid trial. Fra Angelico prayed on his knees before painting every fresco so his colors radiated heavenly peace. St. Francis de Sales wrote warm, accessible letters reaching everyday people with gentle truth.",
            whyGoToThemEs = "Santa Cecilia cantaba a Dios en su corazón en medio de la prueba. Fra Angélico oraba antes de pintar cada obra, y San Francisco de Sales escribió páginas luminosas y amables para todas las familias.",
            howToPrayInstructionsEn = "1. Dedicate your song, drawing, poem, or craft to bringing light to others. 2. Pray briefly before creating—even a 10-second offering turns art into prayer! 3. Share your gift humbly.",
            howToPrayInstructionsEs = "1. Ofrece tu canción, pintura o escrito para llevar luz a otros. 2. Haz una breve oración antes de crear. 3. Comparte tu talento con humildad.",
            scriptureRef = "Psalm 96:1–2; Exodus 35:31–35",
            fullPrayerEn = "Master Artist of sunrise and symphony, inspire my hands, voice, and imagination to create beauty that heals and uplifts. St. Cecilia, Bl. Fra Angelico, and St. Francis de Sales, intercede for all musicians, artists, and writers. Free us from envy or creative block, and let every note, brushstroke, and word reflect Your goodness and joy. Amen.",
            fullPrayerEs = "Artista Supremo de la creación, inspira mis manos, voz e imaginación para crear belleza que sane y alegre. Santa Cecilia, Beato Fra Angélico y San Francisco de Sales, intercedan por todos los artistas, músicos y escritores. Líbrennos del bloqueo y hagan que cada nota y palabra refleje Tu bondad. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_poor_homeless_justice",
            needTitleEn = "The Poor, Homeless, Refugees, Equality & Social Justice",
            needTitleEs = "Pobres, Personas sin Hogar, Migrantes, Igualdad y Justicia",
            category = IntercessionNeedCategory.CREATION_SERVICE,
            patronSaintsEn = "St. Martin de Porres, St. Teresa of Calcutta & St. Juan Diego",
            patronSaintsEs = "San Martín de Porres, Santa Teresa de Calcuta y San Juan Diego",
            feastDay = "Nov 3 / Sept 5 / Dec 9",
            patronageSummaryEn = "Patrons of racial harmony, the poor, refugees, Indigenous dignity, and humble charity.",
            patronageSummaryEs = "Patronos de la armonía entre pueblos, los pobres, migrantes y la dignidad humilde.",
            whyGoToThemEn = "St. Martin de Porres—born in Lima of Spanish and African heritage—faced prejudice with radiant charity, feeding hundreds daily and healing rich and poor alike. St. Teresa served the poorest of the poor in Kolkata, and St. Juan Diego was chosen by Holy Mother Mary to uplift the lowly at Tepeyac!",
            whyGoToThemEs = "San Martín de Porres venció prejuicios con caridad radiante atendiendo a pobres y enfermos en Lima. Santa Teresa sirvió a los más olvidados en Calcuta, y San Juan Diego fue elegido por María para dignificar a los humildes.",
            howToPrayInstructionsEn = "1. Pray for families lacking shelter, food, or welcome today. 2. Pair your prayer with a concrete gift—food pantry, warm blanket, or a kind greeting to someone overlooked. 3. Stand gently for human dignity.",
            howToPrayInstructionsEs = "1. Ora por familias sin techo, alimento o acogida hoy. 2. Une tu oración a un gesto concreto de caridad o cercanía. 3. Defiende con respeto la dignidad de cada persona.",
            scriptureRef = "Matthew 25:35–40; Micah 6:8",
            fullPrayerEn = "God of justice and tender mercy, You hear the cry of the poor and welcome the stranger. St. Martin de Porres, St. Teresa of Calcutta, and St. Juan Diego, friends of the humble, intercede for all who sleep without shelter, hunger for bread, or face prejudice today. Open our eyes to see Christ in every neighbor and move our hands to build communities of dignity, welcome, and peace. Amen.",
            fullPrayerEs = "Dios de justicia y tierna misericordia, Tú escuchas el clamor del pobre y acoges al forastero. San Martín de Porres, Santa Teresa de Calcuta y San Juan Diego, intercedan por quienes sufren hambre, falta de hogar o discriminación hoy. Abran nuestros ojos para reconocer a Cristo en cada prójimo y muevan nuestras manos al servicio. Amén."
        ),
        IntercessionPetitionEntry(
            id = "pet_youth_tech_internet",
            needTitleEn = "Youth, Teenagers, Digital Safety & Technology for Good",
            needTitleEs = "Jóvenes, Adolescentes, Internet Seguro y Tecnología para el Bien",
            category = IntercessionNeedCategory.FAITH_VOCATION,
            patronSaintsEn = "St. Carlo Acutis, St. Isidore of Seville & St. John Bosco",
            patronSaintsEs = "San Carlo Acutis, San Isidoro de Sevilla y San Juan Bosco",
            feastDay = "Oct 12 / Apr 4 / Jan 31",
            patronageSummaryEn = "Patrons of young people, programmers, students, healthy digital habits, and joyful youth ministry.",
            patronageSummaryEs = "Patronos de los jóvenes, programadores, uso sano del internet y educación alegre.",
            whyGoToThemEn = "St. Carlo Acutis (1991–2006)—wearing sneakers and a backpack—coded websites documenting faith miracles, defended bullied classmates, and lived by his motto: 'All people are born as originals, but many die as photocopies.' St. John Bosco turned street youth into joyful, skilled craftspeople.",
            whyGoToThemEs = "San Carlo Acutis (1991–2006) programó sitios web de fe, defendió a compañeros acosados y enseñó: «Todos nacen originales, pero muchos mueren como fotocopias». San Juan Bosco dio hogar y oficio a jóvenes vulnerables.",
            howToPrayInstructionsEn = "1. Pray before going online or studying with screens. 2. Ask for protection from harmful content, comparison, and cyberbullying. 3. Use your phone today to encourage someone.",
            howToPrayInstructionsEs = "1. Ora brevemente antes de usar pantallas o redes. 2. Pide protección contra contenidos dañinos o comparaciones. 3. Usa tu teléfono hoy para animar a alguien.",
            scriptureRef = "1 Timothy 4:12; Philippians 4:8",
            fullPrayerEn = "Lord Jesus, friend of the young, bless every child, teenager, and young adult navigating today's noisy digital world. St. Carlo Acutis, St. Isidore of Seville, and St. John Bosco, intercede for them. Guard their minds and hearts online, surround them with loyal friends, kindle joyful purpose, and teach all of us to use technology as a bright lamp of truth and kindness. Amen.",
            fullPrayerEs = "Señor Jesús, amigo de los jóvenes, bendice a cada adolescente y joven en medio del mundo digital. San Carlo Acutis, San Isidoro de Sevilla y San Juan Bosco, intercedan por ellos. Guarden su mente y corazón en internet, rodéenlos de buenas amistades y enséñennos a usar la tecnología para el bien. Amén."
        )
    )

    val allPetitions: List<IntercessionPetitionEntry> by lazy {
        (petitionsPart1 + OfflineIntercessorPetitionsPart2Data.petitionsPart2 + WebAppExpandedFeaturesLoader.intercessorsDelta)
            .distinctBy { it.id }
    }
}
