package com.example.data.offline

import com.example.data.model.DailyDevotional
import com.example.data.model.ScripturePassage
import com.example.data.model.ScriptureTheme
import java.util.Calendar

object OfflineScriptureData {

    val dailyDevotionals: List<DailyDevotional> = listOf(
        DailyDevotional(
            id = "dev_love_all",
            title = "Walking in Gentle Love",
            timeLabel = "Daily Reflection",
            scriptureReference = "John 13:34–35",
            scriptureVerse = "A new commandment I give to you, that you love one another: just as I have loved you, you also are to love one another.",
            reflection = "True spiritual strength is never loud or harsh. Jesus invites us to see every person—regardless of background, culture, or belief—as a cherished neighbor worthy of dignity, listening, and compassion. Holy Mother Mary lived this quiet love every day in Nazareth, turning ordinary moments into places of grace.",
            prayer = "Loving Lord and Gentle Mother Mary, soften our hearts today. Help our words bring healing, our hands bring help, and our home become a haven of respect for every person and creature we meet. Amen.",
            familyPractice = "At dinner tonight, invite each person to share one kind thing they noticed someone else do today.",
            earthCareAction = "Step outside for two mindful minutes, thank God for the air, trees, and soil, and pick up one piece of litter along your path.",
            virtueTag = "Universal Love"
        ),
        DailyDevotional(
            id = "dev_earth_steward",
            title = "Tending Our Common Home",
            timeLabel = "Creation Blessing",
            scriptureReference = "Psalm 24:1 & Genesis 2:15",
            scriptureVerse = "The earth is the Lord's and the fullness thereof, the world and those who dwell therein.",
            reflection = "Care for the earth is an act of gratitude and love for future generations. Just as St. Francis praised Brother Sun and Sister Water, Jesus reminded us that not even a sparrow is forgotten by God. Respecting rivers, forests, and living creatures honors the Creator who gifted them to every family on earth.",
            prayer = "Creator of sky, sea, and every living breath, teach us humility as caretakers of Your earth. Guide our family to live simply, waste less, and protect the beauty of creation with joyful reverence. Amen.",
            familyPractice = "Choose one simple habit together this week—saving water, planting herbs, or turning off unused lights—as a family blessing for creation.",
            earthCareAction = "Water a plant or tree mindfully, or leave fresh clean water outdoors for local birds.",
            virtueTag = "Earth Stewardship"
        ),
        DailyDevotional(
            id = "dev_mary_magnificat",
            title = "A Heart That Magnifies Peace",
            timeLabel = "Marian Devotional",
            scriptureReference = "Luke 1:46–49",
            scriptureVerse = "My soul magnifies the Lord, and my spirit rejoices in God my Savior, for He has looked on the humble estate of His servant.",
            reflection = "When Mary hurried across the hill country to help her cousin Elizabeth, she carried joy and service together. Her Magnificat teaches us that greatness in God's eyes is measured by humility, mercy, and lifting up the forgotten.",
            prayer = "Holy Mother Mary, teach us your quiet trust when the road ahead feels uncertain. Help us greet each day with gratitude, patience, and gentle courage in our families and neighborhoods. Amen.",
            familyPractice = "Call or send a warm message to an older relative, neighbor, or friend who might enjoy hearing a loving voice today.",
            earthCareAction = "Prepare a simple meal using whole local or seasonal ingredients with gratitude for farmers and the land.",
            virtueTag = "Humility & Joy"
        ),
        DailyDevotional(
            id = "dev_beatitudes_peace",
            title = "Blessed Are the Peacemakers",
            timeLabel = "Virtue Meditation",
            scriptureReference = "Matthew 5:9",
            scriptureVerse = "Blessed are the peacemakers, for they shall be called children of God.",
            reflection = "Peacemaking starts inside our own hearts before it ever reaches the world. When tension rises, pausing to breathe, listen first, and speak gently transforms conflict into understanding. Jesus calls peacemakers children of God because they mirror His heart of reconciliation.",
            prayer = "Prince of Peace, quiet our hurried thoughts. Where there is misunderstanding in our home or community, let us be the first to listen with patience and build bridges of respect. Amen.",
            familyPractice = "Practice the 'Pause of Peace': before answering in frustration today, take three calm breaths and pray for kindness.",
            earthCareAction = "Spend five quiet minutes listening to natural sounds—wind, rain, or birds—without screens.",
            virtueTag = "Peacemaking"
        ),
        DailyDevotional(
            id = "dev_family_hearth",
            title = "Love Patient and Kind",
            timeLabel = "Family Reflection",
            scriptureReference = "1 Corinthians 13:4–7",
            scriptureVerse = "Love is patient and kind; love does not envy or boast; it is not arrogant or rude. Love bears all things, believes all things, hopes all things, endures all things.",
            reflection = "Healthy families are built not on perfection, but on daily forgiveness, honesty, and faithful tenderness. Whether welcoming a child's curiosity or supporting a tired parent, small choices of patience sow seeds of lifelong security and moral strength.",
            prayer = "Lord Jesus, who grew in wisdom and grace in the home of Mary and Joseph, bless our family. Teach us to forgive quickly, speak truthfully, and cherish the gift of one another. Amen.",
            familyPractice = "Share a brief blessing before sleep tonight: 'May peace rest in your heart and in this home.'",
            earthCareAction = "Reuse or repair something around the house today instead of throwing it away.",
            virtueTag = "Family Virtue"
        )
    )

    fun todaysDevotional(): DailyDevotional {
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return dailyDevotionals[dayOfYear % dailyDevotionals.size]
    }

    val offlineScriptures: List<ScripturePassage> = listOf(
        ScripturePassage(
            id = "scr_beatitudes",
            title = "The Beatitudes",
            reference = "Matthew 5:3–10",
            theme = ScriptureTheme.VIRTUES,
            passageText = "Blessed are the poor in spirit, for theirs is the kingdom of heaven. Blessed are those who mourn, for they shall be comforted. Blessed are the meek, for they shall inherit the earth. Blessed are those who hunger and thirst for righteousness, for they shall be satisfied. Blessed are the merciful, for they shall receive mercy. Blessed are the pure in heart, for they shall see God. Blessed are the peacemakers, for they shall be called children of God.",
            spiritualInsight = "On the hillside above Galilee, Jesus gently turned worldly values upside down: true blessing belongs to the humble, the merciful, the honest, and those who weave peace.",
            familyApplication = "Pick one Beatitude each week as your family motto—such as Mercy or Peacemaking—and notice small ways to live it."
        ),
        ScripturePassage(
            id = "scr_good_samaritan",
            title = "Who Is My Neighbor?",
            reference = "Luke 10:27–37",
            theme = ScriptureTheme.LOVE_NEIGHBOR,
            passageText = "You shall love the Lord your God with all your heart and with all your soul and with all your strength and with all your mind, and your neighbor as yourself... But a Samaritan, as he journeyed, came to where the wounded traveler was, and when he saw him, he had compassion. He went to him and bound up his wounds... Jesus said, 'Go, and do likewise.'",
            spiritualInsight = "Jesus deliberately chose a Samaritan—someone from a different cultural and religious group—as the hero of compassion, teaching that love transcends every boundary of race, creed, or background.",
            familyApplication = "Ask together: how can we show welcome and practical kindness to someone different from us this week?"
        ),
        ScripturePassage(
            id = "scr_lilies_sparrows",
            title = "Consider the Lilies & Birds of the Air",
            reference = "Matthew 6:26–30",
            theme = ScriptureTheme.EARTH_CARE,
            passageText = "Look at the birds of the air: they neither sow nor reap nor gather into barns, and yet your heavenly Father feeds them. Are you not of more value than they? ... Consider the lilies of the field, how they grow: they neither toil nor spin, yet I tell you, even Solomon in all his glory was not arrayed like one of these.",
            spiritualInsight = "Jesus invited anxious hearts to look closely at creation—wildflowers and birds—as living teachers of trust, beauty, and God's tender care for all life.",
            familyApplication = "Take a slow nature walk with children and notice three quiet miracles—a leaf's veins, bird tracks, or sunlight on water."
        ),
        ScripturePassage(
            id = "scr_magnificat",
            title = "Mary's Song of Joy (The Magnificat)",
            reference = "Luke 1:46–55",
            theme = ScriptureTheme.MARIAN,
            passageText = "My soul magnifies the Lord, and my spirit rejoices in God my Savior, for He has looked on the humble estate of His servant... His mercy is for those who fear Him from generation to generation. He has brought down the mighty from their thrones and exalted those of humble estate; He has filled the hungry with good things.",
            spiritualInsight = "Holy Mother Mary's hymn celebrates a God of mercy, justice, and compassion who lifts up the humble and feeds the hungry across every generation.",
            familyApplication = "Share food or donate pantry staples to a local community kitchen in the spirit of Mary's generosity."
        ),
        ScripturePassage(
            id = "scr_psalm_23",
            title = "The Lord Is My Shepherd",
            reference = "Psalm 23:1–6",
            theme = ScriptureTheme.PEACE,
            passageText = "The Lord is my shepherd; I shall not want. He makes me lie down in green pastures. He leads me beside still waters. He restores my soul. He leads me in paths of righteousness for His name's sake. Even though I walk through the valley of the shadow of death, I will fear no evil, for You are with me.",
            spiritualInsight = "For millennia, families in joy and sorrow have found rest in these verses. God walks beside us not only in green pastures, but inside our darkest valleys.",
            familyApplication = "Read Psalm 23 aloud calmly together whenever anyone in the household feels anxious before a big day or bedtime."
        ),
        ScripturePassage(
            id = "scr_creation_stewardship",
            title = "To Till and Keep the Garden",
            reference = "Genesis 1:31 & 2:15",
            theme = ScriptureTheme.EARTH_CARE,
            passageText = "And God saw everything that He had made, and behold, it was very good... The Lord God took the human being and put them in the garden of Eden to work it and keep it.",
            spiritualInsight = "The Hebrew word 'shamar'—to keep—means to guard, protect, and nurture. Humanity's earliest vocation is gentle stewardship of every living creature and ecosystem.",
            familyApplication = "Talk about ways your home can protect soil, water, and wildlife through mindful consumption and recycling."
        ),
        ScripturePassage(
            id = "scr_colossians_family",
            title = "Clothed in Compassion & Gratitude",
            reference = "Colossians 3:12–15",
            theme = ScriptureTheme.FAMILY,
            passageText = "Put on then, compassionate hearts, kindness, humility, meekness, and patience, bearing with one another and, if one has a complaint against another, forgiving each other... And above all these put on love, which binds everything together in perfect harmony. And let the peace of Christ rule in your hearts.",
            spiritualInsight = "Virtues are like garments we choose to put on each morning: patience, humility, forgiveness, and thankfulness hold a family together through every season.",
            familyApplication = "Before leaving home each morning, ask: 'Which virtue am I putting on today—patience, gentleness, or courage?'"
        ),
        ScripturePassage(
            id = "scr_come_to_me",
            title = "Rest for Weary Hearts",
            reference = "Matthew 11:28–30",
            theme = ScriptureTheme.PEACE,
            passageText = "Come to me, all who labor and are heavy laden, and I will give you rest. Take my yoke upon you, and learn from me, for I am gentle and lowly in heart, and you will find rest for your souls. For my yoke is easy, and my burden is light.",
            spiritualInsight = "Jesus describes His own heart in just two tender words: gentle and humble. Spiritual life is not crushing guilt, but resting in merciful love.",
            familyApplication = "Set aside a peaceful screen-free hour on Sunday afternoon for rest, reading, music, or simply being together."
        ),
        ScripturePassage(
            id = "scr_wedding_cana",
            title = "Mary's Gentle Notice at Cana",
            reference = "John 2:1–5",
            theme = ScriptureTheme.MARIAN,
            passageText = "When the wine ran out, the mother of Jesus said to Him, 'They have no wine.' ... His mother said to the servants, 'Do whatever He tells you.'",
            spiritualInsight = "Mary noticed a young couple's quiet embarrassment before anyone else did and brought their need directly to Jesus with calm trust. Her loving counsel always points hearts toward kindness and her Son.",
            familyApplication = "Practice noticing quiet needs at home—tidying up or offering help before being asked."
        ),
        ScripturePassage(
            id = "scr_micah_ethics",
            title = "Do Justice, Love Kindness",
            reference = "Micah 6:8",
            theme = ScriptureTheme.VIRTUES,
            passageText = "He has told you, O mortal, what is good; and what does the Lord require of you but to do justice, and to love kindness, and to walk humbly with your God?",
            spiritualInsight = "A timeless summary of ethics and moral living: fairness toward every person, joyful mercy in daily life, and humble reverence before God.",
            familyApplication = "Ask before big decisions: Is this fair? Is it kind? Is it humble?"
        ),
        ScripturePassage(
            id = "scr_let_children",
            title = "Welcoming the Little Children",
            reference = "Mark 10:13–16",
            theme = ScriptureTheme.FAMILY,
            passageText = "Let the children come to me; do not hinder them, for to such belongs the kingdom of God. Truly, I say to you, whoever does not receive the kingdom of God like a child shall not enter it. And He took them in His arms and blessed them.",
            spiritualInsight = "Jesus honored children's wonder, trust, and openness of heart as teachers for adults. Every child deserves safety, patience, and unconditional love.",
            familyApplication = "Listen deeply to a child's questions today with curiosity and delight."
        ),
        ScripturePassage(
            id = "scr_psalm_104",
            title = "Hymn of the Living Earth",
            reference = "Psalm 104:10–14, 24",
            theme = ScriptureTheme.EARTH_CARE,
            passageText = "You make springs gush forth in the valleys; they flow between the hills; they give drink to every beast of the field... Beside them the birds of the heavens dwell; they sing among the branches... O Lord, how manifold are Your works! In wisdom have You made them all; the earth is full of Your creatures.",
            spiritualInsight = "Scripture celebrates biodiversity—springs, valleys, wild animals, and songbirds—as a chorus praising the Creator.",
            familyApplication = "Learn the name of one native bird, tree, or wildflower near your home this week."
        )
    )
}
