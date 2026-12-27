package com.example.data.offline

import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.GardenCastGroup
import com.example.data.model.GardenCompanion
import com.example.data.model.InteractiveKidsStory
import com.example.data.model.KidsBibleLesson
import com.example.data.model.KidsMemoryCardPair
import com.example.data.model.QuizQuestion
import com.example.data.model.SaintVoiceCatalog
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene
import com.example.media.VoiceProfile

object OfflineKidsGardenData {

    val juanDiegoVoice: VoiceProfile = VoiceProfile.Saint(
        signature = SaintVoiceCatalog.forSaint("saint_juan_diego"),
        saintName = "Saint Juan Diego"
    )

    val gardenCompanions: List<GardenCompanion> = listOf(
        // Garden Liaison
        GardenCompanion(
            id = "comp_juan_diego",
            group = GardenCastGroup.LIAISON,
            nameEn = "Saint Juan Diego",
            nameEs = "San Juan Diego",
            roleEn = "Kids Garden Liaison & Rose Keeper",
            roleEs = "Guía del Jardín y Guardián de las Rosas",
            greetingEn = "Welcome, little friend! I am Saint Juan Diego. Look at the blooming roses in our garden—Holy Mother Mary and Jesus love you and every single child on Earth! Let's hear a story, meet the angels, or play a kindness game together.",
            greetingEs = "¡Bienvenido, pequeño amigo! Soy San Juan Diego. Mira las rosas floreciendo en nuestro jardín: ¡la Virgen María y Jesús te quieren muchísimo a ti y a todos los niños del mundo! Vamos a leer historias, saludar a los ángeles o jugar juntos.",
            lessonBioEn = "Saint Juan Diego was a gentle, humble indigenous man in Mexico who cared for his sick uncle and gathered winter roses in his tilma for Our Lady of Guadalupe.",
            lessonBioEs = "San Juan Diego fue un hombre indígena humilde y bondadoso en México que cuidó a su tío enfermo y recogió rosas de invierno en su tilma para la Virgen de Guadalupe.",
            voiceProfile = juanDiegoVoice
        ),

        // Angels — Seraphim, Cherubim, Archangels & Guardian Angel
        GardenCompanion(
            id = "comp_seraphim",
            group = GardenCastGroup.ANGEL,
            nameEn = "Aria the Seraph",
            nameEs = "Aria, Serafín de Luz",
            roleEn = "Seraphim Choir • Six Wings of Love",
            roleEs = "Coro de Serafines • Seis Alas de Amor",
            greetingEn = "Holy, holy, holy! Hello dear friend! I am Aria from the Seraphim choir. Our six golden wings shimmer with joyful love for God and for every smiling heart in Saint Juan Diego's garden!",
            greetingEs = "¡Santo, santo, santo! ¡Hola querido amigo! Soy Aria del coro de los Serafines. Nuestras seis alas doradas brillan con el amor alegre de Dios hacia cada niño de la Tierra.",
            lessonBioEn = "In Isaiah 6, Seraphim are luminous six-winged angels whose name means 'bright with love,' singing joyful songs of wonder around God's light.",
            lessonBioEs = "En Isaías 6, los Serafines son ángeles luminosos de seis alas cuyo nombre significa 'ardientes de amor', cantando alegría ante la luz de Dios.",
            voiceProfile = VoiceProfile.Character(
                speakerLabelEn = "Aria the Seraph",
                speakerLabelEs = "Aria (Serafín)",
                voiceTagEn = "Radiant Warm Female Soprano",
                voiceTagEs = "Soprano Femenina Luminosa",
                pitch = 1.07f,
                rate = 0.96f,
                preferFemale = true
            )
        ),
        GardenCompanion(
            id = "comp_cherubim",
            group = GardenCastGroup.ANGEL,
            nameEn = "Lumi the Cherub",
            nameEs = "Lumi, Querubín Sabio",
            roleEn = "Cherubim Choir • Keeper of Wisdom & Peace",
            roleEs = "Coro de Querubines • Guardián de Sabiduría",
            greetingEn = "Flutter, flutter—peace to you! I'm Lumi the Cherub! Cherubim love curious questions, Bible puzzles, and guarding peaceful gardens. Want to solve a fun Bible quiz with me?",
            greetingEs = "¡Paz y alegría para ti! ¡Soy Lumi el Querubín! A los Querubines nos encantan las preguntas curiosas, los juegos bíblicos y cuidar jardines en paz. ¿Jugamos un reto juntos?",
            lessonBioEn = "Cherubim are bright heavenly guardians of wisdom and sacred harmony mentioned throughout Genesis, Exodus, and the Psalms.",
            lessonBioEs = "Los Querubines son guardianes celestiales de la sabiduría y la armonía sagrada mencionados en el Génesis y los Salmos.",
            voiceProfile = VoiceProfile.Character(
                speakerLabelEn = "Lumi the Cherub",
                speakerLabelEs = "Lumi (Querubín)",
                voiceTagEn = "Playful Bright Cherub",
                voiceTagEs = "Querubín Alegre y Dulce",
                pitch = 1.11f,
                rate = 0.99f,
                preferFemale = true
            )
        ),
        GardenCompanion(
            id = "comp_gabriel",
            group = GardenCastGroup.ANGEL,
            nameEn = "Archangel Gabriel",
            nameEs = "Arcángel Gabriel",
            roleEn = "Messenger of Good News",
            roleEs = "Mensajero de Buenas Noticias",
            greetingEn = "Rejoice and do not be afraid! I am Archangel Gabriel. Long ago I brought joyful news to Mary in Nazareth, and today I cheer you on to share kind, encouraging words with everyone you meet!",
            greetingEs = "¡Alégrate y no tengas miedo! Soy el Arcángel Gabriel. Hace mucho tiempo llevé buenas noticias a María en Nazaret, y hoy te animo a compartir palabras amables con todos.",
            lessonBioEn = "Archangel Gabriel is God's special messenger who announced joyful news to Zechariah and Holy Mother Mary.",
            lessonBioEs = "El Arcángel Gabriel es el mensajero especial de Dios que llevó alegres noticias a Zacarías y a la Virgen María.",
            voiceProfile = VoiceProfile.Character(
                speakerLabelEn = "Archangel Gabriel",
                speakerLabelEs = "Arcángel Gabriel",
                voiceTagEn = "Clear Joyful Male Messenger",
                voiceTagEs = "Mensajero Masculino Claro",
                pitch = 0.97f,
                rate = 0.96f,
                preferFemale = false
            )
        ),
        GardenCompanion(
            id = "comp_raphael",
            group = GardenCastGroup.ANGEL,
            nameEn = "Archangel Raphael",
            nameEs = "Arcángel Rafael",
            roleEn = "Angel of Healing & Safe Journeys",
            roleEs = "Ángel de la Sanación y los Viajes",
            greetingEn = "Peace along your journey! I am Archangel Raphael—my name means 'God heals.' Whenever you comfort a sad friend, help an animal, or take care of Earth, you are doing healing work too!",
            greetingEs = "¡Paz en tu camino! Soy el Arcángel Rafael, que significa 'Dios sana'. ¡Cuando consuelas a un amigo o cuidas un animalito, también ayudas a sanar el mundo!",
            lessonBioEn = "In the Book of Tobit, Archangel Raphael walks kindly in disguise beside a young traveler to bring healing and family reunion.",
            lessonBioEs = "En el Libro de Tobías, el Arcángel Rafael camina como amigo fiel junto a un joven viajero llevando sanación y alegría familiar.",
            voiceProfile = VoiceProfile.Character(
                speakerLabelEn = "Archangel Raphael",
                speakerLabelEs = "Arcángel Rafael",
                voiceTagEn = "Warm Gentle Male Healer",
                voiceTagEs = "Sanador Masculino Cálido",
                pitch = 0.91f,
                rate = 0.94f,
                preferFemale = false
            )
        ),
        GardenCompanion(
            id = "comp_guardian",
            group = GardenCastGroup.ANGEL,
            nameEn = "Paz, Guardian Angel",
            nameEs = "Paz, Ángel de la Guarda",
            roleEn = "Quiet Friend Always Beside You",
            roleEs = "Amigo Fiel Siempre a Tu Lado",
            greetingEn = "Hello little star! Every child in the whole world has a loving Guardian Angel watching over them day and night. Whenever you feel shy or worried, take a deep breath—you are never alone!",
            greetingEs = "¡Hola estrellita! Cada niño del mundo entero tiene un Ángel de la Guarda cuidándolo de día y de noche. ¡Cuando sientas nervios o miedo, respira profundo: nunca estás solo!",
            lessonBioEn = "Jesus said in Matthew 18:10 that children's angels always behold the face of God in heaven.",
            lessonBioEs = "Jesús dijo en Mateo 18:10 que los ángeles de los niños contemplan siempre el rostro de Dios en el cielo.",
            voiceProfile = VoiceProfile.Character(
                speakerLabelEn = "Guardian Angel Paz",
                speakerLabelEs = "Ángel de la Guarda Paz",
                voiceTagEn = "Warm Gentle Female Friend",
                voiceTagEs = "Voz Femenina Serena y Dulce",
                pitch = 1.03f,
                rate = 0.93f,
                preferFemale = true
            )
        ),

        // Diverse Kid Friends interacting inside Saint Juan Diego's Garden
        GardenCompanion(
            id = "comp_maya",
            group = GardenCastGroup.KID_FRIEND,
            nameEn = "Maya (Age 8)",
            nameEs = "Maya (8 años)",
            roleEn = "Garden Butterfly & Nature Explorer",
            roleEs = "Exploradora de Mariposas y Naturaleza",
            greetingEn = "Hi! I'm Maya! Saint Juan Diego showed me how hummingbirds drink nectar from the roses. Let's read Noah's Ark or play the Virtue Match game together—I bet we can earn all the stars!",
            greetingEs = "¡Hola! ¡Soy Maya! San Juan Diego me enseñó cómo los colibríes toman néctar de las rosas. ¡Leamos el Arca de Noé o juguemos memoria de virtudes juntos!",
            lessonBioEn = "Maya loves painting rainbows, feeding songbirds, and welcoming new classmates from every country.",
            lessonBioEs = "A Maya le encanta pintar arcoíris, cuidar pajaritos y dar la bienvenida a niños nuevos de todos los países.",
            voiceProfile = VoiceProfile.Character(
                speakerLabelEn = "Maya",
                speakerLabelEs = "Maya",
                voiceTagEn = "Little Girl Voice (Age 8)",
                voiceTagEs = "Voz de Niña Pequeña (8 años)",
                pitch = 1.50f,
                rate = 1.06f,
                preferFemale = true,
                isChildVoice = true,
                isChildBoyVoice = false,
                spanishAccentRegion = com.example.data.model.SpanishAccentRegion.MEXICAN
            )
        ),
        GardenCompanion(
            id = "comp_mateo",
            group = GardenCastGroup.KID_FRIEND,
            nameEn = "Mateo (Age 9)",
            nameEs = "Mateo (9 años)",
            roleEn = "Bible Story & Quiz Captain",
            roleEs = "Capitán de Historias y Retos Bíblicos",
            greetingEn = "¡Hola amigo! I'm Mateo! I speak English and Spanish with my abuelita. Saint Juan Diego tells the coolest stories about roses, angels, and Jesus—wanna team up for the Bible Adventure Quiz?",
            greetingEs = "¡Hola amigo! ¡Soy Mateo! Hablo español e inglés con mi abuelita. San Juan Diego cuenta las mejores historias sobre rosas, ángeles y Jesús—¿hacemos equipo en el Reto Bíblico?",
            lessonBioEn = "Mateo loves helping his family cook, asking big curious questions, and sharing snacks at recess.",
            lessonBioEs = "A Mateo le encanta ayudar a cocinar en familia, hacer preguntas curiosas y compartir su merienda en el recreo.",
            voiceProfile = VoiceProfile.Character(
                speakerLabelEn = "Mateo",
                speakerLabelEs = "Mateo",
                voiceTagEn = "Little Boy Voice (Age 9)",
                voiceTagEs = "Voz de Niño Pequeño (9 años)",
                pitch = 1.38f,
                rate = 1.05f,
                preferFemale = true,
                isChildVoice = true,
                isChildBoyVoice = true,
                spanishAccentRegion = com.example.data.model.SpanishAccentRegion.MEXICAN
            )
        ),
        GardenCompanion(
            id = "comp_amara",
            group = GardenCastGroup.KID_FRIEND,
            nameEn = "Amara (Age 7)",
            nameEs = "Amara (7 años)",
            roleEn = "Peace Song & Kindness Helper",
            roleEs = "Cantora de Paz y Amabilidad",
            greetingEn = "Hi friend! I'm Amara! Aria the Seraph taught me a thank-you song for the sun, rain, and animals. Being kind to friends of every culture and belief makes the whole garden shine!",
            greetingEs = "¡Hola amigo! ¡Soy Amara! Aria la Serafín me enseñó una canción de gracias por el sol, la lluvia y los animales. ¡Tratar con amor a todos hace brillar nuestro jardín!",
            lessonBioEn = "Amara loves singing, hugging her little brother, and making thank-you cards for neighbors.",
            lessonBioEs = "A Amara le encanta cantar, abrazar a su hermanito y hacer tarjetas de agradecimiento para los vecinos.",
            voiceProfile = VoiceProfile.Character(
                speakerLabelEn = "Amara",
                speakerLabelEs = "Amara",
                voiceTagEn = "Little Girl Voice (Age 7)",
                voiceTagEs = "Voz de Niña Pequeña (7 años)",
                pitch = 1.56f,
                rate = 1.07f,
                preferFemale = true,
                isChildVoice = true,
                isChildBoyVoice = false,
                spanishAccentRegion = com.example.data.model.SpanishAccentRegion.US_LATAM
            )
        )
    )

    fun storyArtworkFor(storyId: String): Int = when (storyId) {
        "kids_noah_rainbow" -> R.drawable.img_kids_ark_wonder_1798037955431
        "kids_juan_diego_roses" -> R.drawable.img_juan_diego_garden_1798037980907
        "kids_creation_garden" -> R.drawable.img_story_creation_garden_1798067957974
        "kids_jonah_whale" -> R.drawable.img_story_jonah_whale_1798067977668
        "kids_moses_red_sea" -> R.drawable.img_story_red_sea_parting_1798067980189
        "kids_loaves_fishes", "kids_loaves_fish" -> R.drawable.img_story_loaves_fishes_1798067979215
        "kids_zacchaeus_tree" -> R.drawable.img_story_sycamore_tree_1798068007621
        "kids_david_harp" -> R.drawable.img_story_david_harp_1798067957855
        "kids_daniel_lions" -> R.drawable.img_story_daniel_lions_1798068002475
        "kids_baby_jesus_angels" -> R.drawable.img_story_nativity_bethlehem_1798067957102
        "kids_lost_sheep" -> R.drawable.img_classical_good_shepherd_1798037955611
        "kids_good_samaritan", "kids_good_neighbor" -> R.drawable.img_story_good_samaritan
        "kids_young_mary" -> R.drawable.img_classical_annunciation_1798037954451
        "kids_joseph_coat" -> R.drawable.img_kids_stories_banner_1798035484369
        "kids_queen_esther" -> R.drawable.img_classical_saints_communion_1798052165971
        "kids_ruth_naomi" -> R.drawable.img_earth_garden_1798035484558
        "kids_samuel_listening" -> R.drawable.img_story_pentecost_dove_1798068006120
        "kids_francis_wolf", "kids_francis_birds" -> R.drawable.img_saint_francis_assisi
        "kids_st_nicholas_gold" -> R.drawable.img_sacred_hearth_1798035481162
        "kids_st_martin_cloak" -> R.drawable.img_saint_blessed_witnesses
        "kids_st_rose_lima", "kids_st_therese_roses" -> R.drawable.img_saint_therese_roses
        "kids_st_patrick_shamrock" -> R.drawable.img_story_creation_garden_1798067957974
        "kids_st_bernadette_lourdes" -> R.drawable.img_classical_lourdes_grotto_1798052167724
        "kids_st_kateri_forest" -> R.drawable.img_saint_blessed_witnesses
        "kids_prodigal_son_full" -> R.drawable.img_story_prodigal_son_embrace
        "kids_pentecost_fire_full" -> R.drawable.img_story_pentecost_upper_room
        "kids_elijah_carmel_full" -> R.drawable.img_classical_calming_storm_1798037956329
        "kids_road_to_emmaus_full" -> R.drawable.img_classical_good_shepherd_1798037955611
        "kids_esther_courage_full" -> R.drawable.img_classical_saints_communion_1798052165971
        "kids_ruth_loyalty_full" -> R.drawable.img_earth_garden_1798035484558
        "kids_joseph_forgives_full" -> R.drawable.img_kids_stories_banner_1798035484369
        "kids_joan_of_arc_full" -> R.drawable.img_saint_michael_archangel
        "kids_kolbe_love_full" -> R.drawable.img_saint_blessed_witnesses
        "kids_bakhita_freedom_full" -> R.drawable.img_saint_therese_roses
        "kids_st_michael_angels", "kids_archangels_light" -> R.drawable.img_saint_michael_archangel
        else -> when {
            storyId.contains("prodigal") -> R.drawable.img_story_prodigal_son_embrace
            storyId.contains("pentecost") -> R.drawable.img_story_pentecost_upper_room
            storyId.contains("francis") || storyId.contains("earth") || storyId.contains("animal") || storyId.contains("garden") -> R.drawable.img_saint_francis_assisi
            storyId.contains("therese") || storyId.contains("rose") || storyId.contains("compassion") -> R.drawable.img_saint_therese_roses
            storyId.contains("michael") || storyId.contains("angel") -> R.drawable.img_saint_michael_archangel
            storyId.contains("samaritan") || storyId.contains("neighbor") || storyId.contains("love") -> R.drawable.img_story_good_samaritan
            storyId.contains("saint") || storyId.contains("blessed") -> R.drawable.img_saint_blessed_witnesses
            else -> R.drawable.img_kids_angels_chorus_1798052168993
        }
    }

    /**
     * Optional real public-domain saint & biblical artwork URLs (Wikimedia Commons) paired
     * with bundled offline drawables so stories show authentic classic art online and seamlessly
     * display bundled artwork offline.
     */
    fun storyArtworkUrlFor(storyId: String): String? = when (storyId) {
        "kids_francis_wolf", "kids_francis_birds" ->
            "https://upload.wikimedia.org/wikipedia/commons/thumb/3/34/Giotto_-_Legend_of_St_Francis_-_-15-_-_Sermon_to_the_Birds.jpg/800px-Giotto_-_Legend_of_St_Francis_-_-15-_-_Sermon_to_the_Birds.jpg"
        "kids_st_therese_roses" ->
            "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e4/Th%C3%A9r%C3%A8se_de_Lisieux_%281895%29.jpg/640px-Th%C3%A9r%C3%A8se_de_Lisieux_%281895%29.jpg"
        "kids_st_bernadette_lourdes" ->
            "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9e/Bernadette_Soubirous_c1863.jpg/640px-Bernadette_Soubirous_c1863.jpg"
        "kids_st_martin_cloak" ->
            "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7c/El_Greco_-_St_Martin_and_the_Beggar_-_WGA10539.jpg/640px-El_Greco_-_St_Martin_and_the_Beggar_-_WGA10539.jpg"
        "kids_st_nicholas_gold" ->
            "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c8/Gentile_da_Fabriano_-_St_Nicholas_Gives_Gold_to_the_Three_Poor_Maidens_-_WGA08571.jpg/800px-Gentile_da_Fabriano_-_St_Nicholas_Gives_Gold_to_the_Three_Poor_Maidens_-_WGA08571.jpg"
        "kids_juan_diego_roses" ->
            "https://upload.wikimedia.org/wikipedia/commons/thumb/4/45/Virgen_de_guadalupe1.jpg/640px-Virgen_de_guadalupe1.jpg"
        else -> null
    }

    private val extraGardenStoriesEn: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_juan_diego_roses",
            title = "Saint Juan Diego & the Winter Roses",
            subtitle = "A sparkling miracle of roses, songbirds & Mother Mary's hug",
            ageTag = "Ages 4–10",
            virtueFocus = "Humility & Love",
            scriptureOrSaintRef = "Tepeyac Hill • 1531",
            scenes = listOf(
                StoryScene(
                    heading = "Singing Birds in December",
                    narration = "Saint Juan Diego says: 'Come walk with me up Tepeyac Hill! One chilly winter morning, Maya, Mateo, and I heard sweet music—like Cherubim and hummingbirds singing together—and saw a radiant Lady shining like the sunrise.'",
                    speakerNote = "Lumi the Cherub flutters by: 'Listen closely! Holy Mother Mary spoke right in Juan Diego's own Nahuatl language because every language is precious to God!'"
                ),
                StoryScene(
                    heading = "Roses Blooming in the Frost",
                    narration = "Holy Mother Mary smiled gently and asked Juan Diego to climb to the rocky hilltop where nothing usually grew in winter. Suddenly, dozens of bright red and golden Castilian roses bloomed! What should Juan Diego and our garden friends do?",
                    speakerNote = "Amara whispers excitedly: 'Look at all those roses sparkling in the frost!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Gather the roses gently in the tilma with gratitude",
                            response = "Saint Juan Diego carefully folds his cloak around the fragrant roses while Aria the Seraph sings a song of thanksgiving!",
                            virtueAwarded = "Gentle Messenger"
                        ),
                        StoryChoice(
                            label = "Pause to thank Mother Mary and pray for Uncle Juan Bernardino",
                            response = "Mother Mary smiles tenderly: 'Do not worry—your uncle is already healed!' Kind love for family shines bright!",
                            virtueAwarded = "Family Devotion"
                        )
                    )
                ),
                StoryScene(
                    heading = "A Tilma Full of Love for Everyone",
                    narration = "When Saint Juan Diego opened his cloak, the roses cascaded to the floor and a shimmering portrait of Our Lady of Guadalupe appeared—uniting people of every heritage as one beloved family.",
                    speakerNote = "Saint Juan Diego smiles: 'Remember Mother Mary's promise whenever you feel small: Am I not here, who am your Mother?'"
                )
            ),
            familyDiscussionQuestion = "How can we show respect and warmth to someone who speaks a different language or comes from another culture?"
        ),
        InteractiveKidsStory(
            id = "kids_noah_rainbow",
            title = "Noah's Ark & the Rainbow Promise",
            subtitle = "Caring for every animal beneath God's colorful sky",
            ageTag = "Ages 4–10",
            virtueFocus = "Earth & Animal Care",
            scriptureOrSaintRef = "Genesis 6–9",
            scenes = listOf(
                StoryScene(
                    heading = "Two by Two Into the Cozy Ark",
                    narration = "Saint Juan Diego welcomes everyone aboard! Tall giraffes, bouncy lambs, fuzzy bears, and fluttering doves walked peacefully into Noah's big wooden boat while Guardian Angels watched over every creature.",
                    speakerNote = "Mateo laughs: 'Imagine feeding elephants and tiny chipmunks on the same boat—everyone had to work together!'"
                ),
                StoryScene(
                    heading = "A Dove Returns with an Olive Leaf",
                    narration = "After the gentle rains stopped, Noah opened the round window and sent out a white dove. When the dove fluttered back carrying a fresh green olive leaf, how should we welcome the dry land?",
                    speakerNote = "Archangel Raphael smiles: 'Look—the green earth is healing and waking up again!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Help every animal step safely down the ramp to green grass",
                            response = "Giraffes stretch their necks, lambs leap happily, and Maya cheers as every creature returns safely to the sunlit meadow!",
                            virtueAwarded = "Animal Protector"
                        ),
                        StoryChoice(
                            label = "Sing a thank-you prayer with the Seraphim under the rainbow",
                            response = "A seven-colored rainbow arcs across the clouds while Aria the Seraph and all the kids sing gratitude for our living Earth!",
                            virtueAwarded = "Grateful Heart"
                        )
                    )
                ),
                StoryScene(
                    heading = "God's Rainbow Ribbon of Peace",
                    narration = "God painted a shining rainbow across the sky as a promise of faithfulness and love for every human family and every living creature on Earth.",
                    speakerNote = "Saint Juan Diego says: 'Whenever you spot a rainbow after rain, remember to care kindly for animals, water, and trees!'"
                )
            ),
            familyDiscussionQuestion = "What is your favorite animal on God's Earth, and how can our family help keep nature clean for them?"
        )
    )

    private val extraGardenStoriesEs: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_juan_diego_roses",
            title = "San Juan Diego y las Rosas de Invierno",
            subtitle = "Un milagro luminoso de rosas, aves y el abrazo de María",
            ageTag = "4–10 años",
            virtueFocus = "Humildad y Amor",
            scriptureOrSaintRef = "Cerro del Tepeyac • 1531",
            scenes = listOf(
                StoryScene(
                    heading = "Pájaros Cantando en Diciembre",
                    narration = "San Juan Diego te invita: '¡Ven a caminar conmigo al cerro del Tepeyac! Una mañana fresca de invierno, Maya, Mateo y yo escuchamos música dulcísima—como Querubines y colibríes cantando juntos—y vimos a la Virgen brillando como el amanecer.'",
                    speakerNote = "Lumi el Querubín revolotea feliz: '¡La Virgen María habló a Juan Diego en su propia lengua náhuatl porque cada idioma es precioso para Dios!'"
                ),
                StoryScene(
                    heading = "Rosas Floreciendo en el Frío",
                    narration = "La Virgen María sonrió con ternura y pidió a Juan Diego subir a la cima rocosa. ¡De pronto florecieron decenas de rosas rojas y doradas! ¿Qué deberíamos hacer con nuestros amigos del jardín?",
                    speakerNote = "Amara susurra emocionada: '¡Mira cómo brillan las rosas bajo el sol!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Recoger las rosas con cariño en la tilma dando gracias",
                            response = "¡San Juan Diego envuelve con cuidado las rosas perfumadas mientras Aria la Serafín canta una canción de gratitud!",
                            virtueAwarded = "Mensajero Humilde"
                        ),
                        StoryChoice(
                            label = "Dar gracias a María y orar por el tío Juan Bernardino",
                            response = "La Virgen sonríe dulcemente: '¡No temas, tu tío ya está sano!' El amor por la familia brilla con fuerza.",
                            virtueAwarded = "Amor Familiar"
                        )
                    )
                ),
                StoryScene(
                    heading = "Una Tilma Llena de Amor Para Todos",
                    narration = "Al abrir San Juan Diego su tilma, cayeron las rosas y apareció la imagen luminosa de Nuestra Señora de Guadalupe, uniendo a todos los pueblos como una sola gran familia.",
                    speakerNote = "San Juan Diego sonríe: 'Recuerda siempre la promesa de María: ¿No estoy yo aquí, que soy tu Madre?'"
                )
            ),
            familyDiscussionQuestion = "¿Cómo podemos mostrar respeto y cariño a alguien que habla otro idioma o viene de otra cultura?"
        ),
        InteractiveKidsStory(
            id = "kids_noah_rainbow",
            title = "El Arca de Noé y el Arcoíris de Paz",
            subtitle = "Cuidando a cada animalito bajo el cielo lleno de colores",
            ageTag = "4–10 años",
            virtueFocus = "Cuidado de la Tierra",
            scriptureOrSaintRef = "Génesis 6–9",
            scenes = listOf(
                StoryScene(
                    heading = "De Dos en Dos Hacia el Arca",
                    narration = "¡San Juan Diego nos da la bienvenida! Jirafas altas, corderitos juguetones, osos suaves y palomas caminaron en paz hacia el gran barco de madera mientras los Ángeles de la Guarda cuidaban a cada criatura.",
                    speakerNote = "Mateo ríe alegre: '¡Imagina cuidar elefantes y ardillas en el mismo barco—todos ayudaron en equipo!'"
                ),
                StoryScene(
                    heading = "La Paloma Regresa con una Hoja de Olivo",
                    narration = "Cuando dejó de llover, Noé envió una paloma blanca que regresó trayendo una hojita verde de olivo. ¿Cómo celebramos la tierra seca?",
                    speakerNote = "El Arcángel Rafael sonríe: '¡Mira cómo sana y despierta la hermosa tierra verde!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Ayudar a cada animalito a bajar seguro hacia la pradera",
                            response = "¡Las jirafas saludan, los corderitos saltan felices y Maya celebra viendo a cada criatura volver al prado soleado!",
                            virtueAwarded = "Protector Animal"
                        ),
                        StoryChoice(
                            label = "Cantar una oración de gracias con los Serafines bajo el arcoíris",
                            response = "¡Un arcoíris de siete colores brilla en las nubes mientras Aria la Serafín y los niños dan gracias por la Tierra!",
                            virtueAwarded = "Corazón Agradecido"
                        )
                    )
                ),
                StoryScene(
                    heading = "El Arcoíris Promesa de Amor",
                    narration = "Dios pintó un arcoíris brillante en el cielo como promesa de fidelidad y paz para todas las familias y cada criatura viva de la Tierra.",
                    speakerNote = "San Juan Diego dice: '¡Cada vez que veas un arcoíris, recuerda cuidar el agua, los árboles y los animales!'"
                )
            ),
            familyDiscussionQuestion = "¿Cuál es tu animal favorito de la creación y cómo podemos ayudar a cuidar la naturaleza para ellos?"
        )
    )

    private val deprecatedDuplicateStoryIds: Set<String> = setOf(
        "kids_noah_gentle_animal_keeper",
        "kids_five_loaves_sharing_picnic",
        "kids_loaves_fish",
        "kids_queen_esther",
        "kids_ruth_naomi",
        "kids_joseph_coat",
        "kids_good_neighbor",
        "kids_olive_tree_earth_care"
    )

    fun allKidsStoriesFor(language: AppLanguage): List<InteractiveKidsStory> {
        val isEs = language == AppLanguage.SPANISH
        val raw = if (isEs) {
            OfflineKidsBibleStoriesExpansion.storiesFor(true) +
                OfflineDeepStoriesExpansion.expandedKidsStoriesEs +
                OfflineKidsGardenExtraStories.extraStoriesEs +
                extraGardenStoriesEs +
                OfflineKidsGardenMegaStoriesA.storiesFor(language) +
                OfflineKidsGardenMegaStoriesB.storiesFor(language) +
                OfflineExtendedStoriesData.extraKidsStoriesEs +
                OfflineSpanishTraditionData.kidsStoriesEs
        } else {
            OfflineKidsBibleStoriesExpansion.storiesFor(false) +
                OfflineDeepStoriesExpansion.expandedKidsStoriesEn +
                OfflineKidsGardenExtraStories.extraStoriesEn +
                extraGardenStoriesEn +
                OfflineKidsGardenMegaStoriesA.storiesFor(language) +
                OfflineKidsGardenMegaStoriesB.storiesFor(language) +
                OfflineExtendedStoriesData.extraKidsStoriesEn +
                OfflineTraditionData.kidsStories
        }
        return raw
            .filterNot { it.id in deprecatedDuplicateStoryIds }
            .distinctBy { it.id }
            .map { story ->
                OfflineDeepStoriesExpansion.deepenExistingKidsStory(story, isEs)
            }
    }

    val kidsBibleLessons: List<KidsBibleLesson> = listOf(
        KidsBibleLesson(
            id = "kbl_angels",
            titleEn = "Meet Heaven's Helpers: Seraphim, Cherubim & Angels",
            titleEs = "Conoce a los Ángeles: Serafines, Querubines y Custodios",
            hostCompanionId = "comp_seraphim",
            scriptureRef = "Isaiah 6:2 • Matthew 18:10",
            summaryEn = "Angels are loving spiritual messengers created by God to sing joy, protect wisdom, bring good news, and walk quietly beside every child.",
            summaryEs = "Los ángeles son mensajeros amorosos creados por Dios para cantar alegría, cuidar la sabiduría, traer buenas noticias y acompañar a cada niño.",
            keyTakeawaysEn = listOf(
                "Seraphim have six luminous wings and sing 'Holy, Holy, Holy!' filled with joy.",
                "Cherubim guard peace, beauty, and curious Bible wisdom.",
                "Archangels Gabriel, Michael, and Raphael bring good news, courage, and healing—and your Guardian Angel stays kindly beside you!"
            ),
            keyTakeawaysEs = listOf(
                "Los Serafines tienen seis alas luminosas y cantan '¡Santo, Santo, Santo!' con alegría.",
                "Los Querubines cuidan la paz, la belleza y la sabiduría bíblica.",
                "Los Arcángeles Gabriel, Miguel y Rafael traen buenas nuevas, valor y sanación, ¡y tu Ángel de la Guarda te acompaña siempre!"
            ),
            kindChallengeEn = "Before bedtime tonight, say a gentle thank-you prayer with your Guardian Angel!",
            kindChallengeEs = "¡Antes de dormir hoy, haz una pequeña oración de gratitud con tu Ángel de la Guarda!"
        ),
        KidsBibleLesson(
            id = "kbl_golden_rule",
            titleEn = "Jesus's Golden Rule: Loving Every Neighbor",
            titleEs = "La Regla de Oro de Jesús: Amar a Todos",
            hostCompanionId = "comp_juan_diego",
            scriptureRef = "Matthew 7:12 • Luke 10:27",
            summaryEn = "Jesus taught a simple superpower that works everywhere in the world: treat every person the kind, respectful way you hope to be treated!",
            summaryEs = "Jesús enseñó un superpoder sencillo que funciona en todo el mundo: ¡trata a cada persona con el mismo respeto y cariño con que te gusta ser tratado!",
            keyTakeawaysEn = listOf(
                "Every child—no matter their skin color, language, or beliefs—is a precious neighbor.",
                "Including someone sitting alone at lunch makes Jesus and Mother Mary smile.",
                "Saying 'I'm sorry' and 'I forgive you' heals friendships fast."
            ),
            keyTakeawaysEs = listOf(
                "Cada niño—sin importar su color de piel, idioma o creencia—es un amigo valioso.",
                "Invitar a jugar a quien está solito alegra el corazón de Jesús y Madre María.",
                "Decir 'perdón' y 'te perdono' sana las amistades con rapidez."
            ),
            kindChallengeEn = "Say one encouraging compliment to a sibling, parent, or classmate today!",
            kindChallengeEs = "¡Regala hoy una palabra bonita de ánimo a un hermano, papá, mamá o compañero!"
        ),
        KidsBibleLesson(
            id = "kbl_bible_books",
            titleEn = "Exploring the Bible: Old & New Testament",
            titleEs = "Explorando la Biblia: Antiguo y Nuevo Testamento",
            hostCompanionId = "comp_mateo",
            scriptureRef = "Psalm 119:105",
            summaryEn = "The Bible is like a joyful library of 73 books in Catholic Bibles (66 in Protestant Bibles) full of creation songs, brave heroes, psalms, and the four Gospels of Jesus!",
            summaryEs = "La Biblia es como una gran biblioteca llena de cantos de la creación, salmos, héroes valientes y los cuatro Evangelios sobre la vida de Jesús.",
            keyTakeawaysEn = listOf(
                "The Old Testament tells of Creation, Noah's Rainbow, Psalms, and Prophets.",
                "The four Gospels—Matthew, Mark, Luke, and John—share Jesus's stories, parables, and love.",
                "Psalm 119 says Scripture is like a cozy lantern lighting our path!"
            ),
            keyTakeawaysEs = listOf(
                "El Antiguo Testamento narra la Creación, el Arca de Noé, los Salmos y Profetas.",
                "Los cuatro Evangelios—Mateo, Marcos, Lucas y Juan—cuentan las historias y el amor de Jesús.",
                "El Salmo 119 dice que la Palabra es como una linterna luminosa para nuestros pasos."
            ),
            kindChallengeEn = "Try naming all four Gospels out loud with Mateo: Matthew, Mark, Luke, and John!",
            kindChallengeEs = "¡Nombra en voz alta los cuatro Evangelios con Mateo: Mateo, Marcos, Lucas y Juan!"
        ),
        KidsBibleLesson(
            id = "kbl_earth_stewards",
            titleEn = "Garden Keepers of God's Living Earth",
            titleEs = "Guardianes del Jardín de la Tierra de Dios",
            hostCompanionId = "comp_maya",
            scriptureRef = "Genesis 2:15 • Psalm 104:24",
            summaryEn = "God trusted families and kids to be gentle caretakers of bees, birds, oceans, pets, and tall trees—every creature praises the Creator!",
            summaryEs = "Dios confió a las familias y a los niños el cuidado tierno de abejas, aves, mares, mascotas y árboles—¡toda criatura alaba al Creador!",
            keyTakeawaysEn = listOf(
                "Turn off extra water and lights to share Earth's gifts wisely.",
                "Be gentle to pets, bugs, flowers, and backyard birds like St. Francis.",
                "Planting a seed or picking up litter is a wonderful prayer with our hands!"
            ),
            keyTakeawaysEs = listOf(
                "Ahorrar agua y apagar luces cuida con sabiduría los regalos de la Tierra.",
                "Trata con dulzura a mascotas, flores y pajaritos como San Francisco.",
                "¡Plantar una semilla o recoger basura es una linda oración con nuestras manos!"
            ),
            kindChallengeEn = "Go outside with Maya and spot 3 wonderful things in nature to thank God for!",
            kindChallengeEs = "¡Sal afuera con Maya y encuentra 3 maravillas de la naturaleza para agradecer a Dios!"
        )
    )

    val kidsQuizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "kq_1",
            promptEn = "What blooming flowers did Saint Juan Diego carry in his tilma for Holy Mother Mary?",
            promptEs = "¿Qué flores hermosas llevó San Juan Diego en su tilma para la Virgen María?",
            optionsEn = listOf("Castilian Roses", "Cactus Needles", "Pine Cones", "Seaweed"),
            optionsEs = listOf("Rosas de Castilla", "Espinas de cactus", "Piñas de pino", "Algas marinas"),
            correctIndex = 0,
            explanationEn = "Fresh red and golden roses bloomed on rocky Tepeyac Hill right in the middle of December!",
            explanationEs = "¡Rosas frescas rojas y doradas florecieron en el cerro del Tepeyac en pleno diciembre!",
            speakerNoteEn = "Saint Juan Diego cheers: 'Yes! Those roses smelled so sweet!'",
            speakerNoteEs = "San Juan Diego celebra: '¡Sí! ¡Esas rosas olían riquísimo!'"
        ),
        QuizQuestion(
            id = "kq_2",
            promptEn = "Which shining angels have six golden wings and love singing 'Holy, Holy, Holy'?",
            promptEs = "¿Qué ángeles luminosos tienen seis alas doradas y cantan 'Santo, Santo, Santo'?",
            optionsEn = listOf("Penguins", "Seraphim", "Sparrows", "Butterflies"),
            optionsEs = listOf("Pingüinos", "Serafines", "Gorriones", "Mariposas"),
            correctIndex = 1,
            explanationEn = "Seraphim are joyous six-winged angels bursting with love and song in Isaiah 6!",
            explanationEs = "¡Los Serafines son ángeles alegres de seis alas llenos de amor y canto en Isaías 6!",
            speakerNoteEn = "Aria the Seraph flutters happily: 'You remembered our song!'",
            speakerNoteEs = "Aria la Serafín aletea feliz: '¡Recordaste nuestra canción!'"
        ),
        QuizQuestion(
            id = "kq_3",
            promptEn = "What colorful sign did God place in the sky after Noah's Ark landed safely?",
            promptEs = "¿Qué señal llena de colores puso Dios en el cielo después del Arca de Noé?",
            optionsEn = listOf("A giant snowstorm", "A bright Rainbow", "A gray fog", "A wooden bell"),
            optionsEs = listOf("Una tormenta de nieve", "Un Arcoíris brillante", "Una nube gris", "Una campana"),
            correctIndex = 1,
            explanationEn = "The rainbow reminds us of God's loving promise to care for every person and animal on Earth!",
            explanationEs = "¡El arcoíris nos recuerda la promesa de amor de Dios hacia cada persona y animal de la Tierra!",
            speakerNoteEn = "Maya claps: 'Red, orange, yellow, green, blue, indigo, violet!'",
            speakerNoteEs = "Maya aplaude: '¡Qué lindo ver todos los colores del arcoíris!'"
        ),
        QuizQuestion(
            id = "kq_4",
            promptEn = "How many loaves of bread and fish did the generous boy share with Jesus by the lake?",
            promptEs = "¿Cuántos panecitos y peces compartió el niño generoso con Jesús junto al lago?",
            optionsEn = listOf("5 loaves and 2 fish", "100 pizzas", "1 apple", "20 cakes"),
            optionsEs = listOf("5 panes y 2 peces", "100 pizzas", "1 manzana", "20 pasteles"),
            correctIndex = 0,
            explanationEn = "Even a small lunch became a huge feast for thousands when shared with a generous heart!",
            explanationEs = "¡Hasta una merienda pequeñita alcanzó para miles de personas al compartirse con amor!",
            speakerNoteEn = "Mateo smiles: 'Sharing turns little things into big miracles!'",
            speakerNoteEs = "Mateo sonríe: '¡Compartir convierte lo pequeño en grandes milagros!'"
        ),
        QuizQuestion(
            id = "kq_5",
            promptEn = "Which Archangel brought the joyful Good News to young Mary in Nazareth?",
            promptEs = "¿Qué Arcángel llevó la alegre Buena Noticia a la joven María en Nazaret?",
            optionsEn = listOf("Archangel Gabriel", "King Herod", "Goliath", "Jonah"),
            optionsEs = listOf("Arcángel Gabriel", "El rey Herodes", "Goliat", "Jonás"),
            correctIndex = 0,
            explanationEn = "Archangel Gabriel greeted Mary with peace and told her she would be the mother of Jesus!",
            explanationEs = "¡El Arcángel Gabriel saludó a María con paz y le anunció que sería la madre de Jesús!",
            speakerNoteEn = "Archangel Gabriel waves: 'Rejoice! You got it right!'",
            speakerNoteEs = "El Arcángel Gabriel saluda: '¡Alégrate! ¡Lo acertaste!'"
        ),
        QuizQuestion(
            id = "kq_6",
            promptEn = "Which gentle Saint called the sun 'Brother Sun' and made peace with a hungry wolf?",
            promptEs = "¿Qué santo bondadoso llamó al sol 'Hermano Sol' e hizo las paces con un lobo hambriento?",
            optionsEn = listOf("Saint Francis of Assisi", "Emperor Nero", "Pharaoh", "Julius Caesar"),
            optionsEs = listOf("San Francisco de Asís", "El emperador Nerón", "El Faraón", "Julio César"),
            correctIndex = 0,
            explanationEn = "Saint Francis loved all animals, flowers, and people of every background with joyful peace!",
            explanationEs = "¡San Francisco amó a todos los animales, flores y personas de cualquier origen con paz!",
            speakerNoteEn = "Lumi the Cherub giggles: 'Brother Wolf became the friendliest neighbor!'",
            speakerNoteEs = "Lumi el Querubín sonríe: '¡El Hermano Lobo se volvió el mejor amigo del pueblo!'"
        )
    )

    val memoryCardPairs: List<KidsMemoryCardPair> = listOf(
        KidsMemoryCardPair("pair_rose", "Rose", "Rosa", "Mother Mary", "Madre María", "rose"),
        KidsMemoryCardPair("pair_dove", "Dove", "Paloma", "Peace", "Paz", "dove"),
        KidsMemoryCardPair("pair_wing", "Six Wings", "Seis Alas", "Seraphim", "Serafines", "angel"),
        KidsMemoryCardPair("pair_earth", "Leaf", "Hoja", "Earth Care", "Cuidar Tierra", "earth"),
        KidsMemoryCardPair("pair_heart", "Heart", "Corazón", "Love All", "Amar a Todos", "heart"),
        KidsMemoryCardPair("pair_star", "Star", "Estrella", "Hope", "Esperanza", "star")
    )
}
