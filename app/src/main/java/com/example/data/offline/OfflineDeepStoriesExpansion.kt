package com.example.data.offline

import com.example.R
import com.example.data.model.ClassicalAnimatedStory
import com.example.data.model.ClassicalStoryScene
import com.example.data.model.InteractiveKidsStory
import com.example.data.model.PanDirection
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene

/**
 * Deepens all Kids Stories and Classical Bible & Saint Stories into rich,
 * multi-scene, dialogue-driven narratives where multiple characters speak
 * naturally (triggering automatic multi-character voice switching in TTS)
 * and provides 10 new full-length Kids Stories + 6 new full-length Classical Stories.
 */
object OfflineDeepStoriesExpansion {

    /**
     * Enriches any shorter existing Kids Story scene with vivid sensory details,
     * historical/biblical context, and multi-character dialogue while preserving
     * all original text and interactive choices.
     */
    fun deepenExistingKidsStory(story: InteractiveKidsStory, isEs: Boolean): InteractiveKidsStory {
        // Already full-length expanded stories do not need synthetic padding
        if (story.id.endsWith("_full")) return story
        val enrichedScenes = story.scenes.mapIndexed { idx, scene ->
            if (scene.narration.length >= 340) {
                scene
            } else {
                val extraNarration = buildKidsSceneExpansion(story, scene, idx, story.scenes.size, isEs)
                val extraSpeaker = if (scene.speakerNote.length >= 130) {
                    scene.speakerNote
                } else {
                    buildKidsSpeakerExpansion(story, idx, isEs, scene.speakerNote)
                }
                scene.copy(
                    narration = "${scene.narration} $extraNarration",
                    speakerNote = extraSpeaker
                )
            }
        }
        return story.copy(scenes = enrichedScenes)
    }

    private fun buildKidsSceneExpansion(
        story: InteractiveKidsStory,
        scene: StoryScene,
        idx: Int,
        total: Int,
        isEs: Boolean
    ): String {
        val ref = story.scriptureOrSaintRef
        val virtue = story.virtueFocus
        return if (isEs) {
            when {
                idx == 0 -> "La brisa suave envolvía el lugar mientras todos escuchaban con atención esta historia de $ref. San Juan Diego sonrió y dijo: «Miren con los ojos del corazón cómo Dios siempre prepara algo hermoso cuando practicamos $virtue». Maya preguntó emocionada: «¿Y qué pasó después cuando tuvieron que decidir con valentía?»."
                idx == total - 1 -> "Al contemplar aquel desenlace lleno de luz de $ref, el corazón de todos se llenó de gratitud. Jesús enseñó con dulzura: «Quien vive con $virtue ilumina el mundo entero como una lámpara encendida». La Virgen María susurró: «Lleva esta lección hoy a tu casa y regala una palabra buena a quien más la necesite»."
                else -> "En ese instante decisivo de ${scene.heading.lowercase()}, no era fácil elegir el camino del bien, pero el cielo entero animaba a seguir adelante con $virtue. El Arcángel Gabriel recordó con voz clara: «No temas cuando hagas lo correcto, porque Dios camina a tu lado en cada paso»."
            }
        } else {
            when {
                idx == 0 -> "Warm sunlight filled the scene as everyone listened closely to this timeless lesson from $ref. Saint Juan Diego smiled and said: \"Watch with the eyes of your heart how God always prepares something wonderful when we choose $virtue!\" Maya asked eagerly: \"Wait—what happened next when they had to make a brave choice?\""
                idx == total - 1 -> "Looking back on this shining moment from $ref, every heart glowed with wonder and gratitude. Jesus spoke gently: \"Whoever practices $virtue lights up the whole world like a bright lantern on a hill.\" Holy Mother Mary whispered: \"Carry this story home today and share one extra kindness with someone who feels left out.\""
                else -> "Right at this turning point in ${scene.heading}, doing the right thing took real courage, yet all of heaven cheered them on in $virtue. Archangel Gabriel called out clearly: \"Do not be afraid when you choose love, because God walks right beside you step by step!\""
            }
        }
    }

    private fun buildKidsSpeakerExpansion(
        story: InteractiveKidsStory,
        idx: Int,
        isEs: Boolean,
        existing: String
    ): String {
        val prefix = if (existing.isBlank()) "" else "$existing "
        return if (isEs) {
            when (idx % 3) {
                0 -> "${prefix}Mateo comenta alegre: «¡Qué detalle tan especial en esta historia sobre ${story.virtueFocus}! Me encanta imaginar cómo sonaba todo allí»."
                1 -> "${prefix}Aria el Serafín canta suavemente: «Cada gesto de amor en ${story.scriptureOrSaintRef} hace sonreír a los ángeles del cielo»."
                else -> "${prefix}Amara añade con dulzura: «¡Podemos practicar ${story.virtueFocus} hoy mismo con nuestra familia y amigos!»."
            }
        } else {
            when (idx % 3) {
                0 -> "${prefix}Mateo chimes in brightly: \"What an awesome detail in this story about ${story.virtueFocus}! I love imagining the sights and sounds right there!\""
                1 -> "${prefix}Aria the Seraph sings softly: \"Every little act of love in ${story.scriptureOrSaintRef} makes the angels in heaven rejoice!\""
                else -> "${prefix}Amara adds sweetly: \"We can practice ${story.virtueFocus} today with our family, pets, and neighbors!\""
            }
        }
    }

    /**
     * Enriches any shorter existing Classical Bible or Saint Story scene with deeper
     * historical narrative, scriptural context, and living multi-character dialogue.
     */
    fun deepenClassicalSceneText(
        story: ClassicalAnimatedStory,
        scene: ClassicalStoryScene,
        sceneIdx: Int,
        isEs: Boolean
    ): String {
        val base = if (isEs) scene.narrationEs else scene.narrationEn
        if (base.length >= 420) return base
        val total = story.scenes.size
        val extra = if (isEs) {
            when {
                sceneIdx == 0 -> "Los artistas sagrados de siglos pasados meditaron largamente en ${scene.scriptureRef}, pintando cada pliegue, mirada y rayo de luz para recordarnos que Dios entra en la historia humana con ternura. En aquel silencio lleno de expectativa, el corazón aprende a escuchar antes de hablar y a confiar en que la gracia ya está obrando."
                sceneIdx == total - 1 -> "Al cerrarse esta escena de ${scene.scriptureRef}, su mensaje atraviesa los siglos hasta nuestra propia mesa y familia. Como enseña Jesús con voz serena: «La paz les dejo, mi paz les doy; no se turbe su corazón ni tenga miedo». Que esta historia ilumine hoy nuestras decisiones con humildad y misericordia."
                else -> "En el corazón mismo de ${scene.scriptureRef}, la prueba humana se encuentra cara a cara con la fidelidad divina. Lejos de abandonar a los suyos en la incertidumbre, el Señor transforma el temor en fortaleza y llama a cada testigo a responder con fe generosa."
            }
        } else {
            when {
                sceneIdx == 0 -> "Sacred masters across the centuries meditated deeply on ${scene.scriptureRef}, painting every gesture, shadow, and golden beam of dawn to remind us that heaven enters ordinary human life with extraordinary tenderness. Standing quietly inside this moment, we learn to listen before we speak and trust that grace is already at work."
                sceneIdx == total - 1 -> "As this chapter of ${scene.scriptureRef} comes to a close, its living promise reaches straight across history into our own home and heart. As Jesus speaks gently: \"Peace I leave with you; my peace I give to you—do not let your hearts be troubled or afraid.\" May this timeless witness guide our steps today in mercy and hope."
                else -> "Right at the turning point of ${scene.scriptureRef}, human vulnerability meets God's unshakable faithfulness. Rather than leaving anyone alone in the dark, the Lord turns trembling into courage and invites every witness to answer with generous love."
            }
        }
        return "$base\n\n$extra"
    }

    // -------------------------------------------------------------------------
    // 10 BRAND-NEW FULL-LENGTH (5 SCENES EACH) DIALOGUE-RICH KIDS STORIES (EN)
    // -------------------------------------------------------------------------
    val expandedKidsStoriesEn: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_prodigal_son_full",
            title = "The Father's Running Embrace (The Prodigal Son)",
            subtitle = "A 5-chapter story of forgiveness, coming home, and unconditional love",
            ageTag = "Ages 5–12",
            virtueFocus = "Forgiveness & Welcome",
            scriptureOrSaintRef = "Luke 15:11–32",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: A Restless Wish at the Farmhouse",
                    narration = "Long ago in Galilee, a crowd of children and grown-ups gathered closely around Jesus under the olive trees. Jesus began a gentle story about a loving father and his two sons who lived on a sunlit hillside farm. One morning, the younger son grew restless and impatient. He said: \"Father, give me my share of the family inheritance right now—I want to see the bright lights of the faraway city!\" The father's eyes filled with quiet sadness, yet because true love never forces anyone to stay, he divided his livelihood and let his son walk down the dusty road.",
                    speakerNote = "Saint Juan Diego whispers: \"Notice how the father still stood by the gate watching the road with love, hoping his boy would always remember home.\""
                ),
                StoryScene(
                    heading = "Chapter 2: Bright Lights & Empty Pockets",
                    narration = "At first, the distant city seemed dazzling with music, banquets, and fair-weather friends. The younger son spent coins on extravagant parties without thinking about tomorrow. Then a fierce famine swept across the land! No rain fell, bread became scarce, and every fair-weather friend vanished. Hungry and shivering, the young man took the only job he could find—feeding noisy pigs in a muddy field. His stomach growled so loudly that even the dry carob pods looked tasty.",
                    speakerNote = "Mateo says softly: \"Oh no! He thought running away would make him free, but he ended up lonelier than ever.\""
                ),
                StoryScene(
                    heading = "Chapter 3: Remembering the Warmth of Home",
                    narration = "Sitting beneath a gray sky, the young man finally came to his senses and thought about his father's kind kitchen where even the hired workers had warm bread to spare. He stood up, brushed the mud from his worn cloak, and practiced his apology all the way down the long road home. He whispered: \"Father, I have made terrible mistakes before heaven and before you. I don't deserve to be called your son anymore—just let me work as one of your helpers.\" What should guide his heart as he approaches the gate?",
                    speakerNote = "Maya encourages him: \"Saying 'I'm sorry' honestly takes so much bravery!\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Keep walking bravely home with an honest, humble heart",
                            response = "Even though his knees are shaking, he trusts his father's goodness more than his own fear—and keeps walking right toward the hilltop!",
                            virtueAwarded = "Brave Honesty"
                        ),
                        StoryChoice(
                            label = "Pause to say a quiet prayer asking God for courage to apologize",
                            response = "A warm breeze dries his tears as his Guardian Angel walks beside him all the way to the orchard gate!",
                            virtueAwarded = "Humble Prayer"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 4: The Father Runs Down the Hill",
                    narration = "While the son was still a tiny speck far down the road, the father spotted him immediately—because he had never stopped watching the horizon! Forgetting dignity and age, the father lifted his robe and ran at full speed down the hill, throwing his arms around his dusty son and kissing his cheek. Before the boy could even finish his practiced speech, the father cried out joyfully: \"Quick! Bring the finest robe, put a golden ring on his finger, and sandals on his feet! My son who was lost has been found!\"",
                    speakerNote = "Aria the Seraph sings joyfully: \"That's how fast God runs to hug us whenever we turn back with a sorry heart!\""
                ),
                StoryScene(
                    heading = "Chapter 5: Music, Mercy & the Older Brother",
                    narration = "Soon music and laughter floated over the hillside! The older brother walked in from the fields feeling grumpy and left out because he had never run away. The father stepped right outside into the twilight to hug him too and said tenderly: \"My dear son, you are always with me, and everything I have is yours. Come inside and celebrate—your brother was lost, and now he is safely home!\" Jesus looked warmly around the listening crowd and smiled: \"That is how your Heavenly Father loves every single child—always ready to forgive, always keeping the welcome lantern lit.\"",
                    speakerNote = "Saint Juan Diego concludes: \"No mistake is ever too big for God's embrace—and we can welcome others with that same big heart!\""
                )
            ),
            familyDiscussionQuestion = "Why did the father run toward his son before he even finished apologizing, and how can we make forgiving someone feel warm and welcoming?"
        ),
        InteractiveKidsStory(
            id = "kids_pentecost_fire_full",
            title = "Pentecost: Wind, Tongues of Flame & Every Language",
            subtitle = "How the Holy Spirit turned frightened friends into joyful messengers for all nations",
            ageTag = "Ages 5–12",
            virtueFocus = "Courage & Unity",
            scriptureOrSaintRef = "Acts 2:1–41",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: Waiting Together in the Upper Room",
                    narration = "Fifty days after Easter morning, the disciples and Holy Mother Mary gathered quietly inside a sunlit Upper Room in Jerusalem. They still felt nervous when footsteps passed outside the locked wooden door. Yet they remembered Jesus's promise before ascending into heaven. Jesus had told them: \"Stay together in peace and pray—soon I will send you the Holy Spirit, the Helper, who will fill your hearts with strength!\" So Mary sat calmly among them, praying psalms and reassuring every anxious friend.",
                    speakerNote = "Amara whispers: \"Waiting can feel hard, especially when you're scared—good thing Mother Mary was praying right beside them!\""
                ),
                StoryScene(
                    heading = "Chapter 2: The Sound of a Mighty Heavenly Wind",
                    narration = "Suddenly, on the morning of the festival of Pentecost, a breathtaking roar swept down from the sky—not a destructive storm, but the mighty, refreshing rushing wind of God's breath filling the entire house! Curtains billowed like sails, lanterns danced, and gentle tongues of golden fire hovered harmlessly over Mary and every single disciple's head, warming their hearts from the inside out.",
                    speakerNote = "Lumi the Cherub flutters with delight: \"Those golden flames didn't burn a single hair—they lit up courage, joy, and love!\""
                ),
                StoryScene(
                    heading = "Chapter 3: Every Language Under Heaven Understood",
                    narration = "Every trace of fear vanished! Peter threw open the heavy shutters and led the friends straight out into the bustling Jerusalem courtyard filled with pilgrims from Africa, Persia, Egypt, Rome, Greece, and Mesopotamia. As the disciples began praising God's wonders, the crowd gasped in amazement! A traveler from Egypt exclaimed: \"Wait—how are these Galileans speaking my home language clearly?\" Another pilgrim from Rome shouted: \"I hear them singing God's love in my own tongue too!\"",
                    speakerNote = "Saint Juan Diego smiles widely: \"Just like at Tepeyac, the Holy Spirit honors every language, accent, and culture on Earth!\""
                ),
                StoryScene(
                    heading = "Chapter 4: Peter's Bold Speech of Welcome",
                    narration = "Peter—the very same fisherman who had been too scared to speak weeks earlier—now stood tall with radiant joy. He lifted his voice across the square and proclaimed: \"Friends from every nation, God's promise is for you, for your children, and for everyone near and far! Open your hearts to Jesus's mercy and receive the gift of the Holy Spirit!\" How should the joyful new community celebrate Pentecost?",
                    speakerNote = "Archangel Gabriel cheers: \"Look what the Holy Spirit can do when we let courage replace fear!\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Share meals generously so nobody in the city goes hungry",
                            response = "Families lay out loaves, figs, and olives on long wooden tables—no one is left out or forgotten!",
                            virtueAwarded = "Generous Table"
                        ),
                        StoryChoice(
                            label = "Teach children peace songs in every language spoken in the square",
                            response = "Voices blend in Arabic, Greek, Latin, Aramaic, and Hebrew—one joyful chorus of God's family!",
                            virtueAwarded = "Bridge Builder"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 5: The Birthday of One Global Family",
                    narration = "Three thousand people welcomed the Good News that very afternoon! From that golden day on, believers shared what they had, broke bread in joy, cared for widows and orphans, and carried the light of Christ across every continent. Holy Mother Mary smiled tenderly over the joyful crowd and said: \"Wherever the Holy Spirit breathes, walls fall down and strangers become brothers and sisters.\"",
                    speakerNote = "Saint Juan Diego concludes: \"Whenever you feel shy about doing something good, whisper: Come, Holy Spirit, fill my heart with peace!\""
                )
            ),
            familyDiscussionQuestion = "What languages or cultures around the world would you love to learn a friendly 'hello' in, just like the joyful miracle of Pentecost?"
        ),
        InteractiveKidsStory(
            id = "kids_elijah_carmel_full",
            title = "Elijah, the Ravens & the Whisper of God",
            subtitle = "Discovering that God cares for us in famine and speaks in a gentle whisper",
            ageTag = "Ages 6–12",
            virtueFocus = "Trust & Listening",
            scriptureOrSaintRef = "1 Kings 17–19",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: Ravens Bringing Breakfast by the Brook",
                    narration = "During a long dry drought in ancient Israel, the prophet Elijah stayed beside the quiet Cherith Brook. Every sunrise and sunset, God sent shiny black ravens swooping down through the canyon carrying fresh bread and food right to Elijah's hands! Elijah looked up at the birds and prayed gratefully: \"Thank you, Lord—even the wild ravens remember your kindness to the hungry!\"",
                    speakerNote = "Maya giggles: \"Imagine waking up and having friendly ravens deliver warm breakfast right by a creek!\""
                ),
                StoryScene(
                    heading = "Chapter 2: The Widow's Never-Empty Flour Jar",
                    narration = "When the brook finally dried up, Elijah traveled to Zarephath and met a poor widow gathering two sticks to bake her very last tiny cake for herself and her young son. Elijah said kindly: \"Do not be afraid! Share a small piece with a weary traveler, for God promises your jar of flour and jug of oil will not run empty until the rains return.\" Trusting God, the widow shared generously—and morning after morning, fresh flour and golden oil miraculously refilled her kitchen jars!",
                    speakerNote = "Saint Juan Diego notes: \"When we share even a little bit with love, God stretches our kindness farther than we can imagine!\""
                ),
                StoryScene(
                    heading = "Chapter 3: Fire & Rain on Mount Carmel",
                    narration = "Standing bravely on green Mount Carmel before hundreds of onlookers who had forgotten the Living God, Elijah rebuilt the broken stone altar with twelve stones and poured jars of water over the wood. Then he prayed simply: \"Lord, God of Abraham, Isaac, and Israel, show this people today that you are faithful and turning their hearts back to love!\" Instantly a bright beam from heaven lit the altar, and soon a small cloud—no bigger than a child's hand—rose from the sea and brought cool, life-giving rain over the parched farms.",
                    speakerNote = "Mateo says in awe: \"Even a tiny cloud the size of a hand can bring rain to a whole thirsty valley!\""
                ),
                StoryScene(
                    heading = "Chapter 4: Tired in the Desert & an Angel's Hearth Cake",
                    narration = "Yet even brave prophets sometimes feel exhausted and discouraged! Walking far into the desert, Elijah sat under a shady broom tree and sighed that he was too tired to go on. As he napped, a gentle Angel tapped his shoulder beside a warm loaf baked on hot stones and a cool jar of water. Archangel Raphael smiles remembering that moment: \"Get up and eat, dear friend, for the journey ahead needs your strength!\" How should we care for ourselves or a friend who feels overwhelmed?",
                    speakerNote = "Lumi the Cherub says kindly: \"Rest, a warm meal, and a kind friend are some of God's favorite ways to heal a tired heart!\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Take a calm rest, drink water, and ask God for fresh peace",
                            response = "Elijah rests peacefully under the shade and wakes up strong enough to climb Mount Horeb!",
                            virtueAwarded = "Peaceful Trust"
                        ),
                        StoryChoice(
                            label = "Check on someone who looks weary and share a comforting snack",
                            response = "Just like the desert angel, a simple snack and gentle listening brighten their whole day!",
                            virtueAwarded = "Gentle Helper"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 5: Not in the Earthquake, but in the Whisper",
                    narration = "High on Mount Horeb, Elijah stood at the mouth of a cave waiting for God. First came a howling wind that cracked boulders—but God was not in the wind. Next came a rumbling earthquake, then a blazing fire—yet God was not in the noise. At last came a soft, gentle, loving whisper of stillness. Elijah wrapped his cloak around his shoulders, stepped quietly forward, and heard God's tender voice sending him back with renewed hope.",
                    speakerNote = "Saint Juan Diego whispers: \"God does not shout over our noise—when we grow quiet and breathe calmly, we can hear God's gentle peace!\""
                )
            ),
            familyDiscussionQuestion = "When life feels loud or busy, what quiet place helps you pause and listen for God's gentle whisper?"
        ),
        InteractiveKidsStory(
            id = "kids_road_to_emmaus_full",
            title = "The Surprise Walk on the Road to Emmaus",
            subtitle = "Two sad friends discover the Risen Jesus walking beside them at sunset",
            ageTag = "Ages 5–12",
            virtueFocus = "Hospitality & Hope",
            scriptureOrSaintRef = "Luke 24:13–35",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: Heavy Footsteps on Sunday Afternoon",
                    narration = "On the afternoon of the very first Easter Sunday, two discouraged disciples—Cleopas and his companion—walked slowly along the seven-mile hillside road from Jerusalem toward the village of Emmaus. Their shoulders sagged because they thought they had lost their beloved teacher Jesus forever. Cleopas sighed: \"We had hoped he was the one who would bring healing to everyone, and now our hearts feel so heavy.\"",
                    speakerNote = "Amara says gently: \"It's okay to feel sad when something hurts—and look who is about to catch up with them on the path!\""
                ),
                StoryScene(
                    heading = "Chapter 2: A Kind Stranger Joins the Journey",
                    narration = "As the golden afternoon light stretched across the wildflowers, a warm, peaceful Traveler fell into step right beside them. It was the Risen Jesus himself, though their tear-filled eyes didn't recognize him yet! Jesus asked kindly: \"What are you talking about so earnestly as you walk along looking so downcast?\" He listened patiently without rushing while they poured out every single worry in their hearts.",
                    speakerNote = "Saint Juan Diego smiles: \"Jesus never scolds us when we feel sad—first he walks beside us and listens carefully!\""
                ),
                StoryScene(
                    heading = "Chapter 3: Hearts Burning Like Warm Lanterns",
                    narration = "Step by step along the curving path, Jesus opened the ancient Scriptures—starting from Moses and the Psalms and Isaiah—explaining how God's love turns even the darkest Friday into Easter sunrise. As Jesus spoke, the heavy clouds lifted from the two friends' hearts and a warm, cozy glow began to shine inside them!",
                    speakerNote = "Mateo says: \"Like when a campfire warms your cold hands on a chilly evening!\""
                ),
                StoryScene(
                    heading = "Chapter 4: 'Stay With Us, For Evening Is Near'",
                    narration = "When they reached the stone cottages of Emmaus, the sun dipped low in orange and violet streaks. Jesus looked as though he would walk farther down the road. What should Cleopas and his friend do for their kind walking companion?",
                    speakerNote = "Maya raises her hand: \"Hospitality is always the best choice!\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Invite the Traveler warmly inside for supper and rest",
                            response = "Cleopas smiles warmly: 'Stay with us, friend, for it is nearly evening and the day is almost over!' Jesus happily steps inside their home!",
                            virtueAwarded = "Welcoming Host"
                        ),
                        StoryChoice(
                            label = "Set out the freshest loaf of bread and cool spring water",
                            response = "Their simple village table turns into the most unforgettable supper in history!",
                            virtueAwarded = "Joyful Hospitality"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 5: Known in the Breaking of the Bread",
                    narration = "Seated around the lamplit table, Jesus picked up the warm loaf, looked toward heaven, blessed it, broke it, and handed it to them. Instantly their eyes opened wide! Cleopas gasped: \"It's Jesus—he is truly alive!\" Even though Jesus vanished from sight, they jumped up with glowing joy and ran all seven miles back to Jerusalem under the stars to tell every friend: \"Were not our hearts burning within us while he talked with us on the road?\"",
                    speakerNote = "Aria the Seraph sings: \"Every time we welcome a guest and share bread with love, Jesus is right there at our table!\""
                )
            ),
            familyDiscussionQuestion = "How can we make visitors, new classmates, or neighbors feel warmly welcomed at our table this week?"
        ),
        InteractiveKidsStory(
            id = "kids_esther_courage_full",
            title = "Queen Esther's Brave Voice for Her People",
            subtitle = "Choosing courage and kindness 'for such a time as this'",
            ageTag = "Ages 6–12",
            virtueFocus = "Courage & Justice",
            scriptureOrSaintRef = "Book of Esther 2–8",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: A Kind Orphan Girl in Susa",
                    narration = "Far away in the marble city of Susa in Persia lived a young Jewish girl named Hadassah—also called Esther, meaning 'Star.' After her parents passed away, her wise older cousin Mordecai raised her as his own daughter, teaching her to pray every morning, treat servants with respect, and never forget who she was. When she was chosen as queen, everyone in the palace admired her gentleness and humility.",
                    speakerNote = "Amara says: \"A crown didn't make Esther proud—her kindness made her shine like a real star!\""
                ),
                StoryScene(
                    heading = "Chapter 2: A Cruel Plot Against Innocent Families",
                    narration = "Soon a proud, jealous royal advisor named Haman grew furious because Mordecai bowed only to God. Haman tricked the king into signing a terrible decree threatening every Jewish family across the empire! Outside the palace gate, Mordecai wept and sent an urgent message to Queen Esther begging her to speak to the king on behalf of her people.",
                    speakerNote = "Saint Juan Diego says solemnly: \"Sometimes standing up for innocent neighbors feels scary, even inside a grand palace.\""
                ),
                StoryScene(
                    heading = "Chapter 3: 'For Such a Time as This'",
                    narration = "Esther's heart pounded fast because ancient palace law forbade anyone—even the queen—from entering the king's throne room uninvited! Mordecai sent back wise words that echoed through history: \"Who knows whether you have come to this royal place for such a time as this?\" Queen Esther took a deep breath and answered bravely: \"Gather all the people in Susa to pray and fast with me for three days; then I will walk before the king!\"",
                    speakerNote = "Archangel Michael nods with honor: \"Real courage isn't having zero butterflies in your tummy—it's praying and doing what is right anyway!\""
                ),
                StoryScene(
                    heading = "Chapter 4: Stepping Into the Golden Throne Room",
                    narration = "After three days of heartfelt prayer, Esther dressed in her royal robes and stepped calmly across the marble courtyard. The king saw her gentle poise, smiled warmly, and extended his golden scepter to welcome her! Rather than shouting angrily, how should Queen Esther share the truth wisely?",
                    speakerNote = "Lumi the Cherub whispers: \"Wisdom and calm truth win hearts far better than yelling!\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Invite the king to a peaceful banquet and speak truth with calm grace",
                            response = "The king listens closely as Esther explains Haman's unfair plot with crystal-clear honesty and compassion!",
                            virtueAwarded = "Wise Peacemaker"
                        ),
                        StoryChoice(
                            label = "Plead lovingly for the safety of every family and child",
                            response = "Esther's sincere love moves the king's heart immediately to protect every single innocent home!",
                            virtueAwarded = "Defender of the Vulnerable"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 5: Joy, Feasting & Sharing Gifts (Purim)",
                    narration = "The king overturned the unfair decree, sent swift messengers on horseback across all 127 provinces, and turned sorrow into singing! Families celebrated with sweet pastries, joyful music, and baskets of food shared with the poor—a joyful festival still celebrated as Purim today. Queen Esther smiled: \"When God places us somewhere special, it is always so we can protect and bless others!\"",
                    speakerNote = "Saint Juan Diego smiles: \"You don't need a golden crown to be like Esther—speaking up kindly for someone being teased makes you a hero today!\""
                )
            ),
            familyDiscussionQuestion = "When have you seen someone stand up kindly for a friend or classmate who needed help?"
        ),
        InteractiveKidsStory(
            id = "kids_ruth_loyalty_full",
            title = "Ruth & Naomi: Golden Fields of Loyal Love",
            subtitle = "A heartwarming story of family loyalty, kindness to immigrants, and harvest blessings",
            ageTag = "Ages 5–12",
            virtueFocus = "Family Loyalty & Kindness",
            scriptureOrSaintRef = "Book of Ruth 1–4",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: Two Brave Women on a Dusty Road",
                    narration = "When famine left Naomi far from her homeland of Bethlehem without her husband or sons, she prepared to walk the long, lonely road back home. Gently she urged her young Moabite daughter-in-law Ruth to return to her own family where life would be easier. But Ruth loved Naomi too deeply to let her travel alone!",
                    speakerNote = "Maya says warmly: \"True family love sticks together even when the road gets bumpy!\""
                ),
                StoryScene(
                    heading = "Chapter 2: Ruth's Unbreakable Promise",
                    narration = "Hugging Naomi tightly beneath the morning sky, Ruth spoke one of the most beautiful promises in the whole Bible: \"Please do not ask me to leave you! Wherever you go, I will go; wherever you live, I will live. Your people shall be my people, and your God shall be my God!\" With tears of gratitude, Naomi held Ruth's hand and the two set off together toward Bethlehem just as the golden barley harvest began.",
                    speakerNote = "Holy Mother Mary smiles in our hearts: \"What a shining melody of faithful friendship!\""
                ),
                StoryScene(
                    heading = "Chapter 3: Gleaning Barley in Boaz's Generous Field",
                    narration = "Arriving in Bethlehem with empty baskets, Ruth worked hard under the warm sun gathering leftover stalks of grain—a special Bible rule God gave so poor neighbors and newcomers would always have food. The owner of the field, a kindhearted man named Boaz, noticed Ruth's hardworking care for Naomi. Boaz called to his workers: \"Make sure Ruth is safe, give her cool water whenever she is thirsty, and pull extra bundles of golden barley out on purpose so her basket overflows!\"",
                    speakerNote = "Mateo cheers: \"Boaz didn't just follow the minimum rule—he went way above and beyond to be generous!\""
                ),
                StoryScene(
                    heading = "Chapter 4: Coming Home With Overflowing Kindness",
                    narration = "That evening Ruth carried home a huge bundle of freshly threshed barley—nearly thirty pounds of grain—plus leftover lunch she had saved especially for Naomi! How can we echo Ruth and Boaz's kindness in our own neighborhood?",
                    speakerNote = "Saint Juan Diego smiles: \"Notice how kindness in one field blessed an entire town!\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Help an older family member or grandparent with chores gladly",
                            response = "Just like Ruth caring for Naomi, joyful helping makes elders feel treasured and strong!",
                            virtueAwarded = "Loyal Helper"
                        ),
                        StoryChoice(
                            label = "Welcome a newcomer at school or church just like Boaz welcomed Ruth",
                            response = "A friendly smile and shared seat turn a nervous newcomer into a happy friend!",
                            virtueAwarded = "Warm Welcomer"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 5: A Joyful Baby & King David's Family Tree",
                    narration = "Boaz and Ruth were soon married amidst joyful blessings from the whole town of Bethlehem, and when baby Obed was born, Grandmother Naomi cradled him with beaming tears of joy! Amazingly, Ruth—a faithful newcomer from another country—became the great-grandmother of King David and an honored ancestor of Jesus himself!",
                    speakerNote = "Aria the Seraph sings: \"In God's big family tree, loyal love welcomes people from every nation on Earth!\""
                )
            ),
            familyDiscussionQuestion = "Who in your family or neighborhood could use a loyal friend like Ruth or a generous helper like Boaz this week?"
        ),
        InteractiveKidsStory(
            id = "kids_joseph_forgives_full",
            title = "Joseph's Colorful Coat & Forgiving His Brothers",
            subtitle = "How patience, wisdom, and mercy turned betrayal into food for a hungry world",
            ageTag = "Ages 6–12",
            virtueFocus = "Patience & Forgiveness",
            scriptureOrSaintRef = "Genesis 37–45",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: A Rainbow Coat & Jealous Hearts",
                    narration = "Young Joseph lived in the green tents of Canaan as one of twelve brothers. His father Jacob gifted him a stunning, richly woven coat of many colors. Sadly, Joseph's older brothers let jealousy grow in their hearts like prickly weeds, and one terrible day they tore off his coat and sold him to traveling merchants bound for faraway Egypt.",
                    speakerNote = "Saint Juan Diego says gently: \"Jealousy hurts everyone—yet even in the darkest pit, God never abandoned Joseph for a single second.\""
                ),
                StoryScene(
                    heading = "Chapter 2: Faithful Even in Hard Places",
                    narration = "Far from his father and home, Joseph was even thrown unfairly into an Egyptian prison for doing the right thing! Yet instead of growing bitter, Joseph noticed when fellow prisoners looked worried and kindly listened to their dreams. Trusting God's wisdom, he stayed honest, gentle, and helpful right where he was.",
                    speakerNote = "Lumi the Cherub whispers: \"Doing good when nobody is watching builds a golden heart!\""
                ),
                StoryScene(
                    heading = "Chapter 3: Wise Storehouses for Seven Lean Years",
                    narration = "When Pharaoh had two puzzling dreams about seven plump cows and seven thin cows, Joseph was called to the palace. Humbly giving all credit to God, Joseph explained: \"Seven years of rich harvests are coming, followed by seven years of fierce famine! Store extra grain in every city now so no child in Egypt or neighboring lands will starve!\" Pharaoh was amazed and put Joseph in charge of saving the whole region.",
                    speakerNote = "Mateo says: \"Preparing wisely ahead of time saved thousands and thousands of families!\""
                ),
                StoryScene(
                    heading = "Chapter 4: Familiar Faces at the Grain Gate",
                    narration = "Years later, when hunger reached Canaan, ten travel-worn men bowed before Egypt's governor asking to buy grain. Joseph's heart leaped—they were his own brothers! They did not recognize him in his royal Egyptian robes. Now Joseph held all the power. What should he choose?",
                    speakerNote = "Maya holds her breath: \"Will he get even, or will he show God's bigger mercy?\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Forgive his brothers wholeheartedly and fill their sacks with grain",
                            response = "Tears of healing pour down Joseph's cheeks as he chooses mercy over revenge!",
                            virtueAwarded = "Merciful Heart"
                        ),
                        StoryChoice(
                            label = "Ask tenderly about his elderly father Jacob and baby brother Benjamin",
                            response = "Joseph's love for his whole family shines brighter than any palace gold!",
                            virtueAwarded = "Family Healer"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 5: 'I Am Joseph Your Brother!'",
                    narration = "Unable to hold back his love any longer, Joseph wept joyfully and cried out: \"I am Joseph, your brother! Do not be afraid or angry with yourselves—what was meant to harm me, God turned into good to save many lives!\" He hugged every single brother tightly, sent wagons to bring his elderly father Jacob safely to Egypt, and healed his family forever.",
                    speakerNote = "Saint Juan Diego smiles: \"Forgiveness breaks the chain of hurt and turns old pain into new hope!\""
                )
            ),
            familyDiscussionQuestion = "What does it mean that God can bring something good even out of a really hard day?"
        ),
        InteractiveKidsStory(
            id = "kids_joan_of_arc_full",
            title = "Saint Joan of Arc: The Brave Shepherd Girl of Peace",
            subtitle = "How a fearless young teenager listened to heaven and stood up for truth",
            ageTag = "Ages 6–12",
            virtueFocus = "Truth & Courage",
            scriptureOrSaintRef = "France • 1412–1431",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: Listening to Bells in Domrémy",
                    narration = "In a quiet green French village called Domrémy, young Joan loved tending sheep, helping sick neighbors, and listening to the parish church bells chime across the hills. Her country was exhausted by nearly a hundred years of fighting, and Joan prayed every evening that families could live in peace again.",
                    speakerNote = "Amara says: \"Joan was just a regular kid helping her parents—she didn't even know how to read yet!\""
                ),
                StoryScene(
                    heading = "Chapter 2: Archangel Michael's Radiant Call",
                    narration = "One sunlit afternoon in her father's garden, a gentle golden light filled the trees. Archangel Michael appeared beside St. Catherine and St. Margaret and spoke clearly: \"Joan, be a good, kind child, keep praying, and do not be afraid—God is calling you to bring courage and peace to your suffering homeland!\" Joan replied humbly: \"I am only a poor girl who cannot even ride a warhorse!\" Yet Archangel Michael smiled: \"God himself will guide you.\"",
                    speakerNote = "Archangel Michael says warmly: \"Heaven never looks at how small you feel—heaven looks at how willing your heart is!\""
                ),
                StoryScene(
                    heading = "Chapter 3: A White Banner Instead of Revenge",
                    narration = "At seventeen, Joan wore bright armor—not to hurt anyone, for she insisted on carrying a white banner painted with lilies and the holy names 'Jesus' and 'Mary.' Before entering battle, she wrote polite letters begging both armies to make peace first! Her joyful faith lifted the spirits of weary families in Orléans, who welcomed her with cheers and ringing bells.",
                    speakerNote = "Mateo says: \"That's amazing—she always prayed for peace first and treated even wounded enemies with care!\""
                ),
                StoryScene(
                    heading = "Chapter 4: Calm Honesty Under Tough Questions",
                    narration = "Later captured by unfair enemies and questioned for months by sixty stern judges, nineteen-year-old Joan had no lawyer to help her. Yet she never lost her calm honesty! When asked if she felt afraid, how did Joan stay strong?",
                    speakerNote = "Saint Juan Diego nods proudly: \"Truth shines brightest when we stay calm and respectful!\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Answer every question truthfully and trust God's grace",
                            response = "Joan answered with such clear wisdom that even the courtroom scribes marveled at her peaceful courage!",
                            virtueAwarded = "Truthful Witness"
                        ),
                        StoryChoice(
                            label = "Pray softly for courage and forgive those who treated her unfairly",
                            response = "Even in her hardest hour, Joan whispered the gentle name of Jesus with unshakable peace!",
                            virtueAwarded = "Fearless Heart"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 5: Forever a Shining Beacon of Conscience",
                    narration = "Though her earthly life ended young, everyone soon recognized Joan's innocence and holiness. Today statues and stained glass windows all over the world honor Saint Joan of Arc—reminding boys and girls everywhere that young voices filled with truth and kindness can change history!",
                    speakerNote = "Maya cheers: \"You are never too young to do something brave and kind for God!\""
                )
            ),
            familyDiscussionQuestion = "What is one brave, honest choice you can make this week even if other people are doing the opposite?"
        ),
        InteractiveKidsStory(
            id = "kids_kolbe_love_full",
            title = "Saint Maximilian Kolbe: The Two Crowns of Love",
            subtitle = "A true modern hero who gave everything to save a father for his family",
            ageTag = "Ages 7–12",
            virtueFocus = "Selfless Love",
            scriptureOrSaintRef = "Poland & Japan • 1894–1941",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: A Curious Boy & Two Shining Crowns",
                    narration = "In a cozy Polish town, little Raymond Kolbe was full of energy, curiosity, and big ideas—he loved math, stars, and even sketched designs for future space rockets! One day while praying at church, he dreamed of Holy Mother Mary holding two glowing crowns: a white crown of purity and a red crown of brave love. Mary asked kindly: \"Which crown would you like, Raymond?\" Little Raymond looked up with sparkling eyes and answered: \"I want both, Mother!\"",
                    speakerNote = "Mateo smiles: \"A saint who loved rockets and science AND loved Jesus with all his heart—so cool!\""
                ),
                StoryScene(
                    heading = "Chapter 2: Printing Kindness & Traveling to Japan",
                    narration = "Growing up to become Father Maximilian, he founded a joyful Franciscan community where brothers printed friendly magazines of hope and even sailed all the way to Nagasaki, Japan! There he built a peaceful monastery on a hillside, respected Japanese customs, and shared warm smiles and good news with neighbors of every faith.",
                    speakerNote = "Saint Juan Diego says: \"He built his Japanese monastery on the sheltered side of a mountain—and years later it stayed standing to shelter people in need!\""
                ),
                StoryScene(
                    heading = "Chapter 3: Opening the Doors to Neighbors in Danger",
                    narration = "When a terrible war swept over Poland, Father Maximilian refused to hide away safely. He opened his monastery doors wide to shelter more than two thousand displaced refugees—including many Jewish families—sharing every blanket, bowl of soup, and warm room until soldiers arrested him and sent him to a harsh prison camp.",
                    speakerNote = "Maya whispers: \"Real love opens doors when other people are afraid.\""
                ),
                StoryScene(
                    heading = "Chapter 4: Stepping Forward for a Father",
                    narration = "Inside the bleak camp, a prisoner named Franciszek cried out in heartbreak for his wife and children at home. Watching quietly from the line, Father Maximilian felt Jesus's words in his heart: 'No one has greater love than to lay down one's life for one's friends.' What did Father Maximilian do?",
                    speakerNote = "Aria the Seraph whispers softly: \"Listen to one of the bravest moments in human history.\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Step calmly forward and volunteer to take the father's place",
                            response = "Father Maximilian spoke clearly: 'Let me go instead—he has a wife and children waiting for him!' The father was spared!",
                            virtueAwarded = "Heroic Charity"
                        ),
                        StoryChoice(
                            label = "Lead songs and prayers so nobody in the dark cell feels alone",
                            response = "Sweet hymns to Mary floated out of the cell, replacing fear with heavenly peace!",
                            virtueAwarded = "Light in Darkness"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 5: A Family Reunited & Love That Never Dies",
                    narration = "Franciszek survived the war, returned home to his family, and spent the rest of his life telling children everywhere about the gentle priest who saved him. Saint Maximilian Kolbe's favorite motto shines forever: \"Hatred is not a creative force—only love creates!\"",
                    speakerNote = "Saint Juan Diego concludes: \"Every time we put someone else first—even sharing the best seat or toy—we live a spark of St. Maximilian's heroic love!\""
                )
            ),
            familyDiscussionQuestion = "What is a small, everyday way you can put a brother, sister, or friend first today?"
        ),
        InteractiveKidsStory(
            id = "kids_bakhita_freedom_full",
            title = "Saint Josephine Bakhita: The Radiant Smile of Freedom",
            subtitle = "How a gentle girl from Sudan became a shining witness of forgiveness and joy",
            ageTag = "Ages 6–12",
            virtueFocus = "Dignity & Forgiveness",
            scriptureOrSaintRef = "Sudan & Italy • 1869–1947",
            scenes = listOf(
                StoryScene(
                    heading = "Chapter 1: Sunlit Skies in Darfur, Sudan",
                    narration = "In a warm, joyful village in Darfur, Sudan, a happy little girl loved chasing butterflies with her twin sister and gazing at the glowing stars overhead. She wondered in awe: \"Who painted the bright sun, the silver moon, and the tall acacia trees? Whoever made them must be so good and strong—I want to meet him one day!\"",
                    speakerNote = "Amara smiles: \"Even before she ever heard a Bible story, Bakhita could see God's love shining in nature!\""
                ),
                StoryScene(
                    heading = "Chapter 2: Courage Through Hardship",
                    narration = "Sadly, cruel men stole her far away from her family and forced her into slavery, giving her the name 'Bakhita.' Through years of loneliness and harsh treatment, Bakhita kept a quiet spark of dignity deep inside her heart that nobody could ever take away.",
                    speakerNote = "Saint Juan Diego says gently: \"Every single child on Earth is precious to God, and slavery or cruelty is always wrong.\""
                ),
                StoryScene(
                    heading = "Chapter 3: Meeting the Good Master in Venice",
                    narration = "Eventually brought across the sea to Venice, Italy, Bakhita stayed with the gentle Canossian Sisters. One morning a sister showed her a small wooden cross and told her about Jesus—the Creator of the sun and stars who loved her so much he suffered to set hearts free. Bakhita kissed the cross with joyful tears and whispered: \"At last I know the name of the Good Master I was looking for under the Sudanese stars!\"",
                    speakerNote = "Maya says warmly: \"She realized God had been loving her and walking beside her the whole time!\""
                ),
                StoryScene(
                    heading = "Chapter 4: Standing Up for Freedom & Choosing Kindness",
                    narration = "When her former owner tried to force her back into slavery, brave Bakhita stood calmly before the Italian judge, who declared: \"In this land, nobody can own another human being—Josephine Bakhita is free!\" Free at last, how did Sister Bakhita spend the next fifty years of her life?",
                    speakerNote = "Lumi the Cherub flutters happily: \"Freedom tastes sweetest when we use it to love others!\"",
                    choices = listOf(
                        StoryChoice(
                            label = "Welcome every child at the convent door with a warm smile and candy",
                            response = "Town children affectionately called her 'Our Little Brown Mother' because her smile felt like sunshine!",
                            virtueAwarded = "Joyful Welcome"
                        ),
                        StoryChoice(
                            label = "Cook warm meals, mend clothes, and pray for every suffering person",
                            response = "She turned every simple kitchen task into a cheerful love song to Jesus!",
                            virtueAwarded = "Humble Service"
                        )
                    )
                ),
                StoryScene(
                    heading = "Chapter 5: The Secret of Unstoppable Peace",
                    narration = "Before she went to heaven at age seventy-eight, Saint Josephine Bakhita left every child this golden advice: \"Be good, love the Lord, pray for those who do not yet know him—what a great grace it is to know God!\" Today she watches over children across Africa, Europe, and the entire world.",
                    speakerNote = "Saint Juan Diego smiles: \"Like St. Bakhita, let's treat every person with respect, freedom, and a welcoming smile!\""
                )
            ),
            familyDiscussionQuestion = "Why did all the children in Italy love visiting Sister Bakhita at the doorway, and how can our smile brighten someone's day?"
        )
    )

    // -------------------------------------------------------------------------
    // 10 BRAND-NEW FULL-LENGTH (5 SCENES EACH) DIALOGUE-RICH KIDS STORIES (ES)
    // -------------------------------------------------------------------------
    val expandedKidsStoriesEs: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_prodigal_son_full",
            title = "El Abrazo del Padre (El Hijo Pródigo)",
            subtitle = "Una historia completa de 5 capítulos sobre perdón y amor incondicional",
            ageTag = "Edades 5–12",
            virtueFocus = "Perdón y Bienvenida",
            scriptureOrSaintRef = "Lucas 15:11–32",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Un Deseo Impaciente en la Granja",
                    narration = "Hace mucho tiempo en Galilea, niños y familias se sentaron cerca de Jesús bajo los olivos. Jesús comenzó a contar la historia de un padre muy cariñoso y sus dos hijos. Una mañana, el hijo menor se sintió impaciente y le dijo: «Padre, dame ahora mismo mi parte de la herencia; quiero conocer las luces de la ciudad lejana». Aunque el padre sintió tristeza, como el amor verdadero nunca obliga a nadie, le entregó su parte y lo vio marchar por el camino.",
                    speakerNote = "San Juan Diego susurra: «Mira cómo el padre se quedó junto a la cerca mirando el horizonte, esperando siempre el regreso de su hijo»."
                ),
                StoryScene(
                    heading = "Capítulo 2: Luces Brillantes y Bolsillos Vacíos",
                    narration = "Al principio, la ciudad lejana parecía llena de música, fiestas y amigos nuevos. El muchacho gastó todo sin pensar en el mañana. De pronto llegó una gran escasez y todos aquellos amigos desaparecieron. Con hambre y frío, encontró trabajo cuidando cerdos en un campo lodoso, sintiéndose más solo que nunca.",
                    speakerNote = "Mateo dice suavemente: «¡Qué triste! Pensó que alejarse lo haría feliz, pero descubrió cuánto extrañaba el cariño de su casa»."
                ),
                StoryScene(
                    heading = "Capítulo 3: Recordando el Calor del Hogar",
                    narration = "Sentado bajo el cielo gris, recordó la cocina tibia de su padre donde nunca faltaba pan fresco. Se levantó, sacudió el polvo de su ropa y comenzó el largo camino de regreso ensayando sus palabras: «Padre, me equivoqué ante el cielo y ante ti; solo déjame ayudarte como un trabajador más». ¿Qué debe guiar su corazón al llegar?",
                    speakerNote = "Maya lo anima: «¡Decir 'lo siento' con sinceridad requiere mucha valentía!».",
                    choices = listOf(
                        StoryChoice(
                            label = "Seguir caminando a casa con humildad y sinceridad",
                            response = "Aunque le tiemblan las rodillas, confía más en la bondad de su padre que en su propio miedo.",
                            virtueAwarded = "Valentía Honesta"
                        ),
                        StoryChoice(
                            label = "Hacer una oración pidiendo valor para pedir perdón",
                            response = "Una brisa suave seca sus lágrimas mientras su Ángel de la Guarda lo acompaña hasta la puerta.",
                            virtueAwarded = "Oración Humilde"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 4: El Padre Corre Colina Abajo",
                    narration = "Cuando el hijo era apenas un puntito a lo lejos, el padre lo reconoció de inmediato porque jamás había dejado de mirar el camino. ¡Corrió con todas sus fuerzas colina abajo, lo abrazó con ternura y besó su frente! Antes de que terminara su disculpa, el padre exclamó alegre: «¡Rápido! Traigan el mejor manto, pongan un anillo en su dedo y sandalias en sus pies; mi hijo que estaba perdido ha vuelto a casa».",
                    speakerNote = "Aria el Serafín canta feliz: «¡Así de rápido corre Dios a abrazarnos cada vez que volvemos con el corazón arrepentido!»."
                ),
                StoryScene(
                    heading = "Capítulo 5: Música, Misericordia y el Hermano Mayor",
                    narration = "Pronto la música llenó la colina. El hermano mayor llegó del campo molesto por no haber recibido una fiesta igual. El padre salió con cariño a abrazarlo también y le dijo: «Hijo querido, tú siempre estás conmigo y todo lo mío es tuyo. Entra a celebrar, porque tu hermano volvió sano y salvo». Jesús sonrió a todos y enseñó: «Así ama nuestro Padre del cielo a cada hijo: siempre con los brazos abiertos».",
                    speakerNote = "San Juan Diego concluye: «Ningún error es más grande que el abrazo de Dios, y nosotros también podemos perdonar con alegría»."
                )
            ),
            familyDiscussionQuestion = "¿Por qué corrió el padre a abrazar a su hijo antes de que terminara de disculparse?"
        ),
        InteractiveKidsStory(
            id = "kids_pentecost_fire_full",
            title = "Pentecostés: Viento, Llamas y Todos los Idiomas",
            subtitle = "Cómo el Espíritu Santo llenó de valentía y unidad a los amigos de Jesús",
            ageTag = "Edades 5–12",
            virtueFocus = "Valentía y Unidad",
            scriptureOrSaintRef = "Hechos 2:1–41",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Orando Juntos en el Cenáculo",
                    narration = "Cincuenta días después de la Pascua, los discípulos y la Virgen María oraban reunidos en el Cenáculo de Jerusalén. Todavía sentían algo de miedo detrás de la puerta cerrada, pero recordaban la promesa de Jesús: «Permanezcan unidos en oración; pronto les enviaré al Espíritu Santo que llenará sus corazones de paz y fuerza». María rezaba salmos serenamente junto a cada amigo.",
                    speakerNote = "Amara susurra: «Esperar cuesta menos cuando rezamos unidos junto a Madre María»."
                ),
                StoryScene(
                    heading = "Capítulo 2: Un Viento Celestial y Llamas Doradas",
                    narration = "De repente, en la mañana de Pentecostés, un viento fuerte y refrescante bajó del cielo llenando toda la casa. Suaves lenguas de luz dorada se posaron con dulzura sobre María y cada discípulo sin quemar ni un solo cabello, encendiendo un gozo inmenso en sus corazones.",
                    speakerNote = "Lumi el Querubín celebra: «¡Ese fuego del cielo era puro amor, valentía y alegría!»."
                ),
                StoryScene(
                    heading = "Capítulo 3: Todos los Idiomas del Mundo se Entienden",
                    narration = "El miedo desapareció por completo. Pedro abrió las ventanas y salieron al patio lleno de visitantes de África, Egipto, Roma, Grecia y Persia. Al escucharlos alabar a Dios, una viajera de Egipto exclamó asombrada: «¡Pero si hablan en mi propio idioma natal!». Y un peregrino de Roma respondió: «¡Yo también entiendo sus cantos de amor en mi lengua!».",
                    speakerNote = "San Juan Diego sonríe: «¡El Espíritu Santo honra cada idioma, cultura y acento de la Tierra!»."
                ),
                StoryScene(
                    heading = "Capítulo 4: El Valiente Mensaje de Pedro",
                    narration = "Pedro, que semanas antes había tenido miedo, habló con serenidad y gozo ante la multitud: «¡Amigos de todas las naciones, la promesa de amor de Dios es para ustedes, para sus hijos y para todos!». ¿Cómo celebró la alegre nueva comunidad?",
                    speakerNote = "El Arcángel Gabriel aplaude: «¡Mira cómo el Espíritu Santo convierte el miedo en valentía!».",
                    choices = listOf(
                        StoryChoice(
                            label = "Compartir el pan para que nadie pase hambre",
                            response = "Las familias colocan panes, higos y aceitunas en grandes mesas donde todos son bienvenidos.",
                            virtueAwarded = "Mesa Generosa"
                        ),
                        StoryChoice(
                            label = "Cantar canciones de paz en muchos idiomas juntos",
                            response = "Todas las voces se unen en un solo coro alegre de la gran familia de Dios.",
                            virtueAwarded = "Constructor de Puentes"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 5: El Nacimiento de una Familia Universal",
                    narration = "Tres mil personas recibieron la Buena Noticia ese mismo día. Desde entonces compartieron sus bienes, cuidaron a los necesitados y llevaron la luz de Cristo por el mundo. La Virgen María sonrió con ternura y dijo: «Donde sopla el Espíritu Santo, caen los muros y los desconocidos se vuelven hermanos».",
                    speakerNote = "San Juan Diego concluye: «Cuando te sientas tímido para hacer el bien, susurra: ¡Ven, Espíritu Santo, dame tu paz!»."
                )
            ),
            familyDiscussionQuestion = "¿En qué otros idiomas del mundo te gustaría aprender a decir 'hola' y 'paz'?"
        ),
        InteractiveKidsStory(
            id = "kids_elijah_carmel_full",
            title = "Elías, los Cuervos y el Susurro de Dios",
            subtitle = "Descubriendo que Dios cuida de nosotros y habla en el silencio suave",
            ageTag = "Edades 6–12",
            virtueFocus = "Confianza y Escucha",
            scriptureOrSaintRef = "1 Reyes 17–19",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Cuervos Mensajeros junto al Arroyo",
                    narration = "Durante una gran sequía, el profeta Elías descansaba junto al arroyo de Querit. Cada mañana y cada atardecer, Dios enviaba cuervos amistosos que bajaban suavemente llevándole pan fresco. Elías miró al cielo agradecido y oró: «¡Gracias, Señor, hasta las aves del cielo colaboran con tu bondad!».",
                    speakerNote = "Maya ríe alegre: «¡Imagina despertar y que unos cuervos amables te traigan el desayuno!»."
                ),
                StoryScene(
                    heading = "Capítulo 2: La Tinaja de Harina que Nunca se Agotó",
                    narration = "Luego Elías conoció a una viuda humilde en Sarepta que apenas tenía un puñadito de harina para ella y su hijo. Elías le dijo con ternura: «No tengas miedo; comparte un trocito de pan y Dios promete que tu harina y tu aceite no se acabarán hasta que vuelva la lluvia». Ella compartió con fe, y día tras día sus vasijas amanecieron llenas.",
                    speakerNote = "San Juan Diego recuerda: «Cuando compartimos con amor, Dios multiplica nuestra generosidad»."
                ),
                StoryScene(
                    heading = "Capítulo 3: Fuego y Lluvia en el Monte Carmelo",
                    narration = "En el Monte Carmelo, Elías reconstruyó el altar con doce piedras y oró con sencillez: «Señor, muestra hoy a tu pueblo cuánto los amas para que vuelvan a ti». Una luz descendió del cielo y pronto una nubecita del tamaño de la mano de un niño trajo lluvia fresca a toda la tierra sedienta.",
                    speakerNote = "Mateo dice asombrado: «¡Una pequeña nube de esperanza puede refrescar todo un valle!»."
                ),
                StoryScene(
                    heading = "Capítulo 4: El Ángel y el Pan Tibio en el Desierto",
                    narration = "Incluso los profetas valientes a veces se cansan. Sentado bajo un arbusto en el desierto, Elías se quedó dormido agotado. Un Ángel bondadoso le tocó el hombro junto a un pan tibio y agua fresca diciendo: «Levántate y come, amigo, porque aún te espera un hermoso camino». ¿Qué ayuda cuando alguien se siente cansado?",
                    speakerNote = "Lumi el Querubín susurra: «Descansar, comer bien y escuchar con cariño sana el corazón».",
                    choices = listOf(
                        StoryChoice(
                            label = "Descansar en calma y pedir fuerzas nuevas a Dios",
                            response = "Elías recobra sus fuerzas y camina sereno hasta la montaña sagrada.",
                            virtueAwarded = "Descanso Confiado"
                        ),
                        StoryChoice(
                            label = "Compartir una merienda y palabras amables con un amigo cansado",
                            response = "Como el ángel del desierto, un gesto sencillo devuelve la sonrisa al instante.",
                            virtueAwarded = "Amigo Compasivo"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 5: Dios Habla en una Brisa Suave",
                    narration = "En el Monte Horeb pasó un viento huracanado, luego un temblor y un fuego intenso, pero Dios no estaba en el estruendo. Al fin llegó el susurro de una brisa suave y silenciosa. Elías cubrió su rostro con respeto y escuchó la voz tierna de Dios llenándolo de paz nueva.",
                    speakerNote = "San Juan Diego susurra: «Cuando calmamos el ruido interior, escuchamos el susurro amoroso de Dios»."
                )
            ),
            familyDiscussionQuestion = "¿Qué lugar tranquilo te ayuda a respirar en calma y escuchar a Dios?"
        ),
        InteractiveKidsStory(
            id = "kids_road_to_emmaus_full",
            title = "El Paseo Sorpresa en el Camino a Emaús",
            subtitle = "Dos amigos tristes descubren a Jesús resucitado caminando a su lado",
            ageTag = "Edades 5–12",
            virtueFocus = "Hospitalidad y Esperanza",
            scriptureOrSaintRef = "Lucas 24:13–35",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Pasos Tristes al Atardecer",
                    narration = "La tarde del primer Domingo de Pascua, Cleofás y su compañero caminaban cabizbajos hacia el pueblo de Emaús. Sus corazones dolían porque creían haber perdido a su querido Maestro Jesús. Cleofás suspiró: «Teníamos tanta esperanza, y ahora nos sentimos perdidos».",
                    speakerNote = "Amara dice suavemente: «Está bien llorar cuando algo duele... ¡y mira quién se acerca por el camino!»."
                ),
                StoryScene(
                    heading = "Capítulo 2: Un Viajero Bondadoso se Une al Camino",
                    narration = "Mientras el sol pintaba de oro las colinas, un Viajero sereno comenzó a caminar a su lado. Era Jesús resucitado, aunque sus ojos empañados aún no lo reconocían. Jesús preguntó con calidez: «¿De qué conversan tan tristes por el camino?». Y los escuchó con paciencia sin interrumpirlos.",
                    speakerNote = "San Juan Diego sonríe: «Jesús nunca nos regaña por estar tristes; primero camina a nuestro lado y nos escucha»."
                ),
                StoryScene(
                    heading = "Capítulo 3: Corazones Encendidos como Linternas",
                    narration = "Paso a paso, Jesús les explicó las Escrituras desde Moisés y los Salmos hasta los profetas, mostrando cómo el amor de Dios vence toda tristeza. Mientras hablaba, una calidez luminosa comenzó a arder en sus corazones.",
                    speakerNote = "Mateo comenta: «¡Como el calorcito de una fogata en una tarde fresca!»."
                ),
                StoryScene(
                    heading = "Capítulo 4: «Quédate con Nosotros»",
                    narration = "Al llegar a las casitas de Emaús, ya caía la noche. Jesús hizo ademán de seguir adelante. ¿Qué debían hacer Cleofás y su amigo?",
                    speakerNote = "Maya levanta la mano: «¡Invitarlo a cenar es la mejor idea!».",
                    choices = listOf(
                        StoryChoice(
                            label = "Invitar con cariño al Viajero a quedarse a cenar",
                            response = "Cleofás le dijo: «Quédate con nosotros, amigo, porque ya atardece». ¡Jesús entró feliz a su hogar!",
                            virtueAwarded = "Hogar Acogedor"
                        ),
                        StoryChoice(
                            label = "Servir pan fresco y agua limpia en la mesa familiar",
                            response = "Su sencilla cena se convirtió en el momento más inolvidable de sus vidas.",
                            virtueAwarded = "Hospitalidad Alegre"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 5: Reconocido al Partir el Pan",
                    narration = "Sentado a la mesa, Jesús tomó el pan, dio gracias al cielo, lo partió y se lo entregó. ¡Al instante sus ojos se abrieron! Cleofás exclamó emocionado: «¡Es Jesús, está vivo!». Aunque desapareció de su vista, corrieron alegres bajo las estrellas de regreso a Jerusalén para contar a todos que el Señor vive.",
                    speakerNote = "Aria el Serafín canta: «¡Cada vez que compartimos el pan con amor, Jesús se sienta a nuestra mesa!»."
                )
            ),
            familyDiscussionQuestion = "¿Cómo podemos hacer que una visita o un nuevo compañero se sienta felizmente bienvenido?"
        ),
        InteractiveKidsStory(
            id = "kids_esther_courage_full",
            title = "La Valiente Voz de la Reina Ester",
            subtitle = "Elegir la valentía y la justicia «para un momento como este»",
            ageTag = "Edades 6–12",
            virtueFocus = "Valentía y Justicia",
            scriptureOrSaintRef = "Libro de Ester 2–8",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Una Joven Bondadosa en Susa",
                    narration = "En la ciudad de Susa vivía una joven llamada Ester, que significa 'Estrella'. Su primo mayor Mardoqueo la cuidó como a una hija, enseñándole a orar, respetar a todos y nunca olvidar sus raíces. Al ser elegida reina, brilló por su sencillez y amabilidad.",
                    speakerNote = "Amara dice: «¡Su corona no la volvió orgullosa; su bondad la hacía brillar como una estrella!»."
                ),
                StoryScene(
                    heading = "Capítulo 2: Un Plan Injusto contra Familias Inocentes",
                    narration = "Un consejero envidioso llamado Amán engañó al rey para firmar un decreto injusto contra el pueblo de Ester. Mardoqueo envió un mensaje urgente pidiendo a la reina que hablara ante el rey para salvar a miles de familias.",
                    speakerNote = "San Juan Diego dice: «Defender a los inocentes a veces da miedo, incluso desde un palacio»."
                ),
                StoryScene(
                    heading = "Capítulo 3: «Para un Momento como Este»",
                    narration = "Nadie podía entrar al salón del trono sin permiso, pero Mardoqueo le recordó con sabiduría: «¿Quién sabe si has llegado a ser reina precisamente para un momento como este?». La reina Ester respondió con firmeza: «Reúnan a todo el pueblo a orar conmigo tres días, y luego entraré a hablar con el rey».",
                    speakerNote = "El Arcángel Miguel sonríe: «La verdadera valentía es orar y hacer el bien incluso con mariposas en el estómago»."
                ),
                StoryScene(
                    heading = "Capítulo 4: Hablando Verdad con Serenidad",
                    narration = "Tras tres días de oración, Ester entró serena y el rey la acogió extendiendo su cetro dorado. ¿Cómo debía compartir la verdad sabiamente?",
                    speakerNote = "Lumi el Querubín susurra: «La verdad serena y respetuosa abre puertas que el enojo cierra».",
                    choices = listOf(
                        StoryChoice(
                            label = "Invitar al rey a un banquete tranquilo y explicar la verdad con calma",
                            response = "El rey escucha atentamente y descubre la injusticia con total claridad.",
                            virtueAwarded = "Sabia Pacificadora"
                        ),
                        StoryChoice(
                            label = "Pedir con amor la protección de todas las familias y niños",
                            response = "La compasión sincera de Ester conmueve al rey para proteger cada hogar.",
                            virtueAwarded = "Defensora Valiente"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 5: Alegría y Regalos Compartidos",
                    narration = "El rey protegió a todas las familias y la tristeza se transformó en cantos y canastas de comida compartidas con los pobres. La reina Ester sonrió: «Cuando Dios nos regala una oportunidad, es siempre para bendecir y cuidar a los demás».",
                    speakerNote = "San Juan Diego concluye: «No necesitas una corona para ser como Ester: defender a alguien con respeto te hace héroe hoy»."
                )
            ),
            familyDiscussionQuestion = "¿En qué momento puedes usar tu voz con calma y valentía para ayudar a alguien?"
        ),
        InteractiveKidsStory(
            id = "kids_ruth_loyalty_full",
            title = "Rut y Noemí: Campos Dorados de Amor Fiel",
            subtitle = "Una tierna historia de lealtad familiar y hospitalidad generosa",
            ageTag = "Edades 5–12",
            virtueFocus = "Lealtad y Generosidad",
            scriptureOrSaintRef = "Libro de Rut 1–4",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Dos Mujeres Valientes en el Camino",
                    narration = "Cuando Noemí perdió a su familia y decidió regresar a Belén, pidió con cariño a su nuera Rut que volviera a casa de sus padres. Pero Rut quería demasiado a Noemí para dejarla caminar sola.",
                    speakerNote = "Maya dice con ternura: «¡El verdadero amor familiar se acompaña en las buenas y en las difíciles!»."
                ),
                StoryScene(
                    heading = "Capítulo 2: La Promesa Inolvidable de Rut",
                    narration = "Abrazando a Noemí, Rut pronunció una de las promesas más bellas de la Biblia: «No me pidas que te deje. Adonde tú vayas, yo iré; tu pueblo será mi pueblo y tu Dios será mi Dios». Y caminaron juntas hacia Belén justo al inicio de la cosecha.",
                    speakerNote = "San Juan Diego sonríe: «¡Qué hermoso ejemplo de amistad leal y respeto!»."
                ),
                StoryScene(
                    heading = "Capítulo 3: Espigas Doradas en el Campo de Booz",
                    narration = "Rut trabajó con alegría recogiendo espigas de cebada para cuidar a Noemí. Booz, el dueño bondadoso del campo, admiró su entrega y dijo a sus trabajadores: «Cuiden bien a Rut, denle agua fresca y dejen caer espigas extra a propósito para que su canasta se llene».",
                    speakerNote = "Mateo aplaude: «¡Booz fue súper generoso con una recién llegada!»."
                ),
                StoryScene(
                    heading = "Capítulo 4: Llegando a Casa con Bendiciones",
                    narration = "Esa tarde Rut volvió cargada de cebada y compartió su almuerzo con Noemí. ¿Cómo podemos imitar hoy el cariño de Rut y Booz?",
                    speakerNote = "Amara pregunta: «¿Qué gesto bonito podemos elegir hoy?».",
                    choices = listOf(
                        StoryChoice(
                            label = "Ayudar alegremente a un abuelo o familiar mayor en casa",
                            response = "Tu ayuda alegre hace sentir a los mayores muy queridos y acompañados.",
                            virtueAwarded = "Ayudante Fiel"
                        ),
                        StoryChoice(
                            label = "Recibir con una sonrisa a un niño nuevo en la escuela o parroquia",
                            response = "Un saludo amistoso convierte a un niño tímido en un gran amigo.",
                            virtueAwarded = "Anfitrión Amable"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 5: Una Familia Bendecida en Belén",
                    narration = "Booz y Rut formaron un hogar lleno de alegría y nació su bebé Obed, llenando de sonrisas a la abuela Noemí. Con el tiempo, Rut llegó a ser bisabuela del rey David y parte del árbol familiar del mismísimo Jesús.",
                    speakerNote = "Aria el Serafín canta: «¡En la familia de Dios hay lugar de honor para todos los pueblos!»."
                )
            ),
            familyDiscussionQuestion = "¿Cómo podemos demostrar lealtad y cariño a nuestros abuelos o vecinos esta semana?"
        ),
        InteractiveKidsStory(
            id = "kids_joseph_forgives_full",
            title = "José, su Túnica de Colores y el Perdón",
            subtitle = "Cómo la paciencia y la misericordia sanaron a toda una familia",
            ageTag = "Edades 6–12",
            virtueFocus = "Paciencia y Perdón",
            scriptureOrSaintRef = "Génesis 37–45",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Una Túnica Colorida y Corazones Celosos",
                    narration = "El joven José recibió de su padre Jacob una hermosa túnica tejida de muchos colores. Tristemente, sus hermanos mayores dejaron crecer los celos en su corazón y lo vendieron a mercaderes rumbo a Egipto.",
                    speakerNote = "San Juan Diego dice: «Los celos dañan, pero Dios nunca soltó la mano de José»."
                ),
                StoryScene(
                    heading = "Capítulo 2: Fiel Incluso en los Días Difíciles",
                    narration = "Lejos de casa e incluso encerrado injustamente en prisión, José eligió seguir siendo honrado, amable y servicial, escuchando los sueños de quienes lo rodeaban con la sabiduría que Dios le daba.",
                    speakerNote = "Lumi el Querubín dice: «Hacer el bien aunque nadie mire construye un corazón de oro»."
                ),
                StoryScene(
                    heading = "Capítulo 3: Graneros Sabios para Salvar Familias",
                    narration = "Al interpretar los sueños del Faraón, José explicó con humildad: «Vendrán siete años de cosechas abundantes y siete años de hambre; guardemos grano ahora para que ningún niño pase necesidad». El Faraón lo nombró encargado de cuidar a todo el país.",
                    speakerNote = "Mateo dice: «¡Su sabiduría salvó a miles y miles de familias!»."
                ),
                StoryScene(
                    heading = "Capítulo 4: Rostros Conocidos frente al Granero",
                    narration = "Años después llegaron diez hombres desde Canaán buscando alimento: ¡eran sus propios hermanos, que no lo reconocieron! José podía vengarse o perdonar. ¿Qué eligió?",
                    speakerNote = "Maya espera emocionada: «¡Mira el poder del perdón!».",
                    choices = listOf(
                        StoryChoice(
                            label = "Perdonar de corazón y llenar sus costales de alimento",
                            response = "Lágrimas de sanación brotan de los ojos de José al elegir la misericordia.",
                            virtueAwarded = "Corazón Misericordioso"
                        ),
                        StoryChoice(
                            label = "Preguntar con ternura por su papá anciano y su hermano pequeño",
                            response = "El amor familiar de José brilla más que todo el oro de Egipto.",
                            virtueAwarded = "Sanador de Familias"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 5: «¡Soy José, su Hermano!»",
                    narration = "Sin poder contener su cariño, José los abrazó llorando de alegría y dijo: «¡Soy José, su hermano! No teman; lo que parecía daño, Dios lo transformó en bien para salvar muchas vidas». Y llevó a su padre y a toda su familia a vivir unidos en paz.",
                    speakerNote = "San Juan Diego sonríe: «¡El perdón rompe las cadenas del rencor y trae paz nueva!»."
                )
            ),
            familyDiscussionQuestion = "¿Cómo nos ayuda recordar que Dios puede sacar algo bueno incluso de un día difícil?"
        ),
        InteractiveKidsStory(
            id = "kids_joan_of_arc_full",
            title = "Santa Juana de Arco: La Joven Valiente de la Paz",
            subtitle = "Cómo una pastora sencilla escuchó al cielo y defendió la verdad",
            ageTag = "Edades 6–12",
            virtueFocus = "Verdad y Valentía",
            scriptureOrSaintRef = "Francia • 1412–1431",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Campanas en la Aldea de Domrémy",
                    narration = "En una verde aldea francesa, la joven Juana cuidaba ovejas, ayudaba a los enfermos y amaba escuchar las campanas de la iglesia mientras rezaba por la paz de su tierra cansada de la guerra.",
                    speakerNote = "Amara dice: «¡Juana era una niña sencilla que ayudaba a sus padres cada día!»."
                ),
                StoryScene(
                    heading = "Capítulo 2: El Llamado Luminoso del Arcángel Miguel",
                    narration = "Una tarde soleada, el Arcángel Miguel se le apareció rodeado de luz y le dijo con dulzura: «Juana, sé buena, ora siempre y no temas: Dios te llama a llevar esperanza y paz a tu pueblo». Juana respondió humilde: «Soy solo una joven sencilla», pero el cielo le aseguró que Dios caminaría con ella.",
                    speakerNote = "El Arcángel Miguel anima: «¡Dios no mira tu tamaño, sino la generosidad de tu corazón!»."
                ),
                StoryScene(
                    heading = "Capítulo 3: Un Estandarte Blanco de Paz",
                    narration = "A los diecisiete años, Juana llevó un estandarte blanco con lirios y los nombres de Jesús y María, pidiendo primero la paz antes de cualquier enfrentamiento y cuidando con compasión a los heridos.",
                    speakerNote = "Mateo dice: «¡Ella nunca hirió a nadie y siempre buscó proteger a las familias!»."
                ),
                StoryScene(
                    heading = "Capítulo 4: Verdad Serena ante Pruebas Difíciles",
                    narration = "Enfrentando preguntas muy difíciles en un juicio injusto sin abogados, Juana mantuvo una calma admirable. ¿Cómo se sostuvo fuerte?",
                    speakerNote = "San Juan Diego asiente: «La sinceridad tranquila vence al miedo».",
                    choices = listOf(
                        StoryChoice(
                            label = "Responder siempre con verdad limpia y confiar en Dios",
                            response = "Su sabiduría clara dejó asombrados incluso a los jueces más severos.",
                            virtueAwarded = "Testigo de la Verdad"
                        ),
                        StoryChoice(
                            label = "Orar con paz y perdonar a quienes fueron injustos",
                            response = "Hasta el último instante, Juana confió serenamente en el nombre de Jesús.",
                            virtueAwarded = "Corazón Valiente"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 5: Faro de Conciencia para Jóvenes",
                    narration = "Su inocencia y santidad fueron reconocidas en todo el mundo. Hoy Santa Juana de Arco recuerda a niñas y niños que nunca se es demasiado joven para defender la verdad con amor.",
                    speakerNote = "Maya celebra: «¡Una voz joven llena de verdad puede iluminar el mundo!»."
                )
            ),
            familyDiscussionQuestion = "¿Qué decisión honesta y valiente puedes tomar esta semana?"
        ),
        InteractiveKidsStory(
            id = "kids_kolbe_love_full",
            title = "San Maximiliano Kolbe: Las Dos Coronas de Amor",
            subtitle = "Un héroe moderno que entregó su vida para salvar a un papá",
            ageTag = "Edades 7–12",
            virtueFocus = "Amor Generoso",
            scriptureOrSaintRef = "Polonia y Japón • 1894–1941",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Un Niño Curioso y Dos Coronas",
                    narration = "El pequeño Raimundo Kolbe amaba las estrellas, las matemáticas y soñaba con cohetes espaciales. Un día soñó con la Virgen María ofreciéndole dos coronas: una blanca de pureza y una roja de valentía. María preguntó: «¿Cuál deseas?». Y el niño respondió con entusiasmo: «¡Quiero las dos, Madre!».",
                    speakerNote = "Mateo sonríe: «¡Un santo científico y lleno de amor por Jesús y María!»."
                ),
                StoryScene(
                    heading = "Capítulo 2: Mensajero de Paz en Polonia y Japón",
                    narration = "Ya sacerdote franciscano, el padre Maximiliano imprimió revistas de esperanza y viajó hasta Nagasaki, Japón, donde respetó con cariño la cultura local y construyó un monasterio de paz.",
                    speakerNote = "San Juan Diego cuenta: «Años después, aquel monasterio en la colina refugió a muchas familias necesitadas»."
                ),
                StoryScene(
                    heading = "Capítulo 3: Puertas Abiertas para los Perseguidos",
                    narration = "Cuando estalló la guerra en Polonia, el padre Maximiliano abrió las puertas de su comunidad para proteger a más de dos mil refugiados, compartiendo pan y abrigo hasta ser arrestado.",
                    speakerNote = "Maya susurra: «El amor verdadero abre puertas cuando otros tienen miedo»."
                ),
                StoryScene(
                    heading = "Capítulo 4: Un Paso al Frente por un Padre de Familia",
                    narration = "En el duro campo de prisión, un papá llamado Franciszek lloró por su esposa e hijos. Recordando a Jesús, ¿qué hizo el padre Maximiliano?",
                    speakerNote = "Aria el Serafín susurra: «Escucha uno de los gestos de amor más grandes de la historia».",
                    choices = listOf(
                        StoryChoice(
                            label = "Ofrecerse voluntariamente para ocupar el lugar del papá",
                            response = "El padre Maximiliano dijo sereno: «Déjenme ir en su lugar; él tiene esposa e hijos». ¡Aquel papá se salvó!",
                            virtueAwarded = "Caridad Heroica"
                        ),
                        StoryChoice(
                            label = "Cantar himnos de paz para consolar a sus compañeros",
                            response = "Dulces cantos a María llenaron de esperanza incluso el lugar más oscuro.",
                            virtueAwarded = "Luz en la Oscuridad"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 5: «Solo el Amor Construye»",
                    narration = "Franciszek sobrevivió y volvió con su familia contando siempre la bondad de su amigo sacerdote. San Maximiliano nos dejó su frase luminosa: «El odio no crea nada; ¡solo el amor construye!».",
                    speakerNote = "San Juan Diego concluye: «Cada vez que pones a otro primero, brilla una chispa del amor de San Maximiliano»."
                )
            ),
            familyDiscussionQuestion = "¿De qué manera sencilla puedes poner hoy a un hermano o amigo primero?"
        ),
        InteractiveKidsStory(
            id = "kids_bakhita_freedom_full",
            title = "Santa Josefina Bakhita: La Sonrisa de la Libertad",
            subtitle = "Cómo una niña de Sudán se convirtió en testigo luminoso de perdón y alegría",
            ageTag = "Edades 6–12",
            virtueFocus = "Dignidad y Perdón",
            scriptureOrSaintRef = "Sudán e Italia • 1869–1947",
            scenes = listOf(
                StoryScene(
                    heading = "Capítulo 1: Cielos Estrellados en Darfur",
                    narration = "En una aldea alegre de Sudán, una niña miraba asombrada el sol, la luna y las estrellas preguntándose: «¿Quién pintó un cielo tan hermoso? ¡Algún día quiero conocer a ese Creador tan bueno!».",
                    speakerNote = "Amara sonríe: «¡Desde pequeñita descubrió la huella de Dios en la naturaleza!»."
                ),
                StoryScene(
                    heading = "Capítulo 2: Dignidad Firme en Medio de la Prueba",
                    narration = "A pesar de ser raptada injustamente de su hogar y sufrir largos años de esclavitud bajo el nombre de Bakhita, guardó en su corazón una nobleza y dulzura que ninguna crueldad pudo apagar.",
                    speakerNote = "San Juan Diego afirma: «Todo niño en la Tierra tiene una dignidad sagrada que nadie puede quitar»."
                ),
                StoryScene(
                    heading = "Capítulo 3: Conociendo al Buen Señor en Venecia",
                    narration = "Al llegar a Venecia con las bondadosas Hermanas Canosianas, miró un crucifijo y comprendió cuánto la amaba Jesús. Con lágrimas de alegría susurró: «¡Al fin conozco el nombre del Buen Señor que buscaba bajo las estrellas de Sudán!».",
                    speakerNote = "Maya dice emocionada: «¡Descubrió que Dios la había acompañado con amor todo el tiempo!»."
                ),
                StoryScene(
                    heading = "Capítulo 4: Libre para Amar y Servir",
                    narration = "Un tribunal italiano la declaró completamente libre. ¿Cómo eligió vivir sus siguientes cincuenta años la hermana Bakhita?",
                    speakerNote = "Lumi el Querubín sonríe: «La libertad brilla más cuando sirve con alegría».",
                    choices = listOf(
                        StoryChoice(
                            label = "Recibir a cada niño en la puerta del convento con una gran sonrisa",
                            response = "Los niños del pueblo la llamaban cariñosamente 'Nuestra Madrecita Morena' por su ternura.",
                            virtueAwarded = "Sonrisa Acogedora"
                        ),
                        StoryChoice(
                            label = "Cocinar, coser y orar alegremente por quienes sufren en el mundo",
                            response = "Cada tarea humilde se volvió una canción alegre de gratitud a Jesús.",
                            virtueAwarded = "Servicio Humilde"
                        )
                    )
                ),
                StoryScene(
                    heading = "Capítulo 5: Un Mensaje de Paz para el Mundo",
                    narration = "Santa Josefina Bakhita nos dejó este dulce consejo: «Sean buenos, amen al Señor y oren por todos». Hoy inspira a niños de África, América, Europa y el mundo entero a celebrar la libertad y el respeto mutuo.",
                    speakerNote = "San Juan Diego concluye: «¡Regalemos hoy una sonrisa luminosa como Santa Bakhita!»."
                )
            ),
            familyDiscussionQuestion = "¿Cómo podemos ayudar a que cada persona a nuestro alrededor se sienta respetada y querida?"
        )
    )

    // -------------------------------------------------------------------------
    // 6 BRAND-NEW FULL-LENGTH (5 SCENES EACH) CLASSICAL BIBLE & MARTYR STORIES
    // -------------------------------------------------------------------------
    val expandedClassicalBibleStories: List<ClassicalAnimatedStory> = listOf(
        ClassicalAnimatedStory(
            id = "story_prodigal_embrace",
            titleEn = "The Return of the Prodigal Son",
            titleEs = "El Regreso del Hijo Pródigo",
            subtitleEn = "A 5-scene Rembrandt-inspired meditation on homecoming and boundless mercy",
            subtitleEs = "Meditación de 5 escenas inspirada en Rembrandt sobre el perdón sin límites",
            artworkRes = R.drawable.img_story_prodigal_son_embrace,
            classicalReferenceEn = "Inspired by Rembrandt van Rijn's The Return of the Prodigal Son (c. 1669, Hermitage) & Murillo's Seville Charity Cycle",
            classicalReferenceEs = "Inspirada en El Regreso del Hijo Pródigo de Rembrandt (c. 1669) y el ciclo de la misericordia de Murillo",
            museumUrl = "https://www.hermitagemuseum.org/wps/portal/hermitage/digital-collection/01.+paintings/43425",
            museumLabelEn = "Explore Rembrandt's Prodigal Son",
            museumLabelEs = "Explorar El Hijo Pródigo de Rembrandt",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "I. The Departure Into a Distant Country",
                    headingEs = "I. La Partida hacia Tierras Lejanas",
                    narrationEn = "Surrounded by tax collectors, skeptics, and weary villagers, Jesus told the most tender parable in all of Scripture. A younger son asked for his inheritance early and walked down the sunlit orchard lane chasing independence. The father stood silently by the stone archway, grieving yet refusing to coerce love, keeping his eyes fixed on the horizon for the day his child would come home.",
                    narrationEs = "Rodeado de aldeanos cansados y buscadores, Jesús narró la parábola más tierna del Evangelio. El hijo menor pidió su herencia y se marchó buscando independencia, mientras su padre permanecía junto al umbral mirando el horizonte con amor paciente.",
                    scriptureRef = "Luke 15:11–13",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "II. Famine & Awakening in the Mud",
                    headingEs = "II. Hambre y Despertar en la Soledad",
                    narrationEn = "When wealth vanished and a bitter famine struck, the young man found himself alone tending swine in a foreign field. In the silence of his hunger, memory stirred like dawn. He whispered to himself: \"How many of my father's hired servants have bread enough and to spare, while I perish here! I will arise and go to my father, and I will say to him: Father, I have sinned against heaven and before you.\"",
                    narrationEs = "Al llegar la escasez y perderlo todo, el joven se halló solo cuidando cerdos. En medio de su hambre despertó la memoria del hogar y susurró: «Me levantaré e iré a mi padre, y le diré: Padre, he pecado contra el cielo y contra ti».",
                    scriptureRef = "Luke 15:14–19",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "III. The Father Runs With Open Arms",
                    headingEs = "III. El Padre Corre con los Brazos Abiertos",
                    narrationEn = "While the tattered boy was still a long way off, his father saw him, felt his heart overflow with compassion, and ran down the dusty hillside to embrace him. Rembrandt famously painted the father's two hands resting gently upon his kneeling son's shoulders—one strong and protective, one tender and maternal. The father cried out joyfully: \"Bring quickly the best robe, put a ring on his hand, and sandals on his feet!\"",
                    narrationEs = "Cuando aún estaba lejos, su padre lo vio, se conmovió profundamente y corrió a abrazarlo. Rembrandt pintó las manos del padre reposando sobre los hombros de su hijo arrodillado con ternura infinita. El padre exclamó con gozo: «¡Traigan el mejor manto, pongan un anillo en su mano y sandalias en sus pies!».",
                    scriptureRef = "Luke 15:20–24",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "IV. Stepping Out to the Older Brother",
                    headingEs = "IV. Saliendo al Encuentro del Hermano Mayor",
                    narrationEn = "Hearing harps and dancing from the courtyard, the dutiful older son grew bitter and refused to step inside. Yet the father loved him with the very same tireless grace—walking out into the dusk to plead gently: \"Son, you are always with me, and all that is mine is yours. It was fitting to celebrate and be glad, for this your brother was lost and is found!\"",
                    narrationEs = "Al oír la música, el hermano mayor se molestó y no quiso entrar. El padre salió con la misma ternura al anochecer para invitarlo: «Hijo, tú siempre estás conmigo y todo lo mío es tuyo; convenía alegrarnos porque tu hermano estaba perdido y ha sido hallado».",
                    scriptureRef = "Luke 15:25–32",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "V. The Open Banquet of Unconditional Grace",
                    headingEs = "V. El Banquete Abierto de la Gracia",
                    narrationEn = "Jesus leaves the ending of the story open on purpose—inviting every listener, whether wandering far away or feeling quietly resentful at home, to step inside the warm lamplight of mercy. No road is too long and no failure is too heavy to return to the Father's embrace.",
                    narrationEs = "Jesús deja abierto el final de la parábola invitando a cada corazón—ya sea quien se alejó o quien guarda resentimiento—a entrar en la luz cálida de la misericordia. Ningún camino es demasiado largo para volver al abrazo del Padre.",
                    scriptureRef = "Luke 15:31–32 • Psalm 103:8",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_pentecost_upper_room",
            titleEn = "Pentecost in the Upper Room",
            titleEs = "Pentecostés en el Cenáculo",
            subtitleEn = "The Holy Spirit unites Mary, the Apostles, and every language on Earth",
            subtitleEs = "El Espíritu Santo une a María, los Apóstoles y todas las lenguas de la Tierra",
            artworkRes = R.drawable.img_story_pentecost_upper_room,
            classicalReferenceEn = "Inspired by El Greco's Pentecost (c. 1600, Prado) & Titian's Descent of the Holy Spirit (Venice)",
            classicalReferenceEs = "Inspirada en Pentecostés de El Greco (c. 1600, Museo del Prado) y Tiziano",
            museumUrl = "https://www.museodelprado.es/en/the-collection/art-work/pentecost/3e12f13c-092c-40a2-991a-03d007f57f7f",
            museumLabelEn = "Explore El Greco's Pentecost at the Prado",
            museumLabelEs = "Explorar Pentecostés de El Greco (Museo del Prado)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "I. Nine Days of Prayer With Mary",
                    headingEs = "I. Nueve Días de Oración con María",
                    narrationEn = "Following the Ascension, the Apostles, women disciples, and Holy Mother Mary gathered in the Upper Room of Jerusalem for nine days of united prayer—the very first Novena in Christian history. Remembering the fear of Good Friday, they leaned on Jesus's promise: \"You will receive power when the Holy Spirit comes upon you, and you will be my witnesses to the ends of the earth.\"",
                    narrationEs = "Tras la Ascensión, los Apóstoles, las discípulas y la Virgen María oraron unidos durante nueve días en el Cenáculo—la primera novena de la historia—confiando en la promesa de Jesús: «Recibirán la fuerza del Espíritu Santo y serán mis testigos hasta los confines de la tierra».",
                    scriptureRef = "Acts 1:8–14",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "II. Mighty Wind & Tongues of Living Fire",
                    headingEs = "II. Viento Impetuoso y Lenguas de Fuego",
                    narrationEn = "When the feast of Pentecost arrived, a sudden roar like a mighty rushing wind filled the entire house, and luminous tongues as of golden fire rested gently over every single head—men and women alike. Fear dissolved into fearless joy as the Breath of God rekindled their hearts.",
                    narrationEs = "Al llegar Pentecostés, un estruendo como de viento impetuoso llenó toda la casa y lenguas luminosas de fuego reposaron sobre cada uno—hombres y mujeres por igual—, disolviendo todo temor en gozo valiente.",
                    scriptureRef = "Acts 2:1–4",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "III. Healing the Babel of Divided Nations",
                    headingEs = "III. Sanando la División entre los Pueblos",
                    narrationEn = "Pouring out into the sunlit streets of Jerusalem, the disciples praised God before pilgrims from Parthia, Egypt, Libya, Rome, Crete, and Arabia. Astonished voices rang out across the square: \"Look! Each of us hears them declaring the mighty works of God in our own native language!\" Pentecost reversed the ancient confusion of Babel—revealing a universal Church that treasures every culture.",
                    narrationEs = "Al salir a las calles de Jerusalén, peregrinos de Egipto, Libia, Roma, Creta y Arabia exclamaron asombrados: «¡Cada uno los oye proclamar las maravillas de Dios en su propia lengua materna!». Pentecostés sanó la división de Babel revelando una Iglesia universal que abraza cada cultura.",
                    scriptureRef = "Acts 2:5–12",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "IV. St. Peter Proclaims Mercy for All",
                    headingEs = "IV. San Pedro Proclama la Misericordia",
                    narrationEn = "Stepping forward with newfound clarity, St. Peter quoted the prophet Joel and declared: \"God pours out his Spirit upon sons and daughters, young and old alike! Turn your hearts toward Christ, and receive the gift of the Holy Spirit—for this promise belongs to you, your children, and everyone far off.\"",
                    narrationEs = "Con nueva claridad, San Pedro citó al profeta Joel y proclamó: «¡Dios derrama su Espíritu sobre hijos e hijas, jóvenes y ancianos por igual! Abran su corazón a Cristo y reciban el don del Espíritu Santo».",
                    scriptureRef = "Acts 2:17–39",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "V. One Heart, Shared Bread & Living Peace",
                    headingEs = "V. Un Solo Corazón y Pan Compartido",
                    narrationEn = "That afternoon, thousands joined the joyful fellowship—devoting themselves to teaching, breaking bread in homes, praying together, and ensuring no widow or poor neighbor lacked daily food. Holy Mother Mary whispered: \"Come, Holy Spirit, renew the face of the earth through every loving family.\"",
                    narrationEs = "Aquella tarde miles se unieron en comunión fraterna, compartiendo el pan en sus hogares, orando juntos y cuidando a los más pobres. La Virgen María susurró: «Ven, Espíritu Santo, y renueva la faz de la tierra en cada familia».",
                    scriptureRef = "Acts 2:42–47",
                    speakerHint = "MARY",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_road_to_emmaus",
            titleEn = "The Walk & Supper at Emmaus",
            titleEs = "El Camino y la Cena de Emaús",
            subtitleEn = "Caravaggio's luminous discovery of the Risen Christ in the breaking of bread",
            subtitleEs = "El luminoso encuentro con Cristo resucitado al partir el pan",
            artworkRes = R.drawable.img_classical_good_shepherd_1798037955611,
            classicalReferenceEn = "Inspired by Caravaggio's Supper at Emmaus (1601, National Gallery London) & Rembrandt's Emmaus (1648, Louvre)",
            classicalReferenceEs = "Inspirada en La Cena de Emaús de Caravaggio (1601) y Rembrandt (1648, Louvre)",
            museumUrl = "https://www.nationalgallery.org.uk/paintings/michelangelo-merisi-da-caravaggio-the-supper-at-emmaus",
            museumLabelEn = "Explore Caravaggio's Supper at Emmaus",
            museumLabelEs = "Explorar La Cena de Emaús de Caravaggio",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "I. Grief Along the Evening Road",
                    headingEs = "I. Duelo en el Camino del Atardecer",
                    narrationEn = "Walking seven miles west of Jerusalem on Easter afternoon, Cleopas and his companion spoke in hushed, broken voices. Every hope they had cherished seemed buried behind a stone. Yet right beside their grief, an unrecognized Companion fell gently into step and asked: \"What are these words you are exchanging as you walk along looking sad?\"",
                    narrationEs = "Caminando hacia Emaús la tarde de Pascua, Cleofás y su compañero hablaban con el corazón roto. A su lado comenzó a caminar un Viajero que preguntó con ternura: «¿De qué conversan tan tristes por el camino?».",
                    scriptureRef = "Luke 24:13–18",
                    speakerHint = "JESUS",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "II. Scripture Kindles Warmth in the Heart",
                    headingEs = "II. Las Escrituras Encienden el Corazón",
                    narrationEn = "Beginning with Moses, the Psalms, and all the Prophets, Jesus wove every thread of suffering and redemption into a single tapestry of love. Shadows lengthened over the hills, yet hope quietly reignited within their chests like embers fanned into flame.",
                    narrationEs = "Comenzando por Moisés, los Salmos y los Profetas, Jesús fue tejiendo toda la Escritura en un tapiz de amor redentor, encendiendo nuevamente la esperanza en sus corazones.",
                    scriptureRef = "Luke 24:25–27",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "III. 'Stay With Us, Lord'",
                    headingEs = "III. «Quédate con Nosotros, Señor»",
                    narrationEn = "At the doorway of Emmaus, they urged the Traveler earnestly: \"Stay with us, for it is nearly evening and the day is far spent.\" That simple plea of hospitality—inviting the stranger to the table—became one of the Church's most beloved evening prayers.",
                    narrationEs = "Al llegar a la puerta de Emaús le insistieron: «Quédate con nosotros, porque ya atardece y el día declina». Aquella súplica hospitalaria se convirtió en una de las oraciones vespertinas más queridas de la Iglesia.",
                    scriptureRef = "Luke 24:28–29",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "IV. Eyes Opened at the Breaking of Bread",
                    headingEs = "IV. Ojos Abiertos al Partir el Pan",
                    narrationEn = "Reclining at their wooden table, Jesus took the loaf, blessed it, broke it, and gave it to them—and instantly recognition blazed across their faces! Caravaggio captured the breathless astonishment in their outstretched hands as they realized death itself had been defeated by love.",
                    narrationEs = "A la mesa, Jesús tomó el pan, lo bendijo, lo partió y se lo dio, y sus ojos se abrieron al instante reconociendo al Señor vivo que había vencido a la muerte por amor.",
                    scriptureRef = "Luke 24:30–31",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "V. Running Back Under Starlight With Joy",
                    headingEs = "V. Regresando con Alegría bajo las Estrellas",
                    narrationEn = "Forgetting fatigue and nightfall, they hurried back to Jerusalem whispering to each other: \"Were not our hearts burning within us while he spoke on the road?\" Whenever we listen to Scripture and share bread in charity, the Risen Christ walks beside us still.",
                    narrationEs = "Olvidando el cansancio, volvieron a Jerusalén exclamando: «¿No ardía nuestro corazón mientras nos hablaba en el camino?». Cada vez que compartimos la Palabra y el pan con amor, Cristo resucitado camina con nosotros.",
                    scriptureRef = "Luke 24:32–35",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_elijah_mount_carmel",
            titleEn = "Elijah on Mount Carmel & Mount Horeb",
            titleEs = "Elías en el Monte Carmelo y el Horeb",
            subtitleEn = "From heavenly fire to God's gentle whisper in the silence",
            subtitleEs = "Del fuego celestial al susurro suave de Dios en el silencio",
            artworkRes = R.drawable.img_classical_calming_storm_1798037956329,
            classicalReferenceEn = "Inspired by Carmelite Sacred Art & Giovanni Battista Piazzetta's Prophet Elijah",
            classicalReferenceEs = "Inspirada en el arte sagrado carmelita y el Profeta Elías de Piazzetta",
            museumUrl = "https://www.metmuseum.org/art/collection/search#!?q=Elijah",
            museumLabelEn = "Explore Sacred Art of Prophet Elijah",
            museumLabelEs = "Explorar Arte Sagrado del Profeta Elías",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "I. Providence by the Brook & at Zarephath",
                    headingEs = "I. Providencia junto al Arroyo y en Sarepta",
                    narrationEn = "During three years of devastating drought, God sustained Elijah first through wild ravens beside the Cherith Brook and then through the humble generosity of a widow in Zarephath whose flour jar never ran dry—showing that heaven cares tenderly for the poor and forgotten.",
                    narrationEs = "Durante tres años de sequía, Dios sostuvo a Elías primero con cuervos junto al arroyo y luego mediante la generosidad de una viuda humilde en Sarepta cuya tinaja de harina nunca se agotó.",
                    scriptureRef = "1 Kings 17:4–16",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "II. Twelve Stones on Mount Carmel",
                    headingEs = "II. Doce Piedras en el Monte Carmelo",
                    narrationEn = "Calling a divided nation back to covenant fidelity, Elijah rebuilt the ancient altar with twelve stones symbolizing unity and prayed calmly: \"Answer me, O Lord, so that this people may know you are turning their hearts back again!\" Fire illuminated the mountain, and soon a tiny sea-cloud brought healing rain.",
                    narrationEs = "Llamando al pueblo a la fidelidad, Elías reconstruyó el altar con doce piedras de unidad y oró: «Respóndeme, Señor, para que reconozcan que tú vuelves sus corazones hacia ti». El fuego iluminó el monte y una pequeña nube trajo lluvia sanadora.",
                    scriptureRef = "1 Kings 18:30–45",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "III. Exhaustion Beneath the Broom Tree",
                    headingEs = "III. Cansancio bajo la Retama del Desierto",
                    narrationEn = "Overwhelmed by threats and burnout, Elijah fled into the desert and wept that he had reached his limit. God answered not with rebuke, but with sleep, cool water, and warm hearth bread brought by an Angel who said gently: \"Arise and eat, else the journey will be too much for you.\"",
                    narrationEs = "Agotado por las amenazas, Elías se refugió en el desierto sintiendo que no podía más. Dios respondió con descanso, agua fresca y pan tibio traído por un Ángel que le dijo: «Levántate y come, porque el camino es largo».",
                    scriptureRef = "1 Kings 19:4–8",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "IV. The Still, Small Whisper of Presence",
                    headingEs = "IV. El Susurro de una Brisa Suave",
                    narrationEn = "At Mount Horeb, fierce wind split rocks, the earth shook, and flames leaped across the sky—yet the Lord was not in the spectacle. Then came a sheer, gentle whisper of silence. Covering his face in reverence, Elijah discovered that God draws closest in quiet prayer.",
                    narrationEs = "En el Monte Horeb pasaron vientos huracanados, terremotos y fuego, pero el Señor no estaba en el estruendo. Luego llegó el susurro de una brisa suave, revelando que Dios habita en la paz silenciosa del corazón.",
                    scriptureRef = "1 Kings 19:11–13",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "V. Renewed Mission & Passing the Mantle",
                    headingEs = "V. Misión Renovada y el Manto Compartido",
                    narrationEn = "Comforted by God's reminder that thousands of faithful souls remained unseen across the land, Elijah descended the mountain to mentor young Elisha—teaching every generation that contemplative quiet always fuels compassionate action.",
                    narrationEs = "Consolado por Dios, Elías bajó del monte para formar al joven Eliseo, enseñando a todas las generaciones que la oración silenciosa renueva la misión de servir.",
                    scriptureRef = "1 Kings 19:18–21",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_queen_esther_courage",
            titleEn = "Queen Esther: Courage for Such a Time",
            titleEs = "La Reina Ester: Valentía en la Hora Decisiva",
            subtitleEn = "Prayer, fasting, and wise advocacy that rescued an entire people",
            subtitleEs = "Oración, ayuno y sabiduría que salvaron a todo un pueblo",
            artworkRes = R.drawable.img_classical_saints_communion_1798052165971,
            classicalReferenceEn = "Inspired by Artemisia Gentileschi's Esther before Ahasuerus (c. 1630, The Met) & Tintoretto",
            classicalReferenceEs = "Inspirada en Ester ante Asuero de Artemisia Gentileschi (c. 1630, The Met)",
            museumUrl = "https://www.metmuseum.org/art/collection/search/436453",
            museumLabelEn = "Explore Gentileschi's Esther at The Met",
            museumLabelEs = "Explorar Ester de Gentileschi en The Met",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "I. A Humble Star in the Persian Court",
                    headingEs = "I. Una Estrella Humilde en la Corte Persa",
                    narrationEn = "Raised with quiet wisdom by her cousin Mordecai, young Esther entered the palace of Susa without pride or ambition—winning the trust of everyone she met through grace, dignity, and kindness.",
                    narrationEs = "Educada con sabiduría por su primo Mardoqueo, la joven Ester llegó al palacio de Susa sin orgullo, ganándose el afecto de todos por su sencillez y dignidad.",
                    scriptureRef = "Esther 2:7–17",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "II. A Shadow Over Innocent Homes",
                    headingEs = "II. Una Sombra sobre Familias Inocentes",
                    narrationEn = "When proud Haman manipulated royal law to endanger every Jewish household across the empire, Mordecai urged Esther not to stay silent behind palace walls: \"Who knows whether you have attained royalty for just such a time as this?\"",
                    narrationEs = "Cuando el orgullo de Amán puso en peligro a cada hogar inocente del imperio, Mardoqueo envió un mensaje a Ester: «¿Quién sabe si has llegado a ser reina precisamente para un momento como este?».",
                    scriptureRef = "Esther 4:13–14",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "III. Three Days of United Prayer",
                    headingEs = "III. Tres Días de Oración Unida",
                    narrationEn = "Before taking a single step, Esther called her entire community into three days of prayer and fasting, praying fervently: \"Lord, help me who am alone and have no helper but you; put eloquent, persuasive speech in my mouth before the lion!\"",
                    narrationEs = "Antes de actuar, Ester convocó tres días de oración y ayuno, suplicando: «Señor, socórreme porque no tengo más ayuda que tú; pon palabras sabias y serenas en mis labios».",
                    scriptureRef = "Esther 4:15–17 • Esther C:14–24",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "IV. Grace Before the Golden Scepter",
                    headingEs = "IV. Gracia ante el Cetro Dorado",
                    narrationEn = "Stepping peacefully into the throne room, Esther won the king's favor and exposed Haman's deception with calm, courageous clarity—pleading not for personal riches, but for the lives of her neighbors and children.",
                    narrationEs = "Entrando en paz al salón del trono, Ester obtuvo el favor del rey y reveló el engaño con claridad valiente, pidiendo no riquezas sino la vida de su pueblo.",
                    scriptureRef = "Esther 5:1–8 • Esther 7:3–6",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "V. Turning Sorrow Into Generous Celebration",
                    headingEs = "V. Transformando el Duelo en Alegría Compartida",
                    narrationEn = "Deliverance swept across all 127 provinces, turning grief into gladness and inspiring the annual tradition of sending portions of food to friends and generous gifts to the poor.",
                    narrationEs = "La salvación recorrió todas las provincias, transformando el luto en alegría y en la hermosa tradición de compartir alimentos y regalos con los más pobres.",
                    scriptureRef = "Esther 9:20–22",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        ),
        ClassicalAnimatedStory(
            id = "story_stephen_early_martyrs",
            titleEn = "St. Stephen & the Witness of the Early Martyrs",
            titleEs = "San Esteban y el Testimonio de los Primeros Mártires",
            subtitleEn = "How forgiving love conquered hostility and planted seeds of faith across the world",
            subtitleEs = "Cómo el amor perdonador venció la hostilidad y sembró fe en el mundo",
            artworkRes = R.drawable.img_saint_blessed_witnesses,
            classicalReferenceEn = "Inspired by Fra Angelico's Niccoline Chapel Frescoes (1447, Vatican) & Vittore Carpaccio's St. Stephen Cycle",
            classicalReferenceEs = "Inspirada en los frescos de Fra Angélico en el Vaticano (1447) y Vittore Carpaccio",
            museumUrl = "https://www.museivaticani.va/content/museivaticani/en/collezioni/musei/cappella-niccolina.html",
            museumLabelEn = "Explore Fra Angelico's St. Stephen Frescoes",
            museumLabelEs = "Explorar los Frescos de San Esteban (Vaticano)",
            scenes = listOf(
                ClassicalStoryScene(
                    headingEn = "I. Seven Deacons Chosen to Serve the Poor",
                    headingEs = "I. Siete Diáconos Elegidos para Servir a los Pobres",
                    narrationEn = "When the growing Jerusalem church noticed that Greek-speaking widows were being overlooked in the daily food distribution, the Apostles prayed and laid hands on seven wise, compassionate servants led by Stephen—proving that practical charity stands at the very heart of the Gospel.",
                    narrationEs = "Cuando la iglesia de Jerusalén notó que algunas viudas quedaban desatendidas en el reparto diario de pan, los Apóstoles eligieron a siete diáconos llenos de gracia encabezados por Esteban, poniendo la caridad concreta en el centro del Evangelio.",
                    scriptureRef = "Acts 6:1–7",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_LEFT_TO_RIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "II. A Face Like an Angel Before the Council",
                    headingEs = "II. Un Rostro como de Ángel ante el Consejo",
                    narrationEn = "Brought before hostile accusers, Stephen stood without anger or malice. Everyone seated in the council stared in wonder, for his face shone with the serene radiance of an angel as he recounted God's mercy from Abraham and Joseph to Moses and the Prophets.",
                    narrationEs = "Llevado ante falsos acusadores, Esteban permaneció sin ira ni rencor; todos miraron asombrados su rostro radiante como el de un ángel mientras recordaba la misericordia de Dios a lo largo de la historia.",
                    scriptureRef = "Acts 6:15 • Acts 7:1–53",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                ),
                ClassicalStoryScene(
                    headingEn = "III. Heaven Opened Over the City Gate",
                    headingEs = "III. El Cielo Abierto junto a la Puerta",
                    narrationEn = "Filled with the Holy Spirit, Stephen gazed upward and testified joyfully: \"Behold, I see the heavens opened, and the Son of Man standing at the right hand of God!\" Christ himself had risen to stand in honor and welcome his faithful witness home.",
                    narrationEs = "Lleno del Espíritu Santo, Esteban miró al cielo y testificó con gozo: «¡Veo los cielos abiertos y al Hijo del Hombre de pie a la derecha de Dios!». Cristo mismo se ponía de pie para acoger a su testigo fiel.",
                    scriptureRef = "Acts 7:55–56",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_UP_TO_LIGHT
                ),
                ClassicalStoryScene(
                    headingEn = "IV. The Prayer That Melted Saul's Heart",
                    headingEs = "IV. La Oración que Sembró la Conversión de Saulo",
                    narrationEn = "Falling to his knees as stones rained down, St. Stephen echoed Jesus on Calvary with breathtaking mercy: \"Lord Jesus, receive my spirit—Lord, do not hold this sin against them!\" Guarding the cloaks nearby stood young Saul of Tarsus; as St. Augustine later wrote, if Stephen had not prayed, the Church would never have received St. Paul.",
                    narrationEs = "Arrodillado mientras caían las piedras, San Esteban repitió la misericordia de Jesús en la cruz: «Señor Jesús, recibe mi espíritu; ¡Señor, no les tomes en cuenta este pecado!». Junto a los mantos observaba el joven Saulo, cuya futura conversión nació de aquella oración perdonadora.",
                    scriptureRef = "Acts 7:58–60",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.PAN_RIGHT_TO_LEFT
                ),
                ClassicalStoryScene(
                    headingEn = "V. A Cloud of Witnesses Across Every Century",
                    headingEs = "V. Una Nube de Testigos a Través de los Siglos",
                    narrationEn = "From Stephen, Perpetua, and Felicity to Maximilian Kolbe and Óscar Romero, martyrs across twenty centuries remind us that authentic Christian witness never uses hatred—it overcomes evil solely through fearless, forgiving love.",
                    narrationEs = "Desde Esteban, Perpetua y Felicidad hasta Maximiliano Kolbe y Óscar Romero, los mártires de veinte siglos nos recuerdan que el verdadero testimonio cristiano nunca usa el odio, sino el amor valiente que perdona.",
                    scriptureRef = "Hebrews 12:1 • Romans 12:21",
                    speakerHint = "NARRATOR",
                    panDirection = PanDirection.ZOOM_IN_CENTER
                )
            )
        )
    )
}
