package com.example.data.offline

import androidx.annotation.DrawableRes
import com.example.R

data class ConsecrationGuide(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val traditionEn: String,
    val traditionEs: String,
    val prepDurationEn: String,
    val prepDurationEs: String,
    val descriptionEn: String,
    val descriptionEs: String,
    val instructionsEn: List<String>,
    val instructionsEs: List<String>,
    val fullPrayerEn: String,
    val fullPrayerEs: String,
    val dailyRenewalEn: String,
    val dailyRenewalEs: String,
    @DrawableRes val artworkRes: Int
)

data class FullChapletOrRosaryGuide(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val originEn: String,
    val originEs: String,
    val beadStructureEn: String,
    val beadStructureEs: String,
    val descriptionEn: String,
    val descriptionEs: String,
    val stepByStepInstructionsEn: List<String>,
    val stepByStepInstructionsEs: List<String>,
    val completePrayersTextEn: String,
    val completePrayersTextEs: String,
    @DrawableRes val artworkRes: Int
)

/**
 * Complete offline compendium of:
 * 1. Full Step-by-Step Novena Instructions & Liturgical Prayers (Sign of the Cross, Act of Contrition,
 *    Come Holy Spirit, Our Father, Hail Mary, Glory Be, Final Blessing) used across all 46+ Novenas.
 * 2. Complete Step-by-Step Holy Rosary Prayer Guide (with every introductory, decade & closing prayer)
 *    plus 9 Additional Complete Catholic & Christian Rosaries and Chaplets.
 * 3. Complete Consecrations Treasury (12 major Marian, Sacred Heart, St. Joseph, Holy Family,
 *    Holy Spirit, Divine Mercy, Precious Blood, Angels, Children, Creation & Morning Consecrations)
 *    with full historical descriptions, step-by-step preparation instructions, and complete Acts of Consecration.
 */
object OfflineConsecrationsAndFullRosariesData {

    val fullNovenaInstructionsEn: List<String> = listOf(
        "Step 1 — Prepare Quietly: Choose a calm 5–10 minute window each day for 9 consecutive days (a candle, crucifix, or Scripture is optional). Remember a novena mirrors the 9 days the Apostles and Mary prayed in the Upper Room between Ascension and Pentecost.",
        "Step 2 — Sign of the Cross: Begin with 'In the name of the Father, and of the Son, and of the Holy Spirit. Amen.'",
        "Step 3 — Opening Act of Contrition & Come Holy Spirit: Quietly surrender your worries and ask God's mercy: 'O my God, I am heartily sorry for having offended You... Come, Holy Spirit, fill the hearts of Your faithful and kindle in them the fire of Your love.'",
        "Step 4 — State Your Personal Intention: Speak honestly to God from your heart, naming the loved ones, healing, peace, or guidance you are entrusting during these 9 days.",
        "Step 5 — Pray Today's Day Intention & Opening Prayer: Read the daily reflection slowly and pause in 30 seconds of silence.",
        "Step 6 — Recite the Core Vocal Prayers: Pray 1 Our Father, 1 Hail Mary (or 3 Hail Marys), and 1 Glory Be with calm attention.",
        "Step 7 — Pray the Complete Closing Novena Prayer & Final Blessing: Finish with the patron's closing invocation and the Sign of the Cross. If you miss a day, simply resume peacefully—God treasures a loving heart, never anxiety."
    )

    val fullNovenaInstructionsEs: List<String> = listOf(
        "Paso 1 — Prepárate en Calma: Elige 5 a 10 minutos tranquilos durante 9 días seguidos (puedes encender una vela o abrir la Biblia). La novena recuerda los 9 días en que María y los Apóstoles oraron esperando al Espíritu Santo.",
        "Paso 2 — Señal de la Cruz: Comienza diciendo: «En el nombre del Padre, y del Hijo, y del Espíritu Santo. Amén.»",
        "Paso 3 — Acto de Contrición e Invocación al Espíritu Santo: Pide perdón con humildad y ora: «Ven, Espíritu Santo, llena los corazones de tus fieles y enciende en ellos el fuego de tu amor.»",
        "Paso 4 — Presenta Tu Intención Personal: Habla sinceramente con Dios y nombra a las personas, necesidades o agradecimientos de estos 9 días.",
        "Paso 5 — Medita la Intención del Día: Lee despacio la reflexión diaria y guarda un breve momento de silencio confiado.",
        "Paso 6 — Ora las Plegarias Fundamentales: Reza 1 Padre Nuestro, 1 Ave María (o 3) y 1 Gloria al Padre con paz.",
        "Paso 7 — Oración Final y Bendición: Concluye con la oración final de la novena y la Señal de la Cruz. Si olvidas un día, retómalo sin angustia: Dios mira el amor del corazón."
    )

    const val coreVocalPrayersFullEn: String =
        "SIGN OF THE CROSS: In the name of the Father, and of the Son, and of the Holy Spirit. Amen.\n\n" +
            "ACT OF CONTRITION: O my God, I am heartily sorry for having offended Thee, and I detest all my sins because of Thy just punishments, but most of all because they offend Thee, my God, who art all-good and deserving of all my love. I firmly resolve, with the help of Thy grace, to sin no more and to avoid the near occasions of sin. Amen.\n\n" +
            "OUR FATHER: Our Father, who art in heaven, hallowed be Thy name; Thy kingdom come; Thy will be done on earth as it is in heaven. Give us this day our daily bread; and forgive us our trespasses as we forgive those who trespass against us; and lead us not into temptation, but deliver us from evil. Amen.\n\n" +
            "HAIL MARY: Hail Mary, full of grace, the Lord is with thee. Blessed art thou among women, and blessed is the fruit of thy womb, Jesus. Holy Mary, Mother of God, pray for us sinners, now and at the hour of our death. Amen.\n\n" +
            "GLORY BE: Glory be to the Father, and to the Son, and to the Holy Spirit. As it was in the beginning, is now, and ever shall be, world without end. Amen."

    const val coreVocalPrayersFullEs: String =
        "SEÑAL DE LA CRUZ: En el nombre del Padre, y del Hijo, y del Espíritu Santo. Amén.\n\n" +
            "ACTO DE CONTRICIÓN: Jesús, mi Señor y Redentor, yo me arrepiento de todos los pecados que he cometido hasta hoy, y me pesa de todo corazón porque con ellos ofendí a un Dios tan bueno. Propongo firmemente no volver a pecar y confío en que por tu infinita misericordia me has de conceder el perdón de mis culpas y me has de llevar a la vida eterna. Amén.\n\n" +
            "PADRE NUESTRO: Padre nuestro, que estás en el cielo, santificado sea tu Nombre; venga a nosotros tu reino; hágase tu voluntad en la tierra como en el cielo. Danos hoy nuestro pan de cada día; perdona nuestras ofensas, como también nosotros perdonamos a los que nos ofenden; no nos dejes caer en la tentación, y líbranos del mal. Amén.\n\n" +
            "AVE MARÍA: Dios te salve, María, llena eres de gracia, el Señor es contigo. Bendita tú eres entre todas las mujeres, y bendito es el fruto de tu vientre, Jesús. Santa María, Madre de Dios, ruega por nosotros pecadores, ahora y en la hora de nuestra muerte. Amén.\n\n" +
            "GLORIA: Gloria al Padre, y al Hijo, y al Espíritu Santo. Como era en el principio, ahora y siempre, por los siglos de los siglos. Amén."

    val fullRosaryStepByStepEn: List<String> = listOf(
        "1. Hold the Crucifix & Make the Sign of the Cross: Pray the Apostles' Creed ('I believe in God, the Father Almighty...').",
        "2. First Large Bead: Pray 1 Our Father for the intentions of the Church, world peace, and your family.",
        "3. Next 3 Small Beads: Pray 3 Hail Marys for an increase in Faith, Hope, and Charity (Love), followed by 1 Glory Be.",
        "4. Announce Each of the 5 Mysteries (Joyful, Sorrowful, Glorious, or Luminous): Read the Scripture verse & Spiritual Fruit, then pray 1 Our Father on the large bead.",
        "5. Pray 10 Hail Marys on the 10 Small Beads: While praying slowly, picture the Gospel scene with Jesus and Mary in your mind.",
        "6. End Each Decade: Pray 1 Glory Be and the Fatima Prayer ('O my Jesus, forgive us our sins, save us from the fires of hell, lead all souls to Heaven, especially those in most need of Thy mercy.').",
        "7. Closing Prayers at the Centerpiece: Pray the Hail, Holy Queen (Salve Regina), the Final Rosary Prayer ('O God, whose only begotten Son...'), and finish with the Sign of the Cross."
    )

    val fullRosaryStepByStepEs: List<String> = listOf(
        "1. Sostén el Crucifijo y haz la Señal de la Cruz: Reza el Credo de los Apóstoles («Creo en Dios, Padre Todopoderoso...»).",
        "2. Primera Cuenta Grande: Reza 1 Padre Nuestro por la Iglesia, la paz del mundo y tu familia.",
        "3. Siguientes 3 Cuentas Pequeñas: Reza 3 Avemarías pidiendo aumento de Fe, Esperanza y Caridad, y luego 1 Gloria.",
        "4. Anuncia Cada Uno de los 5 Misterios (Gozosos, Dolorosos, Gloriosos o Luminosos): Lee el pasaje bíblico y el fruto espiritual, y reza 1 Padre Nuestro.",
        "5. Reza 10 Avemarías en las 10 Cuentas Pequeñas: Mientras rezas despacio, contempla con paz la escena del Evangelio.",
        "6. Al Final de Cada Decena: Reza 1 Gloria y la Oración de Fátima («Oh Jesús mío, perdona nuestros pecados, líbranos del fuego del infierno, lleva al cielo a todas las almas, especialmente a las más necesitadas de tu misericordia.»).",
        "7. Oraciones Finales: Reza la Salve («Dios te salve, Reina y Madre de misericordia...»), la Oración Final del Rosario y termina con la Señal de la Cruz."
    )

    const val fullRosaryOpeningAndClosingPrayersEn: String =
        "APOSTLES' CREED: I believe in God, the Father Almighty, Creator of heaven and earth, and in Jesus Christ, His only Son, our Lord, who was conceived by the Holy Spirit, born of the Virgin Mary, suffered under Pontius Pilate, was crucified, died and was buried; He descended into hell; on the third day He rose again from the dead; He ascended into heaven, and is seated at the right hand of God the Father Almighty; from there He will come to judge the living and the dead. I believe in the Holy Spirit, the holy catholic Church, the communion of saints, the forgiveness of sins, the resurrection of the body, and life everlasting. Amen.\n\n" +
            "FATIMA PRAYER (After Each Decade): O my Jesus, forgive us our sins, save us from the fires of hell, lead all souls to Heaven, especially those in most need of Thy mercy. Amen.\n\n" +
            "HAIL, HOLY QUEEN (SALVE REGINA): Hail, Holy Queen, Mother of Mercy, our life, our sweetness, and our hope. To thee do we cry, poor banished children of Eve. To thee do we send up our sighs, mourning and weeping in this valley of tears. Turn then, most gracious advocate, thine eyes of mercy toward us, and after this our exile, show unto us the blessed fruit of thy womb, Jesus. O clement, O loving, O sweet Virgin Mary. Pray for us, O Holy Mother of God, that we may be made worthy of the promises of Christ.\n\n" +
            "FINAL ROSARY PRAYER: O God, whose only begotten Son, by His life, death, and resurrection, has purchased for us the rewards of eternal life, grant, we beseech Thee, that meditating upon these mysteries of the Most Holy Rosary of the Blessed Virgin Mary, we may imitate what they contain and obtain what they promise, through the same Christ our Lord. Amen."

    const val fullRosaryOpeningAndClosingPrayersEs: String =
        "CREDO DE LOS APÓSTOLES: Creo en Dios, Padre Todopoderoso, Creador del cielo y de la tierra. Creo en Jesucristo, su único Hijo, nuestro Señor, que fue concebido por obra y gracia del Espíritu Santo, nació de Santa María Virgen, padeció bajo el poder de Poncio Pilato, fue crucificado, muerto y sepultado, descendió a los infiernos, al tercer día resucitó de entre los muertos, subió a los cielos y está sentado a la derecha de Dios, Padre Todopoderoso. Desde allí ha de venir a juzgar a vivos y muertos. Creo en el Espíritu Santo, la santa Iglesia católica, la comunión de los santos, el perdón de los pecados, la resurrección de la carne y la vida eterna. Amén.\n\n" +
            "ORACIÓN DE FÁTIMA: Oh Jesús mío, perdona nuestros pecados, líbranos del fuego del infierno, lleva al cielo a todas las almas, especialmente a las más necesitadas de tu misericordia. Amén.\n\n" +
            "LA SALVE (SALVE REGINA): Dios te salve, Reina y Madre de misericordia, vida, dulzura y esperanza nuestra; Dios te salve. A ti llamamos los desterrados hijos de Eva; a ti suspiramos, gimiendo y llorando en este valle de lágrimas. Ea, pues, Señora, abogada nuestra, vuelve a nosotros esos tus ojos misericordiosos; y después de este destierro, muéstranos a Jesús, fruto bendito de tu vientre. ¡Oh clementísima, oh piadosa, oh dulce Virgen María! Ruega por nosotros, Santa Madre de Dios, para que seamos dignos de alcanzar las promesas de nuestro Señor Jesucristo. Amén.\n\n" +
            "ORACIÓN FINAL DEL ROSARIO: Oh Dios, cuyo Hijo unigénito, por su vida, muerte y resurrección, nos alcanzó el premio de la vida eterna, concédenos que meditando estos misterios del Santísimo Rosario de la Bienaventurada Virgen María, imitemos lo que contienen y alcancemos lo que prometen. Por el mismo Cristo nuestro Señor. Amén."

    private val coreAdditionalRosariesAndChaplets: List<FullChapletOrRosaryGuide> = listOf(
        FullChapletOrRosaryGuide(
            id = "chaplet_divine_mercy",
            titleEn = "Chaplet of Divine Mercy (Complete Guide)",
            titleEs = "Coronilla de la Divina Misericordia (Completa)",
            originEn = "St. Faustina Kowalska • 1935 (Traditional 5-Decade Rosary Beads)",
            originEs = "Santa Faustina Kowalska • 1935 (Se reza con el Rosario común)",
            beadStructureEn = "Standard 5-decade Rosary (59 beads) • Ideal at 3:00 PM Hour of Mercy",
            beadStructureEs = "Rosario común de 5 decenas • Ideal a las 3:00 PM Hora de la Misericordia",
            descriptionEn = "Given to St. Faustina in Poland, this deeply comforting chaplet pleads God's boundless mercy for our families, the sick, the dying, and the whole world—uniting our hearts with Christ's self-giving love.",
            descriptionEs = "Revelada a Santa Faustina en Polonia, esta coronilla suplica la misericordia infinita de Dios por las familias, los enfermos, los agonizantes y el mundo entero.",
            stepByStepInstructionsEn = listOf(
                "1. Begin with the Sign of the Cross and optional Opening Prayer ('You expired, Jesus, but the source of life gushed forth for souls...').",
                "2. Pray 1 Our Father, 1 Hail Mary, and the Apostles' Creed on the opening beads.",
                "3. On each of the 5 Large (Our Father) Beads pray: 'Eternal Father, I offer You the Body and Blood, Soul and Divinity of Your dearly beloved Son, Our Lord Jesus Christ, in atonement for our sins and those of the whole world.'",
                "4. On each of the 10 Small (Hail Mary) Beads pray: 'For the sake of His sorrowful Passion, have mercy on us and on the whole world.'",
                "5. Repeat for all 5 decades (50 small beads total).",
                "6. Conclude by praying 3 times: 'Holy God, Holy Mighty One, Holy Immortal One, have mercy on us and on the whole world.'",
                "7. Finish with the Closing Mercy Prayer and 'Jesus, I trust in You!' three times."
            ),
            stepByStepInstructionsEs = listOf(
                "1. Inicia con la Señal de la Cruz y la oración inicial («Expiraste, Jesús, pero la fuente de vida brotó para las almas...»).",
                "2. Reza 1 Padre Nuestro, 1 Ave María y el Credo de los Apóstoles.",
                "3. En cada cuenta grande reza: «Padre Eterno, te ofrezco el Cuerpo y la Sangre, el Alma y la Divinidad de tu amadísimo Hijo, nuestro Señor Jesucristo, como propiciación de nuestros pecados y los del mundo entero.»",
                "4. En cada una de las 10 cuentas pequeñas reza: «Por su dolorosa Pasión, ten misericordia de nosotros y del mundo entero.»",
                "5. Repite las 5 decenas completas.",
                "6. Concluye rezando 3 veces: «Santo Dios, Santo Fuerte, Santo Inmortal, ten piedad de nosotros y del mundo entero.»",
                "7. Termina con la oración final de confianza y repite tres veces: «¡Jesús, en Ti confío!»"
            ),
            completePrayersTextEn = "OPENING PRAYER: You expired, Jesus, but the source of life gushed forth for souls, and the ocean of mercy opened up for the whole world. O Fount of Life, unfathomable Divine Mercy, envelop the whole world and empty Yourself out upon us. O Blood and Water, which gushed forth from the Heart of Jesus as a fount of mercy for us, I trust in You!\n\nLARGE BEAD (×5): Eternal Father, I offer You the Body and Blood, Soul and Divinity of Your dearly beloved Son, Our Lord Jesus Christ, in atonement for our sins and those of the whole world.\n\nSMALL BEADS (×10 per decade): For the sake of His sorrowful Passion, have mercy on us and on the whole world.\n\nCONCLUDING DOXOLOGY (×3): Holy God, Holy Mighty One, Holy Immortal One, have mercy on us and on the whole world.\n\nCLOSING PRAYER: Eternal God, in whom mercy is endless and the treasury of compassion inexhaustible, look kindly upon us and increase Your mercy in us, that in difficult moments we might not despair nor become despondent, but with great confidence submit ourselves to Your holy will, which is Love and Mercy itself. Amen. Jesus, I trust in You!",
            completePrayersTextEs = "ORACIÓN INICIAL: Expiraste, Jesús, pero la fuente de vida brotó para las almas y el mar de misericordia se abrió para el mundo entero. ¡Oh Sangre y Agua que brotaste del Corazón de Jesús como fuente de misericordia para nosotros, en Ti confío!\n\nCUENTA GRANDE (×5): Padre Eterno, te ofrezco el Cuerpo y la Sangre, el Alma y la Divinidad de tu amadísimo Hijo, nuestro Señor Jesucristo, como propiciación de nuestros pecados y los del mundo entero.\n\nCUENTAS PEQUEÑAS (×10 por decena): Por su dolorosa Pasión, ten misericordia de nosotros y del mundo entero.\n\nDOXOLOGÍA FINAL (×3): Santo Dios, Santo Fuerte, Santo Inmortal, ten piedad de nosotros y del mundo entero.\n\nORACIÓN FINAL: Oh Dios eterno, en quien la misericordia es infinita y el tesoro de compasión inagotable, vuelve a nosotros tu mirada bondadosa y aumenta tu misericordia en nosotros, para que en los momentos difíciles no nos desesperemos ni nos desalentemos, sino que con gran confianza nos sometamos a tu santa voluntad, que es el Amor y la Misericordia mismos. Amén. ¡Jesús, en Ti confío!",
            artworkRes = R.drawable.img_classical_good_shepherd_1798037955611
        ),
        FullChapletOrRosaryGuide(
            id = "rosary_seven_sorrows",
            titleEn = "Rosary of the Seven Sorrows of Mary (Servite Rosary)",
            titleEs = "Rosario de los Siete Dolores de María",
            originEn = "Seven Holy Founders of the Servites (13th c.) & Our Lady of Kibeho (1982)",
            originEs = "Orden de los Siervos de María (s. XIII) y Nuestra Señora de Kibeho (1982)",
            beadStructureEn = "7 Groups of 7 Hail Marys (49 Hail Marys + 7 Our Fathers + 3 final Hail Marys)",
            beadStructureEs = "7 grupos de 7 Avemarías (49 Avemarías + 7 Padres Nuestros + 3 Avemarías finales)",
            descriptionEn = "Meditates on seven Gospel moments of courage, compassion, and motherly love in Mary's life beside Jesus. Beloved for bringing deep emotional healing, repentance, and solidarity with all who suffer.",
            descriptionEs = "Contempla siete momentos evangélicos de valentía, compasión y amor maternal de María junto a Jesús. Muy apreciado para sanar el corazón y acompañar a los que sufren.",
            stepByStepInstructionsEn = listOf(
                "1. Begin with the Sign of the Cross and an Act of Contrition.",
                "2. For each of the 7 Sorrows: read the Gospel moment, pray 1 Our Father, then pray 7 Hail Marys while meditating on Mary's faithfulness.",
                "3. The 7 Sorrows: (1) Prophecy of Simeon (Luke 2:34), (2) Flight into Egypt (Matt 2:13), (3) Loss of Child Jesus in the Temple (Luke 2:43), (4) Mary Meets Jesus Carrying the Cross, (5) Crucifixion & Death of Jesus (John 19:25), (6) Jesus Taken Down from the Cross, (7) Burial of Jesus in the Tomb.",
                "4. After the 7th Sorrow, pray 3 Hail Marys in honor of the tears of Mary, followed by the Closing Prayer."
            ),
            stepByStepInstructionsEs = listOf(
                "1. Inicia con la Señal de la Cruz y el Acto de Contrición.",
                "2. En cada uno de los 7 Dolores: medita el pasaje evangélico, reza 1 Padre Nuestro y 7 Avemarías.",
                "3. Los 7 Dolores: (1) Profecía de Simeón, (2) Huida a Egipto, (3) Niño Jesús perdido en el Templo, (4) Encuentro camino al Calvario, (5) Crucifixión y muerte de Jesús, (6) Descendimiento de la Cruz, (7) Sepultura de Jesús.",
                "4. Al terminar, reza 3 Avemarías en honor a las lágrimas de María y la Oración Final."
            ),
            completePrayersTextEn = "OPENING PRAYER: My God, I offer You this Rosary for Your glory, so I can honor Your Holy Mother, the Blessed Virgin, and share and meditate upon her suffering. I humbly beg You to give me true repentance for all my sins, wisdom, and humility.\n\nAFTER EACH SORROW: Holy Mother, pierce me through; in my heart each wound renew of my Savior crucified.\n\nCLOSING PRAYER: Queen of Martyrs, your heart suffered so much. I beg you, by the merits of the tears you shed in these terrible and sorrowful times, to obtain for me and all the people of the world the graces of complete sincerity, healing, and peace in Jesus Christ. Amen.",
            completePrayersTextEs = "ORACIÓN INICIAL: Dios mío, te ofrezco este Rosario para tu gloria, para honrar a tu Santísima Madre y meditar sus dolores con amor compasivo. Concédeme verdadero arrepentimiento, sabiduría y humildad.\n\nTRAS CADA DOLOR: Madre Santa, graba en mi corazón el amor redentor de Jesús crucificado.\n\nORACIÓN FINAL: Reina de los Mártires, por el mérito de tus lágrimas y tu fiel compasión junto a la cruz, alcánzanos de tu Hijo Jesús la sanación, la sinceridad de corazón y la paz para todo el mundo. Amén.",
            artworkRes = R.drawable.img_museum_marble_pieta_statue
        ),
        FullChapletOrRosaryGuide(
            id = "chaplet_st_michael",
            titleEn = "Chaplet of St. Michael & the Nine Choirs of Angels",
            titleEs = "Coronilla de San Miguel y los Nueve Coros de Ángeles",
            originEn = "Antonia d'Astónaco (1751) • Approved by Pope Pius IX (1851)",
            originEs = "Antonia de Astónaco (1751) • Aprobada por Pío IX (1851)",
            beadStructureEn = "9 Groups of (1 Our Father + 3 Hail Marys) + 4 Concluding Our Fathers",
            beadStructureEs = "9 grupos de (1 Padre Nuestro + 3 Avemarías) + 4 Padres Nuestros finales",
            descriptionEn = "Honors God alongside St. Michael the Archangel and all nine biblical choirs of angels (Seraphim, Cherubim, Thrones, Dominations, Powers, Virtues, Principalities, Archangels, Angels), asking strength in spiritual battles and protection for families.",
            descriptionEs = "Honra a Dios junto a San Miguel Arcángel y los nueve coros angélicos pidiendo fortaleza espiritual, paz interior y protección para el hogar.",
            stepByStepInstructionsEn = listOf(
                "1. Begin on the Medal: 'O God, come to my assistance. O Lord, make haste to help me. Glory be to the Father...'",
                "2. Pray each of the 9 Salutations honoring the 9 Choirs of Angels (Seraphim, Cherubim, Thrones, Dominations, Powers, Virtues, Principalities, Archangels, Angels). After each salutation, pray 1 Our Father and 3 Hail Marys.",
                "3. On the 4 final large beads pray 4 Our Fathers: 1st in honor of St. Michael, 2nd in honor of St. Gabriel, 3rd in honor of St. Raphael, and 4th in honor of your own Guardian Angel.",
                "4. Finish with the Antiphon to St. Michael and the Concluding Prayer."
            ),
            stepByStepInstructionsEs = listOf(
                "1. Inicia en la medalla: «Dios mío, ven en mi auxilio. Señor, date prisa en socorrerme. Gloria al Padre...»",
                "2. Reza las 9 Salutaciones a los 9 Coros Angélicos (Serafines, Querubines, Tronos, Dominaciones, Potestades, Virtudes, Principados, Arcángeles y Ángeles), rezando tras cada una 1 Padre Nuestro y 3 Avemarías.",
                "3. En las 4 cuentas finales reza 4 Padres Nuestros: en honor de San Miguel, San Gabriel, San Rafael y tu Ángel de la Guarda.",
                "4. Concluye con la Antífona a San Miguel y la Oración Final."
            ),
            completePrayersTextEn = "9 SALUTATIONS (followed by 1 Our Father & 3 Hail Marys each):\n1. By the intercession of St. Michael and the celestial Choir of Seraphim, may the Lord make us worthy to burn with the fire of perfect charity.\n2. ...Choir of Cherubim, may the Lord grant us grace to leave the ways of sin and run in the paths of Christian perfection.\n3. ...Choir of Thrones, may the Lord infuse into our hearts a true and sincere spirit of humility.\n4. ...Choir of Dominations, may the Lord give us grace to govern our senses and overcome unruly passions.\n5. ...Choir of Powers, may the Lord protect our souls against the snares and temptations of evil.\n6. ...Choir of Virtues, may the Lord preserve us from evil and falling into temptation.\n7. ...Choir of Principalities, may God fill our souls with a true spirit of obedience.\n8. ...Choir of Archangels, may the Lord give us perseverance in faith and in all good works.\n9. ...Choir of Angels, may the Lord grant us to be protected by them in this mortal life and conducted in the life to come to Heaven.\n\nCLOSING PRAYER: O glorious prince St. Michael, chief and commander of the heavenly hosts, guardian of souls, vanquisher of rebel spirits, deliver us from all evil who turn to you with confidence, and enable us by your gracious protection to serve God more and more faithfully every day. Amen.",
            completePrayersTextEs = "9 SALUTACIONES (seguidas de 1 Padre Nuestro y 3 Avemarías cada una):\n1. Por intercesión de San Miguel y el Coro de Serafines, haznos dignos de arder en perfecta caridad.\n2. ...Coro de Querubines, concédenos caminar en la senda de la santidad.\n3. ...Coro de Tronos, infunde en nuestro corazón verdadera humildad.\n4. ...Coro de Dominaciones, danos dominio propio y paz.\n5. ...Coro de Potestades, protege nuestra alma de toda tentación.\n6. ...Coro de Virtudes, líbranos de todo mal.\n7. ...Coro de Principados, llénanos de alegre obediencia a Dios.\n8. ...Coro de Arcángeles, danos perseverancia en la fe y buenas obras.\n9. ...Coro de Ángeles, guárdanos hoy y guíanos al cielo.\n\nORACIÓN FINAL: Glorioso Príncipe San Miguel, guardián de las almas, líbranos de todo mal y ayúdanos con tu protección a servir a Dios con fidelidad cada día. Amén.",
            artworkRes = R.drawable.img_saint_michael_archangel
        ),
        FullChapletOrRosaryGuide(
            id = "rosary_franciscan_crown",
            titleEn = "Franciscan Crown Rosary (Seven Joys of Mary)",
            titleEs = "Corona Franciscana (Siete Gozos de María)",
            originEn = "Franciscan Tradition • 1422 (72 Hail Marys for Mary's earthly years)",
            originEs = "Tradición Franciscana • 1422 (72 Avemarías)",
            beadStructureEn = "7 Decades (70 Hail Marys) + 2 additional Hail Marys = 72 total",
            beadStructureEs = "7 decenas (70 Avemarías) + 2 Avemarías adicionales = 72 en total",
            descriptionEn = "A joyful wreath of spiritual roses celebrating seven radiant joys in the lives of Jesus and Mary: Annunciation, Visitation, Nativity, Adoration of the Magi, Finding in the Temple, Resurrection, and Assumption/Coronation.",
            descriptionEs = "Una alegre corona espiritual que celebra los siete grandes gozos de Jesús y María: Anunciación, Visitación, Nacimiento, Adoración de los Magos, Hallazgo en el Templo, Resurrección y Asunción.",
            stepByStepInstructionsEn = listOf(
                "1. Begin with the Sign of the Cross and offer this spiritual crown of joy to God through Mary.",
                "2. For each of the 7 Joys: announce the Gospel Joy, pray 1 Our Father, 10 Hail Marys, and 1 Glory Be.",
                "3. After the 7th Decade, pray 2 additional Hail Marys (bringing the total to 72, traditionally honoring the years of Mary's earthly life).",
                "4. Conclude with 1 Our Father, 1 Hail Mary, and 1 Glory Be for peace on Earth."
            ),
            stepByStepInstructionsEs = listOf(
                "1. Comienza con la Señal de la Cruz ofreciendo esta corona de alegría a Dios.",
                "2. En cada uno de los 7 Gozos: anuncia el misterio, reza 1 Padre Nuestro, 10 Avemarías y 1 Gloria.",
                "3. Al terminar la 7ª decena, reza 2 Avemarías adicionales (sumando 72 en total).",
                "4. Finaliza con 1 Padre Nuestro, 1 Ave María y 1 Gloria por la paz del mundo."
            ),
            completePrayersTextEn = "THE 7 JOYS: (1) The Annunciation (Luke 1:26–38), (2) The Visitation to Elizabeth (Luke 1:39–56), (3) The Birth of Jesus in Bethlehem (Luke 2:1–20), (4) The Adoration of the Magi (Matthew 2:1–12), (5) Finding the Child Jesus in the Temple (Luke 2:41–52), (6) The Resurrection of Jesus (John 20:1–18), (7) The Assumption & Coronation of Mary in Heaven (Revelation 12:1).\n\nCLOSING PRAYER: O God, who filled the heart of the Virgin Mary with holy joy through the saving mysteries of Your Son, grant that we who weave this Franciscan Crown may walk in peace, gratitude, and tender care for every creature. Amen.",
            completePrayersTextEs = "LOS 7 GOZOS: (1) La Anunciación, (2) La Visitación, (3) El Nacimiento de Jesús, (4) La Adoración de los Reyes Magos, (5) El Niño Jesús hallado en el Templo, (6) La Resurrección de Jesús, (7) La Asunción y Coronación de María.\n\nORACIÓN FINAL: Oh Dios, que llenaste de santo gozo el corazón de María mediante los misterios de tu Hijo, concédenos caminar con gratitud, alegría y ternura hacia toda tu creación. Amén.",
            artworkRes = R.drawable.img_saint_francis_assisi
        ),
        FullChapletOrRosaryGuide(
            id = "chaplet_precious_blood",
            titleEn = "Chaplet of the Precious Blood of Jesus",
            titleEs = "Coronilla de la Preciosísima Sangre de Jesús",
            originEn = "St. Gaspar del Bufalo • Missionaries of the Precious Blood (1809)",
            originEs = "San Gaspar del Búfalo • Misioneros de la Preciosa Sangre (1809)",
            beadStructureEn = "7 Mysteries: 6 groups of 5 Our Fathers + 7th group of 3 Our Fathers = 33 Our Fathers",
            beadStructureEs = "7 misterios: 6 grupos de 5 Padres Nuestros + 7º grupo de 3 = 33 Padres Nuestros",
            descriptionEn = "Honors the 33 earthly years of Jesus and the seven moments He shed His saving blood for humanity's peace and reconciliation.",
            descriptionEs = "Honra los 33 años de vida terrena de Jesús y los siete misterios en los que derramó su sangre redentora por nuestra paz.",
            stepByStepInstructionsEn = listOf(
                "1. Begin with: 'O God, come to my assistance. O Lord, make haste to help me. Glory be...'",
                "2. Meditate on the first 6 Mysteries (Circumcision, Agony in Gethsemane, Scourging, Crowning with Thorns, Carrying the Cross, Crucifixion): pray 5 Our Fathers + 1 Glory Be for each.",
                "3. On the 7th Mystery (Piercing of Jesus' Side): pray 3 Our Fathers + 1 Glory Be (totaling 33 Our Fathers).",
                "4. After each mystery pray: 'We therefore pray Thee, help Thy servants, whom Thou hast redeemed with Thy Precious Blood.'"
            ),
            stepByStepInstructionsEs = listOf(
                "1. Inicia con: «Dios mío, ven en mi auxilio. Señor, date prisa en socorrerme. Gloria...»",
                "2. Medita los primeros 6 misterios rezando 5 Padres Nuestros y 1 Gloria en cada uno.",
                "3. En el 7º misterio (la Lanzada en el Costado) reza 3 Padres Nuestros y 1 Gloria (33 en total).",
                "4. Tras cada misterio ora: «Te rogamos, pues, socorras a tus siervos, a quienes redimiste con tu Preciosa Sangre.»"
            ),
            completePrayersTextEn = "CLOSING PRAYER: O Most Precious Blood of Jesus Christ, price of our salvation, wash away all bitterness, division, and fear from our hearts and our world. Make us instruments of reconciliation and healing love. Amen.",
            completePrayersTextEs = "ORACIÓN FINAL: Oh Preciosísima Sangre de Jesucristo, precio de nuestra redención, lava toda amargura, división y temor de nuestros corazones y haznos instrumentos de reconciliación y amor. Amén.",
            artworkRes = R.drawable.img_museum_golden_reliquary_chalice
        ),
        FullChapletOrRosaryGuide(
            id = "chaplet_holy_face",
            titleEn = "Chaplet of the Holy Face of Jesus",
            titleEs = "Coronilla del Santo Rostro de Jesús",
            originEn = "Sr. Marie of St. Peter (Tours, 1843) & St. Thérèse of the Child Jesus",
            originEs = "Sor María de San Pedro (Tours, 1843) y Santa Teresita del Niño Jesús",
            beadStructureEn = "33 small beads (33 years of Jesus) + 6 large beads honoring His five senses and love",
            beadStructureEs = "33 cuentas pequeñas (33 años de Jesús) + 6 cuentas grandes",
            descriptionEn = "A luminous prayer of reparation and tenderness honoring the loving Face of Jesus—cherished by St. Thérèse of Lisieux ('of the Child Jesus and the Holy Face').",
            descriptionEs = "Oración luminosa de reparación y ternura ante el Rostro amoroso de Jesús, muy amada por Santa Teresita de Lisieux.",
            stepByStepInstructionsEn = listOf(
                "1. On the Cross pray: 'O God, come to my assistance. O Lord, make haste to help me.'",
                "2. On each large bead pray: 'My Jesus, mercy!' followed by 1 Glory Be.",
                "3. On each of the 33 small beads pray: 'Arise, O Lord, and let Your light scatter darkness; shine Your Holy Face upon us and we shall be saved.' (Psalm 80:3).",
                "4. Finish with the Golden Arrow prayer and the Sign of the Cross."
            ),
            stepByStepInstructionsEs = listOf(
                "1. En la cruz ora: «Dios mío, ven en mi auxilio. Señor, date prisa en socorrerme.»",
                "2. En cada cuenta grande reza: «¡Jesús mío, misericordia!» y 1 Gloria.",
                "3. En las 33 cuentas pequeñas reza: «Haz brillar tu Santo Rostro sobre nosotros y seremos salvos» (Salmo 80:3).",
                "4. Concluye con la Flecha de Oro y la Señal de la Cruz."
            ),
            completePrayersTextEn = "GOLDEN ARROW PRAYER: May the most holy, most sacred, most adorable, most incomprehensible and unutterable Name of God be always praised, blessed, loved, adored and glorified in Heaven, on earth, and throughout all creation, by all the creatures of God, and by the Sacred Heart of Our Lord Jesus Christ in the Most Holy Sacrament of the Altar. Amen.",
            completePrayersTextEs = "ORACIÓN DE LA FLECHA DE ORO: Que el santísimo, sacratísimo, adorable e inefable Nombre de Dios sea siempre alabado, bendecido, amado, adorado y glorificado en el cielo, en la tierra y en toda la creación, por el Sagrado Corazón de nuestro Señor Jesucristo. Amén.",
            artworkRes = R.drawable.img_saint_therese_roses
        ),
        FullChapletOrRosaryGuide(
            id = "chaplet_st_joseph",
            titleEn = "Chaplet of St. Joseph (Guardian of the Family)",
            titleEs = "Coronilla de San José (Guardián de la Familia)",
            originEn = "Approved 1850 • 15 Groups of 4 Beads (60 Beads)",
            originEs = "Aprobada en 1850 • 15 grupos de 4 cuentas (60 cuentas)",
            beadStructureEn = "15 groups of 4 beads (1 purple/gold bead + 3 white beads) meditating on the 15 Rosary mysteries with St. Joseph",
            beadStructureEs = "15 grupos de 4 cuentas contemplando los misterios junto a San José",
            descriptionEn = "Honors St. Joseph's silent strength, faithful protection of Jesus and Mary, and care for workers, fathers, and homes.",
            descriptionEs = "Honra la fortaleza serena de San José, su cuidado fiel de Jesús y María, y su patrocinio sobre las familias y trabajadores.",
            stepByStepInstructionsEn = listOf(
                "1. Begin with the Sign of the Cross and ask St. Joseph to walk with your family today.",
                "2. On each of the 15 Mystery Beads, pray 2 Hail Marys honoring Mary and Joseph.",
                "3. On each group of 3 white beads pray: 'Praised and blessed be Jesus, Mary, and Joseph!'",
                "4. Conclude with the Memorare to St. Joseph."
            ),
            stepByStepInstructionsEs = listOf(
                "1. Inicia con la Señal de la Cruz pidiendo a San José que acompañe a tu familia.",
                "2. En cada una de las 15 cuentas de misterio reza 2 Avemarías.",
                "3. En cada grupo de 3 cuentas blancas ora: «¡Alabados y benditos sean Jesús, María y José!»",
                "4. Concluye con el Acordaos a San José."
            ),
            completePrayersTextEn = "MEMORARE TO ST. JOSEPH: Remember, O most chaste spouse of the Virgin Mary, that never was it known that anyone who implored your help and sought your intercession was left unassisted. Full of confidence in your gentle care, I fly unto you and beg your protection for my family, my work, and my peace. Despise not my petitions, O foster father of the Redeemer, but graciously receive and answer them. Amen.",
            completePrayersTextEs = "ACORDAOS A SAN JOSÉ: Acuérdate, oh castísimo esposo de la Virgen María, que jamás se ha oído decir que ninguno de los que han invocado tu protección haya quedado desamparado. Con plena confianza acudo a ti pidiendo tu cuidado para mi familia, mi trabajo y nuestra paz. Amén.",
            artworkRes = R.drawable.img_story_nativity_bethlehem_1798067957102
        ),
        FullChapletOrRosaryGuide(
            id = "chaplet_peace_scriptural",
            titleEn = "Scriptural Peace & Creation Rosary (All-Christian)",
            titleEs = "Rosario Bíblico de la Paz y la Creación (Para Todos los Cristianos)",
            originEn = "Bible-Rooted Contemplative Prayer • Welcoming Every Christian Tradition",
            originEs = "Oración Contemplativa Bíblica • Abierta a Toda Tradición Cristiana",
            beadStructureEn = "5 Decades of Short Bible Breath Prayers (Can be prayed on beads or fingers)",
            beadStructureEs = "5 decenas de jaculatorias bíblicas (con cuentas o con los dedos)",
            descriptionEn = "A Scripture-only contemplative chaplet uniting Catholic, Orthodox, and Protestant believers around five Bible themes: God's Love, Forgiveness, Healing, Care for Creation, and Universal Peace.",
            descriptionEs = "Coronilla puramente bíblica que une a cristianos de toda tradición en cinco temas: Amor de Dios, Perdón, Sanación, Cuidado de la Creación y Paz Universal.",
            stepByStepInstructionsEn = listOf(
                "1. Begin with Psalm 23:1: 'The Lord is my shepherd; I shall not want.'",
                "2. Decade 1 (Love — 1 John 4:8): Pray 10 times slowly: 'Lord Jesus Christ, fill my heart with Your unfailing love.'",
                "3. Decade 2 (Forgiveness — Matt 6:12): Pray 10 times: 'Father of Mercy, forgive us and teach us to forgive.'",
                "4. Decade 3 (Healing — Jer 17:14): Pray 10 times: 'Jesus our Healer, bring comfort and strength to all who suffer.'",
                "5. Decade 4 (Creation — Ps 24:1): Pray 10 times: 'Creator of Heaven and Earth, bless and protect every living creature.'",
                "6. Decade 5 (Peace — John 14:27): Pray 10 times: 'Prince of Peace, unite every nation and neighbor in gentle respect.'",
                "7. Close with the Lord's Prayer (Our Father)."
            ),
            stepByStepInstructionsEs = listOf(
                "1. Comienza con el Salmo 23:1: «El Señor es mi pastor, nada me falta.»",
                "2. Decena 1 (Amor): Repite 10 veces: «Señor Jesucristo, llena mi corazón de tu amor fiel.»",
                "3. Decena 2 (Perdón): Repite 10 veces: «Padre de Misericordia, perdónanos y enséñanos a perdonar.»",
                "4. Decena 3 (Sanación): Repite 10 veces: «Jesús Sanador, consuela y fortalece a todo el que sufre.»",
                "5. Decena 4 (Creación): Repite 10 veces: «Creador del cielo y la tierra, bendice y protege a toda criatura.»",
                "6. Decena 5 (Paz): Repite 10 veces: «Príncipe de la Paz, une a todos los pueblos en amor y respeto.»",
                "7. Concluye rezando el Padre Nuestro."
            ),
            completePrayersTextEn = "CLOSING SCRIPTURE BLESSING (Numbers 6:24–26): The Lord bless you and keep you; the Lord make His face shine upon you and be gracious to you; the Lord lift up His countenance upon you and give you peace. Amen.",
            completePrayersTextEs = "BENDICIÓN BÍBLICA FINAL (Números 6:24–26): El Señor te bendiga y te guarde; el Señor haga resplandecer su rostro sobre ti y tenga misericordia de ti; el Señor alce sobre ti su rostro y te conceda la paz. Amén.",
            artworkRes = R.drawable.img_earth_garden_1798035484558
        )
    )

    val allAdditionalRosariesAndChaplets: List<FullChapletOrRosaryGuide> by lazy {
        (coreAdditionalRosariesAndChaplets + WebAppExpandedFeaturesLoader.fullRosariesDelta).distinctBy { it.id }
    }

    private val coreConsecrations: List<ConsecrationGuide> = listOf(
        ConsecrationGuide(
            id = "cons_montfort_mary",
            titleEn = "Total Consecration to Jesus Through Mary",
            titleEs = "Consagración Total a Jesús por María",
            traditionEn = "St. Louis-Marie Grignion de Montfort • Classic 33-Day Preparation",
            traditionEs = "San Luis María Grignion de Montfort • Método Clásico de 33 Días",
            prepDurationEn = "33 Days (4 Weeks) + Renewal on Marian Feasts",
            prepDurationEs = "33 Días (4 Semanas) + Renovación en Fiestas Marianas",
            descriptionEn = "Consecration simply means 'setting apart for God with love.' St. Louis de Montfort's 33-day journey renews our baptismal promises to Jesus Christ by entrusting our hearts, prayers, and daily works into the gentle maternal hands of Mary, who always leads us straight to her Son.",
            descriptionEs = "Consagrarse significa entregarse por entero a Dios con amor. El camino de 33 días de San Luis de Montfort renueva las promesas bautismales a Jesucristo confiando nuestro corazón y obras diarias a las manos maternales de María, quien siempre nos conduce a su Hijo.",
            instructionsEn = listOf(
                "Days 1–12 (Emptying Self of Worldly Pride): Pray Come Holy Spirit (Veni Creator) and Ave Maris Stella, reflecting on humility and letting go of anxiety and selfishness.",
                "Days 13–19 (Knowledge of Self): Pray the Litany of the Holy Spirit & Litany of Loreto, asking God's light to see both our weakness and our dignity as His beloved child.",
                "Days 20–26 (Knowledge of Mary): Meditate on Mary's 'Fiat' (Luke 1:38) and Magnificat (Luke 1:46–55)—learning how she points all praise to God alone.",
                "Days 27–33 (Knowledge of Jesus Christ): Contemplate the Gospels, the Cross, and the Eucharist; pray 5 decades of the Rosary daily.",
                "Consecration Day (Day 34 — ideally a Marian Feast): Go to Confession and Holy Communion if possible, read aloud and sign the complete Act of Consecration below, and renew it briefly each morning ('Totus Tuus')."
            ),
            instructionsEs = listOf(
                "Días 1–12 (Desapego del espíritu mundano): Ora Ven Espíritu Creador y Ave Maris Stella, pidiendo humildad y paz.",
                "Días 13–19 (Conocimiento de sí mismo): Ora pidiendo luz para reconocer nuestra fragilidad y el amor gratuito de Dios.",
                "Días 20–26 (Conocimiento de María): Medita el «Hágase» (Lucas 1:38) y el Magníficat, aprendiendo a glorificar solo a Dios.",
                "Días 27–33 (Conocimiento de Jesucristo): Contempla el Evangelio, la Cruz y la Eucaristía, rezando el Rosario diario.",
                "Día 34 (Día de la Consagración): Recibe los sacramentos si es posible, lee en voz alta y firma el Acto completo de Consagración y renuévalo cada mañana («Totus Tuus»)."
            ),
            fullPrayerEn = "O Eternal and Incarnate Wisdom! O sweetest and most adorable Jesus, true God and true Man! I thank You with all my heart for humbling Yourself to save us. Today, in the presence of all Heaven, I renew and ratify in the hands of Your Holy Mother Mary the vows of my Baptism. I renounce all selfishness and darkness, and I give myself entirely to You, Jesus Christ, Incarnate Wisdom, to carry my cross after You all the days of my life. I choose Mary today as my Mother and guide; I entrust to her my body and soul, my goods interior and exterior, and even the value of all my good actions past, present, and future, leaving to her the full right to dispose of me and all that belongs to me for the greater glory of God in time and in eternity. Receive, O loving Virgin, this small offering of my heart, and present me to Your Son Jesus so that I may love and serve Him faithfully forever. Amen.",
            fullPrayerEs = "¡Oh Sabiduría eterna y encarnada! ¡Oh amabilísimo y adorable Jesús, verdadero Dios y verdadero Hombre! Te doy gracias por haberte humillado para salvarnos. Hoy, en presencia de toda la corte celestial, renuevo y ratifico en manos de tu Santísima Madre María los votos de mi Bautismo. Renuncio a todo egoísmo y tiniebla y me entrego enteramente a Ti, Jesucristo, Sabiduría Encarnada, para seguirte con alegría todos los días de mi vida. Escojo hoy a María por mi Madre y guía; le entrego y consagro mi cuerpo y mi alma, mis bienes interiores y exteriores, y el valor de mis buenas acciones pasadas, presentes y futuras, para mayor gloria de Dios en el tiempo y en la eternidad. Recibe, oh Virgen fiel, esta humilde ofrenda y preséntame a tu Hijo Jesús para amarle y servirle siempre. Amén.",
            dailyRenewalEn = "I am all Yours, O Jesus, through Mary (Totus Tuus), and all that I have is Yours. Amen.",
            dailyRenewalEs = "Todo tuyo soy, oh Jesús, por medio de María (Totus Tuus), y cuanto tengo es tuyo. Amén.",
            artworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654
        ),
        ConsecrationGuide(
            id = "cons_immaculate_heart_mary",
            titleEn = "Consecration to the Immaculate Heart of Mary",
            titleEs = "Consagración al Inmaculado Corazón de María",
            traditionEn = "Our Lady of Fatima (1917) & St. Maximilian Kolbe",
            traditionEs = "Nuestra Señora de Fátima (1917) y San Maximiliano Kolbe",
            prepDurationEn = "9 Days (or First Five Saturdays Devotion)",
            prepDurationEs = "9 Días (o Devoción de los Cinco Primeros Sábados)",
            descriptionEn = "Entrusts our personal lives, families, and global peace to the spotless, compassionate Heart of Mary—who suffered beside the Cross and leads every wounded soul back to the mercy of Jesus.",
            descriptionEs = "Confía nuestra vida, familia y la paz del mundo al Corazón puro y compasivo de María, que conduce cada alma herida hacia la misericordia de Jesús.",
            instructionsEn = listOf(
                "1. Prepare for 9 days (or on a First Saturday) by praying 5 decades of the Rosary for peace among nations and families.",
                "2. Spend 15 quiet minutes meditating on one Gospel mystery with Mary.",
                "3. Practice one concrete act of kindness, forgiveness, or charity each day.",
                "4. Pray the Complete Act of Consecration below calmly aloud."
            ),
            instructionsEs = listOf(
                "1. Prepárate 9 días (o en Primer Sábado) rezando el Rosario por la paz entre pueblos y familias.",
                "2. Dedica 15 minutos en silencio a meditar un misterio del Evangelio junto a María.",
                "3. Realiza un gesto concreto de caridad o perdón cada día.",
                "4. Reza con calma el Acto de Consagración completo."
            ),
            fullPrayerEn = "O Immaculate Heart of Mary, Queen of Heaven and Earth and tender Mother of mercy, in accordance with Your loving desire at Fatima, I consecrate myself, my family, and all that I love to Your Immaculate Heart. Take us under Your maternal mantle; guard our minds in purity, our homes in harmony, and our hearts in burning love for Your Son, Jesus Christ. Teach us to forgive swiftly, to care for the poor and the Earth, and to pray ceaselessly for the conversion of hearts and true peace throughout the world. Immaculate Heart of Mary, be our refuge and the way that leads us straight to God. Amen.",
            fullPrayerEs = "Oh Inmaculado Corazón de María, Reina del Cielo y de la Tierra y Madre de misericordia, siguiendo tu deseo en Fátima, me consagro a Ti junto con mi familia y todo cuanto amo. Protégenos bajo tu manto maternal; guarda nuestra mente en pureza, nuestro hogar en armonía y nuestro corazón en amor vivo hacia tu Hijo Jesucristo. Enséñanos a perdonar pronto, cuidar al pobre y la Tierra, y orar por la paz del mundo entero. Inmaculado Corazón de María, sé nuestro refugio y el camino que nos lleva a Dios. Amén.",
            dailyRenewalEn = "Immaculate Heart of Mary, lead me today to the Sacred Heart of Jesus. Amen.",
            dailyRenewalEs = "Inmaculado Corazón de María, llévame hoy al Sagrado Corazón de Jesús. Amén.",
            artworkRes = R.drawable.img_avatar_mary_lourdes_1798070007075
        ),
        ConsecrationGuide(
            id = "cons_sacred_heart_jesus",
            titleEn = "Consecration to the Sacred Heart of Jesus",
            titleEs = "Consagración al Sagrado Corazón de Jesús",
            traditionEn = "St. Margaret Mary Alacoque (1675) & Pope Leo XIII (1899)",
            traditionEs = "Santa Margarita María de Alacoque (1675) y Papa León XIII",
            prepDurationEn = "9 Days or First Friday of the Month",
            prepDurationEs = "9 Días o Primer Viernes de Mes",
            descriptionEn = "Directly adores and surrenders our whole life, joys, sorrows, and home to the merciful, meek, and humble Heart of Jesus Christ—the burning furnace of divine charity.",
            descriptionEs = "Adora y entrega directamente nuestra vida entera, alegrías, penas y hogar al Corazón manso y humilde de Jesucristo, hoguera ardiente de caridad divina.",
            instructionsEn = listOf(
                "1. Place an image of the Sacred Heart (or crucifix) in a visible place of honor in your home.",
                "2. Read Matthew 11:28–30 ('Come to Me all who labor and are burdened... for I am meek and humble of heart').",
                "3. Ask forgiveness for any coldness, anger, or ingratitude in your life.",
                "4. Pray St. Margaret Mary's complete Act of Consecration below, aloud as an individual or together as a family."
            ),
            instructionsEs = listOf(
                "1. Coloca una imagen del Sagrado Corazón (o un crucifijo) en un lugar de honor en casa.",
                "2. Lee Mateo 11:28–30 («Vengan a mí todos los cansados y agobiados... que soy manso y humilde de corazón»).",
                "3. Pide perdón por toda frialdad, enojo o ingratitud.",
                "4. Reza el Acto completo de Consagración de Santa Margarita María, en lo personal o en familia."
            ),
            fullPrayerEn = "O Most Sacred Heart of Jesus, burning furnace of charity and source of all mercy, I give and consecrate to You my whole person, my life, my actions, my trials, and my sufferings, so that every part of my being may be used solely to love, honor, and glorify You. It is my unchangeable resolve to be wholly Yours and to do all things for love of You, renouncing with all my heart whatever could displease You. I take You, O Sacred Heart, for the sole object of my love, the protector of my life, the pledge of my salvation, the remedy of my weakness, and my sure refuge at the hour of death. Be, O Heart of goodness, my justification before God the Father, and print Your holy Name so deeply on my heart that my greatest joy may be to live and serve in Your peace. Amen.",
            fullPrayerEs = "Oh Sacratísimo Corazón de Jesús, hoguera ardiente de caridad y fuente de toda misericordia, a Ti entrego y consagro mi persona, mi vida, mis obras, mis trabajos y mis penas, para no querer ya servirme de ninguna parte de mi ser sino para amarte, honrarte y glorificarte. Es mi firme voluntad ser todo tuyo y hacerlo todo por tu amor. Te escojo, oh Sagrado Corazón, como único objeto de mi amor, protector de mi vida, consuelo en mi fragilidad y refugio seguro en toda hora. Graba tu santo Nombre en mi corazón para que mi mayor alegría sea vivir y servir en tu paz. Amén.",
            dailyRenewalEn = "Sacred Heart of Jesus, I place all my trust in You; make my heart gentle and humble like Yours. Amen.",
            dailyRenewalEs = "Sagrado Corazón de Jesús, en Vos confío; haz mi corazón manso y humilde como el tuyo. Amén.",
            artworkRes = R.drawable.img_classical_good_shepherd_1798037955611
        ),
        ConsecrationGuide(
            id = "cons_st_joseph",
            titleEn = "Consecration to St. Joseph (33-Day Spiritual Fatherhood)",
            titleEs = "Consagración a San José (33 Días de Patrocinio)",
            traditionEn = "Universal Church Patron • Litany of St. Joseph",
            traditionEs = "Patrono de la Iglesia Universal • Letanías de San José",
            prepDurationEn = "33 Days (concluding on March 19, May 1, or any Wednesday)",
            prepDurationEs = "33 Días (concluyendo el 19 de marzo, 1 de mayo o cualquier miércoles)",
            descriptionEn = "Entrusts yourself and your household to St. Joseph—the faithful, courageous carpenter whom God trusted to protect Jesus and Mary—asking his guidance in integrity, family love, and honest work.",
            descriptionEs = "Encomienda tu vida y hogar a San José, el carpintero justo y valiente a quien Dios confió el cuidado de Jesús y María, pidiendo integridad, amor familiar y trabajo honesto.",
            instructionsEn = listOf(
                "1. Spend 33 days meditating on one title of St. Joseph from the Litany each day (Chaste Guardian, Lover of Poverty, Model of Workmen, Pillar of Families, Terror of Demons).",
                "2. Pray the Memorare to St. Joseph daily and practice quiet, uncomplaining service at home.",
                "3. On Day 33, pray the full Act of Consecration to St. Joseph below."
            ),
            instructionsEs = listOf(
                "1. Medita durante 33 días un título de las Letanías de San José (Esposo castísimo, Modelo de obreros, Sostén de las familias).",
                "2. Reza diariamente el Acordaos a San José y practica el servicio silencioso en casa.",
                "3. El día 33 reza el Acto completo de Consagración a San José."
            ),
            fullPrayerEn = "O dearest St. Joseph, I consecrate myself to your honor and give myself to you, that you may always be my spiritual father, my protector, and my guide in the way of salvation. Obtain for me a great purity of heart and a fervent love of the interior life. After your example, may I perform all my daily work for the greater glory of God, in union with the Sacred Heart of Jesus and the Immaculate Heart of Mary. Watch over my family, bless our home with honest labor and peace, and pray for me that I may share in the joy and serenity of your holy passing. Amen.",
            fullPrayerEs = "Oh amadísimo San José, hoy me consagro a tu honor y me pongo bajo tu amparo para que seas siempre mi padre espiritual, protector y guía en el camino de la salvación. Alcánzame un corazón puro, humilde y fiel en el trabajo cotidiano, unido al Corazón de Jesús y al de María. Cuida a mi familia, bendice nuestro hogar con paz y sustento, y acompáñanos hoy y siempre. Amén.",
            dailyRenewalEn = "St. Joseph, Pillar of Families and Protector of the Church, watch over us today. Amen.",
            dailyRenewalEs = "San José, sostén de las familias y protector de la Iglesia, cuídanos hoy. Amén.",
            artworkRes = R.drawable.img_story_nativity_bethlehem_1798067957102
        ),
        ConsecrationGuide(
            id = "cons_holy_family",
            titleEn = "Consecration of the Home & Family to the Holy Family",
            titleEs = "Consagración del Hogar y la Familia a la Sagrada Familia",
            traditionEn = "Pope Leo XIII & Domestic Church Tradition",
            traditionEs = "Papa León XIII y Tradición de la Iglesia Doméstica",
            prepDurationEn = "Family Evening Gathering (Any Sunday or Feast of the Holy Family)",
            prepDurationEs = "Reunión Familiar (Cualquier domingo o Fiesta de la Sagrada Familia)",
            descriptionEn = "Invites Jesus, Mary, and Joseph into the heart of your home—blessing every room, meal, conversation, marriage, parent, elder, and child with patience, forgiveness, and warmth.",
            descriptionEs = "Invita a Jesús, María y José al centro del hogar, bendiciendo cada comida, conversación, matrimonio, abuelo y niño con paciencia, perdón y calidez.",
            instructionsEn = listOf(
                "1. Gather everyone in the home around the kitchen table or a small candle.",
                "2. Read Colossians 3:12–17 ('Put on heartfelt compassion, kindness, humility, gentleness, and patience...').",
                "3. Share one thing each family member is grateful for today.",
                "4. Pray the Family Consecration Prayer together and conclude with the Our Father holding hands."
            ),
            instructionsEs = listOf(
                "1. Reúne a la familia alrededor de la mesa o una vela.",
                "2. Lean juntos Colosenses 3:12–17 («Revístanse de compasión, bondad, humildad, mansedumbre y paciencia...»).",
                "3. Cada persona comparte algo por lo que da gracias hoy.",
                "4. Recen juntos la Consagración Familiar y concluyan con el Padre Nuestro tomados de la mano."
            ),
            fullPrayerEn = "O Jesus, our most loving Redeemer, who came to enlighten the world by Your teaching and example and spent most of Your earthly life in humble love with Mary and Joseph at Nazareth: look kindly upon our family today as we solemnly consecrate our home and every member of our household to You. Protect us from division, harsh words, and despair. Fill our rooms with laughter, forgiveness, honest effort, hospitality to strangers, and tender care for elders, children, and pets. May our home become a little Nazareth where God is loved and every neighbor feels welcome. Amen.",
            fullPrayerEs = "Oh Jesús, amantísimo Redentor nuestro, que viviste en humilde amor con María y José en Nazaret: mira con bondad a nuestra familia hoy que te consagramos solemnemente nuestro hogar y a cada uno de los que vivimos aquí. Líbranos de la división, las palabras hirientes y el desánimo. Llena nuestra casa de alegría, perdón, trabajo honesto, hospitalidad y cariño hacia mayores, niños y criaturas. Haz de nuestro hogar un pequeño Nazaret lleno de tu paz. Amén.",
            dailyRenewalEn = "Jesus, Mary, and Joseph, bless our home and keep our family united in love. Amen.",
            dailyRenewalEs = "Jesús, María y José, bendigan nuestro hogar y mantengan unida nuestra familia en el amor. Amén.",
            artworkRes = R.drawable.img_hero_sanctuary_1798035482719
        ),
        ConsecrationGuide(
            id = "cons_holy_spirit",
            titleEn = "Consecration to the Holy Spirit (Pentecost & Daily Guidance)",
            titleEs = "Consagración al Espíritu Santo (Pentecostés y Guía Diaria)",
            traditionEn = "All-Christian Pentecost Tradition (Acts 2 • Romans 8)",
            traditionEs = "Tradición Cristiana de Pentecostés (Hechos 2 • Romanos 8)",
            prepDurationEn = "9 Days before Pentecost (or any morning renewal)",
            prepDurationEs = "9 Días antes de Pentecostés (o renovación diaria)",
            descriptionEn = "Surrenders our intellect, decisions, emotions, and gifts to the Third Person of the Blessed Trinity—inviting the seven gifts (Wisdom, Understanding, Counsel, Fortitude, Knowledge, Piety, Wonder) and fruits of the Spirit (Love, Joy, Peace, Patience, Kindness, Goodness, Faithfulness, Gentleness, Self-Control).",
            descriptionEs = "Entrega nuestra mente, decisiones, emociones y talentos al Espíritu Santo, invocando sus siete dones y los frutos de amor, alegría, paz, paciencia y bondad.",
            instructionsEn = listOf(
                "1. Sit quietly and take three slow, grateful breaths—remembering Scripture calls the Spirit the 'Breath of God' (Ruach).",
                "2. Read Galatians 5:22–25 on the Fruits of the Spirit.",
                "3. Ask the Holy Spirit for light over one specific decision or relationship you face today.",
                "4. Pray the Complete Act of Consecration to the Holy Spirit aloud."
            ),
            instructionsEs = listOf(
                "1. Siéntate en calma y respira hondo con gratitud, recordando que el Espíritu es el Aliento de Dios.",
                "2. Lee Gálatas 5:22–25 sobre los Frutos del Espíritu.",
                "3. Pide luz al Espíritu Santo para una decisión o relación concreta de hoy.",
                "4. Reza en voz alta el Acto completo de Consagración al Espíritu Santo."
            ),
            fullPrayerEn = "O Holy Spirit, Spirit of Truth, Love, and Peace, proceeding from the Father and the Son: I adore You as one true God and solemnly consecrate to You my mind, my heart, my memory, my will, and all my creative gifts. Be the Teacher of my thoughts, the Comforter in my grief, the Courage in my weakness, and the Fire of charity in my actions. Pour out upon me Your sevenfold gifts of Wisdom, Understanding, Counsel, Fortitude, Knowledge, Piety, and Awe of the Lord, so that my life may bear abundant fruit of love, joy, peace, patience, kindness, gentleness, and self-control. Guide every step I take today for the glory of the Father and the Son. Amen.",
            fullPrayerEs = "Oh Espíritu Santo, Espíritu de Verdad, Amor y Paz, que procedes del Padre y del Hijo: te adoro como único Dios verdadero y te consagro mi mente, mi corazón, mi memoria, mi voluntad y todos mis talentos. Sé Maestro de mis pensamientos, Consolador en mi pena, Fortaleza en mi debilidad y Fuego de caridad en mis obras. Derrama tus siete dones y haz que mi vida dé frutos abundantes de amor, alegría, paz, paciencia, bondad y mansedumbre. Amén.",
            dailyRenewalEn = "Come, Holy Spirit, fill my heart and renew the face of the Earth. Amen.",
            dailyRenewalEs = "Ven, Espíritu Santo, llena mi corazón y renueva la faz de la Tierra. Amén.",
            artworkRes = R.drawable.img_story_pentecost_dove_1798068006120
        ),
        ConsecrationGuide(
            id = "cons_divine_mercy_merciful_love",
            titleEn = "Consecration to Divine Mercy & Merciful Love",
            titleEs = "Consagración a la Divina Misericordia y al Amor Misericordioso",
            traditionEn = "St. Faustina Kowalska & St. Thérèse of Lisieux (1895)",
            traditionEs = "Santa Faustina Kowalska y Santa Teresita de Lisieux (1895)",
            prepDurationEn = "9-Day Divine Mercy Novena (Good Friday to Divine Mercy Sunday) or Anytime",
            prepDurationEs = "Novena de la Divina Misericordia o en Cualquier Momento",
            descriptionEn = "Offers our smallness and trust completely to God's Merciful Love—so that instead of fearing perfectionism, we become open channels of God's tender compassion to a hurting world.",
            descriptionEs = "Ofrece nuestra pequeñez y confianza al Amor Misericordioso de Dios para convertirnos en canales de compasión hacia un mundo herido.",
            instructionsEn = listOf(
                "1. Read Psalm 103:8–14 ('The Lord is compassionate and gracious, slow to anger and abounding in love').",
                "2. Name any regret, guilt, or fear you have carried and place it inside the ocean of Christ's mercy.",
                "3. Pray the Complete Act of Consecration to Merciful Love below."
            ),
            instructionsEs = listOf(
                "1. Lee el Salmo 103:8–14 («El Señor es compasivo y misericordioso, lento a la ira y rico en amor»).",
                "2. Entrega cualquier culpa, herida o temor al océano de la misericordia de Cristo.",
                "3. Reza el Acto completo de Ofrenda al Amor Misericordioso."
            ),
            fullPrayerEn = "O my God, Blessed Trinity, I desire to love You and make You loved, to work for the glory of Your Kingdom and the peace of every soul. In the evening of this life I shall appear before You with empty hands, for I do not ask You, Lord, to count my works—all our justice has blemishes in Your eyes. I wish, then, to be clothed in Your own Justice and to receive from Your Love the eternal possession of Yourself. O Merciful Jesus, I offer myself as a humble vessel to Your Merciful Love; pour into my heart the waves of infinite tenderness enclosed within You, so that I may reflect Your patience, forgiveness, and hope to every neighbor I meet. Jesus, I trust in You! Amen.",
            fullPrayerEs = "Oh Dios mío, Trinidad Santísima, deseo amarte y hacerte amar. En el atardecer de esta vida compareceré ante Ti con las manos vacías, confiando únicamente en tu infinita Misericordia. Oh Jesús misericordioso, me ofrezco como humilde vasija a tu Amor Misericordioso: derrama en mi corazón las olas de ternura infinita que guardas en Ti, para reflejar tu perdón, paciencia y esperanza a cada hermano. ¡Jesús, en Ti confío! Amén.",
            dailyRenewalEn = "O Merciful Love of Jesus, receive my small heart today and overflow with kindness through me. Amen.",
            dailyRenewalEs = "Oh Amor Misericordioso de Jesús, recibe mi pequeño corazón hoy y derrama tu bondad a través de mí. Amén.",
            artworkRes = R.drawable.img_saint_therese_roses
        ),
        ConsecrationGuide(
            id = "cons_precious_blood",
            titleEn = "Consecration to the Precious Blood of Jesus",
            titleEs = "Consagración a la Preciosísima Sangre de Jesús",
            traditionEn = "Month of July Devotion • St. Catherine of Siena & St. Gaspar",
            traditionEs = "Devoción del Mes de Julio • Santa Catalina de Siena",
            prepDurationEn = "Any Friday or July 1 (Feast of the Precious Blood)",
            prepDurationEs = "Cualquier viernes o 1 de julio",
            descriptionEn = "Thanks Christ for the supreme love shown on Calvary, entrusting our healing, protection, and reconciliation with others to His saving grace.",
            descriptionEs = "Agradece el amor supremo de Cristo en la Cruz, confiando nuestra sanación, protección y reconciliación a su gracia redentora.",
            instructionsEn = listOf(
                "1. Read Ephesians 2:13–14 ('In Christ Jesus you who once were far off have been brought near... for He Himself is our peace').",
                "2. Pray slowly for healing in your body, mind, family, and community.",
                "3. Recite the Act of Consecration below."
            ),
            instructionsEs = listOf(
                "1. Lee Efesios 2:13–14 («En Cristo Jesús, Él mismo es nuestra paz»).",
                "2. Ora despacio por la sanación de tu cuerpo, mente y familia.",
                "3. Recita el Acto de Consagración."
            ),
            fullPrayerEn = "Conscious of my weakness and of Your boundless mercy, O loving Savior Jesus Christ, I cast myself at Your feet and thank You for pouring out Your Precious Blood for the life of the world. I sincerely consecrate myself to Your Precious Blood, firmly resolved with Your grace to love You more deeply, to forgive those who wound me, and to live in gratitude, purity, and peace. Wash me in Your mercy, heal every hidden sorrow, and keep my loved ones safe under the shelter of Your Cross. Amen.",
            fullPrayerEs = "Consciente de mi fragilidad y de tu misericordia sin límites, oh amado Salvador Jesucristo, te doy gracias por haber derramado tu Preciosísima Sangre por la vida del mundo. Hoy me consagro a Ti resuelto a amarte más, perdonar a quienes me hieren y vivir en gratitud, pureza y paz. Sana toda tristeza oculta y protege a los míos bajo el amparo de tu Cruz. Amén.",
            dailyRenewalEn = "Precious Blood of Jesus, Ocean of Divine Mercy, heal and protect us today. Amen.",
            dailyRenewalEs = "Preciosísima Sangre de Jesús, océano de misericordia, sánanos y protégenos hoy. Amén.",
            artworkRes = R.drawable.img_museum_golden_reliquary_chalice
        ),
        ConsecrationGuide(
            id = "cons_angels_st_michael",
            titleEn = "Consecration to St. Michael & Your Guardian Angel",
            titleEs = "Consagración a San Miguel y a Tu Ángel de la Guarda",
            traditionEn = "Biblical Angelic Guardianship (Psalm 91:11 • Matt 18:10)",
            traditionEs = "Custodia Angélica Bíblica (Salmo 91:11 • Mateo 18:10)",
            prepDurationEn = "September 29 (Archangels) / October 2 (Guardian Angels) or Daily",
            prepDurationEs = "29 de septiembre / 2 de octubre o Diario",
            descriptionEn = "Invites God's faithful heavenly messengers—St. Michael, St. Gabriel, St. Raphael, and our personal Guardian Angel—to stand guard over our home, travels, children, and spiritual discernment.",
            descriptionEs = "Invita a los fieles mensajeros de Dios—San Miguel, San Gabriel, San Rafael y nuestro Ángel de la Guarda—a custodiar nuestro hogar, viajes, hijos y discernimiento.",
            instructionsEn = listOf(
                "1. Read Psalm 91:11–12 ('He will command His angels concerning you to guard you in all your ways').",
                "2. Thank God for assigning a faithful Guardian Angel to walk beside you since birth.",
                "3. Pray the Complete Act of Entrustment below."
            ),
            instructionsEs = listOf(
                "1. Lee el Salmo 91:11–12 («A sus ángeles ha dado órdenes para que te guarden en todos tus caminos»).",
                "2. Da gracias a Dios por tu Ángel de la Guarda.",
                "3. Reza el Acto completo de Consagración y Confianza."
            ),
            fullPrayerEn = "O noble Prince of the Angelic Hierarchies, St. Michael the Archangel, and my dear Guardian Angel assigned by God's providence to walk beside me: I honor you as God's faithful servants and entrust myself, my family, and our home to your watchful protection. Stand beside us in every temptation, guard our travels and sleep, enlighten our conscience to choose what is good and true, and help us glorify the One True God with joyful, fearless hearts every day of our lives. Amen.",
            fullPrayerEs = "Oh glorioso Príncipe San Miguel Arcángel, y amado Ángel de mi Guarda que caminas a mi lado por providencia de Dios: los honro como fieles servidores del Señor y confío mi vida, mi familia y nuestro hogar a su custodia. Protégannos en toda tentación, cuiden nuestros viajes y descanso, iluminen nuestra conciencia para elegir el bien y ayúdennos a glorificar solo a Dios con alegría cada día. Amén.",
            dailyRenewalEn = "Angel of God, my guardian dear, light, guard, rule, and guide me today. Amen.",
            dailyRenewalEs = "Ángel de mi guarda, mi dulce compañía, ilumina y guía cada paso mío hoy. Amén.",
            artworkRes = R.drawable.img_saint_michael_archangel
        ),
        ConsecrationGuide(
            id = "cons_children_youth",
            titleEn = "Consecration of Children & Youth to Jesus and Mary",
            titleEs = "Consagración de Niños y Jóvenes a Jesús y María",
            traditionEn = "Mark 10:14 ('Let the little children come to Me')",
            traditionEs = "Marcos 10:14 («Dejen que los niños vengan a mí»)",
            prepDurationEn = "Parents' Blessing (Birthdays, First Day of School, or Bedtime)",
            prepDurationEs = "Bendición de Padres (Cumpleaños, Inicio de Clases o Antes de Dormir)",
            descriptionEn = "A tender, joyful blessing by which parents, grandparents, or children themselves place young lives into Jesus' embrace and Mary's loving protection.",
            descriptionEs = "Una bendición tierna mediante la cual padres, abuelos o los mismos niños ponen su vida en los brazos de Jesús y el cuidado maternal de María.",
            instructionsEn = listOf(
                "1. Place a gentle hand on your child's head or shoulder (or let children hold hands together).",
                "2. Read Mark 10:13–16 where Jesus takes children in His arms and blesses them.",
                "3. Pray the Consecration Prayer aloud slowly and trace a small cross on their forehead."
            ),
            instructionsEs = listOf(
                "1. Pon con ternura tu mano sobre la cabeza o el hombro del niño (o tómense de las manos).",
                "2. Lean Marcos 10:13–16 cuando Jesús abraza y bendice a los niños.",
                "3. Recen despacio la Oración de Consagración y traza una pequeña cruz en su frente."
            ),
            fullPrayerEn = "Lord Jesus, Good Shepherd who took little children into Your arms and blessed them, we joyfully entrust and consecrate our child(ren) [speak names] to Your Sacred Heart and to the tender maternal care of Holy Mother Mary. Guard their minds from harm, fill their hearts with curiosity, honesty, courage, and kindness toward every classmate and creature. Bless their learning, friendships, and dreams, and surround them with Your holy angels every morning and night. Amen.",
            fullPrayerEs = "Señor Jesús, Buen Pastor que abrazaste y bendijiste a los niños, hoy te confiamos y consagramos con alegría a nuestros hijos [di sus nombres], poniéndolos en tu Sagrado Corazón y bajo el cuidado tierno de la Virgen María. Protege su mente y su corazón, llénalos de alegría, honestidad, valentía y bondad hacia todos sus amigos y la naturaleza. Bendice sus estudios y sueños cada día y cada noche. Amén.",
            dailyRenewalEn = "Jesus, hold our children in Your light today and fill their steps with joy. Amen.",
            dailyRenewalEs = "Jesús, guarda hoy a nuestros niños en tu luz y llena sus pasos de alegría. Amén.",
            artworkRes = R.drawable.img_kids_stories_banner_1798035484369
        ),
        ConsecrationGuide(
            id = "cons_creation_earth_work",
            titleEn = "Consecration of Creation, Earth Care & Daily Work",
            titleEs = "Consagración de la Creación, la Tierra y el Trabajo Diario",
            traditionEn = "St. Francis of Assisi (Canticle) & St. Benedict (Ora et Labora)",
            traditionEs = "San Francisco de Asís y San Benito (Ora et Labora)",
            prepDurationEn = "Morning Offering • Earth Day / Season of Creation (Sept 1 – Oct 4)",
            prepDurationEs = "Ofrecimiento Matutino • Tiempo de la Creación (1 sept – 4 oct)",
            descriptionEn = "Consecrates our hands, talents, science, stewardship, and daily labor to God the Creator—committing to protect clean waters, forests, endangered species, and the dignity of every neighbor.",
            descriptionEs = "Consagra nuestras manos, talentos, ciencia y trabajo diario a Dios Creador, comprometiéndonos a cuidar el agua, los bosques, la fauna y la dignidad de cada prójimo.",
            instructionsEn = listOf(
                "1. Step near a window or outdoors if possible and notice the sky, trees, birds, or sunlight.",
                "2. Read Genesis 2:15 ('to till and keep the garden') and Psalm 104:24.",
                "3. Commit to one practical act of Earth stewardship or kindness today, then pray the Consecration below."
            ),
            instructionsEs = listOf(
                "1. Asómate a una ventana o sal al aire libre y contempla el cielo, los árboles o la luz del sol.",
                "2. Lee Génesis 2:15 («para que cultivara y cuidara el jardín») y el Salmo 104:24.",
                "3. Elige una acción práctica de cuidado ambiental o ayuda al prójimo hoy y reza la Consagración."
            ),
            fullPrayerEn = "Creator of Heaven and Earth, Father of every star, ocean, forest, and beating heart: I consecrate to You today the work of my hands, the thoughts of my mind, and my stewardship of our common home. Teach me to walk lightly upon the Earth, to respect every animal, plant, and ecosystem You called 'very good,' and to use technology, medicine, and daily labor to heal rather than harm. Make my life a living Canticle of thanksgiving that honors You and leaves this world cleaner, kinder, and more hopeful for every generation to come. Amen.",
            fullPrayerEs = "Creador del cielo y de la tierra, Padre de cada estrella, océano, bosque y corazón viviente: hoy te consagro el trabajo de mis manos, mis ideas y el cuidado de nuestra casa común. Enséñame a caminar con respeto sobre la Tierra, a proteger a cada animal y planta que llamaste «muy buenos», y a usar la ciencia y mi esfuerzo diario para sanar y construir paz para las futuras generaciones. Amén.",
            dailyRenewalEn = "Praised be You, my Lord, through all Your creatures; bless the work of my hands today. Amen.",
            dailyRenewalEs = "Alabado seas, mi Señor, por todas tus criaturas; bendice hoy el trabajo de mis manos. Amén.",
            artworkRes = R.drawable.img_earth_garden_1798035484558
        ),
        ConsecrationGuide(
            id = "cons_morning_offering",
            titleEn = "Daily Morning Offering & Total Self-Consecration",
            titleEs = "Ofrecimiento Diario de la Mañana (Consagración Cotidiana)",
            traditionEn = "Apostleship of Prayer (1844) • Daily Christian Offering",
            traditionEs = "Apostolado de la Oración • Ofrecimiento Cristiano Diario",
            prepDurationEn = "1 Minute Every Morning Upon Waking",
            prepDurationEs = "1 Minuto Cada Mañana al Despertar",
            descriptionEn = "Turns every single ordinary moment—commuting, cooking, studying, smiling, resting, or enduring a challenge—into a living prayer offered directly to God.",
            descriptionEs = "Transforma cada instante sencillo—estudiar, trabajar, cocinar, descansar o superar un reto—en una oración viva ofrecida a Dios.",
            instructionsEn = listOf(
                "1. Before checking your phone in the morning, make the Sign of the Cross.",
                "2. Smile in gratitude for a brand-new day of breath and grace.",
                "3. Pray the Complete Morning Offering below."
            ),
            instructionsEs = listOf(
                "1. Antes de revisar el teléfono por la mañana, haz la Señal de la Cruz.",
                "2. Agradece un nuevo día de vida y gracia.",
                "3. Reza el Ofrecimiento completo de la mañana."
            ),
            fullPrayerEn = "O Jesus, through the Immaculate Heart of Mary, I offer You my prayers, works, joys, and sufferings of this day for all the intentions of Your Sacred Heart, in union with the Holy Sacrifice of the Mass throughout the world, in thanksgiving for Your blessings, in reparation for sins, for the reunion of all Christians, for the healing of the sick and protection of the Earth, and for every person who has no one to pray for them today. Amen.",
            fullPrayerEs = "Oh Jesús, por medio del Inmaculado Corazón de María, te ofrezco mis oraciones, obras, alegrías y sufrimientos de este día, en unión con la Santa Misa en todo el mundo, en acción de gracias por tus bendiciones, por la unidad de todos los cristianos, por los enfermos, el cuidado de la Tierra y por toda persona que hoy no tiene quién ore por ella. Amén.",
            dailyRenewalEn = "Lord, I offer You this entire day—every breath, word, and kindness. Amen.",
            dailyRenewalEs = "Señor, te ofrezco todo este día: cada respiro, palabra y gesto de bondad. Amén.",
            artworkRes = R.drawable.img_sacred_hearth_1798035481162
        )
    )

    val allConsecrations: List<ConsecrationGuide> by lazy {
        (coreConsecrations + WebAppExpandedFeaturesLoader.consecrationsDelta).distinctBy { it.id }
    }
}
