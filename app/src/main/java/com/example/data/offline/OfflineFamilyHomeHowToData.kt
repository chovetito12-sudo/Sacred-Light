package com.example.data.offline

enum class FamilyHowToCategory(
    val labelEn: String,
    val labelEs: String,
    val isPracticalHowTo: Boolean
) {
    FAMILY_VALUES_ETHICS("Family, Morals & Ethics", "Familia, Moral y Ética", false),
    SELF_HELP_WELLNESS("Wholesome Self-Help", "Superación y Paz", false),
    KNITTING_SEWING("Knitting & Sewing", "Tejido y Costura", true),
    COOKING_PRESERVING("Cooking & Pantry", "Cocina y Panadería", true),
    GARDENING_NATURE("Gardening & Compost", "Huerta y Composta", true),
    FISHING_OUTDOORS("Fishing & Outdoors", "Pesca y Naturaleza", true),
    CARPENTRY_WELDING("Carpentry & Welding", "Carpintería y Soldadura", true),
    SCIENCE_PROSPECTING("Science & Prospecting", "Ciencia y Geología", true),
    ENGINEERING_ARCHITECTURE("Engineering & Architecture", "Ingeniería y Arquitectura", true),
    SELF_SUFFICIENCY("Self-Sufficient Living", "Vida Autosuficiente", true)
}

data class FamilyHowToGuide(
    val id: String,
    val category: FamilyHowToCategory,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val levelBadgeEn: String,
    val levelBadgeEs: String,
    val toolsAndMaterialsEn: List<String>,
    val toolsAndMaterialsEs: List<String>,
    val stepsEn: List<String>,
    val stepsEs: List<String>,
    val safetyAndEthicsEn: String,
    val safetyAndEthicsEs: String,
    val virtueReflectionEn: String,
    val virtueReflectionEs: String
) {
    fun displayTitle(isEs: Boolean) = if (isEs) titleEs else titleEn
    fun displaySubtitle(isEs: Boolean) = if (isEs) subtitleEs else subtitleEn
    fun displayLevel(isEs: Boolean) = if (isEs) levelBadgeEs else levelBadgeEn
    fun displayTools(isEs: Boolean) = if (isEs) toolsAndMaterialsEs else toolsAndMaterialsEn
    fun displaySteps(isEs: Boolean) = if (isEs) stepsEs else stepsEn
    fun displaySafety(isEs: Boolean) = if (isEs) safetyAndEthicsEs else safetyAndEthicsEn
    fun displayVirtue(isEs: Boolean) = if (isEs) virtueReflectionEs else virtueReflectionEn
}

/**
 * 100% offline Family, Home, Morals, Values, Ethics, Wholesome Self-Help &
 * Practical Self-Sufficient "How-To" Workshop Encyclopedia.
 */
object OfflineFamilyHomeHowToData {

    private val coreGuides: List<FamilyHowToGuide> = listOf(
        // ==================== 1. FAMILY, MORALS, VALUES & ETHICS ====================
        FamilyHowToGuide(
            id = "fam_golden_rule_virtues",
            category = FamilyHowToCategory.FAMILY_VALUES_ETHICS,
            titleEn = "Morals, Values & the Four Cardinal Virtues at Home",
            titleEs = "Moral, Valores y las Cuatro Virtudes Cardinales en el Hogar",
            subtitleEn = "Building a household anchored in Prudence, Justice, Fortitude, Temperance, and Christ-like kindness.",
            subtitleEs = "Construye un hogar cimentado en Prudencia, Justicia, Fortaleza, Templanza y bondad.",
            levelBadgeEn = "All Ages • Family Charter",
            levelBadgeEs = "Todas las Edades • Valores",
            toolsAndMaterialsEn = listOf(
                "A family notebook or poster board",
                "15 quiet minutes around the kitchen table",
                "A willingness to listen to every voice—young and old"
            ),
            toolsAndMaterialsEs = listOf(
                "Un cuaderno o cartulina familiar",
                "15 minutos tranquilos alrededor de la mesa",
                "Disposición para escuchar a niños y mayores por igual"
            ),
            stepsEn = listOf(
                "Prudence (Wise Choices): Pause before reacting in anger; ask 'What choice brings lasting peace and honors everyone's dignity?'",
                "Justice (Fairness & Honesty): Keep promises, return borrowed items in better shape, speak truthfully without cruelty, and share chores fairly.",
                "Fortitude (Gentle Courage): Stand up kindly for someone left out, admit mistakes quickly, and persevere when a job is hard.",
                "Temperance (Healthy Balance): Practice moderation with screens, sweets, spending, and speech—making room for gratitude and rest.",
                "Write 5 short Family House Values together (e.g., 'We speak with gentleness', 'We help without being asked', 'We forgive before sunset') and hang them where everyone sees them."
            ),
            stepsEs = listOf(
                "Prudencia (Decisiones Sabias): Haz una pausa antes de responder con enojo y pregúntate qué decisión trae paz verdadera.",
                "Justicia (Honestidad y Equidad): Cumple tu palabra, cuida lo prestado, di la verdad con cariño y comparte los deberes del hogar.",
                "Fortaleza (Valentía Serena): Defiende con respeto a quien lo necesita, reconoce tus errores con humildad y persevera en lo difícil.",
                "Templanza (Equilibrio Sano): Practica la moderación con pantallas, compras, comida y palabras, dando espacio a la gratitud.",
                "Escriban juntos 5 Valores de Nuestro Hogar y colóquenlos en un lugar visible para celebrarlos cada semana."
            ),
            safetyAndEthicsEn = "Healthy family discipline guides with firm love, never humiliation or harshness. Respect every child's and elder's dignity.",
            safetyAndEthicsEs = "La buena formación familiar guía con amor firme, nunca con humillación ni dureza. Honra siempre la dignidad de todos.",
            virtueReflectionEn = "“Do to others whatever you would have them do to you.” — Matthew 7:12",
            virtueReflectionEs = "«Traten a los demás como quieren que los demás los traten a ustedes.» — Mateo 7:12"
        ),
        FamilyHowToGuide(
            id = "fam_peaceful_communication",
            category = FamilyHowToCategory.FAMILY_VALUES_ETHICS,
            titleEn = "Loving Family Communication, Forgiveness & Elder Honor",
            titleEs = "Comunicación Amorosa en Familia, Perdón y Honra a los Mayores",
            subtitleEn = "Simple habits that turn household tension into understanding, warmth, and unity.",
            subtitleEs = "Hábitos sencillos que transforman tensiones en escucha, ternura y unidad familiar.",
            levelBadgeEn = "Parents, Couples & Youth",
            levelBadgeEs = "Padres, Parejas y Jóvenes",
            toolsAndMaterialsEn = listOf(
                "Phone-free family mealtime at least 4 evenings a week",
                "Weekly 'Gratitude & Check-In' circle"
            ),
            toolsAndMaterialsEs = listOf(
                "Comidas familiares sin celulares al menos 4 veces por semana",
                "Círculo semanal de gratitud y escucha"
            ),
            stepsEn = listOf(
                "Use 'I feel / I need' statements instead of blame ('I felt overwhelmed when dishes piled up; could we tackle them together?').",
                "Practice active listening: let the other person finish completely, then repeat back what you heard before offering advice.",
                "Repair quickly: a sincere 3-part apology names what happened, acknowledges the hurt, and commits to doing better.",
                "Honor grandparents and elders: call weekly, record their favorite family recipes and life stories, and invite kids to learn their crafts.",
                "End each night with one spoken blessing or thank-you to every person in the home."
            ),
            stepsEs = listOf(
                "Usa frases en primera persona («Me sentí abrumado y necesito ayuda») en lugar de reproches.",
                "Escucha sin interrumpir: deja que el otro termine y confirma lo que entendiste antes de opinar.",
                "Repara pronto: una disculpa sincera reconoce lo ocurrido, valida el sentimiento del otro y busca enmendarlo.",
                "Honra a abuelos y mayores: llámalos cada semana, guarda sus recetas e historias y deja que enseñen sus oficios a los niños.",
                "Termina cada noche dando una palabra de gratitud o bendición a cada miembro de la casa."
            ),
            safetyAndEthicsEn = "Never stay silent in situations of abuse or danger—healthy love always includes safety, accountability, and professional support when needed.",
            safetyAndEthicsEs = "El verdadero amor siempre incluye seguridad y respeto; busca ayuda profesional o de confianza ante cualquier situación de peligro.",
            virtueReflectionEn = "“Be quick to listen, slow to speak, and slow to anger.” — James 1:19",
            virtueReflectionEs = "«Sean prontos para escuchar, lentos para hablar y lentos para enojarse.» — Santiago 1:19"
        ),
        FamilyHowToGuide(
            id = "fam_digital_wisdom_ethics",
            category = FamilyHowToCategory.FAMILY_VALUES_ETHICS,
            titleEn = "Everyday Ethics, Integrity & Family Digital Wisdom",
            titleEs = "Ética Cotidiana, Integridad y Sabiduría Digital en Casa",
            subtitleEn = "Raising honest, tech-wise children and protecting peace of mind in an always-online world.",
            subtitleEs = "Formando hijos íntegros y protegiendo la paz del hogar en el mundo digital.",
            levelBadgeEn = "Modern Household Guide",
            levelBadgeEs = "Hogar Moderno",
            toolsAndMaterialsEn = listOf(
                "A shared kitchen charging basket for overnight phones",
                "Offline family hobbies (music, gardening, board games, crafts)"
            ),
            toolsAndMaterialsEs = listOf(
                "Una cesta en la cocina para cargar teléfonos de noche",
                "Pasatiempos sin pantalla (música, huerta, juegos, manualidades)"
            ),
            stepsEn = listOf(
                "Park phones in a common room 45 minutes before sleep to protect restful sleep and family conversation.",
                "Apply the 'Front-Page & Kindness Test' before posting online: Is it true? Is it kind? Is it necessary? Does it protect privacy?",
                "Teach kids critical thinking: verify claims from trusted sources, never share passwords or home addresses, and always tell a trusted adult if something feels uncomfortable.",
                "Replace passive scrolling with active creating: learning an instrument, sketching, baking, repairing a bike, or volunteering."
            ),
            stepsEs = listOf(
                "Deja los teléfonos cargando en la sala o cocina 45 minutos antes de dormir para descansar mejor.",
                "Aplica el filtro antes de publicar en línea: ¿Es verdad? ¿Es amable? ¿Es necesario? ¿Cuida la privacidad?",
                "Enseña pensamiento crítico a los niños: verificar fuentes, nunca compartir contraseñas ni dirección, y avisar siempre a un adulto de confianza.",
                "Cambia el consumo pasivo por creación activa: tocar música, cocinar, reparar cosas, cultivar o servir al prójimo."
            ),
            safetyAndEthicsEn = "Integrity means doing what is right even when nobody is watching—both offline and online.",
            safetyAndEthicsEs = "La integridad es hacer el bien incluso cuando nadie nos ve, tanto en persona como en internet.",
            virtueReflectionEn = "“Whatever is true, honorable, just, pure, lovely, and gracious—think about these things.” — Philippians 4:8",
            virtueReflectionEs = "«Todo lo verdadero, noble, justo, puro, amable y digno de alabanza, tenedlo en cuenta.» — Filipenses 4:8"
        ),

        // ==================== 2. WHOLESOME SELF-HELP & PERSONAL GROWTH ====================
        FamilyHowToGuide(
            id = "self_peace_habits_anxiety",
            category = FamilyHowToCategory.SELF_HELP_WELLNESS,
            titleEn = "Calming Stress, Building Good Habits & Daily Purpose",
            titleEs = "Calmar el Estrés, Crear Buenos Hábitos y Propósito Diario",
            subtitleEn = "Practical, grounded self-help routines for mental clarity, courage, and steady growth.",
            subtitleEs = "Rutinas prácticas para serenidad mental, constancia y crecimiento personal.",
            levelBadgeEn = "Daily Self-Help",
            levelBadgeEs = "Superación Diaria",
            toolsAndMaterialsEn = listOf(
                "5 minutes each morning & evening",
                "Small pocket notebook or the Sacred Light Journal tab"
            ),
            toolsAndMaterialsEs = listOf(
                "5 minutos cada mañana y noche",
                "Libreta pequeña o la pestaña Diario de Luz Sagrada"
            ),
            stepsEn = listOf(
                "Box Breathing for Instant Calm: inhale 4 seconds, hold 4 seconds, exhale gently 6 seconds—repeat 5 cycles to quiet your nervous system.",
                "The 2-Minute Rule for Procrastination: shrink any daunting task to a tiny 2-minute first action (wash one dish, write one paragraph, put on walking shoes).",
                "Stack New Habits: tie a healthy habit to an existing routine ('Right after morning coffee, I stretch for 5 minutes and read one Psalm').",
                "Evening 3-3-1 Reflection: write 3 things you're grateful for, 3 small wins from today, and 1 priority for tomorrow.",
                "Guard your sleep, sunlight, hydration, and friendships—a rested body makes wise decisions far easier."
            ),
            stepsEs = listOf(
                "Respiración Serena: inhala 4 segundos, mantén 4 segundos y exhala suavemente en 6 segundos durante 5 ciclos.",
                "Regla de los 2 Minutos contra la postergación: reduce una tarea grande a un paso pequeño de 2 minutos para empezar con impulso.",
                "Encadena Hábitos: une un buen hábito nuevo a uno ya fijo («Después del café matutino, camino 10 minutos y leo un Salmo»).",
                "Reflexión Nocturna 3-3-1: anota 3 motivos de gratitud, 3 pequeños logros del día y 1 prioridad clara para mañana.",
                "Cuida el descanso, la luz solar, el agua y las amistades sanas: un cuerpo descansado piensa con mayor claridad."
            ),
            safetyAndEthicsEn = "Self-help habits strengthen everyday resilience, and seeking a licensed counselor or doctor during deep grief or persistent anxiety is a sign of wisdom and strength.",
            safetyAndEthicsEs = "Los buenos hábitos fortalecen tu día a día; acudir a un médico o terapeuta ante tristeza profunda o ansiedad persistente es un acto de valentía y sabiduría.",
            virtueReflectionEn = "“Be not afraid… step by step, small faithfulness builds a cathedral of peace.” — Luke 16:10",
            virtueReflectionEs = "«Quien es fiel en lo poco, también lo es en lo mucho.» — Lucas 16:10"
        ),
        FamilyHowToGuide(
            id = "self_household_budget_stewardship",
            category = FamilyHowToCategory.SELF_HELP_WELLNESS,
            titleEn = "Wise Household Budgeting, Debt Freedom & Generous Stewardship",
            titleEs = "Presupuesto Familiar Sabio, Libertad Financiera y Generosidad",
            subtitleEn = "Simple zero-stress money habits that protect your family and reduce financial worry.",
            subtitleEs = "Hábitos financieros sencillos para cuidar tu hogar y vivir con tranquilidad.",
            levelBadgeEn = "Home Stewardship",
            levelBadgeEs = "Economía del Hogar",
            toolsAndMaterialsEn = listOf(
                "Monthly income & bills summary",
                "Envelopes or simple category tracker"
            ),
            toolsAndMaterialsEs = listOf(
                "Lista de ingresos y gastos mensuales",
                "Sobres o libreta sencilla de categorías"
            ),
            stepsEn = listOf(
                "Track every dollar for 30 days without judgment so you see clearly where money actually goes.",
                "Divide income with clear priorities: Essentials (housing, food, utilities), Emergency Cushion (build 1 month, then 3–6 months), Debt Snowball/Avalanche, Generosity/Charity, and Family Joy.",
                "Apply the 48-Hour Pause before non-essential purchases over $30—most impulse wants fade peacefully after two days.",
                "Cook from whole staples (beans, rice, oats, seasonal produce, homemade bread) and repair items before replacing—often saving 25–40% monthly.",
                "Hold a friendly 15-minute monthly family budget meeting with zero blame, celebrating progress together."
            ),
            stepsEs = listOf(
                "Registra cada gasto durante 30 días sin juzgarte para ver con claridad a dónde va el dinero.",
                "Organiza tus ingresos con orden: Esenciales (hogar, comida, servicios), Fondo de Emergencia, Pago de Deudas, Caridad y Ahorro Familiar.",
                "Aplica la Pausa de 48 Horas antes de compras no esenciales: muchos impulsos desaparecen al segundo día.",
                "Cocina con ingredientes naturales (frijoles, arroz, avena, verduras de temporada, pan casero) y repara antes de reemplazar.",
                "Haz una reunión familiar breve cada mes para revisar metas con calma y celebrar avances."
            ),
            safetyAndEthicsEn = "Steer clear of predatory high-interest loans and get-rich-quick schemes. Honest work, steady saving, and living within your means bring lasting peace.",
            safetyAndEthicsEs = "Evita préstamos abusivos y promesas de dinero fácil. El trabajo honesto, el ahorro constante y la sobriedad traen paz duradera.",
            virtueReflectionEn = "“Where your treasure is, there also will your heart be.” — Matthew 6:21",
            virtueReflectionEs = "«Donde está tu tesoro, allí estará también tu corazón.» — Mateo 6:21"
        ),

        // ==================== 3. KNITTING & SEWING ====================
        FamilyHowToGuide(
            id = "howto_knitting_beginner_scarf",
            category = FamilyHowToCategory.KNITTING_SEWING,
            titleEn = "How to Knit: Cast On, Knit Stitch & Warm Family Scarf",
            titleEs = "Cómo Tejer a Dos Agujas: Montar Puntos y Bufanda Familiar",
            subtitleEn = "Learn timeless relaxing hand-knitting from your very first loop to a finished cozy scarf.",
            subtitleEs = "Aprende a tejer desde el primer nudo corredizo hasta terminar una bufanda cálida.",
            levelBadgeEn = "Beginner • Ages 8+",
            levelBadgeEs = "Principiante • 8+ años",
            toolsAndMaterialsEn = listOf(
                "Medium worsted-weight yarn (#4 wool or soft cotton)",
                "Size US 8 (5.0 mm) bamboo or wood knitting needles (wood grips yarn gently!)",
                "Blunt tapestry needle & small scissors"
            ),
            toolsAndMaterialsEs = listOf(
                "Estambre grosor medio (#4 lana o algodón suave)",
                "Agujas de bambú o madera de 5.0 mm (sujetan mejor el hilo)",
                "Aguja lanera sin punta y tijeras pequeñas"
            ),
            stepsEn = listOf(
                "Make a Slip Knot: form a loop leaving a 6-inch tail, pull the working yarn through the loop, slip it onto your left needle, and snug it gently.",
                "Cast On 24 Stitches (Long-Tail or Knitted Cast-On): keep stitches loose enough to slide easily along the needle.",
                "Master the Knit Stitch ('In, Around, Through, Off'): insert right needle front-to-back into the first stitch, wrap working yarn counter-clockwise around the right needle, pull new loop through, and slide old stitch off left needle.",
                "Knit every row (Garter Stitch) for soft, squishy, non-curling fabric until the scarf reaches 55–60 inches long.",
                "Bind Off: knit 2 stitches, lift the 1st stitch over the 2nd and off the needle; repeat across until 1 loop remains, cut yarn leaving 6 inches, pull tail through, and weave tails cleanly into edges."
            ),
            stepsEs = listOf(
                "Haz un nudo corredizo dejando 15 cm de cola, colócalo en la aguja izquierda sin apretar demasiado.",
                "Monta 24 puntos de manera suave para que puedan deslizarse con facilidad por la aguja.",
                "Domina el Punto Derecho («Entra, Envuelve, Saca, Suelta»): introduce la aguja derecha de frente hacia atrás, envuelve el estambre, saca la lazada nueva y suelta el punto viejo.",
                "Teje todas las vueltas en punto derecho (punto musgo o bobo) hasta alcanzar 140–150 cm de largo.",
                "Cierra los puntos: teje 2 puntos, pasa el primero por encima del segundo; repite hasta el último, corta dejando 15 cm y esconde las hebras con aguja lanera."
            ),
            safetyAndEthicsEn = "Keep scissors and needle tips capped when not in use, and store yarn away from curious pets who might swallow thread.",
            safetyAndEthicsEs = "Guarda tijeras y agujas con protectores y mantén el estambre lejos de mascotas que puedan tragar hilo.",
            virtueReflectionEn = "Every stitch can become a silent prayer of warmth for the loved one or neighbor who will wear your work.",
            virtueReflectionEs = "Cada puntada puede convertirse en una oración silenciosa de abrigo para quien usará tu tejido."
        ),
        FamilyHowToGuide(
            id = "howto_sewing_mending_basics",
            category = FamilyHowToCategory.KNITTING_SEWING,
            titleEn = "How to Hand-Sew, Replace a Button & Mend Torn Clothes",
            titleEs = "Cómo Coser a Mano, Pegar un Botón y Zurcir Ropa",
            subtitleEn = "Save money and cut textile waste by mastering running stitch, backstitch, buttons, and durable patches.",
            subtitleEs = "Ahorra dinero y cuida el planeta dominando hilván, pespunte, botones y parches duraderos.",
            levelBadgeEn = "Essential Home Skill",
            levelBadgeEs = "Habilidad Esencial",
            toolsAndMaterialsEn = listOf(
                "Assorted hand-sewing needles & sharp fabric scissors",
                "Strong all-purpose polyester/cotton thread & spare buttons",
                "Straight pins, thimble, and scrap cotton/denim patch fabric"
            ),
            toolsAndMaterialsEs = listOf(
                "Agujas de coser a mano y tijeras de tela",
                "Hilo resistente de algodón/poliéster y botones de repuesto",
                "Alfileres, dedal y retazos de tela o mezclilla para parches"
            ),
            stepsEn = listOf(
                "Thread & Knot: cut an arm's-length strand (longer knots easily), thread needle, double it for extra strength on buttons, and tie a clean tail knot.",
                "Strong Backstitch (for ripped seams): bring needle up one stitch ahead, push down one stitch behind, come up one stitch ahead again—creates a machine-strong seam.",
                "Sew a 4-Hole Button: anchor thread on the wrong side, come up through hole 1 and down hole 2 (make an X or parallel bars 4–5 times), place a toothpick under the button to create a small thread shank, wrap thread 3 times under the button, and knot securely underneath.",
                "Patch Jeans or Work Shirts: cut a patch 1 inch larger than the tear on all sides, pin it behind the hole, trim loose frays, and sew neat whip-stitches around the hole's edge plus a reinforcement box around the patch perimeter."
            ),
            stepsEs = listOf(
                "Enhebra un tramo de hilo del largo de tu antebrazo (más largo se enreda), haz un nudo firme al final.",
                "Pespunte Fuerte (para costuras rotas): saca la aguja un paso adelante, vuelve un paso atrás y avanza de nuevo; queda tan firme como máquina de coser.",
                "Pegar un Botón de 4 Hoyos: fija el hilo al revés, pasa en X o paralelo 5 veces dejando un pequeño margen (puedes poner un palillo debajo), da 3 vueltas al cuello del botón y remata atrás.",
                "Parchear Pantalones o Camisas: corta un parche 2.5 cm más grande que la rotura, sujétalo por dentro con alfileres y cose el borde con puntada pareja."
            ),
            safetyAndEthicsEn = "Always pin needles into a pincushion—never hold needles or pins in your mouth, and count them back into the tin when finished.",
            safetyAndEthicsEs = "Usa siempre un alfiletero; nunca sostengas agujas o alfileres en la boca y guárdalos al terminar.",
            virtueReflectionEn = "Mending what we own honors the workers who wove the cloth and reduces waste on God's Earth.",
            virtueReflectionEs = "Remendar nuestra ropa honra el trabajo de quienes la confeccionaron y reduce residuos en la Tierra."
        ),

        // ==================== 4. COOKING & PANTRY ====================
        FamilyHowToGuide(
            id = "howto_rustic_bread_scratch",
            category = FamilyHowToCategory.COOKING_PRESERVING,
            titleEn = "How to Bake Rustic 4-Ingredient Artisan Family Bread",
            titleEs = "Cómo Hornear Pan Artesanal Familiar de 4 Ingredientes",
            subtitleEn = "Crisp golden crust, tender crumb, pennies per loaf—no stand mixer needed!",
            subtitleEs = "Corteza crujiente, miga suave y muy económico—¡sin batidora eléctrica!",
            levelBadgeEn = "Kitchen Classic • All Ages",
            levelBadgeEs = "Clásico de Cocina",
            toolsAndMaterialsEn = listOf(
                "3 cups all-purpose or bread flour (375 g)",
                "1½ cups warm water (105°F / 40°C)",
                "1½ teaspoons salt + ½ teaspoon instant dry yeast",
                "Large mixing bowl, parchment paper & oven-safe lidded pot (Dutch oven) or baking sheet"
            ),
            toolsAndMaterialsEs = listOf(
                "3 tazas de harina de trigo (375 g)",
                "1½ tazas de agua tibia (40 °C)",
                "1½ cucharaditas de sal + ½ cucharadita de levadura seca instantánea",
                "Tazón grande, papel encerado y olla apta para horno con tapa o charola"
            ),
            stepsEn = listOf(
                "Whisk flour, salt, and yeast in a large bowl; stir in warm water with a wooden spoon until a shaggy, sticky dough forms (30 seconds).",
                "Cover bowl with a clean damp towel and let rest at room temperature 8–12 hours (or 3 hours using 1½ tsp yeast for same-day bread) until bubbly and doubled.",
                "Dust your counter lightly with flour, fold the dough edges inward 4 times into a round ball, and rest 30 minutes on parchment paper.",
                "Preheat oven to 450°F (230°C) with the empty lidded pot inside for 20 minutes; carefully lift dough on parchment into the hot pot, slash an X on top, cover, and bake 30 minutes.",
                "Remove lid and bake 12–15 minutes more until deep golden brown. Cool at least 45 minutes on a rack before slicing so the steam finishes setting the crumb!"
            ),
            stepsEs = listOf(
                "Mezcla harina, sal y levadura en un tazón grande; agrega el agua tibia y remueve 30 segundos hasta integrar una masa pegajosa.",
                "Cubre con un paño limpio y deja fermentar 8–12 horas a temperatura ambiente (o 3 horas usando 1½ cdtas de levadura) hasta duplicar su tamaño.",
                "En una mesa ligeramente enharinada, dobla los bordes hacia el centro formando una bola redonda y deja reposar 30 minutos sobre papel para hornear.",
                "Precalienta el horno a 230 °C con la olla tapada dentro por 20 minutos; coloca el pan con cuidado, haz un corte en cruz arriba y hornea tapado 30 minutos.",
                "Destapa y hornea 12–15 minutos más hasta dorar. Deja enfriar 45 minutos antes de cortar para que la miga quede perfecta."
            ),
            safetyAndEthicsEn = "Always use thick dry oven mitts when handling a 450°F pot; wet potholders conduct steam heat instantly.",
            safetyAndEthicsEs = "Usa siempre guantes de horno secos y gruesos al tomar la olla caliente; los trapos húmedos transmiten quemaduras al instante.",
            virtueReflectionEn = "“Give us this day our daily bread.” Baking bread fills a home with fragrance, gratitude, and hospitality.",
            virtueReflectionEs = "«Danos hoy nuestro pan de cada día.» Hornear pan llena el hogar de aroma, gratitud y hospitalidad."
        ),
        FamilyHowToGuide(
            id = "howto_scratch_stock_preserving",
            category = FamilyHowToCategory.COOKING_PRESERVING,
            titleEn = "Zero-Waste Broth, Fermented Pickles & Pantry Basics",
            titleEs = "Caldos Cero Desperdicio, Encurtidos y Despensa Casera",
            subtitleEn = "Turn kitchen trimmings into liquid gold and preserve seasonal harvests safely.",
            subtitleEs = "Convierte recortes vegetales en caldos nutritivos y conserva cosechas de temporada.",
            levelBadgeEn = "Homestead Kitchen",
            levelBadgeEs = "Cocina Autosuficiente",
            toolsAndMaterialsEn = listOf(
                "Freezer bag for clean veggie scraps (onion skins, carrot ends, celery tops, herb stems)",
                "Large stockpot, strainer & clean glass mason jars",
                "Kosher/non-iodized salt, white or apple cider vinegar, fresh cucumbers or carrots"
            ),
            toolsAndMaterialsEs = listOf(
                "Bolsa de congelador para recortes limpios (zanahoria, apio, cebolla, tallos de hierbas)",
                "Olla grande, colador y frascos de vidrio limpios",
                "Sal sin yodo, vinagre blanco o de manzana, pepinos o zanahorias frescas"
            ),
            stepsEn = listOf(
                "Zero-Waste Stock: keep a 'broth bag' in the freezer for clean vegetable trimmings (avoid bitter broccoli/cabbage). When full, simmer with 10 cups water, 1 bay leaf, and peppercorns for 60 minutes, then strain.",
                "Quick Refrigerator Pickles (Safe & Easy): pack sliced cucumbers, garlic, and dill into clean glass jars.",
                "Simmer equal parts water and 5%-acidity vinegar with 1 tablespoon salt per 2 cups liquid until dissolved; pour warm brine over vegetables leaving ½ inch headroom.",
                "Cool to room temperature, seal lids, and refrigerate—crisp, tangy pickles are ready in 24 hours and keep fresh in the fridge up to 4 weeks."
            ),
            stepsEs = listOf(
                "Caldo Cero Desperdicio: guarda recortes vegetales limpios en el congelador (evita brócoli o col amarga). Al llenar la bolsa, hierve a fuego lento 60 minutos con laurel y pimienta, y cuela.",
                "Encurtidos Rápidos en Refrigerador: acomoda pepinos, zanahorias, ajo y eneldo en frascos limpios.",
                "Calienta partes iguales de agua y vinagre al 5% con 1 cucharada de sal por cada 2 tazas de líquido; vierte tibio cubriendo las verduras.",
                "Deja enfriar, tapa y refrigera: en 24 horas tendrás encurtidos crujientes que duran hasta 4 semanas en frío."
            ),
            safetyAndEthicsEn = "For long-term shelf-stable water-bath or pressure canning, ALWAYS follow tested USDA/NCHFP recipes and exact processing times to prevent botulism.",
            safetyAndEthicsEs = "Para conservas a temperatura ambiente de larga duración, sigue SIEMPRE guías oficiales certificadas de acidez y esterilización para evitar riesgos sanitarios.",
            virtueReflectionEn = "Jesus told His disciples after feeding the five thousand: “Gather the fragments left over, so that nothing will be wasted.” — John 6:12",
            virtueReflectionEs = "Jesús dijo tras multiplicar los panes: «Recojan los pedazos sobrantes para que nada se pierda.» — Juan 6:12"
        ),

        // ==================== 5. GARDENING & COMPOSTING ====================
        FamilyHowToGuide(
            id = "howto_organic_garden_compost",
            category = FamilyHowToCategory.GARDENING_NATURE,
            titleEn = "How to Build a Kitchen Garden & Rich Living Compost",
            titleEs = "Cómo Crear un Huerto Orgánico y Composta Viva en Casa",
            subtitleEn = "Grow organic herbs, tomatoes, greens, and soil food even on a patio or small yard.",
            subtitleEs = "Cultiva hierbas, tomates y verduras orgánicas incluso en patio o balcón.",
            levelBadgeEn = "Family Friendly • All Ages",
            levelBadgeEs = "Para Toda la Familia",
            toolsAndMaterialsEn = listOf(
                "Sunny spot (6+ hours sunlight) — raised bed, 5-gallon buckets with drainage holes, or yard plot",
                "Quality compost, topsoil, organic mulch (straw or shredded leaves)",
                "Beginner-friendly seeds: basil, radishes, bush beans, lettuce, cherry tomatoes, marigolds"
            ),
            toolsAndMaterialsEs = listOf(
                "Lugar soleado (6+ horas de sol) — cama elevada, macetas de 20 L con drenaje o jardín",
                "Composta madura, tierra fértil y acolchado (paja u hojas secas)",
                "Semillas fáciles: albahaca, rábanos, ejotes, lechuga, tomate cherry y cempasúchil"
            ),
            stepsEn = listOf(
                "Prepare Living Soil: blend 60% topsoil, 30% rich compost, and 10% aeration (coarse sand/perlite). Drill 6+ drainage holes in container bottoms.",
                "Plant Smart: sow seeds to a depth roughly 2× the seed's width. Plant marigolds and basil near tomatoes to attract pollinators and deter pests naturally.",
                "Mulch & Water Deeply: spread 2 inches of straw or dried leaves around stems to lock in moisture, and water at the soil line in early morning.",
                "Build a 2:1 Compost Pile: layer 2 parts 'Browns' (dry leaves, torn cardboard, twigs for carbon) to 1 part 'Greens' (fruit/veggie peels, coffee grounds, grass clippings for nitrogen—never meat or pet waste).",
                "Keep compost damp like a wrung-out sponge and turn with a fork every 2 weeks; in 2–4 months you'll harvest sweet, earthy 'black gold' for your plants!"
            ),
            stepsEs = listOf(
                "Prepara Tierra Viva: mezcla 60% tierra negra, 30% composta y 10% arena gruesa o perlita. Haz buenos agujeros de drenaje si usas macetas.",
                "Siembra con Sabiduría: entierra cada semilla a una profundidad del doble de su tamaño. Planta cempasúchil y albahaca cerca de tomates para protegerlos naturalmente.",
                "Acolcha y Riega Temprano: coloca 5 cm de hojas secas o paja sobre el suelo para conservar humedad y riega en la base al amanecer.",
                "Prepara Composta 2:1: combina 2 partes de secos/cafés (hojas secas, cartón sin tinta) por 1 parte de verdes (cáscaras vegetales, posos de café; nunca carne ni heces).",
                "Mantén la composta húmeda como esponja exprimida y remueve cada 2 semanas: en pocos meses tendrás abono natural riquísimo."
            ),
            safetyAndEthicsEn = "Wash garden hands well before eating, avoid chemical pesticides around pollinators, and never use pressure-treated lumber containing arsenic/chromate for food beds.",
            safetyAndEthicsEs = "Lávate bien las manos al terminar, evita pesticidas químicos cerca de abejas y usa madera sin químicos tóxicos en huertos comestibles.",
            virtueReflectionEn = "Tending seeds teaches patience, wonder, and daily trust in the Creator who sends sun and rain.",
            virtueReflectionEs = "Cuidar semillas enseña paciencia, asombro y confianza diaria en el Creador que envía el sol y la lluvia."
        ),

        // ==================== 6. ETHICAL FISHING & OUTDOORS ====================
        FamilyHowToGuide(
            id = "howto_ethical_fishing_basics",
            category = FamilyHowToCategory.FISHING_OUTDOORS,
            titleEn = "How to Fish Ethically: Knots, Casting & Clean-Water Stewardship",
            titleEs = "Pesca Ética y Responsable: Nudos, Lance y Cuidado de Ríos",
            subtitleEn = "A peaceful family outdoor skill honoring wildlife laws, humane handling, and sparkling waters.",
            subtitleEs = "Una actividad familiar serena que respeta la fauna, las vedas y los ríos limpios.",
            levelBadgeEn = "Family Outdoors",
            levelBadgeEs = "Naturaleza en Familia",
            toolsAndMaterialsEn = listOf(
                "Valid local fishing license (check age exemptions & daily bag limits)",
                "Light/medium spinning rod & reel with 6–10 lb monofilament line",
                "Barbless or crimped-barb hooks, small bobber, split-shot weights (lead-free tin/tungsten!), needle-nose pliers"
            ),
            toolsAndMaterialsEs = listOf(
                "Permiso local de pesca vigente (revisa tallas mínimas y vedas)",
                "Caña ligera con carrete e hilo de 6–10 lb",
                "Anzuelos sin muerte (o rebaba aplastada), flotador, plomos ecológicos sin plomo y pinzas de punta"
            ),
            stepsEn = listOf(
                "Tie the Improved Clinch Knot: thread line through hook eye, wrap tag end 5–6 times around standing line, pass end through the loop by the eye, then back through the big loop you just formed; wet with water and pull snug.",
                "Rig Simply: clip a bobber 2–3 feet above a small hook and place a tiny non-lead weight 6 inches above the hook.",
                "Cast Smoothly: look behind you first (safety check!), press line gently with index finger, open bail, swing rod cleanly from 10 o'clock to 2 o'clock, and release line as tip points toward target.",
                "Catch-and-Release with Compassion: wet your hands before touching a fish (protects its slime coat), unhook gently in water with pliers, and support the fish facing the current until it swims away strongly.",
                "Leave the Bank Cleaner: pack out every inch of tangled fishing line—discarded line entangles ducks, turtles, and herons."
            ),
            stepsEs = listOf(
                "Haz el Nudo Clinch Mejorado: pasa el hilo por el ojo del anzuelo, da 5–6 vueltas alrededor del hilo principal, pásalo por el bucle cercano al ojo y luego por el lazo superior; humedece y aprieta firme.",
                "Armado Sencillo: coloca el flotador a 60–90 cm del anzuelo y un peso pequeño sin plomo a 15 cm arriba del anzuelo.",
                "Lanza con Seguridad: mira siempre atrás antes de lanzar, sujeta el hilo con el índice, abre el carrete y lanza suavemente hacia el agua.",
                "Captura y Suelta Compasiva: mójate las manos antes de tocar el pez para proteger su piel, retira el anzuelo con pinzas dentro del agua y sostenlo suavemente hasta que nade solo.",
                "Deja la Orilla Más Limpia: recoge todo resto de hilo de pesca—el nailon abandonado lastima aves acuáticas y tortugas."
            ),
            safetyAndEthicsEn = "Always wear polarized sunglasses around hooks, wear life jackets in boats/deep currents, use non-lead sinkers to protect waterfowl, and strictly obey local seasons and size limits.",
            safetyAndEthicsEs = "Usa gafas para proteger tus ojos de anzuelos, chaleco salvavidas en bote o corrientes, pesos sin plomo y respeta siempre tallas y temporadas locales.",
            virtueReflectionEn = "Jesus chose humble fishermen by the Sea of Galilee as His first apostles—reminding us that patient outdoor work shapes steady, attentive hearts.",
            virtueReflectionEs = "Jesús eligió a humildes pescadores de Galilea como sus primeros apóstoles, recordándonos el valor de la paciencia y la contemplación."
        ),

        // ==================== 7. CARPENTRY & WELDING ====================
        FamilyHowToGuide(
            id = "howto_carpentry_woodworking",
            category = FamilyHowToCategory.CARPENTRY_WELDING,
            titleEn = "Carpentry Fundamentals: Measure, Square, Saw & Build a Cedar Birdhouse",
            titleEs = "Carpintería Esencial: Medir, Escuadrar y Construir una Casita de Aves",
            subtitleEn = "Learn layout accuracy, safe cutting, pilot holes, and strong wood joinery in St. Joseph's workshop spirit.",
            subtitleEs = "Aprende precisión, cortes seguros, ensambles firmes y carpintería al estilo del taller de San José.",
            levelBadgeEn = "Workshop • Adult + Youth",
            levelBadgeEs = "Taller • Adulto y Joven",
            toolsAndMaterialsEn = listOf(
                "One untreated 1×6×6 ft cedar or pine board (never chemically treated wood for wildlife!)",
                "Tape measure, carpenter's speed square, pencil, hand saw, clamps",
                "Cordless drill, 1/8\" drill bit, 1½\" hole saw, exterior wood screws & 120-grit sandpaper",
                "Safety glasses & ear protection"
            ),
            toolsAndMaterialsEs = listOf(
                "Una tabla de cedro o pino sin químicos de 1×6×180 cm",
                "Cinta métrica, escuadra de carpintero, lápiz, serrucho y prensas",
                "Taladro inalámbrico, broca 3 mm, sierra copa, tornillos exteriores y lija grano 120",
                "Gafas de seguridad y protección auditiva"
            ),
            stepsEn = listOf(
                "Measure Twice, Mark with a Speed Square: account for the saw blade thickness ('kerf' ~1/8 inch) on the waste side of your line so every piece ends up exact.",
                "Clamp Before Cutting: secure wood firmly to a sturdy workbench; let the saw teeth do the work with smooth, straight strokes rather than forcing the blade.",
                "Cut Birdhouse Parts: back (11\"), front (9\" with 1¼\"–1½\" entry hole positioned 6\" up—skip a perch, which invites predators), two sloped sides, recessed floor with 4 corner drainage holes, and overhanging slanted roof.",
                "Pre-Drill Pilot Holes: drill slightly smaller than screw shafts before driving screws—prevents splitting narrow boards and creates tight square joints.",
                "Hinge One Side for Cleaning: use two aligned top screws as a pivot so you can swing one wall open each autumn to brush out old nesting material, then sand edges smooth."
            ),
            stepsEs = listOf(
                "Mide Dos Veces y Usa Escuadra: marca tomando en cuenta el grosor de la hoja del serrucho del lado del sobrante para cortes exactos.",
                "Sujeta Siempre con Prensas: fija la madera a una mesa firme y deja que los dientes del serrucho corten con movimientos parejos sin forzar.",
                "Corta las Piezas: respaldo (28 cm), frente (23 cm con orificio de 3.5 cm sin palito posadero para proteger a las aves), dos costados inclinados, piso con drenaje y techo volado.",
                "Haz Perforaciones Guía: taladra antes de atornillar para evitar que la madera se raje y lograr uniones firmes.",
                "Deja un Costado Abatible: con dos tornillos superiores como bisagra podrás limpiar el nido cada otoño; lija los bordes al final."
            ),
            safetyAndEthicsEn = "Always wear ANSI-rated safety glasses, tie back hair/loose sleeves, clamp workpieces securely, and keep hands well clear of blades and drill bits.",
            safetyAndEthicsEs = "Usa siempre gafas de seguridad, recoge cabello y mangas sueltas, fija bien la madera con prensas y mantén las manos lejos de hojas y brocas.",
            virtueReflectionEn = "St. Joseph taught Jesus the craft of carpentry with patience and care—honest handiwork turns raw timber into shelter and service.",
            virtueReflectionEs = "San José enseñó a Jesús el oficio de carpintero con esmero: el trabajo honesto transforma la madera en refugio y servicio."
        ),
        FamilyHowToGuide(
            id = "howto_welding_metalcraft_fundamentals",
            category = FamilyHowToCategory.CARPENTRY_WELDING,
            titleEn = "Welding & Metalcraft Fundamentals: Safety, Fit-Up & Clean Beads",
            titleEs = "Fundamentos de Soldadura y Herrería: Seguridad y Cordones Limpios",
            subtitleEn = "Understand MIG & Stick (SMAW) welding basics, essential PPE, metal prep, and sturdy home repairs.",
            subtitleEs = "Conoce los fundamentos de soldadura MIG y electrodo revestido, equipo de protección y preparación del metal.",
            levelBadgeEn = "Adult / Supervised Teen",
            levelBadgeEs = "Adulto / Joven Supervisado",
            toolsAndMaterialsEn = listOf(
                "Auto-darkening welding helmet (Shade #10–13) + safety glasses underneath",
                "Heavy leather welding gloves, long-sleeve cotton/FR jacket, leather boots (NO synthetic fleece/nylon!)",
                "Wire brush, angle grinder/flapper disc, locking C-clamps, clean mild steel practice coupons",
                "ABC fire extinguisher & dry, well-ventilated work area cleared of flammables"
            ),
            toolsAndMaterialsEs = listOf(
                "Careta de soldar (sombra #10–13) + gafas de seguridad debajo",
                "Guantes gruesos de carnaza, ropa de algodón grueso y botas de piel (NUNCA telas sintéticas)",
                "Cepillo de alambre, esmeriladora con disco de lija, prensas y soleras de acero dulce para practicar",
                "Extintor ABC y área seca, muy ventilada y libre de inflamables"
            ),
            stepsEn = listOf(
                "Safety First—Zero Shortcuts: clear all paper, sawdust, fuel, and aerosol cans within 35 feet; NEVER weld galvanized (zinc-coated) steel indoors (toxic zinc fumes) or sealed drums/tanks.",
                "Clean Metal = Strong Welds: grind paint, rust, and mill scale down to bright shiny steel where the weld and ground clamp touch.",
                "Clamp & Tack-Weld First: fit pieces tightly, attach ground clamp directly to bare metal, and place small 1-second tack welds at corners to prevent heat warping.",
                "Master the 4 Variables (CLAMS): Current/voltage matched to steel thickness, Length of arc/stick-out (~3/8\" for MIG), Angle (10–15° travel angle), Manipulation (steady cursive 'e' or crescent weave), and Speed (watch the molten puddle, not the bright spark).",
                "Cool & Inspect: let steel cool naturally, chip slag (on Stick/Flux-Core) with glasses on, wire-brush clean, and check for smooth, even fusion without undercut or pinholes."
            ),
            stepsEs = listOf(
                "Seguridad Primero Sin Atajos: retira aserrín, papel, combustibles y aerosoles a 10 metros; NUNCA sueldes acero galvanizado sin ventilación industrial ni recipientes cerrados.",
                "Metal Limpio = Soldadura Fuerte: limpia óxido, pintura y grasa hasta ver acero brillante en la unión y donde conectas la pinza de tierra.",
                "Prensa y Puntea Primero: sujeta las piezas y aplica pequeños puntos de soldadura en extremos para evitar deformaciones por calor.",
                "Domina las 4 Claves: amperaje acorde al espesor, distancia de arco constante, ángulo de 10–15° y velocidad pareja observando el charco fundido.",
                "Enfría e Inspecciona: deja enfriar, retira escoria usando gafas, cepilla y verifica un cordón uniforme y bien fundido."
            ),
            safetyAndEthicsEn = "Welding arcs emit intense UV radiation ('arc flash') that injures unprotected eyes even from across the room—warn everyone ('Eyes!') before striking an arc, and take a local community-college or maker-space hands-on safety class before welding structural loads.",
            safetyAndEthicsEs = "El arco eléctrico emite radiación UV intensa que daña los ojos a distancia: avisa siempre antes de soldar, usa protección total y toma un curso presencial para trabajos estructurales.",
            virtueReflectionEn = "Joining broken iron into useful farm tools and garden gates reflects Isaiah's vision of turning weapons into plowshares (Isaiah 2:4).",
            virtueReflectionEs = "Reparar hierro y crear herramientas útiles recuerda la visión de Isaías de transformar armas en arados de paz (Isaías 2:4)."
        ),

        // ==================== 8. SCIENCE PROJECTS & RESPONSIBLE PROSPECTING ====================
        FamilyHowToGuide(
            id = "howto_science_solar_oven_filter",
            category = FamilyHowToCategory.SCIENCE_PROSPECTING,
            titleEn = "Family Science Projects: Solar Oven & Layered Water Filter Model",
            titleEs = "Proyectos de Ciencia en Familia: Horno Solar y Filtro de Agua",
            subtitleEn = "Hands-on STEM experiments teaching solar thermal physics and watershed filtration!",
            subtitleEs = "Experimentos prácticos para aprender energía solar térmica y filtración natural de agua.",
            levelBadgeEn = "STEM • Ages 6+",
            levelBadgeEs = "Ciencia • 6+ años",
            toolsAndMaterialsEn = listOf(
                "Solar Oven: clean pizza box, aluminum foil, plastic wrap, black construction paper, tape, wooden skewer",
                "Water Filter Model: cut 2-liter plastic bottle (inverted funnel), coffee filter, activated charcoal, fine sand, coarse gravel, muddy test water"
            ),
            toolsAndMaterialsEs = listOf(
                "Horno Solar: caja de pizza limpia, papel aluminio, plástico transparente, cartulina negra, cinta y palito",
                "Filtro Modelo: botella de 2 L cortada, filtro de café, carbón activado, arena fina, grava limpia y agua turbia de prueba"
            ),
            stepsEn = listOf(
                "Build the Solar Oven: cut a 3-sided flap in the pizza box lid, cover the flap's underside tightly with shiny aluminum foil (reflector), and tape clear plastic wrap across the window opening (greenhouse trap).",
                "Line the inside bottom with black paper (absorbs light as heat), prop the foil flap toward the midday sun with a skewer, and warm s'mores or melt cheese on tortillas—observe how reflection + insulation trap heat!",
                "Build the Aquifer Water Filter: invert the bottle top into the base, place a coffee filter in the neck, then layer 2\" crushed activated charcoal, 2\" clean fine sand, and 2\" clean gravel on top.",
                "Pour cloudy yard water slowly through the layers and compare the clarity before and after—just like Earth's underground aquifers!",
                "Record a Science Lab Note: write your hypothesis, draw the layers, measure temperature or clarity, and discuss how engineers scale these ideas for real communities."
            ),
            stepsEs = listOf(
                "Construye el Horno Solar: corta una solapa en la tapa de la caja de pizza, fórrala con aluminio brillante (reflector) y sella la abertura con plástico transparente (efecto invernadero).",
                "Coloca cartulina negra al fondo para absorber calor, orienta el reflector al sol del mediodía y derrite queso o calienta un bocadillo observando cómo sube la temperatura.",
                "Arma el Filtro de Acuífero: invierte la parte superior de la botella, pon filtro de café en la boca y coloca capas de carbón activado, arena fina limpia y grava.",
                "Vierte despacio agua turbia y observa cómo sale mucho más clara al atravesar las capas, igual que en los mantos subterráneos de la Tierra.",
                "Anota tus resultados en un cuaderno de ciencia: hipótesis, dibujo y aprendizajes."
            ),
            safetyAndEthicsEn = "IMPORTANT: A classroom bottle filter demonstrates mechanical sediment filtration ONLY—never drink filtered creek/muddy water without boiling vigorously for 1–3 minutes or using a certified microbiological purifier.",
            safetyAndEthicsEs = "IMPORTANTE: El filtro escolar solo demuestra filtración de sedimentos—NUNCA bebas agua de río o lodo sin hervirla 1–3 minutos o usar un purificador microbiológico certificado.",
            virtueReflectionEn = "Exploring how light, heat, and water work fills children with joyful awe at the ordered beauty of Creation.",
            virtueReflectionEs = "Descubrir cómo funcionan la luz, el calor y el agua despierta en los niños asombro ante la armonía de la Creación."
        ),
        FamilyHowToGuide(
            id = "howto_responsible_prospecting_geology",
            category = FamilyHowToCategory.SCIENCE_PROSPECTING,
            titleEn = "Responsible Geology, Rockhounding & Ethical Gold Panning",
            titleEs = "Geología Responsable, Colección de Minerales y Bateo Ético",
            subtitleEn = "Learn rock identification (quartz, mica, pyrite), stream physics, and Leave-No-Trace prospecting.",
            subtitleEs = "Aprende a identificar minerales (cuarzo, mica, pirita), dinámica fluvial y exploración sin dejar rastro.",
            levelBadgeEn = "Earth Science • Outdoors",
            levelBadgeEs = "Geología • Campo",
            toolsAndMaterialsEn = listOf(
                "Riffled green or black plastic gold pan + small hand trowel & plastic classifier sieve",
                "Magnifying loupe (10×), unglazed porcelain tile (streak test), small field guide & plastic vials",
                "Sturdy creek shoes & local public-land rules map"
            ),
            toolsAndMaterialsEs = listOf(
                "Batea plástica acanalada, pala pequeña de mano y colador clasificador",
                "Lupa 10×, pieza de porcelana sin esmaltar (prueba de raya), guía de rocas y frasquitos",
                "Calzado firme para río y mapa de terrenos públicos permitidos"
            ),
            stepsEn = listOf(
                "Verify Legal Access First: prospect ONLY on open public recreational panning areas or with explicit written permission—never trespass on active mining claims, private land, or protected parks.",
                "Read the Creek (Density Physics): heavy minerals like magnetite ('black sand'), garnets, and gold settle where fast water slows down—on inside river bends, behind large boulders, and inside bedrock cracks.",
                "Panning Technique: submerge pan completely, scrub clay off gravel by hand, remove big pebbles, shake vigorously side-to-side under water so heavy grains sink to the bottom, then tilt forward slightly and gently wash lighter sand over the riffles.",
                "Identify Real Gold vs. Pyrite ('Fool's Gold') & Mica: pyrite is brittle and leaves a greenish-black streak on unglazed porcelain; gold is soft/malleable (bends instead of shattering), glows butter-yellow even in shadow, and sits stubbornly at the pan's bottom.",
                "Restore the Streambank: never undercut mossy riverbanks or disturb spawning gravel beds—fill in any test scoop and pack out all trash."
            ),
            stepsEs = listOf(
                "Verifica Permisos Primero: explora SOLO en zonas públicas recreativas permitidas o con permiso escrito; nunca invadas propiedad privada ni áreas protegidas.",
                "Lee el Río (Física de Densidad): los minerales pesados (arena negra de magnetita, granates y oro) se depositan donde la corriente frena: curvas interiores, detrás de rocas grandes y grietas.",
                "Técnica de Bateo: sumerge la batea, limpia el lodo con la mano, retira piedras grandes, agita horizontalmente bajo el agua para que lo pesado baje al fondo e inclina suave para deslizar la arena ligera.",
                "Distingue Oro de Pirita y Mica: la pirita se quiebra y deja raya negruzca en porcelana; el oro es maleable, mantiene color dorado cálido incluso a la sombra y es mucho más pesado.",
                "Protege el Río: nunca destruyas orillas con vegetación ni zonas de desove de peces; deja el arroyo limpio e intacto."
            ),
            safetyAndEthicsEn = "Never use mercury or harsh chemicals in recreational prospecting, stay alert for flash-flood weather upstream, and always respect private property and wildlife habitats.",
            safetyAndEthicsEs = "Nunca uses mercurio ni químicos en el campo, vigila lluvias río arriba para evitar crecidas y respeta siempre la propiedad privada y la fauna.",
            virtueReflectionEn = "“The earth is the Lord's and all it holds.” Studying rocks and crystals reveals millions of years of patient geological artistry.",
            virtueReflectionEs = "«Del Señor es la tierra y cuanto hay en ella.» Estudiar rocas y minerales revela millones de años de paciencia en la creación."
        ),

        // ==================== 9. ENGINEERING & SUSTAINABLE ARCHITECTURE ====================
        FamilyHowToGuide(
            id = "howto_everyday_engineering_home_repair",
            category = FamilyHowToCategory.ENGINEERING_ARCHITECTURE,
            titleEn = "Everyday Home Engineering: Fix a Leaky Faucet & Master Simple Machines",
            titleEs = "Ingeniería Práctica del Hogar: Reparar Fugas y Dominar Herramientas",
            subtitleEn = "Understand levers, pulleys, water shutoffs, and basic home maintenance that saves thousands of gallons.",
            subtitleEs = "Domina palancas, poleas, llaves de paso y mantenimiento básico que ahorra agua y dinero.",
            levelBadgeEn = "Practical Engineering",
            levelBadgeEs = "Ingeniería Práctica",
            toolsAndMaterialsEn = listOf(
                "Adjustable wrench, Phillips & flathead screwdrivers, Allen (hex) key set",
                "Replacement faucet washer/O-ring or cartridge (match original at hardware store)",
                "Plumber's PTFE tape, small towel & flashlight"
            ),
            toolsAndMaterialsEs = listOf(
                "Llave perica ajustable, desarmadores plano y de cruz, llaves Allen",
                "Empaque, anillo O o cartucho de repuesto (lleva la pieza vieja de muestra)",
                "Cinta de teflón, toalla pequeña y linterna"
            ),
            stepsEn = listOf(
                "Know Your Home's Shutoffs Today: locate and label the main water shutoff valve, under-sink angle stops, and main electrical breaker panel BEFORE an emergency ever happens.",
                "Fix a Dripping Faucet: turn off hot and cold shutoff valves under the sink, open the tap to drain pressure, and plug the sink drain with a rag so tiny screws can't vanish!",
                "Disassemble in Order: lay every screw, cap, and washer left-to-right on a towel (take a phone photo at each step!) so reassembly is effortless.",
                "Replace Worn Rubber: swap cracked O-rings/washers or worn ceramic cartridge, apply a light touch of silicone plumber's grease, reassemble snugly (never over-torque brass!), and turn water back on slowly.",
                "Apply Mechanical Advantage: remember the 6 simple machines (lever, wheel & axle, pulley, inclined plane, wedge, screw)—using a longer wrench or ramp multiplies force safely without straining your back."
            ),
            stepsEs = listOf(
                "Conoce las Llaves de Tu Casa Hoy: ubica y etiqueta la llave general de agua, válvulas bajo lavabo y tablero eléctrico ANTES de cualquier emergencia.",
                "Repara una Llave que Gotea: cierra las válvulas de agua fría y caliente bajo el lavabo, abre el grifo para liberar presión y tapa el desagüe con un trapo para no perder tornillos.",
                "Desarma en Orden: coloca cada pieza de izquierda a derecha sobre una toalla (puedes tomar fotos paso a paso) para armar sin errores.",
                "Cambia el Empaque Gastado: instala el nuevo empaque o cartucho idéntico, arma con firmeza moderada sin barrer roscas y abre el agua despacio revisando fugas.",
                "Usa las 6 Máquinas Simples: palancas, poleas y planos inclinados multiplican tu fuerza de forma segura sin lastimar tu espalda."
            ),
            safetyAndEthicsEn = "NEVER work on live electrical wiring—always shut off the breaker AND verify dead with a non-contact voltage tester, and call a licensed electrician or plumber for main panel, gas-line, or structural work.",
            safetyAndEthicsEs = "NUNCA trabajes con electricidad energizada—baja el interruptor y verifica ausencia de voltaje; contrata a un profesional certificado para gas, tableros principales o muros de carga.",
            virtueReflectionEn = "Repairing what breaks builds confidence, self-reliance, and gratitude for the unseen engineers who keep homes warm and water flowing.",
            virtueReflectionEs = "Reparar lo que se descompone fortalece la autonomía, ahorra recursos y nos enseña a valorar el ingenio humano."
        ),
        FamilyHowToGuide(
            id = "howto_sustainable_architecture_passive_solar",
            category = FamilyHowToCategory.ENGINEERING_ARCHITECTURE,
            titleEn = "Sustainable Architecture: Passive Solar, Natural Cooling & Strong Triangles",
            titleEs = "Arquitectura Sostenible: Diseño Solar Pasivo, Ventilación y Estructuras",
            subtitleEn = "Learn how timeless vernacular builders kept homes warm in winter and cool in summer with nature's physics.",
            subtitleEs = "Aprende cómo la arquitectura bioclimática mantiene hogares frescos en verano y cálidos en invierno.",
            levelBadgeEn = "Design & Architecture",
            levelBadgeEs = "Diseño y Arquitectura",
            toolsAndMaterialsEn = listOf(
                "Graph paper, ruler, pencil & compass (or phone sun-path observation)",
                "Optional family model kit: craft sticks & glue to test triangular roof trusses"
            ),
            toolsAndMaterialsEs = listOf(
                "Papel cuadriculado, regla, lápiz y brújula",
                "Opcional para maqueta familiar: palitos de madera y pegamento para probar cerchas triangulares"
            ),
            stepsEn = listOf(
                "Design with the Sun's Path: in the Northern Hemisphere, place main living windows facing South with calculated roof overhangs—high summer sun stays shaded outside while low winter sun pours warm light deep indoors!",
                "Thermal Mass & Insulation: dense materials inside (brick, adobe, tile, stone) absorb daytime winter warmth and radiate it gently at night, while continuous air-sealing and roof insulation stop heat leaks.",
                "Cross-Ventilation & Stack Effect: place operable windows on opposite walls and high clerestory vents so hot air rises out naturally and cool evening breezes sweep through.",
                "Why Triangles Rule Architecture: test a cardboard square vs. a triangle—squares wobble, triangles stay rigid! Roof trusses, bridges, and timber frames transfer roof loads down to foundations using triangulated forces.",
                "Site with Water & Trees: slope ground gently away from foundations so rainwater never pools against walls, and plant deciduous shade trees on the West/South-West side (cooling shade in summer, bare branches letting sun through in winter)."
            ),
            stepsEs = listOf(
                "Diseña con el Sol: en el hemisferio norte, orienta ventanas principales al Sur con aleros calculados: el sol alto del verano queda sombreado y el sol bajo de invierno calienta el interior.",
                "Masa Térmica y Aislamiento: muros de adobe, ladrillo o piedra regulan la temperatura día y noche, mientras un buen aislamiento en techos evita pérdidas de calor.",
                "Ventilación Cruzada y Efecto Chimenea: coloca ventanas opuestas y salidas altas para que el aire caliente escape naturalmente y entre la brisa fresca.",
                "El Poder del Triángulo: arma un cuadrado y un triángulo con palitos—el triángulo no se deforma; por eso techos, puentes y estructuras de madera usan triangulación.",
                "Agua y Árboles Bioclimáticos: da pendiente al terreno hacia afuera de los cimientos y planta árboles de hoja caduca al oeste para dar sombra en verano y sol en invierno."
            ),
            safetyAndEthicsEn = "Always follow local building codes, wind/seismic engineering standards, and licensed structural review for any real occupied structure.",
            safetyAndEthicsEs = "Toda construcción habitable debe cumplir reglamentos locales, normas sísmicas/de viento y revisión de un arquitecto o ingeniero titulado.",
            virtueReflectionEn = "Great architecture welcomes families, respects the local landscape, and stands with quiet grace for generations.",
            virtueReflectionEs = "La buena arquitectura abraza a las familias, dialoga con el clima local y perdura con belleza para las generaciones futuras."
        ),

        // ==================== 10. SELF-SUFFICIENT & SUSTAINABLE LIVING ====================
        FamilyHowToGuide(
            id = "howto_self_sufficiency_preparedness",
            category = FamilyHowToCategory.SELF_SUFFICIENCY,
            titleEn = "Self-Sufficient Living: Rainwater Catchment, Energy Audit & 72-Hour Readiness",
            titleEs = "Vida Autosuficiente: Agua de Lluvia, Ahorro de Energía y Kit 72 Horas",
            subtitleEn = "Calm, joyful household resilience so your family is steady in storms and generous to neighbors.",
            subtitleEs = "Resiliencia familiar serena para estar preparados en emergencias y ayudar a los vecinos.",
            levelBadgeEn = "Sustainable Homestead",
            levelBadgeEs = "Hogar Resiliente",
            toolsAndMaterialsEn = listOf(
                "Food-grade rainwater barrel with mosquito screen & downspout diverter (check local rain-barrel rules)",
                "Sturdy 72-hour tote: drinking water (1 gal/person/day), shelf-stable food, manual can opener, LED flashlight, hand-crank radio, first-aid kit, copies of vital documents"
            ),
            toolsAndMaterialsEs = listOf(
                "Tambo grado alimenticio con malla antimosquitos y derivador de bajante pluvial",
                "Caja de preparación 72 horas: agua potable (4 L/persona/día), alimentos no perecederos, abrelatas manual, linterna LED, radio de manivela, botiquín y copias de documentos"
            ),
            stepsEn = listOf(
                "Harvest Rainwater for Gardens: raise a lidded rain barrel on level cinder blocks (gravity water pressure!), screen the inlet tightly against leaves and mosquitoes, and route the overflow hose safely away from your house foundation.",
                "5-Minute Home Energy Audit: swap remaining incandescent bulbs to LEDs, seal drafty doors with weatherstripping, wash laundry in cold water, and hang clothes on a sunny clothesline whenever weather allows.",
                "Build a Calm 72-Hour Emergency Kit: store 3 days of clean drinking water, nourishing shelf-stable staples, warm blankets, backup batteries, whistle, cash in small bills, and needed family prescriptions—rotate water/food every 6 months.",
                "Practice Neighborly Skill-Sharing: true self-sufficiency is community resilience—trade surplus zucchini for a neighbor's eggs, share tool libraries, and check on elderly neighbors whenever power goes out."
            ),
            stepsEs = listOf(
                "Capta Agua de Lluvia para el Huerto: eleva un tambo con tapa sobre bloques nivelados, pon malla fina contra hojas y mosquitos, y dirige el rebosadero lejos de los cimientos.",
                "Auditoría de Energía en 5 Minutos: usa focos LED, sella rendijas de puertas, lava ropa con agua fría y aprovecha el sol para secar al aire libre.",
                "Arma un Kit Familiar de 72 Horas: agua potable para 3 días, alimentos duraderos, cobijas, linterna, radio de manivela, botiquín, silbato y medicamentos esenciales; renueva agua cada 6 meses.",
                "Comunidad Solidaria: la verdadera autosuficiencia florece compartiendo—intercambia verduras del huerto, presta herramientas y apoya a vecinos mayores durante apagones."
            ),
            safetyAndEthicsEn = "Rainwater from rooftops is ideal for ornamental gardens; never drink untreated roof runoff, and never run fuel generators indoors or inside garages (deadly carbon monoxide).",
            safetyAndEthicsEs = "El agua de lluvia de techos es ideal para riego; nunca la bebas sin tratamiento adecuado, y NUNCA enciendas generadores de combustible dentro de casas o garajes (peligro mortal de monóxido de carbono).",
            virtueReflectionEn = "Preparedness isn't driven by fear—it's driven by love, so that when storms arrive you have calm hands and extra bread to share.",
            virtueReflectionEs = "La preparación no nace del miedo, sino del amor: para tener manos serenas y pan extra para compartir cuando llegan las tormentas."
        )
    )

    val guides: List<FamilyHowToGuide> by lazy {
        (coreGuides + WebAppExpandedFeaturesLoader.homeGuidesDelta).distinctBy { it.id }
    }
}
