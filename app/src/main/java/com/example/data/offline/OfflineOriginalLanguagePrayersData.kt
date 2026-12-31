package com.example.data.offline

import androidx.annotation.DrawableRes
import com.example.R

data class OriginalLanguagePrayerRecord(
    val id: String,
    val matchingKeywords: List<String>,
    val languageNameEn: String,
    val languageNameEs: String,
    val languageCode: String,
    val isRtl: Boolean,
    val originalScript: String,
    val transliteration: String,
    val pronunciationGuideEn: String,
    val pronunciationGuideEs: String,
    val historicalOriginEn: String,
    val historicalOriginEs: String,
    val ttsLocaleTag: String,
    val spokenPhoneticText: String = transliteration
)

enum class LatinTreasuryCategory(val labelEn: String, val labelEs: String) {
    LATIN_CONSECRATIONS("Latin Consecrations", "Consagraciones en Latín"),
    LATIN_PRAYERS("Latin Prayers", "Oraciones en Latín"),
    LATIN_ROSARY_BEADS("Latin Rosary & Beads", "Rosario en Latín"),
    LATIN_CHAPLETS("Latin Chaplets", "Coronillas en Latín"),
    LATIN_NOVENAS("Latin Novenas", "Novenas en Latín"),
    PRONUNCIATION("Pronunciation Guide", "Guía de Pronunciación")
}

data class SolemnLatinConsecration(
    val id: String,
    val titleLatin: String,
    val titleEn: String,
    val titleEs: String,
    val authorAndYearEn: String,
    val authorAndYearEs: String,
    val latinText: String,
    val phoneticGuide: String,
    val translationEn: String,
    val translationEs: String,
    val historicalNoteEn: String,
    val historicalNoteEs: String,
    @DrawableRes val artworkRes: Int
)

data class LatinTreasuryEntry(
    val id: String,
    val category: LatinTreasuryCategory,
    val titleLatin: String,
    val titleEn: String,
    val titleEs: String,
    val subtitleEn: String,
    val subtitleEs: String,
    val latinText: String,
    val phoneticGuide: String,
    val translationEn: String,
    val translationEs: String,
    val stepByStepEn: List<String> = emptyList(),
    val stepByStepEs: List<String> = emptyList(),
    @DrawableRes val artworkRes: Int = R.drawable.img_hero_sanctuary_1798035482719
)

object OfflineOriginalLanguagePrayersData {

    val originalRecords: List<OriginalLanguagePrayerRecord> = listOf(
        OriginalLanguagePrayerRecord(
            id = "orig_our_father",
            matchingKeywords = listOf("pr_our_father", "our father", "padre nuestro", "lord's prayer", "pater noster"),
            languageNameEn = "Koine Greek & Syriac-Aramaic",
            languageNameEs = "Griego Koiné y Arameo-Siríaco",
            languageCode = "grc / syc",
            isRtl = true,
            originalScript = "ܐܒܘܢ ܕܒܫܡܝܐ ܢܬܩܕܫ ܫܡܟ ܬܐܬܐ ܡܠܟܘܬܟ\n\nΠάτερ ἡμῶν ὁ ἐν τοῖς οὐρανοῖς· ἁγιασθήτω τὸ ὄνομά σου· ἐλθέτω ἡ βασιλεία σου· γενηθήτω τὸ θέλημά σου, ὡς ἐν οὐρανῷ καὶ ἐπὶ γῆς· τὸν ἄρτον ἡμῶν τὸν ἐπιούσιον δὸς ἡμῖν σήμερον· καὶ ἄφες ἡμῖν τὰ ὀφειλήματα ἡμῶν, ὡς καὶ ἡμεῖς ἀφήκαμεν τοῖς ὀφειλέταις ἡμῶν· καὶ μὴ εἰσενέγκῃς ἡμᾶς εἰς πειρασμόν, ἀλλὰ ῥῦσαι ἡμᾶς ἀπὸ τοῦ πονηροῦ. Ἀμήν.",
            transliteration = "Abwoon d'bwashmaya, nethqadash shmakh, teytey malkuthakh.\nPáter hēmōn ho en tois ouranois, hagiasthētō to ónoma sou; elthétō hē basileía sou; genēthētō to thélēmá sou, hōs en ouranō kai epì gēs. Ton árton hēmōn ton epioúsion dos hēmīn sēmeron. Amēn.",
            pronunciationGuideEn = "Aramaic: Ah-bwoon d'bwash-MAH-yah. Greek: PAH-ter ee-MOHN oh en tees oo-rah-NEES; ah-gee-ahs-THEE-toh toh OH-noh-mah soo.",
            pronunciationGuideEs = "Arameo: A-bún d'buash-MA-ya. Griego: PÁ-ter i-MÓN o en tis u-ra-NÍS; a-gui-as-ZÍ-to to Ó-no-ma su.",
            historicalOriginEn = "Taught directly by Jesus Christ in Galilean Aramaic (c. 30 AD) and preserved in the Koine Greek Gospel of Matthew 6:9–13 and the Syriac Peshitta.",
            historicalOriginEs = "Enseñada directamente por Jesucristo en arameo galileo (c. 30 d.C.) y preservada en griego koiné en Mateo 6:9–13 y la Peshitta siríaca.",
            ttsLocaleTag = "el-GR",
            spokenPhoneticText = "Πάτερ ἡμῶν ὁ ἐν τοῖς οὐρανοῖς, ἁγιασθήτω τὸ ὄνομά σου, ἐλθέτω ἡ βασιλεία σου, γενηθήτω τὸ θέλημά σου, ὡς ἐν οὐρανῷ καὶ ἐπὶ γῆς. Ἀμήν."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_hail_mary",
            matchingKeywords = listOf("pr_hail_mary", "hail mary", "ave maría", "ave maria"),
            languageNameEn = "Koine Greek (Luke 1:28, 42) & Latin",
            languageNameEs = "Griego Koiné (Lucas 1:28, 42) y Latín",
            languageCode = "grc / la",
            isRtl = false,
            originalScript = "Χαῖρε, κεχαριτωμένη, ὁ Κύριος μετὰ σοῦ· εὐλογημένη σὺ ἐν γυναιξὶν καὶ εὐλογημένος ὁ καρπὸς τῆς κοιλίας σου, Ἰησοῦς.\n\nAve Maria, gratia plena, Dominus tecum. Benedicta tu in mulieribus, et benedictus fructus ventris tui, Iesus. Sancta Maria, Mater Dei, ora pro nobis peccatoribus, nunc et in hora mortis nostrae. Amen.",
            transliteration = "Chaire, kecharitōménē, ho Kýrios metà soū; eulogēménē sỳ en gynaixìn kaì eulogēménos ho karpòs tēs koilías sou, Iēsoūs.",
            pronunciationGuideEn = "KHEH-reh, keh-khah-ree-toh-MEH-nee, oh KEE-ree-ohs meh-TAH soo. Latin: AH-veh Mah-REE-ah, GRAH-tsee-ah PLEH-nah.",
            pronunciationGuideEs = "Griego: JÉ-re, ke-ja-ri-to-MÉ-ni, o KÍ-ri-os me-TÁ su. Latín: Á-ve Ma-RÍ-a, GRÁ-tsi-a PLÉ-na.",
            historicalOriginEn = "Combines Archangel Gabriel's Greek salutation (Luke 1:28) and St. Elizabeth's blessing (Luke 1:42), completed with the Church's petition at the Council of Ephesus (431 AD).",
            historicalOriginEs = "Une el saludo griego del Arcángel Gabriel (Lucas 1:28) y la bendición de Santa Isabel (Lucas 1:42), completado tras el Concilio de Éfeso (431 d.C.).",
            ttsLocaleTag = "el-GR",
            spokenPhoneticText = "Χαῖρε, κεχαριτωμένη, ὁ Κύριος μετὰ σοῦ, εὐλογημένη σὺ ἐν γυναιξὶν καὶ εὐλογημένος ὁ καρπὸς τῆς κοιλίας σου."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_glory_be",
            matchingKeywords = listOf("pr_glory_be", "glory be", "gloria al padre", "doxology"),
            languageNameEn = "Koine Greek & Ecclesiastical Latin",
            languageNameEs = "Griego Koiné y Latín Eclesiástico",
            languageCode = "grc / la",
            isRtl = false,
            originalScript = "Δόξα Πατρὶ καὶ Υἱῷ καὶ Ἁγίῳ Πνεύματι, καὶ νῦν καὶ ἀεὶ καὶ εἰς τοὺς αἰῶνας τῶν αἰώνων. Ἀμήν.\n\nGloria Patri, et Filio, et Spiritui Sancto. Sicut erat in principio, et nunc, et semper, et in saecula saeculorum. Amen.",
            transliteration = "Dóxa Patrì kaì Huiō kaì Hagíō Pneúmati, kaì nŷn kaì aeì kaì eis toùs aiōnas tōn aiōnōn. Amēn.",
            pronunciationGuideEn = "DHOX-ah Pah-TREE keh ee-OH keh ah-GEE-oh PNEV-mah-tee. Latin: GLOH-ree-ah PAH-tree, et FEE-lee-oh.",
            pronunciationGuideEs = "Griego: DÓK-sa Pa-TRÍ ke i-Ó ke a-GUÍ-o PNÉV-ma-ti. Latín: GLÓ-ri-a PÁ-tri, et FÍ-li-o.",
            historicalOriginEn = "Ancient Christian Lesser Doxology attested by St. Basil the Great (4th century) and chanted daily in Eastern and Western liturgy.",
            historicalOriginEs = "Antigua Doxología Menor cristiana atestiguada por San Basilio Magno (siglo IV) y cantada a diario en Oriente y Occidente.",
            ttsLocaleTag = "el-GR",
            spokenPhoneticText = "Δόξα Πατρὶ καὶ Υἱῷ καὶ Ἁγίῳ Πνεύματι, καὶ νῦν καὶ ἀεὶ καὶ εἰς τοὺς αἰῶνας τῶν αἰώνων. Ἀμήν."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_nicene_creed",
            matchingKeywords = listOf("nicene", "nicea", "credo niceno", "symbolum"),
            languageNameEn = "Koine Greek (Councils of Nicaea 325 & Constantinople 381)",
            languageNameEs = "Griego Koiné (Concilios de Nicea 325 y Constantinopla 381)",
            languageCode = "grc",
            isRtl = false,
            originalScript = "Πιστεύομεν εἰς ἕνα Θεόν, Πατέρα παντοκράτορα, ποιητὴν οὐρανοῦ καὶ γῆς, ὁρατῶν τε πάντων καὶ ἀοράτων. Καὶ εἰς ἕνα Κύριον Ἰησοῦν Χριστόν, τὸν Υἱὸν τοῦ Θεοῦ τὸν μονογενῆ... Φῶς ἐκ Φωτός, Θεὸν ἀληθινὸν ἐκ Θεοῦ ἀληθινοῦ, γεννηθέντα οὐ ποιηθέντα, ὁμοούσιον τῷ Πατρί.",
            transliteration = "Pisteúomen eis héna Theón, Patéra pantokrátora, poiētḕn ouranoū kaì gēs... Phōs ek Phōtós, Theòn alēthinòn ek Theoū alēthinoū, gennēthénta ou poiēthénta, homooúsion tō Patrí.",
            pronunciationGuideEn = "Pee-STEV-oh-men ees EH-nah Theh-OHN, Pah-TEH-rah pahn-toh-KRAH-toh-rah... Fohs ek Foh-TOHS, oh-moh-OO-see-ohn toh Pah-TREE.",
            pronunciationGuideEs = "Pi-STÉV-o-men is É-na Ze-ÓN, Pa-TÉ-ra pan-to-KRÁ-to-ra... Fos ek Fo-TÓS, o-mo-Ú-si-on to Pa-TRÍ.",
            historicalOriginEn = "Promulgated in Greek by the First Council of Nicaea (325 AD) and completed at Constantinople (381 AD) as the universal profession of Christian faith.",
            historicalOriginEs = "Promulgado en griego en el Primer Concilio de Nicea (325 d.C.) y completado en Constantinopla (381 d.C.).",
            ttsLocaleTag = "el-GR",
            spokenPhoneticText = "Πιστεύομεν εἰς ἕνα Θεόν, Πατέρα παντοκράτορα, ποιητὴν οὐρανοῦ καὶ γῆς, Φῶς ἐκ Φωτός, Θεὸν ἀληθινὸν ἐκ Θεοῦ ἀληθινοῦ."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_sub_tuum",
            matchingKeywords = listOf("sub tuum", "bajo tu amparo", "protection", "patronage", "marian"),
            languageNameEn = "Koine Greek (Egyptian Papyrus c. 250 AD)",
            languageNameEs = "Griego Koiné (Papiro Egipcio c. 250 d.C.)",
            languageCode = "grc",
            isRtl = false,
            originalScript = "Ὑπὸ τὴν σὴν εὐσπλαγχνίαν καταφεύγομεν, Θεοτόκε· τὰς ἡμῶν ἱκεσίας μὴ παρίδῃς ἐν περιστάσει, ἀλλ' ἐκ κινδύνων λύτρωσαι ἡμᾶς, μόνη ἁγνή, μόνη εὐλογημένη.",
            transliteration = "Hypò tḕn sḕn eusplanchnían katapheúgomen, Theotóke; tàs hēmōn hikesías mḕ parídēs en peristásei, all' ek kindýnōn lýtrōsai hēmās, mónē hagnḗ, mónē eulogēménē.",
            pronunciationGuideEn = "Ee-POH teen seen ev-splankh-NEE-ahn kah-tah-FEV-goh-men, Theh-oh-TOH-keh.",
            pronunciationGuideEs = "I-PÓ tin sin ev-splanj-NÍ-an ka-ta-FÉV-go-men, Ze-o-TÓ-ke.",
            historicalOriginEn = "The oldest surviving hymn to the Virgin Mary (Rylands Papyrus 470, Egypt, c. 250 AD), calling her Theotokos (Mother of God).",
            historicalOriginEs = "El himno mariano más antiguo conservado (Papiro Rylands 470, Egipto, c. 250 d.C.), invocándola como Theotokos.",
            ttsLocaleTag = "el-GR",
            spokenPhoneticText = "Ὑπὸ τὴν σὴν εὐσπλαγχνίαν καταφεύγομεν, Θεοτόκε· ἐκ κινδύνων λύτρωσαι ἡμᾶς, μόνη ἁγνή, μόνη εὐλογημένη."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_jesus_prayer",
            matchingKeywords = listOf("jesus prayer", "oración de jesús", "kyrie", "lord have mercy", "señor ten piedad", "hesych"),
            languageNameEn = "Koine Greek (Desert Fathers & Philokalia)",
            languageNameEs = "Griego Koiné (Padres del Desierto y Filocalia)",
            languageCode = "grc",
            isRtl = false,
            originalScript = "Κύριε Ἰησοῦ Χριστέ, Υἱὲ τοῦ Θεοῦ, ἐλέησόν με τὸν ἁμαρτωλόν.\n\nΚύριε ἐλέησον · Χριστὲ ἐλέησον · Κύριε ἐλέησον.",
            transliteration = "Kýrie Iēsoū Christé, Huiè toū Theoū, eléēsón me tòn hamartōlón. Kýrie eléēson.",
            pronunciationGuideEn = "KEE-ree-eh Ee-ee-SOO Khree-STEH, ee-EH too Theh-OO, eh-LEH-ee-sohn meh tohn ah-mahr-toh-LOHN.",
            pronunciationGuideEs = "KÍ-ri-e I-i-SÚ Jri-STÉ, i-É tu Ze-Ú, e-LÉ-i-son me ton a-mar-to-LÓN.",
            historicalOriginEn = "Rooted in Luke 18:13 & 18:38 and cultivated by the 4th–6th century Egyptian and Mount Sinai Desert Fathers.",
            historicalOriginEs = "Arraigada en Lucas 18:13 y 18:38 y cultivada por los Padres del Desierto de Egipto y el Sinaí (siglos IV–VI).",
            ttsLocaleTag = "el-GR",
            spokenPhoneticText = "Κύριε Ἰησοῦ Χριστέ, Υἱὲ τοῦ Θεοῦ, ἐλέησόν με τὸν ἁμαρτωλόν."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_magnificat",
            matchingKeywords = listOf("magnificat", "magníficat", "canticle of mary", "cántico de maría"),
            languageNameEn = "Koine Greek (Luke 1:46–55)",
            languageNameEs = "Griego Koiné (Lucas 1:46–55)",
            languageCode = "grc",
            isRtl = false,
            originalScript = "Μεγαλύνει ἡ ψυχή μου τὸν Κύριον, καὶ ἠγαλλίασεν τὸ πνεῦμά μου ἐπὶ τῷ Θεῷ τῷ σωτῆρί μου, ὅτι ἐπέβλεψεν ἐπὶ τὴν ταπείνωσιν τῆς δούλης αὐτοῦ· ἰδοὺ γὰρ ἀπὸ τοῦ νῦν μακαριοῦσίν με πᾶσαι αἱ γενεαί.",
            transliteration = "Megalýnei hē psychḗ mou tòn Kýrion, kaì ēgallíasen tò pneūmá mou epì tō Theō tō sōtērī mou.",
            pronunciationGuideEn = "Meh-gah-LEE-nee ee psee-KHEE moo tohn KEE-ree-ohn, keh ee-gah-LEE-ah-sen toh PNEV-mah moo.",
            pronunciationGuideEs = "Me-ga-LÍ-ni i psi-JÍ mu ton KÍ-ri-on, ke i-ga-LÍ-a-sen to PNÉV-ma mu.",
            historicalOriginEn = "The Canticle of the Blessed Virgin Mary at the Visitation to St. Elizabeth, recorded in Luke 1:46–55.",
            historicalOriginEs = "Cántico de la Santísima Virgen María en la Visitación a Santa Isabel, registrado en Lucas 1:46–55.",
            ttsLocaleTag = "el-GR",
            spokenPhoneticText = "Μεγαλύνει ἡ ψυχή μου τὸν Κύριον, καὶ ἠγαλλίασεν τὸ πνεῦμά μου ἐπὶ τῷ Θεῷ τῷ σωτῆρί μου."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_trisagion",
            matchingKeywords = listOf("trisagion", "trisagio", "holy god", "santo dios", "holy mighty"),
            languageNameEn = "Byzantine Koine Greek (5th Century)",
            languageNameEs = "Griego Bizantino (Siglo V)",
            languageCode = "grc",
            isRtl = false,
            originalScript = "Ἅγιος ὁ Θεός, Ἅγιος Ἰσχυρός, Ἅγιος Ἀθάνατος, ἐλέησον ἡμᾶς. (×3)",
            transliteration = "Hágios ho Theós, Hágios Ischyrós, Hágios Athánatos, eléēson hēmās.",
            pronunciationGuideEn = "AH-gee-ohs oh Theh-OHS, AH-gee-ohs Ees-khee-ROHS, AH-gee-ohs Ah-THAH-nah-tohs, eh-LEH-ee-sohn ee-MAHS.",
            pronunciationGuideEs = "Á-gui-os o Ze-ÓS, Á-gui-os Is-ji-RÓS, Á-gui-os A-ZÁ-na-tos, e-LÉ-i-son i-MÁS.",
            historicalOriginEn = "Ancient Thrice-Holy Hymn chanted in the Divine Liturgy of St. John Chrysostom and Good Friday Reproaches since the Council of Chalcedon (451 AD).",
            historicalOriginEs = "Antiguo Himno Tres Veces Santo cantado en la Divina Liturgia y el Viernes Santo desde el Concilio de Calcedonia (451 d.C.).",
            ttsLocaleTag = "el-GR",
            spokenPhoneticText = "Ἅγιος ὁ Θεός, Ἅγιος Ἰσχυρός, Ἅγιος Ἀθάνατος, ἐλέησον ἡμᾶς."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_aaronic_blessing",
            matchingKeywords = listOf("aaronic", "aaron", "blessing", "bendición", "numbers 6", "keep you", "shine upon"),
            languageNameEn = "Biblical Hebrew (Numbers 6:24–26)",
            languageNameEs = "Hebreo Bíblico (Números 6:24–26)",
            languageCode = "he",
            isRtl = true,
            originalScript = "יְבָרֶכְךָ יְהוָה וְיִשְׁמְרֶךָ׃\nיָאֵר יְהוָה פָּנָיו אֵלֶיךָ וִיחֻנֶּךָּ׃\nיִשָּׂא יְהוָה פָּנָיו אֵלֶיךָ וְיָשֵׂם לְךָ שָׁלוֹם׃",
            transliteration = "Yevarekhekha Adonai veyishmerekha. Ya'er Adonai panav eleykha vikhuneka. Yissa Adonai panav eleykha veyasem lekha shalom.",
            pronunciationGuideEn = "Yeh-vah-rekh-KHAH Ah-doh-NAI veh-yeesh-meh-REH-khah. Yah-EHR Ah-doh-NAI pah-NAHV eh-LEH-khah... Shah-LOHM.",
            pronunciationGuideEs = "Ye-va-rej-JÁ A-do-NÁI ve-yish-me-RÉ-ja. Ya-ÉR A-do-NÁI pa-NÁV e-LÉ-ja... Sha-LÓM.",
            historicalOriginEn = "The Priestly Blessing commanded by God to Moses and Aaron (Numbers 6:24–26); inscribed on the 7th-century BC Ketef Hinnom silver scrolls in Jerusalem.",
            historicalOriginEs = "Bendición sacerdotal entregada a Moisés y Aarón (Números 6:24–26); grabada en los rollos de plata de Ketef Hinnom (siglo VII a.C.).",
            ttsLocaleTag = "he-IL",
            spokenPhoneticText = "יְבָרֶכְךָ יְהוָה וְיִשְׁמְרֶךָ. יָאֵר יְהוָה פָּנָיו אֵלֶיךָ וִיחֻנֶּךָּ. יִשָּׂא יְהוָה פָּנָיו אֵלֶיךָ וְיָשֵׂם לְךָ שָׁלוֹם."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_shema_psalm",
            matchingKeywords = listOf("shema", "psalm 23", "salmo 23", "psalm 91", "salmo 91", "shepherd", "pastor", "israel"),
            languageNameEn = "Biblical Hebrew (Deut 6:4 & Psalm 23)",
            languageNameEs = "Hebreo Bíblico (Deut 6:4 y Salmo 23)",
            languageCode = "he",
            isRtl = true,
            originalScript = "שְׁמַע יִשְׂרָאֵל יְהוָה אֱלֹהֵינוּ יְהוָה אֶחָד׃\nמִזְמוֹר לְדָוִד יְהוָה רֹעִי לֹא אֶחְסָר׃ בִּנְאוֹת דֶּשֶׁא יַרְבִּיצֵנִי עַל־מֵי מְנֻחוֹת יְנַהֲלֵנִי׃",
            transliteration = "Shema Yisrael, Adonai Eloheinu, Adonai Echad.\nMizmor leDavid: Adonai ro'i lo echsar; bin'ot deshe yarbitzeni, al-mei menuchot yenahaleni.",
            pronunciationGuideEn = "Sh'MAH Yees-rah-EHL, Ah-doh-NAI Eh-loh-HEH-noo, Ah-doh-NAI Eh-KHAHD. Ah-doh-NAI roh-EE loh ekh-SAHR.",
            pronunciationGuideEs = "Sh'MÁ Yis-ra-ÉL, A-do-NÁI E-lo-JÉ-nu, A-do-NÁI E-JÁD. A-do-NÁI ro-Í lo ej-SÁR.",
            historicalOriginEn = "The Shema Yisrael (Deuteronomy 6:4), affirmed by Jesus as the Greatest Commandment (Mark 12:29), paired with King David's Hebrew Psalm 23.",
            historicalOriginEs = "El Shemá Israel (Deuteronomio 6:4), proclamado por Jesús como el primer mandamiento, junto al Salmo 23 de David.",
            ttsLocaleTag = "he-IL",
            spokenPhoneticText = "שְׁמַע יִשְׂרָאֵל יְהוָה אֱלֹהֵינוּ יְהוָה אֶחָד. יְהוָה רֹעִי לֹא אֶחְסָר."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_guadalupe_nahuatl",
            matchingKeywords = listOf("guadalupe", "juan diego", "tepeyac", "nican mopohua"),
            languageNameEn = "Classical Nahuatl (Nican Mopohua, 1531)",
            languageNameEs = "Náhuatl Clásico (Nican Mopohua, 1531)",
            languageCode = "nah",
            isRtl = false,
            originalScript = "¿Cuix amo nican nica nimonantzin? ¿Cuix amo nocehuallotitlan, noecauhyotitlan in tica? ¿Cuix amo nehuatl in nimopaccayeliz? ¿Cuix amo nocuexanco, nomamalhuazco in tica? ¿Cuix oc itla in motech monequi?",
            transliteration = "Kwīx ahmo nīcān nica nimonantzin? Kwīx ahmo nocēhuallōtitlan, noēcauhyōtitlan in tica? Kwīx ahmo nehuātl in nimopaccāyeliz?",
            pronunciationGuideEn = "Kweesh AH-moh NEE-kahn NEE-kah nee-moh-NAHN-tseen? ('x' sounds like 'sh'; 'tz' like 'ts' in cats). Spoken gently like Mexican Spanish vowels.",
            pronunciationGuideEs = "Kuish Á-mo NÍ-kan NÍ-ka ni-mo-NÁN-tsin ('x' suena 'sh'; 'tz' como 'ts'). Vocales claras como el español mexicano.",
            historicalOriginEn = "Our Lady of Guadalupe's tender maternal words spoken in Classical Nahuatl to St. Juan Diego at Tepeyac on December 12, 1531 (Nican Mopohua §119).",
            historicalOriginEs = "Palabras maternales de Nuestra Señora de Guadalupe en náhuatl clásico a San Juan Diego en el Tepeyac el 12 de diciembre de 1531 (Nican Mopohua §119).",
            ttsLocaleTag = "es-MX",
            spokenPhoneticText = "Cuish amo nican nica nimonantsin? Cuish amo nocehualotitlan in tica? Cuish amo nehuatl in nimopacayelis?"
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_divine_mercy_polish",
            matchingKeywords = listOf("divine mercy", "divina misericordia", "faustina", "chaplet of divine mercy"),
            languageNameEn = "Polish (St. Faustina Kowalska, Diary §476, 1935)",
            languageNameEs = "Polaco (Santa Faustina Kowalska, Diario §476, 1935)",
            languageCode = "pl",
            isRtl = false,
            originalScript = "Ojcze Przedwieczny, ofiaruję Ci Ciało i Krew, Duszę i Bóstwo najmilszego Syna Twojego, a Pana naszego Jezusa Chrystusa, na przebłaganie za grzechy nasze i całego świata.\n\nDla Jego bolesnej męki, miej miłosierdzie dla nas i całego świata.\nJezu, ufam Tobie!",
            transliteration = "Oycze Pshed-vyetch-ny, ofyaruyeh Tchee Tchyaw-woh ee Kref... Dla Yego bolesney menkee, myey mee-woh-sherdzyeh dla nas ee tsah-weh-go shvyah-tah. Yezu, ufam Tobye!",
            pronunciationGuideEn = "OY-cheh pshed-VYECH-nih... Dlah YEH-goh boh-LES-ney MEN-kee, myey mee-woh-SHER-dzeh dlah nahs... YEH-zoo, OO-fahm TOH-byeh!",
            pronunciationGuideEs = "ÓY-che pshed-VIECH-ni... Dla YÉ-go bo-LÉS-ney MÉN-ki, miey mi-uo-SHÉR-dse dla nas... YÉ-su, Ú-fam TÓ-bie!",
            historicalOriginEn = "Dictated in Vilnius on September 13–14, 1935, and recorded in Polish by St. Maria Faustina Kowalska in Diary §476.",
            historicalOriginEs = "Recibida en Vilna el 13–14 de septiembre de 1935 y escrita en polaco por Santa María Faustina Kowalska en su Diario §476.",
            ttsLocaleTag = "pl-PL",
            spokenPhoneticText = "Ojcze Przedwieczny, ofiaruję Ci Ciało i Krew, Duszę i Bóstwo najmilszego Syna Twojego, a Pana naszego Jezusa Chrystusa. Dla Jego bolesnej męki, miej miłosierdzie dla nas i całego świata. Jezu, ufam Tobie!"
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_french_montfort_therese",
            matchingKeywords = listOf("montfort", "miraculous medal", "medalla milagrosa", "therese", "térèse", "teresita", "peace prayer", "instrument of your peace", "instrumento de tu paz", "lourdes", "bernadette"),
            languageNameEn = "French (St. Louis de Montfort 1712 / Rue du Bac 1830 / St. Thérèse 1895)",
            languageNameEs = "Francés (San Luis de Montfort 1712 / Medalla Milagrosa 1830 / Santa Teresita 1895)",
            languageCode = "fr",
            isRtl = false,
            originalScript = "Ô Marie, conçue sans péché, priez pour nous qui avons recours à vous.\n\nSeigneur, faites de moi un instrument de votre paix : là où est la haine, que je mette l'amour.\nJe m'offre en victime d'holocauste à votre Amour Miséricordieux, ô mon Dieu !",
            transliteration = "Oh Mah-ree, kohn-soo sahn peh-sheh, pree-yeh poor noo kee ah-vohn reh-koor ah voo. Seh-nyuhr, feht deh mwah uhn an-stroo-mahn deh voh-treh peh.",
            pronunciationGuideEn = "Oh Mah-REE, kohn-SOO sahn peh-SHEH, pree-YEH poor noo kee ah-VOHN reh-KOOR ah voo.",
            pronunciationGuideEs = "O Ma-RÍ, kon-SÚ san pe-SHÉ, pri-YÉ pur nu ki a-VÓN re-KÚR a vu.",
            historicalOriginEn = "Preserves classic French Marian and mystical devotions: St. Louis de Montfort's Total Consecration (1712), the Miraculous Medal prayer (Paris, 1830), St. Thérèse's Act of Oblation (1895), and the 1912 Prayer for Peace.",
            historicalOriginEs = "Preserva las devociones francesas clásicas: Consagración de Montfort (1712), Medalla Milagrosa (1830), Ofrenda de Santa Teresita (1895) y la Oración por la Paz (1912).",
            ttsLocaleTag = "fr-FR",
            spokenPhoneticText = "Ô Marie, conçue sans péché, priez pour nous qui avons recours à vous. Seigneur, faites de moi un instrument de votre paix."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_italian_francis_pio",
            matchingKeywords = listOf("francis", "francisco", "canticle", "cántico", "padre pio", "stay with me", "quédate conmigo", "anthony", "antonio", "rita", "clare", "clara"),
            languageNameEn = "Italian (St. Francis 1225 & St. Padre Pio)",
            languageNameEs = "Italiano (San Francisco 1225 y San Padre Pío)",
            languageCode = "it",
            isRtl = false,
            originalScript = "Altissimu, onnipotente, bon Signore, tue so' le laude, la gloria e l'honore et onne benedictione. Laudato si', mi' Signore, cum tucte le tue creature.\n\nResta con me, Signore, perché è necessaria la Tua presenza per non dimenticarti.",
            transliteration = "Ahl-TEES-see-moo, ohn-nee-poh-TEN-teh, bohn See-NYOH-reh... Lah-oo-DAH-toh see, mee See-NYOH-reh. REH-stah kohn meh, See-NYOH-reh.",
            pronunciationGuideEn = "Ahl-TEES-see-moo... Lah-oo-DAH-toh see, mee See-NYOH-reh. REH-stah kohn meh, See-NYOH-reh ('gn' like 'ny' in canyon).",
            pronunciationGuideEs = "Al-TÍ-si-mu... Lau-DÁ-to si, mi Si-ÑÓ-re. RÉS-ta kon me, Si-ÑÓ-re.",
            historicalOriginEn = "Composed in Umbrian Italian by St. Francis of Assisi (Canticle of the Sun, 1225) and St. Pio of Pietrelcina's after-Communion prayer 'Resta con me, Signore'.",
            historicalOriginEs = "Escrito en italiano umbro por San Francisco de Asís (Cántico de las Criaturas, 1225) y la oración post-comunión de San Padre Pío.",
            ttsLocaleTag = "it-IT",
            spokenPhoneticText = "Altissimo, onnipotente, buon Signore, laudato si', mio Signore, con tutte le tue creature. Resta con me, Signore, perché è necessaria la Tua presenza."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_castilian_teresa_ignatius",
            matchingKeywords = listOf("teresa", "ávila", "avila", "nada te turbe", "let nothing disturb", "ignatius", "ignacio", "suscipe", "tomad", "take lord"),
            languageNameEn = "Castilian Spanish (St. Teresa of Ávila & St. Ignatius of Loyola)",
            languageNameEs = "Español Castellano (Santa Teresa de Ávila y San Ignacio de Loyola)",
            languageCode = "es",
            isRtl = false,
            originalScript = "Nada te turbe, nada te espante, todo se pasa, Dios no se muda; la paciencia todo lo alcanza; quien a Dios tiene nada le falta: solo Dios basta.\n\nTomad, Señor, y recibid toda mi libertad, mi memoria, mi entendimiento y toda mi voluntad... Dadme vuestro amor y gracia, que ésta me basta.",
            transliteration = "Nah-dah teh toor-beh, nah-dah teh ehs-pahn-teh... soh-loh Dee-ohs bahs-tah. Toh-mahd, Seh-nyohr, ee reh-see-beed toh-dah mee lee-behr-tahd.",
            pronunciationGuideEn = "NAH-dah teh TOOR-beh, NAH-dah teh ehs-PAHN-teh... SOH-loh DYOHS BAH-stah. Clear, unhurried Castilian vowels.",
            pronunciationGuideEs = "Pronunciación castellana clásica pausada y contemplativa, tal como la escribieron Santa Teresa y San Ignacio en el siglo XVI.",
            historicalOriginEn = "Composed in 16th-century Castilian Spanish by St. Teresa of Ávila ('Nada te turbe') and St. Ignatius of Loyola (Spiritual Exercises, 'Suscipe').",
            historicalOriginEs = "Compuestas en español castellano del siglo XVI por Santa Teresa de Ávila ('Nada te turbe') y San Ignacio de Loyola (Ejercicios Espirituales, 'Tomad, Señor, y recibid').",
            ttsLocaleTag = "es-ES",
            spokenPhoneticText = "Nada te turbe, nada te espante, todo se pasa, Dios no se muda; quien a Dios tiene nada le falta: solo Dios basta. Tomad, Señor, y recibid toda mi libertad."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_portuguese_fatima",
            matchingKeywords = listOf("fatima", "fátima", "my jesus forgive", "oh jesús mío", "angel of fatima", "pardon prayer"),
            languageNameEn = "Portuguese (Fátima Apparitions, 1916–1917)",
            languageNameEs = "Portugués (Apariciones de Fátima, 1916–1917)",
            languageCode = "pt",
            isRtl = false,
            originalScript = "Ó meu Jesus, perdoai-nos, livrai-nos do fogo do inferno, levai as almas todas para o Céu e socorrei principalmente as que mais precisarem.\n\nMeu Deus, eu creio, adoro, espero e amo-Vos. Peço-Vos perdão para os que não creem, não adoram, não esperam e não Vos amam.",
            transliteration = "Oh meh-oo Zheh-zoosh, pehr-dwahy-noosh, lee-vrahy-noosh... Meh-oo Deh-oosh, eh-oo kray-oo, ah-doh-roo, ehsh-peh-roo ee ah-moo-voosh.",
            pronunciationGuideEn = "Oh MEH-oo Zheh-ZOOSH, pehr-DWAHY-noosh... MEH-oo DEH-oosh, eh-oo KRAY-oo, ah-DOH-roo, ehsh-PEH-roo ee AH-moo-voosh.",
            pronunciationGuideEs = "O mé-u Ye-ZÚSH, per-DUÁI-nush... Mé-u DÉ-ush, é-u KRÉI-u, a-DÓ-ru, esh-PÉ-ru i Á-mu-vush.",
            historicalOriginEn = "Taught in Portuguese by the Angel of Peace (1916) and Our Lady of Fátima (July 13, 1917) to Saints Francisco, Jacinta, and Servant of God Lúcia.",
            historicalOriginEs = "Enseñadas en portugués por el Ángel de la Paz (1916) y Nuestra Señora de Fátima (13 de julio de 1917) a Francisco, Jacinta y Lucía.",
            ttsLocaleTag = "pt-PT",
            spokenPhoneticText = "Ó meu Jesus, perdoai-nos, livrai-nos do fogo do inferno, levai as almas todas para o Céu. Meu Deus, eu creio, adoro, espero e amo-Vos."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_irish_patrick",
            matchingKeywords = listOf("patrick", "patricio", "breastplate", "coraza", "lorica", "celtic", "brigid"),
            languageNameEn = "Old Irish / Gaelic (Lorica / Fáeth Fiada)",
            languageNameEs = "Irlandés Antiguo / Gaélico (Lorica / Fáeth Fiada)",
            languageCode = "ga",
            isRtl = false,
            originalScript = "Atomriug indiu niurt trén, togairm Trindóite, cretim treodatad, foísitin óendatad i n-dúlemnacht.\nCríst limm, Críst reum, Críst im degaid, Críst indium, Críst íssum, Críst úasum.",
            transliteration = "Ah-tom-ryoog in-dyoo nyoort trayn... Kreest lim, Kreest rev-um, Kreest im de-yid, Kreest in-dyum, Kreest ee-sum, Kreest oo-ah-sum.",
            pronunciationGuideEn = "KREEST lim (Christ with me), KREEST rev-um (before me), KREEST im DEH-yid (behind me), KREEST in-DYUM (within me).",
            pronunciationGuideEs = "KRIST lim (Cristo conmigo), KRIST rév-um (delante de mí), KRIST im DÉ-yid (detrás de mí), KRIST in-DIÚM (en mí).",
            historicalOriginEn = "Attributed to St. Patrick of Ireland (5th century) and preserved in the 11th-century Irish Liber Hymnorum as the Fáeth Fiada ('Deer's Cry').",
            historicalOriginEs = "Atribuida a San Patricio de Irlanda (siglo V) y preservada en el Liber Hymnorum irlandés como el Fáeth Fiada.",
            ttsLocaleTag = "en-IE",
            spokenPhoneticText = "Christ with me, Christ before me, Christ behind me, Christ within me, Christ beneath me, Christ above me."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_latin_apostles_creed",
            matchingKeywords = listOf("apostles", "apóstoles", "creed", "credo"),
            languageNameEn = "Ecclesiastical Latin (Symbolum Apostolorum)",
            languageNameEs = "Latín Eclesiástico (Symbolum Apostolorum)",
            languageCode = "la",
            isRtl = false,
            originalScript = "Credo in Deum Patrem omnipotentem, Creatorem caeli et terrae. Et in Iesum Christum, Filium eius unicum, Dominum nostrum, qui conceptus est de Spiritu Sancto, natus ex Maria Virgine, passus sub Pontio Pilato, crucifixus, mortuus, et sepultus... Credo in Spiritum Sanctum, sanctam Ecclesiam catholicam, sanctorum communionem, remissionem peccatorum, carnis resurrectionem, vitam aeternam. Amen.",
            transliteration = "KREH-doh in DEH-oom PAH-trem ohm-nee-poh-TEN-tem, Kreh-ah-TOH-rem CHEH-lee et TEHR-reh.",
            pronunciationGuideEn = "Roman Latin: 'c' before e/i/ae = 'ch' (caeli = CHEH-lee); 'ae' = 'eh'; 'ti' before vowel = 'tsee'.",
            pronunciationGuideEs = "Latín romano: 'c' ante e/i/ae suena 'ch' (caeli = CHÉ-li); 'ae' = 'e'; 'ti' ante vocal = 'tsi'.",
            historicalOriginEn = "Developed from the Old Roman Baptismal Symbol (2nd–4th centuries) and prayed at the Crucifix of every Holy Rosary.",
            historicalOriginEs = "Desarrollado del Símbolo Bautismal Romano Antiguo (siglos II–IV) y rezado en la cruz de cada Santo Rosario.",
            ttsLocaleTag = "it-IT",
            spokenPhoneticText = "Credo in Deum Patrem omnipotentem, Creatorem caeli et terrae. Et in Iesum Christum, Filium eius unicum, Dominum nostrum. Amen."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_latin_salve_regina",
            matchingKeywords = listOf("salve regina", "hail holy queen", "salve reina", "dios te salve reina"),
            languageNameEn = "Ecclesiastical Latin (11th Century Marian Antiphon)",
            languageNameEs = "Latín Eclesiástico (Antífona Mariana del Siglo XI)",
            languageCode = "la",
            isRtl = false,
            originalScript = "Salve, Regina, Mater misericordiae, vita, dulcedo, et spes nostra, salve. Ad te clamamus exsules filii Hevae. Ad te suspiramus, gementes et flentes in hac lacrimarum valle. Eia, ergo, advocata nostra, illos tuos misericordes oculos ad nos converte. Et Iesum, benedictum fructum ventris tui, nobis post hoc exsilium ostende. O clemens, O pia, O dulcis Virgo Maria.",
            transliteration = "SAHL-veh, Reh-JEE-nah, MAH-tehr mee-zeh-ree-KOHR-dee-eh, VEE-tah, dool-CHEH-doh, et spehs NOH-strah, SAHL-veh.",
            pronunciationGuideEn = "SAHL-veh Reh-JEE-nah ('g' before i = soft 'j'; 'c' before e = 'ch' in dulcedo = dool-CHEH-doh).",
            pronunciationGuideEs = "SÁL-ve Re-YÍ-na ('g' ante i suena suave; 'c' ante e suena 'ch' en dulcedo = dul-CHÉ-do).",
            historicalOriginEn = "Traditionally attributed to Bl. Hermann of Reichenau (1013–1054) and sung at Compline and at the close of the Holy Rosary.",
            historicalOriginEs = "Atribuida tradicionalmente al Beato Hermann de Reichenau (1013–1054) y cantada en Completas y al concluir el Rosario.",
            ttsLocaleTag = "it-IT",
            spokenPhoneticText = "Salve, Regina, Mater misericordiae, vita, dulcedo, et spes nostra, salve. O clemens, O pia, O dulcis Virgo Maria."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_latin_st_michael",
            matchingKeywords = listOf("michael", "miguel", "archangel", "arcángel"),
            languageNameEn = "Ecclesiastical Latin (Pope Leo XIII, 1886)",
            languageNameEs = "Latín Eclesiástico (Papa León XIII, 1886)",
            languageCode = "la",
            isRtl = false,
            originalScript = "Sancte Michael Archangele, defende nos in proelio, contra nequitiam et insidias diaboli esto praesidium. Imperet illi Deus, supplices deprecamur: tuque, Princeps militiae caelestis, Satanam aliosque spiritus malignos, qui ad perditionem animarum pervagantur in mundo, divina virtute, in infernum detrude. Amen.",
            transliteration = "SAHNK-teh MEE-kah-ehl Ahr-KAHN-jeh-leh, deh-FEN-deh nohs in PREH-lee-oh...",
            pronunciationGuideEn = "SAHNK-teh MEE-kah-ehl Ahr-KAHN-jeh-leh; 'proelio' = PREH-lee-oh; 'caelestis' = cheh-LEH-stees.",
            pronunciationGuideEs = "SÁNK-te MÍ-ka-el Ar-KÁN-ye-le; 'proelio' = PRÉ-li-o; 'caelestis' = che-LÉS-tis.",
            historicalOriginEn = "Composed in Latin by Pope Leo XIII in 1886 for the protection of the Church and all faithful families.",
            historicalOriginEs = "Compuesta en latín por el Papa León XIII en 1886 para la protección de la Iglesia y todas las familias.",
            ttsLocaleTag = "it-IT",
            spokenPhoneticText = "Sancte Michael Archangele, defende nos in proelio, contra nequitiam et insidias diaboli esto praesidium. Amen."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_latin_anima_christi",
            matchingKeywords = listOf("anima christi", "alma de cristo", "soul of christ"),
            languageNameEn = "Ecclesiastical Latin (14th Century Eucharistic Prayer)",
            languageNameEs = "Latín Eclesiástico (Oración Eucarística del Siglo XIV)",
            languageCode = "la",
            isRtl = false,
            originalScript = "Anima Christi, sanctifica me. Corpus Christi, salva me. Sanguis Christi, inebria me. Aqua lateris Christi, lava me. Passio Christi, conforta me. O bone Iesu, exaudi me. Intra tua vulnera absconde me. Ne permittas me separari a te. Amen.",
            transliteration = "AH-nee-mah KREE-stee, sahnk-TEE-fee-kah meh. KOHR-poos KREE-stee, SAHL-vah meh.",
            pronunciationGuideEn = "AH-nee-mah KREE-stee, sahnk-TEE-fee-kah meh. 'exaudi' = ek-ZOW-dee.",
            pronunciationGuideEs = "Á-ni-ma KRÍS-ti, sank-TÍ-fi-ka me. KÓR-pus KRÍS-ti, SÁL-va me.",
            historicalOriginEn = "Composed in the early 14th century and placed by St. Ignatius of Loyola at the opening of his Spiritual Exercises.",
            historicalOriginEs = "Compuesta a inicios del siglo XIV y colocada por San Ignacio de Loyola al inicio de sus Ejercicios Espirituales.",
            ttsLocaleTag = "it-IT",
            spokenPhoneticText = "Anima Christi, sanctifica me. Corpus Christi, salva me. Passio Christi, conforta me. O bone Iesu, exaudi me. Amen."
        ),
        OriginalLanguagePrayerRecord(
            id = "orig_latin_memorare_angelus",
            matchingKeywords = listOf("memorare", "acuérdate", "angelus", "ángelus", "regina caeli", "angele dei", "guardian angel", "ángel de la guarda", "requiem", "eternal rest", "te deum", "tantum ergo", "veni creator", "holy spirit", "espíritu santo"),
            languageNameEn = "Ecclesiastical Latin (Liturgical & Devotional Treasury)",
            languageNameEs = "Latín Eclesiástico (Tesoro Litúrgico y Devocional)",
            languageCode = "la",
            isRtl = false,
            originalScript = "Memorare, o piissima Virgo Maria, non esse auditum a saeculo, quemquam ad tua currentem praesidia... esse derelictum.\n\nAngele Dei, qui custos es mei, me, tibi commissum pietate superna, illumina, custodi, rege et guberna. Amen.\n\nVeni, Creator Spiritus, mentes tuorum visita, imple superna gratia, quae tu creasti pectora.",
            transliteration = "Meh-moh-RAH-reh, oh pee-EES-see-mah VEER-goh Mah-REE-ah. AHN-jeh-leh DEH-ee, kwee KOO-stohs ehs MEH-ee. VEH-nee Kreh-AH-tohr SPEE-ree-toos.",
            pronunciationGuideEn = "Smooth Italianate vowels: A=ah, E=eh, I=ee, O=oh, U=oo; 'gn' = ny; 'c' before e/i = ch.",
            pronunciationGuideEs = "Vocales claras al estilo italiano: A, E, I, O, U; 'c' ante e/i = ch; 'g' ante e/i = y suave.",
            historicalOriginEn = "Classical Ecclesiastical Latin treasury uniting the Memorare, Angelus/Regina Caeli, Angele Dei, Requiem, Te Deum, Tantum Ergo (St. Thomas Aquinas), and Veni Creator Spiritus.",
            historicalOriginEs = "Tesoro clásico en latín eclesiástico que reúne Memorare, Ángelus/Regina Caeli, Angele Dei, Réquiem, Te Deum, Tantum Ergo y Veni Creator Spiritus.",
            ttsLocaleTag = "it-IT",
            spokenPhoneticText = "Memorare, o piissima Virgo Maria. Angele Dei, qui custos es mei, illumina, custodi, rege et guberna. Veni, Creator Spiritus. Amen."
        )
    )

    val solemnLatinConsecrations: List<SolemnLatinConsecration> = listOf(
        SolemnLatinConsecration(
            id = "lat_cons_sacred_heart",
            titleLatin = "Actus Consecrationis ad Sacratissimum Cor Iesu",
            titleEn = "Act of Consecration to the Most Sacred Heart of Jesus",
            titleEs = "Acto de Consagración al Sacratísimo Corazón de Jesús",
            authorAndYearEn = "Pope Leo XIII • Encyclical Annum Sacrum (1899)",
            authorAndYearEs = "Papa León XIII • Encíclica Annum Sacrum (1899)",
            latinText = "Iesu dulcissime, Redemptor generis humani, respice nos ante altare tuum humillime provolutos. Tui sumus, tui esse volumus; quo autem tibi coniuncti firmius esse possimus, en hodie sacratissimo Cordi tuo se quisque nostrum sponte consecrat.\n\nTe quidem multi neverunt numquam; te, spretis mandatis tuis, multi repudiarunt. Miserere utrorumque, benignissime Iesu; atque ad sanctissimum Cor tuum rape universos. Rex esto, Domine, nec fidelium tantum qui nullo tempore discessere a te, sed etiam prodigorum filiorum qui te reliquerunt: fac hos, ut domum paternam cito repetant, ne miseria et fame pereant. Largire, Domine, Ecclesiae tuae securam cum incolumitate libertatem; largire cunctis gentibus tranquillitatem ordinis: perfice, ut ab utroque terrae vertice una resonet vox: Sit laus divino Cordi, per quod nobis parta salus: ipsi gloria et honor in saecula. Amen.",
            phoneticGuide = "YEH-zoo dool-CHEES-see-meh, Reh-DEMP-tohr JEH-neh-rees oo-MAH-nee, REH-spee-cheh nohs AHN-teh ahl-TAH-reh TOO-oom oo-MEEL-lee-meh proh-voh-LOO-tohs. TOO-ee SOO-moos, TOO-ee EHS-seh voh-LOO-moos...",
            translationEn = "Most sweet Jesus, Redeemer of the human race, look down upon us humbly prostrate before Your altar. We are Yours, and Yours we wish to be; but to be more surely united with You, behold each one of us freely consecrates himself today to Your Most Sacred Heart. Many indeed have never known You; many too, despising Your precepts, have rejected You. Have mercy on them all, most merciful Jesus, and draw them to Your Sacred Heart. Be King, O Lord, not only of the faithful who have never forsaken You, but also of the prodigal children who have abandoned You. Grant, O Lord, to Your Church assurance of freedom and immunity from harm; give peace and order to all nations, and make the earth resound from pole to pole with one cry: Praise to the Divine Heart that wrought our salvation; to It be glory and honor forever. Amen.",
            translationEs = "Dulcísimo Jesús, Redentor del género humano, míranos humildemente postrados ante tu altar. Tuyos somos y tuyos queremos ser; y a fin de poder vivir más estrechamente unidos a Ti, todos y cada uno espontáneamente nos consagramos en este día a tu Sacratísimo Corazón. Muchos, por desgracia, jamás te han conocido; muchos, despreciando tus mandamientos, te han desechado. Oh Jesús benignísimo, compadécete de los unos y de los otros, y atráelos a todos a tu Corazón Santísimo. Sé Rey, Señor, no solo de los hijos fieles que jamás se han alejado de Ti, sino también de los pródigos que te han abandonado. Concede, Señor, incolumidad y libertad segura a tu Iglesia; concede a todos los pueblos la tranquilidad en el orden; haz que del uno al otro confín de la tierra no resuene sino esta voz: Alabado sea el Corazón divino, causa de nuestra salud; a Él se entonen cánticos de honor y de gloria por los siglos de los siglos. Amén.",
            historicalNoteEn = "Promulgated worldwide on June 11, 1899 by Pope Leo XIII to consecrate the entire human family to the Most Sacred Heart of Jesus.",
            historicalNoteEs = "Promulgada mundialmente el 11 de junio de 1899 por el Papa León XIII para consagrar a toda la humanidad al Sagrado Corazón de Jesús.",
            artworkRes = R.drawable.img_classical_good_shepherd_1798037955611
        ),
        SolemnLatinConsecration(
            id = "lat_cons_immaculate_heart",
            titleLatin = "Consecratio ad Cor Immaculatum Mariae (Totus Tuus)",
            titleEn = "Consecration to the Immaculate Heart of Mary — Totus Tuus",
            titleEs = "Consagración al Corazón Inmaculado de María — Totus Tuus",
            authorAndYearEn = "St. Louis-Marie de Montfort (1712) • Fatima & St. John Paul II",
            authorAndYearEs = "San Luis María de Montfort (1712) • Fátima y San Juan Pablo II",
            latinText = "Totus tuus ego sum, et omnia mea tua sunt. Accipio te in mea omnia. Praebe mihi cor tuum, Maria.\n\nO Virgo Maria, Mater Dei et Mater nostra dulcissima, hodie in conspectu totius curiae caelestis, eligo te in Matrem et Dominam meam. Tibi trado atque consecro, plena cum subiectione et amore, corpus meum et animam meam, bona mea interiora et exteriora, necnon valorem omnium bonarum actionum mearum praeteritarum, praesentium et futurarum. Cor Immaculatum Mariae, sis refugium nostrum et via quae nos ducit ad Deum. Amen.",
            phoneticGuide = "TOH-toos TOO-oos EH-goh soom, et OHM-nee-ah MEH-ah TOO-ah soont. Ahk-CHEE-pee-oh teh in MEH-ah OHM-nee-ah. PREH-beh MEE-hee kohr TOO-oom, Mah-REE-ah.",
            translationEn = "I belong entirely to You, and all that I have is Yours. I take You for my all. O Mary, give me Your heart. O Virgin Mary, Mother of God and our sweetest Mother, today in the presence of all the heavenly court, I choose You for my Mother and Queen. I deliver and consecrate to You, with complete devotion and love, my body and soul, my interior and exterior goods, and even the value of all my good actions, past, present, and future. Immaculate Heart of Mary, be our refuge and the way that leads us to God. Amen.",
            translationEs = "Todo tuyo soy, y todo lo mío es tuyo. Te recibo en todo lo mío. Dame tu corazón, oh María. Oh Virgen María, Madre de Dios y Madre nuestra dulcísima, hoy en presencia de toda la corte celestial, te elijo por Madre y Señora mía. Te entrego y consagro, con plena sumisión y amor, mi cuerpo y mi alma, mis bienes interiores y exteriores, y aun el valor de todas mis buenas acciones pasadas, presentes y futuras. Corazón Inmaculado de María, sé nuestro refugio y el camino que nos conduce a Dios. Amén.",
            historicalNoteEn = "Unites St. Louis de Montfort's classic Totus Tuus formula (the episcopal motto of St. John Paul II) with Our Lady of Fatima's promise of peace.",
            historicalNoteEs = "Une la fórmula Totus Tuus de San Luis de Montfort (lema de San Juan Pablo II) con la promesa de paz de Nuestra Señora de Fátima.",
            artworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654
        ),
        SolemnLatinConsecration(
            id = "lat_cons_holy_family",
            titleLatin = "Consecratio Familiae ad Sacram Familiam",
            titleEn = "Consecration of the Family to the Holy Family",
            titleEs = "Consagración de la Familia a la Sagrada Familia",
            authorAndYearEn = "Pope Leo XIII • Neminem Fugit (1892)",
            authorAndYearEs = "Papa León XIII • Neminem Fugit (1892)",
            latinText = "O Iesu amantissime, qui ineffabilibus tuis virtutibus et vitae domesticae exemplis Familiam a te in terris electam consecrasti, clementer respice nostram hanc domum, quae ad pedes tuos provoluta te sibi propitium deprecatur. Memento tuam esse hanc domum, quoniam tibi se peculiari cultu devovit ac dedicavit.\n\nEam benignus tuere, ab omni periculo eripe, in necessitatibus adiuva, eique virtutem tribue ut in tuae Sanctae Familiae imitatione constanter perseveret, ita ut tibi fideliter in terris adhaerens ac serviens, te demum in caelis perpetuo laudare valeat. O Maria, Mater dulcissima, tuum imploramus praesidium; tuque etiam, gloriosissime Patriarcha Sancte Ioseph, potenti tuo patrocinio nobis succurre. Amen.",
            phoneticGuide = "Oh YEH-zoo ah-mahn-TEES-see-meh, kwee in-ehf-fah-BEE-lee-boos TOO-ees veer-TOO-tee-boos... Fah-MEE-lee-ahm ah teh in TEHR-rees eh-LEK-tahm kohn-seh-KRAH-stee.",
            translationEn = "O most loving Jesus, who by Your ineffable virtues and by the example of Your domestic life consecrated the Family which You chose on earth, look graciously upon this household, which falls prostrate at Your feet and implores Your favor. Remember that this home belongs to You, for it has specially dedicated and devoted itself to Your love. Protect it in Your kindness, deliver it from every danger, help it in its needs, and grant it strength to persevere constantly in imitating Your Holy Family, so that faithfully serving You on earth, it may praise You eternally in heaven. O Mary, sweetest Mother, we implore Your protection; and You too, most glorious Patriarch St. Joseph, assist us with Your powerful patronage. Amen.",
            translationEs = "Oh Jesús amantísimo, que con tus virtudes inefables y ejemplos de vida doméstica consagraste la Familia elegida por Ti en la tierra, mira clemente a este hogar nuestro que, postrado a tus pies, te suplica que le seas propicio. Acuérdate de que esta casa es tuya, pues a Ti se ha dedicado y consagrado con culto especial. Protégela benignamente, líbrala de todo peligro, ayúdala en sus necesidades y concédele fortaleza para perseverar en la imitación de tu Sagrada Familia, para que sirviéndote fielmente en la tierra pueda alabarte eternamente en el cielo. Oh María, Madre dulcísima, imploramos tu amparo; y tú también, gloriosísimo Patriarca San José, socórrenos con tu poderoso patrocinio. Amén.",
            historicalNoteEn = "Composed by Pope Leo XIII in 1892 to place Christian homes under the model of Nazareth: Jesus, Mary, and Joseph.",
            historicalNoteEs = "Compuesta por el Papa León XIII en 1892 para poner cada hogar cristiano bajo el modelo de Nazaret: Jesús, María y José.",
            artworkRes = R.drawable.img_story_nativity_bethlehem_1798067957102
        ),
        SolemnLatinConsecration(
            id = "lat_cons_st_joseph",
            titleLatin = "Consecratio ad Sanctum Iosephum (Ad te, beate Ioseph)",
            titleEn = "Consecration to St. Joseph — Ad te, beate Ioseph",
            titleEs = "Consagración a San José — Ad te, beate Ioseph",
            authorAndYearEn = "Pope Leo XIII • Quamquam Pluries (1889)",
            authorAndYearEs = "Papa León XIII • Quamquam Pluries (1889)",
            latinText = "Ad te, beate Ioseph, in tribulatione nostra confugimus, atque, implorato Sponsae tuae sanctissimae auxilio, patrocinium quoque tuum fidenter exposcimus.\n\nPer eam, quaesumus, quae te cum immaculata Virgine Dei Genitrice coniunxit, caritatem, perque paternum, quo Puerum Iesum amplexus es, amorem, supplices deprecamur, ut ad hereditatem, quam Iesus Christus acquisivit Sanguine suo, benignus respicias, ac necessitatibus nostris tua virtute et ope succurras. Tuere, o Custos providentissime divinae Familiae, Iesu Christi subolem electam; prohibe a nobis, amantissime Pater, omnem errorum ac corruptelarum luem. Amen.",
            phoneticGuide = "Ahd teh, beh-AH-teh YOH-zef, in tree-boo-lah-tsee-OH-neh NOH-strah kohn-FOO-jee-moos... Pehr EH-ahm, KWEH-zoo-moos, kweh teh koom im-mah-koo-LAH-tah VEER-jee-neh.",
            translationEn = "To you, O blessed Joseph, we have recourse in our affliction, and having implored the help of your most holy Spouse, we now with hearts filled with confidence earnestly beg you also to take us under your protection. By that charity wherewith you were united to the Immaculate Virgin Mother of God, and by that fatherly love with which you cherished the Child Jesus, we beseech you and humbly pray that you would look down with gracious eye upon that inheritance which Jesus Christ purchased by His Blood, and assist us in our needs by your power and strength. Guard, O most watchful Guardian of the Holy Family, the chosen offspring of Jesus Christ; ward off from us, most loving Father, all taint of error and corruption. Amen.",
            translationEs = "A ti, bienaventurado San José, acudimos en nuestra tribulación, y después de implorar el auxilio de tu santísima Esposa, solicitamos también confiadamente tu patrocinio. Por aquella caridad que con la Inmaculada Virgen María, Madre de Dios, te tuvo unido, y por el paterno amor con que abrazaste al Niño Jesús, humildemente te suplicamos que vuelvas benigno los ojos a la herencia que con su Sangre adquirió Jesucristo, y con tu poder y auxilio socorras nuestras necesidades. Protege, oh providentísimo Custodio de la divina Familia, la escogida descendencia de Jesucristo; aparta de nosotros, oh Padre amantísimo, toda mancha de error y corrupción. Amén.",
            historicalNoteEn = "Published in Latin on August 15, 1889 by Pope Leo XIII alongside the encyclical Quamquam Pluries honoring St. Joseph as Patron of the Universal Church.",
            historicalNoteEs = "Publicada en latín el 15 de agosto de 1889 por el Papa León XIII junto a la encíclica Quamquam Pluries en honor a San José.",
            artworkRes = R.drawable.img_story_nativity_bethlehem_1798067957102
        ),
        SolemnLatinConsecration(
            id = "lat_cons_holy_spirit",
            titleLatin = "Consecratio ad Spiritum Sanctum (Veni, Sancte Spiritus)",
            titleEn = "Consecration to the Holy Spirit — Veni, Sancte Spiritus",
            titleEs = "Consagración al Espíritu Santo — Veni, Sancte Spiritus",
            authorAndYearEn = "Golden Sequence of Pentecost (c. 1200) & Traditional Act",
            authorAndYearEs = "Secuencia de Pentecostés (c. 1200) y Acto Tradicional",
            latinText = "Veni, Sancte Spiritus, et emitte caelitus lucis tuae radium. Veni, pater pauperum, veni, dator munerum, veni, lumen cordium. Consolator optime, dulcis hospes animae, dulce refrigerium.\n\nO Spiritus Sancte, Spiritus Lucis et Amoris, tibi hodie consecro intellectum meum, cor meum, voluntatem meam et totam vitam meam in tempore et in aeternitate. Lava quod est sordidum, riga quod est aridum, sana quod est saucium. Da tuis fidelibus, in te confidentibus, sacrum septenarium. Amen.",
            phoneticGuide = "VEH-nee, SAHNK-teh SPEE-ree-toos, et eh-MEET-teh CHEH-lee-toos LOO-chees TOO-eh RAH-dee-oom. VEH-nee, PAH-tehr POW-peh-room.",
            translationEn = "Come, Holy Spirit, and send out from heaven the beam of Your light. Come, Father of the poor, come, Giver of gifts, come, Light of hearts. Greatest Comforter, sweet Guest of the soul, sweet refreshment. O Holy Spirit, Spirit of Light and Love, today I consecrate to You my intellect, my heart, my will, and my whole life in time and eternity. Wash what is stained, water what is dry, heal what is wounded. Give to Your faithful who trust in You Your sevenfold sacred gifts. Amen.",
            translationEs = "Ven, Espíritu Santo, y envía desde el cielo un rayo de tu luz. Ven, Padre de los pobres, ven, Dador de las gracias, ven, Lumbre de los corazones. Consolador buenísimo, dulce huésped del alma, dulce refrigerio. Oh Espíritu Santo, Espíritu de Luz y Amor, hoy te consagro mi entendimiento, mi corazón, mi voluntad y toda mi vida en el tiempo y la eternidad. Lava lo que está manchado, riega lo que es árido, sana lo que está herido. Da a tus fieles que en Ti confían tus siete sagrados dones. Amén.",
            historicalNoteEn = "Pairs the medieval Pentecost Sequence (attributed to Archbishop Stephen Langton or Pope Innocent III) with the classic Act of Consecration to the Paraclete.",
            historicalNoteEs = "Une la Secuencia medieval de Pentecostés con el Acto clásico de Consagración al Espíritu Santo.",
            artworkRes = R.drawable.img_hero_sanctuary_1798035482719
        ),
        SolemnLatinConsecration(
            id = "lat_cons_st_michael",
            titleLatin = "Consecratio ad Sanctum Michaelem Archangelum (Quis Ut Deus?)",
            titleEn = "Consecration to St. Michael the Archangel (Quis Ut Deus?)",
            titleEs = "Consagración a San Miguel Arcángel (Quis Ut Deus?)",
            authorAndYearEn = "Traditional Sanctuary of Monte Sant'Angelo & Pope Leo XIII",
            authorAndYearEs = "Santuario de Monte Sant'Angelo y Tradición de León XIII",
            latinText = "Quis ut Deus? O Princeps nobilissime hierarchiarum angelicarum, fortissime defensor Ecclesiae, Sancte Michael Archangele, ego me hodie sub tuo potenti patrocinio et tutela pono ac consecro.\n\nTe eligo in defensorem animae meae, familiae meae et domus meae. Defende nos in proelio; impetra nobis a Deo fidem firmam, spem invictam, caritatem ardentem, et in hora mortis nostrae animam nostram in pacem et lucem perpetuam perduc. Sancte Michael Archangele, ora pro nobis. Amen.",
            phoneticGuide = "KWEES oot DEH-oos? Oh PREEN-cheps noh-bee-LEES-see-meh ee-eh-rahr-KEE-ah-room ahn-jeh-lee-KAH-room... SAHNK-teh MEE-kah-ehl Ahr-KAHN-jeh-leh.",
            translationEn = "Who is like God? O most noble Prince of the angelic hierarchies, valiant defender of the Church, St. Michael the Archangel, today I place and consecrate myself beneath your mighty patronage and protection. I choose you as defender of my soul, my family, and my home. Defend us in battle; obtain for us from God steadfast faith, unshakable hope, ardent charity, and at the hour of our death guide our soul into eternal peace and light. St. Michael the Archangel, pray for us. Amen.",
            translationEs = "¿Quién como Dios? Oh Príncipe nobilísimo de las jerarquías angélicas, fortísimo defensor de la Iglesia, San Miguel Arcángel, hoy me pongo y me consagro bajo tu poderoso patrocinio y tutela. Te elijo como defensor de mi alma, de mi familia y de mi hogar. Defiéndenos en la batalla; alcánzanos de Dios fe firme, esperanza invicta, caridad ardiente, y en la hora de nuestra muerte conduce nuestra alma a la paz y luz perpetuas. San Miguel Arcángel, ruega por nosotros. Amén.",
            historicalNoteEn = "Inspired by the ancient pilgrimage consecration at Gargano (Monte Sant'Angelo, 490 AD) and the battle cry 'Quis ut Deus?' ('Who is like God?' — Hebrew Mi-ka-El).",
            historicalNoteEs = "Inspirada en la antigua consagración de peregrinación en Monte Sant'Angelo (490 d.C.) y el grito 'Quis ut Deus?' (hebreo Mi-ka-El).",
            artworkRes = R.drawable.img_saint_michael_archangel
        )
    )

    val latinTreasuryEntries: List<LatinTreasuryEntry> = buildList {
        // 1. All 6 Solemn Latin Consecrations inside the Latin Prayers Treasury
        solemnLatinConsecrations.forEach { c ->
            add(
                LatinTreasuryEntry(
                    id = c.id,
                    category = LatinTreasuryCategory.LATIN_CONSECRATIONS,
                    titleLatin = c.titleLatin,
                    titleEn = c.titleEn,
                    titleEs = c.titleEs,
                    subtitleEn = c.authorAndYearEn,
                    subtitleEs = c.authorAndYearEs,
                    latinText = c.latinText,
                    phoneticGuide = c.phoneticGuide,
                    translationEn = c.translationEn,
                    translationEs = c.translationEs,
                    artworkRes = c.artworkRes
                )
            )
        }
        // 2. Classic Latin Prayers
        addAll(
            listOf(
                LatinTreasuryEntry(
                    id = "lat_pr_pater_ave_gloria",
                    category = LatinTreasuryCategory.LATIN_PRAYERS,
                    titleLatin = "Signum Crucis, Pater Noster, Ave Maria & Gloria Patri",
                    titleEn = "Sign of the Cross, Our Father, Hail Mary & Glory Be",
                    titleEs = "Señal de la Cruz, Padre Nuestro, Ave María y Gloria",
                    subtitleEn = "Foundational prayers of the Latin Rite",
                    subtitleEs = "Oraciones fundamentales del Rito Latino",
                    latinText = "In nomine Patris, et Filii, et Spiritus Sancti. Amen.\n\nPater noster, qui es in caelis, sanctificetur nomen tuum. Adveniat regnum tuum. Fiat voluntas tua, sicut in caelo et in terra. Panem nostrum quotidianum da nobis hodie, et dimitte nobis debita nostra sicut et nos dimittimus debitoribus nostris. Et ne nos inducas in tentationem, sed libera nos a malo. Amen.\n\nAve Maria, gratia plena, Dominus tecum. Benedicta tu in mulieribus, et benedictus fructus ventris tui, Iesus. Sancta Maria, Mater Dei, ora pro nobis peccatoribus, nunc et in hora mortis nostrae. Amen.\n\nGloria Patri, et Filio, et Spiritui Sancto. Sicut erat in principio, et nunc, et semper, et in saecula saeculorum. Amen.",
                    phoneticGuide = "In NOH-mee-neh PAH-trees... PAH-tehr NOH-stehr, kwee ehs in CHEH-lees... AH-veh Mah-REE-ah, GRAH-tsee-ah PLEH-nah... GLOH-ree-ah PAH-tree.",
                    translationEn = "In the name of the Father, and of the Son, and of the Holy Spirit. Amen. Our Father who art in heaven... Hail Mary, full of grace... Glory be to the Father, and to the Son, and to the Holy Spirit...",
                    translationEs = "En el nombre del Padre, y del Hijo, y del Espíritu Santo. Amén. Padre nuestro que estás en el cielo... Dios te salve, María... Gloria al Padre, y al Hijo, y al Espíritu Santo...",
                    artworkRes = R.drawable.img_hero_sanctuary_1798035482719
                ),
                LatinTreasuryEntry(
                    id = "lat_pr_angelus_regina",
                    category = LatinTreasuryCategory.LATIN_PRAYERS,
                    titleLatin = "Angelus Domini & Regina Caeli",
                    titleEn = "The Angelus & Easter Regina Caeli",
                    titleEs = "El Ángelus y Regina Caeli Pascual",
                    subtitleEn = "Prayed at 6 AM, Noon, and 6 PM",
                    subtitleEs = "Rezado a las 6 AM, Mediodía y 6 PM",
                    latinText = "V. Angelus Domini nuntiavit Mariae.\nR. Et concepit de Spiritu Sancto. (Ave Maria)\nV. Ecce ancilla Domini.\nR. Fiat mihi secundum verbum tuum. (Ave Maria)\nV. Et Verbum caro factum est.\nR. Et habitavit in nobis. (Ave Maria)\n\n(Eastertide / Pascua) Regina caeli, laetare, alleluia! Quia quem meruisti portare, alleluia, resurrexit, sicut dixit, alleluia! Ora pro nobis Deum, alleluia!",
                    phoneticGuide = "AHN-jeh-loos DOH-mee-nee noon-tsee-AH-veet Mah-REE-eh... Reh-JEE-nah CHEH-lee, leh-TAH-reh, ahl-leh-LOO-yah!",
                    translationEn = "The Angel of the Lord declared unto Mary, and she conceived by the Holy Spirit... Behold the handmaid of the Lord... And the Word was made flesh and dwelt among us. Queen of Heaven, rejoice, alleluia!",
                    translationEs = "El Ángel del Señor anunció a María, y concibió por obra del Espíritu Santo... He aquí la esclava del Señor... Y el Verbo se hizo carne. Reina del cielo, alégrate, aleluya!",
                    artworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654
                ),
                LatinTreasuryEntry(
                    id = "lat_pr_tantum_te_deum",
                    category = LatinTreasuryCategory.LATIN_PRAYERS,
                    titleLatin = "Tantum Ergo, Te Deum & Requiem Aeternam",
                    titleEn = "Tantum Ergo (Eucharist), Te Deum & Eternal Rest",
                    titleEs = "Tantum Ergo, Te Deum y Descanso Eterno",
                    subtitleEn = "St. Thomas Aquinas (1264) & 4th-Century Ambrosian Hymn",
                    subtitleEs = "Santo Tomás de Aquino (1264) e Himno Ambrosiano del Siglo IV",
                    latinText = "Tantum ergo Sacramentum veneremur cernui: et antiquum documentum novo cedat ritui: praestet fides supplementum sensuum defectui. Genitori, Genitoque laus et iubilatio, salus, honor, virtus quoque sit et benedictio.\n\nTe Deum laudamus: te Dominum confitemur. Te aeternum Patrem omnis terra veneratur.\n\nRequiem aeternam dona eis, Domine, et lux perpetua luceat eis. Requiescant in pace. Amen.",
                    phoneticGuide = "TAHN-toom EHR-goh Sah-krah-MEN-toom veh-neh-REH-moor CHEHR-noo-ee... Teh DEH-oom low-DAH-moos... REH-kwee-ehm eh-TEHR-nahm.",
                    translationEn = "Down in adoration falling, lo! the sacred Host we hail... We praise You, O God, we acclaim You as Lord... Eternal rest grant unto them, O Lord, and let perpetual light shine upon them. May they rest in peace. Amen.",
                    translationEs = "Veneremos, pues, inclinados tan grande Sacramento... A Ti, oh Dios, te alabamos; a Ti, Señor, te reconocemos... Dales, Señor, el descanso eterno, y brille para ellos la luz perpetua. Descansen en paz. Amén.",
                    artworkRes = R.drawable.img_classical_good_shepherd_1798037955611
                ),
                LatinTreasuryEntry(
                    id = "lat_pr_salve_memorare",
                    category = LatinTreasuryCategory.LATIN_PRAYERS,
                    titleLatin = "Salve Regina & Memorare",
                    titleEn = "Hail, Holy Queen & The Memorare in Latin",
                    titleEs = "Salve Regina y Acordaos en Latín",
                    subtitleEn = "11th-Century Marian Antiphon & St. Bernard's Prayer",
                    subtitleEs = "Antífona Mariana del Siglo XI y Oración de San Bernardo",
                    latinText = "Salve, Regina, Mater misericordiae, vita, dulcedo, et spes nostra, salve. Ad te clamamus exsules filii Hevae. Ad te suspiramus, gementes et flentes in hac lacrimarum valle. Eia, ergo, advocata nostra, illos tuos misericordes oculos ad nos converte. Et Iesum, benedictum fructum ventris tui, nobis post hoc exsilium ostende. O clemens, O pia, O dulcis Virgo Maria.\n\nMemorare, O piissima Virgo Maria, non esse auditum a saeculo, quemquam ad tua currentem praesidia, tua implorantem auxilia, tua petentem suffragia, esse derelictum.",
                    phoneticGuide = "SAHL-veh, Reh-JEE-nah, MAH-tehr mee-zeh-ree-KOHR-dee-eh... Meh-moh-RAH-reh, oh pee-EES-see-mah VEER-goh Mah-REE-ah.",
                    translationEn = "Hail, holy Queen, Mother of mercy, our life, our sweetness, and our hope... Remember, O most gracious Virgin Mary, that never was it known that anyone who fled to thy protection was left unaided.",
                    translationEs = "Dios te salve, Reina y Madre de misericordia, vida, dulzura y esperanza nuestra... Acuérdate, oh piadosísima Virgen María, que jamás se ha oído decir que ninguno de los que han acudido a tu protección haya sido abandonado.",
                    artworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654
                ),
                LatinTreasuryEntry(
                    id = "lat_pr_anima_christi_michael",
                    category = LatinTreasuryCategory.LATIN_PRAYERS,
                    titleLatin = "Anima Christi, Angele Dei & Sancte Michael",
                    titleEn = "Soul of Christ, Guardian Angel & St. Michael in Latin",
                    titleEs = "Alma de Cristo, Ángel de Dios y San Miguel en Latín",
                    subtitleEn = "Eucharistic Thanksgiving & Spiritual Protection",
                    subtitleEs = "Acción de Gracias Eucarística y Protección Espiritual",
                    latinText = "Anima Christi, sanctifica me. Corpus Christi, salva me. Sanguis Christi, inebria me. Aqua lateris Christi, lava me. Passio Christi, conforta me. O bone Iesu, exaudi me.\n\nAngele Dei, qui custos es mei, me, tibi commissum pietate superna, illumina, custodi, rege et guberna. Amen.\n\nSancte Michael Archangele, defende nos in proelio; contra nequitiam et insidias diaboli esto praesidium.",
                    phoneticGuide = "AH-nee-mah KREE-stee, sahnk-TEE-fee-kah meh... AHN-jeh-leh DEH-ee, kwee KOO-stohs ehs MEH-ee... SAHNK-teh MEE-kah-ehl Ahr-KAHN-jeh-leh.",
                    translationEn = "Soul of Christ, sanctify me. Body of Christ, save me... Angel of God, my guardian dear, light and guard, rule and guide me... St. Michael the Archangel, defend us in battle.",
                    translationEs = "Alma de Cristo, santifícame. Cuerpo de Cristo, sálvame... Ángel de Dios, que eres mi custodio, ilumíname, guárdame, rígeme y gobiérname... San Miguel Arcángel, defiéndenos en la lucha.",
                    artworkRes = R.drawable.img_saint_michael_archangel
                )
            )
        )
        // 3. Latin Rosary & Mysteries Step-by-Step Bead Tutorials
        add(
            LatinTreasuryEntry(
                id = "lat_rosary_beads_tutorial",
                category = LatinTreasuryCategory.LATIN_ROSARY_BEADS,
                titleLatin = "Sanctissimum Rosarium — Ordo et Mysteria",
                titleEn = "Holy Rosary in Latin — Step-by-Step Bead Tutorial & 20 Mysteries",
                titleEs = "Santo Rosario en Latín — Tutorial Cuenta por Cuenta y 20 Misterios",
                subtitleEn = "Gaudiosa • Luminosa • Dolorosa • Gloriosa",
                subtitleEs = "Gozosos • Luminosos • Dolorosos • Gloriosos",
                latinText = "MYSTERIA GAUDIOSA (Mon/Sat): I. Annuntiatio • II. Visitatio • III. Nativitas Iesu • IV. Praesentatio in Templo • V. Inventio Iesu in Templo.\nMYSTERIA LUMINOSA (Thu): I. Baptisma in Iordane • II. Nuptiae in Cana • III. Proclamatio Regni Dei • IV. Transfiguratio • V. Institutio Eucharistiae.\nMYSTERIA DOLOROSA (Tue/Fri): I. Agonia in Horto • II. Flagellatio • III. Coronatio Spinis • IV. Baiulatio Crucis • V. Crucifixio et Mors Iesu.\nMYSTERIA GLORIOSA (Wed/Sun): I. Resurrectio • II. Ascensio • III. Descensus Spiritus Sancti • IV. Assumptio Mariae • V. Coronatio Mariae.\n\nOratio Fatimae: O mi Iesu, dimitte nobis debita nostra, libera nos ab igne inferni, conduc in caelum omnes animas, praesertim illas quae maxime indigent misericordia tua.",
                phoneticGuide = "Gow-dee-OH-zah • Loo-mee-NOH-zah • Doh-loh-ROH-zah • Gloh-ree-OH-zah. Oh mee YEH-zoo, dee-MEET-teh NOH-bees DEH-bee-tah NOH-strah.",
                translationEn = "Pray the entire Holy Rosary in Ecclesiastical Latin across all four sets of Mysteries (Joyful, Luminous, Sorrowful, and Glorious), closing with the Salve Regina.",
                translationEs = "Reza el Santo Rosario completo en Latín Eclesiástico en los cuatro grupos de Misterios (Gozosos, Luminosos, Dolorosos y Gloriosos), concluyendo con la Salve Regina.",
                stepByStepEn = listOf(
                    "Crucifix: Signum Crucis + Symbolum Apostolorum (Credo in Deum).",
                    "1st Large Bead: 1 Pater Noster for the intentions of the Pope and the Church.",
                    "3 Small Beads: 3 Ave Maria for Faith, Hope, and Charity + 1 Gloria Patri.",
                    "Each Decade (5×): Announce the Latin Mystery -> 1 Pater Noster -> 10 Ave Maria -> 1 Gloria Patri -> Oratio Fatimae.",
                    "Closing Medal: Salve Regina + V. Ora pro nobis, Sancta Dei Genitrix. R. Ut digni efficiamur promissionibus Christi."
                ),
                stepByStepEs = listOf(
                    "Crucifijo: Signum Crucis + Symbolum Apostolorum (Credo in Deum).",
                    "1ª Cuenta Grande: 1 Pater Noster por las intenciones del Papa y la Iglesia.",
                    "3 Cuentas Pequeñas: 3 Ave Maria por la Fe, Esperanza y Caridad + 1 Gloria Patri.",
                    "Cada Decena (5×): Anuncia el Misterio en latín -> 1 Pater Noster -> 10 Ave Maria -> 1 Gloria Patri -> Oratio Fatimae.",
                    "Medalla Final: Salve Regina + V. Ora pro nobis, Sancta Dei Genitrix. R. Ut digni efficiamur promissionibus Christi."
                ),
                artworkRes = R.drawable.img_classical_guadalupe_roses_1798052163654
            )
        )
        // 4. Latin Chaplets
        add(
            LatinTreasuryEntry(
                id = "lat_chaplets_mercy_michael",
                category = LatinTreasuryCategory.LATIN_CHAPLETS,
                titleLatin = "Corona Divinae Misericordiae & Corona Sancti Michaelis",
                titleEn = "Latin Divine Mercy Chaplet & Chaplet of St. Michael",
                titleEs = "Coronilla de la Divina Misericordia y de San Miguel en Latín",
                subtitleEn = "Complete Latin bead formulas",
                subtitleEs = "Fórmulas completas de cuentas en latín",
                latinText = "CORONA DIVINAE MISERICORDIAE:\nLarge Bead: Pater Aeterne, offero tibi Corpus et Sanguinem, Animam et Divinitatem dilectissimi Filii tui, Domini nostri Iesu Christi, in propitiatione pro peccatis nostris et totius mundi.\nSmall Beads (10×): Pro dolorosa eius Passione, miserere nobis et totius mundi.\nClosing (3×): Sanctus Deus, Sanctus Fortis, Sanctus Immortalis, miserere nobis et totius mundi.\n\nCORONA SANCTI MICHAELIS (9 Choirs):\nPer intercessionem Sancti Michaelis et caelestis chori Seraphim, dignum nos faciat Dominus flamma perfectae caritatis ardere. Amen.",
                phoneticGuide = "PAH-tehr Eh-TEHR-neh, ohf-FEH-roh TEE-bee KOHR-poos et SAHN-gwee-nehm... Proh doh-loh-ROH-zah EH-yoos Pahs-see-OH-neh, mee-zeh-REH-reh NOH-bees.",
                translationEn = "Eternal Father, I offer You the Body and Blood, Soul and Divinity of Your dearly beloved Son... For the sake of His sorrowful Passion, have mercy on us and on the whole world. Holy God, Holy Mighty One, Holy Immortal One, have mercy on us.",
                translationEs = "Padre Eterno, te ofrezco el Cuerpo y la Sangre, el Alma y la Divinidad de tu amadísimo Hijo... Por su dolorosa Pasión, ten misericordia de nosotros y del mundo entero.",
                artworkRes = R.drawable.img_saint_michael_archangel
            )
        )
        // 5. Latin Novenas
        add(
            LatinTreasuryEntry(
                id = "lat_novenas_pentecost_heart",
                category = LatinTreasuryCategory.LATIN_NOVENAS,
                titleLatin = "Novena ad Spiritum Sanctum & Novena ad Cor Iesu",
                titleEn = "Latin 9-Day Novenas (Pentecost & Sacred Heart)",
                titleEs = "Novenas de 9 Días en Latín (Pentecostés y Sagrado Corazón)",
                subtitleEn = "Daily Latin invocation & nine-day cadence",
                subtitleEs = "Invocación diaria y cadencia de nueve días en latín",
                latinText = "Emitte Spiritum tuum et creabuntur: et renovabis faciem terrae.\nOremus: Deus, qui corda fidelium Sancti Spiritus illustratione docuisti: da nobis in eodem Spiritu recta sapere, et de eius semper consolatione gaudere. Per Christum Dominum nostrum. Amen.\n\nIesu, mitis et humilis Corde, fac cor nostrum secundum Cor tuum.",
                phoneticGuide = "Eh-MEET-teh SPEE-ree-toom TOO-oom et kreh-ah-BOON-toor: et reh-noh-VAH-bees FAH-chee-ehm TEHR-reh. YEH-zoo, MEE-tees et OO-mee-lees KOHR-deh.",
                translationEn = "Send forth Your Spirit and they shall be created, and You shall renew the face of the earth. O God, who taught the hearts of the faithful by the light of the Holy Spirit, grant that in the same Spirit we may relish what is right and always rejoice in His consolation. Jesus, meek and humble of Heart, make our hearts like unto Yours.",
                translationEs = "Envía tu Espíritu y serán creados, y renovarás la faz de la tierra. Oh Dios, que iluminaste los corazones de tus fieles con la luz del Espíritu Santo, concédenos gustar siempre lo recto y gozar de su consuelo. Jesús, manso y humilde de Corazón, haz nuestro corazón semejante al tuyo.",
                artworkRes = R.drawable.img_hero_sanctuary_1798035482719
            )
        )
        // 6. Ecclesiastical Latin Pronunciation Guide
        add(
            LatinTreasuryEntry(
                id = "lat_pronunciation_guide",
                category = LatinTreasuryCategory.PRONUNCIATION,
                titleLatin = "Pronuntiatio Ecclesiastica (Roman Latin Guide)",
                titleEn = "Ecclesiastical Latin Pronunciation Guide",
                titleEs = "Guía de Pronunciación del Latín Eclesiástico",
                subtitleEn = "Speak & chant Latin naturally in 5 minutes",
                subtitleEs = "Pronuncia y canta el latín natural en 5 minutos",
                latinText = "1. Vowels: A = 'ah' (Pater), E = 'eh' (Deus), I = 'ee' (Filius), O = 'oh' (Gloria), U = 'oo' (Spiritus).\n2. Diphthongs: AE & OE = 'eh' (caeli = CHEH-lee; proelio = PREH-lee-oh); AU = 'ow' (laudamus).\n3. Soft C & G: Before E, I, AE, OE -> C = 'ch' (caeli, dulcedo), G = soft 'j' (Regina, Angele). Before A, O, U -> hard K/G (Credo, Gloria).\n4. Combinations: GN = 'ny' (Agnus = AH-nyoos); SC before e/i = 'sh' (descendit); TI before a vowel = 'tsee' (gratia = GRAH-tsee-ah).\n5. Double Consonants: Pronounce both gently (terra, missa, alleluia).",
                phoneticGuide = "A-eh-ee-oh-oo. Caeli = CHEH-lee. Regina = Reh-JEE-nah. Agnus = AH-nyoos. Gratia = GRAH-tsee-ah.",
                translationEn = "Ecclesiastical (Roman) Latin uses pure, musical Italianate vowels with no silent letters—making it joyful for children and adults to learn together.",
                translationEs = "El latín eclesiástico (romano) usa vocales puras y musicales sin letras mudas, muy fácil de aprender en familia.",
                artworkRes = R.drawable.img_hero_sanctuary_1798035482719
            )
        )
    }

    /**
     * Resolves an authentic historical original-language record for ANY Prayer, Rosary/Chaplet,
     * Rosary Mystery, 9-Day Novena, or Consecration in Sacred Light.
     */
    fun resolveOriginalFor(
        id: String,
        titleEn: String,
        titleEs: String,
        categoryHint: String = ""
    ): OriginalLanguagePrayerRecord {
        val haystack = "$id $titleEn $titleEs $categoryHint".lowercase()
        originalRecords
            .mapNotNull { record ->
                val bestLen = record.matchingKeywords
                    .filter { kw -> haystack.contains(kw) }
                    .maxOfOrNull { it.length }
                bestLen?.let { record to it }
            }
            .maxByOrNull { it.second }
            ?.first
            ?.let { return it }

        return when {
            haystack.contains("mary") || haystack.contains("maría") || haystack.contains("lady") ||
                haystack.contains("señora") || haystack.contains("rosar") || haystack.contains("marian") ||
                haystack.contains("immaculate") || haystack.contains("inmaculad") ->
                originalRecords.first { it.id == "orig_hail_mary" }

            haystack.contains("psalm") || haystack.contains("salmo") || haystack.contains("bless") ||
                haystack.contains("bendic") || haystack.contains("peace") || haystack.contains("paz") ||
                haystack.contains("israel") || haystack.contains("david") ->
                originalRecords.first { it.id == "orig_aaronic_blessing" }

            haystack.contains("mercy") || haystack.contains("misericord") ->
                originalRecords.first { it.id == "orig_divine_mercy_polish" }

            haystack.contains("spirit") || haystack.contains("espíritu") || haystack.contains("angel") ||
                haystack.contains("ángel") || haystack.contains("joseph") || haystack.contains("josé") ->
                originalRecords.first { it.id == "orig_latin_memorare_angelus" }

            haystack.contains("jesus") || haystack.contains("jesús") || haystack.contains("christ") ||
                haystack.contains("cristo") || haystack.contains("heart") || haystack.contains("corazón") ||
                haystack.contains("cross") || haystack.contains("cruz") || haystack.contains("passion") ->
                originalRecords.first { it.id == "orig_jesus_prayer" }

            else -> originalRecords.first { it.id == "orig_our_father" }
        }
    }
}
