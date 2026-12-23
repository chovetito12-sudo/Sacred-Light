package com.example.data.offline

import com.example.data.model.InteractiveKidsStory
import com.example.data.model.MarianApparition
import com.example.data.model.SaintBiography
import com.example.data.model.StoryChoice
import com.example.data.model.StoryScene

object OfflineTraditionData {

    val saints: List<SaintBiography> = listOf(
        SaintBiography(
            id = "saint_francis",
            name = "St. Francis of Assisi",
            title = "Patron of Ecology, Animals & Peace",
            eraAndPlace = "1181–1226 • Assisi, Italy",
            feastDay = "October 4",
            virtues = listOf("Earth Care", "Humility", "Peacemaking", "Joy"),
            biography = "Born to a wealthy merchant family, Francis gave away luxury to embrace simplicity, serve people living with leprosy, and care for all creatures as brothers and sisters. During a time of war, he even walked unarmed across battle lines to meet Sultan al-Kamil in Egypt in a spirit of respectful interfaith dialogue and peace.",
            visionOrMysticalInsight = "While praying before the painted crucifix at the ruined chapel of San Damiano, Francis heard the gentle invitation: 'Francis, go and repair my house.' Near the end of his life, though nearly blind, he composed the radiant Canticle of the Creatures, praising Brother Sun, Sister Moon, Sister Water, and Mother Earth.",
            quote = "Lord, make me an instrument of Your peace; where there is hatred, let me sow love.",
            universalLesson = "Every human being—even those of different faiths—and every creature in nature deserves gentleness, gratitude, and protection."
        ),
        SaintBiography(
            id = "saint_therese",
            name = "St. Thérèse of Lisieux",
            title = "The Little Flower & Doctor of Love",
            eraAndPlace = "1873–1897 • Lisieux, France",
            feastDay = "October 1",
            virtues = listOf("Kindness", "Childlike Trust", "Patience"),
            biography = "Thérèse discovered what she called 'The Little Way': we do not need grand heroic deeds to live a holy life. Instead, picking up a pin out of love, offering a warm smile to someone difficult, or doing family chores cheerfully transforms ordinary days into treasures.",
            visionOrMysticalInsight = "As a young girl during a severe illness, Thérèse beheld a radiant, comforting smile from the statue of Our Lady of Victory—which she treasured as Mother Mary's tender reassurance that God's love is personal and near.",
            quote = "Miss no single opportunity of making some small sacrifice, here by a smiling look, there by a kindly word.",
            universalLesson = "Small, sincere acts of love in our home and daily work ripple farther than we ever imagine."
        ),
        SaintBiography(
            id = "saint_hildegard",
            name = "St. Hildegard of Bingen",
            title = "Mystic, Naturalist, Composer & Doctor",
            eraAndPlace = "1098–1179 • Rhineland, Germany",
            feastDay = "September 17",
            virtues = listOf("Creation Wisdom", "Creativity", "Healing"),
            biography = "Hildegard was a visionary abbess, healer, herbalist, poet, and composer who celebrated 'Viriditas'—the sacred greening life-force God breathes into plants, ecosystems, and human souls. She wrote books on holistic medicine, natural history, and heavenly music.",
            visionOrMysticalInsight = "From childhood, Hildegard experienced luminous visions she called 'The Reflection of the Living Light,' seeing the whole cosmos held gently in the embrace of Divine Love, where harming the earth wounds humanity itself.",
            quote = "The earth must not be injured; the earth must not be destroyed. Every creature is a glittering, glistening mirror of Divinity.",
            universalLesson = "Science, art, holistic care, and reverence for nature harmonize beautifully with spiritual faith."
        ),
        SaintBiography(
            id = "saint_bakhita",
            name = "St. Josephine Bakhita",
            title = "Witness of Forgiveness & Human Dignity",
            eraAndPlace = "1869–1947 • Darfur, Sudan & Italy",
            feastDay = "February 8",
            virtues = listOf("Forgiveness", "Dignity", "Gentleness"),
            biography = "Kidnapped into slavery as a child in Sudan, Bakhita endured immense suffering before gaining her freedom in Italy. She chose to live a life radiating astonishing gentleness, joy, and compassion as a Canossian sister, welcoming everyone who came to her convent door.",
            visionOrMysticalInsight = "Looking at the sun, moon, and stars even before she knew the Gospels, Bakhita felt in her heart: 'Who is the Master of these beautiful things? I felt a great desire to see Him and pay Him homage.'",
            quote = "Be good, love the Lord, pray for those who do not know Him. What a great grace it is to know God!",
            universalLesson = "Every person of every race and background carries inviolable sacred dignity; mercy is stronger than bitterness."
        ),
        SaintBiography(
            id = "saint_juan_diego",
            name = "St. Juan Diego Cuauhtlatoatzin",
            title = "Messenger of Our Lady of Guadalupe",
            eraAndPlace = "1474–1548 • Tepeyac, Mexico",
            feastDay = "December 9",
            virtues = listOf("Humility", "Family Devotion", "Courage"),
            biography = "An indigenous Chichimeca husband and devoted nephew caring for his gravely ill uncle Juan Bernardino, Juan Diego became the humble bridge of reconciliation between cultures when Holy Mother Mary appeared to him on Tepeyac Hill speaking his native Nahuatl language.",
            visionOrMysticalInsight = "On winter frost at Tepeyac, Juan Diego heard heavenly birdsong and met Mother Mary, who asked him to gather blooming Castilian roses in his tilma cloak. When he unfolded his cloak before the bishop, the luminous image of Our Lady of Guadalupe appeared miraculously woven onto the cactus fiber.",
            quote = "Am I not here, I who am your Mother? Are you not under my shadow and protection?",
            universalLesson = "God honors the humble and speaks tenderly in every people's language and heritage."
        ),
        SaintBiography(
            id = "saint_martin_de_porres",
            name = "St. Martin de Porres",
            title = "Patron of Harmony, Healers & Animals",
            eraAndPlace = "1579–1639 • Lima, Peru",
            feastDay = "November 3",
            virtues = listOf("Racial Harmony", "Service", "Compassion for Animals"),
            biography = "Son of a Spanish nobleman and a freed Afro-Panamanian mother, Martin faced prejudice yet responded with boundless charity. A skilled barber-surgeon and herbalist, he cared tirelessly for the sick of all backgrounds, founded an orphanage, and tenderly nursed stray dogs, cats, and even mice.",
            visionOrMysticalInsight = "Friends witnessed Martin glowing with peaceful light during deep prayer as he interceded for the sick and hungry of Lima, insisting that charity knows no boundary of color, status, or species.",
            quote = "Everything, even sweeping, scraping vegetables, weeding a garden and waiting on the sick, can be a prayer if offered with love.",
            universalLesson = "True virtue unites all races and classes in practical care for the vulnerable and every living creature."
        ),
        SaintBiography(
            id = "saint_faustina",
            name = "St. Faustina Kowalska",
            title = "Apostle of Divine Mercy",
            eraAndPlace = "1905–1938 • Poland",
            feastDay = "October 5",
            virtues = listOf("Mercy", "Trust", "Compassion"),
            biography = "A humble convent gardener, cook, and doorkeeper, Faustina recorded her inner conversations with Jesus in her famous Diary, reminding a fearful world that God's mercy is infinitely greater than any human weakness.",
            visionOrMysticalInsight = "In her vision of Jesus as Divine Mercy, pale and red rays of light streamed from His heart symbolizing cleansing grace and life, accompanied by the simple invitation: 'Jesus, I trust in You.'",
            quote = "Mankind will not have peace until it turns with trust to My mercy.",
            universalLesson = "Letting go of fear and extending mercy to others—and to ourselves—brings deep inner peace."
        ),
        SaintBiography(
            id = "saint_teresa_avila",
            name = "St. Teresa of Ávila",
            title = "Teacher of Inner Prayer & Joy",
            eraAndPlace = "1515–1582 • Ávila, Spain",
            feastDay = "October 15",
            virtues = listOf("Contemplation", "Humor", "Courage"),
            biography = "Known for her warm wit and grounded practicality, Teresa taught that prayer is simply 'taking time frequently to be alone with Him who we know loves us,' and reminded busy families that God walks right among the kitchen pots and pans.",
            visionOrMysticalInsight = "In her classic work The Interior Castle, Teresa envisioned the human soul as a radiant crystal castle with seven dwellings, where God dwells peacefully in the innermost room waiting to welcome us as a close friend.",
            quote = "Let nothing disturb you, let nothing frighten you. All things are passing; God never changes. Patience obtains all things.",
            universalLesson = "Prayer is a candid, relaxed friendship with God right in the middle of everyday family life."
        )
    )

    val apparitions: List<MarianApparition> = listOf(
        MarianApparition(
            id = "app_guadalupe",
            title = "Our Lady of Guadalupe",
            locationAndYear = "Tepeyac Hill, Mexico • 1531",
            visionary = "St. Juan Diego",
            summary = "Appearing as an expectant mother clothed with sun, stars, and indigenous symbols of harmony, Holy Mother Mary spoke in Nahuatl to Juan Diego, healing his uncle and uniting diverse peoples under one compassionate Mother.",
            messageOfMary = "She promised to hear the weeping and sorrow of all people of every nation, offering comfort, dignity, and reconciliation during an era of deep division.",
            keyQuote = "Let not your heart be disturbed. Am I not here, who am your Mother? Are you not in the hollow of my mantle, in the crossing of my arms?",
            livingVirtue = "Honoring the sacred dignity of every culture, family, and vulnerable neighbor."
        ),
        MarianApparition(
            id = "app_lourdes",
            title = "Our Lady of Lourdes",
            locationAndYear = "Massabielle Grotto, France • 1858",
            visionary = "St. Bernadette Soubirous",
            summary = "To a poor, asthmatic fourteen-year-old girl gathering firewood by a river grotto, a radiant lady dressed in white with a blue sash and golden roses at her feet appeared eighteen times, uncovering a fresh spring of healing water.",
            messageOfMary = "She spoke to Bernadette in her local dialect with extraordinary courtesy—'Would you have the kindness to come here?'—calling for prayer, humility, care for the sick, and renewal of heart.",
            keyQuote = "I do not promise to make you happy in this world, but in the next—and drink from the spring and wash yourself there.",
            livingVirtue = "Showing tender respect to the sick, the overlooked, and those in need of healing."
        ),
        MarianApparition(
            id = "app_fatima",
            title = "Our Lady of Fatima",
            locationAndYear = "Cova da Iria, Portugal • 1917",
            visionary = "Lúcia, Francisco & Jacinta Marto",
            summary = "During the devastation of World War I, Holy Mother Mary appeared to three young shepherd children tending their flocks in the olive hills, inviting humanity away from war and toward daily prayer and peace.",
            messageOfMary = "She asked families to pray daily for world peace, practice small acts of generosity and self-control, and trust that gentle love will triumph over conflict.",
            keyQuote = "Pray the Rosary every day in order to obtain peace for the world and the end of war.",
            livingVirtue = "Choosing peace, forgiveness, and daily family prayer for a calmer world."
        ),
        MarianApparition(
            id = "app_kibeho",
            title = "Our Lady of Kibeho (Mother of the Word)",
            locationAndYear = "Kibeho, Rwanda • 1981–1989",
            visionary = "Alphonsine, Nathalie & Marie Claire",
            summary = "The first Church-approved Marian apparition in Africa. Appearing to three teenage schoolgirls, Mary called herself 'Nyina wa Jambo' (Mother of the Word) and wept with urgent love for peace and reconciliation.",
            messageOfMary = "She pleaded with people to renounce hatred, forgive one another sincerely, pray with a genuine heart, and love every person as a brother or sister.",
            keyQuote = "I have come to prepare the way for my Son. Repent, open your hearts, and love one another without hypocrisy.",
            livingVirtue = "Building bridges of forgiveness and standing firmly against hatred or prejudice."
        ),
        MarianApparition(
            id = "app_knock",
            title = "Our Lady of Knock",
            locationAndYear = "County Mayo, Ireland • 1879",
            visionary = "Fifteen villagers, ages 5 to 75",
            summary = "On a pouring rainy evening during a season of famine and hardship, fifteen townspeople witnessed a luminous silent apparition of Holy Mother Mary alongside St. Joseph, St. John, and the Lamb of God on the chapel gable.",
            messageOfMary = "Not a single word was spoken—her silent, prayerful presence assured a suffering community that God sees their hardship and stays close to every family in dark times.",
            keyQuote = "A silent presence of comfort: standing faithfully beside families through every storm.",
            livingVirtue = "Offering quiet, steadfast presence to friends and family going through hard seasons."
        ),
        MarianApparition(
            id = "app_miraculous_medal",
            title = "Our Lady of the Miraculous Medal",
            locationAndYear = "Rue du Bac, Paris, France • 1830",
            visionary = "St. Catherine Labouré",
            summary = "In a quiet midnight chapel, Catherine saw Holy Mother Mary standing upon the globe with dazzling rays of light streaming from her outstretched hands, symbolizing graces poured out upon all who ask.",
            messageOfMary = "When Catherine noticed some gems did not shine, Mary gently explained those were the graces people simply forget to ask for—inviting us to come to God with open, trusting hearts.",
            keyQuote = "Come to the foot of this altar; graces will be shed on all, great and little, who ask with confidence.",
            livingVirtue = "Approaching each day with hopeful prayer and generous service."
        )
    )

    val kidsStories: List<InteractiveKidsStory> = listOf(
        InteractiveKidsStory(
            id = "kids_loaves_fish",
            title = "The Boy Who Shared His Lunch",
            subtitle = "How five small loaves and two fish fed a whole hillside",
            ageTag = "Ages 4–10",
            virtueFocus = "Generosity",
            scriptureOrSaintRef = "John 6:1–14",
            scenes = listOf(
                StoryScene(
                    heading = "A Sunny Hillside Picnic",
                    narration = "Thousands of families sat on the soft green grass by the sparkling Sea of Galilee listening to Jesus tell stories about God's love. As afternoon came, everyone's tummies started to rumble!",
                    speakerNote = "Jesus smiled warmly at His friends and asked, 'How can we make sure all these hungry families have something to eat?'"
                ),
                StoryScene(
                    heading = "A Small Basket, A Big Heart",
                    narration = "A young boy had five warm barley loaves and two little fish that his mother had packed for him. It seemed tiny compared to five thousand people—what should he do?",
                    speakerNote = "Mother Mary whispers: 'Even the smallest gift becomes wonderful when we share it with love!'",
                    choices = listOf(
                        StoryChoice(
                            label = "Share my whole basket with Jesus",
                            response = "You step forward bravely and hand your basket to Jesus! His eyes light up with joy—He thanks you by name and blesses the bread.",
                            virtueAwarded = "Generous Heart"
                        ),
                        StoryChoice(
                            label = "Offer half and invite my friend to share too",
                            response = "How thoughtful! Seeing your kindness, nearby kids open their snacks too, and Jesus blesses every bit with a huge smile.",
                            virtueAwarded = "Kind Leader"
                        )
                    )
                ),
                StoryScene(
                    heading = "Twelve Baskets Left Over!",
                    narration = "Jesus looked up to heaven, said thank you to God, and began breaking the bread. Everyone ate until they were cozy and full! Then Jesus asked everyone to gather the leftovers so nothing from God's good earth would go to waste—and they filled twelve whole baskets!",
                    speakerNote = "Jesus says: 'When we share with kindness and never waste food, there is always enough for everyone!'"
                )
            ),
            familyDiscussionQuestion = "What is one small thing—a toy, a snack, or a helping hand—we can share joyfully with someone this week?"
        ),
        InteractiveKidsStory(
            id = "kids_francis_wolf",
            title = "St. Francis & Brother Wolf",
            subtitle = "Making peace with kindness instead of fear",
            ageTag = "Ages 5–11",
            virtueFocus = "Peacemaking & Earth Care",
            scriptureOrSaintRef = "Life of St. Francis of Assisi",
            scenes = listOf(
                StoryScene(
                    heading = "A Scared Little Town",
                    narration = "Long ago in the hillside village of Gubbio, a big hungry wolf wandered near the town gates. The villagers were frightened and wanted to chase the wolf away with sticks, while the wolf was lonely and starving in the winter woods.",
                    speakerNote = "St. Francis listened carefully to both sides and said, 'Let us greet every creature with peace!'"
                ),
                StoryScene(
                    heading = "Meeting in the Woods",
                    narration = "Francis walked gently outside the city gate with no stick and no anger. When the wolf trotted forward growling softly, what is the bravest and kindest way to respond?",
                    speakerNote = "Jesus reminds us: 'Gentle words turn away fear and help us understand others.'",
                    choices = listOf(
                        StoryChoice(
                            label = "Speak calmly and call him 'Brother Wolf'",
                            response = "The wolf stops in surprise! Hearing a gentle voice instead of shouting, he lowers his head and listens peacefully.",
                            virtueAwarded = "Peaceful Courage"
                        ),
                        StoryChoice(
                            label = "Ask why he is hurting and offer food",
                            response = "You notice the wolf is simply hungry! Francis promises that if the wolf stays gentle, the townspeople will share dinner with him every day.",
                            virtueAwarded = "Compassionate Listener"
                        )
                    )
                ),
                StoryScene(
                    heading = "Friends for Life",
                    narration = "Brother Wolf placed his big paw right into St. Francis's hand as a promise! From that day on, Brother Wolf walked peacefully through Gubbio, children patted his soft fur, and everyone shared food—remembering that kindness heals fear.",
                    speakerNote = "Mother Mary smiles: 'Every creature on God's earth deserves care and respect.'"
                )
            ),
            familyDiscussionQuestion = "How can we help care for animals, pets, or wildlife in our neighborhood?"
        ),
        InteractiveKidsStory(
            id = "kids_good_neighbor",
            title = "The Kind Traveler on the Road",
            subtitle = "Jesus's story about being a true neighbor to everyone",
            ageTag = "Ages 4–10",
            virtueFocus = "Universal Respect",
            scriptureOrSaintRef = "Luke 10:25–37",
            scenes = listOf(
                StoryScene(
                    heading = "A Dusty Winding Road",
                    narration = "Jesus told a story about a traveler who tripped and got hurt on a rocky road. Two very busy people hurried right past on the other side because they didn't want to slow down.",
                    speakerNote = "Jesus asks: 'Who do you think showed real love that day?'"
                ),
                StoryScene(
                    heading = "Stopping to Help",
                    narration = "Then a traveler from a faraway town called Samaria came along. Even though he spoke differently and came from another background, he saw someone hurting. What should he do?",
                    speakerNote = "Mother Mary says: 'Love sees a friend in every single person on earth.'",
                    choices = listOf(
                        StoryChoice(
                            label = "Stop, bandage their scrapes, and help them safely home",
                            response = "Wonderfully chosen! The kind traveler cleaned the traveler's bruises, shared water, and made sure they had a cozy place to rest.",
                            virtueAwarded = "True Neighbor"
                        ),
                        StoryChoice(
                            label = "Stay beside them and share my water and coat",
                            response = "So loving! Staying with someone who feels scared or hurt lets them know they are never alone.",
                            virtueAwarded = "Warm Protector"
                        )
                    )
                ),
                StoryScene(
                    heading = "Go and Do Likewise",
                    narration = "Jesus smiled and told everyone listening: 'Anyone who needs kindness is our neighbor—no matter where they are from, what they look like, or what language they speak!'",
                    speakerNote = "Jesus says: 'Every time you welcome someone who feels left out, you make My heart sing!'"
                )
            ),
            familyDiscussionQuestion = "How can we make a new kid at school or a neighbor feel welcomed and respected?"
        ),
        InteractiveKidsStory(
            id = "kids_young_mary",
            title = "Mary's Joyful Journey Over the Hills",
            subtitle = "Helping family with a singing heart",
            ageTag = "Ages 4–9",
            virtueFocus = "Family Love",
            scriptureOrSaintRef = "Luke 1:39–56",
            scenes = listOf(
                StoryScene(
                    heading = "News from Far Away",
                    narration = "When young Mary learned that God had chosen her for a wonderful mission—and that her older cousin Elizabeth was expecting a baby too—Mary immediately thought about how she could help her family.",
                    speakerNote = "Mother Mary smiles: 'Joy grows twice as big when we carry it to someone we love!'"
                ),
                StoryScene(
                    heading = "Packing for the Hill Country",
                    narration = "Elizabeth lived far away over sunny hills and olive groves. Mary wanted to bring encouragement and lend a hand with cooking and chores. What should Mary bring in her heart?",
                    speakerNote = "Jesus says: 'My Mother was always the first to notice when someone needed a helping hand.'",
                    choices = listOf(
                        StoryChoice(
                            label = "A joyful song of thankfulness and helping hands",
                            response = "As soon as Mary greeted Elizabeth with her bright voice, Elizabeth's whole house filled with laughter and joy!",
                            virtueAwarded = "Joyful Helper"
                        ),
                        StoryChoice(
                            label = "Patience and warm tea for cousin Elizabeth",
                            response = "How sweet and gentle! Mary stayed three whole months helping around the house until baby John was born.",
                            virtueAwarded = "Loving Family Member"
                        )
                    )
                ),
                StoryScene(
                    heading = "The Song of Thankfulness",
                    narration = "Mary sang a beautiful song thanking God for lifting up the humble and caring for every family on earth. Even today, people everywhere sing Mary's song when their hearts are full of gratitude.",
                    speakerNote = "Mother Mary whispers: 'Helping at home with a happy heart is one of the finest prayers of all.'"
                )
            ),
            familyDiscussionQuestion = "What is one helpful surprise we can do for someone in our family today?"
        )
    )
}
