package com.example.data.offline

import com.example.media.SacredMusicTrack

data class PublicSacredMusicEntry(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val composerAndEra: String,
    val categoryEn: String,
    val categoryEs: String,
    val reflectionEn: String,
    val reflectionEs: String,
    val offlineLyricExcerpt: String,
    val matchingOfflineTrack: SacredMusicTrack,
    val publicAccessSource: String,
    val publicAccessUrl: String
)

/**
 * Curated 100% Public-Domain & Free Public-Access Religious Music Masterworks
 * (Gregorian Chant, Bach, Handel, Schubert, Palestrina, Vivaldi, Traditional Hymns)
 * paired with built-in offline Sacred Music melodies & full offline hymn lyrics.
 */
object OfflineSacredMusicLibraryData {

    val publicAccessHymns: List<PublicSacredMusicEntry> = listOf(
        PublicSacredMusicEntry(
            id = "music_salve_regina",
            titleEn = "Salve Regina (Gregorian Chant)",
            titleEs = "Salve Regina (Canto Gregoriano)",
            composerAndEra = "Hermann of Reichenau (11th Century)",
            categoryEn = "Marian Chant • Public Domain",
            categoryEs = "Canto Mariano • Dominio Público",
            reflectionEn = "Sung for nearly a thousand years at evening prayer, entrusting weary travelers to Holy Mother Mary's gentle mercy.",
            reflectionEs = "Cantado durante casi mil años al anochecer, confiando a los caminantes a la dulce misericordia de la Virgen María.",
            offlineLyricExcerpt = "Salve, Regina, Mater misericordiae, vita, dulcedo, et spes nostra, salve. / Hail, Holy Queen, Mother of mercy, our life, our sweetness, and our hope!",
            matchingOfflineTrack = SacredMusicTrack.MARIAN_LULLABY,
            publicAccessSource = "Wikimedia Commons Audio",
            publicAccessUrl = "https://commons.wikimedia.org/wiki/Category:Salve_Regina_(audio)"
        ),
        PublicSacredMusicEntry(
            id = "music_jesu_joy",
            titleEn = "Jesu, Joy of Man's Desiring (BWV 147)",
            titleEs = "Jesús, Alegría de los Hombres (BWV 147)",
            composerAndEra = "Johann Sebastian Bach (1723)",
            categoryEn = "Baroque Chorale • Public Domain",
            categoryEs = "Coral Barroco • Dominio Público",
            reflectionEn = "Joyful flowing triplet strings weave gracefully around a calm chorale—beloved for First Communion, weddings, and morning devotion.",
            reflectionEs = "Cuerdas alegres acompañan un coral sereno—muy querido en Primeras Comuniones, bodas y oración matutina.",
            offlineLyricExcerpt = "Jesu, joy of man's desiring, holy wisdom, love most bright; drawn by Thee, our souls aspiring soar to uncreated light.",
            matchingOfflineTrack = SacredMusicTrack.DAWN_HARP,
            publicAccessSource = "Musopen Public Domain",
            publicAccessUrl = "https://musopen.org/music/152-herz-und-mund-und-tat-und-leben-bwv-147/"
        ),
        PublicSacredMusicEntry(
            id = "music_ave_maria_schubert",
            titleEn = "Ave Maria (Ellens dritter Gesang)",
            titleEs = "Ave María (Schubert)",
            composerAndEra = "Franz Schubert (1825)",
            categoryEn = "Marian Hymn • Public Domain",
            categoryEs = "Himno Mariano • Dominio Público",
            reflectionEn = "Gentle rolling harp chords lift one of history's most tender prayers of peace and maternal comfort.",
            reflectionEs = "Suaves arpegios de arpa elevan una de las oraciones más tiernas de paz y consuelo maternal.",
            offlineLyricExcerpt = "Ave Maria, gratia plena, Dominus tecum; benedicta tu in mulieribus, et benedictus fructus ventris tui, Jesus.",
            matchingOfflineTrack = SacredMusicTrack.MARIAN_LULLABY,
            publicAccessSource = "Wikimedia Commons Audio",
            publicAccessUrl = "https://commons.wikimedia.org/wiki/Category:Ave_Maria_(Schubert)"
        ),
        PublicSacredMusicEntry(
            id = "music_amazing_grace",
            titleEn = "Amazing Grace",
            titleEs = "Sublime Gracia (Amazing Grace)",
            composerAndEra = "John Newton (1779) • New Britain Tune",
            categoryEn = "Classic Christian Hymn • Public Domain",
            categoryEs = "Himno Cristiano Clásico • Dominio Público",
            reflectionEn = "A universal hymn of forgiveness, second chances, and gratitude cherished across Christian traditions worldwide.",
            reflectionEs = "Un himno universal de perdón, nuevos comienzos y gratitud amado por cristianos de todo el mundo.",
            offlineLyricExcerpt = "Amazing grace! How sweet the sound that saved a wretch like me! I once was lost, but now am found; was blind, but now I see.",
            matchingOfflineTrack = SacredMusicTrack.SHEPHERD_FLUTE,
            publicAccessSource = "Internet Archive Sacred Audio",
            publicAccessUrl = "https://archive.org/search?query=Amazing+Grace+hymn&and%5B%5D=mediatype%3A%22audio%22"
        ),
        PublicSacredMusicEntry(
            id = "music_panis_angelicus",
            titleEn = "Panis Angelicus (Bread of Angels)",
            titleEs = "Panis Angelicus (Pan de los Ángeles)",
            composerAndEra = "St. Thomas Aquinas (1264) • César Franck (1872)",
            categoryEn = "Eucharistic Hymn • Public Domain",
            categoryEs = "Himno Eucarístico • Dominio Público",
            reflectionEn = "Written by Saint Thomas Aquinas for the Feast of Corpus Christi—ideal for First Holy Communion and quiet adoration.",
            reflectionEs = "Escrito por Santo Tomás de Aquino para Corpus Christi—ideal para la Primera Comunión y la adoración silenciosa.",
            offlineLyricExcerpt = "Panis angelicus fit panis hominum; dat panis caelicus figuris terminum. / Thus Angels' Bread is made the Bread of humankind.",
            matchingOfflineTrack = SacredMusicTrack.CATHEDRAL_CHORALE,
            publicAccessSource = "Wikimedia Commons Audio",
            publicAccessUrl = "https://commons.wikimedia.org/wiki/Category:Panis_angelicus"
        ),
        PublicSacredMusicEntry(
            id = "music_ave_verum_mozart",
            titleEn = "Ave Verum Corpus (K. 618)",
            titleEs = "Ave Verum Corpus (Mozart)",
            composerAndEra = "Wolfgang Amadeus Mozart (1791)",
            categoryEn = "Eucharistic Motet • Public Domain",
            categoryEs = "Motete Eucarístico • Dominio Público",
            reflectionEn = "Forty-six bars of serene heavenly beauty celebrating Christ's loving presence in the Eucharist.",
            reflectionEs = "Cuarenta y seis compases de belleza serena celebrando la presencia amorosa de Cristo en la Eucaristía.",
            offlineLyricExcerpt = "Ave, ave verum corpus, natum de Maria Virgine; vere passum, immolatum in cruce pro homine.",
            matchingOfflineTrack = SacredMusicTrack.CATHEDRAL_CHORALE,
            publicAccessSource = "Musopen Public Domain",
            publicAccessUrl = "https://musopen.org/music/312-ave-verum-corpus-k-618/"
        ),
        PublicSacredMusicEntry(
            id = "music_handel_messiah",
            titleEn = "Messiah — Hallelujah & Pastoral Symphony",
            titleEs = "El Mesías — Aleluya y Sinfonía Pastoral",
            composerAndEra = "George Frideric Handel (1741)",
            categoryEn = "Sacred Oratorio • Public Domain",
            categoryEs = "Oratorio Sagrado • Dominio Público",
            reflectionEn = "Handel composed Messiah in 24 joyful days and donated performances to charity hospitals and orphanages.",
            reflectionEs = "Händel compuso El Mesías en 24 días de profunda inspiración y donó sus conciertos a hospitales y huérfanos.",
            offlineLyricExcerpt = "Hallelujah! For the Lord God omnipotent reigneth; and He shall reign forever and ever! Glory to God in the highest, and peace on earth!",
            matchingOfflineTrack = SacredMusicTrack.JOYFUL_ANGELS_CANTICLE,
            publicAccessSource = "Musopen Public Domain",
            publicAccessUrl = "https://musopen.org/music/43705-messiah-hwv-56/"
        ),
        PublicSacredMusicEntry(
            id = "music_veni_creator",
            titleEn = "Veni Creator Spiritus (Come, Creator Spirit)",
            titleEs = "Veni Creator Spiritus (Ven, Espíritu Creador)",
            composerAndEra = "Rabanus Maurus (9th Century) • Gregorian Chant",
            categoryEn = "Confirmation & Pentecost • Public Domain",
            categoryEs = "Confirmación y Pentecostés • Dominio Público",
            reflectionEn = "The ancient prayer sung at Pentecost and Confirmation, welcoming the seven gifts of the Holy Spirit into our hearts.",
            reflectionEs = "Oración antigua cantada en Pentecostés y en la Confirmación, acogiendo los siete dones del Espíritu Santo.",
            offlineLyricExcerpt = "Veni, Creator Spiritus, mentes tuorum visita, imple superna gratia quae tu creasti pectora. / Come, Holy Ghost, Creator blest!",
            matchingOfflineTrack = SacredMusicTrack.HEROIC_RED_SEA,
            publicAccessSource = "Wikimedia Commons Audio",
            publicAccessUrl = "https://commons.wikimedia.org/wiki/Category:Veni_Creator_Spiritus"
        ),
        PublicSacredMusicEntry(
            id = "music_be_thou_my_vision",
            titleEn = "Be Thou My Vision (Slane Melody)",
            titleEs = "Sé Tú Mi Visión (Melodía Irlandesa)",
            composerAndEra = "Ancient Irish Prayer (6th–8th Century)",
            categoryEn = "Celtic Sacred Hymn • Public Domain",
            categoryEs = "Himno Sagrado Celta • Dominio Público",
            reflectionEn = "Rooted in Saint Patrick's Ireland, asking God to be our guiding light waking or sleeping.",
            reflectionEs = "Nacido en la Irlanda de San Patricio, pidiendo a Dios que sea nuestra luz de día y de noche.",
            offlineLyricExcerpt = "Be Thou my Vision, O Lord of my heart; naught be all else to me, save that Thou art. Thou my best thought, by day or by night.",
            matchingOfflineTrack = SacredMusicTrack.SHEPHERD_FLUTE,
            publicAccessSource = "Internet Archive Sacred Audio",
            publicAccessUrl = "https://archive.org/search?query=%22Be+Thou+My+Vision%22&and%5B%5D=mediatype%3A%22audio%22"
        ),
        PublicSacredMusicEntry(
            id = "music_vivaldi_gloria",
            titleEn = "Gloria in Excelsis Deo (RV 589)",
            titleEs = "Gloria en las Alturas (Vivaldi RV 589)",
            composerAndEra = "Antonio Vivaldi (c. 1715)",
            categoryEn = "Joyful Sacred Chorus • Public Domain",
            categoryEs = "Coro Sagrado Alegre • Dominio Público",
            reflectionEn = "Radiant Venetian strings and bright trumpets echoing the angels' joyful song over Bethlehem.",
            reflectionEs = "Cuerdas venecianas luminosas y trompetas alegres que hacen eco al canto de los ángeles en Belén.",
            offlineLyricExcerpt = "Gloria in excelsis Deo, et in terra pax hominibus bonae voluntatis. / Glory to God in the highest, and peace to people of goodwill!",
            matchingOfflineTrack = SacredMusicTrack.JOYFUL_ANGELS_CANTICLE,
            publicAccessSource = "Musopen Public Domain",
            publicAccessUrl = "https://musopen.org/music/43752-gloria-in-d-major-rv-589/"
        ),
        PublicSacredMusicEntry(
            id = "music_canticle_sun",
            titleEn = "All Creatures of Our God and King (St. Francis)",
            titleEs = "Criaturas Todas del Señor (San Francisco)",
            composerAndEra = "St. Francis of Assisi (1225) • Lasst uns erfreuen (1623)",
            categoryEn = "Creation & Earth Hymn • Public Domain",
            categoryEs = "Himno de la Creación • Dominio Público",
            reflectionEn = "Saint Francis's joyful Canticle of Brother Sun and Sister Moon sung to a timeless 17th-century cathedral tune.",
            reflectionEs = "El alegre Cántico del Hermano Sol y la Hermana Luna de San Francisco con una melodía clásica inolvidable.",
            offlineLyricExcerpt = "All creatures of our God and King, lift up your voice and with us sing: Alleluia! Thou burning sun with golden beam, thou silver moon with softer gleam!",
            matchingOfflineTrack = SacredMusicTrack.DAWN_HARP,
            publicAccessSource = "Choral Public Domain Library",
            publicAccessUrl = "https://www.cpdl.org/wiki/index.php/Lasst_uns_erfreuen"
        ),
        PublicSacredMusicEntry(
            id = "music_silent_night",
            titleEn = "Silent Night / Noche de Paz",
            titleEs = "Noche de Paz (Silent Night)",
            composerAndEra = "Joseph Mohr & Franz Xaver Gruber (1818)",
            categoryEn = "Nativity Lullaby • Public Domain",
            categoryEs = "Villancico Clásico • Dominio Público",
            reflectionEn = "First played on a simple guitar on Christmas Eve in Austria—now sung in over 300 languages around the world.",
            reflectionEs = "Estrenado con una humilde guitarra en Nochebuena en Austria—hoy cantado en más de 300 idiomas por todo el mundo.",
            offlineLyricExcerpt = "Silent night, holy night, all is calm, all is bright... / Noche de paz, noche de amor, todo duerme en derredor.",
            matchingOfflineTrack = SacredMusicTrack.PEACEFUL_LIONS_NIGHT,
            publicAccessSource = "Wikimedia Commons Audio",
            publicAccessUrl = "https://commons.wikimedia.org/wiki/Category:Silent_Night_(audio)"
        )
    )
}
