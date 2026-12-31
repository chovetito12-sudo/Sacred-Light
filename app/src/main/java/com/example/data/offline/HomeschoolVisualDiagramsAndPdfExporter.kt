package com.example.data.offline

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

/**
 * Generates the complete 4-Quarter K-6 expansion across all 7 Grades x 8 Subjects = 224+ full
 * offline lessons, plus 8 Interactive Visual Diagrams, Parents & Teachers Master Guide,
 * 36-Week Scope & Sequence, and 1-Tap Offline Android PdfDocument exporter.
 */
object HomeschoolCurriculum224Expansion {

    private data class QuarterUnit(
        val quarter: Int,
        val weeksLabelEn: String,
        val weeksLabelEs: String,
        val themeEn: String,
        val themeEs: String,
        val focusEn: String,
        val focusEs: String,
        val scriptureRef: String,
        val scriptureEn: String,
        val scriptureEs: String
    )

    private val quarterUnits = listOf(
        QuarterUnit(
            1, "Weeks 1–9", "Semanas 1–9",
            "Foundations & Wonder", "Fundamentos y Asombro",
            "building joyful daily mastery and observation skills",
            "construir dominio diario alegre y observación atenta",
            "Proverbs 2:6", "For the Lord gives wisdom; from His mouth come knowledge and understanding.",
            "Porque el Señor da la sabiduría; de su boca vienen el conocimiento y la inteligencia."
        ),
        QuarterUnit(
            2, "Weeks 10–18", "Semanas 10–18",
            "Patterns, Order & Discovery", "Patrones, Orden y Descubrimiento",
            "connecting structured thinking with everyday family examples",
            "conectar el pensamiento ordenado con ejemplos cotidianos de familia",
            "Psalm 111:2", "Great are the works of the Lord, studied by all who delight in them.",
            "Grandes son las obras del Señor, estudiadas por todos los que se deleitan en ellas."
        ),
        QuarterUnit(
            3, "Weeks 19–27", "Semanas 19–27",
            "Courage, Expression & Problem Solving", "Valentía, Expresión y Resolución",
            "applying skills through creative projects, writing, and reasoned dialogue",
            "aplicar habilidades mediante proyectos creativos, escritura y diálogo reflexivo",
            "Colossians 3:23", "Whatever you do, work heartily, as for the Lord and with love.",
            "Todo lo que hagan, háganlo de corazón, como para el Señor y con amor."
        ),
        QuarterUnit(
            4, "Weeks 28–36", "Semanas 28–36",
            "Mastery, Synthesis & Capstone Showcase", "Dominio, Síntesis y Proyecto Final",
            "presenting capstone family portfolios and celebrating growth",
            "presentar portafolios familiares y celebrar el crecimiento anual",
            "Philippians 1:6", "He who began a good work in you will bring it to joyful completion.",
            "El que comenzó en ustedes la buena obra la llevará a feliz término."
        )
    )

    private fun subjectSkillFor(grade: HomeschoolGrade, subject: HomeschoolSubject, quarter: Int): Pair<String, String> =
        when (subject) {
            HomeschoolSubject.READING_LITERATURE -> when (grade) {
                HomeschoolGrade.KINDERGARTEN -> listOf(
                    "Letter Sounds & CVC Blending" to "Sonidos de Letras y Sílabas Simples",
                    "Rhyming Families & Sight Words" to "Familias de Rimas y Palabras Frecuentes",
                    "Picture Story Sequencing" to "Secuencia de Cuentos Ilustrados",
                    "Reading Short Bible Parables Aloud" to "Lectura en Voz Alta de Parábolas Breves"
                )[quarter - 1]
                HomeschoolGrade.GRADE_1 -> listOf(
                    "Long & Short Vowels + Digraphs" to "Vocales, Diptongos y Dígrafos",
                    "Fluent Sentence Reading & Expression" to "Lectura Fluida y Expresión",
                    "Main Idea & Story Characters" to "Idea Principal y Personajes",
                    "Reading Fables & Psalms Together" to "Lectura de Fábulas y Salmos"
                )[quarter - 1]
                HomeschoolGrade.GRADE_2 -> listOf(
                    "Vowel Teams, Prefixes & Fluency" to "Sílabas Trabadas, Prefijos y Fluidez",
                    "Asking Who, What, Where & Why" to "Comprensión: Quién, Qué, Dónde y Por Qué",
                    "Comparing Parables & Folk Tales" to "Comparando Parábolas y Cuentos",
                    "Independent Chapter Book Reading" to "Lectura Independiente por Capítulos"
                )[quarter - 1]
                HomeschoolGrade.GRADE_3 -> listOf(
                    "Context Clues & Root Vocabulary" to "Claves de Contexto y Vocabulario",
                    "Cause, Effect & Character Virtues" to "Causa, Efecto y Virtudes de Personajes",
                    "Nonfiction Summaries & Outlining" to "Resúmenes de Textos Informativos",
                    "Classic Christian Literature Circles" to "Círculo de Literatura Cristiana Clásica"
                )[quarter - 1]
                HomeschoolGrade.GRADE_4 -> listOf(
                    "Greek & Latin Roots in Reading" to "Raíces Griegas y Latinas en la Lectura",
                    "Figurative Language, Simile & Metaphor" to "Lenguaje Figurado, Símil y Metáfora",
                    "Evaluating Themes & Moral Choices" to "Análisis de Temas y Decisiones Morales",
                    "Oral Storytelling & Poetic Recitation" to "Narración Oral y Recitación Poética"
                )[quarter - 1]
                HomeschoolGrade.GRADE_5 -> listOf(
                    "Analyzing Primary Historical Texts" to "Análisis de Textos Históricos Primarios",
                    "Point of View & Author Purpose" to "Punto de Vista y Propósito del Autor",
                    "Allegory in Scripture & Literature" to "Alegoría en las Escrituras y Literatura",
                    "Book Critique & Comparative Essay Reading" to "Reseña Literaria y Lectura Comparada"
                )[quarter - 1]
                HomeschoolGrade.GRADE_6 -> listOf(
                    "Close Reading & Rhetorical Craft" to "Lectura Crítica y Arte Retórico",
                    "Wisdom Literature: Proverbs & Psalms" to "Literatura Sapiencial: Proverbios y Salmos",
                    "Cross-Text Synthesis & Citations" to "Síntesis de Fuentes y Citas",
                    "Capstone Literature Seminar Presentation" to "Seminario Final de Literatura"
                )[quarter - 1]
            }
            HomeschoolSubject.GRAMMAR_WRITING -> when (grade) {
                HomeschoolGrade.KINDERGARTEN -> listOf(
                    "Pencil Grip, Tracing & Name Writing" to "Trazos, Caligrafía y Mi Nombre",
                    "Capital Letters & Periods" to "Mayúsculas y Punto Final",
                    "Drawing & Labeling Kind Sentences" to "Dibujar y Escribir Oraciones Amables",
                    "My First Thank-You Letter" to "Mi Primera Carta de Gratitud"
                )[quarter - 1]
                HomeschoolGrade.GRADE_1 -> listOf(
                    "Nouns, Verbs & Complete Sentences" to "Sustantivos, Verbos y Oraciones Completas",
                    "Question Marks & Exclamation Points" to "Signos de Interrogación y Exclamación",
                    "Writing a 3-Sentence Story" to "Escribir un Cuento de 3 Oraciones",
                    "Friendly Letters to Grandparents" to "Cartas Amistosas a los Abuelos"
                )[quarter - 1]
                HomeschoolGrade.GRADE_2 -> listOf(
                    "Adjectives, Adverbs & Compound Sentences" to "Adjetivos, Adverbios y Oraciones Compuestas",
                    "Paragraphs: Topic & Detail Sentences" to "Párrafos: Idea Principal y Detalles",
                    "How-To Instructional Writing" to "Redacción de Instrucciones Paso a Paso",
                    "Short Prayer & Poem Journaling" to "Diario de Oraciones y Poemas Cortos"
                )[quarter - 1]
                HomeschoolGrade.GRADE_3 -> listOf(
                    "Eight Parts of Speech & Sentence Trees" to "Categorías Gramaticales y Árbol Oracional",
                    "Quotation Marks & Dialogue Writing" to "Comillas y Redacción de Diálogos",
                    "Informative Saint Biography Paragraph" to "Párrafo Biográfico de un Santo",
                    "Editing, Proofreading & Publishing" to "Edición, Corrección y Publicación"
                )[quarter - 1]
                HomeschoolGrade.GRADE_4 -> listOf(
                    "Prepositional Phrases & Verb Tenses" to "Frases Preposicionales y Tiempos Verbales",
                    "Multi-Paragraph Narrative Essays" to "Ensayos Narrativos de Varios Párrafos",
                    "Persuasive Writing with Kind Logic" to "Escritura Persuasiva con Lógica Amable",
                    "Family Newsletter Creation" to "Creación de un Boletín Familiar"
                )[quarter - 1]
                HomeschoolGrade.GRADE_5 -> listOf(
                    "Clauses, Conjunctions & Diagramming" to "Cláusulas, Conjunciones y Diagramación",
                    "Compare-and-Contrast Composition" to "Redacción Comparativa",
                    "Research Report with Citations" to "Informe de Investigación con Fuentes",
                    "Speechwriting & Clear Delivery" to "Redacción y Exposición de Discursos"
                )[quarter - 1]
                HomeschoolGrade.GRADE_6 -> listOf(
                    "Advanced Syntax, Active & Passive Voice" to "Sintaxis Avanzada y Voz Activa/Pasiva",
                    "Structured 5-Paragraph Expository Essay" to "Ensayo Expositivo de 5 Párrafos",
                    "Argumentative Essay with Evidence" to "Ensayo Argumentativo con Evidencia",
                    "Capstone Family Anthology & Reflection" to "Antología Familiar y Ensayo Final"
                )[quarter - 1]
            }
            HomeschoolSubject.MATHEMATICS -> when (grade) {
                HomeschoolGrade.KINDERGARTEN -> listOf(
                    "Number Sense 0–20 & Ten Frames" to "Sentido Numérico 0–20 y Marcos de 10",
                    "Adding & Taking Away Within 10" to "Sumas y Restas Hasta 10",
                    "2D/3D Shapes, Sorting & Patterns" to "Figuras 2D/3D, Clasificación y Patrones",
                    "Measuring Length, Weight & Time" to "Midamos Longitud, Peso y Tiempo"
                )[quarter - 1]
                HomeschoolGrade.GRADE_1 -> listOf(
                    "Place Value: Tens & Ones to 120" to "Valor Posicional: Decenas y Unidades",
                    "Addition & Subtraction Within 20" to "Sumas y Restas Hasta 20",
                    "Telling Time & Counting Coins" to "Leer el Reloj y Contar Monedas",
                    "Halves, Fourths & Picture Graphs" to "Mitades, Cuartos y Gráficas"
                )[quarter - 1]
                HomeschoolGrade.GRADE_2 -> listOf(
                    "Hundreds, Tens, Ones & Skip Counting" to "Centenas, Decenas y Conteo en Saltos",
                    "Two-Digit Regrouping Add & Subtract" to "Sumas y Restas Llevando de 2 Cifras",
                    "Arrays & Foundations of Multiplication" to "Arreglos y Bases de Multiplicación",
                    "Measurement, Perimeter & Bar Graphs" to "Medidas, Perímetro y Gráficas de Barras"
                )[quarter - 1]
                HomeschoolGrade.GRADE_3 -> listOf(
                    "Multiplication Tables 1–12 Mastery" to "Dominio de Tablas de Multiplicar 1–12",
                    "Division & Fact Families" to "División y Familias de Operaciones",
                    "Fractions on Number Lines & Bars" to "Fracciones en Rectas y Barras",
                    "Area, Perimeter & Multi-Step Word Problems" to "Área, Perímetro y Problemas de Pasos"
                )[quarter - 1]
                HomeschoolGrade.GRADE_4 -> listOf(
                    "Multi-Digit Multiplication & Long Division" to "Multiplicación y División Larga",
                    "Equivalent Fractions & Mixed Numbers" to "Fracciones Equivalentes y Mixtas",
                    "Decimals to Hundredths & Money Math" to "Decimales a Centésimos y Presupuesto",
                    "Angles, Symmetry & Protractor Geometry" to "Ángulos, Simetría y Geometría"
                )[quarter - 1]
                HomeschoolGrade.GRADE_5 -> listOf(
                    "Operations with Fractions & Decimals" to "Operaciones con Fracciones y Decimales",
                    "Order of Operations (PEMDAS)" to "Jerarquía de Operaciones",
                    "Volume of Prisms & Coordinate Plane" to "Volumen de Prismas y Plano Cartesiano",
                    "Percentages, Data & Generous Budgeting" to "Porcentajes, Datos y Presupuesto Solidario"
                )[quarter - 1]
                HomeschoolGrade.GRADE_6 -> listOf(
                    "Ratios, Unit Rates & Proportions" to "Razones, Tasas y Proporciones",
                    "Negative Numbers & Rational Plane" to "Números Negativos y Recta Racional",
                    "Algebraic Expressions & 1-Step Equations" to "Expresiones Algebraicas y Ecuaciones",
                    "Statistics: Mean, Median, Mode & Geometry" to "Estadística: Media, Mediana, Moda y Geometría"
                )[quarter - 1]
            }
            HomeschoolSubject.CREATION_SCIENCE -> when (grade) {
                HomeschoolGrade.KINDERGARTEN -> listOf(
                    "Five Senses & Weather Watching" to "Cinco Sentidos y Clima Diario",
                    "Seeds, Roots, Stems & Flowers" to "Semillas, Raíces, Tallos y Flores",
                    "Animal Homes & Gentle Habitats" to "Hogares y Hábitats de Animales",
                    "Day, Night, Sun & Moon Cycles" to "Ciclos de Día, Noche, Sol y Luna"
                )[quarter - 1]
                HomeschoolGrade.GRADE_1 -> listOf(
                    "Light, Sound & Vibrations" to "Luz, Sonido y Vibraciones",
                    "Insect Life Cycles & Butterflies" to "Ciclo de Vida de Insectos y Mariposas",
                    "Solids, Liquids & Gases in the Kitchen" to "Sólidos, Líquidos y Gases en Casa",
                    "Seasons, Clouds & Rainbows" to "Estaciones, Nubes y Arcoíris"
                )[quarter - 1]
                HomeschoolGrade.GRADE_2 -> listOf(
                    "Pollination, Bees & Wildflowers" to "Polinización, Abejas y Flores",
                    "Landforms, Rivers & Oceans" to "Relieves, Ríos y Océanos",
                    "Magnets, Pushes & Pulls" to "Imanes, Empujes y Fuerzas",
                    "Composting & Living Soil" to "Composta y Suelo Vivo"
                )[quarter - 1]
                HomeschoolGrade.GRADE_3 -> listOf(
                    "The Water Cycle & Cloud Types" to "El Ciclo del Agua y Tipos de Nubes",
                    "Food Chains & Forest Ecosystems" to "Cadenas Alimentarias y Bosques",
                    "Simple Machines: Lever, Pulley & Wheel" to "Máquinas Simples: Palanca y Polea",
                    "Rocks, Minerals & Fossils" to "Rocas, Minerales y Fósiles"
                )[quarter - 1]
                HomeschoolGrade.GRADE_4 -> listOf(
                    "Energy, Electricity & Circuits" to "Energía, Electricidad y Circuitos",
                    "Human Body Systems & Healthy Habits" to "Sistemas del Cuerpo y Hábitos Sanos",
                    "Weathering, Erosion & Earth Layers" to "Erosión y Capas de la Tierra",
                    "Solar System & Planetary Orbits" to "Sistema Solar y Órbitas Planetarias"
                )[quarter - 1]
                HomeschoolGrade.GRADE_5 -> listOf(
                    "Photosynthesis & Plant Biology" to "Fotosíntesis y Biología Vegetal",
                    "Matter, Atoms & Physical/Chemical Change" to "Materia, Átomos y Cambios Químicos",
                    "Earth's Tilt, Seasons & Constellations" to "Inclinación Terrestre y Constelaciones",
                    "Clean Energy & Watershed Conservation" to "Energía Limpia y Conservación de Cuencas"
                )[quarter - 1]
                HomeschoolGrade.GRADE_6 -> listOf(
                    "Plant & Animal Cells Under the Microscope" to "Células Vegetales y Animales",
                    "Newton's Laws of Motion & Gravity" to "Leyes de Newton y Gravedad",
                    "Atmosphere, Climate & Ocean Currents" to "Atmósfera, Clima y Corrientes Oceánicas",
                    "Scientific Method Capstone Experiment" to "Experimento Final del Método Científico"
                )[quarter - 1]
            }
            HomeschoolSubject.HISTORY_GEOGRAPHY -> when (grade) {
                HomeschoolGrade.KINDERGARTEN -> listOf(
                    "My Family Tree & Community Helpers" to "Mi Árbol Familiar y Servidores Locales",
                    "Maps of My Home & Neighborhood" to "Mapas de Mi Casa y Vecindario",
                    "Continents & Oceans Song" to "Canción de Continentes y Océanos",
                    "Stories of Kind Saints Around the World" to "Historias de Santos Amables del Mundo"
                )[quarter - 1]
                HomeschoolGrade.GRADE_1 -> listOf(
                    "Compass Rose: North, South, East, West" to "Rosa de los Vientos: Norte, Sur, Este, Oeste",
                    "Bethlehem, Nazareth & Galilee Map" to "Mapa de Belén, Nazaret y Galilea",
                    "Holidays, Feasts & Cultural Traditions" to "Fiestas y Tradiciones Culturales",
                    "Heroes of Charity & Peacemaking" to "Héroes de Caridad y Paz"
                )[quarter - 1]
                HomeschoolGrade.GRADE_2 -> listOf(
                    "World Continents, Rivers & Mountains" to "Continentes, Ríos y Montañas del Mundo",
                    "Ancient Israel & Biblical Landmarks" to "Israel Antiguo y Lugares Bíblicos",
                    "How Communities Trade, Share & Govern" to "Cómo Comparten y se Organizan los Pueblos",
                    "St. Juan Diego & the Americas" to "San Juan Diego y las Américas"
                )[quarter - 1]
                HomeschoolGrade.GRADE_3 -> listOf(
                    "Ancient Mesopotamia, Egypt & Sinai" to "Antigua Mesopotamia, Egipto y Sinaí",
                    "Latitude, Longitude & Climate Zones" to "Latitud, Longitud y Zonas Climáticas",
                    "Early Church Journeys of St. Paul" to "Viajes Misioneros de San Pablo",
                    "Civic Virtues & Respecting Every Culture" to "Virtudes Cívicas y Respeto Cultural"
                )[quarter - 1]
                HomeschoolGrade.GRADE_4 -> listOf(
                    "Classical Greece, Rome & Catacombs" to "Grecia Clásica, Roma y Catacumbas",
                    "Medieval Monasteries, Libraries & Universities" to "Monasterios, Bibliotecas y Universidades",
                    "Geography of Europe, Africa & Asia" to "Geografía de Europa, África y Asia",
                    "Renaissance Art, Printing & Scripture" to "Renacimiento, Imprenta y Escrituras"
                )[quarter - 1]
                HomeschoolGrade.GRADE_5 -> listOf(
                    "Americas Heritage, Indigenous Wisdom & Missions" to "Raíces de América y Sabiduría Indígena",
                    "Cartography & Historical Biblical Maps" to "Cartografía y Mapas Bíblicos Históricos",
                    "Constitutional Rights & Human Dignity" to "Derechos Humanos y Dignidad",
                    "Modern Peacemakers & Global Solidarity" to "Constructores de Paz y Solidaridad"
                )[quarter - 1]
                HomeschoolGrade.GRADE_6 -> listOf(
                    "Ancient World Civilizations & Silk Road" to "Civilizaciones Antiguas y Ruta de la Seda",
                    "Global Christianity: Jerusalem, Aksum & India" to "Cristianismo Global: Jerusalén, Aksum e India",
                    "World Geography, Economics & Stewardship" to "Geografía Mundial, Economía y Cuidado",
                    "Biblical & World History Master Timeline" to "Línea de Tiempo Mundial y Bíblica"
                )[quarter - 1]
            }
            HomeschoolSubject.BIBLE_FAITH -> when (grade) {
                HomeschoolGrade.KINDERGARTEN -> listOf(
                    "Creation & Noah's Rainbow Promise" to "La Creación y el Arcoíris de Noé",
                    "Baby Jesus in Bethlehem" to "El Niño Jesús en Belén",
                    "Jesus Blesses the Little Children" to "Jesús Bendice a los Niños",
                    "Our Father & Guardian Angel Prayers" to "Padre Nuestro y Ángel de la Guarda"
                )[quarter - 1]
                HomeschoolGrade.GRADE_1 -> listOf(
                    "Abraham, Sarah & Joseph's Coat" to "Abraham, Sara y José de Egipto",
                    "David the Shepherd & Psalm 23" to "David Pastor y el Salmo 23",
                    "Miracles of Jesus: Loaves & Fishes" to "Milagros de Jesús: Panes y Peces",
                    "Hail Mary & Loving Our Neighbors" to "Ave María y Amar al Prójimo"
                )[quarter - 1]
                HomeschoolGrade.GRADE_2 -> listOf(
                    "Moses, the Burning Bush & Ten Commandments" to "Moisés y los Diez Mandamientos",
                    "The Good Samaritan & Lost Sheep" to "El Buen Samaritano y la Oveja Perdida",
                    "The Last Supper & Living Bread" to "La Última Cena y el Pan de Vida",
                    "Praying the Joyful Mysteries" to "Rezando los Misterios Gozosos"
                )[quarter - 1]
                HomeschoolGrade.GRADE_3 -> listOf(
                    "Prophets of Hope: Elijah, Isaiah & Daniel" to "Profetas de Esperanza: Elías, Isaías y Daniel",
                    "The Beatitudes on the Hillside" to "Las Bienaventuranzas en el Monte",
                    "Pentecost & the Gifts of the Holy Spirit" to "Pentecostés y los Dones del Espíritu",
                    "The Works of Mercy in Action" to "Obras de Misericordia en Acción"
                )[quarter - 1]
                HomeschoolGrade.GRADE_4 -> listOf(
                    "Old & New Testament Books Overview" to "Panorama del Antiguo y Nuevo Testamento",
                    "Parables of the Kingdom of Heaven" to "Parábolas del Reino de los Cielos",
                    "Lives of Courageous Saints & Martyrs" to "Vidas de Santos y Mártires Valientes",
                    "Lectio Divina: Praying with Scripture" to "Lectio Divina: Orar con la Escritura"
                )[quarter - 1]
                HomeschoolGrade.GRADE_5 -> listOf(
                    "Covenant History from Genesis to Christ" to "Historia de la Alianza de Génesis a Cristo",
                    "The Nicene & Apostles' Creeds" to "El Credo Niceno y de los Apóstoles",
                    "Sacraments, Liturgy & Sacred Seasons" to "Sacramentos, Liturgia y Tiempos Sagrados",
                    "Ecumenism: Respecting All Christian Brothers" to "Ecumenismo: Unidad y Respeto Cristiano"
                )[quarter - 1]
                HomeschoolGrade.GRADE_6 -> listOf(
                    "Four Gospels Comparison & Context" to "Comparación de los Cuatro Evangelios",
                    "Letters of St. Paul & Early Church Life" to "Cartas de San Pablo e Iglesia Primitiva",
                    "Biblical Original Languages: Hebrew, Greek & Latin" to "Idiomas Bíblicos: Hebreo, Griego y Latín",
                    "Personal Creed & Lifelong Service Plan" to "Plan Personal de Fe y Servicio"
                )[quarter - 1]
            }
            HomeschoolSubject.SACRED_ART_MUSIC -> when (grade) {
                HomeschoolGrade.KINDERGARTEN -> listOf(
                    "Steady Beat, Clapping & Joyful Sing-Alongs" to "Pulso Musical, Palmas y Cantos Alegres",
                    "High & Low Pitch on the Xylophone" to "Sonidos Agudos y Graves en el Xilófono",
                    "Primary Colors & Rainbow Creation Art" to "Colores Primarios y Arte de la Creación",
                    "Singing Praise Lullabies Together" to "Cantando Canciones de Cuna Sagradas"
                )[quarter - 1]
                HomeschoolGrade.GRADE_1 -> listOf(
                    "Do-Re-Mi Solfège Ladder" to "Escalera Musical Do-Re-Mi",
                    "Quarter & Eighth Note Rhythms" to "Ritmos de Negras y Corcheas",
                    "Warm & Cool Colors in Stained Glass" to "Colores Cálidos y Fríos en Vitrales",
                    "Playing Simple Melodies on Piano" to "Tocando Melodías Sencillas al Piano"
                )[quarter - 1]
                HomeschoolGrade.GRADE_2 -> listOf(
                    "Treble Clef Lines & Spaces (E-G-B-D-F)" to "Clave de Sol: Líneas y Espacios",
                    "Instrument Families: Strings, Brass & Percussion" to "Familias de Instrumentos",
                    "Drawing Illuminated Initial Letters" to "Letras Capitales Iluminadas",
                    "Choir Breathing & Gentle Singing" to "Respiración Coral y Canto Suave"
                )[quarter - 1]
                HomeschoolGrade.GRADE_3 -> listOf(
                    "Reading C-Major Scales & Simple Hymns" to "Escala de Do Mayor e Himnos Sencillos",
                    "Gregorian Chant & Byzantine Melody" to "Canto Gregoriano y Melodía Bizantina",
                    "Iconography & Classical Painting Symbolism" to "Iconografía y Simbolismo Sagrado",
                    "6-String Guitar Open Chords (C, G, D)" to "Acordes Abiertos de Guitarra (Do, Sol, Re)"
                )[quarter - 1]
                HomeschoolGrade.GRADE_4 -> listOf(
                    "Time Signatures (4/4 & 3/4) & Rhythm Trees" to "Compases (4/4 y 3/4) y Árbol Rítmico",
                    "Major vs Minor Harmony & Chords" to "Armonía Mayor y Menor",
                    "Masterpieces of Rembrandt, Murillo & Fra Angelico" to "Obras Maestras de Rembrandt y Murillo",
                    "Composing a 4-Measure Hymn on the MIDI Sequencer" to "Componer 4 Compases en el Secuenciador MIDI"
                )[quarter - 1]
                HomeschoolGrade.GRADE_5 -> listOf(
                    "Polyphony, Bach, Palestrina & Handel" to "Polifonía: Bach, Palestrina y Händel",
                    "Sacred Music Across World Cultures" to "Música Sagrada en las Culturas del Mundo",
                    "Perspective Drawing & Cathedral Architecture" to "Perspectiva y Arquitectura de Catedrales",
                    "Arranging Melody, Harmony & Percussion" to "Arreglos de Melodía, Armonía y Percusión"
                )[quarter - 1]
                HomeschoolGrade.GRADE_6 -> listOf(
                    "Music Theory: Key Signatures & Intervals" to "Teoría Musical: Armaduras e Intervalos",
                    "Sacred Calligraphy & Manuscript Illumination" to "Caligrafía Sagrada e Iluminación",
                    "Conducting, Choir Harmony & Dynamics" to "Dirección Coral, Armonía y Dinámica",
                    "Original Family Hymn & Art Exhibition" to "Himno Original y Exposición Familiar"
                )[quarter - 1]
            }
            HomeschoolSubject.COMPASSION_EARTH_SKILLS -> when (grade) {
                HomeschoolGrade.KINDERGARTEN -> listOf(
                    "Sharing, Taking Turns & Saying Please/Thank You" to "Compartir, Turnos y Gratitud",
                    "Gentle Hands with Pets & Plants" to "Manos Suaves con Mascotas y Plantas",
                    "Naming Feelings & Calm Breathing" to "Nombrar Emociones y Respirar en Paz",
                    "Helping Around the House with Joy" to "Ayudar en Casa con Alegría"
                )[quarter - 1]
                HomeschoolGrade.GRADE_1 -> listOf(
                    "Honesty, Keeping Promises & Listening" to "Honestidad, Promesas y Escucha",
                    "Saving Water & Turning Off Lights" to "Cuidar el Agua y la Energía",
                    "Being a Kind Friend to Someone New" to "Ser Amigo Amable con Quien Llega",
                    "Gratitude Journal & Family Teamwork" to "Diario de Gratitud y Trabajo en Familia"
                )[quarter - 1]
                HomeschoolGrade.GRADE_2 -> listOf(
                    "Patience, Forgiveness & Apologizing Sincerely" to "Paciencia, Perdón y Disculpas Sinceras",
                    "Reduce, Reuse, Recycle & Garden Care" to "Reducir, Reutilizar, Reciclar y Jardín",
                    "Empathy: Stepping Into Another's Shoes" to "Empatía: Ponerse en el Lugar del Otro",
                    "Generosity & Sharing with Neighbors" to "Generosidad y Compartir con Vecinos"
                )[quarter - 1]
                HomeschoolGrade.GRADE_3 -> listOf(
                    "Courage, Self-Control & Digital Kindness" to "Valentía, Autocontrol y Bondad Digital",
                    "Caring for Pollinators, Birds & Wildlife" to "Cuidar Polinizadores, Aves y Fauna",
                    "Resolving Disagreements Peacefully" to "Resolver Desacuerdos en Paz",
                    "Gratitude for Elders & Intergenerational Care" to "Honrar a los Mayores y Abuelos"
                )[quarter - 1]
                HomeschoolGrade.GRADE_4 -> listOf(
                    "Cardinal Virtues: Prudence, Justice, Fortitude & Temperance" to "Virtudes Cardinales en la Vida Diaria",
                    "Stewardship of Creation & Zero-Waste Projects" to "Cuidado de la Creación y Cero Desperdicio",
                    "Standing Up Kindly Against Bullying" to "Defender con Bondad Frente al Acoso",
                    "Time Management & Goal Setting" to "Gestión del Tiempo y Metas"
                )[quarter - 1]
                HomeschoolGrade.GRADE_5 -> listOf(
                    "Theological Virtues: Faith, Hope & Charity" to "Virtudes Teologales: Fe, Esperanza y Caridad",
                    "Community Service & Food-Pantry Solidarity" to "Servicio Comunitario y Solidaridad",
                    "Wise Media Habits & Truthfulness" to "Hábitos Digitales Sabios y Verdad",
                    "Financial Stewardship: Save, Share & Spend" to "Administración Sabia: Ahorrar y Compartir"
                )[quarter - 1]
                HomeschoolGrade.GRADE_6 -> listOf(
                    "Servant Leadership & Ethical Decision Making" to "Liderazgo de Servicio y Ética",
                    "Ecological Stewardship (Laudato Si' Action Plan)" to "Plan de Acción Ecológica (Laudato Si')",
                    "Peer Mediation & Compassionate Communication" to "Mediación y Comunicación Compasiva",
                    "Capstone Family & Community Service Project" to "Proyecto Final de Servicio Comunitario"
                )[quarter - 1]
            }
        }

    fun buildQuarterlyLessons(): List<HomeschoolLesson> = buildList {
        HomeschoolGrade.entries.forEach { grade ->
            HomeschoolSubject.entries.forEach { subject ->
                quarterUnits.forEach { q ->
                    val (skillEn, skillEs) = subjectSkillFor(grade, subject, q.quarter)
                    val id = "hs_v36_g${grade.index}_${subject.name.lowercase()}_q${q.quarter}"
                    add(
                        HomeschoolLesson(
                            id = id,
                            grade = grade,
                            subject = subject,
                            titleEn = "Q${q.quarter} (${q.weeksLabelEn}): $skillEn",
                            titleEs = "T${q.quarter} (${q.weeksLabelEs}): $skillEs",
                            objectiveEn = "Master $skillEn for ${grade.fullTitleEn} while ${q.focusEn}.",
                            objectiveEs = "Dominar $skillEs en ${grade.fullTitleEs} para ${q.focusEs}.",
                            keyScriptureRef = q.scriptureRef,
                            keyScriptureEn = q.scriptureEn,
                            keyScriptureEs = q.scriptureEs,
                            lessonTextEn = "Welcome to ${grade.fullTitleEn} • ${subject.labelEn} — Quarter ${q.quarter} (${q.themeEn})! Today we explore $skillEn. Start by reading the key idea aloud together, trace one clear worked example step-by-step on paper or our Visual Diagrams tab, and notice how God's beauty and order shine through ${subject.labelEn}. Take your time, ask curious questions, and celebrate every small step of growth!",
                            lessonTextEs = "¡Bienvenidos a ${grade.fullTitleEs} • ${subject.labelEs} — Trimestre ${q.quarter} (${q.themeEs})! Hoy exploramos $skillEs. Lean juntos la idea central, practiquen un ejemplo resuelto paso a paso en papel o en la pestaña de Diagramas Visuales y descubran la belleza y el orden de Dios en ${subject.labelEs}.",
                            handsOnProjectEn = "${grade.shortEn} Workshop (${q.weeksLabelEn}): Create a neat notebook page or mini-poster demonstrating '$skillEn' with 3 real-world examples from your home or neighborhood, then share it with your family.",
                            handsOnProjectEs = "Taller ${grade.shortEs} (${q.weeksLabelEs}): Crea una hoja de cuaderno o mini-póster demostrando '$skillEs' con 3 ejemplos reales de tu hogar o comunidad y compártelo en familia.",
                            quizQuestionEn = "What is the main learning goal of this ${grade.fullTitleEn} ${subject.labelEn} unit?",
                            quizQuestionEs = "¿Cuál es el objetivo principal de esta unidad de ${subject.labelEs} en ${grade.fullTitleEs}?",
                            quizOptionsEn = listOf(
                                "Practicing $skillEn thoughtfully and applying it with love",
                                "Rushing without checking our understanding",
                                "Skipping hands-on practice completely"
                            ),
                            quizOptionsEs = listOf(
                                "Practicar $skillEs con atención y aplicarlo con amor",
                                "Apresurarse sin revisar lo aprendido",
                                "Saltarse toda la práctica creativa"
                            ),
                            correctOptionIndex = 0,
                            encouragementEn = "Well done, ${grade.fullTitleEn} scholar! You completed Quarter ${q.quarter} in ${subject.labelEn}!",
                            encouragementEs = "¡Excelente trabajo! ¡Completaste el Trimestre ${q.quarter} de ${subject.labelEs}!"
                        )
                    )
                }
            }
        }
    }
}

enum class VisualDiagramKind {
    PLACE_VALUE_FRACTIONS,
    SENTENCE_GRAMMAR_TREE,
    WATER_CYCLE_CREATION,
    SOLAR_SYSTEM_TILT,
    BIBLICAL_WORLD_TIMELINE,
    MUSIC_STAFF_RHYTHM,
    PLANT_CELL_PHOTOSYNTHESIS,
    VIRTUES_BEATITUDES_COMPASS
}

data class HomeschoolVisualDiagram(
    val id: String,
    val kind: VisualDiagramKind,
    val titleEn: String,
    val titleEs: String,
    val gradeBandEn: String,
    val gradeBandEs: String,
    val subjectLabelEn: String,
    val subjectLabelEs: String,
    val summaryEn: String,
    val summaryEs: String,
    val workedExampleEn: String,
    val workedExampleEs: String,
    val keyTakeawaysEn: List<String>,
    val keyTakeawaysEs: List<String>
)

data class ScopeSequenceQuarter(
    val quarter: Int,
    val weeksRangeEn: String,
    val weeksRangeEs: String,
    val milestonesEn: List<String>,
    val milestonesEs: List<String>
)

object HomeschoolVisualDiagramsAndPdfExporter {

    val all8VisualDiagrams: List<HomeschoolVisualDiagram> = listOf(
        HomeschoolVisualDiagram(
            id = "diag_01_fractions",
            kind = VisualDiagramKind.PLACE_VALUE_FRACTIONS,
            titleEn = "1. Place Value Blocks & Equivalent Fractions Bar",
            titleEs = "1. Bloques de Valor Posicional y Barras de Fracciones",
            gradeBandEn = "Grades K–6",
            gradeBandEs = "Kínder a 6.º",
            subjectLabelEn = "Math",
            subjectLabelEs = "Matemáticas",
            summaryEn = "Visualizes Ones, Tens, Hundreds alongside a stacked fraction wall showing 1 whole = 2/2 = 4/4 = 8/8.",
            summaryEs = "Muestra Unidades, Decenas y Centenas junto a un muro de fracciones donde 1 entero = 2/2 = 4/4 = 8/8.",
            workedExampleEn = "Worked Example: Compare 1/2 and 2/4 on the bar wall. Both align at the exact midpoint (0.5 = 50%), proving 1/2 = 2/4 = 4/8!",
            workedExampleEs = "Ejemplo Resuelto: Compara 1/2 y 2/4 en las barras. Ambos llegan exactamente a la mitad (0.5 = 50%), demostrando que 1/2 = 2/4 = 4/8.",
            keyTakeawaysEn = listOf("10 Ones = 1 Ten; 10 Tens = 1 Hundred", "Numerator = parts shaded; Denominator = equal parts in 1 whole", "Equivalent fractions name the same amount"),
            keyTakeawaysEs = listOf("10 Unidades = 1 Decena; 10 Decenas = 1 Centena", "Numerador = partes tomadas; Denominador = partes iguales", "Las fracciones equivalentes representan el mismo valor")
        ),
        HomeschoolVisualDiagram(
            id = "diag_02_grammar_tree",
            kind = VisualDiagramKind.SENTENCE_GRAMMAR_TREE,
            titleEn = "2. Parts of Speech & Sentence Diagram Tree",
            titleEs = "2. Categorías Gramaticales y Árbol de Oraciones",
            gradeBandEn = "Grades 1–6",
            gradeBandEs = "1.º a 6.º Grado",
            subjectLabelEn = "Grammar & Writing",
            subjectLabelEs = "Gramática y Escritura",
            summaryEn = "Breaks down a joyful sentence into Subject (Noun + Adjective) and Predicate (Verb + Adverb + Object).",
            summaryEs = "Divide una oración en Sujeto (Sustantivo + Adjetivo) y Predicado (Verbo + Adverbio + Complemento).",
            workedExampleEn = "Worked Example: 'Kind shepherds joyfully watched peaceful flocks.' Subject = shepherds (modified by Kind) | Verb = watched (modified by joyfully) | Object = flocks (modified by peaceful).",
            workedExampleEs = "Ejemplo Resuelto: 'Los pastores amables cuidaban alegremente sus ovejas.' Sujeto = pastores | Verbo = cuidaban | Adverbio = alegremente.",
            keyTakeawaysEn = listOf("Every complete sentence needs a Subject and a Predicate", "Adjectives describe Nouns; Adverbs describe Verbs", "Clear structure helps our kind words shine"),
            keyTakeawaysEs = listOf("Toda oración completa tiene Sujeto y Predicado", "Los adjetivos describen sustantivos; los adverbios describen verbos", "Una estructura clara da belleza a la escritura")
        ),
        HomeschoolVisualDiagram(
            id = "diag_03_water_cycle",
            kind = VisualDiagramKind.WATER_CYCLE_CREATION,
            titleEn = "3. The Water Cycle & Living Creation Ecosystem",
            titleEs = "3. El Ciclo del Agua y Ecosistema de la Creación",
            gradeBandEn = "Grades K–6",
            gradeBandEs = "Kínder a 6.º",
            subjectLabelEn = "Science & Nature",
            subjectLabelEs = "Ciencias y Naturaleza",
            summaryEn = "Illustrates Sunlight → Evaporation → Condensation (Clouds) → Precipitation (Rain/Snow) → Collection (Rivers & Sea).",
            summaryEs = "Ilustra Luz Solar → Evaporación → Condensación (Nubes) → Precipitación (Lluvia) → Recolección (Ríos y Mar).",
            workedExampleEn = "Worked Example: Warm sunlight turns ocean water into invisible vapor (Evaporation). High in cool air it forms fluffy clouds (Condensation) and falls as refreshing rain (Precipitation) watering gardens!",
            workedExampleEs = "Ejemplo Resuelto: El sol calienta el agua formando vapor (Evaporación), que al subir forma nubes (Condensación) y cae como lluvia (Precipitación) regando los campos.",
            keyTakeawaysEn = listOf("God recycles Earth's water continuously", "Watersheds carry raindrops from mountains to seas", "Keeping streams clean protects every living creature"),
            keyTakeawaysEs = listOf("La naturaleza recicla el agua continuamente", "Las cuencas llevan cada gota de la montaña al mar", "Cuidar los ríos protege a toda la creación")
        ),
        HomeschoolVisualDiagram(
            id = "diag_04_solar_system",
            kind = VisualDiagramKind.SOLAR_SYSTEM_TILT,
            titleEn = "4. Solar System Orbits & Earth's 23.5° Axial Tilt",
            titleEs = "4. Órbitas del Sistema Solar e Inclinación Terrestre (23.5°)",
            gradeBandEn = "Grades 2–6",
            gradeBandEs = "2.º a 6.º Grado",
            subjectLabelEn = "Science & Nature",
            subjectLabelEs = "Ciencias y Naturaleza",
            summaryEn = "Shows the Sun at center with the 8 planets in order and explains how Earth's 23.5° tilt creates Spring, Summer, Autumn, and Winter.",
            summaryEs = "Muestra el Sol al centro, los 8 planetas en orden y cómo la inclinación de 23.5° produce las 4 estaciones.",
            workedExampleEn = "Worked Example: When the Northern Hemisphere tilts toward the Sun in June, sunlight hits more directly (Summer) while the Southern Hemisphere enjoys Winter!",
            workedExampleEs = "Ejemplo Resuelto: Cuando el Hemisferio Norte se inclina hacia el Sol en junio, recibe luz más directa (Verano), mientras en el Sur es Invierno.",
            keyTakeawaysEn = listOf("Order: Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune", "Earth rotates every 24 hours (day/night) and orbits in 365.25 days", "Axial tilt (23.5°)—not distance—causes our seasons"),
            keyTakeawaysEs = listOf("Orden: Mercurio, Venus, Tierra, Marte, Júpiter, Saturno, Urano, Neptuno", "Rotación = 24 horas; Traslación = 365.25 días", "La inclinación de 23.5° causa las estaciones")
        ),
        HomeschoolVisualDiagram(
            id = "diag_05_timeline",
            kind = VisualDiagramKind.BIBLICAL_WORLD_TIMELINE,
            titleEn = "5. Biblical & World History Master Timeline",
            titleEs = "5. Línea de Tiempo Maestra: Biblia e Historia Mundial",
            gradeBandEn = "Grades 2–6",
            gradeBandEs = "2.º a 6.º Grado",
            subjectLabelEn = "History & Geography",
            subjectLabelEs = "Historia y Geografía",
            summaryEn = "Connects Creation & Patriarchs → Exodus → King David → Birth of Jesus (c. 4 BC–1 AD) → Early Church → Medieval Universities → Modern Era.",
            summaryEs = "Conecta Creación y Patriarcas → Éxodo → Rey David → Nacimiento de Jesús → Iglesia Primitiva → Universidades Medievales → Era Moderna.",
            workedExampleEn = "Worked Example: Notice how BC counts down toward Christ's birth (e.g., King David ~1000 BC → Isaiah ~700 BC) while AD counts forward (Nicaea 325 AD → Guadalupe 1531 AD → Today)!",
            workedExampleEs = "Ejemplo Resuelto: Observa cómo a.C. cuenta hacia atrás hacia Cristo (David ~1000 a.C. → Isaías ~700 a.C.) y d.C. avanza hacia hoy (Nicea 325 d.C. → Guadalupe 1531 d.C.).",
            keyTakeawaysEn = listOf("BC = Before Christ; AD = Anno Domini (Year of the Lord)", "Biblical history unfolds alongside Egypt, Greece, Rome & Aksum", "Timelines help kids link saints, maps, and inventions"),
            keyTakeawaysEs = listOf("a.C. = antes de Cristo; d.C. = después de Cristo", "La historia bíblica dialoga con Egipto, Grecia, Roma y Aksum", "Las líneas de tiempo unen santos, mapas e historia")
        ),
        HomeschoolVisualDiagram(
            id = "diag_06_music_staff",
            kind = VisualDiagramKind.MUSIC_STAFF_RHYTHM,
            titleEn = "6. Treble Clef Musical Staff & Rhythm Tree",
            titleEs = "6. Pentagrama en Clave de Sol y Árbol de Ritmos",
            gradeBandEn = "Grades K–6",
            gradeBandEs = "Kínder a 6.º",
            subjectLabelEn = "Sacred Music",
            subjectLabelEs = "Música Sagrada",
            summaryEn = "Maps the 5 Treble Clef lines (E-G-B-D-F), 4 spaces (F-A-C-E), and note values (Whole = 4, Half = 2, Quarter = 1, Eighth = 1/2).",
            summaryEs = "Muestra las 5 líneas en Clave de Sol (Mi-Sol-Si-Re-Fa), 4 espacios (Fa-La-Do-Mi) y figuras (Redonda=4, Blanca=2, Negra=1, Corchea=1/2).",
            workedExampleEn = "Worked Example: In 4/4 time, 1 Whole Note (4 beats) = 2 Half Notes (2+2) = 4 Quarter Notes (1+1+1+1). Try clapping it in the Kids Music Studio!",
            workedExampleEs = "Ejemplo Resuelto: En compás de 4/4, 1 Redonda (4 tiempos) = 2 Blancas (2+2) = 4 Negras (1+1+1+1). ¡Pruébalo en el Estudio Musical!",
            keyTakeawaysEn = listOf("Lines: Every Good Boy Does Fine (E-G-B-D-F)", "Spaces spell FACE (F-A-C-E)", "Music combines math fractions with joyful praise"),
            keyTakeawaysEs = listOf("Líneas: Mi - Sol - Si - Re - Fa", "Espacios: Fa - La - Do - Mi", "La música une fracciones matemáticas con alabanza alegre")
        ),
        HomeschoolVisualDiagram(
            id = "diag_07_plant_cell",
            kind = VisualDiagramKind.PLANT_CELL_PHOTOSYNTHESIS,
            titleEn = "7. Plant Cell & Photosynthesis Diagram",
            titleEs = "7. Diagrama de la Célula Vegetal y Fotosíntesis",
            gradeBandEn = "Grades 3–6",
            gradeBandEs = "3.º a 6.º Grado",
            subjectLabelEn = "Science & Nature",
            subjectLabelEs = "Ciencias y Naturaleza",
            summaryEn = "Labels Cell Wall, Cell Membrane, Nucleus (DNA), Vacuole, and green Chloroplasts converting Sunlight + Water + CO₂ → Oxygen + Glucose.",
            summaryEs = "Señala Pared Celular, Membrana, Núcleo (ADN), Vacuola y Cloroplastos transformando Sol + Agua + CO₂ → Oxígeno + Glucosa.",
            workedExampleEn = "Worked Example: Sunlight enters green Chloroplasts + Roots draw H₂O + Leaves breathe CO₂ → Plants produce sweet energy (Glucose) and release fresh Oxygen (O₂) for us to breathe!",
            workedExampleEs = "Ejemplo Resuelto: La luz solar entra en los Cloroplastos + Raíces absorben agua + Hojas toman CO₂ → La planta produce alimento y libera Oxígeno puro para respirar.",
            keyTakeawaysEn = listOf("Cell Wall gives plants sturdy shape", "Chloroplasts power Photosynthesis", "Planting trees refreshes the air for all creatures"),
            keyTakeawaysEs = listOf("La pared celular da firmeza a las plantas", "Los cloroplastos realizan la fotosíntesis", "Plantar árboles renueva el aire para todos")
        ),
        HomeschoolVisualDiagram(
            id = "diag_08_virtues_compass",
            kind = VisualDiagramKind.VIRTUES_BEATITUDES_COMPASS,
            titleEn = "8. Virtues & Beatitudes Character Compass",
            titleEs = "8. Brújula del Carácter: Virtudes y Bienaventuranzas",
            gradeBandEn = "Grades K–6",
            gradeBandEs = "Kínder a 6.º",
            subjectLabelEn = "Character & Virtues",
            subjectLabelEs = "Carácter y Virtudes",
            summaryEn = "Maps the 4 Cardinal Virtues (Prudence, Justice, Fortitude, Temperance) around the 3 Theological Virtues (Faith, Hope, Love).",
            summaryEs = "Ubica las 4 Virtudes Cardinales (Prudencia, Justicia, Fortaleza, Templanza) en torno a Fe, Esperanza y Caridad.",
            workedExampleEn = "Worked Example: Facing a hard choice? Check the Compass: Prudence (Is it wise?), Justice (Is it fair?), Fortitude (Does it take courage?), Temperance (Is it balanced?), and Love (Does it bless others?).",
            workedExampleEs = "Ejemplo Resuelto: Ante una decisión difícil consulta la Brújula: Prudencia (¿es sabio?), Justicia (¿es justo?), Fortaleza (¿pide valentía?), Templanza (¿es equilibrado?) y Amor.",
            keyTakeawaysEn = listOf("Love (Charity) is the magnetic north of the Christian compass", "Small daily habits build strong lifelong character", "Peacemakers reflect God's gentle heart"),
            keyTakeawaysEs = listOf("El Amor (Caridad) es el norte de la brújula cristiana", "Los pequeños hábitos diarios forjan un carácter firme", "Quienes construyen la paz reflejan el corazón de Dios")
        )
    )

    val scopeAndSequence36Weeks: List<ScopeSequenceQuarter> = listOf(
        ScopeSequenceQuarter(
            quarter = 1,
            weeksRangeEn = "Weeks 1–9 (Quarter 1: Foundations & Wonder)",
            weeksRangeEs = "Semanas 1–9 (Trimestre 1: Fundamentos y Asombro)",
            milestonesEn = listOf(
                "Weeks 1–3: Morning prayer rhythm, Reading & Phonics placement, Math Place Value & Counting warm-ups.",
                "Weeks 4–6: Grammar & Writing daily journals, Creation Science nature walks, Biblical Geography maps.",
                "Weeks 7–9: Sacred Music rhythm clapping, Virtues Compass check-in, Quarter 1 Family Showcase."
            ),
            milestonesEs = listOf(
                "Semanas 1–3: Ritmo de oración matutina, Lectura y Fonética, Valor Posicional en Matemáticas.",
                "Semanas 4–6: Diarios de Gramática y Escritura, paseos de Ciencias, mapas de Geografía Bíblica.",
                "Semanas 7–9: Ritmos en Música Sagrada, Brújula de Virtudes y Muestra Familiar del Trimestre 1."
            )
        ),
        ScopeSequenceQuarter(
            quarter = 2,
            weeksRangeEn = "Weeks 10–18 (Quarter 2: Patterns, Order & Discovery)",
            weeksRangeEs = "Semanas 10–18 (Trimestre 2: Patrones, Orden y Descubrimiento)",
            milestonesEn = listOf(
                "Weeks 10–12: Sentence Diagramming & Paragraph craft, Core Math operations & Fraction Bars.",
                "Weeks 13–15: Water Cycle & Solar System lab diagrams, Lives of Saints & Advent/Christmas Scripture.",
                "Weeks 16–18: Hymn singing & Treble Clef reading, Mid-Year Assessment & Gratitude Letters."
            ),
            milestonesEs = listOf(
                "Semanas 10–12: Árbol de Oraciones y párrafos, operaciones matemáticas y Barras de Fracciones.",
                "Semanas 13–15: Diagramas del Ciclo del Agua y Sistema Solar, Santos y Escritura de Adviento/Navidad.",
                "Semanas 16–18: Canto de himnos y Clave de Sol, repaso semestral y Cartas de Gratitud."
            )
        ),
        ScopeSequenceQuarter(
            quarter = 3,
            weeksRangeEn = "Weeks 19–27 (Quarter 3: Courage, Expression & Problem Solving)",
            weeksRangeEs = "Semanas 19–27 (Trimestre 3: Valentía, Expresión y Resolución)",
            milestonesEn = listOf(
                "Weeks 19–21: Research reports & persuasive kindness essays, Geometry, Decimals & Word Problems.",
                "Weeks 22–24: Plant Cells & Ecological Stewardship experiments, World Civilizations Timeline.",
                "Weeks 25–27: 4-Measure MIDI/Piano composition, Lenten/Spring Works of Mercy community project."
            ),
            milestonesEs = listOf(
                "Semanas 19–21: Informes y ensayos amables, Geometría, Decimales y Problemas Razonados.",
                "Semanas 22–24: Experimentos de Célula Vegetal y Ecología, Línea de Tiempo Mundial.",
                "Semanas 25–27: Composición en Piano/MIDI y proyecto de Obras de Misericordia."
            )
        ),
        ScopeSequenceQuarter(
            quarter = 4,
            weeksRangeEn = "Weeks 28–36 (Quarter 4: Mastery, Synthesis & Capstone Showcase)",
            weeksRangeEs = "Semanas 28–36 (Trimestre 4: Dominio, Síntesis y Proyecto Final)",
            milestonesEn = listOf(
                "Weeks 28–30: Literature circle book presentations, Comprehensive Math review & real-life budgeting.",
                "Weeks 31–33: Capstone Science fair experiment, Biblical Languages discovery & Historical Map Atlas.",
                "Weeks 34–36: Complete Student Workbook portfolio review, Original Hymn performance & Grade Graduation!"
            ),
            milestonesEs = listOf(
                "Semanas 28–30: Presentaciones de lectura, repaso integral de Matemáticas y presupuesto solidario.",
                "Semanas 31–33: Feria científica familiar, idiomas bíblicos y Atlas Histórico.",
                "Semanas 34–36: Revisión del Cuaderno de Trabajo, concierto familiar y graduación de grado."
            )
        )
    )

    val parentsTeachersMasterGuideEn: List<Pair<String, String>> = listOf(
        "Gentle Daily Rhythm (2.5–4 Hours/Day)" to "Begin with a 5-minute Morning Prayer & Psalm, tackle Math & Reading while minds are fresh (45–60 min), take an outdoor Creation break, then enjoy Science, History, Grammar, Sacred Music & Character projects together.",
        "Multi-Age Family Teaching Tip" to "Keep Bible, History, Science Diagrams, and Sacred Music together around the kitchen table while each child works at their own K–6 grade level in Phonics, Grammar, and Math.",
        "Grading & Encouragement Rubric" to "Prioritize mastery and curiosity over speed: 3 = Mastered & Ready to Teach Someone Else; 2 = Growing Steadily with Light Guidance; 1 = Let's Revisit Together with a Visual Diagram.",
        "100% Offline Printable Packs" to "Tap any of the 3 PDF Export buttons below to generate print-ready offline PDFs (Teacher Guide with Answer Keys, Student Workbook, and Visual Diagrams Atlas) with zero internet or broad storage permissions."
    )

    val parentsTeachersMasterGuideEs: List<Pair<String, String>> = listOf(
        "Ritmo Diario Sereno (2.5–4 Horas/Día)" to "Inicia con 5 minutos de Oración y Salmo, trabaja Matemáticas y Lectura con mente fresca (45–60 min), toma un descanso al aire libre y disfruta Ciencias, Historia, Gramática, Música y Virtudes.",
        "Consejo para Familias Multigrado" to "Comparte Biblia, Historia, Diagramas de Ciencias y Música en la mesa familiar mientras cada hijo avanza a su grado K–6 en Lectura, Gramática y Matemáticas.",
        "Rúbrica de Ánimo y Dominio" to "Prioriza la comprensión real sobre la prisa: 3 = Dominado y listo para explicar; 2 = Creciendo con guía suave; 1 = Repasemos juntos con un Diagrama Visual.",
        "Paquetes PDF 100% Sin Conexión" to "Toca cualquiera de los 3 botones de exportación PDF para generar documentos listos para imprimir o compartir sin internet ni permisos invasivos."
    )

    enum class PdfExportType { TEACHER_GUIDE, STUDENT_WORKBOOK, VISUAL_DIAGRAMS_ATLAS }

    /**
     * Generates a clean multi-page offline PDF inside app-private cache/homeschool_pdfs/
     * and launches Android's standard share/viewer chooser via FileProvider (zero storage permissions).
     */
    fun exportAndSharePdf(
        context: Context,
        grade: HomeschoolGrade,
        exportType: PdfExportType,
        isEs: Boolean
    ): Result<File> = runCatching {
        val outDir = File(context.cacheDir, "homeschool_pdfs").apply { mkdirs() }
        val fileName = when (exportType) {
            PdfExportType.TEACHER_GUIDE -> "SacredLight_${grade.shortEn}_Teacher_Guide_AnswerKeys.pdf"
            PdfExportType.STUDENT_WORKBOOK -> "SacredLight_${grade.shortEn}_Student_Workbook.pdf"
            PdfExportType.VISUAL_DIAGRAMS_ATLAS -> "SacredLight_K6_Visual_Diagrams_Atlas.pdf"
        }
        val outFile = File(outDir, fileName)
        val doc = PdfDocument()

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(30, 58, 95)
            textSize = 16f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val headingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(120, 68, 22)
            textSize = 12f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(35, 35, 35)
            textSize = 9.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
        val accentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(16, 110, 72)
            textSize = 9.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }

        val pageWidth = 595 // A4 points
        val pageHeight = 842
        val marginX = 40f
        val maxTextWidth = pageWidth - 80f
        var pageNum = 1
        var page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
        var canvas = page.canvas
        var y = 52f

        fun ensureSpace(needed: Float) {
            if (y + needed > pageHeight - 44f) {
                doc.finishPage(page)
                pageNum += 1
                page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
                canvas = page.canvas
                y = 48f
            }
        }

        fun drawWrapped(text: String, paint: Paint, lineStep: Float = 13.5f) {
            val words = text.split(Regex("\\s+"))
            var line = ""
            words.forEach { word ->
                val candidate = if (line.isEmpty()) word else "$line $word"
                if (paint.measureText(candidate) > maxTextWidth && line.isNotEmpty()) {
                    ensureSpace(lineStep)
                    canvas.drawText(line, marginX, y, paint)
                    y += lineStep
                    line = word
                } else {
                    line = candidate
                }
            }
            if (line.isNotEmpty()) {
                ensureSpace(lineStep)
                canvas.drawText(line, marginX, y, paint)
                y += lineStep
            }
        }

        val gradeTitle = if (isEs) grade.fullTitleEs else grade.fullTitleEn
        val headerTitle = when (exportType) {
            PdfExportType.TEACHER_GUIDE -> if (isEs) "Sacred Light K–6 • Guía del Maestro y Respuestas ($gradeTitle)" else "Sacred Light K–6 • Teacher Guide & Answer Keys ($gradeTitle)"
            PdfExportType.STUDENT_WORKBOOK -> if (isEs) "Sacred Light K–6 • Cuaderno Imprimible del Estudiante ($gradeTitle)" else "Sacred Light K–6 • Printable Student Workbook ($gradeTitle)"
            PdfExportType.VISUAL_DIAGRAMS_ATLAS -> if (isEs) "Sacred Light K–6 • Atlas de 8 Diagramas Visuales" else "Sacred Light K–6 • 8 Visual Diagrams Atlas"
        }
        drawWrapped(headerTitle, titlePaint, 20f)
        drawWrapped(
            if (isEs) "100% Sin Conexión • 7 Grados × 8 Materias • Plan Anual de 36 Semanas"
            else "100% Offline • 7 Grades × 8 Subjects • 36-Week Scope & Sequence",
            accentPaint,
            16f
        )
        y += 8f

        when (exportType) {
            PdfExportType.TEACHER_GUIDE -> {
                drawWrapped(if (isEs) "GUÍA PARA PADRES Y MAESTROS" else "PARENTS & TEACHERS MASTER GUIDE", headingPaint, 16f)
                val guideItems = if (isEs) parentsTeachersMasterGuideEs else parentsTeachersMasterGuideEn
                guideItems.forEach { (h, b) ->
                    drawWrapped("• $h: $b", bodyPaint)
                    y += 3f
                }
                y += 8f
                drawWrapped(if (isEs) "PLAN ANUAL DE 36 SEMANAS" else "36-WEEK SCOPE & SEQUENCE", headingPaint, 16f)
                scopeAndSequence36Weeks.forEach { q ->
                    drawWrapped(if (isEs) q.weeksRangeEs else q.weeksRangeEn, accentPaint, 14f)
                    (if (isEs) q.milestonesEs else q.milestonesEn).forEach { m -> drawWrapped("  - $m", bodyPaint) }
                    y += 4f
                }
                y += 8f
                val gradeLessons = OfflineHomeschoolCurriculumData.lessonsFor(grade)
                drawWrapped(
                    if (isEs) "LECCIONES Y CLAVES DE RESPUESTA (${gradeLessons.size} Lecciones)"
                    else "LESSONS & ANSWER KEYS (${gradeLessons.size} Lessons)",
                    headingPaint,
                    16f
                )
                gradeLessons.forEachIndexed { idx, lesson ->
                    ensureSpace(72f)
                    val title = if (isEs) lesson.titleEs else lesson.titleEn
                    val subj = if (isEs) lesson.subject.labelEs else lesson.subject.labelEn
                    val qText = if (isEs) lesson.quizQuestionEs else lesson.quizQuestionEn
                    val opts = if (isEs) lesson.quizOptionsEs else lesson.quizOptionsEn
                    val answer = opts.getOrElse(lesson.correctOptionIndex) { opts.firstOrNull().orEmpty() }
                    drawWrapped("${idx + 1}. [$subj] $title", headingPaint, 14f)
                    drawWrapped("${if (isEs) "Objetivo" else "Objective"}: ${if (isEs) lesson.objectiveEs else lesson.objectiveEn}", bodyPaint)
                    drawWrapped("${if (isEs) "Pregunta" else "Quiz"}: $qText", bodyPaint)
                    drawWrapped("${if (isEs) "Clave de Respuesta" else "Answer Key"}: $answer", accentPaint)
                    y += 6f
                }
            }
            PdfExportType.STUDENT_WORKBOOK -> {
                val gradeLessons = OfflineHomeschoolCurriculumData.lessonsFor(grade)
                drawWrapped(if (isEs) "Nombre del Estudiante: ____________________________  Fecha: ______________" else "Student Name: ____________________________  Date: ______________", headingPaint, 18f)
                y += 6f
                gradeLessons.forEachIndexed { idx, lesson ->
                    ensureSpace(96f)
                    val title = if (isEs) lesson.titleEs else lesson.titleEn
                    val subj = if (isEs) lesson.subject.labelEs else lesson.subject.labelEn
                    val project = if (isEs) lesson.handsOnProjectEs else lesson.handsOnProjectEn
                    val qText = if (isEs) lesson.quizQuestionEs else lesson.quizQuestionEn
                    val opts = if (isEs) lesson.quizOptionsEs else lesson.quizOptionsEn
                    drawWrapped("${idx + 1}. [$subj] $title", headingPaint, 14f)
                    drawWrapped("${lesson.keyScriptureRef}: ${if (isEs) lesson.keyScriptureEs else lesson.keyScriptureEn}", bodyPaint)
                    drawWrapped("${if (isEs) "Actividad" else "Hands-On Project"}: $project", bodyPaint)
                    drawWrapped("${if (isEs) "Pregunta" else "Check-In"}: $qText", bodyPaint)
                    opts.forEachIndexed { oIdx, opt ->
                        drawWrapped("   [ ] ${('A' + oIdx)}. $opt", bodyPaint)
                    }
                    drawWrapped("   ${if (isEs) "Mis notas:" else "My notes:"} ___________________________________________________________", bodyPaint)
                    y += 8f
                }
            }
            PdfExportType.VISUAL_DIAGRAMS_ATLAS -> {
                all8VisualDiagrams.forEach { d ->
                    ensureSpace(110f)
                    drawWrapped(if (isEs) d.titleEs else d.titleEn, headingPaint, 15f)
                    drawWrapped("${if (isEs) d.subjectLabelEs else d.subjectLabelEn} • ${if (isEs) d.gradeBandEs else d.gradeBandEn}", accentPaint, 13f)
                    drawWrapped(if (isEs) d.summaryEs else d.summaryEn, bodyPaint)
                    drawWrapped(if (isEs) d.workedExampleEs else d.workedExampleEn, bodyPaint)
                    (if (isEs) d.keyTakeawaysEs else d.keyTakeawaysEn).forEach { tk ->
                        drawWrapped("   • $tk", bodyPaint)
                    }
                    y += 10f
                }
            }
        }

        doc.finishPage(page)
        FileOutputStream(outFile).use { fos -> doc.writeTo(fos) }
        doc.close()

        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", outFile)
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, headerTitle)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val chooser = Intent.createChooser(
            shareIntent,
            if (isEs) "Abrir o Imprimir PDF sin conexión" else "Open or Print Offline PDF"
        ).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(chooser)
        outFile
    }
}
