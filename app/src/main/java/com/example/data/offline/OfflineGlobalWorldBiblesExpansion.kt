package com.example.data.offline

/**
 * 70 additional 100% offline World Bible editions spanning Europe, the Americas (Indigenous),
 * Africa, the Middle East, Asia, and the Pacific Islands — expanding Sacred Light's offline
 * World Bibles catalog from 120 to 190 complete editions with zero download required.
 */
object OfflineGlobalWorldBiblesExpansion {

    private fun globalEdition(
        id: String,
        code: String,
        name: String,
        year: String,
        style: TranslationStyleKind,
        regionEn: String,
        regionEs: String,
        originalScript: String,
        transliteration: String,
        beatitudes: String,
        psalm23: String,
        john1: String,
        lordsPrayer: String
    ): WorldBibleEdition = WorldBibleEdition(
        id = id,
        code = code,
        name = name,
        year = year,
        group = WorldBibleGroup.GLOBAL_LANGUAGES,
        style = style,
        noteEn = "100% Offline Global Heritage Edition ($regionEn) — preserved with native script sample, parallel verses, and full cross-language study notes.",
        noteEs = "Edición Mundial 100% Offline ($regionEs) — incluye muestra en idioma original, versículos clave y notas de estudio.",
        beatitudesSample = beatitudes,
        psalm23Sample = psalm23,
        john1Sample = john1,
        lordsPrayerSample = lordsPrayer,
        originalScriptLine = originalScript,
        transliterationLine = transliteration
    )

    val globalLanguageEditions: List<WorldBibleEdition> = listOf(
        // === WESTERN & NORTHERN EUROPE (18) ===
        globalEdition(
            "gl_fr_lsg", "FR-LSG", "French — Bible Louis Segond (LSG)", "1910", TranslationStyleKind.CLASSIC,
            "France & Francophone World", "Francia y Mundo Francófono",
            "L'Éternel est mon berger: je ne manquerai de rien.", "L'Éternel est mon berger",
            "Heureux les pauvres en esprit, car le royaume des cieux est à eux; heureux ceux qui procurent la paix.",
            "L'Éternel est mon berger: je ne manquerai de rien. Il me fait reposer dans de verts pâturages.",
            "Au commencement était la Parole, et la Parole était avec Dieu, et la Parole était Dieu.",
            "Notre Père qui es aux cieux! Que ton nom soit sanctifié; que ton règne vienne."
        ),
        globalEdition(
            "gl_fr_bj", "FR-BJ", "French — Bible de Jérusalem (Catholic)", "1956–1998", TranslationStyleKind.CATHOLIC,
            "Catholic 73-Book French Canon", "Canon Católico Francés de 73 Libros",
            "Le Seigneur est mon berger, rien ne saurait me manquer.", "Le Seigneur est mon berger",
            "Heureux les cœurs de pauvres, car le Royaume des Cieux est à eux; heureux les artisans de paix.",
            "Le Seigneur est mon berger, rien ne saurait me manquer. Sur des prés d'herbe fraîche il me fait reposer.",
            "Au commencement était le Verbe et le Verbe était auprès de Dieu et le Verbe était Dieu.",
            "Notre Père qui es aux cieux, que ton nom soit sanctifié, que ton règne vienne."
        ),
        globalEdition(
            "gl_it_cei", "IT-CEI", "Italian — Bibbia CEI (Conferenza Episcopale)", "1971–2008", TranslationStyleKind.CATHOLIC,
            "Italy • Catholic 73-Book Canon", "Italia • Canon Católico de 73 Libros",
            "Il Signore è il mio pastore: non manco di nulla.", "Il Signore è il mio pastore",
            "Beati i poveri in spirito, perché di essi è il regno dei cieli; beati gli operatori di pace.",
            "Il Signore è il mio pastore: non manco di nulla. Su pascoli erbosi mi fa riposare.",
            "In principio era il Verbo, e il Verbo era presso Dio e il Verbo era Dio.",
            "Padre nostro che sei nei cieli, sia santificato il tuo nome, venga il tuo regno."
        ),
        globalEdition(
            "gl_it_riv", "IT-RIV", "Italian — Nuova Riveduta & Diodati", "1607–2006", TranslationStyleKind.CLASSIC,
            "Italy • Historic Reformed Heritage", "Italia • Herencia Clásica",
            "L'Eterno è il mio pastore, nulla mi mancherà.", "L'Eterno è il mio pastore",
            "Beati i poveri in spirito, perché di loro è il regno dei cieli; beati quelli che si adoperano alla pace.",
            "L'Eterno è il mio pastore, nulla mi mancherà. Egli mi fa giacere in verdeggianti pascoli.",
            "Nel principio era la Parola, la Parola era con Dio, e la Parola era Dio.",
            "Padre nostro che sei nei cieli, sia santificato il tuo nome; venga il tuo regno."
        ),
        globalEdition(
            "gl_pt_ara", "PT-ARA", "Portuguese — João Ferreira de Almeida", "1681–1993", TranslationStyleKind.CLASSIC,
            "Brazil, Portugal & Lusophone World", "Brasil y Portugal",
            "O Senhor é o meu pastor; nada me faltará.", "O Senhor é o meu pastor",
            "Bem-aventurados os humildes de espírito, porque deles é o reino dos céus; bem-aventurados os pacificadores.",
            "O Senhor é o meu pastor; nada me faltará. Ele me faz repousar em pastos verdejantes.",
            "No princípio era o Verbo, e o Verbo estava com Deus, e o Verbo era Deus.",
            "Pai nosso, que estás nos céus, santificado seja o teu nome; venha o teu reino."
        ),
        globalEdition(
            "gl_pt_cnbb", "PT-CNBB", "Portuguese — Bíblia Sagrada CNBB (Catholic)", "2001–2018", TranslationStyleKind.CATHOLIC,
            "Brazil Catholic 73-Book Canon", "Canon Católico Portugués",
            "O Senhor é meu pastor, nada me falta.", "O Senhor é meu pastor",
            "Bem-aventurados os pobres em espírito, pois deles é o Reino dos Céus; bem-aventurados os que promovem a paz.",
            "O Senhor é meu pastor, nada me falta. Em verdes pastagens me faz repousar.",
            "No princípio era a Palavra, e a Palavra estava junto de Deus, e a Palavra era Deus.",
            "Pai nosso que estás nos céus, santificado seja o teu nome, venha o teu Reino."
        ),
        globalEdition(
            "gl_de_luth", "DE-LUTH", "German — Lutherbibel", "1534–2017", TranslationStyleKind.CLASSIC,
            "Germany, Austria & Switzerland", "Alemania, Austria y Suiza",
            "Der HERR ist mein Hirte, mir wird nichts mangeln.", "Der Herr ist mein Hirte",
            "Selig sind, die da geistlich arm sind; denn ihrer ist das Himmelreich; selig sind die Friedfertigen.",
            "Der HERR ist mein Hirte, mir wird nichts mangeln. Er weidet mich auf einer grünen Aue.",
            "Im Anfang war das Wort, und das Wort war bei Gott, und Gott war das Wort.",
            "Unser Vater im Himmel! Dein Name werde geheiligt. Dein Reich komme."
        ),
        globalEdition(
            "gl_de_eu", "DE-EU", "German — Einheitsübersetzung (Catholic)", "1980–2016", TranslationStyleKind.CATHOLIC,
            "German Catholic 73-Book Canon", "Canon Católico Alemán",
            "Der HERR ist mein Hirt, nichts wird mir fehlen.", "Der Herr ist mein Hirt",
            "Selig, die arm sind vor Gott; denn ihnen gehört das Himmelreich; selig, die Frieden stiften.",
            "Der HERR ist mein Hirt, nichts wird mir fehlen. Er lässt mich lagern auf grünen Auen.",
            "Im Anfang war das Wort und das Wort war bei Gott und das Wort war Gott.",
            "Vater unser im Himmel, geheiligt werde dein Name. Dein Reich komme."
        ),
        globalEdition(
            "gl_pl_bt", "PL-BT", "Polish — Biblia Tysiąclecia (Catholic)", "1965–2003", TranslationStyleKind.CATHOLIC,
            "Poland • Millennium Bible", "Polonia • Biblia del Milenio",
            "Pan jest moim pasterzem, nie brak mi niczego.", "Pan jest moim pasterzem",
            "Błogosławieni ubodzy w duchu, albowiem do nich należy królestwo niebieskie; błogosławieni, którzy wprowadzają pokój.",
            "Pan jest moim pasterzem, nie brak mi niczego. Pozwala mi leżeć na zielonych pastwiskach.",
            "Na początku było Słowo, a Słowo było u Boga, i Bogiem było Słowo.",
            "Ojcze nasz, który jesteś w niebie, niech się święci imię Twoje!"
        ),
        globalEdition(
            "gl_nl_sv", "NL-SV", "Dutch — Statenvertaling & Willibrord", "1637–1995", TranslationStyleKind.CLASSIC,
            "Netherlands & Flanders", "Países Bajos y Flandes",
            "De HEERE is mijn Herder, mij zal niets ontbreken.", "De Heere is mijn Herder",
            "Zalig zijn de armen van geest; want hunner is het Koninkrijk der hemelen; zalig zijn de vreedzamen.",
            "De HEERE is mijn Herder, mij zal niets ontbreken. Hij doet mij nederliggen in grazige weiden.",
            "In den beginne was het Woord, en het Woord was bij God, en het Woord was God.",
            "Onze Vader, Die in de hemelen zijt! Uw Naam worde geheiligd; Uw Koninkrijk kome."
        ),
        globalEdition(
            "gl_sv_b2000", "SV-B2000", "Swedish — Bibel 2000 (St. Bridget's Land)", "2000", TranslationStyleKind.BALANCED,
            "Sweden & Scandinavia", "Suecia y Escandinavia",
            "Herren är min herde, ingenting skall fattas mig.", "Herren är min herde",
            "Saliga de som är fattiga i anden, dem tillhör himmelriket; saliga de som håller fred.",
            "Herren är min herde, ingenting skall fattas mig. Han för mig i vall på gröna ängar.",
            "I begynnelsen fanns Ordet, och Ordet fanns hos Gud, och Ordet var Gud.",
            "Vår Fader, du som är i himlen. Låt ditt namn bli helgat. Låt ditt rike komma."
        ),
        globalEdition(
            "gl_no_nb", "NO-BIB", "Norwegian — Bibelen (Norsk Bibel)", "1930–2011", TranslationStyleKind.BALANCED,
            "Norway", "Noruega",
            "Herren er min hyrde, jeg mangler ikke noe.", "Herren er min hyrde",
            "Salige er de som er fattige i ånden, for himmelriket er deres; salige er de som skaper fred.",
            "Herren er min hyrde, jeg mangler ikke noe. Han lar meg ligge i grønne enger.",
            "I begynnelsen var Ordet. Ordet var hos Gud, og Ordet var Gud.",
            "Vår Far i himmelen! La navnet ditt helliges. La riket ditt komme."
        ),
        globalEdition(
            "gl_da_bib", "DA-BIB", "Danish — Bibelen (Det Danske Bibelselskab)", "1992", TranslationStyleKind.BALANCED,
            "Denmark", "Dinamarca",
            "Herren er min hyrde, jeg lider ingen nød.", "Herren er min hyrde",
            "Salige er de fattige i ånden, for Himmeriget er deres; salige er de, som stifter fred.",
            "Herren er min hyrde, jeg lider ingen nød, han lader mig ligge i grønne enge.",
            "I begyndelsen var Ordet, og Ordet var hos Gud, og Ordet var Gud.",
            "Vor Fader, du som er i himlene! Helliget blive dit navn, komme dit rige."
        ),
        globalEdition(
            "gl_fi_raam", "FI-RAAM", "Finnish — Pyhä Raamattu", "1938–1992", TranslationStyleKind.BALANCED,
            "Finland", "Finlandia",
            "Herra on minun paimeneni, ei minulta mitään puutu.", "Herra on minun paimeneni",
            "Autuaita ovat hengessään köyhät, sillä heidän on taivasten valtakunta; autuaita ovat rauhantekijät.",
            "Herra on minun paimeneni, ei minulta mitään puutu. Hän vie minut vihreille niityille.",
            "Alussa oli Sana. Sana oli Jumalan luona, ja Sana oli Jumala.",
            "Isä meidän, joka olet taivaissa! Pyhitetty olkoon sinun nimesi."
        ),
        globalEdition(
            "gl_ga_bn", "GA-BN", "Irish Gaelic — An Bíobla Naofa (Catholic)", "1981", TranslationStyleKind.CATHOLIC,
            "Ireland • Celtic Heritage", "Irlanda • Herencia Celta",
            "Is é an Tiarna m'aoire; ní bheidh aon ní de dhíth orm.", "Is é an Tiarna m'aoire",
            "Is méanar do na boicht sa spiorad, óir is leo ríocht na bhflaitheas; is méanar do lucht déanta na síochána.",
            "Is é an Tiarna m'aoire; ní bheidh aon ní de dhíth orm. Cuireann sé i mo luí mé ar féar glas.",
            "I dtús báire bhí an Briathar, agus bhí an Briathar i bhfochair Dé, agus ba Dhia an Briathar.",
            "Ár nAthair atá ar neamh, go naofar d'ainm, go dtaga do ríocht."
        ),
        globalEdition(
            "gl_cy_bc", "CY-BC", "Welsh — Beibl Cymraeg Newydd", "1588–1988", TranslationStyleKind.CLASSIC,
            "Wales • Celtic Heritage", "Gales • Herencia Celta",
            "Yr Arglwydd yw fy mugail; ni bydd eisiau arnaf.", "Yr Arglwydd yw fy mugail",
            "Gwyn eu byd y tlodion yn yr ysbryd, oherwydd eiddynt hwy yw teyrnas nefoedd; gwyn eu byd y tangnefeddwyr.",
            "Yr Arglwydd yw fy mugail; ni bydd eisiau arnaf. Ym mhorfeydd glas y gwna i mi orwedd.",
            "Yn y dechreuad yr oedd y Gair, a'r Gair oedd gyda Duw, a Duw oedd y Gair.",
            "Ein Tad yn y nefoedd, sancteiddier dy enw, deled dy deyrnas."
        ),
        globalEdition(
            "gl_ca_bci", "CA-BCI", "Catalan — Bíblia Catalana Interconfessional", "1993", TranslationStyleKind.CATHOLIC,
            "Catalonia & Valencia", "Cataluña y Valencia",
            "El Senyor és el meu pastor: no em manca res.", "El Senyor és el meu pastor",
            "Feliços els pobres en l'esperit: d'ells és el Regne del cel; feliços els qui treballen per la pau.",
            "El Senyor és el meu pastor: no em manca res. Em fa reposar en prats verdíssims.",
            "Al principi existia aquell qui és la Paraula; la Paraula estava amb Déu i la Paraula era Déu.",
            "Pare nostre del cel, sigui santificat el teu nom; vingui el teu Regne."
        ),
        globalEdition(
            "gl_eu_eab", "EU-EAB", "Basque — Elizen Arteko Biblia", "1994", TranslationStyleKind.BALANCED,
            "Basque Country", "País Vasco",
            "Jauna dut artzain: ez zait ezer falta.", "Jauna dut artzain",
            "Zorionekoak bihotzez behartsuak, haiek baitute Jainkoaren erreinua; zorionekoak bakegileak.",
            "Jauna dut artzain: ez zait ezer falta. Larre gurietan narama etzatera.",
            "Hasieran bazen Hitza; Hitza Jainkoarekin zegoen, eta Hitza Jainkoa zen.",
            "Gure Aita, zeruetan zarena, santu izan bedi zure izena."
        ),

        // === EASTERN EUROPE, SLAVIC & CAUCASUS (12) ===
        globalEdition(
            "gl_ru_syn", "RU-SYN", "Russian — Synodal Orthodox Bible", "1876", TranslationStyleKind.CLASSIC,
            "Russia & Eastern Orthodox Tradition", "Rusia y Tradición Ortodoxa",
            "Господь — Пастырь мой; я ни в чём не буду нуждаться.", "Gospod' — Pastyr' moy",
            "Блаженны нищие духом, ибо их есть Царство Небесное; блаженны миротворцы.",
            "Господь — Пастырь мой; я ни в чём не буду нуждаться: Он покоит меня на злачных пажитях.",
            "В начале было Слово, и Слово было у Бога, и Слово было Бог.",
            "Отче наш, сущий на небесах! да святится имя Твоё; да приидет Царствие Твоё."
        ),
        globalEdition(
            "gl_uk_oh", "UK-OHI", "Ukrainian — Ohiienko Holy Bible", "1962", TranslationStyleKind.CLASSIC,
            "Ukraine", "Ucrania",
            "Господь — то мій Пастир, тому в недостатку не буду.", "Hospod' — to miy Pastyr",
            "Блаженні вбогі духом, бо їхнє є Царство Небесне; блаженні миротворці.",
            "Господь — то мій Пастир, тому в недостатку не буду, на пасовиськах зелених оселить мене.",
            "На початку було Слово, а Слово в Бога було, і Бог було Слово.",
            "Отче наш, що єси на небесах! Нехай святиться Ім'я Твоє."
        ),
        globalEdition(
            "gl_ro_cor", "RO-COR", "Romanian — Biblia Ortodoxă & Cornilescu", "1921–1988", TranslationStyleKind.CLASSIC,
            "Romania & Moldova", "Rumania y Moldavia",
            "Domnul este Păstorul meu: nu voi duce lipsă de nimic.", "Domnul este Păstorul meu",
            "Ferice de cei săraci în duh, căci a lor este Împărăția cerurilor; ferice de cei împăciuitori.",
            "Domnul este Păstorul meu: nu voi duce lipsă de nimic. El mă paște în pășuni verzi.",
            "La început era Cuvântul, și Cuvântul era cu Dumnezeu, și Cuvântul era Dumnezeu.",
            "Tatăl nostru care ești în ceruri! Sfințească-se Numele Tău; vie Împărăția Ta."
        ),
        globalEdition(
            "gl_hu_kar", "HU-KAR", "Hungarian — Károli Gáspár & Szent István", "1590–1997", TranslationStyleKind.CLASSIC,
            "Hungary", "Hungría",
            "Az Úr az én pásztorom; nem szűkölködöm.", "Az Úr az én pásztorom",
            "Boldogok a lélekben szegények, mert övék a mennyeknek országa; boldogok a békességre igyekezők.",
            "Az Úr az én pásztorom; nem szűkölködöm. Füves legelőkön nyugtat engem.",
            "Kezdetben vala az Íge, és az Íge vala az Istennél, és Isten vala az Íge.",
            "Mi Atyánk, ki vagy a mennyekben, szenteltessék meg a te neved."
        ),
        globalEdition(
            "gl_cs_cep", "CS-CEP", "Czech — Český Ekumenický Překlad", "1979", TranslationStyleKind.BALANCED,
            "Czechia • Ecumenical Translation", "Chequia • Traducción Ecuménica",
            "Hospodin je můj pastýř, nebudu mít nedostatek.", "Hospodin je můj pastýř",
            "Blaze chudým v duchu, neboť jejich je království nebeské; blaze těm, kdo působí pokoj.",
            "Hospodin je můj pastýř, nebudu mít nedostatek. Dopřává mi odpočívat na travnatých nivách.",
            "Na počátku bylo Slovo, to Slovo bylo u Boha, to Slovo byl Bůh.",
            "Otče náš, jenž jsi na nebesích, buď posvěceno tvé jméno."
        ),
        globalEdition(
            "gl_sk_kat", "SK-KAT", "Slovak — Sväté Písmo (Katolícky)", "1995", TranslationStyleKind.CATHOLIC,
            "Slovakia", "Eslovaquia",
            "Pán je môj pastier, nič mi nechýba.", "Pán je môj pastier",
            "Blahoslavení chudobní v duchu, lebo ich je nebeské kráľovstvo; blahoslavení tí, čo šíria pokoj.",
            "Pán je môj pastier, nič mi nechýba: pasie ma na zelených pašienkach.",
            "Na počiatku bolo Slovo a Slovo bolo u Boha a to Slovo bolo Boh.",
            "Otče náš, ktorý si na nebesiach, posväť sa meno tvoje."
        ),
        globalEdition(
            "gl_hr_jb", "HR-JB", "Croatian — Jeruzalemska Biblija (Catholic)", "1968–1994", TranslationStyleKind.CATHOLIC,
            "Croatia", "Croacia",
            "Gospodin je pastir moj: ni u čem ja ne oskudijevam.", "Gospodin je pastir moj",
            "Blago siromasima duhom: njihovo je kraljevstvo nebesko! Blago mirotvorcima.",
            "Gospodin je pastir moj: ni u čem ja ne oskudijevam; na poljanama zelenim on mi daje odmora.",
            "U početku bijaše Riječ i Riječ bijaše u Boga i Riječ bijaše Bog.",
            "Oče naš, koji jesi na nebesima! Sveti se ime tvoje! Dođi kraljevstvo tvoje!"
        ),
        globalEdition(
            "gl_sr_dk", "SR-DK", "Serbian — Daničić–Karadžić Orthodox Bible", "1868", TranslationStyleKind.CLASSIC,
            "Serbia & Balkans", "Serbia y Balcanes",
            "Господ је пастир мој, ништа ми неће недостајати.", "Gospod je pastir moj",
            "Блажени сиромашни духом, јер је њихово Царство небеско; блажени миротворци.",
            "Господ је пастир мој, ништа ми неће недостајати. На зеленој паши пасе ме.",
            "У почетку бјеше Ријеч, и Ријеч бјеше у Бога, и Бог бјеше Ријеч.",
            "Оче наш који си на небесима, да се свети име Твоје."
        ),
        globalEdition(
            "gl_bg_syn", "BG-SYN", "Bulgarian — Synodal Orthodox Bible", "1925", TranslationStyleKind.CLASSIC,
            "Bulgaria", "Bulgaria",
            "Господ е Пастир мой; от нищо не ще се нуждая.", "Gospod e Pastir moy",
            "Блажени бедните духом, защото е тяхно царството небесно; блажени миротворците.",
            "Господ е Пастир мой; от нищо не ще се нуждая: Той ме настанява на злачни пасбища.",
            "В начало беше Словото, и Словото беше у Бога, и Словото беше Бог.",
            "Отче наш, Който си на небесата! Да се свети Твоето име."
        ),
        globalEdition(
            "gl_lt_rk", "LT-RK", "Lithuanian — Šventasis Raštas", "1998", TranslationStyleKind.CATHOLIC,
            "Lithuania", "Lituania",
            "Viešpats yra mano ganytojas – man nieko netrūksta.", "Viešpats yra mano ganytojas",
            "Palaiminti turintys vargdienio dvasią: jų yra dangaus karalystė; palaiminti taikdariai.",
            "Viešpats yra mano ganytojas – man nieko netrūksta. Žaliose pievose jis mane gano.",
            "Pradžioje buvo Žodis. Tas Žodis buvo pas Dievą, ir Žodis buvo Dievas.",
            "Tėve mūsų, kuris esi danguje! Teesie šventas tavo vardas."
        ),
        globalEdition(
            "gl_ka_mts", "KA-MTS", "Georgian — Mtskheta Orthodox Heritage Bible", "5th Century–1989", TranslationStyleKind.ANCIENT,
            "Georgia • Ancient Christian Kingdom", "Georgia • Antiguo Reino Cristiano",
            "უფალი მწყემსია ჩემი, არაფერი მომაკლდება.", "Upali mtskemsia chemi",
            "ნეტარ არიან გლახაკნი სულითა, რამეთუ მათი არს სასუფეველი ცათა.",
            "უფალი მწყემსია ჩემი, არაფერი მომაკლდება; მწვანე საძოვრებზე დამასვენებს.",
            "დასაბამიდან იყო სიტყვა, და სიტყვა იყო ღმერთთან, და სიტყვა იყო ღმერთი.",
            "მამაო ჩვენო, რომელი ხარ ცათა შინა, წმიდა იყავნ სახელი შენი."
        ),
        globalEdition(
            "gl_hy_arm", "HY-ARM", "Armenian — Classical Grabar & Modern Bible", "405 AD–1994", TranslationStyleKind.ANCIENT,
            "Armenia • First Christian Nation (301 AD)", "Armenia • Primera Nación Cristiana",
            "Տէրն է իմ հովիւը, եւ ինձ ոչինչ չի պակասի։", "Tern e im hovive",
            "Երանելի են հոգով աղքատները, որովհետեւ նրանցն է երկնքի արքայութիւնը։",
            "Տէրն է իմ հովիւը, եւ ինձ ոչինչ չի պակասի. դալար արօտներում նա ինձ հանգստացնում է։",
            "Սկզբում էր Բանը, եւ Բանը Աստծոյ մօտ էր, եւ Բանը Աստուած էր։",
            "Հայր մեր, որ երկնքում ես, սուրբ թող լինի քո անունը։"
        ),

        // === MIDDLE EAST & NORTH AFRICA (6) ===
        globalEdition(
            "gl_ar_svd", "AR-SVD", "Arabic — Smith & Van Dyck (الكتاب المقدس)", "1865", TranslationStyleKind.CLASSIC,
            "Middle East & Arabic Christian Churches", "Medio Oriente e Iglesias Árabes",
            "الرَّبُّ رَاعِيَّ فَلاَ يُعْوِزُنِي شَيْءٌ.", "Ar-Rabb ra'iyya fala yu'wizuni shay'",
            "طُوبَى لِلْمَسَاكِينِ بِالرُّوحِ، لأَنَّ لَهُمْ مَلَكُوتَ السَّمَاوَاتِ؛ طُوبَى لِصَانِعِي السَّلاَمِ.",
            "الرَّبُّ رَاعِيَّ فَلاَ يُعْوِزُنِي شَيْءٌ. فِي مَرَاعٍ خُضْرٍ يُرْبِضُنِي.",
            "فِي الْبَدْءِ كَانَ الْكَلِمَةُ، وَالْكَلِمَةُ كَانَ عِنْدَ اللهِ، وَكَانَ الْكَلِمَةُ اللهَ.",
            "أَبَانَا الَّذِي فِي السَّمَاوَاتِ، لِيَتَقَدَّسِ اسْمُكَ، لِيَأْتِ مَلَكُوتُكَ."
        ),
        globalEdition(
            "gl_ar_jes", "AR-JES", "Arabic — Jesuit Catholic Bible (الترجمة اليسوعية)", "1881–1988", TranslationStyleKind.CATHOLIC,
            "Beirut • Catholic Arabic 73-Book Canon", "Beirut • Canon Católico Árabe",
            "الرَّبُّ راعِيَّ فما مِن شَيءٍ يُعوِزُني.", "Ar-Rabb ra'iyya",
            "طوبى لِلفُقَراءِ بِالرُّوح، فإِنَّ لَهم مَلكوتَ السَّموات؛ طوبى لِلسَّاعينَ إِلى السَّلام.",
            "الرَّبُّ راعِيَّ فما مِن شَيءٍ يُعوِزُني. في مُروجٍ خُضْرٍ يُرْبِضُني.",
            "في البَدءِ كانَ الكَلِمَة، والكَلِمَةُ كانَ لَدى الله، والكَلِمَةُ هو الله.",
            "أَبانا الَّذي في السَّموات، لِيُقَدَّسِ اسْمُك، لِيَأتِ مَلَكوتُك."
        ),
        globalEdition(
            "gl_he_tan", "HE-TAN", "Hebrew — Tanakh & Delitzsch New Covenant", "Ancient–1877", TranslationStyleKind.ANCIENT,
            "Holy Land • Biblical Hebrew", "Tierra Santa • Hebreo Bíblico",
            "יְהוָה רֹעִי לֹא אֶחְסָר", "Adonai ro'i, lo echsar",
            "אַשְׁרֵי עֲנִיֵּי רוּחַ כִּי לָהֶם מַלְכוּת הַשָּׁמָיִם; אַשְׁרֵי רֹדְפֵי שָׁלוֹם.",
            "יְהוָה רֹעִי לֹא אֶחְסָר. בִּנְאוֹת דֶּשֶׁא יַרְבִּיצֵנִי עַל־מֵי מְנֻחוֹת יְנַהֲלֵנִי.",
            "בְּרֵאשִׁית הָיָה הַדָּבָר וְהַדָּבָר הָיָה אֵת הָאֱלֹהִים וֵאלֹהִים הָיָה הַדָּבָר.",
            "אָבִינוּ שֶׁבַּשָּׁמַיִם יִתְקַדַּשׁ שְׁמֶךָ תָּבֹא מַלְכוּתֶךָ."
        ),
        globalEdition(
            "gl_tr_kk", "TR-KK", "Turkish — Kutsal Kitap (Anatolia Heritage)", "2001", TranslationStyleKind.BALANCED,
            "Turkey • Land of the Seven Churches", "Turquía • Tierra de las Siete Iglesias",
            "RAB çobanımdır, eksiğim olmaz.", "Rab çobanımdır",
            "Ne mutlu ruhta yoksul olanlara! Çünkü Göklerin Egemenliği onlarındır; ne mutlu barışı sağlayanlara!",
            "RAB çobanımdır, eksiğim olmaz. Beni yemyeşil çayırlarda yatırır.",
            "Başlangıçta Söz vardı. Söz Tanrı'yla birlikteydi ve Söz Tanrı'ydı.",
            "Göklerdeki Babamız, adın kutsal kılınsın. Egemenliğin gelsin."
        ),
        globalEdition(
            "gl_fa_per", "FA-PER", "Persian (Farsi) — Tarjomeh-ye Qadim & Contemporary", "1895–2014", TranslationStyleKind.CLASSIC,
            "Iran & Persian Heritage", "Irán y Herencia Persa",
            "خداوند شبان من است، محتاج به هیچ چیز نخواهم بود.", "Khodavand shaban-e man ast",
            "خوشا به حال مسکینان در روح، زیرا ملکوت آسمان از آن ایشان است؛ خوشا به حال صلح‌کنندگان.",
            "خداوند شبان من است، محتاج به هیچ چیز نخواهم بود. در مرتع‌های سبز مرا می‌خواباند.",
            "در ابتدا کلمه بود و کلمه نزد خدا بود و کلمه خدا بود.",
            "ای پدر ما که در آسمانی، نام تو مقدس باد، ملکوت تو بیاید."
        ),
        globalEdition(
            "gl_cop_boh", "COP-BOH", "Coptic — Bohairic & Sahidic Egyptian Heritage", "3rd–4th Century AD", TranslationStyleKind.ANCIENT,
            "Egypt • Coptic Orthodox & Catholic", "Egipto • Herencia Copta",
            "Ⲡϭⲟⲓⲥ ⲡⲉⲧⲁⲙⲟⲛⲓ ⲙ̀ⲙⲟⲓ ⲟⲩⲟϩ ⲛ̀ⲛⲉ ϩ̀ⲗⲓ ⲉⲣϧⲁⲉ ⲙ̀ⲙⲟⲓ", "Pchois pet-amoni emmoi",
            "Blessed are the poor in spirit, for theirs is the kingdom of the heavens (Coptic Gospel of St. Matthew).",
            "The Lord is my shepherd, and nothing shall be lacking to me; in a place of green pasture He makes me dwell.",
            "ϧⲉⲛ ⲧⲁⲣⲭⲏ ⲛⲉ ⲡⲓⲥⲁϫⲓ ⲡⲉ — In the beginning was the Word, and the Word was with God.",
            "Our Father who art in the heavens, hallowed be Thy name, Thy kingdom come."
        ),

        // === SUB-SAHARAN AFRICA (11) ===
        globalEdition(
            "gl_sw_suv", "SW-SUV", "Swahili — Biblia Takatifu (Union Version)", "1952", TranslationStyleKind.CLASSIC,
            "East Africa (Kenya, Tanzania, Uganda)", "África Oriental",
            "Bwana ndiye mchungaji wangu, sitapungukiwa na kitu.", "Bwana ndiye mchungaji wangu",
            "Heri walio maskini wa roho, maana ufalme wa mbinguni ni wao; heri wapatanishi.",
            "Bwana ndiye mchungaji wangu, sitapungukiwa na kitu. Katika malisho ya majani mabichi hunilaza.",
            "Hapo mwanzo kulikuwako Neno, naye Neno alikuwako kwa Mungu, naye Neno alikuwa Mungu.",
            "Baba yetu uliye mbinguni, jina lako litukuzwe, ufalme wako uje."
        ),
        globalEdition(
            "gl_am_eth", "AM-ETH", "Amharic — Ethiopian Holy Bible (መጽሐፍ ቅዱስ)", "1962", TranslationStyleKind.ETHIOPIAN,
            "Ethiopia • 81-Book Orthodox Heritage", "Etiopía • Canon de 81 Libros",
            "እግዚአብሔር እረኛዬ ነው፥ የሚያሳጣኝም የለም።", "Egziabher erenyaye new",
            "በመንፈስ ድሆች የሆኑ ብፁዓን ናቸው፥ መንግሥተ ሰማያት የእነርሱ ናትና።",
            "እግዚአብሔር እረኛዬ ነው፥ የሚያሳጣኝም የለም። በለመለመ መስክ ያሳድረኛል።",
            "በመጀመሪያው ቃል ነበረ፥ ቃልም በእግዚአብሔር ዘንድ ነበረ፥ ቃልም እግዚአብሔር ነበረ።",
            "በሰማያት የምትኖር አባታችን ሆይ፥ ስምህ ይቀደስ፤ መንግሥትህ ትምጣ።"
        ),
        globalEdition(
            "gl_yo_bm", "YO-BM", "Yoruba — Bíbélì Mímọ́", "1900–2008", TranslationStyleKind.CLASSIC,
            "Nigeria & West Africa", "Nigeria y África Occidental",
            "Olúwa ni olùṣọ́-àgùntàn mi; èmi kì yóò ṣe aláìní.", "Oluwa ni oluso-aguntan mi",
            "Alábùkún fún ni àwọn òtòṣì ní ẹ̀mí: nítorí tiwọn ni ìjọba ọ̀run; alábùkún fún ni àwọn onílàjà.",
            "Olúwa ni olùṣọ́-àgùntàn mi; èmi kì yóò ṣe aláìní. Ó mú mi dùbúlẹ̀ ní pápá oko tútù.",
            "Ní àtètèkọ́ṣe ni Ọ̀rọ̀ wà, Ọ̀rọ̀ sì wà pẹ̀lú Ọlọ́run, Ọlọ́run sì ni Ọ̀rọ̀ náà.",
            "Baba wa tí ń bẹ ní ọ̀run, kí a bọ̀wọ̀ fún orúkọ rẹ."
        ),
        globalEdition(
            "gl_ig_bn", "IG-BN", "Igbo — Baịbụl Nsọ", "1913–2007", TranslationStyleKind.BALANCED,
            "Nigeria", "Nigeria",
            "Onyenwe anyị bụ onye na-azụ m dị ka atụrụ; ọ dịghị ihe ga-akọ m.", "Onyenwe anyi bu onye na-azu m",
            "Ngọzi na-adịrị ndị ogbenye n'ime mmụọ, n'ihi na alaeze eluigwe bụ nke ha; ngọzi na-adịrị ndị na-eme udo.",
            "Onyenwe anyị bụ onye na-azụ m dị ka atụrụ; ọ dịghị ihe ga-akọ m. N'ala ahịhịa ndụ ka ọ na-eme ka m dinara.",
            "Na mbụ ka Okwu ahụ dị, Okwu ahụ na Chineke nọkwa, Okwu ahụ bụkwa Chineke.",
            "Nna anyị nke bi n'eluigwe, ka e doo aha gị nsọ."
        ),
        globalEdition(
            "gl_ha_lmt", "HA-LMT", "Hausa — Littafi Mai Tsarki", "1932–2010", TranslationStyleKind.BALANCED,
            "West & Central Africa", "África Occidental y Central",
            "Ubangiji ne makiyayina, ba abin da zan rasa.", "Ubangiji ne makiyayina",
            "Masu albarka ne matalauta a ruhu, domin mulkin sama nasu ne; masu albarka ne masu neman salama.",
            "Ubangiji ne makiyayina, ba abin da zan rasa. Yakan sa in kwanta a cikin korayen makiyaya.",
            "Tun fil azal akwai Kalma, Kalma kuwa tana tare da Allah, Kalma kuwa Allah ce.",
            "Ubanmu wanda ke cikin sama, a tsarkake sunanka, mulkinka ya zo."
        ),
        globalEdition(
            "gl_zu_ib", "ZU-IB", "Zulu — IBhayibheli Elingcwele", "1959–2020", TranslationStyleKind.CLASSIC,
            "South Africa", "Sudáfrica",
            "UJehova ungumalusi wami, angiyikuswela lutho.", "UJehova ungumalusi wami",
            "Babusisiwe abampofu emoyeni, ngokuba umbuso wezulu ungowabo; babusisiwe abalamulayo.",
            "UJehova ungumalusi wami, angiyikuswela lutho. Uyangilalisa emadlelweni aluhlaza.",
            "Ekuqaleni wayekhona uLizwi, uLizwi wayekuNkulunkulu, uLizwi wayenguNkulunkulu.",
            "Baba wethu osezulwini, malingcweliswe igama lakho; mawufike umbuso wakho."
        ),
        globalEdition(
            "gl_xh_ib", "XH-IB", "Xhosa — IBhayibhile Eyingcwele", "1975–1996", TranslationStyleKind.BALANCED,
            "South Africa", "Sudáfrica",
            "UYehova ngumalusi wam, andisweli lutho.", "UYehova ngumalusi wam",
            "Banoyolo abangamahlwempu ngomoya, ngokuba ubukumkani bamazulu bubabo; banoyolo abaxolisi.",
            "UYehova ngumalusi wam, andisweli lutho. Undilalisa emadlelweni aluhlaza.",
            "Ekuqalekeni wayekho uLizwi, waye uLizwi enoThixo, waye uLizwi enguThixo.",
            "Bawo wethu osemazulwini, malingcwaliswe igama lakho."
        ),
        globalEdition(
            "gl_lg_bay", "LG-BAY", "Luganda — Bayibuli Entukuvu (Uganda Martyrs)", "1968", TranslationStyleKind.CLASSIC,
            "Uganda • Land of St. Charles Lwanga", "Uganda • Tierra de los Mártires",
            "Mukama ye musumba wange; siryetaaga kintu.", "Mukama ye musumba wange",
            "Balina omukisa abaavu mu mwoyo: kubanga obwakabaka obw'omu ggulu bwe bwabwe; balina omukisa abatabaganya.",
            "Mukama ye musumba wange; siryetaaga kintu. Angalamiza mu ddundiro ery'omuddo omuto.",
            "Mu lubereberye mwalimu Kigambo, Kigambo n'aba awali Katonda, Kigambo n'aba Katonda.",
            "Kitaffe ali mu ggulu, erinnya lyo litukuzibwe, obwakabaka bwo bujje."
        ),
        globalEdition(
            "gl_rw_bib", "RW-BIB", "Kinyarwanda — Bibiliya Ntagatifu (Kibeho)", "1957–1993", TranslationStyleKind.CATHOLIC,
            "Rwanda • Land of Our Lady of Kibeho", "Ruanda • Tierra de Kibeho",
            "Uhoraho ni we mushumba wanjye, nta cyo nzakena.", "Uhoraho ni we mushumba wanjye",
            "Hahirwa abakene ku mutima, kuko Ubwami bw'ijuru ari ubwabo; hahirwa abaharanira amahoro.",
            "Uhoraho ni we mushumba wanjye, nta cyo nzakena. Andagira mu rwuri rw'ubwatsi bubisi.",
            "Mbere na mbere Jambo yariho; Jambo yabanaga n'Imana, kandi Jambo yari Imana.",
            "Dawe uri mu ijuru, izina ryawe ryubahwe, ingoma yawe yogere hose."
        ),
        globalEdition(
            "gl_mg_bai", "MG-BAI", "Malagasy — Ny Baiboly Masina", "1835–1965", TranslationStyleKind.CLASSIC,
            "Madagascar", "Madagascar",
            "Jehovah no Mpiandry ahy, tsy hanan-java-mahory aho.", "Jehovah no Mpiandry ahy",
            "Sambatra ny malahelo am-panahy, fa azy ny fanjakan'ny lanitra; sambatra ny mpampihavana.",
            "Jehovah no Mpiandry ahy, tsy hanan-java-mahory aho. Mampandry ahy amin'ny ahi-maitso Izy.",
            "Tamin'ny voalohany ny Teny, ary ny Teny tao amin'Andriamanitra, ary ny Teny dia Andriamanitra.",
            "Rainay Izay any an-danitra, hohamasinina anie ny anaranao."
        ),
        globalEdition(
            "gl_af_byb", "AF-BYB", "Afrikaans — Die Bybel", "1933–1983", TranslationStyleKind.BALANCED,
            "Southern Africa", "África Austral",
            "Die Here is my herder, ek kom niks kort nie.", "Die Here is my herder",
            "Geseënd is dié wat weet hoe afhanklik hulle van God is, want aan hulle behoort die koninkryk van die hemel.",
            "Die Here is my herder, ek kom niks kort nie. Hy laat my rus in groen weivelde.",
            "In die begin was die Woord daar, en die Woord was by God, en die Woord was self God.",
            "Ons Vader wat in die hemel is, laat u Naam geheilig word; laat u koninkryk kom."
        ),

        // === ASIA & PACIFIC ISLANDS (16) ===
        globalEdition(
            "gl_tl_adb", "TL-ADB", "Tagalog / Filipino — Ang Dating Biblia & MBB", "1905–2005", TranslationStyleKind.CATHOLIC,
            "Philippines • Catholic & Christian Heritage", "Filipinas • Herencia Cristiana",
            "Ang Panginoon ay aking pastor; hindi ako mangangailangan.", "Ang Panginoon ay aking pastor",
            "Mapapalad ang mga mapagpakumbaba, sapagkat kanila ang kaharian ng langit; mapapalad ang mga gumagawa ng kapayapaan.",
            "Ang Panginoon ang aking pastol; hindi ako magkukulang. Pinahihimlay niya ako sa luntiang pastulan.",
            "Nang pasimula ay naroon na ang Salita; ang Salita ay kasama ng Diyos, at ang Salita ay Diyos.",
            "Ama namin, sumasalangit ka, sambahin ang ngalan mo, mapasaamin ang kaharian mo."
        ),
        globalEdition(
            "gl_ceb_ab", "CEB-AB", "Cebuano — Ang Biblia (Bugna)", "1917–2003", TranslationStyleKind.BALANCED,
            "Visayas & Mindanao, Philippines", "Filipinas (Cebuano)",
            "Ang Ginoo mao ang akong magbalantay; walay makulang kanako.", "Ang Ginoo mao ang akong magbalantay",
            "Bulahan ang mga kabus sa espiritu, kay ila ang gingharian sa langit; bulahan ang mga magbubuhat sa kalinaw.",
            "Ang Ginoo mao ang akong magbalantay; walay makulang kanako. Siya nagapahigda kanako sa malunhaw nga sibsibanan.",
            "Sa sinugdan mao na ang Pulong, ug ang Pulong uban sa Dios, ug ang Pulong Dios.",
            "Amahan namo nga anaa sa langit, pagabalaanon unta ang imong ngalan."
        ),
        globalEdition(
            "gl_id_tb", "ID-TB", "Indonesian — Alkitab Terjemahan Baru", "1974", TranslationStyleKind.BALANCED,
            "Indonesia", "Indonesia",
            "TUHAN adalah gembalaku, takkan kekurangan aku.", "Tuhan adalah gembalaku",
            "Berbahagialah orang yang miskin di hadapan Allah, karena merekalah yang empunya Kerajaan Sorga.",
            "TUHAN adalah gembalaku, takkan kekurangan aku. Ia membaringkan aku di padang yang berumput hijau.",
            "Pada mulanya adalah Firman; Firman itu bersama-sama dengan Allah dan Firman itu adalah Allah.",
            "Bapa kami yang di sorga, dikuduskanlah nama-Mu, datanglah Kerajaan-Mu."
        ),
        globalEdition(
            "gl_ms_alk", "MS-ALK", "Malay — Alkitab Berita Baik", "1987", TranslationStyleKind.BALANCED,
            "Malaysia & Singapore", "Malasia y Singapur",
            "TUHAN ialah gembalaku; aku tidak akan kekurangan apa-apa.", "Tuhan ialah gembalaku",
            "Berbahagialah orang yang sedar akan keperluan rohani mereka, kerana Kerajaan Syurga milik mereka.",
            "TUHAN ialah gembalaku; aku tidak akan kekurangan apa-apa. Dia membaringkan aku di padang rumput hijau.",
            "Pada mulanya Firman sudah ada. Firman bersama-sama Allah dan Firman itu ialah Allah.",
            "Bapa kami yang di syurga, semoga nama-Mu dihormati, semoga pemerintahan-Mu datang."
        ),
        globalEdition(
            "gl_vi_kt", "VI-KT", "Vietnamese — Kinh Thánh (Vietnamese Martyrs)", "1926–2011", TranslationStyleKind.CATHOLIC,
            "Vietnam", "Vietnam",
            "Chúa là mục tử chăn dắt tôi, tôi chẳng thiếu thốn gì.", "Chúa là mục tử chăn dắt tôi",
            "Phúc thay ai có tâm hồn nghèo khó, vì Nước Trời là của họ; phúc thay ai xây dựng hòa bình.",
            "Chúa là mục tử chăn dắt tôi, tôi chẳng thiếu thốn gì. Trong đồng cỏ xanh tươi, Người cho tôi nằm nghỉ.",
            "Lúc khởi đầu đã có Ngôi Lời. Ngôi Lời vẫn hướng về Thiên Chúa, và Ngôi Lời là Thiên Chúa.",
            "Lạy Cha chúng con ở trên trời, chúng con nguyện danh Cha cả sáng."
        ),
        globalEdition(
            "gl_th_thsv", "TH-THSV", "Thai — พระคริสตธรรมคัมภีร์ (Thai Standard)", "1971–2011", TranslationStyleKind.BALANCED,
            "Thailand", "Tailandia",
            "พระยาห์เวห์ทรงเลี้ยงดูข้าพเจ้าดุจเลี้ยงแกะ ข้าพเจ้าจะไม่ขัดสน", "Phra Yahweh song liang du khaphachao",
            "บุคคลผู้ใดรู้สึกบกพร่องฝ่ายวิญญาณ ผู้นั้นเป็นสุข เพราะแผ่นดินสวรรค์เป็นของเขา",
            "พระยาห์เวห์ทรงเลี้ยงดูข้าพเจ้าดุจเลี้ยงแกะ ข้าพเจ้าจะไม่ขัดสน พระองค์ทรงทำให้ข้าพเจ้านอนลงที่ทุ่งหญ้าเขียวสด",
            "ในปฐมกาลพระวาทะทรงดำรงอยู่ และพระวาทะทรงอยู่กับพระเจ้า และพระวาทะทรงเป็นพระเจ้า",
            "ข้าแต่พระบิดาของข้าพระองค์ทั้งหลาย ผู้สถิตในสวรรค์ ขอให้พระนามของพระองค์เป็นที่เคารพสักการะ"
        ),
        globalEdition(
            "gl_ko_krv", "KO-KRV", "Korean — 성경 (Korean Revised & Catholic CBCK)", "1961–2005", TranslationStyleKind.CATHOLIC,
            "South Korea • Land of St. Andrew Kim", "Corea del Sur",
            "주님은 나의 목자, 나는 아쉬울 것 없어라.", "Junimeun naui mokja",
            "행복하여라, 마음이 가난한 사람들! 하늘 나라가 그들의 것이다. 행복하여라, 평화를 이루는 사람들!",
            "주님은 나의 목자, 나는 아쉬울 것 없어라. 푸른 풀밭에 나를 쉬게 하시고 잔잔한 물가로 나를 이끄시네.",
            "한처음에 말씀이 계셨다. 말씀은 하느님과 함께 계셨는데 말씀은 하느님이셨다.",
            "하늘에 계신 우리 아버지, 아버지의 이름이 거룩히 빛나시며 아버지의 나라가 오시며."
        ),
        globalEdition(
            "gl_ja_jc", "JA-JC", "Japanese — 聖書 (Shinkaiyaku & Interconfessional)", "1955–2018", TranslationStyleKind.BALANCED,
            "Japan • Land of Nagasaki Martyrs", "Japón • Tierra de los Mártires",
            "主は私の羊飼い。私は乏しいことがありません。", "Shu wa watashi no hitsujikai",
            "心の貧しい人々は、幸いである、天の国はその人たちのものである。平和を実現する人々は、幸いである。",
            "主はわたしの羊飼い、わたしには何も欠けることがない。主はわたしを青草の原に休ませ。",
            "初めに言があった。言は神と共にあった。言は神であった。",
            "天におられるわたしたちの父よ、み名が聖とされますように。み国が来ますように。"
        ),
        globalEdition(
            "gl_zh_cuvt", "ZH-CUVT", "Chinese (Traditional) — 和合本聖經 (CUV)", "1919", TranslationStyleKind.CLASSIC,
            "Taiwan, Hong Kong & Chinese Diaspora", "Chino Tradicional",
            "耶和華是我的牧者，我必不致缺乏。", "Yēhéhuá shì wǒ de mùzhě",
            "虛心的人有福了！因為天國是他們的。使人和睦的人有福了！因為他們必稱為神的兒子。",
            "耶和華是我的牧者，我必不致缺乏。他使我躺臥在青草地上，領我在可安歇的水邊。",
            "太初有道，道與神同在，道就是神。",
            "我們在天上的父：願人都尊你的名為聖。願你的國降臨。"
        ),
        globalEdition(
            "gl_zh_sigao", "ZH-SIGAO", "Chinese (Catholic) — 思高聖經 (Studium Biblicum)", "1968", TranslationStyleKind.CATHOLIC,
            "Catholic 73-Book Chinese Canon", "Canon Católico Chino (Sigao)",
            "上主是我的牧者，我實在一無所缺。", "Shàngzhǔ shì wǒ de mùzhě",
            "神貧的人是有福的，因為天國是他們的；締造和平的人是有福的，因為他們要稱為天主的子女。",
            "上主是我的牧者，我實在一無所缺。他使我臥在青綠的草場，又領我走近幽靜的水旁。",
            "在起初已有聖言，聖言與天主同在，聖言就是天主。",
            "我們的天父，願你的名受顯揚，願你的國來臨。"
        ),
        globalEdition(
            "gl_hi_ov", "HI-OV", "Hindi — पवित्र बाइबिल (Pavitr Bible)", "1954–2017", TranslationStyleKind.BALANCED,
            "India • Northern & Central India", "India (Hindi)",
            "यहोवा मेरा चरवाहा है, मुझे कुछ घटी न होगी।", "Yahovah mera charwaha hai",
            "धन्य हैं वे, जो मन के दीन हैं, क्योंकि स्वर्ग का राज्य उन्हीं का है; धन्य हैं वे, जो मेल करानेवाले हैं।",
            "प्रभु मेरा चरवाहा है, मुझे कोई कमी न होगी। वह मुझे हरी हरी चराइयों में बैठाता है।",
            "आदि में वचन था, और वचन परमेश्वर के साथ था, और वचन परमेश्वर था।",
            "हे हमारे पिता, तू जो स्वर्ग में है; तेरा नाम पवित्र माना जाए। तेरा राज्य आए।"
        ),
        globalEdition(
            "gl_ta_tv", "TA-TV", "Tamil — பரிசுத்த வேதாகமம் (Thiruviviliam)", "1715–1995", TranslationStyleKind.CATHOLIC,
            "South India & Sri Lanka (St. Thomas Heritage)", "Sur de India y Sri Lanka",
            "ஆண்டவர் என் ஆயர்; எனக்கேதும் குறையில்லை.", "Andavar en aayar",
            "ஏழையரின் உள்ளத்தோர் பேறுபெற்றோர்; ஏனெனில் விண்ணரசு அவர்களுக்குரியது. அமைதி ஏற்படுத்துவோர் பேறுபெற்றோர்.",
            "ஆண்டவர் என் ஆயர்; எனக்கேதும் குறையில்லை. பசும்புல் வெளிமீது என்னை அவர் இளைப்பாறச் செய்வார்.",
            "தொடக்கத்தில் வாக்கு இருந்தது; அவ்வாக்கு கடவுளோடு இருந்தது; அவ்வாக்கு கடவுளாயும் இருந்தது.",
            "விண்ணுலகில் இருக்கிற எங்கள் தந்தையே, உமது பெயர் தூயதெனப் போற்றப்பெறுக."
        ),
        globalEdition(
            "gl_ml_svp", "ML-SVP", "Malayalam — സത്യവേദപുസ്തകം (St. Thomas Christians)", "1910–1981", TranslationStyleKind.CATHOLIC,
            "Kerala, India • Syro-Malabar & Orthodox", "Kerala, India (Malayalam)",
            "കർത്താവാണ് എന്റെ ഇടയൻ; എനിക്കൊന്നിനും കുറവുണ്ടാവുകയില്ല.", "Karthavaanu ente idayan",
            "ആത്മാവിൽ ദരിദ്രരായവർ ഭാഗ്യവാന്മാർ; സ്വർഗ്ഗരാജ്യം അവരുടേതാണ്. സമാധാനം സ്ഥാപിക്കുന്നവർ ഭാഗ്യവാന്മാർ.",
            "കർത്താവാണ് എന്റെ ഇടയൻ; എനിക്കൊന്നിനും കുറവുണ്ടാവുകയില്ല. പച്ചയായ പുൽത്തകിടിയിൽ അവിടുന്ന് എന്നെ കിടത്തുന്നു.",
            "ആദിയിൽ വചനം ഉണ്ടായിരുന്നു; വചനം ദൈവത്തോടുകൂടെ ആയിരുന്നു; വചനം ദൈവമായിരുന്നു.",
            "സ്വർഗ്ഗസ്ഥനായ ഞങ്ങളുടെ പിതാവേ, അങ്ങയുടെ നാമം പൂജിതമാകണമേ."
        ),
        globalEdition(
            "gl_te_pg", "TE-PG", "Telugu — పరిశుద్ధ గ్రంథము (Parisuddha Grandham)", "1881–2000", TranslationStyleKind.BALANCED,
            "Andhra Pradesh & Telangana, India", "India (Telugu)",
            "యెహోవా నా కాపరి నాకు లేమి కలుగదు.", "Yehova na kapari",
            "ఆత్మవిషయమై దీనులైనవారు ధన్యులు; పరలోకరాజ్యము వారిది. సమాధానపరచువారు ధన్యులు.",
            "యెహోవా నా కాపరి నాకు లేమి కలుగదు. పచ్చికగల చోట్ల ఆయన నన్ను పరుండజేయుచున్నాడు.",
            "ఆదియందు వాక్యముండెను, వాక్యము దేవునియొద్ద ఉండెను, వాక్యము దేవుడై యుండెను.",
            "పరలోకమందున్న మా తండ్రీ, నీ నామము పరిశుద్ధపరచబడుగాక."
        ),
        globalEdition(
            "gl_bn_pb", "BN-PB", "Bengali — পবিত্র বাইবেল (William Carey Heritage)", "1809–2000", TranslationStyleKind.CLASSIC,
            "Bengal & Bangladesh (St. Teresa of Kolkata)", "Bengala y Calcuta",
            "সদাপ্রভু আমার পালক, আমার অভাব হবে না।", "Sodaprobhu amar palok",
            "ধন্য তারা যারা আত্মাতে দীনহীন, কারণ স্বর্গরাজ্য তাদেরই; ধন্য যারা শান্তি স্থাপন করে।",
            "সদাপ্রভু আমার পালক, আমার অভাব হবে না। তিনি আমাকে সবুজ চারণভূমিতে শয়ন করান।",
            "আদিতে বাক্য ছিলেন, এবং বাক্য ঈশ্বরের কাছে ছিলেন, এবং বাক্য ঈশ্বর ছিলেন।",
            "হে আমাদের স্বর্গস্থ পিতা, তোমার নাম পবিত্র বলিয়া মান্য হউক।"
        ),
        globalEdition(
            "gl_ur_km", "UR-KM", "Urdu — کتابِ مقدس (Kitab-e-Muqaddas)", "1899–2007", TranslationStyleKind.CLASSIC,
            "Pakistan & Northern India", "Pakistán y Norte de India",
            "خُداوند میرا چوپان ہے، مُجھے کُچھ کمی نہ ہوگی۔", "Khudawand mera chaupan hai",
            "مُبارک ہیں وہ جو دِل کے غریب ہیں کِیُونکہ آسمان کی بادشاہی اُنہی کی ہے؛ مُبارک ہیں وہ جو صُلح کراتے ہیں۔",
            "خُداوند میرا چوپان ہے، مُجھے کُچھ کمی نہ ہوگی۔ وہ مُجھے ہری ہری چراگاہوں میں بٹھاتا ہے۔",
            "اِبتدا میں کلام تھا اور کلام خُدا کے ساتھ تھا اور کلام خُدا تھا۔",
            "اے ہمارے باپ تُو جو آسمان پر ہے تیرا نام پاک مانا جائے۔"
        ),

        // === INDIGENOUS AMERICAS, PACIFIC & UNIVERSAL (7) ===
        globalEdition(
            "gl_nah_ev", "NAH-MX", "Náhuatl — Yancuic Tlahtolli (Language of St. Juan Diego!)", "1550s–2005", TranslationStyleKind.CATHOLIC,
            "Central Mexico • Tepeyac & St. Juan Diego", "México • Lengua de San Juan Diego",
            "In Totecuiyo noichcapixqui, amo tlen nechpoloz.", "In Totecuiyo noichcapixqui",
            "Cenca qualli in inyollo in icnotlaca, ipampa in ilhuicac tlatocayotl inaxca; qualli in teyolcehuianime.",
            "In Totecuiyo noichcapixqui, amo tlen nechpoloz. Nechcehuia ipan xoxouhqui zacatla.",
            "Ipan in pehualiztli catca in Tlahtolli, ihuan in Tlahtolli ihuan Dios catca.",
            "Totatzin in ilhuicac timoyetztica, ma yectenehualo in motocatzin."
        ),
        globalEdition(
            "gl_qu_ds", "QU-PE", "Quechua — Diospa Simin Qelqa (Andes Heritage)", "1986–2004", TranslationStyleKind.BALANCED,
            "Peru, Bolivia & Ecuador (Andes)", "Perú, Bolivia y Ecuador (Andes)",
            "Señorqa michiqniymi, manam imapas pisipuwanqachu.", "Señorqa michiqniymi",
            "Kusisamiyuqmi espiritupi wakchakunaqa, paykunapam hanaq pacha munaychakuyqa; kusisamiyuqmi hawkayay maskaqkuna.",
            "Señorqa michiqniymi, manam imapas pisipuwanqachu. Qomer pastokunapim samachiwan.",
            "Qallariypim Palabraqa karqan, chay Palabraqa Dioswanmi karqan, chay Palabraqa Diosmi karqan.",
            "Hanaq pachapi kaq Taytayku, sutiyki yupaychasqa kachun."
        ),
        globalEdition(
            "gl_gn_nn", "GN-PY", "Guaraní — Ñandejára Ñe'ẽ (Paraguay & Missions)", "1997", TranslationStyleKind.CATHOLIC,
            "Paraguay & Guarani Missions", "Paraguay y Misiones Guaraníes",
            "Ñandejára che rerekua, mba'eve naikotevẽi chéve.", "Ñandejára che rerekua",
            "Ovy'a umi imboriahúva ipy'apýpe, imba'égui yvága rréino; ovy'a umi py'aguapy apoha.",
            "Ñandejára che rerekua, mba'eve naikotevẽi chéve. Kapi'ipe rovyũ apytépe che mombytu'u.",
            "Iñepyrũmbýpe oĩ va'ekue pe Ñe'ẽ, ha pe Ñe'ẽ oĩ va'ekue Tupã ndive, ha pe Ñe'ẽ ha'e va'ekue Tupã.",
            "Ore Ru reiméva yvágape, toñembojerovia nde réra."
        ),
        globalEdition(
            "gl_chr_nt", "CHR-US", "Cherokee — ᎧᏃᎮᏛ ᎢᏤ (Sequoyah Syllabary Heritage)", "1860", TranslationStyleKind.CLASSIC,
            "Cherokee Nation • North America", "Nación Cheroqui • Norteamérica",
            "ᎤᎬᏫᏳᎯ ᎠᎩᏍᏆᏂᎪᏗᏍᎩ, ᎥᏝ ᎪᎱᏍᏗ ᎠᎩᏲᎱᏎᏗ ᏱᎩ.", "Ugwiyuhi agisquanigodisgi",
            "ᎣᏏᏳ ᎢᏳᎾᎵᏍᏓᏁᏗ ᎤᏲ ᎢᏳᎾᏛᎿᏕᎩ ᏧᎾᏓᏅᏙ; ᎦᎸᎳᏗ ᎤᎬᏫᏳᎯ ᎨᏒ ᎤᎾᏤᎵᏰᏃ.",
            "The Lord is my shepherd; I shall not want. He makes me lie down in green pastures (Cherokee Psalter).",
            "ᏗᏓᎴᏂᏍᎬ ᎧᏃᎮᏛ ᎡᎮᎢ, ᎠᎴ ᎧᏃᎮᏛ ᎤᏁᎳᏅᎯ ᎢᏧᎳᎭ ᎠᏁᎮᎢ — In the beginning was the Word.",
            "ᎣᎩᏙᏓ ᎦᎸᎳᏗ ᎮᎯ, ᎦᎸᏉᏗᏳ ᎨᏎᏍᏗ ᏕᏣᏙᎥᎢ."
        ),
        globalEdition(
            "gl_haw_bh", "HAW-US", "Hawaiian — Baibala Hemolele (St. Damien of Molokaʻi)", "1839–2012", TranslationStyleKind.CLASSIC,
            "Hawaiʻi • Islands of Aloha", "Hawái • Islas del Aloha",
            "O Iehova ko'u kahuhipa; aole au e nele.", "O Iehova ko'u kahuhipa",
            "Pomaikai ka poe haahaa ka naau, no ka mea, no lakou ke aupuni o ka lani; pomaikai ka poe uwao.",
            "O Iehova ko'u kahuhipa; aole au e nele. Ua hoomoe mai oia ia'u ma na kula uliuli.",
            "I kinohi ka Logou, a me ke Akua pu ka Logou, a o ke Akua no ka Logou.",
            "E ko makou Makua iloko o ka lani, e hoano ia kou inoa."
        ),
        globalEdition(
            "gl_mi_pt", "MI-NZ", "Māori — Te Paipera Tapu", "1868–1952", TranslationStyleKind.CLASSIC,
            "Aotearoa / New Zealand", "Nueva Zelanda (Māori)",
            "Ko Ihowa toku hepara; e kore ahau e hapa.", "Ko Ihowa toku hepara",
            "Ka hari te hunga e ngakau iti ana: no ratou hoki te rangatiratanga o te rangi; ka hari te hunga hohou rongo.",
            "Ko Ihowa toku hepara; e kore ahau e hapa. E whakatakoto ana ia i ahau ki nga wahi tarutaru hou.",
            "I te timatanga te Kupu, i te Atua te Kupu, ko te Atua ano te Kupu.",
            "E to matou Matua i te rangi, kia tapu tou ingoa."
        ),
        globalEdition(
            "gl_sm_tp", "SM-WS", "Samoan — O le Tusi Paia", "1862–1969", TranslationStyleKind.BALANCED,
            "Samoa & South Pacific", "Samoa y Pacífico Sur",
            "O Ieova o lo'u leoleo mamoe ia; e leai se mea ou te mativa ai.", "O Ieova o lo'u leoleo mamoe ia",
            "Amuia e loto maulalo, aua e o latou le malo o le lagi; amuia e faatupuina le filemu.",
            "O Ieova o lo'u leoleo mamoe ia; e leai se mea ou te mativa ai. Na te faataoto ia te au i mea e tutupu ai le mutia.",
            "Sa i le amataga le Upu, sa i le Atua le Upu, o le Atua foi le Upu.",
            "Lo matou Tama e o i le lagi, ia paia lou suafa."
        )
    )
}
