package com.example.data.offline

import com.example.data.model.AppLanguage
import com.example.data.model.BibleTranslation
import com.example.data.model.DailyDevotional
import com.example.data.model.InterpretationLens
import com.example.data.model.ScripturePassage

object OfflineTranslationsData {

    private data class LocalizedPassageMeta(
        val titleEs: String,
        val refEs: String,
        val insightEs: String,
        val familyEs: String,
        val renderings: Map<BibleTranslation, String>
    )

    private val passageCatalog: Map<String, LocalizedPassageMeta> = mapOf(
        "scr_beatitudes" to LocalizedPassageMeta(
            titleEs = "Las Bienaventuranzas",
            refEs = "Mateo 5:3–10",
            insightEs = "En la colina de Galilea, Jesús enseña que la verdadera dicha nace de la humildad, la misericordia, el corazón limpio y la construcción de la paz.",
            familyEs = "Elijan una bienaventuranza cada semana como lema familiar—como ser constructores de paz—y celébrenla con pequeños gestos.",
            renderings = mapOf(
                BibleTranslation.KJV to "Blessed are the humble in spirit, the gentle, the merciful, the pure in heart, and the peacemakers; for unto them belong comfort, mercy, and the title of God's children.",
                BibleTranslation.WEB to "God blesses those who stay humble, show tender mercy, keep pure hearts, and work for peace—they will be comforted and called children of God.",
                BibleTranslation.ASV to "Happy are the meek and those who long for justice, the compassionate and the peacemakers; each shall receive comfort, fullness, and the vision of God.",
                BibleTranslation.DRA to "Truly blessed are the meek, the merciful, and the clean of heart; they shall possess the earth in gentleness and be called children of the Most High.",
                BibleTranslation.BBE to "Happy are kind, gentle, and peaceful people who care about what is right; God holds them close and calls them His own family.",
                BibleTranslation.YLT to "Happy the humble in spirit, the mourning who find comfort, the merciful receiving mercy, and the makers of peace called sons and daughters of God.",
                BibleTranslation.RVR1909 to "Bienaventurados los humildes de espíritu, los mansos, los misericordiosos, los de limpio corazón y los pacificadores, porque ellos serán llamados hijos de Dios.",
                BibleTranslation.VBL to "Felices quienes viven con humildad, consuelan al que sufre, actúan con compasión y siembran paz; Dios los reconoce como sus hijos amados.",
                BibleTranslation.TORRES_AMAT to "Dichosos los de corazón sencillo, los compasivos y quienes procuran la paz, porque heredarán la tierra con mansedumbre y verán a Dios.",
                BibleTranslation.SE1569 to "Bienaventurados los mansos y los que aman la justicia y la misericordia, porque serán consolados y hallarán paz en el Reino.",
                BibleTranslation.SENCILLA to "Qué felices son las personas humildes, amables y que ayudan a hacer las paces, porque Dios los abraza como su familia."
            )
        ),
        "scr_good_samaritan" to LocalizedPassageMeta(
            titleEs = "¿Quién Es Mi Prójimo?",
            refEs = "Lucas 10:27–37",
            insightEs = "Jesús eligió a un extranjero samaritano como ejemplo de compasión, mostrando que el amor verdadero supera toda frontera de origen, cultura o creencia.",
            familyEs = "Conversen en familia: ¿cómo podemos acoger con calidez a un vecino o compañero diferente a nosotros esta semana?",
            renderings = mapOf(
                BibleTranslation.KJV to "Love God with all thy heart and thy neighbor as thyself. A traveler from Samaria saw a wounded stranger, had compassion, bound his wounds, and cared for him. Go, and do likewise.",
                BibleTranslation.WEB to "Love God wholeheartedly and love your neighbor as yourself. A Samaritan stopped with deep compassion to care for a wounded stranger along the road. Jesus said, 'Go and live with the same mercy.'",
                BibleTranslation.ASV to "A certain Samaritan, seeing an injured traveler on the highway, was moved with compassion, tended his injuries, and provided shelter. Jesus asked who proved neighbor and urged: 'Do likewise.'",
                BibleTranslation.DRA to "Moved with mercy, the Samaritan drew near, poured oil and wine upon the traveler's wounds, and ensured his care—showing that true neighborliness knows no barrier.",
                BibleTranslation.BBE to "When someone was hurt on the road, a kind traveler from another land stopped to help, share supplies, and keep them safe. Jesus said: be that kind of friend to everyone.",
                BibleTranslation.YLT to "Having seen the wounded one, the Samaritan felt deep compassion, drew near, bound the wounds, and cared for him; Jesus answered: 'Go on and act in the same way.'",
                BibleTranslation.RVR1909 to "Amarás a Dios con todo tu corazón y a tu prójimo como a ti mismo. Un samaritano vio al herido en el camino, sintió compasión, vendó sus heridas y lo cuidó. Ve y haz tú lo mismo.",
                BibleTranslation.VBL to "Un viajero de otra región se detuvo con ternura al ver a un desconocido herido, curó sus heridas y se aseguró de que descansara a salvo. Jesús dijo: 'Haz tú lo mismo con todos.'",
                BibleTranslation.TORRES_AMAT to "Movido a misericordia, el buen samaritano se acercó al necesitado sin preguntar su origen y lo atendió con generosidad; así se vive el verdadero amor al prójimo.",
                BibleTranslation.SE1569 to "Aquel que usó de misericordia con el herido en el camino se hizo verdadero prójimo; ve tú y obra con la misma caridad.",
                BibleTranslation.SENCILLA to "Un viajero muy bueno de otro lugar se paró a curar y ayudar a alguien herido. Jesús nos enseña que todas las personas del mundo son nuestros vecinos y amigos."
            )
        ),
        "scr_lilies_sparrows" to LocalizedPassageMeta(
            titleEs = "Mira las Aves y los Lirios del Campo",
            refEs = "Mateo 6:26–30",
            insightEs = "Jesús invita a los corazones inquietos a contemplar las aves y las flores silvestres como maestras vivas de confianza y del cuidado amoroso de Dios por toda la vida.",
            familyEs = "Den un paseo tranquilo al aire libre y observen tres maravillas: las hojas, los pájaros o la luz sobre el agua.",
            renderings = mapOf(
                BibleTranslation.KJV to "Behold the fowls of the air and consider the lilies of the field, how they grow; even royal splendor was never arrayed like a single wildflower tended by the Creator.",
                BibleTranslation.WEB to "Look at the wild birds and notice how the field lilies bloom without worry—God feeds the birds and clothes the meadows with beauty, and cares deeply for you too.",
                BibleTranslation.ASV to "Observe the birds of heaven and study the lilies of the meadow; they neither weave nor fret, yet divine care sustains every living creature and blossom.",
                BibleTranslation.DRA to "Consider the birds of the air and the lilies of the field; heavenly Providence nourishes every wing and petal with quiet splendor.",
                BibleTranslation.BBE to "Watch how birds sing and wildflowers grow bright without worrying. God loves and looks after every animal, flower, and every person in our family.",
                BibleTranslation.YLT to "Look intently at the birds of the sky and learn well from the lilies of the field; neither toil nor spin, yet their beauty outshines royal robes.",
                BibleTranslation.RVR1909 to "Mirad las aves del cielo y considerad los lirios del campo, cómo crecen; ni aun el mayor esplendor se vistió como uno de ellos, pues el Padre cuida toda su creación.",
                BibleTranslation.VBL to "Observa los pájaros que vuelan libres y las flores silvestres del prado; Dios alimenta a cada criatura y viste la tierra de belleza, y también cuida con amor tu vida.",
                BibleTranslation.TORRES_AMAT to "Contemplad las aves y los lirios del campo; la divina providencia sostiene con ternura a las criaturas y embellece la naturaleza más que cualquier palacio.",
                BibleTranslation.SE1569 to "Mirad los pájaros del cielo y las flores del campo, que sin afanarse florecen bajo la mano bondadosa del Creador.",
                BibleTranslation.SENCILLA to "Mira qué felices vuelan los pajaritos y qué bonitas crecen las flores. Dios cuida cada animalito, cada planta y también te cuida mucho a ti."
            )
        ),
        "scr_magnificat" to LocalizedPassageMeta(
            titleEs = "El Canto de Alegría de María (Magníficat)",
            refEs = "Lucas 1:46–55",
            insightEs = "El himno de la Santísima Madre María celebra a un Dios misericordioso y justo que eleva a los humildes y sacia a los hambrientos en cada generación.",
            familyEs = "Compartan alimentos o ayuden a un comedor comunitario con la alegría generosa del Magníficat de María.",
            renderings = mapOf(
                BibleTranslation.KJV to "My soul doth magnify the Lord, and my spirit rejoiceth in God my Savior; for His mercy endures from generation to generation, lifting up the humble and filling the hungry with good things.",
                BibleTranslation.WEB to "My whole heart praises the Lord and rejoices in God! God's mercy reaches every generation, lifting up humble people and sharing good gifts with the hungry.",
                BibleTranslation.ASV to "My soul magnifies the Lord, whose mercy extends across all generations—exalting those of humble estate and satisfying the hungry with goodness.",
                BibleTranslation.DRA to "My soul doth magnify the Lord, and my spirit hath rejoiced in God my Savior; He hath regarded the humility of His handmaid and filled the hungry with good things.",
                BibleTranslation.BBE to "My heart sings with joy to God! God is kind to every generation, lifts up quiet and humble people, and makes sure hungry people receive good food.",
                BibleTranslation.YLT to "My soul magnifies the Lord and my spirit exults in God; His mercy continues to generations upon generations, uplifting the lowly and filling the hungry.",
                BibleTranslation.RVR1909 to "Engrandece mi alma al Señor y mi espíritu se regocija en Dios mi Salvador; su misericordia es de generación en generación, enaltece a los humildes y colma de bienes a los hambrientos.",
                BibleTranslation.VBL to "Todo mi ser alaba a Dios con alegría, porque su compasión abraza a cada generación, levanta a los sencillos y comparte el pan con quienes tienen hambre.",
                BibleTranslation.TORRES_AMAT to "Glorifica mi alma al Señor, porque miró la humildad de su sierva; su misericordia acompaña siempre a los humildes y colma de bienes a los necesitados.",
                BibleTranslation.SE1569 to "Mi alma engrandece al Señor y mi espíritu se alegra en Él, pues levanta a los humildes y llena de bienes a los hambrientos.",
                BibleTranslation.SENCILLA to "Mi corazón canta feliz dando gracias a Dios, porque siempre es bueno, ayuda a las personas sencillas y comparte cosas ricas con quien tiene hambre."
            )
        ),
        "scr_psalm_23" to LocalizedPassageMeta(
            titleEs = "El Señor Es Mi Pastor",
            refEs = "Salmo 23:1–6",
            insightEs = "Durante milenios, familias en alegría y tristeza han hallado descanso en este salmo: Dios camina junto a nosotros tanto en praderas verdes como en valles oscuros.",
            familyEs = "Lean juntos el Salmo 23 con voz serena antes de dormir cuando alguien en casa sienta preocupación.",
            renderings = mapOf(
                BibleTranslation.KJV to "The Lord is my shepherd; I shall not want. He leadeth me beside the still waters and restoreth my soul; even in dark valleys I fear no evil, for Thou art with me.",
                BibleTranslation.WEB to "The Lord cares for me like a loving shepherd. He guides me beside quiet waters, refreshes my spirit, and walks right beside me through every shadowy valley.",
                BibleTranslation.ASV to "The Lord is my shepherd; in green pastures and beside waters of rest He restores my soul, staying close with goodness and mercy all my days.",
                BibleTranslation.DRA to "The Lord ruleth me as a tender shepherd; He setteth me in a place of pasture, bringeth me beside waters of refreshment, and His mercy followeth me all my life.",
                BibleTranslation.BBE to "God takes care of me like a gentle shepherd watching over a lamb. He brings me to calm water, gives me rest, and stays right with me even when things feel scary.",
                BibleTranslation.YLT to "The Lord is my shepherd; in pastures of tender grass He lets me rest, by waters of quietness He guides me, renewing my soul with faithful kindness.",
                BibleTranslation.RVR1909 to "El Señor es mi pastor, nada me faltará; junto a aguas de reposo me pastoreará, confortará mi alma y en valles de sombra no temeré mal alguno, porque Tú estarás conmigo.",
                BibleTranslation.VBL to "Dios me cuida como un pastor bondadoso; me guía junto a aguas tranquilas, renueva mis fuerzas y camina a mi lado incluso en los momentos difíciles.",
                BibleTranslation.TORRES_AMAT to "El Señor es mi pastor; en verdes praderas me hace descansar, me conduce a fuentes serenas y su bondad y misericordia me acompañan todos los días.",
                BibleTranslation.SE1569 to "El Señor me apacienta junto a aguas quietas y restaura mi alma; su bondad y consuelo permanecen conmigo cada día.",
                BibleTranslation.SENCILLA to "Dios me cuida con cariño como un buen pastor. Me lleva a descansar junto al agua tranquila y siempre me acompaña para que no tenga miedo."
            )
        ),
        "scr_creation_stewardship" to LocalizedPassageMeta(
            titleEs = "Cultivar y Cuidar el Jardín de la Tierra",
            refEs = "Génesis 1:31 y 2:15",
            insightEs = "La palabra hebrea 'shamar' (cuidar) significa proteger y custodiar. Nuestra vocación más antigua es cuidar con ternura cada ecosistema y criatura viva.",
            familyEs = "Conversen sobre cómo proteger el agua, las plantas y los animales en casa reduciendo desperdicios.",
            renderings = mapOf(
                BibleTranslation.KJV to "God beheld everything He had made, and behold, it was very good; and He placed humanity in the garden to dress it and to keep it.",
                BibleTranslation.WEB to "God looked over all of creation and saw that it was deeply good, entrusting humanity to tend, nurture, and protect the living earth.",
                BibleTranslation.ASV to "Everything created was declared exceedingly good, and humankind was set in the garden to cultivate it faithfully and guard its flourishing.",
                BibleTranslation.DRA to "God saw all things that He had made, and they were very good; and He placed humanity in the garden of pleasure to work and keep it with reverence.",
                BibleTranslation.BBE to "God saw every tree, river, animal, and person and smiled because it was all very good—and asked us to love and take gentle care of our earth garden.",
                BibleTranslation.YLT to "God saw all that He had made—exceedingly good—and placed the human in the garden to serve it and to guard it.",
                BibleTranslation.RVR1909 to "Vio Dios todo lo que había hecho, y he aquí que era bueno en gran manera; y puso al ser humano en el huerto para que lo labrara y lo guardara.",
                BibleTranslation.VBL to "Dios contempló toda la creación y vio que era maravillosa, y nos confió la misión de cultivar y proteger con amor nuestra casa común.",
                BibleTranslation.TORRES_AMAT to "Miró Dios cuanto había creado y era sumamente bueno; confió el jardín de la tierra a la humanidad para trabajarlo y custodiarlo con gratitud.",
                BibleTranslation.SE1569 to "Todo cuanto creó el Señor era bueno en extremo, y nos llamó a cuidar y guardar el huerto de la vida.",
                BibleTranslation.SENCILLA to "Dios miró las flores, los mares, los animales y a todas las personas y vio que todo era precioso, y nos pidió cuidar mucho este hermoso planeta."
            )
        ),
        "scr_colossians_family" to LocalizedPassageMeta(
            titleEs = "Vestidos de Compasión y Gratitud",
            refEs = "Colosenses 3:12–15",
            insightEs = "Las virtudes son como prendas que elegimos vestir cada mañana: paciencia, humildad, perdón y gratitud unen al hogar en cada etapa.",
            familyEs = "Cada mañana pregunten: ¿qué virtud vestiremos hoy—paciencia, amabilidad o valentía?",
            renderings = mapOf(
                BibleTranslation.KJV to "Put on mercies, kindness, humbleness of mind, meekness, and longsuffering, forgiving one another; and above all put on charity, the bond of peace.",
                BibleTranslation.WEB to "Clothe yourselves with compassionate hearts, kindness, humility, patience, and forgiveness—and let love bind your home together in peace and thankfulness.",
                BibleTranslation.ASV to "Put on a heart of compassion, gentleness, lowliness, and forbearance, forgiving freely and letting peace and gratitude guide your hearts.",
                BibleTranslation.DRA to "Put ye on the bowels of mercy, benignity, humility, modesty, and patience, bearing with one another and giving thanks in charity.",
                BibleTranslation.BBE to "Each day choose to wear kindness, gentle words, patience, and quick forgiveness—and wrap everything in love and thankfulness.",
                BibleTranslation.YLT to "Clothe yourselves with tender compassions, kindness, humility, gentleness, patience, and above all love, which is the bond of harmony.",
                BibleTranslation.RVR1909 to "Vestíos de entrañable misericordia, de benignidad, de humildad, de mansedumbre, de paciencia, perdonándoos unos a otros; y sobre todo vestíos de amor, vínculo de paz.",
                BibleTranslation.VBL to "Vístanse cada día de compasión, amabilidad, humildad y paciencia; perdónense de corazón y dejen que el amor y la gratitud reinen en su familia.",
                BibleTranslation.TORRES_AMAT to "Revestíos de ternura, bondad, humildad y paciencia, sobrellevándoos con amor y dejando que la paz y la acción de gracias gobiernen vuestros corazones.",
                BibleTranslation.SE1569 to "Vestíos de misericordia, mansedumbre y perdón, y sobre todo de caridad, que une todo en armonía y paz.",
                BibleTranslation.SENCILLA to "Cada mañana podemos elegir ponernos la paciencia, la amabilidad y el perdón, y abrazar a nuestra familia con mucho amor y gratitud."
            )
        ),
        "scr_come_to_me" to LocalizedPassageMeta(
            titleEs = "Descanso Para Corazones Cansados",
            refEs = "Mateo 11:28–30",
            insightEs = "Jesús describe su propio corazón con dos palabras tiernas: manso y humilde. La vida espiritual es descansar en un amor misericordioso.",
            familyEs = "Dediquen una hora tranquila sin pantallas este fin de semana para descansar, leer o simplemente estar juntos.",
            renderings = mapOf(
                BibleTranslation.KJV to "Come unto me, all ye that labour and are heavy laden, and I will give you rest; for I am meek and lowly in heart, and ye shall find rest unto your souls.",
                BibleTranslation.WEB to "Come to me whenever you feel weary or weighed down, and I will give you gentle rest; learn from my humble, kind heart and your spirit will breathe easy again.",
                BibleTranslation.ASV to "Come unto me all who toil and carry heavy burdens; take my gentle way and learn from my humble heart, and you shall find deep rest for your souls.",
                BibleTranslation.DRA to "Come to me all you that labour and are burdened, and I will refresh you; for I am meek and humble of heart, and my burden is light.",
                BibleTranslation.BBE to "Whenever you feel tired or worried, come sit with me and rest; my heart is gentle and kind, and I will help make your load feel light.",
                BibleTranslation.YLT to "Come unto me all who are weary and burdened, and I will give you rest; learn from me, for I am gentle and humble in heart.",
                BibleTranslation.RVR1909 to "Venid a mí todos los que estáis trabajados y cargados, y yo os haré descansar; aprended de mí, que soy manso y humilde de corazón, y hallaréis descanso para vuestras almas.",
                BibleTranslation.VBL to "Acérquense a mí todos los que están cansados o agobiados y yo les daré descanso; mi corazón es tierno y humilde, y conmigo hallarán paz.",
                BibleTranslation.TORRES_AMAT to "Venid a mí cuantos sufrís y lleváis cargas pesadas, que yo os aliviaré; aprended de mi mansedumbre y humildad de corazón.",
                BibleTranslation.SE1569 to "Venid a mí los fatigados y cargados, que en mi corazón manso y humilde hallaréis reposo para el alma.",
                BibleTranslation.SENCILLA to "Cuando estés cansado o triste, ven conmigo a descansar. Mi corazón es suave y amable, y te ayudaré a sentir paz."
            )
        ),
        "scr_wedding_cana" to LocalizedPassageMeta(
            titleEs = "La Atención Tierna de María en Caná",
            refEs = "Juan 2:1–5",
            insightEs = "María notó una necesidad silenciosa antes que nadie y la llevó con serena confianza a Jesús. Su consejo amoroso siempre nos guía hacia el bien.",
            familyEs = "Practiquen notar pequeñas necesidades en casa—ordenar o ayudar antes de que alguien lo pida.",
            renderings = mapOf(
                BibleTranslation.KJV to "When the wine failed at the wedding feast, the mother of Jesus noticed gently and told Him, then said unto the servants: 'Whatsoever He saith unto you, do it.'",
                BibleTranslation.WEB to "At the wedding celebration, Mary noticed quietly that the hosts had run out of wine, brought their need to Jesus, and softly encouraged the helpers to trust His guidance.",
                BibleTranslation.ASV to "Seeing the hosts' quiet need, Jesus' mother spoke to Him with confidence and advised the attendants to follow whatever He asked.",
                BibleTranslation.DRA to "Noticing the shortage at the marriage feast, the mother of Jesus interceded tenderly and said to the waiters: 'Whatsoever He shall say to you, do ye.'",
                BibleTranslation.BBE to "At a happy family party, Mary noticed the hosts needed help before anyone else did; she asked Jesus with love and told the helpers to listen kindly to Him.",
                BibleTranslation.YLT to "Wine having run short, the mother of Jesus said to Him quietly, 'They have no wine,' and to the servants, 'Whatever He may say to you, do.'",
                BibleTranslation.RVR1909 to "Al faltar el vino en las bodas, la madre de Jesús se acercó con ternura a decírselo, y luego aconsejó a los sirvientes: 'Haced todo lo que Él os dijere.'",
                BibleTranslation.VBL to "En aquella fiesta familiar, María notó discretamente que faltaba vino, acudió a Jesús con confianza y animó a todos a seguir su consejo bondadoso.",
                BibleTranslation.TORRES_AMAT to "La Madre de Jesús advirtió la necesidad de los esposos antes que nadie, intercedió con dulzura ante su Hijo y dijo: 'Haced cuanto Él os diga.'",
                BibleTranslation.SE1569 to "Viendo la falta en la boda, María acudió con fe a Jesús y dijo a quienes servían: 'Haced lo que Él os indique.'",
                BibleTranslation.SENCILLA to "En una fiesta muy alegre, María vio rápido que faltaba algo y le pidió ayuda a Jesús con mucho cariño para que todos siguieran felices."
            )
        ),
        "scr_micah_ethics" to LocalizedPassageMeta(
            titleEs = "Hacer Justicia y Amar la Bondad",
            refEs = "Miqueas 6:8",
            insightEs = "Un resumen eterno de ética y moral: ser justos con cada persona, amar la misericordia cada día y caminar con humildad ante Dios.",
            familyEs = "Antes de decidir algo importante, pregunten: ¿es justo? ¿es amable? ¿es humilde?",
            renderings = mapOf(
                BibleTranslation.KJV to "He hath shewed thee what is good; and what doth the Lord require of thee, but to do justly, and to love mercy, and to walk humbly with thy God?",
                BibleTranslation.WEB to "You have been shown what is truly good: act with fairness toward everyone, delight in showing kindness, and walk humbly with God.",
                BibleTranslation.ASV to "What is asked of every person is clear: practice justice, cherish steadfast kindness, and walk humbly in reverence before God.",
                BibleTranslation.DRA to "I will show thee what is good: to do judgment, and to love mercy, and to walk solicitously and humbly with thy God.",
                BibleTranslation.BBE to "Being good is simple and clear: treat every person fairly, love being kind, and stay humble as you walk with God.",
                BibleTranslation.YLT to "He has declared to you what is good: to do justice, to love kindness, and to walk humbly with your God.",
                BibleTranslation.RVR1909 to "Él te ha declarado lo que es bueno: solamente hacer justicia, amar la misericordia y humillarte para andar con tu Dios.",
                BibleTranslation.VBL to "Dios te ha mostrado el camino bueno: trata a todos con justicia, ama practicar la bondad y camina con humildad cada día.",
                BibleTranslation.TORRES_AMAT to "Se te ha mostrado lo que agrada al Señor: obrar con rectitud, amar la misericordia y caminar con humildad en su presencia.",
                BibleTranslation.SE1569 to "Lo que es bueno y recto es claro: hacer justicia, amar la piedad y caminar humildemente ante Dios.",
                BibleTranslation.SENCILLA to "Ser bueno es muy claro: tratar a todos con justicia, disfrutar ayudando con cariño y caminar siempre con humildad."
            )
        ),
        "scr_let_children" to LocalizedPassageMeta(
            titleEs = "Acogiendo a los Niños con Amor",
            refEs = "Marcos 10:13–16",
            insightEs = "Jesús honró el asombro, la confianza y el corazón abierto de los niños como maestros para los adultos. Todo niño merece seguridad, paciencia y amor incondicional.",
            familyEs = "Escuchen hoy con atención y alegría las preguntas y sueños de los niños.",
            renderings = mapOf(
                BibleTranslation.KJV to "Suffer the little children to come unto me, and forbid them not: for of such is the kingdom of God. And He took them up in His arms and blessed them.",
                BibleTranslation.WEB to "Let the little children come freely to me and never turn them away, for God's kingdom belongs to hearts as open and trusting as theirs; then He embraced and blessed them.",
                BibleTranslation.ASV to "Welcome the children and do not hinder them; whoever receives God's love with childlike wonder enters into peace. And He held them warmly and blessed each one.",
                BibleTranslation.DRA to "Suffer the little children to come unto me, for the kingdom of heaven belongs to the simple of heart; and embracing them, He laid His hands upon them and blessed them.",
                BibleTranslation.BBE to "Let all the kids come close to me! God's happy kingdom belongs to trusting, joyful hearts just like theirs. And Jesus gave them a big gentle hug and blessing.",
                BibleTranslation.YLT to "Permit the little children to come unto me and do not hinder them, for of such is the reign of God; and taking them in His arms, He blessed them.",
                BibleTranslation.RVR1909 to "Dejad a los niños venir a mí y no se lo impidáis, porque de los tales es el reino de Dios; y tomándolos en sus brazos, los bendecía.",
                BibleTranslation.VBL to "Dejen que los niños se acerquen a mí con alegría, porque el reino de Dios pertenece a quienes tienen un corazón confiado como el suyo; y abrazándolos, los bendijo.",
                BibleTranslation.TORRES_AMAT to "Dejad que los pequeños vengan a mí, porque de los corazones sencillos es el reino de los cielos; y estrechándolos en sus brazos les dio su bendición.",
                BibleTranslation.SE1569 to "Permitid que los niños vengan a mí y no los detengáis, y abrazándolos con ternura los bendijo.",
                BibleTranslation.SENCILLA to "¡Dejen que todos los niños se acerquen a mí! Jesús los abrazó con mucho cariño y los bendijo porque su corazón alegre le encanta a Dios."
            )
        ),
        "scr_psalm_104" to LocalizedPassageMeta(
            titleEs = "Himno de la Tierra Viva",
            refEs = "Salmo 104:10–14, 24",
            insightEs = "Las Escrituras celebran la biodiversidad—manantiales, valles, fauna y cantos de aves—como un coro que alaba al Creador.",
            familyEs = "Aprendan juntos el nombre de un ave, árbol o flor silvestre cercana a su hogar esta semana.",
            renderings = mapOf(
                BibleTranslation.KJV to "Thou sendest springs into the valleys which give drink to every beast of the field, while birds sing among the branches; O Lord, in wisdom hast Thou made them all—the earth is full of Thy riches.",
                BibleTranslation.WEB to "Fresh springs flow through the valleys for every wild animal, and birds nest and sing in the green branches; how wonderful is Your wisdom across the whole living earth!",
                BibleTranslation.ASV to "Streams water the hills and meadows for all creatures of the earth, and songbirds lift their voices among the trees; every living work reflects divine wisdom.",
                BibleTranslation.DRA to "Thou sendest forth springs in the vales so every creature may drink and the birds of the air may sing among the leaves; how great are Thy works, O Lord!",
                BibleTranslation.BBE to "Clear streams give cool water to deer and wild animals, and cheerful birds sing in the leafy trees—the whole earth is full of God's wonderful creatures!",
                BibleTranslation.YLT to "Springs flow between hills giving drink to every living creature of the field; beside them birds sing from the foliage—in wisdom all has been made.",
                BibleTranslation.RVR1909 to "Tú envías las fuentes por los arroyos para que beban todas las bestias del campo y canten las aves entre las ramas; ¡cuán innumerables son tus obras, oh Señor! La tierra está llena de tus criaturas.",
                BibleTranslation.VBL to "Haces brotar manantiales en los valles para que beban todos los animales y los pájaros canten en los árboles; ¡qué sabia y hermosa es toda la vida que llena nuestra tierra!",
                BibleTranslation.TORRES_AMAT to "Conduces los arroyos entre las montañas para dar de beber a los seres vivientes mientras las aves cantan en el follaje; toda la tierra proclama tu sabiduría.",
                BibleTranslation.SE1569 to "Las fuentes riegan los valles y las aves cantan entre las ramas; con sabiduría hiciste todas las criaturas que llenan la tierra.",
                BibleTranslation.SENCILLA to "Los arroyos claros dan agua fresca a los animalitos y los pajaritos cantan felices en los árboles. ¡Qué planeta tan lindo y lleno de vida hizo Dios!"
            )
        )
    )

    fun localizedTitle(passage: ScripturePassage, language: AppLanguage): String =
        if (language == AppLanguage.SPANISH) passageCatalog[passage.id]?.titleEs ?: passage.title else passage.title

    fun localizedReference(passage: ScripturePassage, language: AppLanguage): String =
        if (language == AppLanguage.SPANISH) passageCatalog[passage.id]?.refEs ?: passage.reference else passage.reference

    fun localizedPassageText(passage: ScripturePassage, translation: BibleTranslation): String =
        passageCatalog[passage.id]?.renderings?.get(translation) ?: passage.passageText

    fun localizedInsight(passage: ScripturePassage, language: AppLanguage): String =
        if (language == AppLanguage.SPANISH) passageCatalog[passage.id]?.insightEs ?: passage.spiritualInsight else passage.spiritualInsight

    fun localizedFamilyApplication(passage: ScripturePassage, language: AppLanguage): String =
        if (language == AppLanguage.SPANISH) passageCatalog[passage.id]?.familyEs ?: passage.familyApplication else passage.familyApplication

    fun interpretationNote(lens: InterpretationLens, language: AppLanguage): String = when (lens) {
        InterpretationLens.ECUMENICAL -> if (language == AppLanguage.SPANISH) {
            "Mirada Universal: Este pasaje invita a todas las personas—sin importar su origen o creencia—a practicar la compasión, el respeto mutuo y la paz."
        } else {
            "Universal Lens: This passage welcomes every person—across all backgrounds and beliefs—into compassion, dignity, and peacemaking."
        }
        InterpretationLens.CATHOLIC -> if (language == AppLanguage.SPANISH) {
            "Tradición Católica y Mariana: Leído en comunión con los santos y el ejemplo humilde de la Virgen María, nos llama a unir oración, caridad y vida familiar."
        } else {
            "Catholic & Marian Lens: Read alongside the saints and Holy Mother Mary's gentle fiat, these words unite prayer, mercy, and faithful family life."
        }
        InterpretationLens.ORTHODOX -> if (language == AppLanguage.SPANISH) {
            "Mirada Contemplativa y Ortodoxa: Invita al silencio interior del corazón, la misericordia profunda y la reverencia por toda la creación transfigurada."
        } else {
            "Contemplative & Orthodox Lens: Invites stillness of heart, boundless mercy, and reverence for the sacred beauty of all creation."
        }
        InterpretationLens.PROTESTANT -> if (language == AppLanguage.SPANISH) {
            "Mirada del Evangelio: Destaca la gracia cercana de Dios, la confianza directa en Jesús y el fruto práctico del amor hacia el prójimo."
        } else {
            "Gospel-Centered Lens: Highlights God's accessible grace, direct trust in Jesus, and living out scripture through everyday kindness."
        }
        InterpretationLens.HISTORICAL -> if (language == AppLanguage.SPANISH) {
            "Contexto Histórico: En la Galilea y el Mediterráneo del siglo I, estas palabras rompían barreras sociales para dignificar a los humildes, los niños y los extranjeros."
        } else {
            "Historical Lens: In 1st-century Galilee and the ancient Mediterranean, these teachings crossed social boundaries to uplift the humble, children, and outsiders."
        }
        InterpretationLens.FAMILY_EARTH -> if (language == AppLanguage.SPANISH) {
            "Familia y Cuidado de la Tierra: Transforma la fe en hábitos concretos: escuchar con paciencia en casa, hablar con honestidad y proteger la naturaleza."
        } else {
            "Family & Earth Care Lens: Turns spiritual wisdom into daily habits—patient listening at home, moral integrity, and gentle stewardship of our planet."
        }
        InterpretationLens.ETHIOPIAN_ORTHODOX -> if (language == AppLanguage.SPANISH) {
            "Herencia Etíope Tewahedo (81 Libros): Lee la Escritura en continuidad con el antiguo canon Ge'ez de 81 libros (incluyendo 1 Enoc y Jubileos), destacando la creación, la oración litúrgica y la misericordia divina."
        } else {
            "Ethiopian Tewahedo Lens (81-Book Canon): Reads Scripture within the ancient Ge'ez 81-book tradition (including 1 Enoch & Jubilees), emphasizing cosmic wonder, liturgy, and faithful endurance."
        }
        InterpretationLens.LATTER_DAY_SAINT -> if (language == AppLanguage.SPANISH) {
            "Iglesia de Jesucristo (SUD y Libro de Mormón): Une la Biblia y el Libro de Mormón como testigos paralelos de Jesucristo, la guía personal del Espíritu Santo, el servicio desinteresado y el amor eterno en la familia."
        } else {
            "Latter-day Saint & Book of Mormon Lens: Unites the Holy Bible and The Book of Mormon as companion witnesses of Jesus Christ, personal revelation through the Holy Ghost, service, and eternal family love."
        }
        InterpretationLens.JEHOVAHS_WITNESS -> if (language == AppLanguage.SPANISH) {
            "Testigos de Jehová y Esperanza del Reino: Honra el nombre personal de Dios Jehová (YHWH, Salmo 83:18), el estudio cuidadoso de las Escrituras, a Cristo Jesús como Hijo de Dios y Rey del Reino celestial, el amor al prójimo en la predicación y la esperanza de paz eterna en un Paraíso en la Tierra (Salmo 37:29)."
        } else {
            "Jehovah's Witnesses & Kingdom Hope Lens: Honors God's personal name Jehovah (YHWH, Psalm 83:18), careful Bible study, Christ Jesus as God's Son and King of God's Kingdom, neighborly ministry, peaceful neutrality, and the promise of a restored Paradise Earth (Psalm 37:29; Revelation 21:3–4)."
        }
    }

    val spanishDevotionals: List<DailyDevotional> = listOf(
        DailyDevotional(
            id = "dev_love_all",
            title = "Caminar en Amor Sereno",
            timeLabel = "Reflexión Diaria",
            scriptureReference = "Juan 13:34–35",
            scriptureVerse = "Un mandamiento nuevo os doy: que os améis unos a otros con la misma ternura con que yo os he amado.",
            reflection = "La verdadera fortaleza espiritual nunca es dura ni gritona. Jesús nos invita a mirar a cada ser humano—sin importar su cultura, origen o creencias—como un prójimo valioso digno de respeto y escucha. La Santísima Madre María vivió este amor sencillo cada día en Nazaret.",
            prayer = "Señor bondadoso y dulce Madre María, ablanden nuestro corazón hoy. Que nuestras palabras traigan consuelo, nuestras manos ofrezcan ayuda y nuestro hogar sea refugio de respeto para toda vida. Amén.",
            familyPractice = "Durante la cena de hoy, inviten a cada persona a compartir un gesto amable que vio en alguien más.",
            earthCareAction = "Sal dos minutos al aire libre, agradece por los árboles, el aire y el suelo, y recoge un residuo que encuentres en el camino.",
            virtueTag = "Amor Universal"
        ),
        DailyDevotional(
            id = "dev_earth_steward",
            title = "Cuidando Nuestra Casa Común",
            timeLabel = "Bendición de la Creación",
            scriptureReference = "Salmo 24:1 y Génesis 2:15",
            scriptureVerse = "Del Señor es la tierra y toda su plenitud, el mundo y cuantos habitan en él.",
            reflection = "Cuidar la tierra es un acto de gratitud y amor por las generaciones futuras. Así como San Francisco alabó al Hermano Sol y la Hermana Agua, Jesús nos recordó que Dios no olvida ni a un solo pajarillo.",
            prayer = "Creador del cielo, el mar y todo aliento de vida, enséñanos humildad como guardianes de tu tierra. Guía a nuestra familia a vivir con sencillez y proteger la creación con alegría. Amén.",
            familyPractice = "Elijan juntos un hábito ecológico esta semana—ahorrar agua, cuidar plantas o apagar luces sin uso—como bendición familiar.",
            earthCareAction = "Riega una planta con gratitud o deja agua limpia al aire libre para las aves.",
            virtueTag = "Cuidado de la Tierra"
        ),
        DailyDevotional(
            id = "dev_mary_magnificat",
            title = "Un Corazón Que Siembra Paz",
            timeLabel = "Devocional Mariano",
            scriptureReference = "Lucas 1:46–49",
            scriptureVerse = "Mi alma engrandece al Señor y mi espíritu se llena de alegría en Dios, que mira con ternura la sencillez del corazón.",
            reflection = "Cuando María cruzó las colinas para ayudar a su prima Isabel, llevó alegría y servicio unidos. Su canto nos recuerda que la verdadera grandeza se mide en humildad, compasión y apoyo a quienes más lo necesitan.",
            prayer = "Santísima Madre María, enséñanos tu confianza serena cuando el camino parece incierto. Ayúdanos a recibir cada día con gratitud, paciencia y dulzura en nuestro hogar. Amén.",
            familyPractice = "Llama o envía un mensaje cariñoso a un familiar mayor o a un amigo que agradecerá una voz cálida hoy.",
            earthCareAction = "Prepara una comida sencilla agradeciendo por los agricultores y la generosidad de la tierra.",
            virtueTag = "Humildad y Alegría"
        ),
        DailyDevotional(
            id = "dev_beatitudes_peace",
            title = "Dichosos los Constructores de Paz",
            timeLabel = "Meditación de Virtud",
            scriptureReference = "Mateo 5:9",
            scriptureVerse = "Bienaventurados los que trabajan por la paz, porque ellos serán llamados hijos de Dios.",
            reflection = "La paz comienza dentro de nuestro propio corazón antes de llegar al mundo. Cuando surge tensión, respirar con calma, escuchar primero y responder con suavidad convierte el conflicto en entendimiento.",
            prayer = "Príncipe de la Paz, aquieta nuestros pensamientos apresurados. Donde haya desacuerdo en casa o en la comunidad, ayúdanos a escuchar con paciencia y tender puentes de respeto. Amén.",
            familyPractice = "Practiquen la 'Pausa de Paz': antes de contestar con molestia, respiren profundo tres veces y pidan bondad.",
            earthCareAction = "Dedica cinco minutos sin pantallas a escuchar los sonidos naturales del viento, la lluvia o las aves.",
            virtueTag = "Paz"
        ),
        DailyDevotional(
            id = "dev_family_hearth",
            title = "Amor Paciente y Bondadoso",
            timeLabel = "Reflexión Familiar",
            scriptureReference = "1 Corintios 13:4–7",
            scriptureVerse = "El amor es paciente y servicial; no es envidioso ni orgulloso, todo lo disculpa, todo lo cree y todo lo espera con ternura.",
            reflection = "Las familias sanas no se construyen sobre la perfección, sino sobre el perdón diario, la honestidad y la ternura fiel. Cada pequeño gesto de paciencia siembra seguridad y alegría duraderas.",
            prayer = "Señor Jesús, que creciste en sabiduría y gracia en el hogar de María y José, bendice nuestra familia. Enséñanos a perdonar pronto, hablar con verdad y cuidarnos mutuamente. Amén.",
            familyPractice = "Compartan una breve bendición antes de dormir: 'Que la paz descanse en tu corazón y en este hogar.'",
            earthCareAction = "Reutiliza o repara un objeto en casa hoy en lugar de desecharlo.",
            virtueTag = "Virtud Familiar"
        )
    )

    fun devotionalsFor(language: AppLanguage): List<DailyDevotional> =
        if (language == AppLanguage.SPANISH) spanishDevotionals else OfflineScriptureData.dailyDevotionals
}
