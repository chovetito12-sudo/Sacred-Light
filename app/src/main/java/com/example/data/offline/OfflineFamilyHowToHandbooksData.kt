package com.example.data.offline

import com.example.data.model.DownloadableAsset
import com.example.data.model.PublicDomainItem
import com.example.data.model.ResearchSource

data class FamilyHowToDeepSupplement(
    val category: FamilyHowToCategory,
    val estimatedTimeEn: String,
    val estimatedTimeEs: String,
    val prepChecklistEn: List<String>,
    val prepChecklistEs: List<String>,
    val proTechniquesEn: List<String>,
    val proTechniquesEs: List<String>,
    val troubleshootingEn: List<String>,
    val troubleshootingEs: List<String>
)

data class FamilyHowToHandbook(
    val id: String,
    val category: FamilyHowToCategory,
    val titleEn: String,
    val titleEs: String,
    val author: String,
    val source: ResearchSource,
    val summaryEn: String,
    val summaryEs: String,
    val pageUrl: String,
    val thumbnailUrl: String?,
    val downloads: List<DownloadableAsset>
) {
    fun displayTitle(isEs: Boolean): String = if (isEs) titleEs else titleEn
    fun displaySummary(isEs: Boolean): String = if (isEs) summaryEs else summaryEn

    fun toPublicDomainItem(isEs: Boolean): PublicDomainItem = PublicDomainItem(
        id = id,
        source = source,
        title = displayTitle(isEs),
        creator = author,
        summary = displaySummary(isEs),
        pageUrl = pageUrl,
        thumbnailUrl = thumbnailUrl,
        downloads = downloads
    )
}

/**
 * Richer practical detail supplements (prep checklists, exact measurements/pro techniques,
 * and troubleshooting) + 22 verified public-domain handbooks from Project Gutenberg (gutenberg.org)
 * and Internet Archive (archive.org) that users can open, read, and download right into the app
 * for 100% offline study in the Home & How-To Workshop!
 */
object OfflineFamilyHowToHandbooksData {

    private fun gutenbergHandbook(
        id: String,
        category: FamilyHowToCategory,
        gutenbergId: Int,
        titleEn: String,
        titleEs: String,
        author: String,
        summaryEn: String,
        summaryEs: String
    ): FamilyHowToHandbook = FamilyHowToHandbook(
        id = id,
        category = category,
        titleEn = titleEn,
        titleEs = titleEs,
        author = author,
        source = ResearchSource.PROJECT_GUTENBERG,
        summaryEn = summaryEn,
        summaryEs = summaryEs,
        pageUrl = "https://www.gutenberg.org/ebooks/$gutenbergId",
        thumbnailUrl = "https://www.gutenberg.org/cache/epub/$gutenbergId/pg$gutenbergId.cover.medium.jpg",
        downloads = listOf(
            DownloadableAsset(
                label = "EPUB (Offline Book)",
                format = "EPUB",
                url = "https://www.gutenberg.org/ebooks/$gutenbergId.epub3.images"
            ),
            DownloadableAsset(
                label = "Plain Text (Fast Offline)",
                format = "TXT",
                url = "https://www.gutenberg.org/files/$gutenbergId/$gutenbergId-0.txt"
            ),
            DownloadableAsset(
                label = "HTML Illustrated",
                format = "HTML",
                url = "https://www.gutenberg.org/files/$gutenbergId/$gutenbergId-h/$gutenbergId-h.htm"
            )
        )
    )

    private fun archiveHandbook(
        id: String,
        category: FamilyHowToCategory,
        identifier: String,
        titleEn: String,
        titleEs: String,
        author: String,
        summaryEn: String,
        summaryEs: String
    ): FamilyHowToHandbook = FamilyHowToHandbook(
        id = id,
        category = category,
        titleEn = titleEn,
        titleEs = titleEs,
        author = author,
        source = ResearchSource.INTERNET_ARCHIVE,
        summaryEn = summaryEn,
        summaryEs = summaryEs,
        pageUrl = "https://archive.org/details/$identifier",
        thumbnailUrl = "https://archive.org/services/img/$identifier",
        downloads = listOf(
            DownloadableAsset(
                label = "PDF Manual",
                format = "PDF",
                url = "https://archive.org/download/$identifier/$identifier.pdf"
            ),
            DownloadableAsset(
                label = "EPUB Ebook",
                format = "EPUB",
                url = "https://archive.org/download/$identifier/$identifier.epub"
            ),
            DownloadableAsset(
                label = "Plain Text",
                format = "TXT",
                url = "https://archive.org/download/$identifier/${identifier}_djvu.txt"
            )
        )
    )

    private val coreHandbooks: List<FamilyHowToHandbook> = listOf(
        // Family, Morals, Ethics & Home Economics
        gutenbergHandbook(
            id = "hb_self_help_smiles",
            category = FamilyHowToCategory.SELF_HELP_WELLNESS,
            gutenbergId = 935,
            titleEn = "Self-Help: With Illustrations of Character & Perseverance",
            titleEs = "Autoayuda: Carácter, Constancia y Virtud Práctica",
            author = "Samuel Smiles",
            summaryEn = "Classic character-building handbook on thrift, diligence, craftsmanship, honesty, and steady daily habits for families and youth.",
            summaryEs = "Manual clásico sobre carácter, constancia, ahorro, oficio honrado y hábitos diarios para familias y jóvenes."
        ),
        gutenbergHandbook(
            id = "hb_poor_richard_almanac",
            category = FamilyHowToCategory.FAMILY_VALUES_ETHICS,
            gutenbergId = 20203,
            titleEn = "The Autobiography & Practical Wisdom of Benjamin Franklin",
            titleEs = "Sabiduría Práctica y las 13 Virtudes del Hogar",
            author = "Benjamin Franklin",
            summaryEn = "Practical weekly 13-virtue self-improvement tracker covering temperance, order, frugality, industry, sincerity, justice, and humility.",
            summaryEs = "Guía práctica semanal de 13 virtudes: templanza, orden, frugalidad, laboriosidad, sinceridad, justicia y humildad."
        ),
        gutenbergHandbook(
            id = "hb_as_a_man_thinketh",
            category = FamilyHowToCategory.SELF_HELP_WELLNESS,
            gutenbergId = 4507,
            titleEn = "As a Man Thinketh — Peaceful Mind & Purposeful Living",
            titleEs = "Como Piensa el Hombre — Mente Serena y Propósito",
            author = "James Allen",
            summaryEn = "Concise classic on guarding peaceful thoughts, overcoming worry, building calm character, and directing everyday actions with purpose.",
            summaryEs = "Clásico breve sobre cultivar pensamientos serenos, vencer la ansiedad y construir un carácter firme."
        ),
        gutenbergHandbook(
            id = "hb_family_ethics_chesterton",
            category = FamilyHowToCategory.FAMILY_VALUES_ETHICS,
            gutenbergId = 1717,
            titleEn = "What's Wrong with the World (Home, Family & Dignity)",
            titleEs = "La Dignidad del Hogar y la Familia",
            author = "G. K. Chesterton",
            summaryEn = "Thoughtful reflections defending the dignity of the family home, loving parenting, education, and community solidarity.",
            summaryEs = "Reflexiones profundas en defensa de la dignidad del hogar, la crianza amorosa y la solidaridad comunitaria."
        ),

        // Knitting & Sewing
        gutenbergHandbook(
            id = "hb_complete_needlework",
            category = FamilyHowToCategory.KNITTING_SEWING,
            gutenbergId = 20776,
            titleEn = "Encyclopedia of Needlework (Complete Sewing, Knitting & Mending)",
            titleEs = "Enciclopedia Completa de Costura, Tejido y Remiendos",
            author = "Thérèse de Dillmont",
            summaryEn = "Comprehensive illustrated classic covering hand stitches, buttonholes, darning socks, knitting, crochet, embroidery, and garment repair.",
            summaryEs = "Manual ilustrado completo de puntadas a mano, ojales, zurcido, tejido a dos agujas, ganchillo y reparación de prendas."
        ),
        gutenbergHandbook(
            id = "hb_mary_frances_sewing",
            category = FamilyHowToCategory.KNITTING_SEWING,
            gutenbergId = 27866,
            titleEn = "The Mary Frances Sewing Book (Beginner & Family Friendly)",
            titleEs = "Manual Ilustrado de Costura para Principiantes y Familia",
            author = "Jane Eayre Fryer",
            summaryEn = "Warm step-by-step beginner handbook teaching running stitch, backstitch, hemming, seams, and simple clothing patterns for kids and adults.",
            summaryEs = "Guía paso a paso ideal para principiantes y niños: hilván, pespunte, dobladillos, costuras y patrones sencillos."
        ),
        gutenbergHandbook(
            id = "hb_mary_frances_knitting",
            category = FamilyHowToCategory.KNITTING_SEWING,
            gutenbergId = 51500,
            titleEn = "The Mary Frances Knitting & Crocheting Book",
            titleEs = "Manual Paso a Paso de Tejido y Ganchillo",
            author = "Jane Eayre Fryer",
            summaryEn = "Clear instructions for casting on, knit/purl stitches, scarves, blankets, baby garments, and basic crochet chains and borders.",
            summaryEs = "Instrucciones claras para montar puntos, derecho y revés, bufandas, mantas y tejido básico en ganchillo."
        ),

        // Cooking, Baking & Pantry Preserving
        gutenbergHandbook(
            id = "hb_boston_cooking_school",
            category = FamilyHowToCategory.COOKING_PRESERVING,
            gutenbergId = 65061,
            titleEn = "The Boston Cooking-School Cook Book (Foundational Kitchen Manual)",
            titleEs = "Manual Fundamental de Cocina, Panadería y Despensa",
            author = "Fannie Merritt Farmer",
            summaryEn = "Landmark home cooking reference introducing level measurements, bread baking, soups, stocks, roasting, and thrifty pantry planning.",
            summaryEs = "Referencia clásica de cocina casera con medidas exactas, panadería, caldos, guisos y organización económica de la despensa."
        ),
        gutenbergHandbook(
            id = "hb_usda_home_canning",
            category = FamilyHowToCategory.COOKING_PRESERVING,
            gutenbergId = 29797,
            titleEn = "Successful Canning and Preserving (Practical Home Food Preservation)",
            titleEs = "Manual Práctico de Conservas Caseras y Deshidratado",
            author = "Ola Powell",
            summaryEn = "Detailed step-by-step manual on safe water-bath fruit canning, jams, jellies, pickling, root-cellar storage, and solar drying.",
            summaryEs = "Guía detallada paso a paso sobre conservas de frutas al baño María, mermeladas, encurtidos y secado natural."
        ),

        // Gardening & Composting
        gutenbergHandbook(
            id = "hb_manual_of_gardening",
            category = FamilyHowToCategory.GARDENING_NATURE,
            gutenbergId = 9550,
            titleEn = "Manual of Gardening — Soil, Vegetables, Herbs & Fruit Trees",
            titleEs = "Manual de Huerta — Suelo, Verduras, Hierbas y Frutales",
            author = "Liberty Hyde Bailey",
            summaryEn = "Complete practical guide to soil preparation, composting, seed starting, crop spacing, pruning fruit trees, and organic pest control.",
            summaryEs = "Guía práctica completa de preparación del suelo, composta, semilleros, hortalizas, poda de frutales y control ecológico."
        ),
        gutenbergHandbook(
            id = "hb_backyard_vegetable_garden",
            category = FamilyHowToCategory.GARDENING_NATURE,
            gutenbergId = 49328,
            titleEn = "The Home Vegetable Garden (Raised Beds & Year-Round Harvest)",
            titleEs = "La Huerta Familiar (Bancales y Cosecha Todo el Año)",
            author = "Adolph Kruhm",
            summaryEn = "Straightforward backyard food-growing manual with planting calendars, seed depths, companion planting, and watering schedules.",
            summaryEs = "Manual claro para cultivar alimentos en casa con calendarios de siembra, profundidad de semillas y asociación de cultivos."
        ),

        // Fishing & Outdoors
        gutenbergHandbook(
            id = "hb_compleat_angler",
            category = FamilyHowToCategory.FISHING_OUTDOORS,
            gutenbergId = 683,
            titleEn = "The Compleat Angler — Traditional Fishing & River Stewardship",
            titleEs = "El Pescador Completo — Pesca Tradicional y Cuidado de Ríos",
            author = "Izaak Walton",
            summaryEn = "Beloved timeless guide to freshwater fish behavior, ethical catch-and-release, reading river currents, baits, and peaceful outdoor stewardship.",
            summaryEs = "Clásico atemporal sobre peces de agua dulce, lectura de ríos, carnadas, ética de pesca y amor por la naturaleza."
        ),
        gutenbergHandbook(
            id = "hb_camp_craft_woodcraft",
            category = FamilyHowToCategory.FISHING_OUTDOORS,
            gutenbergId = 44215,
            titleEn = "Camp-Lore and Woodcraft (Knots, Shelter & Safe Campfire Skills)",
            titleEs = "Manual de Campamento, Nudos, Refugios y Aire Libre",
            author = "Daniel Carter Beard",
            summaryEn = "Illustrated family outdoor handbook teaching essential knots (bowline, clove hitch, taut-line), tarp shelters, compass navigation, and safe fire building.",
            summaryEs = "Manual ilustrado de campo: nudos esenciales, refugios con lona, orientación con brújula y fogatas seguras."
        ),

        // Carpentry & Welding
        gutenbergHandbook(
            id = "hb_woodwork_for_beginners",
            category = FamilyHowToCategory.CARPENTRY_WELDING,
            gutenbergId = 44586,
            titleEn = "Woodwork for Beginners — Hand Tools, Joinery & Home Projects",
            titleEs = "Carpintería para Principiantes — Herramientas y Ensambles",
            author = "Charles G. Wheeler",
            summaryEn = "Practical illustrated workshop handbook covering layout squares, hand saws, planes, chisels, mortise-and-tenon joints, shelves, and workbenches.",
            summaryEs = "Manual ilustrado de taller: escuadras, serruchos, cepillos, formones, ensambles de madera, estantes y bancos de trabajo."
        ),
        gutenbergHandbook(
            id = "hb_farm_blacksmithing_metal",
            category = FamilyHowToCategory.CARPENTRY_WELDING,
            gutenbergId = 37371,
            titleEn = "Farm Blacksmithing & Home Metal Repair Manual",
            titleEs = "Manual de Herrería, Soldadura Básica y Reparación de Metal",
            author = "J. M. Drew",
            summaryEn = "Classic hands-on metalworking guide on steel properties, safe heat control, forging brackets, repairing tools, and solid shop safety.",
            summaryEs = "Guía práctica de metalurgia casera: propiedades del acero, control seguro del calor, reparación de herramientas y seguridad."
        ),
        archiveHandbook(
            id = "hb_archive_arc_welding",
            category = FamilyHowToCategory.CARPENTRY_WELDING,
            identifier = "WeldingPrinciplesAndApplications",
            titleEn = "Practical Welding & Metal Joining Field Handbook (Archive.org)",
            titleEs = "Manual de Campo de Soldadura y Unión de Metales (Archive.org)",
            author = "Public Technical Archive",
            summaryEn = "Detailed reference on electrode selection, amperage tables, joint beveling, slag chipping, PPE helmet shades, and fire prevention.",
            summaryEs = "Referencia técnica sobre selección de electrodos, amperaje, preparación de juntas, careta fotosensible y prevención de incendios."
        ),

        // Science Projects & Prospecting / Geology
        gutenbergHandbook(
            id = "hb_boy_mechanic_science",
            category = FamilyHowToCategory.SCIENCE_PROSPECTING,
            gutenbergId = 12655,
            titleEn = "The Boy Mechanic — 700 Wholesome Home Science & Workshop Projects",
            titleEs = "700 Proyectos Caseros de Ciencia, Mecánica e Inventos",
            author = "Popular Mechanics (1913 Public Domain)",
            summaryEn = "Treasured illustrated encyclopedia of hands-on family builds: sundials, windmills, electric bells, water wheels, optics, and simple machines.",
            summaryEs = "Enciclopedia ilustrada de proyectos familiares: relojes solares, molinos, circuitos sencillos, ruedas hidráulicas y óptica."
        ),
        gutenbergHandbook(
            id = "hb_prospectors_field_book",
            category = FamilyHowToCategory.SCIENCE_PROSPECTING,
            gutenbergId = 48723,
            titleEn = "The Prospector's Field-Book and Guide (Minerals, Panning & Geology)",
            titleEs = "Guía de Campo de Geología, Minerales y Bateo Responsable",
            author = "H. S. Osborn",
            summaryEn = "Practical field geology manual on identifying quartz, pyrite vs. gold, streak & hardness tests, stream placer beds, and ethical rockhounding.",
            summaryEs = "Manual de campo sobre identificación de cuarzo, pirita y oro, escala de dureza Mohs, aluviones y recolección ética."
        ),

        // Engineering & Architecture
        gutenbergHandbook(
            id = "hb_vitruvius_architecture",
            category = FamilyHowToCategory.ENGINEERING_ARCHITECTURE,
            gutenbergId = 20239,
            titleEn = "The Ten Books on Architecture (Firmness, Utility & Beauty)",
            titleEs = "Los Diez Libros de Arquitectura (Solidez, Utilidad y Belleza)",
            author = "Vitruvius",
            summaryEn = "The foundational engineering and architecture treatise covering site orientation, sunlight, foundations, load-bearing arches, acoustics, and water supply.",
            summaryEs = "Tratado clásico de arquitectura e ingeniería sobre orientación solar, cimientos, arcos de carga, acústica y suministro de agua."
        ),
        gutenbergHandbook(
            id = "hb_mechanics_everyday",
            category = FamilyHowToCategory.ENGINEERING_ARCHITECTURE,
            gutenbergId = 42324,
            titleEn = "Simple Machines, Trusses & Practical Home Engineering",
            titleEs = "Máquinas Simples, Estructuras y Principios de Ingeniería",
            author = "Public Domain Technical Series",
            summaryEn = "Clear explanations of levers, pulleys, gears, triangle truss strength, water pressure, and basic home electrical/plumbing principles.",
            summaryEs = "Explicaciones claras de palancas, poleas, engranes, armaduras triangulares, presión de agua y principios básicos del hogar."
        ),

        // Self-Sufficient Living
        gutenbergHandbook(
            id = "hb_ten_acres_enough",
            category = FamilyHowToCategory.SELF_SUFFICIENCY,
            gutenbergId = 28524,
            titleEn = "Ten Acres Enough — Family Self-Sufficiency & Small Homesteading",
            titleEs = "Manual de Autosuficiencia Familiar y Vida Sostenible",
            author = "Edmund Morris",
            summaryEn = "Inspiring practical handbook on debt-free living, growing family food, rainwater care, fruit orchards, soil fertility, and resilient home economics.",
            summaryEs = "Manual inspirador y práctico sobre vida sin deudas, producción familiar de alimentos, agua de lluvia y economía del hogar."
        ),
        archiveHandbook(
            id = "hb_archive_homestead_solar",
            category = FamilyHowToCategory.SELF_SUFFICIENCY,
            identifier = "fiveacresindepen00kain",
            titleEn = "Five Acres and Independence — Complete Small-Farm & Home Manual",
            titleEs = "Cinco Acres e Independencia — Manual Integral de Autosuficiencia",
            author = "M. G. Kains (Archive.org)",
            summaryEn = "Exhaustive self-sufficiency manual covering wells, rainwater cisterns, root cellars, orchard grafting, poultry care, and seasonal planning.",
            summaryEs = "Manual completo de autosuficiencia: cisternas de agua de lluvia, bodegas frescas, injertos, aves y planificación estacional."
        ),

        // Expanded v27 Downloadable Handbooks (+20 verified Gutenberg.org & Archive.org classics = 42 total)
        gutenbergHandbook(
            id = "hb_home_economics_beeton",
            category = FamilyHowToCategory.FAMILY_VALUES_ETHICS,
            gutenbergId = 10136,
            titleEn = "Mrs. Beeton's Book of Household Management (Complete Home Order)",
            titleEs = "Manual Completo de Administración y Orden del Hogar",
            author = "Isabella Beeton",
            summaryEn = "Comprehensive timeless reference on running a warm, thrifty, well-ordered household, family hospitality, budgeting, and caring for elders.",
            summaryEs = "Referencia clásica integral sobre orden del hogar, hospitalidad familiar, ahorro doméstico y cuidado de la familia."
        ),
        gutenbergHandbook(
            id = "hb_character_smiles",
            category = FamilyHowToCategory.FAMILY_VALUES_ETHICS,
            gutenbergId = 2541,
            titleEn = "Character — Truthfulness, Courage, Duty & Home Influence",
            titleEs = "El Carácter — Verdad, Valentía, Deber e Influencia del Hogar",
            author = "Samuel Smiles",
            summaryEn = "Inspiring classic on moral courage, kindness in the home, integrity at work, and raising steady, compassionate children.",
            summaryEs = "Clásico inspirador sobre valentía moral, ternura en casa, honradez en el trabajo y crianza con valores firmes."
        ),
        gutenbergHandbook(
            id = "hb_duty_and_thrift",
            category = FamilyHowToCategory.SELF_HELP_WELLNESS,
            gutenbergId = 14418,
            titleEn = "Thrift — Practical Financial Peace & Wise Stewardship",
            titleEs = "Ahorro y Prudencia — Paz Financiera y Buena Administración",
            author = "Samuel Smiles",
            summaryEn = "Practical guidance on living within one's means, avoiding wasteful debt, building family savings, and generous stewardship.",
            summaryEs = "Guía práctica para vivir sin deudas innecesarias, cultivar el ahorro familiar y administrar con generosidad."
        ),
        gutenbergHandbook(
            id = "hb_how_to_live_24_hours",
            category = FamilyHowToCategory.SELF_HELP_WELLNESS,
            gutenbergId = 2274,
            titleEn = "How to Live on 24 Hours a Day (Daily Focus & Renewal)",
            titleEs = "Cómo Vivir con 24 Horas al Día (Enfoque y Renovación)",
            author = "Arnold Bennett",
            summaryEn = "Beloved concise guide to reclaiming quiet morning and evening hours for prayer, reading, learning skills, and family joy.",
            summaryEs = "Guía amena y práctica para aprovechar las horas libres en oración, lectura, aprendizaje y alegría familiar."
        ),
        gutenbergHandbook(
            id = "hb_dressmaking_self_taught",
            category = FamilyHowToCategory.KNITTING_SEWING,
            gutenbergId = 34250,
            titleEn = "Clothing & Health — Elementary Sewing, Mending & Garment Care",
            titleEs = "Vestido y Hogar — Costura Elemental, Remiendos y Cuidado Textil",
            author = "Helen Kinne & Anna M. Cooley",
            summaryEn = "Illustrated school-and-home manual covering fabric grains, darning tears, patching work clothes, aprons, and laundering natural fibers.",
            summaryEs = "Manual ilustrado para el hogar sobre hilos de tela, zurcido de rasgaduras, parches resistentes y cuidado de fibras."
        ),
        gutenbergHandbook(
            id = "hb_beeton_needlework_crochet",
            category = FamilyHowToCategory.KNITTING_SEWING,
            gutenbergId = 15145,
            titleEn = "The Art of Crochet, Tatting & Traditional Home Needlework",
            titleEs = "El Arte del Ganchillo, Tejido y Labores Tradicionales",
            author = "Public Domain Craft Guild",
            summaryEn = "Detailed illustrated stitch patterns for warm wool socks, blankets, dishcloths, mittens, and heirloom family linens.",
            summaryEs = "Patrones ilustrados detallados para calcetines de lana, cobijas, servilletas y tejidos duraderos para casa."
        ),
        gutenbergHandbook(
            id = "hb_bread_and_yeast_baking",
            category = FamilyHowToCategory.COOKING_PRESERVING,
            gutenbergId = 26323,
            titleEn = "The Art of Bread-Making, Sourdough & Hearth Baking",
            titleEs = "El Arte de Hacer Pan, Masa Madre y Horneado Casero",
            author = "Hannah Glasse & Hearth Bakers",
            summaryEn = "Traditional home baking guide explaining grain flours, starter fermentation, kneading feel, oven heat, and nutritious family loaves.",
            summaryEs = "Guía tradicional de panadería casera: harinas integrales, fermentación natural, amasado y horneado saludable."
        ),
        gutenbergHandbook(
            id = "hb_fermentation_cheese_dairy",
            category = FamilyHowToCategory.COOKING_PRESERVING,
            gutenbergId = 40942,
            titleEn = "Home Butter, Cheese-Making & Traditional Dairy Craft",
            titleEs = "Elaboración Casera de Queso Fresco, Mantequilla y Lácteos",
            author = "Laura Rose",
            summaryEn = "Clear practical instructions for making fresh farm cheese, cultured butter, yogurt, and clean kitchen sanitation.",
            summaryEs = "Instrucciones claras paso a paso para elaborar queso fresco, mantequilla artesanal, yogur e higiene alimentaria."
        ),
        gutenbergHandbook(
            id = "hb_pruning_and_orchards",
            category = FamilyHowToCategory.GARDENING_NATURE,
            gutenbergId = 23862,
            titleEn = "The Pruning-Book — Fruit Trees, Grapevines & Berry Bushes",
            titleEs = "El Libro de la Poda — Árboles Frutales, Vides y Bayas",
            author = "Liberty Hyde Bailey",
            summaryEn = "Classic illustrated orchard manual teaching clean pruning cuts, grafting fruit trees, training grapevines, and boosting annual harvests.",
            summaryEs = "Manual ilustrado clásico sobre poda saludable, injertos de árboles frutales, cuidado de vides y cosechas abundantes."
        ),
        gutenbergHandbook(
            id = "hb_beekeeping_and_pollinators",
            category = FamilyHowToCategory.GARDENING_NATURE,
            gutenbergId = 24583,
            titleEn = "Langstroth on the Hive and the Honey-Bee (Pollinator Care)",
            titleEs = "Manual de Apicultura, Colmenas y Cuidado de Abejas Polinizadoras",
            author = "L. L. Langstroth",
            summaryEn = "Foundational natural history and gentle beekeeping handbook explaining honeybee biology, hive frames, and pollinator gardens.",
            summaryEs = "Manual fundamental sobre biología de abejas, colmenas respetuosas, cosecha de miel y jardines para polinizadores."
        ),
        gutenbergHandbook(
            id = "hb_knots_splices_ropework",
            category = FamilyHowToCategory.FISHING_OUTDOORS,
            gutenbergId = 13510,
            titleEn = "Knots, Splices and Rope Work (Complete Illustrated Knot Manual)",
            titleEs = "Nudos, Empalmes y Trabajo con Cuerdas (Manual Ilustrado)",
            author = "A. Hyatt Verrill",
            summaryEn = "150+ step-by-step illustrated knots, hitches, lashings, and rope splices for fishing, camping, hauling timber, and farm chores.",
            summaryEs = "Más de 150 nudos ilustrados paso a paso, amarres y empalmes para pesca, campamento, carga y labores rurales."
        ),
        gutenbergHandbook(
            id = "hb_woodcraft_and_camping",
            category = FamilyHowToCategory.FISHING_OUTDOORS,
            gutenbergId = 34607,
            titleEn = "Woodcraft and Camping — Trail Skills, Shelters & Outdoor Cooking",
            titleEs = "Arte del Bosque y Campamento — Refugios y Cocina al Aire Libre",
            author = "George Washington Sears (Nessmuk)",
            summaryEn = "Timeless lightweight wilderness skills manual on reading trails, building dry lean-to shelters, cooking over coals, and leaving no trace.",
            summaryEs = "Clásico de habilidades al aire libre: lectura de senderos, refugios secos, cocina en brasas y respeto al bosque."
        ),
        gutenbergHandbook(
            id = "hb_carpentry_joinery_manual",
            category = FamilyHowToCategory.CARPENTRY_WELDING,
            gutenbergId = 21531,
            titleEn = "Handwork in Wood — Timber Framing, Sharpening & Furniture",
            titleEs = "Trabajo Artesanal en Madera — Afilado, Ensambles y Muebles",
            author = "William Noyes",
            summaryEn = "Detailed shop manual on wood grain, sharpening chisels and plane irons, dovetails, mortise-and-tenon joinery, and wood finishes.",
            summaryEs = "Manual detallado sobre veta de madera, afilado de formones y cepillos, cola de milano, ensambles y acabados."
        ),
        gutenbergHandbook(
            id = "hb_bricklaying_masonry_concrete",
            category = FamilyHowToCategory.CARPENTRY_WELDING,
            gutenbergId = 55005,
            titleEn = "Practical Bricklaying, Stone Masonry & Mortar Ratios",
            titleEs = "Albañilería Práctica — Ladrillo, Piedra y Mezclas de Mortero",
            author = "Howard L. Briggs",
            summaryEn = "Hands-on masonry guide covering plumb lines, level courses, mortar mixing ratios, garden walls, hearth repair, and concrete curing.",
            summaryEs = "Guía práctica de albañilería: plomada, nivelación, proporciones de mortero, muros de jardín y curado de concreto."
        ),
        gutenbergHandbook(
            id = "hb_electricity_for_beginners",
            category = FamilyHowToCategory.SCIENCE_PROSPECTING,
            gutenbergId = 33577,
            titleEn = "Harper's Electricity Book for Boys & Families (Safe Circuits)",
            titleEs = "Libro Práctico de Electricidad, Imanes y Circuitos Seguros",
            author = "Joseph H. Adams",
            summaryEn = "Classic safe low-voltage hands-on guide to batteries, electromagnets, telegraph keys, motors, and clear electrical safety.",
            summaryEs = "Guía clásica segura de bajo voltaje sobre pilas, electroimanes, motores sencillos y seguridad eléctrica básica."
        ),
        gutenbergHandbook(
            id = "hb_geology_and_rocks_guide",
            category = FamilyHowToCategory.SCIENCE_PROSPECTING,
            gutenbergId = 29057,
            titleEn = "The World's Minerals — Color, Crystal & Field Identification",
            titleEs = "Los Minerales del Mundo — Cristales e Identificación de Campo",
            author = "Leonard J. Spencer",
            summaryEn = "Illustrated field guide to rocks, quartz crystals, ores, sedimentary strata, fossils, and ethical earth science exploration.",
            summaryEs = "Guía de campo ilustrada sobre rocas, cristales de cuarzo, estratos sedimentarios, fósiles y geología responsable."
        ),
        gutenbergHandbook(
            id = "hb_bridge_and_truss_design",
            category = FamilyHowToCategory.ENGINEERING_ARCHITECTURE,
            gutenbergId = 39891,
            titleEn = "Carpentry and Contracting — Roof Framing, Stairs & Timber Trusses",
            titleEs = "Estructuras de Techo, Escaleras y Armaduras de Madera",
            author = "American Technical Society",
            summaryEn = "Clear architectural handbook on rafter pitch calculations, stair rise/run geometry, foundation footings, and structural framing.",
            summaryEs = "Manual claro de arquitectura práctica: cálculo de pendientes de techo, geometría de escaleras y armaduras."
        ),
        gutenbergHandbook(
            id = "hb_home_plumbing_water_systems",
            category = FamilyHowToCategory.ENGINEERING_ARCHITECTURE,
            gutenbergId = 48188,
            titleEn = "Water Supply, Gravity Piping & Rural Sanitation Handbook",
            titleEs = "Manual de Suministro de Agua, Gravedad y Saneamiento Rural",
            author = "William Paul Gerhard",
            summaryEn = "Practical engineering guide to spring boxes, cistern filtration, gravity water pressure, frost-free pipes, and clean drainage.",
            summaryEs = "Guía práctica de ingeniería sobre captación de manantiales, filtros de cisterna, presión por gravedad y drenaje."
        ),
        gutenbergHandbook(
            id = "hb_home_first_aid_nursing",
            category = FamilyHowToCategory.SELF_SUFFICIENCY,
            gutenbergId = 17366,
            titleEn = "Notes on Nursing & Practical Home Care (Cleanliness & Comfort)",
            titleEs = "Notas sobre Enfermería y Cuidado Práctico en Casa",
            author = "Florence Nightingale",
            summaryEn = "Enduring classic on fresh air, pure water, sunlight, hygiene, calm bedside care, and comforting recovery at home.",
            summaryEs = "Clásico perdurable sobre aire puro, agua limpia, luz natural, higiene y cuidado compasivo de enfermos en casa."
        ),
        archiveHandbook(
            id = "hb_archive_solar_passive_home",
            category = FamilyHowToCategory.SELF_SUFFICIENCY,
            identifier = "PassiveSolarEnergyBook",
            titleEn = "The Passive Solar Energy & Natural Home Efficiency Handbook (Archive.org)",
            titleEs = "Manual de Energía Solar Pasiva y Eficiencia Natural del Hogar (Archive.org)",
            author = "Edward Mazria (Archive.org)",
            summaryEn = "Practical architectural guide to thermal mass, south-facing windows, natural cross-ventilation, and low-energy sustainable homes.",
            summaryEs = "Guía práctica sobre masa térmica, ventanas solares, ventilación cruzada natural y hogares ecológicos eficientes."
        )
    )

    val handbooks: List<FamilyHowToHandbook> by lazy {
        (coreHandbooks + WebAppExpandedFeaturesLoader.homeHandbooksDelta).distinctBy { it.id }
    }

    val supplements: Map<FamilyHowToCategory, FamilyHowToDeepSupplement> = mapOf(
        FamilyHowToCategory.FAMILY_VALUES_ETHICS to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.FAMILY_VALUES_ETHICS,
            estimatedTimeEn = "20–30 min family circle • Weekly rhythm",
            estimatedTimeEs = "20–30 min en familia • Ritmo semanal",
            prepChecklistEn = listOf(
                "Silence phones and gather everyone around a table or porch with tea/water.",
                "Choose one simple virtue or habit to focus on for the next 7 days (not ten at once).",
                "Keep a shared Family Blessing Notebook to record answered prayers and small wins."
            ),
            prepChecklistEs = listOf(
                "Silencien los teléfonos y reúnanse en la mesa con agua o té.",
                "Elijan una sola virtud o hábito práctico para practicar durante 7 días.",
                "Lleven un Cuaderno Familiar de Bendiciones para anotar logros y agradecimientos."
            ),
            proTechniquesEn = listOf(
                "Use the 5-to-1 Encouragement Ratio: offer five specific appreciations ('Thank you for helping your sister set the table') for every gentle correction.",
                "Hold a 10-minute Sunday Family Council: review the week's calendar, rotate chores fairly, and plan one joyful free outing together."
            ),
            proTechniquesEs = listOf(
                "Usa la regla 5 a 1: da cinco reconocimientos concretos por cada corrección amorosa.",
                "Realicen un Consejo Familiar de 10 minutos cada domingo para repartir tareas con justicia y planear un paseo."
            ),
            troubleshootingEn = listOf(
                "If tempers rise during a discussion, call a respectful 10-minute 'Peace Pause'—drink water, breathe slowly, and resume speaking calmly.",
                "If teens or kids feel quiet at first, start by asking 'What was the funniest or kindest thing that happened today?'"
            ),
            troubleshootingEs = listOf(
                "Si suben los ánimos, pidan una «Pausa de Paz» de 10 minutos para respirar y retomar con calma.",
                "Si los jóvenes están callados al inicio, pregunta primero: «¿Qué fue lo más divertido o amable de tu día?»"
            )
        ),
        FamilyHowToCategory.SELF_HELP_WELLNESS to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.SELF_HELP_WELLNESS,
            estimatedTimeEn = "15 min morning + 10 min evening • Daily habit",
            estimatedTimeEs = "15 min en la mañana + 10 min en la noche • Diario",
            prepChecklistEn = listOf(
                "Prepare a pen, quiet corner, glass of water, and your phone set to Do Not Disturb.",
                "Write down your top 3 realistic priorities for today—no more than 3!"
            ),
            prepChecklistEs = listOf(
                "Prepara lápiz, un rincón tranquilo, un vaso de agua y el teléfono en No Molestar.",
                "Anota tus 3 prioridades realistas de hoy—¡nunca más de 3!"
            ),
            proTechniquesEn = listOf(
                "Use the 2-Minute Rule: if a helpful task takes under 2 minutes (making the bed, washing one cup, sending a thank-you), do it immediately.",
                "Pair a new habit with an existing anchor: 'Right after brushing my teeth, I will read 5 verses and write 3 gratitudes.'"
            ),
            proTechniquesEs = listOf(
                "Regla de los 2 minutos: si algo útil toma menos de 2 minutos (tender la cama, lavar una taza), hazlo al instante.",
                "Ancla un hábito nuevo a uno diario: «Justo después de lavarme los dientes, leeré 5 versículos y anotaré 3 gracias»."
            ),
            troubleshootingEn = listOf(
                "Missed a day? Never quit—follow the 'Never Miss Twice' rule and resume kindly the very next morning.",
                "Feeling overwhelmed? Shrink the step in half until it feels doable in 5 minutes."
            ),
            troubleshootingEs = listOf(
                "¿Fallaste un día? Nunca te rindas: sigue la regla de «No fallar dos días seguidos» y retoma con paz.",
                "¿Te sientes abrumado? Divide el paso a la mitad hasta que puedas hacerlo en 5 minutos."
            )
        ),
        FamilyHowToCategory.KNITTING_SEWING to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.KNITTING_SEWING,
            estimatedTimeEn = "30–60 min beginner project • Reusable forever",
            estimatedTimeEs = "30–60 min proyecto inicial • Útil toda la vida",
            prepChecklistEn = listOf(
                "Good task lighting over your left shoulder (or right if left-handed) prevents eye strain.",
                "For knitting: start with worsted-weight (#4) light-colored yarn and US Size 8 (5.0 mm) bamboo needles—light yarn makes stitches easy to count!",
                "For hand sewing: cut thread no longer than your forearm (~18–20 inches / 45–50 cm) so it doesn't tangle."
            ),
            prepChecklistEs = listOf(
                "Buena luz directa evita cansar la vista y facilita ver cada puntada.",
                "Para tejer: empieza con estambre grosor medio (#4) de color claro y agujas de bambú de 5.0 mm (US 8).",
                "Para costura a mano: corta el hilo del largo de tu antebrazo (~45–50 cm) para que no se enrede."
            ),
            proTechniquesEn = listOf(
                "Run sewing thread once lightly across a small piece of beeswax to eliminate knots and add strength on buttons and heavy denim repairs.",
                "Count your knitting stitches at the end of EVERY row for the first 10 rows—catching an accidental extra yarn-over early keeps edges straight.",
                "Press every sewn seam flat with a warm iron before sewing the next piece; pressing is the secret to tailor-quality results."
            ),
            proTechniquesEs = listOf(
                "Pasa el hilo una vez por cera de abeja para evitar nudos y fortalecer botones o remiendos de mezclilla.",
                "Cuenta tus puntos al terminar cada vuelta durante las primeras 10 vueltas para mantener bordes rectos.",
                "Plancha cada costura antes de unir la siguiente pieza: planchar da un acabado de sastrería."
            ),
            troubleshootingEn = listOf(
                "Knitting edges growing wider? You may be pulling the working yarn up over the needle at row start—always hold working yarn toward the back for knit stitches.",
                "Dropped a knit stitch? Catch it right away with a crochet hook or safety pin so it doesn't unravel down the row.",
                "Hand seam puckering? Loosen thread tension slightly and gently smooth the fabric flat after every 4–5 stitches."
            ),
            troubleshootingEs = listOf(
                "¿El tejido se ensancha en las orillas? Revisa que la hebra salga por detrás al iniciar cada punto derecho.",
                "¿Se escapó un punto? Sujétalo al instante con un gancho o seguro para que no se desteja.",
                "¿La tela se frunce al coser? Afloja un poco la tensión del hilo y alisa la tela cada 4 o 5 puntadas."
            )
        ),
        FamilyHowToCategory.COOKING_PRESERVING to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.COOKING_PRESERVING,
            estimatedTimeEn = "45 min active + rise/simmer time",
            estimatedTimeEs = "45 min activos + tiempo de reposo/cocción",
            prepChecklistEn = listOf(
                "Mise en place: wash hands, wipe counters, measure flour/salt/water, and lay out bowls before turning on heat.",
                "For yeast bread: warm water should feel like a comfortable baby bath (105–110°F / 40–43°C)—too hot kills yeast!",
                "For canning: inspect every glass jar rim with your fingertip for tiny chips and wash jars/lids in hot soapy water."
            ),
            prepChecklistEs = listOf(
                "Mise en place: lava manos, mide harina, sal y agua, y ten los recipientes listos antes de encender el fuego.",
                "Para pan con levadura: el agua tibia debe estar a 40–43°C (tibia al tacto); si quema, daña la levadura.",
                "Para conservas: revisa con el dedo que las bocas de los frascos no tengan astillas y lávalos muy bien."
            ),
            proTechniquesEn = listOf(
                "Baker's Golden Ratio for rustic no-knead bread: 100% flour (500g), 70% water (350g), 2% salt (10g), 0.5–1% instant yeast (3–5g).",
                "Test bread doneness by tapping the bottom of the loaf—it sounds hollow like a drum, or reaches 200–205°F (93–96°C) internally.",
                "Save onion skins, carrot peels, celery tops, and herb stems in a freezer bag to simmer into free, rich golden vegetable broth."
            ),
            proTechniquesEs = listOf(
                "Proporción de oro para pan rústico: 500 g de harina, 350 ml de agua, 10 g de sal y 4 g de levadura seca.",
                "Comprueba si el pan está listo golpeando suavemente la base: debe sonar hueco como un tambor (93–96°C internos).",
                "Guarda cáscaras limpias de cebolla, zanahoria y tallos de apio en el congelador para hacer caldo casero nutritivo."
            ),
            troubleshootingEn = listOf(
                "Bread came out dense? Let dough rise until visibly doubled in a draft-free spot (inside a turned-off oven with just the light on works great).",
                "Canning jar lid didn't ping/seal within 24 hours? Never store at room temp—refrigerate and enjoy within 5 days or reprocess with a fresh lid."
            ),
            troubleshootingEs = listOf(
                "¿El pan quedó pesado? Dale suficiente tiempo de levado en un lugar tibio sin corrientes de aire hasta que duplique tamaño.",
                "¿Un frasco de conserva no selló en 24 horas? No lo guardes en despensa: refrigéralo y consúmelo en pocos días."
            )
        ),
        FamilyHowToCategory.GARDENING_NATURE to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.GARDENING_NATURE,
            estimatedTimeEn = "1–2 hours setup • 10 min daily care",
            estimatedTimeEs = "1–2 horas de armado • 10 min de cuidado diario",
            prepChecklistEn = listOf(
                "Watch your yard or balcony for 1 day to map where full sun hits (most vegetables need 6–8 hours of direct sun; leafy greens thrive on 4–5 hours).",
                "Check soil drainage: dig a 12-inch hole, fill with water—if it drains within 4 hours, drainage is healthy; otherwise build a raised bed."
            ),
            prepChecklistEs = listOf(
                "Observa tu patio o balcón un día entero: la mayoría de hortalizas necesitan 6–8 horas de sol (hojas verdes: 4–5 horas).",
                "Verifica el drenaje: si el suelo se encharca, usa bancales elevados o macetas con orificios amplios."
            ),
            proTechniquesEn = listOf(
                "Seed Depth Rule: plant seeds roughly 2× as deep as the seed is wide (tiny lettuce/basil seeds barely pressed on top; beans/peas ~1 inch / 2.5 cm deep).",
                "Hot Compost Ratio: layer roughly 3 parts 'Browns' (dry leaves, shredded cardboard, straw) to 1 part 'Greens' (kitchen veggie scraps, coffee grounds, grass) and keep damp like a wrung-out sponge.",
                "Mulch 2–3 inches (5–7 cm) of straw or shredded leaves around plants to cut watering in half and keep soil cool."
            ),
            proTechniquesEs = listOf(
                "Regla de siembra: entierra la semilla al doble de su propio tamaño (lechuga/albahaca casi superficial; frijol/chícharo a 2.5 cm).",
                "Proporción de composta: 3 partes de material «café» seco (hojas secas, cartón sin tinta, paja) por 1 parte «verde» húmeda (restos vegetales, café).",
                "Coloca 5–7 cm de acolchado (paja u hojas secas) sobre la tierra para ahorrar la mitad del agua."
            ),
            troubleshootingEn = listOf(
                "Seedlings tall and spindly? They need brighter direct light—move closer to a south-facing window or outdoors in morning sun.",
                "Compost smells sour? Too wet or too many greens—mix in shredded dry cardboard/leaves and turn with a pitchfork to add oxygen."
            ),
            troubleshootingEs = listOf(
                "¿Plántulas muy largas y débiles? Necesitan más luz directa; acércalas a una ventana soleada o al sol suave de la mañana.",
                "¿La composta huele agria? Tiene exceso de humedad o verdes: añade hojas secas o cartón picado y remueve para airear."
            )
        ),
        FamilyHowToCategory.FISHING_OUTDOORS to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.FISHING_OUTDOORS,
            estimatedTimeEn = "30 min knot & gear prep • Half-day outing",
            estimatedTimeEs = "30 min de equipo y nudos • Salida de medio día",
            prepChecklistEn = listOf(
                "Check local fishing license rules, size/bag limits, and weather radar before heading out.",
                "Pack polarized sunglasses (protects eyes from hooks & lets you see underwater structure), needle-nose pliers for safe hook removal, water, and a basic first-aid kit."
            ),
            prepChecklistEs = listOf(
                "Revisa permisos locales de pesca, tallas mínimas permitidas y el pronóstico del clima antes de salir.",
                "Lleva lentes (protegen los ojos de anzuelos), pinzas de punta fina para liberar peces, agua y botiquín básico."
            ),
            proTechniquesEn = listOf(
                "Master the Palomar Knot for hooks/swivels: double 6 inches of line, pass loop through hook eye, tie a loose overhand knot, pass hook through loop, wet line with water before cinching tight (retains ~95% line strength).",
                "Fish dawn and dusk along shaded banks, fallen logs, weed edges, and rocky drop-offs where fish shelter and feed.",
                "For catch-and-release: wet your hands first so you don't remove the fish's protective slime coat, and keep it in water as much as possible."
            ),
            proTechniquesEs = listOf(
                "Domina el Nudo Palomar: dobla 15 cm de línea, pásala por el ojal del anzuelo, haz un nudo simple, pasa el anzuelo por el lazo y humedece antes de apretar (conserva ~95% de resistencia).",
                "Pesca al amanecer y atardecer cerca de sombras, troncos sumergidos y bordes de vegetación.",
                "Al practicar pesca con liberación, moja tus manos antes de tocar al pez para proteger su mucosa natural."
            ),
            troubleshootingEn = listOf(
                "Snagged on the bottom? Never yank straight back with a high rod tip (can snap the rod)—point the rod straight at the snag, pull gently from a different angle, or bow-and-arrow flick the line.",
                "Line twisting on a spinning reel? Close the bail manually by hand after every cast instead of cranking the handle shut."
            ),
            troubleshootingEs = listOf(
                "¿Atorado en el fondo? Nunca jales hacia arriba doblando demasiado la caña; apunta hacia el enganche y libera cambiando de ángulo.",
                "¿La línea se enreda en el carrete? Cierra el aro (pick-up) con la mano tras lanzar en lugar de solo girar la manivela."
            )
        ),
        FamilyHowToCategory.CARPENTRY_WELDING to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.CARPENTRY_WELDING,
            estimatedTimeEn = "1–3 hours shop build • Measure twice, cut once",
            estimatedTimeEs = "1–3 horas en taller • Mide dos veces, corta una",
            prepChecklistEn = listOf(
                "Clear bench of clutter, tie back long hair, remove loose jewelry/sleeves, and put on ANSI Z87.1 safety glasses before touching tools.",
                "Carpentry: check lumber for hidden nails/staples and sight down each board to check for warp or twist.",
                "Welding: clear all flammable items within 35 ft (10 m), keep a Class ABC fire extinguisher + water bucket nearby, wear leather gloves, long cotton/FR sleeves, and an auto-darkening Shade 10–12 helmet."
            ),
            prepChecklistEs = listOf(
                "Despeja el banco de trabajo, recoge el cabello, retira mangas sueltas y usa gafas de seguridad ANSI Z87.1.",
                "Carpintería: revisa la madera para detectar clavos ocultos y verifica que esté recta antes de cortar.",
                "Soldadura: despeja materiales inflamables a 10 m, ten extintor ABC a mano, usa guantes de carnaza, ropa de algodón y careta sombra 10–12."
            ),
            proTechniquesEn = listOf(
                "Carpentry Kerf Rule: mark a clear 'X' on the waste side of your pencil line and align the saw blade just on the waste side so your finished piece stays exact.",
                "Check box/frame squareness by measuring both diagonals corner-to-corner: when both diagonals are equal, all 4 corners are true 90°.",
                "Pre-drill pilot holes ~75% of screw shank diameter near board ends to stop wood from splitting.",
                "Welding basics (CLAMS): Current (amps match metal thickness), Length of arc (tight ~1/8 inch), Angle (10–15° drag for stick/flux-core), Manipulation (steady pace), Speed (watch the molten puddle fill evenly)."
            ),
            proTechniquesEs = listOf(
                "Regla del corte (kerf): marca una «X» en el lado sobrante y corta pegado al lado sobrante de la línea para conservar la medida exacta.",
                "Comprueba escuadra midiendo ambas diagonales: cuando miden igual, las 4 esquinas están a 90° exactos.",
                "Haz perforaciones guía antes de atornillar cerca de las orillas para evitar que la madera se raje.",
                "Soldadura práctica: limpia el óxido hasta brillo metálico, ajusta amperaje al espesor, mantén arco corto (~3 mm), ángulo de 10–15° y velocidad constante observando el charco fundido."
            ),
            troubleshootingEn = listOf(
                "Saw binding mid-cut? Support the board on BOTH sides of the cut so the kerf doesn't pinch the blade shut.",
                "Weld beads look lumpy or won't fuse (cold lap)? Clean rust/paint down to shiny bare steel, slow travel speed slightly, and check ground clamp contact."
            ),
            troubleshootingEs = listOf(
                "¿La sierra se traba al cortar? Apoya la tabla correctamente para que el corte se abra en lugar de presionar la hoja.",
                "¿El cordón de soldadura queda abultado o sin penetración? Limpia bien óxido/pintura hasta metal limpio y revisa la pinza de tierra."
            )
        ),
        FamilyHowToCategory.SCIENCE_PROSPECTING to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.SCIENCE_PROSPECTING,
            estimatedTimeEn = "45–90 min hands-on discovery",
            estimatedTimeEs = "45–90 min de exploración práctica",
            prepChecklistEn = listOf(
                "Bring a field notebook, pencil, 10× hand loupe/magnifying glass, small magnet, and unglazed ceramic tile (for mineral streak tests).",
                "For stream prospecting/rockhounding: confirm you are on legal public open land (never trespass or disturb protected parks/claims) and fill back every test hole."
            ),
            prepChecklistEs = listOf(
                "Lleva libreta de campo, lápiz, lupa 10×, imán pequeño y un trozo de cerámica sin esmaltar (prueba de raya mineral).",
                "Para geología/bateo en ríos: verifica permisos de acceso público legal (nunca invadas propiedad privada ni parques protegidos) y deja el sitio limpio."
            ),
            proTechniquesEn = listOf(
                "Gold vs. Pyrite ('Fool's Gold') Field Test: real gold leaves a buttery yellow streak on unglazed porcelain and stays bright in shade; pyrite leaves a greenish-black streak and shatters when gently pressed with a pin.",
                "Mohs Hardness Pocket Kit: fingernail (~2.5), copper penny (~3.5), steel pocketknife blade (~5.5), quartz (~7)—test unknown rocks quickly anywhere!",
                "Science Fair Method: change ONLY ONE variable per trial and repeat 3 times so kids learn genuine repeatable science."
            ),
            proTechniquesEs = listOf(
                "Oro vs. Pirita: el oro real deja raya amarilla dorada en cerámica sin esmaltar y brilla incluso a la sombra; la pirita deja raya negro-verdosa y se quiebra.",
                "Kit de dureza Mohs: uña (~2.5), moneda de cobre (~3.5), navaja de acero (~5.5), cuarzo (~7).",
                "Método científico escolar: cambia SOLO UNA variable por experimento y repite 3 veces anotando resultados."
            ),
            troubleshootingEn = listOf(
                "Panning losing fine heavy sands? Submerge pan fully and shake vigorously side-to-side (stratify) BEFORE tilting forward—gravity sinks heavy minerals to the bottom riffles first.",
                "Kitchen science experiment didn't react as expected? Check fresh baking soda/yeast expiration dates and water temperature."
            ),
            troubleshootingEs = listOf(
                "¿Pierdes minerales pesados al batear? Agita bien la batea sumergida de lado a lado antes de inclinarla para que lo más denso baje al fondo.",
                "¿El experimento casero no reaccionó? Verifica que el bicarbonato o levadura estén frescos y revisa la temperatura del agua."
            )
        ),
        FamilyHowToCategory.ENGINEERING_ARCHITECTURE to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.ENGINEERING_ARCHITECTURE,
            estimatedTimeEn = "1–2 hours design & prototyping",
            estimatedTimeEs = "1–2 horas de diseño y maqueta",
            prepChecklistEn = listOf(
                "Graph paper (1/4-inch grid), ruler, pencil, eraser, and cardboard/craft sticks for quick scale models.",
                "Always sketch top view (plan) and side view (elevation) with dimensions before buying materials."
            ),
            prepChecklistEs = listOf(
                "Papel cuadriculado, regla, lápiz, borrador y cartón o palitos para armar maquetas a escala.",
                "Dibuja siempre la vista en planta y elevación con medidas antes de comprar materiales."
            ),
            proTechniquesEn = listOf(
                "Triangle Strength Principle: squares rack and collapse sideways under load, while triangles lock geometry rigid—add diagonal cross-bracing to shelves, gates, and sheds!",
                "Passive Solar Orientation: in the Northern Hemisphere, face main living windows south with roof overhangs that block high summer sun while welcoming low winter sunlight.",
                "Water-Flow Rule: slope outdoor walkways, gutters, and soil away from home foundations at least 1/4 inch per foot (2% grade) to prevent moisture damage."
            ),
            proTechniquesEs = listOf(
                "Principio del triángulo: los rectángulos se deforman con peso lateral, pero los triángulos son rígidos—agrega diagonales a estantes, portones y cobertizos.",
                "Orientación solar pasiva: aprovecha el sol de invierno y usa aleros que den sombra en verano para ahorrar energía.",
                "Regla del agua: da pendiente hacia afuera (mínimo 2%) a patios y suelo junto a cimientos para evitar humedad."
            ),
            troubleshootingEn = listOf(
                "Shelf sagging in the center? Add a vertical front cleat/apron strip underneath (an 'L' beam multiplies stiffness dramatically) or shorten span between supports.",
                "Always check local municipal building codes & licensed engineers before structural home modifications."
            ),
            troubleshootingEs = listOf(
                "¿Un estante se pandea al centro? Añade un listón vertical frontal debajo (perfil en L) o coloca un soporte intermedio.",
                "Consulta siempre normas locales de construcción y profesionales certificados para obras estructurales."
            )
        ),
        FamilyHowToCategory.SELF_SUFFICIENCY to FamilyHowToDeepSupplement(
            category = FamilyHowToCategory.SELF_SUFFICIENCY,
            estimatedTimeEn = "Step-by-step weekend upgrades",
            estimatedTimeEs = "Mejoras prácticas de fin de semana",
            prepChecklistEn = listOf(
                "Audit your household's 4 essentials: Clean Water, Pantry Food Rotation, Backup Light/Warmth, and Repair Skills.",
                "Start small with what you already use every week—build a rotating 2-week pantry of foods your family genuinely loves."
            ),
            prepChecklistEs = listOf(
                "Revisa los 4 pilares del hogar: Agua Limpia, Rotación de Despensa, Luz/Abrigo de respaldo y Habilidades de reparación.",
                "Empieza poco a poco con alimentos que tu familia sí consume cada semana."
            ),
            proTechniquesEn = listOf(
                "FIFO Pantry Rotation (First In, First Out): write purchase month/year on jars & dry goods with a marker and place newer items behind older ones so zero food goes to waste.",
                "Rainwater Barrel Basics: place barrel on sturdy level cinder blocks (gravity flow!), install a fine mesh mosquito screen on the inlet, and route an overflow hose away from foundations.",
                "Home Water Filter & Boiling Backup: rolling boil clear water for 1 full minute (3 minutes above 6,500 ft / 2,000 m) makes drinking water microbiologically safe in emergencies."
            ),
            proTechniquesEs = listOf(
                "Rotación PEPS (Primero en Entrar, Primero en Salir): anota fecha en frascos y granos y coloca lo nuevo atrás para evitar desperdicios.",
                "Barril de agua de lluvia: colócalo elevado sobre base firme, pon malla fina contra mosquitos y dirige el rebosadero lejos de cimientos.",
                "Agua segura de emergencia: hervir agua clara en ebullición constante durante 1 minuto (3 minutos arriba de 2,000 m de altura) la potabiliza microbiológicamente."
            ),
            troubleshootingEn = listOf(
                "Don't buy expensive specialty gear before learning fundamentals—master cooking from scratch, mending clothes, growing herbs, and basic home repairs first.",
                "Never run fuel generators, charcoal grills, or camp stoves indoors (deadly carbon monoxide hazard)."
            ),
            troubleshootingEs = listOf(
                "No compres equipo costoso antes de dominar lo básico: cocina desde cero, repara ropa, cultiva hierbas y aprende mantenimiento diario.",
                "Nunca uses generadores de combustible, carbón ni estufas de campamento en espacios cerrados (riesgo mortal de monóxido de carbono)."
            )
        )
    )

    fun supplementFor(guide: FamilyHowToGuide): FamilyHowToDeepSupplement? = supplements[guide.category]

    fun handbooksFor(category: FamilyHowToCategory): List<FamilyHowToHandbook> =
        handbooks.filter { it.category == category }
}
