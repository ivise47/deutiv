package com.ivdu.app

internal data class Question(val en: String, val fa: String, val optionsEn: List<String>, val optionsFa: List<String>, val answer: Int, val whyEn: String, val whyFa: String, val isReview: Boolean = false)
internal data class GrammarTable(val titleEn: String, val titleFa: String, val headers: List<String>, val rows: List<List<String>>)
internal data class GrammarSection(val titleEn: String, val titleFa: String, val en: String, val fa: String, val examplesEn: List<String>, val examplesFa: List<String>, val headers: List<String> = emptyList(), val rows: List<List<String>> = emptyList(), val extraTables: List<GrammarTable> = emptyList())
internal data class Lesson(val number: Int, val titleEn: String, val titleFa: String, val sections: List<GrammarSection>, val questions: List<Question>) {
    val topicsEn get() = sections.map { it.titleEn }
    val topicsFa get() = sections.map { it.titleFa }
}
private fun sectionTables(te: String, tf: String): List<GrammarTable> {
    val k = te.lowercase()
    fun t(en: String, fa: String, h: List<String>, vararg rows: List<String>) = GrammarTable(en, fa, h, rows.toList())
    return when {
        "nationalities" in k -> listOf(
            t("Nationality words","واژه‌های ملیت",listOf("Use","German form","Example"),listOf("Country","capitalized","Deutschland / Italien"),listOf("Adjective","lowercase","die deutsche Sprache"),listOf("Person (masculine)","capitalized","ein Deutscher"),listOf("Person (feminine)","capitalized","eine Deutsche")),
            t("aussehen conjugation","صرف فعل جداشدنی aussehen",listOf("Person","Form","Example"),listOf("ich","sehe ... aus","Ich sehe müde aus."),listOf("du","siehst ... aus","Du siehst gut aus."),listOf("er/sie/es","sieht ... aus","Sie sieht freundlich aus."))
        )
        "dative pronouns" in k -> listOf(
            t("Dative personal pronouns","ضمیرهای شخصی در داتیو",listOf("Nominative","Dative","Example"),listOf("ich","mir","Hilf mir."),listOf("du","dir","Ich danke dir."),listOf("er / es","ihm","Das gehört ihm."),listOf("sie","ihr","Das gefällt ihr."),listOf("wir","uns","Er hilft uns."),listOf("ihr","euch","Das passt euch."),listOf("sie / Sie","ihnen / Ihnen","Ich danke Ihnen.")),
            t("Dative verbs","فعل‌های داتیوساز",listOf("Verb","Meaning","Example"),listOf("helfen","کمک کردن","Ich helfe dem Kind."),listOf("danken","تشکر کردن","Wir danken der Frau."),listOf("gefallen","مورد پسند بودن","Der Film gefällt mir."),listOf("gehören","متعلق بودن","Das Buch gehört ihm."),listOf("passen","مناسب بودن","Die Jacke passt dir."))
        )
        "perfekt" in k -> listOf(
            t("Choosing haben or sein","انتخاب فعل کمکی",listOf("Auxiliary","Typical use","Example"),listOf("haben","most verbs; transitive verbs","Ich habe gelernt."),listOf("sein","change of place/state; sein, bleiben, werden","Wir sind gefahren.")),
            t("Partizip II formation","ساخت Partizip II",listOf("Verb type","Pattern","Example"),listOf("Regular","ge- + stem + -t","machen → gemacht"),listOf("-ieren verbs","no ge- + -t","studieren → studiert"),listOf("Inseparable prefix","no ge-","besuchen → besucht"),listOf("Strong verbs","often stem change + -en","schreiben → geschrieben"),listOf("Separable verbs","prefix + ge + stem","einkaufen → eingekauft"))
        )
        "separable verbs" in k -> listOf(
            t("Separable verb pattern","الگوی فعل جداشدنی",listOf("Infinitive","Main clause","With modal"),listOf("aufstehen","Ich stehe früh auf.","Ich muss früh aufstehen."),listOf("einkaufen","Wir kaufen heute ein.","Wir wollen heute einkaufen."),listOf("anrufen","Er ruft mich an.","Er möchte mich anrufen.")),
            t("seit + dative","کاربرد seit با داتیو",listOf("Time phrase","Case","Example"),listOf("seit einem Jahr","Dative","Ich lerne seit einem Jahr Deutsch."),listOf("seit einer Woche","Dative","Sie wohnt seit einer Woche hier."),listOf("seit drei Tagen","Dative plural","Wir warten seit drei Tagen."))
        )
        "weil-clauses" in k -> listOf(
            t("weil subordinate-clause frame","قالب جملهٔ وابسته با weil",listOf("Part","Position","Example"),listOf("weil","starts subordinate clause","..., weil"),listOf("Subject","after weil","..., weil ich"),listOf("Finite verb","at the end","..., weil ich müde bin.")),
            t("Main clause vs weil-clause","مقایسهٔ جملهٔ اصلی و وابسته",listOf("Clause","Verb position","Example"),listOf("Main clause","position 2","Ich bleibe heute hier."),listOf("weil-clause","final","..., weil ich krank bin."),listOf("Subordinate first","comma + inversion","Weil ich Zeit habe, komme ich."))
        )
        "demonstrative" in k || "dieser" in k -> listOf(
            t("dieser declension","صرف dieser",listOf("Case","Masculine","Neuter","Feminine","Plural"),listOf("Nominative","dieser","dieses","diese","diese"),listOf("Accusative","diesen","dieses","diese","diese"),listOf("Dative","diesem","diesem","dieser","diesen")),
            t("Demonstrative use","کاربرد ضمیر اشاره",listOf("German","Meaning","Example"),listOf("dieser","this (masculine)","Dieser Mann ist nett."),listOf("diese","this (feminine) / these","Diese Tasche ist neu."),listOf("dieses","this (neuter)","Dieses Buch ist gut."))
        )
        "welcher" in k -> listOf(
            t("welcher forms","صرف welcher",listOf("Case","Masculine","Neuter","Feminine","Plural"),listOf("Nominative","welcher","welches","welche","welche"),listOf("Accusative","welchen","welches","welche","welche"),listOf("Dative","welchem","welchem","welcher","welchen")),
            t("welcher or was für ein?","تفاوت welcher و was für ein",listOf("Question","Meaning","Example"),listOf("welcher","which one? (choice)","Welchen Film sehen wir?"),listOf("was für ein","what kind of?","Was für einen Film magst du?"))
        )
        "comparative" in k || "superlative" in k -> listOf(
            t("Comparison patterns","الگوهای مقایسه",listOf("Meaning","Structure","Example"),listOf("Comparative","-er + als","größer als"),listOf("Equality","so + adjective + wie","so groß wie"),listOf("Superlative","am + -(e)sten","am größten")),
            t("Irregular comparisons","صفت‌های مقایسه‌ای بی‌قاعده",listOf("Positive","Comparative","Superlative"),listOf("gut","besser","am besten"),listOf("viel","mehr","am meisten"),listOf("gern","lieber","am liebsten"),listOf("hoch","höher","am höchsten"))
        )
        "regular verbs in the präteritum" in k -> listOf(
            t("Weak-verb Präteritum endings","پسوندهای گذشتهٔ فعل باقاعده",listOf("Person","Ending","sagen"),listOf("ich","-te","sagte"),listOf("du","-test","sagtest"),listOf("er/sie/es","-te","sagte"),listOf("wir","-ten","sagten"),listOf("ihr","-tet","sagtet"),listOf("sie/Sie","-ten","sagten")),
            t("Stems ending in -t or -d","فعل‌های با بنِ پایان‌یافته به t یا d",listOf("Infinitive","ich","du","er/sie/es"),listOf("arbeiten","arbeitete","arbeitetest","arbeitete"),listOf("reden","redete","redetest","redete"),listOf("warten","wartete","wartetest","wartete"))
        )
        "irregular verbs in the präteritum" in k -> listOf(
            t("Common irregular Präteritum forms","فعل‌های بی‌قاعده در گذشته",listOf("Infinitive","ich","du","er/sie/es","wir"),listOf("sein","war","warst","war","waren"),listOf("haben","hatte","hattest","hatte","hatten"),listOf("kommen","kam","kamst","kam","kamen"),listOf("denken","dachte","dachtest","dachte","dachten"),listOf("kennen","kannte","kanntest","kannte","kannten")),
            t("Irregular verb examples","نمونهٔ فعل‌های بی‌قاعده",listOf("Infinitive","Präteritum","Example"),listOf("sprechen","sprach","Er sprach mit mir."),listOf("geben","gab","Sie gab mir das Buch."),listOf("gehen","ging","Wir gingen nach Hause."),listOf("sehen","sah","Ich sah einen Film."))
        )
        "giving advice" in k || "sollte" in k -> listOf(
            t("sollen in Präteritum","صرف sollen در گذشته",listOf("Person","Form","Meaning"),listOf("ich","sollte","I should / was supposed to"),listOf("du","solltest","you should"),listOf("er/sie/es","sollte","he/she should"),listOf("wir","sollten","we should"),listOf("ihr","solltet","you (plural) should"),listOf("sie/Sie","sollten","they / you formal should")),
            t("Advice sentence frame","ساختار جملهٔ توصیه",listOf("Position","Element","Example"),listOf("1","subject","Du"),listOf("2","solltest","solltest"),listOf("middle","advice","mehr schlafen"),listOf("end","optional infinitive","—"))
        )
        "opposites of adjectives" in k -> listOf(
            t("Adjective opposites","متضاد صفت‌ها",listOf("Adjective","Opposite","Meaning"),listOf("freundlich","unfreundlich","دوستانه / غیردوستانه"),listOf("sympathisch","unsympathisch","دلنشین / ناخوشایند"),listOf("glücklich","unglücklich","خوشحال / ناراحت"),listOf("geduldig","ungeduldig","صبور / بی‌حوصله"),listOf("gesund","krank","سالم / بیمار")),
            t("Adjective position","جایگاه صفت",listOf("Use","Pattern","Example"),listOf("After sein","sein + adjective","Er ist freundlich."),listOf("After aussehen","aussehen + adjective","Sie sieht müde aus."),listOf("Before noun","adjective ending required","ein freundlicher Mann"))
        )
        "two-way prepositions" in k || "an, in, auf" in k -> listOf(
            t("Wo or Wohin?","تفاوت مکان و مقصد",listOf("Question","Case","Example"),listOf("Wo? (where?)","Dative","Das Buch liegt auf dem Tisch."),listOf("Wohin? (where to?)","Accusative","Ich lege das Buch auf den Tisch.")),
            t("Two-way prepositions","حروف اضافهٔ دوحالته",listOf("Preposition","Dative: location","Accusative: destination"),listOf("an","an der Wand","an die Wand"),listOf("auf","auf dem Tisch","auf den Tisch"),listOf("in","im Zimmer","ins Zimmer"),listOf("unter","unter dem Bett","unter das Bett"),listOf("neben","neben dem Sofa","neben das Sofa"),listOf("vor","vor dem Haus","vor das Haus"),listOf("hinter","hinter dem Haus","hinter das Haus"),listOf("über","über dem Tisch","über den Tisch"),listOf("zwischen","zwischen den Stühlen","zwischen die Stühle"))
        )
        "position and placement" in k -> listOf(
            t("Position vs placement verbs","فعل‌های وضعیت و قراردادن",listOf("Position","Placement","Meaning"),listOf("liegen","legen","افقی قرار داشتن / گذاشتن"),listOf("stehen","stellen","عمودی قرار داشتن / گذاشتن"),listOf("sitzen","setzen","نشسته بودن / نشاندن"),listOf("hängen","hängen","آویزان بودن / آویزان کردن")),
            t("Verb with case pattern","الگوی فعل و حالت",listOf("Verb","Question","Example"),listOf("liegen","Wo? + Dative","Das Buch liegt auf dem Tisch."),listOf("legen","Wohin? + Accusative","Ich lege das Buch auf den Tisch."),listOf("stehen / stellen","Wo? / Wohin?","Die Lampe steht / Ich stelle die Lampe ..."))
        )
        "possessive determiner euer" in k -> listOf(
            t("euer endings","پسوندهای euer",listOf("Case / gender","Form","Example"),listOf("Nominative masculine","euer","euer Vater"),listOf("Nominative feminine","eure","eure Mutter"),listOf("Accusative masculine","euren","euren Vater"),listOf("Dative masculine / neuter","eurem","mit eurem Vater"),listOf("Dative feminine","eurer","mit eurer Mutter"),listOf("Dative plural","euren + noun -n","mit euren Freunden")),
            t("Possessive determiner pattern","الگوی ضمیر ملکی",listOf("Owner","Stem","Example"),listOf("du","dein-","dein Buch"),listOf("ihr (plural)","euer-","euer Haus"),listOf("Sie (formal)","Ihr-","Ihr Name"))
        )
        "indefinite pronouns" in k -> listOf(
            t("einer / eine / eins","صرف ضمیر جایگزین",listOf("Gender","Nominative","Accusative"),listOf("Masculine","einer","einen"),listOf("Feminine","eine","eine"),listOf("Neuter","eins","eins"),listOf("Plural","welche","welche")),
            t("Replacing a repeated noun","جایگزینی اسم تکراری",listOf("Original","Replacement","Example"),listOf("der Löffel","einer","Hier ist einer."),listOf("die Tüte","eine","Ich nehme eine."),listOf("das Messer","eins","Ich brauche eins."),listOf("die Gläser","welche","Ich habe welche."))
        )
        "konjunktiv ii" in k -> listOf(
            t("Konjunktiv II forms","صرف Konjunktiv II",listOf("Infinitive","ich","du","er/sie/es","wir"),listOf("haben","hätte","hättest","hätte","hätten"),listOf("können","könnte","könntest","könnte","könnten"),listOf("sein","wäre","wärst","wäre","wären")),
            t("Polite request and wish","درخواست مؤدبانه و آرزو",listOf("Function","Pattern","Example"),listOf("Wish","Ich hätte gern ...","Ich hätte gern einen Tee."),listOf("Polite request","Könnten Sie ...?","Könnten Sie mir helfen?"),listOf("Hypothetical state","Wenn ich ... wäre","Wenn ich reich wäre, ..."))
        )
        "reflexive" in k -> listOf(
            t("Reflexive pronouns","ضمیرهای انعکاسی",listOf("Person","Accusative","Dative"),listOf("ich","mich","mir"),listOf("du","dich","dir"),listOf("er/sie/es","sich","sich"),listOf("wir","uns","uns"),listOf("ihr","euch","euch"),listOf("sie/Sie","sich","sich")),
            t("Reflexive verb patterns","الگوی فعل انعکاسی",listOf("Verb","Preposition / case","Example"),listOf("sich freuen","auf + Akk. (future)","Ich freue mich auf den Urlaub."),listOf("sich erinnern","an + Akk.","Ich erinnere mich an dich."),listOf("sich interessieren","für + Akk.","Sie interessiert sich für Musik."),listOf("sich beschweren","über + Akk.","Er beschwert sich über den Lärm."))
        )
        "time expressions" in k || "time:" in k -> listOf(
            t("Time expressions","عبارت‌های زمانی",listOf("Expression","Meaning","Example"),listOf("seit + Dativ","since / continuing","seit einem Jahr"),listOf("in + Dativ","in (future time)","in einer Woche"),listOf("während + Genitiv","during","während des Urlaubs"),listOf("von ... bis","from ... until","von Montag bis Freitag"),listOf("bis","until","bis morgen"),listOf("für + Akkusativ","for (duration)","für zwei Wochen")),
            t("Time phrase contrast","مقایسهٔ عبارت‌های زمانی",listOf("Question","Expression","Example"),listOf("Since when?","seit","Seit wann lernst du?"),listOf("During what?","während + Genitive","während des Films"),listOf("Until when?","bis","bis morgen"))
        )
        "verb-preposition" in k || "fixed verb-preposition" in k -> listOf(
            t("Verb + fixed preposition","فعل همراه حرف اضافهٔ ثابت",listOf("Verb","Preposition + case","Example"),listOf("warten","auf + Akk.","Ich warte auf den Bus."),listOf("denken","an + Akk.","Ich denke an dich."),listOf("sich interessieren","für + Akk.","Ich interessiere mich für Kunst."),listOf("träumen","von + Dat.","Ich träume von einer Reise."),listOf("sich ärgern","über + Akk.","Wir ärgern uns über den Lärm."),listOf("sich erinnern","an + Akk.","Ich erinnere mich an dich.")),
            t("Verb and preposition must be learned together","فعل و حرف اضافه را با هم حفظ کن",listOf("Verb","Question","Answer"),listOf("warten auf","Worauf?","Auf den Bus."),listOf("träumen von","Wovon?","Von einer Reise."),listOf("denken an","Woran?","An die Ferien."))
        )
        "wo(r)-" in k -> listOf(
            t("wo(r)- and da(r)-","پرسش و پاسخ با wo(r)- و da(r)-",listOf("Question","Answer","Meaning"),listOf("Worauf?","darauf","on / for what"),listOf("Woran?","daran","on / about what"),listOf("Wofür?","dafür","for what"),listOf("Wovon?","davon","of / about what"),listOf("Worüber?","darüber","about what")),
            t("People vs things","تفاوت پرسش دربارهٔ شخص و چیز",listOf("Thing","Person","Example"),listOf("Worauf?","Auf wen?","Worauf wartest du?"),listOf("Woran?","An wen?","An wen denkst du?"),listOf("Wovon?","Von wem?","Von wem träumst du?"))
        )
        "word formation" in k -> listOf(
            t("Verb to noun","تبدیل فعل به اسم",listOf("Verb","Noun","Meaning"),listOf("enden","das Ende","پایان"),listOf("wohnen","die Wohnung","خانه / آپارتمان"),listOf("gewinnen","der Gewinn","برد / سود"),listOf("fahren","der Fahrer","راننده"),listOf("helfen","der Helfer","کمک‌کننده")),
            t("Noun formation patterns","الگوهای اسم‌سازی",listOf("Pattern","Typical gender","Example"),listOf("-ung","feminine","die Wohnung"),listOf("-er (person)","often masculine","der Fahrer"),listOf("nominalized infinitive","neuter","das Essen"))
        )
        "ohne +" in k -> listOf(
            t("mit and ohne","تفاوت mit و ohne",listOf("Preposition","Case","Example"),listOf("mit","Dative","mit meiner Mutter"),listOf("ohne","Accusative","ohne meine Mutter")),
            t("Personal pronouns after prepositions","ضمیر پس از حرف اضافه",listOf("Base","mit (Dative)","ohne (Accusative)"),listOf("ich","mit mir","ohne mich"),listOf("du","mit dir","ohne dich"),listOf("er","mit ihm","ohne ihn"),listOf("sie","mit ihr","ohne sie"),listOf("wir","mit uns","ohne uns"))
        )
        "modal verbs in the präteritum" in k -> listOf(
            t("Modal verbs in Präteritum","فعل‌های مُدال در گذشته",listOf("Infinitive","ich","du","er/sie/es","wir"),listOf("müssen","musste","musstest","musste","mussten"),listOf("können","konnte","konntest","konnte","konnten"),listOf("dürfen","durfte","durftest","durfte","durften"),listOf("wollen","wollte","wolltest","wollte","wollten"),listOf("sollen","sollte","solltest","sollte","sollten")),
            t("Meaning of modal verbs","معنی فعل‌های مُدال",listOf("Verb","Core meaning","Example"),listOf("müssen","necessity","Ich musste lernen."),listOf("können","ability","Sie konnte schwimmen."),listOf("dürfen","permission","Wir durften gehen."),listOf("wollen","intention","Er wollte Arzt werden."),listOf("sollen","duty / advice","Du solltest schlafen."))
        )
        "deshalb" in k -> listOf(
            t("Connector word order","ترتیب جمله با پیونددهنده‌ها",listOf("Connector","Meaning","Verb position"),listOf("deshalb","therefore","position 2; subject follows"),listOf("wenn","if / when","verb at end"),listOf("dass","that","verb at end")),
            t("Main and subordinate clause patterns","الگوی جملهٔ اصلی و وابسته",listOf("Connector","Example","Verb placement"),listOf("deshalb","Ich bin müde, deshalb gehe ich.","position 2"),listOf("wenn","Wenn ich Zeit habe, komme ich.","at the end"),listOf("dass","Ich glaube, dass er kommt.","at the end"))
        )
        "aus, von and bis zu" in k -> listOf(
            t("Origin and endpoint","مبدأ و نقطهٔ پایان",listOf("Preposition","Meaning","Example"),listOf("aus + Dative","from inside / origin","aus dem Haus"),listOf("von + Dative","from a point/person","vom Bahnhof"),listOf("bis zu + Dative","up to / as far as","bis zum Park")),
            t("Contractions with zu","ترکیب‌های zu",listOf("Full form","Contraction","Example"),listOf("zu dem","zum","zum Bahnhof"),listOf("zu der","zur","zur Schule"),listOf("von dem","vom","vom Arzt"))
        )
        "für + accusative" in k -> listOf(
            t("für + accusative","für همراه آکوزاتیو",listOf("Gender","Phrase","Example"),listOf("Masculine","für einen Tag","Ich bleibe für einen Tag."),listOf("Neuter","für ein Wochenende","Wir bleiben für ein Wochenende."),listOf("Feminine","für eine Nacht","Sie bleibt für eine Nacht."),listOf("Plural","für zwei Wochen","Wir fahren für zwei Wochen.")),
            t("für vs seit","تفاوت für و seit",listOf("Preposition","Time meaning","Example"),listOf("für","planned / bounded duration","für zwei Tage"),listOf("seit","started in past and continues","seit zwei Tagen"))
        )
        "adjective endings" in k -> listOf(
            t("Adjective endings after definite articles","پسوند صفت پس از آرتیکل معرفه",listOf("Case","Masculine","Neuter","Feminine","Plural"),listOf("Nominative","-e","-e","-e","-en"),listOf("Accusative","-en","-e","-e","-en"),listOf("Dative","-en","-en","-en","-en")),
            t("Adjective endings after ein","پسوند صفت پس از ein",listOf("Case","Masculine","Neuter","Feminine","Plural"),listOf("Nominative","-er","-es","-e","—"),listOf("Accusative","-en","-es","-e","—"),listOf("Dative","-en","-en","-en","-en"))
        )
        "dative and accusative objects" in k -> listOf(
            t("Two-object verbs","فعل‌های دو مفعولی",listOf("Dative (person)","Accusative (thing)","Example"),listOf("meiner Freundin","einen Laptop","Ich schenke meiner Freundin einen Laptop."),listOf("meinem Vater","das Handy","Ich gebe meinem Vater das Handy."),listOf("dem Kind","ein Buch","Ich lese dem Kind ein Buch.")),
            t("Pronoun order","ترتیب ضمیرها",listOf("Combination","Typical order","Example"),listOf("Two nouns","Dative before accusative","Ich gebe dem Mann das Buch."),listOf("Two pronouns","Accusative before dative","Ich gebe es ihm."),listOf("Pronoun + noun","Pronoun usually first","Ich gebe ihm das Buch."))
        )
        "aus + dative" in k || "über + accusative" in k || "genitive" in k -> listOf(
            t("Prepositions and cases","حرف اضافه و حالت",listOf("Preposition","Case","Meaning"),listOf("aus","Dative","from / made of"),listOf("von","Dative","from"),listOf("über","Accusative (topic)","about"),listOf("während","Genitive","during")),
            t("Genitive articles","آرتیکل‌های گنیتیو",listOf("Gender","Definite","Indefinite"),listOf("Masculine","des Mannes","eines Mannes"),listOf("Neuter","des Kindes","eines Kindes"),listOf("Feminine","der Frau","einer Frau"),listOf("Plural","der Kinder","—"))
        )
        "lassen" in k -> listOf(
            t("lassen conjugation","صرف lassen",listOf("Person","Present"),listOf("ich","lasse"),listOf("du","lässt"),listOf("er/sie/es","lässt"),listOf("wir","lassen"),listOf("ihr","lasst"),listOf("sie/Sie","lassen")),
            t("lassen + infinitive","ساختار lassen همراه مصدر",listOf("Element","Example"),listOf("Subject","Ich"),listOf("conjugated lassen","lasse"),listOf("object","meine Uhr"),listOf("infinitive at end","reparieren."),listOf("Full sentence","Ich lasse meine Uhr reparieren."))
        )
        "indirect questions" in k -> listOf(
            t("W-question word order","ترتیب پرسش غیرمستقیم با کلمهٔ پرسشی",listOf("Direct question","Indirect clause","Verb"),listOf("Wo arbeitet sie?","..., wo sie arbeitet.","at end"),listOf("Wann fährt der Zug?","..., wann der Zug fährt.","at end"),listOf("Was kostet das?","..., was das kostet.","at end")),
            t("Question-word or ob","کلمهٔ پرسشی یا ob",listOf("Question type","Use","Example"),listOf("W-question","keep the W-word","..., wo er wohnt."),listOf("Yes/no","use ob","..., ob er Zeit hat."))
        )
        "yes/no indirect" in k -> listOf(
            t("ob clause","جملهٔ وابسته با ob",listOf("Part","Position","Example"),listOf("ob","starts clause","..., ob"),listOf("Subject","after ob","..., ob du"),listOf("Finite verb","at end","..., ob du Zeit hast.")),
            t("Direct to indirect","تبدیل پرسش مستقیم به غیرمستقیم",listOf("Direct","Indirect"),listOf("Hast du Zeit?","..., ob du Zeit hast."),listOf("Ist das wichtig?","..., ob das wichtig ist."))
        )
        "possessive forms" in k -> listOf(
            t("dein and Ihr","dein و Ihr",listOf("Form","Address","Example"),listOf("dein","informal singular","dein Wagen"),listOf("Ihr","formal Sie","Ihr Wagen"),listOf("ihr","her / their","ihre Freunde")),
            t("Possessive endings","پسوندهای ضمیر ملکی",listOf("Case","Masculine","Neuter","Feminine","Plural"),listOf("Nominative","dein","dein","deine","deine"),listOf("Accusative","deinen","dein","deine","deine"),listOf("Dative","deinem","deinem","deiner","deinen"))
        )
        "wem and wen" in k -> listOf(
            t("Wem or wen?","تفاوت wem و wen",listOf("Question","Case","Example"),listOf("Wem?","Dative","Wem gehört das Buch?"),listOf("Wen?","Accusative","Wen besuchst du?"),listOf("Was?","Accusative thing","Was kaufst du?")),
            t("Personal pronouns","ضمیرهای شخصی در سه حالت",listOf("Nominative","Accusative","Dative"),listOf("ich","mich","mir"),listOf("du","dich","dir"),listOf("er","ihn","ihm"),listOf("sie","sie","ihr"),listOf("wir","uns","uns"))
        )
        "passive" in k -> listOf(
            t("Present passive","مجهول زمان حال",listOf("Person","werden","Example"),listOf("ich","werde","Der Brief wird geschrieben."),listOf("du","wirst","Die Briefe werden geschrieben."),listOf("er/sie/es","wird","Das Essen wird gekocht."),listOf("wir","werden","Die E-Mail wird gesendet."),listOf("ihr","werdet","Das Haus wird gebaut."),listOf("sie/Sie","werden","Die Aufgabe wird erklärt.")),
            t("Active to passive","تبدیل معلوم به مجهول",listOf("Active","Passive"),listOf("Der Computer speichert den Text.","Der Text wird gespeichert."),listOf("Die Firma produziert Autos.","Autos werden produziert."),listOf("Man repariert das Fahrrad.","Das Fahrrad wird repariert."))
        )
        else -> listOf(
            t("Grammar pattern","الگوی گرامری",listOf("Element","Rule","Example"),listOf("Subject","identify who or what","Der Mann"),listOf("Finite verb","conjugated to match subject","arbeitet"),listOf("Other elements","follow case and word order","heute im Büro.")),
            t("Check the form","بررسی شکل دستوری",listOf("Check","Question","Reminder"),listOf("Case","Which case does the verb/preposition require?","Nominative / Accusative / Dative"),listOf("Ending","Does the article/adjective match?","gender + number + case"),listOf("Word order","Where is the finite verb?","position 2 or clause end"))
        )
    }
}
private fun sectionExamples(te: String): Pair<List<String>, List<String>> {
    val k = te.lowercase()
    val pairs = when {
        "nationalities" in k -> listOf("Ich spreche Deutsch und lerne auch Italienisch.","Er ist Deutscher, aber seine Frau ist Italienerin.","Du siehst heute sehr müde aus.")
        "irregular verbs in the präteritum" in k -> listOf("Gestern kam mein Bruder spät nach Hause.","Sie dachte lange über die Frage nach.","Wir sprachen nach dem Unterricht miteinander.")
        "regular verbs in the präteritum" in k -> listOf("Ich sagte ihm die Wahrheit.","Wir arbeiteten gestern bis sechs Uhr.","Sie wartete eine Stunde auf den Bus.")
        "opposites of adjectives" in k -> listOf("Mein Nachbar ist freundlich, aber sein Bruder ist unfreundlich.","Die Aufgabe ist einfach, nicht schwierig.","Nach dem Urlaub fühle ich mich glücklich.")
        "aus, von and bis zu" in k -> listOf("Ich komme gerade aus der Schule.","Sie kommt vom Training zurück.","Wir gehen bis zur Kreuzung.")
        "dative pronouns" in k -> listOf("Kannst du mir bitte helfen?","Ich danke Ihnen für die Nachricht.","Der rote Mantel gefällt meiner Schwester.")
        "perfekt" in k -> listOf("Ich habe gestern lange gearbeitet.","Wir sind um sieben Uhr angekommen.","Sie hat ihre Freundin angerufen.")
        "separable verbs" in k -> listOf("Der Unterricht fängt um neun Uhr an.","Ich kaufe am Samstag ein.","Er steht jeden Morgen früh auf.")
        "weil" in k -> listOf("Ich bleibe zu Hause, weil ich krank bin.","Weil der Bus spät kommt, nehme ich ein Taxi.","Sie lernt viel, weil sie die Prüfung bestehen möchte.")
        "demonstrative" in k || "dieser" in k -> listOf("Dieses Kleid ist sehr schön.","Ich nehme diesen Zug.","Mit dieser Tasche fahre ich zur Arbeit.")
        "welcher" in k -> listOf("Welchen Film möchtest du sehen?","Welche Schuhe passen dir?","Welches Restaurant ist geöffnet?")
        "comparative" in k -> listOf("Mein Bruder ist älter als ich.","Heute ist es genauso warm wie gestern.","Das ist die interessanteste Ausstellung.")
        "modal verbs" in k -> listOf("Wir mussten lange warten.","Sie konnte sehr gut Klavier spielen.","Er durfte heute früher gehen.","Als Kind durfte ich lange draußen spielen.","Wir wollten am Wochenende ins Kino gehen.","Sie sollte mehr lernen.")
        "präteritum" in k -> listOf("Früher wohnte ich in Berlin.","Wir spielten gestern Karten.","Sie arbeitete bis spät am Abend.")
        "should" in k || "sollte" in k -> listOf("Du solltest mehr Wasser trinken.","Ihr solltet pünktlich sein.","Sie sollten einen Termin vereinbaren.")
        "two-way prepositions" in k || "position and placement" in k || "an, in, auf" in k -> listOf("Die Lampe steht neben dem Sofa.","Ich stelle die Lampe neben das Sofa.","Die Kinder spielen im Garten.","Die Flasche steht auf dem Tisch.","Er stellt die Flasche auf den Tisch.","Das Bild hängt über dem Bett.")
        "possessive determiner euer" in k || "possessive forms" in k -> listOf("Ist das euer Auto?","Ich besuche eure Eltern.","Wir fahren mit eurem Wagen.")
        "indefinite pronouns" in k -> listOf("Ich habe einen Löffel. — Ich nehme einen.","Hier ist ein Glas. — Hier ist eins.","Hast du Äpfel? — Ja, ich habe welche.","Ich brauche eine Tüte.","Hast du ein Messer?","Sind noch Gläser da?","Ich suche einen Stuhl.","Hast du eine Zeitung?")
        "konjunktiv ii" in k || "wäre" in k -> listOf("Ich hätte gern einen Kaffee.","Könnten Sie mir bitte helfen?","Wenn ich reich wäre, würde ich viel reisen.","Hätten Sie einen Tisch für zwei?","Könnten wir die Speisekarte bekommen?","Ich hätte gern ein Mineralwasser.","Könnte ich bitte die Rechnung haben?","Wir hätten gern zwei Suppen.")
        "reflexive" in k -> listOf("Ich freue mich auf die Ferien.","Er ärgert sich über den Verkehr.","Wir müssen uns heute anmelden.")
        "time expressions" in k || "bis and von" in k || "für + accusative" in k -> listOf("Der Kurs dauert von Mai bis Juli.","Während des Urlaubs lese ich viel.","Wir bleiben für zwei Nächte.")
        "verb with prepositions" in k || "fixed verb-preposition" in k || "wo(r)-" in k || "preposition combinations" in k -> listOf("Worauf wartest du? — Auf den Bus.","Ich interessiere mich dafür.","Sie träumt von einer Reise.")
        "word formation" in k -> listOf("Die Wohnung ist sehr hell.","Der Fahrer wartet vor dem Haus.","Das Essen schmeckt ausgezeichnet.")
        "ohne" in k || "mit +" in k -> listOf("Ich fahre mit meinem Bruder.","Ohne meinen Schlüssel kann ich nicht hinein.","Sie lernt mit ihrer Freundin.","Ohne dich gehe ich nicht.","Mit meiner Schwester fahre ich nach Berlin.","Wir können ohne Auto fahren.")
        "deshalb" in k || "wenn and dass" in k -> listOf("Es regnet, deshalb bleiben wir zu Hause.","Wenn ich Zeit habe, rufe ich dich an.","Ich glaube, dass er heute kommt.","Ich bin müde, deshalb gehe ich früh ins Bett.","Wenn es regnet, bleiben wir zu Hause.","Ich weiß, dass du heute Zeit hast.")
        "dann" in k -> listOf("Zuerst frühstücke ich, dann gehe ich zur Schule.","Dann rufe ich meine Mutter an.","Wir essen und danach sehen wir einen Film.")
        "adjective endings" in k || "adjective" in k -> listOf("Ich kaufe einen schwarzen Mantel.","Sie trägt eine blaue Jacke.","Wir wohnen in einem kleinen Haus.")
        "dative and accusative objects" in k -> listOf("Ich schenke meinem Vater ein Buch.","Sie zeigt ihrer Freundin die Stadt.","Kannst du mir den Weg erklären?")
        "aus + dative: material" in k -> listOf("Der Stuhl ist aus Holz.","Die Flasche ist aus Glas.","Das Spielzeug ist aus Plastik.","Der Ball ist aus Leder.","Die Tasche ist aus Papier.","Sie kommt aus Italien.")
        "über + accusative" in k -> listOf("Wir sprechen über den neuen Film.","Sie schreibt einen Artikel über die Stadt.","Das Buch ist über deutsche Geschichte.","Ich lese etwas über Berlin.","Der Lehrer spricht über die Prüfung.","Wir diskutieren über das Problem.")
        "genitive possession" in k -> listOf("Das ist das Auto meines Nachbarn.","Die Farbe des T-Shirts ist blau.","Die Tasche meiner Schwester ist neu.","Der Name des Lehrers ist bekannt.","Die Fenster des Hauses sind groß.","Die Meinung der Kollegin ist wichtig.")
        "aus + dative" in k || "über + accusative" in k || "genitive" in k -> listOf("Der Tisch ist aus Holz.","Wir sprechen über den neuen Film.","Das ist das Auto meines Nachbarn.")
        "lassen" in k -> listOf("Ich lasse mein Fahrrad reparieren.","Wir lassen die Küche renovieren.","Sie lässt ihre Haare schneiden.")
        "indirect questions" in k || "ob" in k -> listOf("Weißt du, wann der Zug fährt?","Können Sie mir sagen, wo die Bank ist?","Ich weiß nicht, ob sie heute arbeitet.")
        "wem and wen" in k -> listOf("Wem schreibst du eine E-Mail?","Wen besuchst du am Wochenende?","Wem gehört diese Jacke?")
        "passive" in k -> listOf("Die Straße wird gereinigt.","Die Pakete werden morgen geliefert.","Das Formular wird online ausgefüllt.")
        "aus, von and bis" in k -> listOf("Ich komme gerade vom Arzt.","Wir gehen bis zum Bahnhof.","Sie kommt aus der Schule.")
        else -> listOf("Heute lerne ich eine neue Grammatikregel.","Am Wochenende besuchen wir unsere Freunde.","Kannst du mir das bitte erklären?")
    }
    val fa = pairs.map { sentence ->
        when {
            sentence.startsWith("Der Stuhl ist aus Holz") -> "صندلی از چوب ساخته شده است."
            sentence.startsWith("Die Flasche ist aus Glas") -> "بطری از شیشه ساخته شده است."
            sentence.startsWith("Das Spielzeug ist aus Plastik") -> "اسباب‌بازی از پلاستیک ساخته شده است."
            sentence.startsWith("Der Ball ist aus Leder") -> "توپ از چرم ساخته شده است."
            sentence.startsWith("Die Tasche ist aus Papier") -> "کیف از کاغذ ساخته شده است."
            sentence.startsWith("Sie kommt aus Italien") -> "او اهل ایتالیاست."
            sentence.startsWith("Wir sprechen über den neuen Film") -> "دربارهٔ فیلم جدید صحبت می‌کنیم."
            sentence.startsWith("Sie schreibt einen Artikel") -> "او مقاله‌ای دربارهٔ شهر می‌نویسد."
            sentence.startsWith("Das Buch ist über deutsche") -> "این کتاب دربارهٔ تاریخ آلمان است."
            sentence.startsWith("Ich lese etwas über Berlin") -> "چیزی دربارهٔ برلین می‌خوانم."
            sentence.startsWith("Der Lehrer spricht über") -> "معلم دربارهٔ امتحان صحبت می‌کند."
            sentence.startsWith("Wir diskutieren über das Problem") -> "دربارهٔ مشکل بحث می‌کنیم."
            sentence.startsWith("Die Farbe des T-Shirts") -> "رنگ تی‌شرت آبی است."
            sentence.startsWith("Die Tasche meiner Schwester") -> "کیف خواهرم جدید است."
            sentence.startsWith("Der Name des Lehrers") -> "نام معلم شناخته‌شده است."
            sentence.startsWith("Die Fenster des Hauses") -> "پنجره‌های خانه بزرگ هستند."
            sentence.startsWith("Die Meinung der Kollegin") -> "نظر همکار خانم مهم است."
            sentence.startsWith("Kannst du mir") -> "می‌توانی لطفاً به من کمک کنی؟"
            sentence.startsWith("Ich danke Ihnen") -> "از شما بابت پیام تشکر می‌کنم."
            sentence.startsWith("Der rote Mantel") -> "پالتوی قرمز مورد پسند خواهرم است."
            sentence.startsWith("Ich habe gestern") -> "دیروز مدت زیادی کار کردم."
            sentence.startsWith("Wir sind um sieben") -> "ساعت هفت رسیدیم."
            sentence.startsWith("Sie hat ihre Freundin") -> "او به دوستش تلفن زد."
            sentence.startsWith("Der Unterricht") -> "کلاس ساعت نه شروع می‌شود."
            sentence.startsWith("Ich kaufe am Samstag") -> "شنبه خرید می‌کنم."
            sentence.startsWith("Er steht") -> "او هر روز صبح زود بیدار می‌شود."
            sentence.startsWith("Ich bleibe zu Hause") -> "در خانه می‌مانم، چون بیمار هستم."
            sentence.startsWith("Weil der Bus") -> "چون اتوبوس دیر می‌رسد، تاکسی می‌گیرم."
            sentence.startsWith("Sie lernt viel") -> "او زیاد درس می‌خواند، چون می‌خواهد در امتحان قبول شود."
            sentence.startsWith("Dieses Kleid") -> "این لباس بسیار زیباست."
            sentence.startsWith("Ich nehme diesen Zug") -> "این قطار را انتخاب می‌کنم."
            sentence.startsWith("Mit dieser Tasche") -> "با این کیف به محل کار می‌روم."
            sentence.startsWith("Welchen Film") -> "می‌خواهی کدام فیلم را ببینی؟"
            sentence.startsWith("Welche Schuhe") -> "کدام کفش‌ها اندازهٔ تو هستند؟"
            sentence.startsWith("Welches Restaurant") -> "کدام رستوران باز است؟"
            sentence.startsWith("Mein Bruder") -> "برادرم از من بزرگ‌تر است."
            sentence.startsWith("Heute ist es genauso") -> "امروز دقیقاً به گرمی دیروز است."
            sentence.startsWith("Das ist die interessanteste") -> "این جالب‌ترین نمایشگاه است."
            sentence.startsWith("Früher wohnte") -> "قبلاً در برلین زندگی می‌کردم."
            sentence.startsWith("Wir mussten") -> "مجبور شدیم مدت زیادی منتظر بمانیم."
            sentence.startsWith("Sie konnte") -> "او پیانو را خیلی خوب می‌توانست بنوازد."
            sentence.startsWith("Du solltest") -> "بهتر است آب بیشتری بنوشی."
            sentence.startsWith("Ihr solltet") -> "بهتر است شما به‌موقع حاضر شوید."
            sentence.startsWith("Sie sollten") -> "بهتر است یک وقت ملاقات تعیین کنید."
            sentence.startsWith("Die Lampe") -> "چراغ کنار مبل قرار دارد."
            sentence.startsWith("Ich stelle") -> "چراغ را کنار مبل می‌گذارم."
            sentence.startsWith("Die Kinder") -> "بچه‌ها در باغ بازی می‌کنند."
            sentence.startsWith("Ist das euer") -> "آیا این ماشین شماست؟"
            sentence.startsWith("Ich besuche eure") -> "به دیدن والدین شما می‌روم."
            sentence.startsWith("Wir fahren mit eurem") -> "با خودروی شما سفر می‌کنیم."
            sentence.startsWith("Ich habe einen Löffel") -> "یک قاشق دارم؛ یکی را برمی‌دارم."
            sentence.startsWith("Hier ist ein Glas") -> "اینجا یک لیوان است؛ این هم یکی."
            sentence.startsWith("Hast du Äpfel") -> "سیب داری؟ بله، چندتا دارم."
            sentence.startsWith("Ich hätte gern") -> "یک قهوه میل دارم."
            sentence.startsWith("Könnten Sie") -> "ممکن است لطفاً به من کمک کنید؟"
            sentence.startsWith("Wenn ich reich") -> "اگر ثروتمند بودم، زیاد سفر می‌کردم."
            sentence.startsWith("Ich freue mich") -> "برای تعطیلات هیجان‌زده‌ام."
            sentence.startsWith("Er ärgert sich") -> "او از ترافیک عصبانی می‌شود."
            sentence.startsWith("Wir müssen uns") -> "امروز باید ثبت‌نام کنیم."
            sentence.startsWith("Der Kurs") -> "دوره از ماه مه تا ژوئیه طول می‌کشد."
            sentence.startsWith("Während des Urlaubs") -> "در طول تعطیلات زیاد مطالعه می‌کنم."
            sentence.startsWith("Wir bleiben für") -> "دو شب می‌مانیم."
            sentence.startsWith("Worauf wartest") -> "منتظر چه چیزی هستی؟ — منتظر اتوبوس."
            sentence.startsWith("Ich interessiere mich") -> "به آن علاقه‌مندم."
            sentence.startsWith("Sie träumt") -> "او رؤیای یک سفر را در سر دارد."
            sentence.startsWith("Die Wohnung") -> "آپارتمان بسیار روشن است."
            sentence.startsWith("Der Fahrer") -> "راننده جلوی خانه منتظر است."
            sentence.startsWith("Das Essen") -> "غذا طعم فوق‌العاده‌ای دارد."
            sentence.startsWith("Ich fahre mit") -> "با برادرم سفر می‌کنم."
            sentence.startsWith("Ohne meinen") -> "بدون کلیدم نمی‌توانم وارد شوم."
            sentence.startsWith("Sie lernt mit") -> "او با دوستش درس می‌خواند."
            sentence.startsWith("Es regnet") -> "باران می‌بارد؛ بنابراین در خانه می‌مانیم."
            sentence.startsWith("Wenn ich Zeit") -> "اگر وقت داشته باشم، به تو تلفن می‌کنم."
            sentence.startsWith("Ich glaube") -> "فکر می‌کنم او امروز می‌آید."
            sentence.startsWith("Zuerst frühstücke") -> "اول صبحانه می‌خورم، سپس به مدرسه می‌روم."
            sentence.startsWith("Dann rufe") -> "بعد به مادرم تلفن می‌زنم."
            sentence.startsWith("Wir essen") -> "غذا می‌خوریم و بعد فیلم می‌بینیم."
            sentence.startsWith("Ich kaufe einen") -> "یک پالتوی مشکی می‌خرم."
            sentence.startsWith("Sie trägt") -> "او یک کت آبی پوشیده است."
            sentence.startsWith("Wir wohnen") -> "در یک خانهٔ کوچک زندگی می‌کنیم."
            sentence.startsWith("Ich schenke") -> "به پدرم یک کتاب هدیه می‌دهم."
            sentence.startsWith("Sie zeigt") -> "او شهر را به دوستش نشان می‌دهد."
            sentence.startsWith("Kannst du mir den") -> "می‌توانی مسیر را به من توضیح بدهی؟"
            sentence.startsWith("Der Tisch") -> "میز از چوب ساخته شده است."
            sentence.startsWith("Wir sprechen") -> "دربارهٔ فیلم جدید صحبت می‌کنیم."
            sentence.startsWith("Das ist das Auto") -> "این خودروی همسایهٔ من است."
            sentence.startsWith("Ich lasse") -> "تعمیر دوچرخه‌ام را به تعمیرکار می‌سپارم."
            sentence.startsWith("Wir lassen") -> "بازسازی آشپزخانه را به متخصص می‌سپاریم."
            sentence.startsWith("Sie lässt") -> "او موهایش را کوتاه می‌کند (به آرایشگر می‌سپارد)."
            sentence.startsWith("Weißt du, wann") -> "می‌دانی قطار چه زمانی حرکت می‌کند؟"
            sentence.startsWith("Können Sie mir sagen") -> "می‌توانید به من بگویید بانک کجاست؟"
            sentence.startsWith("Ich weiß nicht") -> "نمی‌دانم آیا او امروز کار می‌کند یا نه."
            sentence.startsWith("Wem schreibst") -> "به چه کسی ایمیل می‌نویسی؟"
            sentence.startsWith("Wen besuchst") -> "آخر هفته به دیدن چه کسی می‌روی؟"
            sentence.startsWith("Wem gehört") -> "این کت متعلق به چه کسی است؟"
            sentence.startsWith("Die Straße") -> "خیابان تمیز می‌شود."
            sentence.startsWith("Die Pakete") -> "بسته‌ها فردا تحویل داده می‌شوند."
            sentence.startsWith("Das Formular") -> "فرم به‌صورت آنلاین تکمیل می‌شود."
            sentence.startsWith("Ich komme gerade vom") -> "همین الان از مطب پزشک می‌آیم."
            sentence.startsWith("Wir gehen bis zum Bahnhof") -> "تا ایستگاه راه می‌رویم."
            sentence.startsWith("Sie kommt aus") -> "او از مدرسه می‌آید."
            sentence.startsWith("Ich spreche Deutsch") -> "من آلمانی صحبت می‌کنم و ایتالیایی هم یاد می‌گیرم."
            sentence.startsWith("Er ist Deutscher") -> "او آلمانی است، اما همسرش ایتالیایی است."
            sentence.startsWith("Du siehst heute sehr") -> "امروز خیلی خسته به نظر می‌رسی."
            sentence.startsWith("Gestern kam") -> "دیروز برادرم دیر به خانه آمد."
            sentence.startsWith("Sie dachte lange") -> "او مدت زیادی دربارهٔ سؤال فکر کرد."
            sentence.startsWith("Wir sprachen") -> "بعد از کلاس با یکدیگر صحبت کردیم."
            sentence.startsWith("Ich sagte ihm") -> "حقیقت را به او گفتم."
            sentence.startsWith("Wir arbeiteten gestern") -> "دیروز تا ساعت شش کار کردیم."
            sentence.startsWith("Sie wartete eine") -> "او یک ساعت منتظر اتوبوس ماند."
            sentence.startsWith("Mein Nachbar") -> "همسایه‌ام خوش‌برخورد است، اما برادرش غیردوستانه است."
            sentence.startsWith("Die Aufgabe") -> "این تمرین ساده است، نه دشوار."
            sentence.startsWith("Nach dem Urlaub") -> "بعد از تعطیلات احساس خوشحالی می‌کنم."
            sentence.startsWith("Ich komme gerade aus") -> "همین الان از مدرسه می‌آیم."
            sentence.startsWith("Sie kommt vom Training") -> "او از تمرین برمی‌گردد."
            sentence.startsWith("Wir gehen bis zur") -> "تا تقاطع پیاده می‌رویم."
            sentence.startsWith("Ich brauche eine Tüte") -> "به یک کیسه نیاز دارم."
            sentence.startsWith("Hast du ein Messer") -> "چاقو داری؟"
            sentence.startsWith("Sind noch Gläser") -> "هنوز لیوانی باقی مانده است؟"
            sentence.startsWith("Ich suche einen Stuhl") -> "دنبال یک صندلی می‌گردم."
            sentence.startsWith("Hast du eine Zeitung") -> "روزنامه داری؟"
            sentence.startsWith("Hätten Sie einen Tisch") -> "آیا برای دو نفر میز دارید؟"
            sentence.startsWith("Könnten wir die Speisekarte") -> "ممکن است منو را به ما بدهید؟"
            sentence.startsWith("Ich hätte gern ein Mineralwasser") -> "یک آب معدنی میل دارم."
            sentence.startsWith("Könnte ich bitte die Rechnung") -> "ممکن است صورت‌حساب را بیاورید؟"
            sentence.startsWith("Wir hätten gern zwei Suppen") -> "ما دو سوپ میل داریم."
            sentence.startsWith("Die Flasche steht") -> "بطری روی میز قرار دارد."
            sentence.startsWith("Er stellt die Flasche") -> "او بطری را روی میز می‌گذارد."
            sentence.startsWith("Das Bild hängt") -> "تابلو بالای تخت آویزان است."
            sentence.startsWith("Ohne dich gehe") -> "بدون تو نمی‌روم."
            sentence.startsWith("Mit meiner Schwester") -> "با خواهرم به برلین سفر می‌کنم."
            sentence.startsWith("Wir können ohne Auto") -> "می‌توانیم بدون ماشین سفر کنیم."
            sentence.startsWith("Als Kind durfte") -> "در کودکی اجازه داشتم مدت زیادی بیرون بازی کنم."
            sentence.startsWith("Wir wollten am Wochenende") -> "می‌خواستیم آخر هفته به سینما برویم."
            sentence.startsWith("Sie sollte mehr lernen") -> "او باید بیشتر درس می‌خواند."
            sentence.startsWith("Ich bin müde") -> "خسته‌ام؛ بنابراین زود به رختخواب می‌روم."
            sentence.startsWith("Wenn es regnet") -> "اگر باران ببارد، در خانه می‌مانیم."
            sentence.startsWith("Ich weiß, dass du") -> "می‌دانم که امروز وقت داری."
            else -> "امروز یک ساختار گرامری جدید یاد می‌گیرم."
        }
    }
    val en = pairs.map { sentence ->
        when {
            sentence.startsWith("Der Stuhl ist aus Holz") -> "The chair is made of wood."
            sentence.startsWith("Die Flasche ist aus Glas") -> "The bottle is made of glass."
            sentence.startsWith("Das Spielzeug ist aus Plastik") -> "The toy is made of plastic."
            sentence.startsWith("Der Ball ist aus Leder") -> "The ball is made of leather."
            sentence.startsWith("Die Tasche ist aus Papier") -> "The bag is made of paper."
            sentence.startsWith("Sie kommt aus Italien") -> "She comes from Italy."
            sentence.startsWith("Wir sprechen über den neuen Film") -> "We are talking about the new film."
            sentence.startsWith("Sie schreibt einen Artikel") -> "She is writing an article about the city."
            sentence.startsWith("Das Buch ist über deutsche") -> "The book is about German history."
            sentence.startsWith("Ich lese etwas über Berlin") -> "I am reading something about Berlin."
            sentence.startsWith("Der Lehrer spricht über") -> "The teacher is talking about the exam."
            sentence.startsWith("Wir diskutieren über das Problem") -> "We are discussing the problem."
            sentence.startsWith("Die Farbe des T-Shirts") -> "The colour of the T-shirt is blue."
            sentence.startsWith("Die Tasche meiner Schwester") -> "My sister's bag is new."
            sentence.startsWith("Der Name des Lehrers") -> "The teacher's name is well known."
            sentence.startsWith("Die Fenster des Hauses") -> "The windows of the house are large."
            sentence.startsWith("Die Meinung der Kollegin") -> "The colleague's opinion is important."
            sentence.startsWith("Kannst du mir") -> "Can you please help me?"
            sentence.startsWith("Ich danke Ihnen") -> "Thank you for the message."
            sentence.startsWith("Der rote Mantel") -> "The red coat appeals to my sister."
            sentence.startsWith("Ich habe gestern") -> "I worked for a long time yesterday."
            sentence.startsWith("Wir sind um sieben") -> "We arrived at seven o'clock."
            sentence.startsWith("Sie hat ihre Freundin") -> "She called her friend."
            sentence.startsWith("Der Unterricht") -> "The lesson starts at nine."
            sentence.startsWith("Ich kaufe am Samstag") -> "I am shopping on Saturday."
            sentence.startsWith("Er steht") -> "He gets up early every morning."
            sentence.startsWith("Ich bleibe zu Hause") -> "I am staying home because I am ill."
            sentence.startsWith("Weil der Bus") -> "Because the bus is late, I am taking a taxi."
            sentence.startsWith("Sie lernt viel") -> "She studies a lot because she wants to pass the exam."
            sentence.startsWith("Dieses Kleid") -> "This dress is very beautiful."
            sentence.startsWith("Ich nehme diesen Zug") -> "I am taking this train."
            sentence.startsWith("Mit dieser Tasche") -> "I am going to work with this bag."
            sentence.startsWith("Welchen Film") -> "Which film would you like to watch?"
            sentence.startsWith("Welche Schuhe") -> "Which shoes fit you?"
            sentence.startsWith("Welches Restaurant") -> "Which restaurant is open?"
            sentence.startsWith("Mein Bruder") -> "My brother is older than I am."
            sentence.startsWith("Heute ist es genauso") -> "Today it is just as warm as yesterday."
            sentence.startsWith("Das ist die interessanteste") -> "This is the most interesting exhibition."
            sentence.startsWith("Früher wohnte") -> "I used to live in Berlin."
            sentence.startsWith("Wir mussten") -> "We had to wait for a long time."
            sentence.startsWith("Sie konnte") -> "She could play the piano very well."
            sentence.startsWith("Du solltest") -> "You should drink more water."
            sentence.startsWith("Ihr solltet") -> "You should be on time."
            sentence.startsWith("Sie sollten") -> "You should make an appointment."
            sentence.startsWith("Die Lampe") -> "The lamp is next to the sofa."
            sentence.startsWith("Ich stelle") -> "I put the lamp next to the sofa."
            sentence.startsWith("Die Kinder") -> "The children are playing in the garden."
            sentence.startsWith("Ist das euer") -> "Is this your car?"
            sentence.startsWith("Ich besuche eure") -> "I am visiting your parents."
            sentence.startsWith("Wir fahren mit eurem") -> "We are travelling in your car."
            sentence.startsWith("Ich habe einen Löffel") -> "I have a spoon. I take one."
            sentence.startsWith("Hier ist ein Glas") -> "Here is a glass. Here is one."
            sentence.startsWith("Hast du Äpfel") -> "Do you have apples? Yes, I have some."
            sentence.startsWith("Ich hätte gern") -> "I would like a coffee."
            sentence.startsWith("Könnten Sie") -> "Could you please help me?"
            sentence.startsWith("Wenn ich reich") -> "If I were rich, I would travel a lot."
            sentence.startsWith("Ich freue mich") -> "I am looking forward to the holidays."
            sentence.startsWith("Er ärgert sich") -> "He gets annoyed about the traffic."
            sentence.startsWith("Wir müssen uns") -> "We have to register today."
            sentence.startsWith("Der Kurs") -> "The course lasts from May to July."
            sentence.startsWith("Während des Urlaubs") -> "I read a lot during the holiday."
            sentence.startsWith("Wir bleiben für") -> "We are staying for two nights."
            sentence.startsWith("Worauf wartest") -> "What are you waiting for? — For the bus."
            sentence.startsWith("Ich interessiere mich") -> "I am interested in it."
            sentence.startsWith("Sie träumt") -> "She dreams of a trip."
            sentence.startsWith("Die Wohnung") -> "The apartment is very bright."
            sentence.startsWith("Der Fahrer") -> "The driver is waiting in front of the house."
            sentence.startsWith("Das Essen") -> "The food tastes excellent."
            sentence.startsWith("Ich fahre mit") -> "I am travelling with my brother."
            sentence.startsWith("Ohne meinen") -> "I cannot get in without my key."
            sentence.startsWith("Sie lernt mit") -> "She studies with her friend."
            sentence.startsWith("Es regnet") -> "It is raining, so we are staying home."
            sentence.startsWith("Wenn ich Zeit") -> "If I have time, I will call you."
            sentence.startsWith("Ich glaube") -> "I think that he is coming today."
            sentence.startsWith("Zuerst frühstücke") -> "First I have breakfast, then I go to school."
            sentence.startsWith("Dann rufe") -> "Then I call my mother."
            sentence.startsWith("Wir essen") -> "We eat and then watch a film."
            sentence.startsWith("Ich kaufe einen") -> "I am buying a black coat."
            sentence.startsWith("Sie trägt") -> "She is wearing a blue jacket."
            sentence.startsWith("Wir wohnen") -> "We live in a small house."
            sentence.startsWith("Ich schenke") -> "I am giving my father a book."
            sentence.startsWith("Sie zeigt") -> "She is showing her friend the city."
            sentence.startsWith("Kannst du mir den") -> "Can you explain the way to me?"
            sentence.startsWith("Der Tisch") -> "The table is made of wood."
            sentence.startsWith("Wir sprechen") -> "We are talking about the new film."
            sentence.startsWith("Das ist das Auto") -> "That is my neighbour's car."
            sentence.startsWith("Ich lasse") -> "I am having my bicycle repaired."
            sentence.startsWith("Wir lassen") -> "We are having the kitchen renovated."
            sentence.startsWith("Sie lässt") -> "She is having her hair cut."
            sentence.startsWith("Weißt du, wann") -> "Do you know when the train leaves?"
            sentence.startsWith("Können Sie mir sagen") -> "Can you tell me where the bank is?"
            sentence.startsWith("Ich weiß nicht") -> "I do not know whether she is working today."
            sentence.startsWith("Wem schreibst") -> "Who are you writing an email to?"
            sentence.startsWith("Wen besuchst") -> "Who are you visiting at the weekend?"
            sentence.startsWith("Wem gehört") -> "Who does this jacket belong to?"
            sentence.startsWith("Die Straße") -> "The street is being cleaned."
            sentence.startsWith("Die Pakete") -> "The parcels are being delivered tomorrow."
            sentence.startsWith("Das Formular") -> "The form is being completed online."
            sentence.startsWith("Ich komme gerade vom") -> "I have just come from the doctor's."
            sentence.startsWith("Wir gehen bis zum Bahnhof") -> "We are walking as far as the station."
            sentence.startsWith("Sie kommt aus") -> "She is coming from school."
            sentence.startsWith("Ich spreche Deutsch") -> "I speak German and am also learning Italian."
            sentence.startsWith("Er ist Deutscher") -> "He is German, but his wife is Italian."
            sentence.startsWith("Du siehst heute sehr") -> "You look very tired today."
            sentence.startsWith("Gestern kam") -> "My brother came home late yesterday."
            sentence.startsWith("Sie dachte lange") -> "She thought about the question for a long time."
            sentence.startsWith("Wir sprachen") -> "We spoke to each other after class."
            sentence.startsWith("Ich sagte ihm") -> "I told him the truth."
            sentence.startsWith("Wir arbeiteten gestern") -> "We worked until six yesterday."
            sentence.startsWith("Sie wartete eine") -> "She waited for the bus for an hour."
            sentence.startsWith("Mein Nachbar") -> "My neighbour is friendly, but his brother is unfriendly."
            sentence.startsWith("Die Aufgabe") -> "The task is easy, not difficult."
            sentence.startsWith("Nach dem Urlaub") -> "I feel happy after the holiday."
            sentence.startsWith("Ich komme gerade aus") -> "I have just come from school."
            sentence.startsWith("Sie kommt vom Training") -> "She is coming back from training."
            sentence.startsWith("Wir gehen bis zur") -> "We are walking as far as the intersection."
            sentence.startsWith("Ich brauche eine Tüte") -> "I need a bag."
            sentence.startsWith("Hast du ein Messer") -> "Do you have a knife?"
            sentence.startsWith("Sind noch Gläser") -> "Are there any glasses left?"
            sentence.startsWith("Ich suche einen Stuhl") -> "I am looking for a chair."
            sentence.startsWith("Hast du eine Zeitung") -> "Do you have a newspaper?"
            sentence.startsWith("Hätten Sie einen Tisch") -> "Would you have a table for two?"
            sentence.startsWith("Könnten wir die Speisekarte") -> "Could we have the menu?"
            sentence.startsWith("Ich hätte gern ein Mineralwasser") -> "I would like a mineral water."
            sentence.startsWith("Könnte ich bitte die Rechnung") -> "Could I have the bill, please?"
            sentence.startsWith("Wir hätten gern zwei Suppen") -> "We would like two soups."
            sentence.startsWith("Die Flasche steht") -> "The bottle is on the table."
            sentence.startsWith("Er stellt die Flasche") -> "He puts the bottle on the table."
            sentence.startsWith("Das Bild hängt") -> "The picture is hanging above the bed."
            sentence.startsWith("Ohne dich gehe") -> "I am not going without you."
            sentence.startsWith("Mit meiner Schwester") -> "I am travelling to Berlin with my sister."
            sentence.startsWith("Wir können ohne Auto") -> "We can travel without a car."
            sentence.startsWith("Als Kind durfte") -> "As a child, I was allowed to play outside for a long time."
            sentence.startsWith("Wir wollten am Wochenende") -> "We wanted to go to the cinema at the weekend."
            sentence.startsWith("Sie sollte mehr lernen") -> "She was supposed to study more."
            sentence.startsWith("Ich bin müde") -> "I am tired, so I am going to bed early."
            sentence.startsWith("Wenn es regnet") -> "If it rains, we will stay at home."
            sentence.startsWith("Ich weiß, dass du") -> "I know that you have time today."
            else -> "I am learning a new grammar structure today."
        }
    }
    return pairs.zip(en).map { (de, translation) -> "$de — $translation" } to pairs.zip(fa).map { (de, tr) -> "$de — $tr" }
}
private fun structureTable(te: String): GrammarTable {
    val k = te.lowercase()
    fun table(title: String, fa: String, rows: List<List<String>>) = GrammarTable(title, fa, listOf("Part","Rule / position","Example"), rows)
    return when {
        "weil" in k || "indirect" in k || "ob" in k -> table("Sentence structure","ساختار جمله",listOf(listOf("Connector","weil / ob / W-word at start","..., weil ich Zeit habe."),listOf("Subject","after connector","..., ob du Zeit hast."),listOf("Finite verb","at clause end","..., wann der Zug kommt.")))
        "dann" in k || "deshalb" in k -> table("Main-clause structure","ساختار جملهٔ اصلی",listOf(listOf("Position 1","time / connector","Dann / Deshalb"),listOf("Position 2","conjugated verb","gehe / bleibe"),listOf("After verb","subject if not already first","ich / wir")))
        "modal" in k || "sollte" in k || "könnte" in k || "konjunktiv" in k -> table("Modal sentence frame","قالب جمله با فعل مُدال",listOf(listOf("Position 1","subject","Ich"),listOf("Position 2","conjugated modal","könnte"),listOf("Middle","object / adverb","dir heute"),listOf("End","infinitive","helfen.")))
        "perfekt" in k -> table("Perfekt sentence frame","قالب جملهٔ Perfekt",listOf(listOf("Position 1","subject","Wir"),listOf("Position 2","haben / sein","sind"),listOf("Middle","other information","gestern nach Berlin"),listOf("End","Partizip II","gefahren.")))
        "präteritum" in k -> table("Präteritum sentence frame","قالب جملهٔ Präteritum",listOf(listOf("Position 1","subject / time","Gestern"),listOf("Position 2","past-tense verb","arbeitete"),listOf("Rest","object / place","ich im Büro.")))
        "position and placement" in k -> table("Position and placement frame","قالب فعل‌های وضعیت و قراردادن",listOf(listOf("Location","position verb + Dative","Das Buch liegt auf dem Tisch."),listOf("Destination","placement verb + Accusative","Ich lege das Buch auf den Tisch."),listOf("State","stehen / liegen / sitzen","Die Lampe steht neben dem Sofa."),listOf("Action","stellen / legen / setzen","Ich stelle die Lampe neben das Sofa.")))
        "genitive possession" in k -> table("Genitive phrase frame","قالب گروه اسمی گنیتیو",listOf(listOf("Owner","noun in Genitive","mein Nachbar"),listOf("Article","des / der","des Nachbarn"),listOf("Possessed noun","the thing owned","das Auto"),listOf("Full phrase","possessed noun + owner","das Auto meines Nachbarn")))
        "time:" in k || "time expressions" in k -> table("Time expression frame","قالب عبارت زمانی",listOf(listOf("Start","von + Dative","von Montag"),listOf("End","bis + time / place","bis Freitag"),listOf("Duration","für + Accusative","für zwei Wochen"),listOf("Continuing period","seit + Dative","seit einem Jahr")))
        "word formation" in k -> table("Word formation frame","قالب واژه‌سازی",listOf(listOf("Verb","base form","wohnen"),listOf("Suffix","add a noun-forming ending","-ung"),listOf("Noun","capitalize the noun","die Wohnung"),listOf("Gender","learn article with noun","feminine")))
        "aussehen" in k || "nationalities" in k -> table("aussehen sentence frame","قالب جمله با aussehen",listOf(listOf("Subject","person","Du"),listOf("Conjugated verb","sehen changes: siehst","siehst"),listOf("Adjective","describes appearance","müde"),listOf("Separable prefix","at the end","aus.")))
        "reflexive" in k -> table("Reflexive sentence frame","قالب جملهٔ انعکاسی",listOf(listOf("Subject","person","Ich"),listOf("Finite verb","conjugated verb","interessiere"),listOf("Reflexive pronoun","match the subject","mich"),listOf("Prepositional phrase","fixed prep + case","für Musik.")))
        "preposition" in k || "wo(r)" in k || "aus, von" in k || "für +" in k || "seit" in k -> table("Preposition phrase frame","قالب گروه حرف اضافه",listOf(listOf("Preposition","select the required preposition","mit / auf / von"),listOf("Article / pronoun","use the required case","dem / den / mir"),listOf("Noun / complement","complete the phrase","dem Bus.")))
        "adjective" in k -> table("Adjective phrase frame","قالب گروه صفتی",listOf(listOf("Article","shows gender / case","ein / der / mit einem"),listOf("Adjective stem","add the correct ending","klein-"),listOf("Noun","matches gender and number","en Hund / es Haus.")))
        "dative and accusative" in k -> table("Two-object sentence frame","قالب جملهٔ دو مفعولی",listOf(listOf("Subject","doer","Ich"),listOf("Verb","transfer / give","schenke"),listOf("Dative","recipient: to whom?","meiner Freundin"),listOf("Accusative","thing: what?","einen Laptop.")))
        "passive" in k -> table("Present passive frame","قالب مجهول زمان حال",listOf(listOf("New subject","old accusative object","Der Text"),listOf("Finite werden","agree with new subject","wird"),listOf("Partizip II","at the end","gespeichert.")))
        "lassen" in k -> table("lassen construction","ساختار lassen",listOf(listOf("Subject","person arranging the action","Ich"),listOf("lassen","conjugated","lasse"),listOf("Object","thing receiving the action","mein Fahrrad"),listOf("Infinitive","at the end","reparieren.")))
        "euer" in k || "possessive" in k -> table("Possessive phrase frame","قالب گروه ملکی",listOf(listOf("Possessive stem","owner","euer- / dein- / Ihr-"),listOf("Ending","match the following noun","-e / -en / -em"),listOf("Noun","gender and case","eurem Vater.")))
        "dieser" in k || "welcher" in k || "indefinite pronouns" in k -> table("Determiner / pronoun frame","قالب آرتیکل و ضمیر",listOf(listOf("Stem","dies- / welch- / ein-","dies-"),listOf("Ending","gender + case + number","-en / -em / -e"),listOf("Noun or replacement","complete the phrase","diesen Mantel.")))
        else -> table("Sentence structure","ساختار جمله",listOf(listOf("Position 1","subject / time","Heute"),listOf("Position 2","conjugated verb","lerne"),listOf("Middle","object / place","ich Deutsch"),listOf("End","infinitive / separable prefix","—")))
    }
}
private fun commonMistakesTable(te: String): GrammarTable {
    val k = te.lowercase()
    val rows = when {
        "weil" in k || "indirect" in k || "ob" in k -> listOf(listOf("Verb in position 2","Wrong in subordinate clause","put finite verb at the end"),listOf("No comma","between clauses","add the comma"),listOf("ob with W-word","do not combine them","choose ob OR a W-word"))
        "two-way" in k || "position and placement" in k -> listOf(listOf("Wo?","asks for a location","Dative"),listOf("Wohin?","asks for a destination","Accusative"),listOf("liegen / legen","state vs placement","do not interchange"))
        "adjective" in k -> listOf(listOf("Wrong ending","check article + case","match gender / number / case"),listOf("Dative plural","adjective ending","usually -en"),listOf("Masculine accusative","after ein","-en"))
        "perfekt" in k -> listOf(listOf("Wrong auxiliary","check verb meaning","movement / change often sein"),listOf("ge- with -ieren","do not add ge-","telefoniert"),listOf("Partizip II position","clause end","habe gelernt"))
        "passive" in k -> listOf(listOf("Wrong werden form","match the new subject","Der Text wird"),listOf("Old object case","becomes nominative","den Text → der Text"),listOf("Partizip II","put it at the end","wird gespeichert"))
        "reflexive" in k -> listOf(listOf("Wrong pronoun","match the subject","ich → mich / mir"),listOf("Wrong preposition","learn verb + prep","sich freuen auf"),listOf("Person vs thing","different question forms","auf wen / worauf"))
        else -> listOf(listOf("Wrong case","check the verb / preposition","Wem? / Wen? / Wo?"),listOf("Wrong verb position","identify clause type","main clause / subordinate clause"),listOf("Wrong ending","check gender and number","article + adjective + noun"))
    }
    return GrammarTable("Common mistakes","اشتباه‌های رایج",listOf("Mistake","Why it is wrong","Correct check"),rows)
}
private fun sec(te:String,tf:String,en:String,fa:String,ee:List<String>,ff:List<String>,h:List<String> = emptyList(),r:List<List<String>> = emptyList()): GrammarSection {
    val (moreEn, moreFa) = sectionExamples(te)
    val focused = sectionTables(te,tf)
    val reinforcement = listOf(structureTable(te), commonMistakesTable(te))
    return GrammarSection(te,tf,en,fa,ee + moreEn,ff + moreFa,h,r,focused + reinforcement)
}
private fun q(en:String,fa:String,opts:List<String>,fopts:List<String>,a:Int,why:String,fwhy:String)=Question(en,fa,opts,fopts,a,why,fwhy)


private fun quizOptionFa(value:String):String = when(value) {
    "Dative" -> "داتیو"
    "Accusative" -> "آکوزاتیو"
    "Genitive" -> "گنیتیو"
    "Nominative" -> "نومیناتیو"
    "Nominative subject" -> "فاعل نومیناتیو"
    "Dative recipient" -> "گیرندهٔ داتیو"
    "Accusative object" -> "مفعول آکوزاتیو"
    "Accusative thing given" -> "چیز داده‌شده در آکوزاتیو"
    "Reason" -> "دلیل"
    "Consequence" -> "نتیجه"
    "Condition" -> "شرط"
    "Contrast" -> "تضاد"
    "Position 1" -> "جایگاه اول"
    "Position 2" -> "جایگاه دوم"
    "At the end" -> "در انتهای جمله"
    "Immediately after weil" -> "بلافاصله پس از weil"
    "After the subject always" -> "همیشه پس از فاعل"
    "After the comma only" -> "فقط پس از ویرگول"
    "Before lassen" -> "پیش از lassen"
    "After the object but before the subject" -> "پس از مفعول و پیش از فاعل"
    "To be interested in" -> "علاقه‌مند بودن به"
    "To complain about" -> "شکایت کردن از"
    "To wait for" -> "منتظر بودن"
    "To dream of" -> "خوابِ چیزی را دیدن"
    "A subordinate content clause" -> "جملهٔ وابستهٔ محتوایی"
    "A question" -> "یک پرسش"
    "A command" -> "یک دستور"
    "A comparison" -> "یک مقایسه"
    "It marks possession/association." -> "مالکیت یا ارتباط را نشان می‌دهد."
    "It always marks movement." -> "همیشه حرکت را نشان می‌دهد."
    "It is only used with people." -> "فقط برای اشخاص به‌کار می‌رود."
    "It replaces accusative." -> "جایگزین آکوزاتیو می‌شود."
    "It always becomes dative." -> "همیشه به داتیو تبدیل می‌شود."
    "It is often omitted or can be expressed with von." -> "اغلب حذف می‌شود یا می‌توان آن را با von بیان کرد."
    "It becomes accusative." -> "به آکوزاتیو تبدیل می‌شود."
    "It becomes the participle." -> "به Partizip تبدیل می‌شود."
    "It disappears always" -> "همیشه حذف می‌شود"
    "It becomes nominative subject" -> "به فاعل نومیناتیو تبدیل می‌شود"
    "It becomes dative" -> "به داتیو تبدیل می‌شود"
    "It stays accusative" -> "در آکوزاتیو باقی می‌ماند"
    "It becomes nominative." -> "به نومیناتیو تبدیل می‌شود."
    "It is often omitted." -> "اغلب حذف می‌شود."
    "It becomes the subject." -> "به فاعل تبدیل می‌شود."
    "It is always required." -> "همیشه ضروری است."
    "The infinitive goes to the end." -> "مصدر به انتهای جمله می‌رود."
    "The verb goes to position 1." -> "فعل به جایگاه اول می‌رود."
    "The verb stays in position 2." -> "فعل در جایگاه دوم می‌ماند."
    "The verb is omitted." -> "فعل حذف می‌شود."
    else -> value
}
private fun qa(en:String,fa:String,opts:List<String>,a:Int,why:String,fwhy:String)=q(en,fa,opts,opts.map(::quizOptionFa),a,why,fwhy)

private fun extraQuestionsForLesson(number: Int): List<Question> = when (number) {
    1 -> listOf(
        qa("Complete: Ich danke ___.", "کامل کن: Ich danke ___.", listOf("du", "dir", "dich", "dein"), 1, "Danken governs the dative: dir.", "فعل danken داتیو می‌گیرد: dir."),
        qa("Choose the correct Perfekt: Sie ___ gestern lange ___.", "ساختار درست Perfekt را انتخاب کن: Sie ___ gestern lange ___.", listOf("hat / gearbeitet", "ist / gearbeitet", "hat / arbeiten", "ist / arbeiten"), 0, "Arbeiten forms Perfekt with haben + gearbeitet.", "فعل arbeiten با haben و Partizip II یعنی gearbeitet می‌آید."),
        qa("Where does the prefix go? Ich ___ um sechs Uhr ___.", "پیشوند کجا می‌رود؟ Ich ___ um sechs Uhr ___.", listOf("aufstehe / —", "stehe / auf", "auf / stehe", "stehen / auf"), 1, "In a main clause the separable prefix goes to the end.", "در جملهٔ اصلی، پیشوند فعل جداشدنی به انتهای جمله می‌رود."),
        qa("Choose the correct weil-clause.", "جملهٔ وابستهٔ درست با weil را انتخاب کن.", listOf("weil ich bin müde", "weil bin ich müde", "weil ich müde bin", "weil müde ich bin"), 2, "The conjugated verb goes to the end of a weil-clause.", "فعل صرف‌شده در جملهٔ وابسته با weil به انتهای جمله می‌رود."),
        qa("Which verb takes dative?", "کدام فعل داتیو می‌گیرد؟", listOf("besuchen", "sehen", "helfen", "kaufen"), 2, "Helfen governs the dative.", "فعل helfen داتیو می‌گیرد.")
    )
    2 -> listOf(
        qa("Choose the correct form: ___ Buch ist neu.", "شکل درست را انتخاب کن: ___ Buch ist neu.", listOf("Dieser", "Diese", "Dieses", "Diesen"), 2, "Buch is neuter nominative: dieses Buch.", "Buch خنثی و در نومیناتیو است: dieses Buch."),
        qa("Choose the correct question for choosing one film.", "برای انتخاب یک فیلم، پرسش درست را انتخاب کن.", listOf("Was für Film?", "Welchen Film?", "Welche Film?", "Welcher Film sehen?"), 1, "Welchen agrees with masculine accusative Film.", "welchen با Film مذکر در آکوزاتیو هماهنگ می‌شود."),
        qa("Complete: Mein Auto ist ___ als dein Auto.", "کامل کن: Mein Auto ist ___ als dein Auto.", listOf("schnell", "schneller", "am schnellsten", "schnelle"), 1, "A comparison with als uses the comparative form schneller.", "در مقایسه با als از شکل تفضیلی schneller استفاده می‌شود."),
        qa("Choose the correct sentence.", "جملهٔ درست را انتخاب کن.", listOf("Ich sehe müde aus.", "Ich aussehe müde.", "Ich sehe aus müde.", "Ich aussehen müde."), 0, "Aussehen is separable: the prefix appears at the end.", "فعل aussehen جداشدنی است و پیشوند آن در انتهای جمله می‌آید."),
        qa("Which word names a nationality adjective?", "کدام واژه صفت ملیت است؟", listOf("Deutschland", "deutsch", "der Deutsche", "Deutsche"), 1, "Deutsch is the lowercase adjective for German.", "deutsch صفت ملیت است و با حرف کوچک نوشته می‌شود.")
    )
    5 -> listOf(
        qa("Replace das Messer: Ich brauche ___.", "اسم das Messer را جایگزین کن: Ich brauche ___.", listOf("einer", "eine", "eins", "welcher"), 2, "A neuter noun is replaced by eins.", "اسم خنثی با eins جایگزین می‌شود."),
        qa("Replace die Tassen: Ich nehme ___.", "اسم die Tassen را جایگزین کن: Ich nehme ___.", listOf("welche", "einer", "eins", "einen"), 0, "Plural nouns are replaced by welche.", "اسم جمع با welche جایگزین می‌شود."),
        qa("Choose the polite request.", "درخواست مؤدبانه را انتخاب کن.", listOf("Du kannst mir helfen.", "Könnten Sie mir helfen?", "Du musst helfen.", "Sie helfen mir."), 1, "Könnten Sie …? is a polite Konjunktiv II request.", "Könnten Sie …? درخواست مؤدبانه با Konjunktiv II است."),
        qa("Complete: Ich ___ gern einen Tee.", "کامل کن: Ich ___ gern einen Tee.", listOf("habe", "hatte", "hätte", "hast"), 2, "Ich hätte gern … expresses a polite wish.", "Ich hätte gern … برای بیان خواستهٔ مؤدبانه است."),
        qa("Choose the correct form: Wenn ich Zeit ___, käme ich mit.", "شکل درست را انتخاب کن: Wenn ich Zeit ___, käme ich mit.", listOf("habe", "hatte", "hätte", "haben"), 2, "Hätte is the Konjunktiv II form used for a hypothetical condition.", "hätte شکل Konjunktiv II برای بیان شرط فرضی است.")
    )
    8 -> listOf(
        qa("Complete: Der Kurs dauert ___ Montag ___ Freitag.", "کامل کن: Der Kurs dauert ___ Montag ___ Freitag.", listOf("von / bis", "aus / zu", "seit / für", "in / nach"), 0, "Von … bis expresses the start and end of a time range.", "von … bis آغاز و پایان یک بازهٔ زمانی را نشان می‌دهد."),
        qa("Choose the superlative of gut.", "حالت عالی صفت gut را انتخاب کن.", listOf("guter", "gutest", "am besten", "mehr gut"), 2, "Gut has the irregular superlative am besten.", "حالت عالی بی‌قاعدهٔ gut برابر am besten است."),
        qa("Complete: Wenn ich reich ___, würde ich reisen.", "کامل کن: Wenn ich reich ___, würde ich reisen.", listOf("bin", "war", "wäre", "sein"), 2, "Wäre is Konjunktiv II of sein.", "wäre شکل Konjunktiv II فعل sein است."),
        qa("Choose the correct adjective ending: ein ___ Mann.", "پسوند درست صفت را انتخاب کن: ein ___ Mann.", listOf("netter", "netten", "nettem", "nettes"), 0, "Masculine nominative after ein takes -er on the adjective.", "در نومیناتیو مذکر پس از ein، صفت پسوند -er می‌گیرد."),
        qa("Which phrase means 'during the holiday'?", "کدام عبارت یعنی «در طول تعطیلات»؟", listOf("während den Urlaub", "während des Urlaubs", "während der Urlaub", "während dem Urlaub"), 1, "Während takes genitive in this expression: des Urlaubs.", "در این کاربرد، während گنیتیو می‌گیرد: des Urlaubs.")
    )
    else -> emptyList()
}

private fun withCumulativeReview(source: List<Lesson>): List<Lesson> = source.mapIndexed { index, original ->
    val lesson = original.copy(questions = original.questions + extraQuestionsForLesson(original.number))
    if (index == 0) lesson else {
        val prior = source.take(index).flatMap { it.questions + extraQuestionsForLesson(it.number) }
        val picks = (0 until 8).map { slot -> prior[(slot * prior.size / 8).coerceAtMost(prior.lastIndex)].copy(isReview = true) }
        lesson.copy(questions = lesson.questions + picks)
    }
}

internal val courseLessons = withCumulativeReview(listOf(
Lesson(1,"Starten wir!","شروع کنیم!",listOf(
sec("Dative pronouns and dative verbs","ضمیرهای داتیو و فعل‌های داتیوساز",
"""German uses the dative case for the person who receives, experiences, or is affected by something in many common constructions. The question is WEM? (to whom?/for whom?). Several frequent verbs govern the dative even when English uses a direct object: helfen (help), danken (thank), gefallen (please/appeal to), gehören (belong to), and passen (fit/suit). Learn the verb together with its case; do not translate word for word from English.
Personal pronouns change in the dative: ich → mir, du → dir, er → ihm, sie → ihr, es → ihm, wir → uns, ihr → euch, sie/Sie → ihnen/Ihnen. A noun phrase also changes its article: der Mann → dem Mann; die Frau → der Frau; das Kind → dem Kind; die Kinder → den Kindern (often adding -n to the plural noun).
With gefallen, the thing liked is the grammatical subject and the person who likes it is dative: Das Buch gefällt mir literally means “The book is pleasing to me.” The verb agrees with the thing, not with mir.""",
"""در آلمانی حالت داتیو معمولاً شخصی را نشان می‌دهد که چیزی را دریافت می‌کند یا از چیزی تأثیر می‌پذیرد. پرسش آن WEM? یعنی «به چه کسی؟ / برای چه کسی؟» است. چند فعل پرکاربرد حتی اگر در فارسی یا انگلیسی مفعول مستقیم به نظر برسند، در آلمانی داتیو می‌گیرند: helfen (کمک کردن)، danken (تشکر کردن)، gefallen (مورد پسند بودن)، gehören (متعلق بودن) و passen (اندازه یا مناسب بودن). فعل را همراه با حالت دستوری‌اش حفظ کن.
ضمیرها در داتیو تغییر می‌کنند: ich → mir، du → dir، er → ihm، sie → ihr، es → ihm، wir → uns، ihr → euch، sie/Sie → ihnen/Ihnen. اسم‌ها نیز آرتیکل داتیو می‌گیرند: der Mann → dem Mann، die Frau → der Frau، das Kind → dem Kind، die Kinder → den Kindern. در جمع داتیو معمولاً به اسم نیز n اضافه می‌شود، مگر اینکه از قبل به n یا s ختم شده باشد.
در فعل gefallen، چیزی که پسندیده می‌شود فاعل دستوری است و شخصِ پسندکننده داتیو می‌آید: Das Buch gefällt mir. یعنی «کتاب مورد پسند من است». فعل با کتاب هماهنگ می‌شود، نه با mir.""",
listOf("Ich helfe meinem Bruder. — I help my brother.","Wir danken der Lehrerin. — We thank the teacher.","Das Lied gefällt mir. — I like the song.","Der Schlüssel gehört ihm. — The key belongs to him.","Die Schuhe passen dir. — The shoes fit you."),
listOf("Ich helfe meinem Bruder. — من به برادرم کمک می‌کنم.","Wir danken der Lehrerin. — از معلم تشکر می‌کنیم.","Das Lied gefällt mir. — من از این آهنگ خوشم می‌آید.","Der Schlüssel gehört ihm. — کلید متعلق به اوست.","Die Schuhe passen dir. — کفش‌ها اندازهٔ تو هستند."),
listOf("Person","Dativ"),listOf(listOf("ich","mir"),listOf("du","dir"),listOf("er / es","ihm"),listOf("sie","ihr"),listOf("wir","uns"),listOf("ihr","euch"),listOf("sie / Sie","ihnen / Ihnen"))),
sec("Perfekt: haben or sein?","زمان Perfekt: haben یا sein؟",
"""Perfekt is the most common conversational past tense. Build it with a conjugated auxiliary (haben or sein) in position 2 and the Partizip II at the end: Ich habe gelernt. / Wir sind gefahren. Most verbs take haben. Sein is used especially with a change of location or state, and with sein, bleiben and werden. The choice depends on the verb's meaning and use, not simply on whether the verb involves movement.
Regular verbs usually form Partizip II with ge- + stem + -t: machen → gemacht, lernen → gelernt. Verbs ending in -ieren do not take ge-: telefonieren → telefoniert. Many inseparable-prefix verbs (be-, emp-, ent-, er-, ge-, miss-, ver-, zer-) also omit ge-: besuchen → besucht. Strong verbs often change their stem vowel and end in -en: schreiben → geschrieben, fahren → gefahren. Separable verbs place ge- between prefix and stem: einkaufen → eingekauft.""",
"""Perfekt رایج‌ترین زمان گذشته در مکالمهٔ آلمانی است. این زمان با فعل کمکی صرف‌شدهٔ haben یا sein در جایگاه دوم و Partizip II در انتهای جمله ساخته می‌شود: Ich habe gelernt. / Wir sind gefahren. بیشتر فعل‌ها haben می‌گیرند. sein به‌ویژه برای تغییر مکان یا تغییر حالت و همچنین با فعل‌های sein، bleiben و werden به‌کار می‌رود. انتخاب فعل کمکی به معنی و کاربرد فعل بستگی دارد، نه صرفاً حرکت فیزیکی.
فعل‌های باقاعده معمولاً با ge- + بن فعل + -t ساخته می‌شوند: machen → gemacht، lernen → gelernt. فعل‌های ختم‌شونده به -ieren، ge- نمی‌گیرند: telefonieren → telefoniert. بسیاری از فعل‌های دارای پیشوند جدانشدنی مانند be-, emp-, ent-, er-, ge-, miss-, ver-, zer- نیز ge- نمی‌گیرند: besuchen → besucht. فعل‌های قوی اغلب تغییر واکه دارند و به -en ختم می‌شوند: schreiben → geschrieben، fahren → gefahren. در فعل‌های جداشدنی، ge بین پیشوند و بن قرار می‌گیرد: einkaufen → eingekauft.""",
listOf("Ich habe gestern Deutsch gelernt. — I studied German yesterday.","Wir sind nach Berlin gefahren. — We travelled to Berlin.","Sie hat ihre Freundin angerufen. — She called her friend.","Er ist früh aufgestanden. — He got up early."),
listOf("Ich habe gestern Deutsch gelernt. — دیروز آلمانی خواندم.","Wir sind nach Berlin gefahren. — به برلین سفر کردیم.","Sie hat ihre Freundin angerufen. — او به دوستش زنگ زد.","Er ist früh aufgestanden. — او زود بیدار شد."),
listOf("Infinitive","Partizip II","Auxiliary"),listOf(listOf("machen","gemacht","haben"),listOf("lernen","gelernt","haben"),listOf("fahren","gefahren","sein"),listOf("aufstehen","aufgestanden","sein"),listOf("telefonieren","telefoniert","haben"))),
sec("Separable verbs and seit + dative","فعل‌های جداشدنی و seit همراه داتیو",
"""A separable-prefix verb has a prefix that moves to the end of a main clause in the present tense: aufstehen → Ich stehe um sieben Uhr auf. The conjugated verb stem stays in position 2; the prefix goes to the clause end. In an infinitive with a modal verb, the verb stays together at the end: Ich muss früh aufstehen. In Perfekt, ge- is inserted between prefix and stem: aufgestanden.
Seit describes a period that began in the past and continues now. It is used with the present tense in German, unlike the usual English present perfect: Ich lerne seit zwei Jahren Deutsch. Seit takes dative: seit einem Jahr, seit einer Woche, seit drei Tagen. Ask how long something has been true, not when it started.""",
"""فعل جداشدنی پیشوندی دارد که در جملهٔ اصلی زمان حال به انتهای جمله می‌رود: aufstehen → Ich stehe um sieben Uhr auf. بخش صرف‌شدهٔ فعل در جایگاه دوم می‌ماند و پیشوند به انتهای جمله منتقل می‌شود. همراه فعل مُدال، مصدر کامل در انتها می‌آید: Ich muss früh aufstehen. در Perfekt، بخش ge بین پیشوند و بن قرار می‌گیرد: aufgestanden.
seit بازه‌ای را نشان می‌دهد که در گذشته شروع شده و هنوز ادامه دارد. در آلمانی معمولاً با زمان حال می‌آید: Ich lerne seit zwei Jahren Deutsch. حرف اضافهٔ seit داتیو می‌گیرد: seit einem Jahr، seit einer Woche، seit drei Tagen. برای مدت‌زمانی که یک وضعیت ادامه داشته از آن استفاده کن.""",
listOf("Ich rufe dich später an. — I will call you later.","Wann stehst du auf? — When do you get up?","Ich wohne seit einem Jahr hier. — I have lived here for a year.","Wir kennen uns seit drei Monaten. — We have known each other for three months."),
listOf("Ich rufe dich später an. — بعداً به تو زنگ می‌زنم.","Wann stehst du auf? — چه زمانی بیدار می‌شوی؟","Ich wohne seit einem Jahr hier. — یک سال است اینجا زندگی می‌کنم.","Wir kennen uns seit drei Monaten. — سه ماه است همدیگر را می‌شناسیم.")),
sec("weil-clauses and verb-final word order","جمله‌های وابسته با weil و فعل در انتها",
"""Weil means because and introduces a subordinate clause. The conjugated verb moves to the end of that clause: Ich bleibe zu Hause, weil ich krank bin. If the weil-clause comes first, the following main clause begins with its conjugated verb because the entire subordinate clause occupies position 1: Weil ich krank bin, bleibe ich zu Hause. Do not keep the verb in position 2 inside the weil-clause.
A comma separates the clauses. With a modal verb, the conjugated modal goes to the end after the infinitive: ..., weil ich heute arbeiten muss. With Perfekt, the auxiliary is placed at the end: ..., weil ich viel gelernt habe. Distinguish weil (reason) from denn: denn connects main clauses and keeps ordinary main-clause word order.""",
"""weil به معنی «زیرا/چون» است و جملهٔ وابسته می‌سازد. فعل صرف‌شده به انتهای جملهٔ وابسته می‌رود: Ich bleibe zu Hause, weil ich krank bin. اگر جملهٔ weil در ابتدا بیاید، جملهٔ اصلی بعد از آن با فعل صرف‌شده آغاز می‌شود، چون کل جملهٔ وابسته جایگاه اول را اشغال کرده است: Weil ich krank bin, bleibe ich zu Hause. درون جملهٔ weil فعل را در جایگاه دوم قرار نده.
بین دو بخش ویرگول می‌آید. با فعل مُدال، فعل صرف‌شدهٔ مُدال در انتهای جمله و بعد از مصدر قرار می‌گیرد: ..., weil ich heute arbeiten muss. در Perfekt، فعل کمکی به انتها می‌رود: ..., weil ich viel gelernt habe. weil را با denn اشتباه نگیر؛ denn دو جملهٔ اصلی را وصل می‌کند و ترتیب عادی جملهٔ اصلی را حفظ می‌کند.""",
listOf("Ich lerne Deutsch, weil ich in Deutschland wohne. — I learn German because I live in Germany.","Weil es regnet, bleiben wir zu Hause. — Because it is raining, we are staying home.","Er ist müde, weil er wenig geschlafen hat. — He is tired because he slept little."),
listOf("Ich lerne Deutsch, weil ich in Deutschland wohne. — آلمانی می‌خوانم چون در آلمان زندگی می‌کنم.","Weil es regnet, bleiben wir zu Hause. — چون باران می‌بارد، خانه می‌مانیم.","Er ist müde, weil er wenig geschlafen hat. — خسته است چون کم خوابیده است."))),
listOf(
q("Which dative pronoun replaces ich?","ضمیر داتیوِ ich کدام است؟",listOf("mich","mir","mein","meiner"),listOf("mich","mir","mein","meiner"),1,"The dative form of ich is mir.","شکل داتیوِ ich برابر mir است."),
q("Choose the correct sentence.","جملهٔ درست را انتخاب کن.",listOf("Das Buch gefällt ich.","Das Buch gefällt mir.","Ich gefällt das Buch.","Das Buch gefallen mir."),listOf("Das Buch gefällt ich.","Das Buch gefällt mir.","Ich gefällt das Buch.","Das Buch gefallen mir."),1,"Gefallen takes a dative person; the singular subject Buch requires gefällt.","gefallen برای شخص داتیو می‌گیرد و فاعل مفرد Buch به gefällt نیاز دارد."),
q("Complete: Wir ___ nach Hause gefahren.","کامل کن: Wir ___ nach Hause gefahren.",listOf("haben","sind","ist","seid"),listOf("haben","sind","ist","seid"),1,"Fahren with a change of location uses sein in this example.","fahren با تغییر مکان در این مثال sein می‌گیرد."),
q("Choose the correct seit phrase: for two days.","عبارت درست برای «به مدت دو روز» را انتخاب کن.",listOf("seit zwei Tage","seit zwei Tagen","seit zwei Tag","seit zweien Tagen"),listOf("seit zwei Tage","seit zwei Tagen","seit zwei Tag","seit zweien Tagen"),1,"Seit takes dative; plural Tagen has -n.","seit داتیو می‌گیرد و شکل جمع Tagen دارای n است."),
q("Where does the verb go after weil?","بعد از weil فعل کجا می‌رود؟",listOf("Position 1","Position 2","At the end","Immediately after weil"),listOf("جایگاه اول","جایگاه دوم","انتهای جمله","بلافاصله بعد از weil"),2,"A weil-clause is subordinate, so its conjugated verb goes to the end.","جملهٔ weil وابسته است؛ بنابراین فعل صرف‌شده به انتهای آن می‌رود."),
qa("Choose the correct dative form: Ich helfe ___.","شکل درست داتیو را انتخاب کن: Ich helfe ___.",listOf("mein Bruder","meinem Bruder","meinen Bruder","meiner Bruder"),1,"Helfen takes a dative object: meinem Bruder.","فعل helfen داتیو می‌گیرد: meinem Bruder."),
qa("Complete: Das Kleid gefällt ___.","کامل کن: Das Kleid gefällt ___.",listOf("ich","mich","mir","mein"),2,"The person who likes something is dative after gefallen.","شخصی که چیزی را می‌پسندد پس از gefallen داتیو می‌آید."),
qa("Choose the correct Perfekt: Wir ___ nach Hause gegangen.","Perfekt درست را انتخاب کن: Wir ___ nach Hause gegangen.",listOf("haben","sind","ist","seid"),1,"Gehen takes sein in Perfekt.","gehen در Perfekt با sein می‌آید."),
qa("Which Partizip II is correct for telefonieren?","Partizip II درستِ telefonieren کدام است؟",listOf("getelefoniert","telefoniert","telefonieren","telefonierte"),1,"Verbs ending in -ieren do not take ge-.","فعل‌های ختم‌شونده به -ieren پیشوند ge- نمی‌گیرند."),
qa("Complete: Er steht jeden Tag um sieben Uhr ___.","کامل کن: Er steht jeden Tag um sieben Uhr ___.",listOf("an","auf","aus","ein"),1,"Aufstehen is separable; auf goes to the end.","aufstehen جداشدنی است و auf به انتهای جمله می‌رود."),
qa("Choose the correct seit phrase.","عبارت درست با seit را انتخاب کن.",listOf("seit einem Jahr","seit ein Jahr","seit einen Jahr","seit eines Jahr"),0,"Seit takes dative: einem Jahr.","seit داتیو می‌گیرد: einem Jahr."),
qa("Where does the conjugated verb go after weil?","فعل صرف‌شده پس از weil کجا می‌رود؟",listOf("Position 1","Position 2","At the end","Immediately after weil"),2,"Weil introduces a subordinate clause with verb-final order.","weil جملهٔ وابسته می‌سازد و فعل صرف‌شده به انتها می‌رود."),
qa("Choose the correct clause.","جملهٔ درست را انتخاب کن.",listOf("..., weil ich bin müde.","..., weil ich müde bin.","..., weil bin ich müde.","..., weil müde ich bin."),1,"The conjugated verb bin is last in the weil-clause.","فعل صرف‌شدهٔ bin در انتهای جملهٔ weil قرار می‌گیرد."),
qa("Complete: Ich ___ gestern viel gelernt.","کامل کن: Ich ___ gestern viel gelernt.",listOf("bin","habe","ist","sein"),1,"Lernen forms Perfekt with haben.","lernen در Perfekt با haben می‌آید."),
qa("Which sentence uses a separable verb correctly?","کدام جمله فعل جداشدنی را درست به‌کار برده است؟",listOf("Ich aufstehe früh.","Ich stehe früh auf.","Ich stehe auf früh.","Auf ich stehe früh."),1,"In a main clause the prefix moves to the end.","در جملهٔ اصلی پیشوند فعل جداشدنی به انتهای جمله می‌رود.")
)),
Lesson(2,"Gut aussehen","خوش‌قیافه بودن",listOf(
sec("Demonstrative articles: dieser / diese / dieses","حروف اشارهٔ dieser / diese / dieses",
"""Dieser means this and diese can mean this or these. It behaves like a definite article and changes with gender, number and case. In nominative: dieser Mann, dieses Kind, diese Frau, diese Leute. In accusative the masculine form becomes diesen; neuter, feminine and plural keep dieses/diese. Use dieser to point to a particular person or thing, often with emphasis or contrast.
Do not confuse dieser (this) with dieser hier in casual speech or with welcher (which). The ending is not optional: it carries grammatical information. Learn the forms by case rather than memorizing isolated words.""",
"""dieser به معنی «این» است و diese بسته به جنس و تعداد می‌تواند «این» یا «این‌ها» باشد. مانند آرتیکل معرفه با جنس، تعداد و حالت دستوری تغییر می‌کند. در نومیناتیو: dieser Mann، dieses Kind، diese Frau، diese Leute. در آکوزاتیو شکل مذکر به diesen تبدیل می‌شود؛ شکل خنثی، مؤنث و جمع همان dieses/diese می‌ماند. از dieser برای اشاره به شخص یا چیز مشخص، گاهی با تأکید یا مقایسه، استفاده می‌کنیم.
dieser را با welcher به معنی «کدام» اشتباه نکن. پسوندها اختیاری نیستند و اطلاعات دستوری را منتقل می‌کنند؛ بهتر است شکل‌ها را بر اساس حالت دستوری یاد بگیری.""",
listOf("Dieser Mantel ist teuer. — This coat is expensive.","Ich nehme dieses Buch. — I will take this book.","Diese Schuhe sind bequem. — These shoes are comfortable."),
listOf("Dieser Mantel ist teuer. — این پالتو گران است.","Ich nehme dieses Buch. — این کتاب را برمی‌دارم.","Diese Schuhe sind bequem. — این کفش‌ها راحت هستند."),
listOf("Case","Masculine","Neuter","Feminine","Plural"),listOf(listOf("Nominative","dieser","dieses","diese","diese"),listOf("Accusative","diesen","dieses","diese","diese"))),
sec("welcher: asking which?","welcher: پرسیدن «کدام؟»",
"""Welcher asks which one and agrees with the noun it replaces or accompanies. It follows the same broad pattern as the definite article: welcher Mann, welches Buch, welche Tasche, welche Schuhe. In accusative masculine it becomes welchen: Welchen Mantel kaufst du? In a question, welcher identifies a choice from a known or limited set; was für ein asks what kind of.
When welcher stands alone as a pronoun, its ending still reflects the noun's gender and case: Welcher ist deiner? (Which one is yours? masculine). In answers, repeat the noun or use a matching pronoun to avoid ambiguity.""",
"""welcher برای پرسیدن «کدام؟» است و با اسمی که همراهی می‌کند یا جایگزین آن می‌شود از نظر جنس و حالت هماهنگ می‌شود. الگوی کلی آن شبیه آرتیکل معرفه است: welcher Mann، welches Buch، welche Tasche، welche Schuhe. در آکوزاتیو مذکر به welchen تبدیل می‌شود: Welchen Mantel kaufst du? welcher از میان گزینه‌های مشخص می‌پرسد؛ اما was für ein بیشتر دربارهٔ نوع و ویژگی می‌پرسد.
وقتی welcher به‌تنهایی به‌عنوان ضمیر بیاید نیز پسوند آن جنس و حالت اسم حذف‌شده را نشان می‌دهد: Welcher ist deiner? یعنی «کدام‌یک مال توست؟» (مذکر).""",
listOf("Welche Jacke gefällt dir? — Which jacket do you like?","Welches Handy ist neu? — Which phone is new?","Welchen Film sehen wir? — Which film are we watching?"),
listOf("Welche Jacke gefällt dir? — کدام کت را می‌پسندی؟","Welches Handy ist neu? — کدام تلفن همراه جدید است؟","Welchen Film sehen wir? — کدام فیلم را می‌بینیم؟")),
sec("Comparative and superlative","حالت تفضیلی و عالی صفت‌ها",
"""The comparative compares two people or things and usually adds -er: klein → kleiner, schnell → schneller. Use als after the comparative: Mein Bruder ist älter als ich. Equality uses (genau) so ... wie: Sie ist so groß wie ihre Schwester. The superlative commonly uses am + adjective + -(e)sten when the adjective is predicative: am schönsten, am schnellsten.
Many short adjectives with a, o or u take an umlaut: warm → wärmer → am wärmsten; groß → größer → am größten; jung → jünger → am jüngsten. Common irregular forms must be memorized: gut → besser → am besten; viel → mehr → am meisten; gern → lieber → am liebsten. Adjectives ending in -d, -t, -s, -ß, -sch, -x or -z often insert e in the superlative ending: interessant → am interessantesten.""",
"""برای مقایسهٔ دو شخص یا چیز از حالت تفضیلی استفاده می‌کنیم که معمولاً با افزودن -er ساخته می‌شود: klein → kleiner، schnell → schneller. پس از صفت تفضیلی معمولاً als می‌آید: Mein Bruder ist älter als ich. برای برابری از (genau) so ... wie استفاده می‌کنیم: Sie ist so groß wie ihre Schwester. حالت عالی در کاربرد خبری اغلب با am + صفت + -(e)sten ساخته می‌شود: am schönsten، am schnellsten.
بسیاری از صفت‌های کوتاه دارای a، o یا u اوملاوت می‌گیرند: warm → wärmer → am wärmsten؛ groß → größer → am größten؛ jung → jünger → am jüngsten. شکل‌های بی‌قاعده را باید حفظ کرد: gut → besser → am besten؛ viel → mehr → am meisten؛ gern → lieber → am liebsten. بعضی صفت‌ها برای سهولت تلفظ در عالی e می‌گیرند: interessant → am interessantesten.""",
listOf("Mein Auto ist schneller als dein Auto. — My car is faster than yours.","Sie ist genauso groß wie ich. — She is as tall as I am.","Heute ist der beste Tag. — Today is the best day.","Am liebsten trinke ich Tee. — I prefer drinking tea most."),
listOf("Mein Auto ist schneller als dein Auto. — ماشین من از ماشین تو سریع‌تر است.","Sie ist genauso groß wie ich. — او به اندازهٔ من قدبلند است.","Heute ist der beste Tag. — امروز بهترین روز است.","Am liebsten trinke ich Tee. — از همه بیشتر چای دوست دارم."),
listOf("Positive","Comparative","Superlative"),listOf(listOf("gut","besser","am besten"),listOf("viel","mehr","am meisten"),listOf("gern","lieber","am liebsten"),listOf("jung","jünger","am jüngsten"))),
sec("Nationalities and the verb aussehen","ملیت‌ها و فعل aussehen",
"""Nationality adjectives and nouns have different forms and capitalization rules. Language names and most nationality adjectives are lowercase in German when used as adjectives: die deutsche Sprache, ein italienischer Film. Nationality nouns used as people are capitalized: ein Deutscher, eine Deutsche; plural: Deutsche. Country names are capitalized: Deutschland, Italien, die Schweiz.
Aussehen means to look/appear and is separable: Du siehst heute gut aus. The stem vowel changes in the second and third person singular: ich sehe aus, du siehst aus, er/sie sieht aus. The adjective describing appearance follows aussehen without an extra article: gut aussehen, müde aussehen.""",
"""صفت‌های ملیت و اسمِ افراد از نظر شکل و حروف بزرگ و کوچک تفاوت دارند. نام زبان‌ها و بیشتر صفت‌های ملیت وقتی صفت هستند در آلمانی با حرف کوچک نوشته می‌شوند: die deutsche Sprache، ein italienischer Film. اسم افراد با ملیت حرف بزرگ می‌گیرد: ein Deutscher، eine Deutsche؛ جمع: Deutsche. نام کشورها با حرف بزرگ نوشته می‌شود: Deutschland، Italien، die Schweiz.
aussehen به معنی «به نظر رسیدن/ظاهر داشتن» فعل جداشدنی است: Du siehst heute gut aus. در دوم و سوم‌شخص مفرد تغییر واکه دارد: ich sehe aus، du siehst aus، er/sie sieht aus. صفت ظاهر بدون آرتیکل اضافه می‌آید: gut aussehen، müde aussehen.""",
listOf("Du siehst heute müde aus. — You look tired today.","Er sieht sehr freundlich aus. — He looks very friendly.","Sie spricht Deutsch und ist Deutsche. — She speaks German and is German."),
listOf("Du siehst heute müde aus. — امروز خسته به نظر می‌رسی.","Er sieht sehr freundlich aus. — او خیلی دوستانه به نظر می‌رسد.","Sie spricht Deutsch und ist Deutsche. — او آلمانی صحبت می‌کند و آلمانی است."))),
listOf(
q("Choose the correct masculine accusative form of dieser.","شکل درست مذکر آکوزاتیو dieser را انتخاب کن.",listOf("dieser","dieses","diesen","diese"),listOf("dieser","dieses","diesen","diese"),2,"Masculine accusative uses diesen.","مذکر آکوزاتیو از diesen استفاده می‌کند."),
q("Complete: Mein Bruder ist ___ als ich. (alt)","کامل کن: Mein Bruder ist ___ als ich.",listOf("alt","älter","am ältesten","älteste"),listOf("alt","älter","am ältesten","älteste"),1,"Comparative of alt is älter, followed by als.","حالت تفضیلی alt برابر älter است و با als می‌آید."),
q("What is the superlative of gut?","حالت عالی gut چیست؟",listOf("guter","gutest","am besten","mehr gut"),listOf("guter","gutest","am besten","mehr gut"),2,"Gut is irregular: gut, besser, am besten.","gut بی‌قاعده است: gut، besser، am besten."),
q("Choose the correct sentence.","جملهٔ درست را انتخاب کن.",listOf("Du sieht gut aus.","Du siehst gut aus.","Du aus siehst gut.","Du sehen gut aus."),listOf("Du sieht gut aus.","Du siehst gut aus.","Du aus siehst gut.","Du sehen gut aus."),1,"Aussehen is separable and du takes siehst; aus goes last.","aussehen جداشدنی است؛ برای du شکل siehst و پیشوند aus در انتها می‌آید."),
q("Which word asks 'which one?'","کدام واژه معنی «کدام‌یک؟» می‌دهد؟",listOf("welcher","warum","wann","woher"),listOf("welcher","warum","wann","woher"),0,"Welcher asks which and agrees with gender and case.","welcher برای پرسیدن کدام است و با جنس و حالت هماهنگ می‌شود."),
qa("Choose the correct dative form of dieser for a feminine noun.","شکل داتیوِ dieser برای اسم مؤنث کدام است؟",listOf("diesem","dieser","diesen","dieses"),1,"Feminine dative is dieser.","داتیو مؤنث dieser است."),
qa("Choose the correct accusative phrase.","عبارت آکوزاتیو درست را انتخاب کن.",listOf("dieser Mantel","diesen Mantel","diesem Mantel","dieses Mantel"),1,"Masculine accusative uses diesen.","مذکر آکوزاتیو diesen می‌گیرد."),
qa("Which word means 'which' in German?","کدام واژه در آلمانی معنی «کدام» می‌دهد؟",listOf("welcher","warum","wann","wo"),0,"Welcher asks which and agrees with gender and case.","welcher برای پرسیدن کدام است و با جنس و حالت هماهنگ می‌شود."),
qa("Complete: ___ Tasche ist deine?","کامل کن: ___ Tasche ist deine?",listOf("Welcher","Welches","Welche","Welchen"),2,"Tasche is feminine; nominative feminine is welche.","Tasche مؤنث است و نومیناتیو مؤنث welche می‌شود."),
qa("Choose the correct comparative: schnell.","حالت تفضیلی درستِ schnell را انتخاب کن.",listOf("schnellsten","schneller","am schnell","mehr schnell"),1,"Add -er: schnell → schneller.","با افزودن er: schnell → schneller."),
qa("Complete: Er ist größer ___ ich.","کامل کن: Er ist größer ___ ich.",listOf("wie","als","so","denn"),1,"Comparatives are followed by als.","پس از صفت تفضیلی از als استفاده می‌شود."),
qa("Choose the equality structure.","ساختار برابری را انتخاب کن.",listOf("so groß als","so groß wie","größer wie","am groß wie"),1,"Equality uses so ... wie.","برای برابری از so ... wie استفاده می‌شود."),
qa("What is the superlative of gern?","حالت عالیِ gern چیست؟",listOf("am gernsten","am liebsten","am besten","liebersten"),1,"Gern is irregular: gern, lieber, am liebsten.","gern بی‌قاعده است: gern، lieber، am liebsten."),
qa("Complete: Du ___ heute müde aus.","کامل کن: Du ___ heute müde aus.",listOf("seht","sieht","siehst","sehen"),2,"Aussehen changes its stem vowel: du siehst ... aus.","فعل aussehen در دوم‌شخص مفرد تغییر واکه دارد: du siehst ... aus."),
qa("Choose the correctly capitalized nationality noun.","اسم ملیت با حروف بزرگ و کوچک درست را انتخاب کن.",listOf("Sie ist deutsche.","Sie ist Deutsche.","Sie ist Deutsche Sprache.","Sie ist deutsche Frau."),1,"A nationality noun for a person is capitalized: Deutsche.","اسم ملیت برای شخص با حرف بزرگ نوشته می‌شود: Deutsche.")
)),
Lesson(3,"Familie und Freunde","خانواده و دوستان",listOf(
sec("Regular verbs in the Präteritum","فعل‌های باقاعده در Präteritum",
"""Präteritum is a simple past tense used especially in written narratives, reports and storytelling. In spoken German, Perfekt is often preferred for many full verbs, but Präteritum is very common with sein, haben and modal verbs. Regular (weak) verbs form the past by adding -te to the stem and then the personal endings. For sagen, remove -en to get sag-, then add -te: ich sagte.
For stems ending in -t or -d, an extra e is inserted before the ending to make pronunciation easier: arbeiten → ich arbeitete, du arbeitetest; reden → er redete. The forms for ich and er/sie/es are identical in regular verbs. Do not add ge-: ge- belongs to the Partizip II, not Präteritum.""",
"""Präteritum زمان گذشتهٔ ساده است و به‌ویژه در روایت‌های نوشتاری، گزارش‌ها و داستان‌ها استفاده می‌شود. در مکالمه برای بسیاری از فعل‌های کامل، Perfekt رایج‌تر است؛ اما Präteritum فعل‌های sein، haben و فعل‌های مُدال بسیار پرکاربرد است. فعل باقاعده با افزودن -te به بن و سپس پسوند شخصی ساخته می‌شود. برای sagen، پس از حذف -en بن sag- می‌ماند و شکل ich sagte ساخته می‌شود.
اگر بن به -t یا -d ختم شود، برای آسانی تلفظ یک e اضافه می‌شود: arbeiten → ich arbeitete، du arbeitetest؛ reden → er redete. شکل ich و er/sie/es در فعل‌های باقاعده یکسان است. در Präteritum از ge- استفاده نمی‌کنیم؛ ge- مربوط به Partizip II است.""",
listOf("Ich sagte die Wahrheit. — I told the truth.","Wir lernten zusammen. — We studied together.","Sie machte gestern Sport. — She exercised yesterday.","Er arbeitete bis spät. — He worked until late."),
listOf("Ich sagte die Wahrheit. — حقیقت را گفتم.","Wir lernten zusammen. — با هم درس خواندیم.","Sie machte gestern Sport. — او دیروز ورزش کرد.","Er arbeitete bis spät. — او تا دیروقت کار کرد."),
listOf("Person","sagen"),listOf(listOf("ich","sagte"),listOf("du","sagtest"),listOf("er/sie/es","sagte"),listOf("wir","sagten"),listOf("ihr","sagtet"),listOf("sie/Sie","sagten"))),
sec("Irregular verbs in the Präteritum","فعل‌های بی‌قاعده در Präteritum",
"""Strong and irregular verbs often change their stem vowel in the Präteritum. Unlike weak verbs, they do not simply add -te. Learn the three principal parts together: infinitive – Präteritum – Partizip II (sprechen – sprach – gesprochen). In many strong verbs, ich and er/sie/es have no personal ending, while du and ihr have characteristic endings.
Some frequent verbs are especially important: sein → war, haben → hatte, kommen → kam, sprechen → sprach, denken → dachte, kennen → kannte, dürfen → durfte. Denken and kennen are mixed verbs: their stems change but they use -te endings. Build a small personal verb list and practise each form in a sentence.""",
"""فعل‌های قوی و بی‌قاعده معمولاً واکهٔ بن خود را در Präteritum تغییر می‌دهند و برخلاف فعل‌های ضعیف صرفاً -te نمی‌گیرند. سه شکل اصلی را با هم حفظ کن: مصدر – Präteritum – Partizip II، مانند sprechen – sprach – gesprochen. در بسیاری از فعل‌های قوی، شکل ich و er/sie/es پسوند شخصی ندارند، اما du و ihr پسوندهای مشخص دارند.
چند فعل بسیار مهم‌اند: sein → war، haben → hatte، kommen → kam، sprechen → sprach، denken → dachte، kennen → kannte، dürfen → durfte. denken و kennen فعل‌های مختلط‌اند: بن تغییر می‌کند اما پسوندهای -te می‌گیرند. بهتر است هر فعل را همراه با یک جمله تمرین کنی.""",
listOf("Ich war gestern zu Hause. — I was at home yesterday.","Er hatte keine Zeit. — He had no time.","Wir kamen spät an. — We arrived late.","Sie dachte an ihre Familie. — She thought about her family."),
listOf("Ich war gestern zu Hause. — دیروز خانه بودم.","Er hatte keine Zeit. — او وقت نداشت.","Wir kamen spät an. — دیر رسیدیم.","Sie dachte an ihre Familie. — او به خانواده‌اش فکر کرد."),
listOf("Infinitive","ich","du","er/sie/es","wir"),listOf(listOf("sein","war","warst","war","waren"),listOf("haben","hatte","hattest","hatte","hatten"),listOf("kommen","kam","kamst","kam","kamen"),listOf("sprechen","sprach","sprachst","sprach","sprachen"),listOf("denken","dachte","dachtest","dachte","dachten"))),
sec("Giving advice with sollte","توصیه کردن با sollte",
"""Sollte is the Konjunktiv II form of sollen and is used to give advice or make a recommendation in a softer, less commanding way than an imperative. It is translated as should. Conjugate it like a modal verb: ich sollte, du solltest, er sollte, wir sollten, ihr solltet, sie sollten. The second verb, if present, remains an infinitive at the end.
Compare: Schlaf mehr! is a direct command; Du solltest mehr schlafen. is advice. Negation changes the advice: Du solltest nicht so viel arbeiten. (You should not work so much.) In questions, sollte can ask for advice: Was sollte ich machen? (What should I do?)""",
"""sollte شکل Konjunktiv II فعل sollen است و برای توصیه یا پیشنهاد مؤدبانه‌تر و نرم‌تر از امر مستقیم به‌کار می‌رود. معنی آن «باید/بهتر است» است. صرف آن: ich sollte، du solltest، er sollte، wir sollten، ihr solltet، sie sollten. اگر فعل دیگری وجود داشته باشد، مصدر آن در انتهای جمله می‌آید.
مقایسه کن: Schlaf mehr! یک دستور مستقیم است؛ اما Du solltest mehr schlafen. توصیه است. برای منفی کردن توصیه می‌گوییم Du solltest nicht so viel arbeiten. در پرسش نیز می‌توان برای درخواست راهنمایی گفت: Was sollte ich machen? یعنی «چه کار باید بکنم؟»""",
listOf("Du solltest mehr schlafen. — You should sleep more.","Ihr solltet mit euren Freunden sprechen. — You should talk to your friends.","Man sollte regelmäßig Sport machen. — One should exercise regularly."),
listOf("Du solltest mehr schlafen. — بهتر است بیشتر بخوابی.","Ihr solltet mit euren Freunden sprechen. — بهتر است با دوستانتان صحبت کنید.","Man sollte regelmäßig Sport machen. — آدم باید مرتب ورزش کند."),
listOf("Person","sollen → sollte"),listOf(listOf("ich","sollte"),listOf("du","solltest"),listOf("er/sie/es","sollte"),listOf("wir","sollten"),listOf("ihr","solltet"),listOf("sie/Sie","sollten"))),
sec("Opposites of adjectives","متضاد صفت‌ها",
"""A common way to form an adjective opposite is to add the prefix un-: freundlich → unfreundlich, praktisch → unpraktisch. This is not a universal rule; some adjectives have a different opposite, and not every word naturally accepts un-. Learn common pairs as vocabulary.
The adjective ending still follows the normal grammar rules when the adjective appears before a noun: ein unfreundlicher Mann, eine unpraktische Lösung. When used after sein or aussehen, the adjective usually has no ending: Er ist unfreundlich. Sie sieht müde aus.""",
"""یکی از روش‌های رایج ساخت متضاد صفت افزودن پیشوند un- است: freundlich → unfreundlich، praktisch → unpraktisch. این قانون همگانی نیست؛ بعضی صفت‌ها متضاد دیگری دارند و نمی‌توان به هر واژه‌ای un- اضافه کرد. جفت‌های پرکاربرد را به‌عنوان واژگان حفظ کن.
اگر صفت پیش از اسم بیاید، همچنان پسوند صفت مطابق قواعد معمول لازم است: ein unfreundlicher Mann، eine unpraktische Lösung. اما بعد از sein یا aussehen معمولاً پسوند نمی‌گیرد: Er ist unfreundlich. Sie sieht müde aus.""",
listOf("Er ist freundlich, aber sein Bruder ist unfreundlich. — He is friendly, but his brother is unfriendly.","Das ist praktisch, nicht unpraktisch. — That is practical, not impractical."),
listOf("Er ist freundlich, aber sein Bruder ist unfreundlich. — او خوش‌برخورد است، اما برادرش بداخلاق است.","Das ist praktisch, nicht unpraktisch. — این کاربردی است، نه غیرکاربردی."),
listOf("Adjective","Opposite"),listOf(listOf("freundlich","unfreundlich"),listOf("sympathisch","unsympathisch"),listOf("praktisch","unpraktisch")))),
listOf(
qa("Choose the Präteritum of sagen for ich.","Präteritum فعل sagen برای ich کدام است؟",listOf("sagte","sagst","gesagt","sagten"),0,"Regular verbs use stem + -te for ich.","فعل باقاعده برای ich از بن + te ساخته می‌شود."),
qa("The Präteritum of sein for du is ...","Präteritum فعل sein برای du چیست؟",listOf("war","warst","wart","waren"),1,"The correct form is du warst.","شکل درست du warst است."),
qa("Complete: Wir ___ spät an. (kommen)","کامل کن: Wir ___ spät an. (kommen)",listOf("kamen","kommt","kommten","gekommen"),0,"Kommen is irregular: wir kamen.","kommen بی‌قاعده است: wir kamen."),
qa("Complete the advice: Du ___ mehr schlafen.","توصیه را کامل کن: Du ___ mehr schlafen.",listOf("sollte","solltest","solltet","sollten"),1,"Du takes solltest.","برای du شکل solltest استفاده می‌شود."),
qa("What is the opposite of freundlich?","متضاد freundlich چیست؟",listOf("praktisch","sympathisch","unfreundlich","unsympathisch"),2,"The opposite is unfreundlich.","متضاد آن unfreundlich است."),
qa("Complete: Gestern ___ ich bis sechs Uhr. (arbeiten)","کامل کن: Gestern ___ ich bis sechs Uhr. (arbeiten)",listOf("arbeitete","arbeitest","gearbeitet","arbeiteten"),0,"Arbeiten has a stem ending in -t, so an extra e appears before -te.","چون بن arbeiten به t ختم می‌شود، پیش از پسوند گذشته یک e اضافه می‌شود."),
qa("Complete: Er ___ viel mit seiner Kollegin. (reden)","کامل کن: Er ___ viel mit seiner Kollegin. (reden)",listOf("redete","redet","geredet","redeten"),0,"Reden forms er redete in the Präteritum.","شکل Präteritum برای er برابر redete است."),
qa("Choose the correct Präteritum: du ___ gestern spät nach Hause. (kommen)","گذشتهٔ درست را انتخاب کن: du ___ gestern spät nach Hause. (kommen)",listOf("kam","kamst","kamen","kommt"),1,"The du form of kommen is kamst.","شکل du از kommen در گذشته kamst است."),
qa("Complete: Wir ___ lange an das Gespräch. (denken)","کامل کن: Wir ___ lange an das Gespräch. (denken)",listOf("dachten","denkten","denken","gedacht"),0,"Denken is a mixed verb: wir dachten.","denken فعل مختلط است: wir dachten."),
qa("Complete: Er ___ mit dem Lehrer. (sprechen)","کامل کن: Er ___ mit dem Lehrer. (sprechen)",listOf("sprach","sprechte","gesprochen","spricht"),0,"The irregular Präteritum form is er sprach.","شکل بی‌قاعدهٔ Präteritum برابر er sprach است."),
qa("Choose the correct Präteritum form: Ihr ___ früh aufstehen. (müssen)","شکل درست Präteritum را انتخاب کن: Ihr ___ früh aufstehen. (müssen)",listOf("musstest","mussten","musstet","musste"),2,"The ihr form is musstet.","شکل فعل برای ihr برابر musstet است."),
qa("Complete: Als Kind ___ ich lange draußen spielen. (dürfen)","کامل کن: Als Kind ___ ich lange draußen spielen. (dürfen)",listOf("durfte","durftest","durften","dürfte"),0,"The Präteritum form for ich is durfte.","شکل Präteritum برای ich برابر durfte است."),
qa("Which sentence gives advice rather than a direct command?","کدام جمله توصیه می‌کند و دستور مستقیم نیست؟",listOf("Schlaf mehr!","Du solltest mehr schlafen.","Du schläfst mehr!","Mehr schlafen!"),1,"Solltest expresses softer advice.","solltest توصیه‌ای ملایم‌تر و غیرمستقیم بیان می‌کند."),
qa("Choose the correct opposite pair.","جفت متضاد درست را انتخاب کن.",listOf("freundlich – unfreundlich","freundlich – freundlich","praktisch – sympathisch","glücklich – freundlich"),0,"Un- forms the opposite of freundlich.","با افزودن un- متضاد freundlich ساخته می‌شود."),
qa("Choose the correct sentence with an adjective after sein.","جملهٔ درست با صفت پس از sein را انتخاب کن.",listOf("Er ist unfreundlich.","Er ist unfreundlicher.","Er unfreundlich ist.","Er ist unfreundliche."),0,"An adjective after sein has no ending.","صفت پس از sein پسوند نمی‌گیرد.")
)),
Lesson(4,"Die Ferienwohnung","آپارتمان تعطیلات",listOf(
sec("Two-way prepositions: WO? and WOHIN?","حروف اضافهٔ دوحالته: کجا و به کجا؟",
"""The two-way prepositions are an, auf, hinter, in, neben, über, unter, vor and zwischen. They take dative when describing a fixed location (WO? = where?) and accusative when expressing a destination or change of position (WOHIN? = where to?). The deciding factor is the meaning, not merely whether a verb describes physical movement.
Position verbs often pair with dative: stehen, liegen, sitzen, hängen, sein. Placement verbs often pair with accusative: stellen, legen, setzen, hängen. Compare Ich laufe im Park (I run in the park: location, dative) with Ich laufe in den Park (I run into the park: destination, accusative).""",
"""حروف اضافهٔ دوحالته عبارت‌اند از an، auf، hinter، in، neben، über، unter، vor و zwischen. وقتی مکان ثابت را توصیف می‌کنند، داتیو می‌گیرند (WO? = کجا؟) و وقتی مقصد یا تغییر مکان را نشان می‌دهند، آکوزاتیو می‌گیرند (WOHIN? = به کجا؟). معیار انتخاب، معنی جمله است؛ نه صرفاً اینکه فعل حرکت فیزیکی دارد یا نه.
فعل‌های بیانگر وضعیت معمولاً با داتیو می‌آیند: stehen، liegen، sitzen، hängen، sein. فعل‌های قراردادن و جابه‌جایی معمولاً با آکوزاتیو می‌آیند: stellen، legen، setzen، hängen. مقایسه کن: Ich laufe im Park یعنی در پارک می‌دوم (مکان، داتیو)؛ Ich laufe in den Park یعنی به داخل پارک می‌دوم (مقصد، آکوزاتیو).""",
listOf("Das Buch liegt auf dem Tisch. — The book is on the table.","Ich lege das Buch auf den Tisch. — I put the book onto the table.","Die Katze ist unter dem Stuhl. — The cat is under the chair.","Wir gehen in die Küche. — We go into the kitchen."),
listOf("Das Buch liegt auf dem Tisch. — کتاب روی میز قرار دارد.","Ich lege das Buch auf den Tisch. — کتاب را روی میز می‌گذارم.","Die Katze ist unter dem Stuhl. — گربه زیر صندلی است.","Wir gehen in die Küche. — به آشپزخانه می‌رویم."),
listOf("Preposition","Dative: WO?","Accusative: WOHIN?"),listOf(listOf("in","im Haus","ins Haus"),listOf("auf","auf dem Tisch","auf den Tisch"),listOf("neben","neben dem Sofa","neben das Sofa"),listOf("unter","unter dem Stuhl","unter den Stuhl"))),
sec("Position and placement verbs","فعل‌های وضعیت و قراردادن",
"""German distinguishes where an object is (stehen/liegen/hängen) from the act of putting it there (stellen/legen/hängen). Stellen is used for upright objects, legen for objects placed horizontally, and hängen for hanging something. The verb often helps reveal whether the sentence describes location or destination, but always check WO? versus WOHIN?.
Articles show the case: masculine dem → den, neuter dem → das, feminine der → die, plural den → die. Contractions include in + dem = im and in + das = ins. Dative plural commonly adds -n to the noun: zwischen den Stühlen.""",
"""آلمانی میان محل قرار داشتن چیزی (stehen/liegen/hängen) و عملِ قرار دادن آن (stellen/legen/hängen) تفاوت می‌گذارد. stellen برای اشیای ایستاده، legen برای اشیای خوابیده یا افقی و hängen برای آویزان کردن استفاده می‌شود. فعل می‌تواند به تشخیص مکان یا مقصد کمک کند، اما همیشه از خودت بپرس WO? یا WOHIN?.
آرتیکل‌ها حالت را نشان می‌دهند: مذکر dem → den، خنثی dem → das، مؤنث der → die، جمع den → die. ترکیب‌های رایج: in + dem = im و in + das = ins. در جمع داتیو معمولاً به اسم n اضافه می‌شود: zwischen den Stühlen.""",
listOf("Der Schrank steht im Wohnzimmer. — The cupboard is in the living room.","Ich stelle den Schrank ins Wohnzimmer. — I put the cupboard into the living room.","Das Bild hängt an der Wand. — The picture is hanging on the wall."),
listOf("Der Schrank steht im Wohnzimmer. — کمد در اتاق نشیمن قرار دارد.","Ich stelle den Schrank ins Wohnzimmer. — کمد را به اتاق نشیمن می‌برم و می‌گذارم.","Das Bild hängt an der Wand. — تابلو به دیوار آویزان است.")),
sec("Possessive determiner euer","ضمیر ملکی euer",
"""Euer means your when speaking informally to more than one person. Like other possessive determiners, its ending depends on the gender, number and case of the noun. Nominative: euer Wagen, euer Haus, eure Katze, eure Freunde. Accusative masculine: euren Wagen; neuter euer Haus; feminine eure Katze; plural eure Freunde. Dative: eurem Wagen, eurem Haus, eurer Katze, euren Freunden.
The stem is usually eur- when an ending is added: euer → eure, euren, eurem, eurer. Do not add an unnecessary extra e in the standard forms. Compare euer (your, informal plural) with Ihr (your, formal) and ihr (her/their).""",
"""euer به معنی «مال شما/ـتان» است و هنگام خطاب غیررسمی به چند نفر استفاده می‌شود. مانند سایر ضمیرهای ملکی، پسوند آن با جنس، تعداد و حالت اسم هماهنگ می‌شود. نومیناتیو: euer Wagen، euer Haus، eure Katze، eure Freunde. آکوزاتیو مذکر: euren Wagen؛ خنثی: euer Haus؛ مؤنث: eure Katze؛ جمع: eure Freunde. داتیو: eurem Wagen، eurem Haus، eurer Katze، euren Freunden.
هنگام افزودن پسوند، بن معمولاً eur- می‌شود: euer → eure، euren، eurem، eurer. در شکل معیار euer یک e اضافی نمی‌گیرد. آن را با Ihr رسمی و ihr به معنی «مال او/آن‌ها» اشتباه نکن.""",
listOf("Ist das euer Auto? — Is that your car?","Ich besuche eure Eltern. — I am visiting your parents.","Ich fahre mit euren Freunden. — I am travelling with your friends."),
listOf("Ist das euer Auto? — آیا این ماشین شماست؟","Ich besuche eure Eltern. — به دیدن والدین شما می‌روم.","Ich fahre mit euren Freunden. — با دوستان شما سفر می‌کنم."))),
listOf(q("The book is on the table. Choose the correct German sentence.","«کتاب روی میز است»؛ جملهٔ درست را انتخاب کن.",listOf("Das Buch liegt auf den Tisch.","Das Buch liegt auf dem Tisch.","Das Buch legen auf dem Tisch.","Das Buch liegt auf der Tisch."),listOf("Das Buch liegt auf den Tisch.","Das Buch liegt auf dem Tisch.","Das Buch legen auf dem Tisch.","Das Buch liegt auf der Tisch."),1,"A fixed location answers WO? and takes dative: auf dem Tisch.","مکان ثابت پاسخ WO? است و داتیو می‌گیرد: auf dem Tisch."),
q("I put the book onto the table.","«کتاب را روی میز می‌گذارم» کدام است؟",listOf("Ich lege das Buch auf dem Tisch.","Ich liege das Buch auf den Tisch.","Ich lege das Buch auf den Tisch.","Ich legt das Buch auf dem Tisch."),listOf("Ich lege das Buch auf dem Tisch.","Ich liege das Buch auf den Tisch.","Ich lege das Buch auf den Tisch.","Ich legt das Buch auf dem Tisch."),2,"Destination answers WOHIN? and takes accusative.","مقصد پاسخ WOHIN? است و آکوزاتیو می‌گیرد."),
q("Choose the dative plural form.","شکل داتیو جمع را انتخاب کن.",listOf("mit euren Freunde","mit eurem Freunden","mit euren Freunden","mit eurer Freunde"),listOf("mit euren Freunde","mit eurem Freunden","mit euren Freunden","mit eurer Freunde"),2,"Dative plural uses euren and commonly adds -n to the noun.","داتیو جمع از euren استفاده می‌کند و معمولاً به اسم n اضافه می‌شود."),
q("Which form means 'your car' addressed to several friends?","کدام شکل یعنی «ماشین شما» خطاب به چند دوست؟",listOf("eure Auto","euer Auto","euren Auto","eurem Auto"),listOf("eure Auto","euer Auto","euren Auto","eurem Auto"),1,"Auto is neuter nominative, so the form is euer Auto.","Auto خنثی و نومیناتیو است؛ بنابراین euer Auto درست است."),
q("Which question helps choose the case with a two-way preposition?","برای انتخاب حالت با حرف اضافهٔ دوحالته کدام پرسش کمک می‌کند؟",listOf("Wer oder was?","Woher?","WO? or WOHIN?","Wann?"),listOf("Wer oder was?","Woher?","WO? یا WOHIN?","Wann?"),2,"Location uses dative; destination uses accusative.","مکان داتیو و مقصد آکوزاتیو می‌گیرد."),
qa("The book is on the table. Choose the correct sentence.","کتاب روی میز است؛ جملهٔ درست را انتخاب کن.",listOf("Das Buch liegt auf den Tisch.","Das Buch liegt auf dem Tisch.","Das Buch legt auf dem Tisch.","Das Buch liegt auf der Tisch."),1,"A location answers WO? and takes dative.","مکان پاسخ WO? است و داتیو می‌گیرد."),
qa("Choose the correct sentence for a picture hanging on the wall.","جملهٔ درست برای تصویر آویزان روی دیوار را انتخاب کن.",listOf("Das Bild hängt an der Wand.","Das Bild hängt an die Wand.","Das Bild hängt auf die Wand.","Das Bild legen an der Wand."),0,"A picture already hanging is a fixed location: Wo? + dative.","تصویری که از قبل آویزان است مکان ثابت دارد؛ پس Wo? و داتیو می‌آید."),
qa("Which verb normally describes a stationary position?","کدام فعل معمولاً موقعیت ثابت را توصیف می‌کند؟",listOf("stellen","legen","liegen","hängen (put up)"),2,"Liegen describes something already lying somewhere.","liegen قرار داشتن چیزی در حالت خوابیده را بیان می‌کند."),
qa("Complete: Die Lampe steht neben ___ Sofa.","کامل کن: Die Lampe steht neben ___ Sofa.",listOf("das","dem","den","der"),1,"Sofa is neuter; location requires dative dem.","Sofa خنثی است و مکان داتیو dem می‌گیرد."),
qa("Complete: Ich stelle die Lampe neben ___ Sofa.","کامل کن: Ich stelle die Lampe neben ___ Sofa.",listOf("dem","das","der","den"),1,"Destination with neben requires accusative das.","مقصد با neben آکوزاتیو das می‌گیرد."),
qa("Which contraction is correct? in + das","کدام کوتاه‌شده درست است؟ in + das",listOf("im","ins","am","ans"),1,"In + das contracts to ins.","in + das به ins تبدیل می‌شود."),
qa("Choose the correct genitive plural phrase.","گروه اسمی درست در حالت گنیتیو جمع را انتخاب کن.",listOf("die Namen der Kollegen","die Namen den Kollegen","die Namen des Kollegen","die Namen dem Kollegen"),0,"The genitive plural article is der.","آرتیکل گنیتیو جمع der است."),
qa("Choose the accusative feminine form of euer with Katze.","شکل آکوزاتیو مؤنث euer همراه Katze کدام است؟",listOf("euer Katze","eure Katze","euren Katze","eurem Katze"),1,"Feminine accusative is eure Katze.","آکوزاتیو مؤنث eure Katze است."),
qa("Complete: Das Bild hängt an ___ Wand.","کامل کن: Das Bild hängt an ___ Wand.",listOf("die","der","den","dem"),1,"The picture's location is dative feminine: an der Wand.","محل قرارگیری تصویر داتیو مؤنث است: an der Wand."),
qa("Choose the destination sentence.","جملهٔ مقصد را انتخاب کن.",listOf("Ich laufe im Park.","Ich bin in den Park.","Ich laufe in den Park.","Ich laufe in dem Park."),2,"In den Park indicates movement to a destination.","in den Park حرکت به‌سوی مقصد را نشان می‌دهد."),
qa("Which question identifies a location?","کدام پرسش مکان را مشخص می‌کند؟",listOf("Wohin?","Wo?","Wen?","Wem?"),1,"Wo asks where something is located.","Wo می‌پرسد چیزی کجا قرار دارد."),
qa("Choose the correct masculine dative form of euer.","شکل داتیو مذکر euer کدام است؟",listOf("euren","eurem","eurer","eure"),1,"Masculine dative uses eurem.","داتیو مذکر eurem است."),
qa("Complete: Der Schrank steht ___ Wohnzimmer.","کامل کن: Der Schrank steht ___ Wohnzimmer.",listOf("ins","im","in den","in das"),1,"Im is in + dem and describes location.","im کوتاه‌شدهٔ in + dem و برای مکان است."),
qa("Choose the correct verb for putting a book flat on a surface.","برای گذاشتن افقی کتاب روی سطح، کدام فعل مناسب است؟",listOf("stehen","stellen","legen","liegen"),2,"Legen means to lay/place something horizontally.","legen یعنی چیزی را به‌صورت افقی گذاشتن."),
qa("Choose the correct plural accusative phrase.","عبارت آکوزاتیو جمع درست را انتخاب کن.",listOf("zwischen den Stühle","zwischen die Stühle","zwischen der Stühle","zwischen das Stühle"),1,"Destination with plural nouns uses accusative die.","مقصد با اسم جمع آکوزاتیو die می‌گیرد.")
)),
Lesson(5,"Guten Appetit","نوش جان",listOf(
sec("Indefinite pronouns: einer, eins, eine, welche","ضمیرهای نامعین: einer، eins، eine، welche",
"""Ein-forms and welche can replace a noun that is already known from context, avoiding repetition. The form must match the gender, number and case of the missing noun. In nominative: masculine einer, neuter eins, feminine eine, plural welche. In accusative: masculine einen, neuter eins, feminine eine, plural welche. The masculine accusative ending -en is especially important.
Use einer/eins/eine for one item and welche for some/plural items. The pronoun does not describe the physical sex of the object; it follows the grammatical gender of the German noun. For example, der Löffel → einer, das Messer → eins, die Tüte → eine, die Gläser → welche.""",
"""شکل‌های ein- و واژهٔ welche می‌توانند جایگزین اسمی شوند که از متن مشخص است تا از تکرار اسم جلوگیری شود. شکل ضمیر باید با جنس، تعداد و حالت اسم حذف‌شده هماهنگ باشد. در نومیناتیو: مذکر einer، خنثی eins، مؤنث eine و جمع welche. در آکوزاتیو: مذکر einen، خنثی eins، مؤنث eine و جمع welche. پسوند -en در مذکر آکوزاتیو بسیار مهم است.
برای یک مورد از einer/eins/eine و برای چند مورد از welche استفاده می‌شود. ضمیر از جنس دستوری اسم پیروی می‌کند، نه جنس واقعی شیء. مثال: der Löffel → einer، das Messer → eins، die Tüte → eine، die Gläser → welche.""",
listOf("Der Löffel? Hier ist einer. — The spoon? Here is one.","Das Messer? Ich habe eins. — The knife? I have one.","Die Tüte? Ich brauche eine. — The bag? I need one.","Gläser? Wir haben noch welche. — Glasses? We still have some."),
listOf("Der Löffel? Hier ist einer. — قاشق؟ این هم یکی.","Das Messer? Ich habe eins. — چاقو؟ یکی دارم.","Die Tüte? Ich brauche eine. — کیسه؟ یکی لازم دارم.","Gläser? Wir haben noch welche. — لیوان؟ هنوز چندتایی داریم."),
listOf("Gender","Nominative","Accusative"),listOf(listOf("Masculine","einer","einen"),listOf("Neuter","eins","eins"),listOf("Feminine","eine","eine"),listOf("Plural","welche","welche"))),
sec("Konjunktiv II: hätte and könnte","Konjunktiv II: hätte و könnte",
"""Konjunktiv II expresses wishes, imagined situations and polite requests. The forms taught here are hätte (from haben) and könnte (from können). Hätte gern is a very common polite way to order or say what you would like. Könnte ich ...? and Könnten Sie ...? make requests less direct.
Conjugation: ich hätte/könnte, du hättest/könntest, er/sie/es hätte/könnte, wir hätten/könnten, ihr hättet/könntet, sie/Sie hätten/könnten. In a main clause the conjugated form occupies position 2; if there is another verb, its infinitive goes to the end: Ich könnte einen Tee nehmen. In a yes/no question the conjugated verb comes first: Könnte ich bitte zahlen?""",
"""Konjunktiv II برای بیان آرزو، موقعیت فرضی و درخواست مؤدبانه استفاده می‌شود. شکل‌های این درس hätte (از haben) و könnte (از können) هستند. عبارت hätte gern برای سفارش دادن یا گفتن خواستهٔ مؤدبانه بسیار رایج است. Könnte ich ...? و Könnten Sie ...? درخواست را غیرمستقیم‌تر و مؤدبانه‌تر می‌کنند.
صرف: ich hätte/könnte، du hättest/könntest، er/sie/es hätte/könnte، wir hätten/könnten، ihr hättet/könntet، sie/Sie hätten/könnten. در جملهٔ اصلی شکل صرف‌شده جایگاه دوم را می‌گیرد و اگر فعل دیگری وجود داشته باشد، مصدر آن به انتها می‌رود: Ich könnte einen Tee nehmen. در پرسش بله/خیر، فعل صرف‌شده ابتدا می‌آید: Könnte ich bitte zahlen?""",
listOf("Ich hätte gern einen Salat. — I would like a salad.","Könnten Sie mir helfen? — Could you help me?","Könnten wir bitte zahlen? — Could we pay, please?","Ich könnte einen Fisch nehmen. — I could choose a fish."),
listOf("Ich hätte gern einen Salat. — یک سالاد میل دارم.","Könnten Sie mir helfen? — ممکن است به من کمک کنید؟","Könnten wir bitte zahlen? — ممکن است حساب کنیم؟","Ich könnte einen Fisch nehmen. — می‌توانم یک ماهی انتخاب کنم."),
listOf("Person","haben → hätte","können → könnte"),listOf(listOf("ich","hätte","könnte"),listOf("du","hättest","könntest"),listOf("er/sie/es","hätte","könnte"),listOf("wir","hätten","könnten"),listOf("ihr","hättet","könntet"),listOf("sie/Sie","hätten","könnten")))),
listOf(q("You still have one (masculine spoon).","«هنوز یکی داری» برای اسم مذکر قاشق کدام است؟",listOf("eine","eins","einen","welche"),listOf("eine","eins","einen","welche"),2,"The masculine accusative pronoun is einen.","ضمیر مذکر آکوزاتیو einen است."),
q("Choose the polite request.","درخواست مؤدبانه را انتخاب کن.",listOf("Zahl jetzt!","Könnten Sie bitte helfen?","Du musst helfen.","Ich kann helfen."),listOf("Zahl jetzt!","Könnten Sie bitte helfen?","Du musst helfen.","Ich kann helfen."),1,"Könnten Sie is a polite Konjunktiv II request.","Könnten Sie یک درخواست مؤدبانه در Konjunktiv II است."),
q("Complete: Ich ___ gern einen Tee.","کامل کن: Ich ___ gern einen Tee.",listOf("habe","hatte","hätte","haben"),listOf("habe","hatte","hätte","haben"),2,"Hätte gern expresses a polite wish.","hätte gern آرزو یا درخواست مؤدبانه را بیان می‌کند."),
q("Which is the correct form for ihr?","شکل درست برای ihr کدام است؟",listOf("könnte","könntest","könnten","könntet"),listOf("könnte","könntest","könnten","könntet"),3,"The ihr form is könntet.","شکل صرف برای ihr برابر könntet است."),
q("Where does the infinitive go with könnte?","مصدر همراه könnte کجا قرار می‌گیرد؟",listOf("Before the subject","At the end","After the subject always","It disappears"),listOf("قبل از فاعل","در انتهای جمله","همیشه بعد از فاعل","حذف می‌شود"),1,"The infinitive goes to the end of the main clause.","مصدر در انتهای جملهٔ اصلی قرار می‌گیرد."),
qa("Choose the correct pronoun replacing der Löffel.","ضمیر درست به‌جای der Löffel را انتخاب کن.",listOf("einer","eins","eine","welche"),0,"A masculine noun is replaced by einer in nominative.","اسم مذکر در نومیناتیو با einer جایگزین می‌شود."),
qa("Choose the correct pronoun replacing das Messer as an object.","ضمیر درست به‌جای das Messer در نقش مفعول را انتخاب کن.",listOf("einen","eins","eine","welcher"),1,"Neuter accusative uses eins.","خنثی در آکوزاتیو eins می‌گیرد."),
qa("Complete politely: ___ ich bitte zahlen?","درخواست مؤدبانه را کامل کن: ___ ich bitte zahlen?",listOf("Kann","Könnte","Konnte","Können"),1,"Könnte is Konjunktiv II and makes the request polite.","Könnte حالت Konjunktiv II است و درخواست را مؤدبانه می‌کند."),
qa("Choose the correct form: Wir ___ gern eine Suppe.","شکل درست را انتخاب کن: Wir ___ gern eine Suppe.",listOf("hätte","hätten","hättest","hat"),1,"Wir takes hätten in Konjunktiv II.","برای wir شکل Konjunktiv II فعل haben، یعنی hätten به‌کار می‌رود."),
qa("Choose the correct polite question at a restaurant.","پرسش مؤدبانهٔ درست در رستوران را انتخاب کن.",listOf("Könnte ich bitte zahlen?","Können ich bitte zahlen?","Könnte ich bitte zahle?","Ich könnte bitte zahlen?"),0,"Konjunktiv II of können is könnte; the infinitive goes to the end.","Konjunktiv II فعل können برابر könnte است و مصدر به انتهای جمله می‌رود."),
qa("Which form belongs to du with können?","کدام شکل برای du از فعل können است؟",listOf("könnte","könntest","könnten","könntet"),1,"The du form is könntest.","شکل مربوط به du، یعنی könntest است."),
qa("Choose the correct sentence with an infinitive.","جملهٔ درست دارای مصدر را انتخاب کن.",listOf("Ich könnte zahlen bitte.","Ich könnte bitte zahlen.","Ich zahlen könnte bitte.","Ich könnte zahle bitte."),1,"The infinitive goes to the end after könnte.","پس از könnte، مصدر در انتهای جمله قرار می‌گیرد."),
qa("Which pronoun replaces plural glasses?","کدام ضمیر جایگزین اسم جمعِ لیوان‌ها می‌شود؟",listOf("einer","eins","eine","welche"),3,"Plural items are replaced by welche.","برای جایگزینی اسم جمع از welche استفاده می‌شود."),
qa("Complete: ___ Sie mir helfen?","کامل کن: ___ Sie mir helfen?",listOf("Könnten","Könntest","Könnte","Könnt"),0,"The polite Sie form is könnten.","شکل مؤدبانه برای Sie، یعنی könnten است."),
qa("Choose the correct feminine accusative pronoun for a bag.","ضمیر آکوزاتیو مؤنث برای یک کیف را انتخاب کن.",listOf("einen","eins","eine","einer"),2,"Feminine accusative is eine.","آکوزاتیو مؤنث eine است.")
)),
Lesson(6,"Trends & mehr","ترندها و موضوعات بیشتر",listOf(
sec("Reflexive verbs and pronouns","فعل‌ها و ضمیرهای انعکاسی",
"""A reflexive verb is used with a reflexive pronoun that refers back to the subject. The pronoun changes with the subject: ich mich, du dich, er/sie/es sich, wir uns, ihr euch, sie/Sie sich. Many everyday German verbs are reflexive and should be learned with the pronoun: sich freuen, sich ärgern, sich erinnern, sich fühlen, sich beschweren, sich setzen, sich interessieren, sich informieren, sich verlieben.
Most examples in this lesson use an accusative reflexive pronoun: Ich interessiere mich für Musik. Some reflexive verbs can use dative when another accusative object is present: Ich wasche mir die Hände. Here die Hände is accusative and mir is dative. Fixed prepositions remain part of the verb expression: sich ärgern über + accusative; sich verlieben in + accusative.""",
"""فعل انعکاسی با ضمیری می‌آید که به فاعل برمی‌گردد. ضمیر با فاعل تغییر می‌کند: ich mich، du dich، er/sie/es sich، wir uns، ihr euch، sie/Sie sich. بسیاری از فعل‌های روزمرهٔ آلمانی انعکاسی‌اند و باید همراه ضمیر حفظ شوند: sich freuen، sich ärgern، sich erinnern، sich fühlen، sich beschweren، sich setzen، sich interessieren، sich informieren، sich verlieben.
بیشتر مثال‌های این درس ضمیر انعکاسی آکوزاتیو دارند: Ich interessiere mich für Musik. بعضی فعل‌ها وقتی مفعول آکوزاتیو دیگری دارند، ضمیر انعکاسی داتیو می‌گیرند: Ich wasche mir die Hände. در این جمله die Hände آکوزاتیو و mir داتیو است. حرف اضافهٔ ثابت نیز بخشی از ترکیب فعل است: sich ärgern über + آکوزاتیو؛ sich verlieben in + آکوزاتیو.""",
listOf("Ich freue mich auf den Urlaub. — I am looking forward to the holiday.","Wir setzen uns. — We sit down.","Er ärgert sich über den Lärm. — He is annoyed about the noise.","Ich interessiere mich für Musik. — I am interested in music."),
listOf("Ich freue mich auf den Urlaub. — مشتاق تعطیلات هستم.","Wir setzen uns. — می‌نشینیم.","Er ärgert sich über den Lärm. — از سروصدا عصبانی است.","Ich interessiere mich für Musik. — به موسیقی علاقه دارم."),
listOf("Subject","Reflexive pronoun"),listOf(listOf("ich","mich"),listOf("du","dich"),listOf("er/sie/es","sich"),listOf("wir","uns"),listOf("ihr","euch"),listOf("sie/Sie","sich"))),
sec("dieser and dative forms","dieser و شکل‌های داتیو",
"""The demonstrative determiner dieser means this/these and declines like a definite article. Nominative: dieser Park, dieses Haus, diese Stadt, diese Städte. Accusative: diesen Park, dieses Haus, diese Stadt, diese Städte. Dative: diesem Park, diesem Haus, dieser Stadt, diesen Städten. Notice the dative plural -n on the noun where possible.
After a dative preposition such as in (location), use the dative form: in diesem Park, in dieser Stadt, in diesen Städten. The demonstrative identifies a specific place or object, often contrasting it with another one.""",
"""dieser به معنی این/این‌ها است و مانند آرتیکل معرفه صرف می‌شود. نومیناتیو: dieser Park، dieses Haus، diese Stadt، diese Städte. آکوزاتیو: diesen Park، dieses Haus، diese Stadt، diese Städte. داتیو: diesem Park، diesem Haus، dieser Stadt، diesen Städten. توجه کن که در جمع داتیو، در صورت امکان به اسم n اضافه می‌شود.
پس از حرف اضافهٔ داتیوساز مانند in برای مکان، شکل داتیو می‌آید: in diesem Park، in dieser Stadt، in diesen Städten. این ضمیر به مکان یا شیء مشخصی اشاره می‌کند و گاهی آن را از گزینه‌ای دیگر متمایز می‌سازد.""",
listOf("In diesem Haus wohne ich. — I live in this house.","Wir treffen uns in dieser Stadt. — We meet in this city.","Die Kinder spielen in diesen Parks. — The children play in these parks."),
listOf("In diesem Haus wohne ich. — در این خانه زندگی می‌کنم.","Wir treffen uns in dieser Stadt. — در این شهر همدیگر را می‌بینیم.","Die Kinder spielen in diesen Parks. — بچه‌ها در این پارک‌ها بازی می‌کنند."),
listOf("Case","Masculine","Neuter","Feminine","Plural"),listOf(listOf("Nominative","dieser","dieses","diese","diese"),listOf("Accusative","diesen","dieses","diese","diese"),listOf("Dative","diesem","diesem","dieser","diesen"))),
sec("Time expressions: in + dative; während + genitive","زمان: in + داتیو؛ während + گنیتیو",
"""In can express a future interval: in einer Stunde (in one hour), in einem Monat (in one month), in zehn Tagen (in ten days). In this time pattern it takes dative. Während means during and is taught with genitive: während des Films, während der Show, während der Ferien. Genitive articles are des for masculine/neuter and der for feminine/plural. Masculine and neuter singular nouns commonly add -s or -es: des Films, des Jahres.
Do not confuse temporal in with destination in: Ich komme in einer Stunde (I will come in an hour: time, dative) versus Ich gehe in den Raum (I go into the room: destination, accusative).""",
"""in می‌تواند فاصلهٔ زمانی آینده را نشان دهد: in einer Stunde (یک ساعت دیگر)، in einem Monat (یک ماه دیگر)، in zehn Tagen (ده روز دیگر). در این الگوی زمانی داتیو می‌گیرد. während به معنی «در طولِ» است و در این درس با گنیتیو می‌آید: während des Films، während der Show، während der Ferien. آرتیکل گنیتیو برای مذکر و خنثی des و برای مؤنث و جمع der است. اسم مذکر و خنثی مفرد معمولاً -s یا -es می‌گیرد: des Films، des Jahres.
in زمانی را با in مقصد اشتباه نکن: Ich komme in einer Stunde یعنی یک ساعت دیگر می‌آیم (زمان، داتیو)؛ اما Ich gehe in den Raum یعنی وارد اتاق می‌شوم (مقصد، آکوزاتیو).""",
listOf("Ich bin in einer Stunde zurück. — I will be back in an hour.","Während des Films war es still. — It was quiet during the film.","Während der Ferien reisen wir. — We travel during the holidays."),
listOf("Ich bin in einer Stunde zurück. — یک ساعت دیگر برمی‌گردم.","Während des Films war es still. — در طول فیلم سکوت بود.","Während der Ferien reisen wir. — در تعطیلات سفر می‌کنیم."),
listOf("Gender","Genitive article","Example"),listOf(listOf("Masculine","des","des Films"),listOf("Neuter","des","des Jahres"),listOf("Feminine","der","der Show"),listOf("Plural","der","der Ferien"))),
sec("Verbs with prepositions; wo(r)- and da(r)-","فعل با حرف اضافه؛ ترکیب‌های wo(r)- و da(r)-",
"""Many verbs require a fixed preposition and case. Memorize the complete unit: sich beschweren über + accusative; sich ärgern über + accusative; sich verlieben in + accusative; denken an + accusative; sich interessieren für + accusative; sich freuen auf + accusative; warten auf + accusative; träumen von + dative. The English or Persian translation does not reliably tell you which German case to use.
For things, questions use wo(r)- + preposition: worüber, worauf, woran, wofür, wovon. Insert r before a vowel: wo + auf → worauf. Answers referring to things use da(r)-: darüber, darauf, daran, dafür, davon. Do not use these compounds for people: ask Über wen? and answer über ihn/sie, not worüber/ darüber.""",
"""بسیاری از فعل‌ها حرف اضافه و حالت دستوری ثابتی می‌خواهند. ترکیب کامل را حفظ کن: sich beschweren über + آکوزاتیو؛ sich ärgern über + آکوزاتیو؛ sich verlieben in + آکوزاتیو؛ denken an + آکوزاتیو؛ sich interessieren für + آکوزاتیو؛ sich freuen auf + آکوزاتیو؛ warten auf + آکوزاتیو؛ träumen von + داتیو. ترجمهٔ فارسی یا انگلیسی همیشه حالت درست آلمانی را مشخص نمی‌کند.
برای پرسش دربارهٔ اشیا از wo(r)- + حرف اضافه استفاده می‌کنیم: worüber، worauf، woran، wofür، wovon. پیش از حرف اضافه‌ای که با واکه آغاز می‌شود r می‌آید: wo + auf → worauf. در پاسخ و برای اشاره به اشیا از da(r)- استفاده می‌کنیم: darüber، darauf، daran، dafür، davon. این ترکیب‌ها برای اشخاص به‌کار نمی‌روند؛ دربارهٔ شخص بپرس Über wen? و پاسخ بده über ihn/sie.""",
listOf("Worauf wartest du? — What are you waiting for?","Ich warte darauf. — I am waiting for it.","An wen denkst du? — Who are you thinking about?","Ich denke an meinen Bruder. — I am thinking about my brother."),
listOf("Worauf wartest du? — منتظر چه چیزی هستی؟","Ich warte darauf. — منتظر آن هستم.","An wen denkst du? — به چه کسی فکر می‌کنی؟","Ich denke an meinen Bruder. — به برادرم فکر می‌کنم.")),
sec("Word formation: verbs into nouns","واژه‌سازی: تبدیل فعل به اسم",
"""German often forms nouns from verbs using suffixes. -ung commonly creates feminine nouns: wohnen → die Wohnung, senden → die Sendung. -er often creates a masculine noun for a person who performs an action: fahren → der Fahrer, gewinnen → der Gewinner, helfen → der Helfer. These nouns are capitalized and their gender should be learned with the article.
The suffix is a useful clue, not an absolute guarantee for every German word. When learning a new noun, record the article, plural and an example phrase: die Wohnung – die Wohnungen; der Fahrer – die Fahrer.""",
"""در آلمانی با پسوندها از فعل اسم ساخته می‌شود. پسوند -ung معمولاً اسم مؤنث می‌سازد: wohnen → die Wohnung، senden → die Sendung. پسوند -er اغلب اسم مذکر برای شخصی می‌سازد که کاری را انجام می‌دهد: fahren → der Fahrer، gewinnen → der Gewinner، helfen → der Helfer. این اسم‌ها با حرف بزرگ نوشته می‌شوند و باید جنس آن‌ها را همراه آرتیکل حفظ کرد.
پسوند راهنمای مفیدی است، اما برای همهٔ واژه‌ها قانون قطعی نیست. هنگام یادگیری اسم جدید، آرتیکل، جمع و یک عبارت نمونه را نیز یادداشت کن: die Wohnung – die Wohnungen؛ der Fahrer – der Fahrer.""",
listOf("wohnen → die Wohnung — to live → apartment","fahren → der Fahrer — to drive → driver","senden → die Sendung — to broadcast/send → programme/broadcast"),
listOf("wohnen → die Wohnung — زندگی کردن ← آپارتمان","fahren → der Fahrer — رانندگی کردن ← راننده","senden → die Sendung — فرستادن ← برنامه/ارسال")),
),
listOf(q("Choose the correct reflexive pronoun: Ich interessiere ___.","ضمیر انعکاسی درست را انتخاب کن: Ich interessiere ___.",listOf("dir","mich","mir","sich"),listOf("dir","mich","mir","sich"),1,"The reflexive pronoun for ich in the accusative is mich.","ضمیر انعکاسی آکوزاتیو برای ich برابر mich است."),
q("Which phrase is dative?","کدام عبارت داتیو است؟",listOf("während den Film","während des Films","während der Film","während dem Film"),listOf("während den Film","während des Films","während der Film","während dem Film"),1,"Während is taught with genitive: des Films.","während با گنیتیو می‌آید: des Films."),
q("How do you ask 'What are you waiting for?'","«منتظر چه چیزی هستی؟» را چگونه می‌پرسی؟",listOf("Auf wen wartest du?","Worauf wartest du?","Was wartest du?","Wofür wartest du?"),listOf("Auf wen wartest du?","Worauf wartest du?","Was wartest du?","Wofür wartest du?"),1,"For a thing, use worauf with warten auf.","برای شیء از worauf همراه warten auf استفاده می‌شود."),
q("Complete: in ___ Stunde.","کامل کن: in ___ Stunde.",listOf("einem","einer","einen","ein"),listOf("einem","einer","einen","ein"),1,"Stunde is feminine; dative is einer Stunde.","Stunde مؤنث است و داتیو آن einer Stunde است."),
q("Which noun-forming suffix commonly makes feminine nouns?","کدام پسوند معمولاً اسم مؤنث می‌سازد؟",listOf("-er","-ung","-ig","-lich"),listOf("-er","-ung","-ig","-lich"),1,"The suffix -ung commonly forms feminine nouns.","پسوند -ung معمولاً اسم مؤنث می‌سازد."),
qa("Choose the correct accusative reflexive pronoun for du.","ضمیر انعکاسی آکوزاتیو برای du کدام است؟",listOf("mich","dich","dir","sich"),1,"The accusative reflexive pronoun for du is dich.","ضمیر انعکاسی آکوزاتیو برای du، dich است."),
qa("Complete: Wir freuen ___ auf den Urlaub.","کامل کن: Wir freuen ___ auf den Urlaub.",listOf("uns","sich","euch","mich"),0,"Wir takes the reflexive pronoun uns.","برای wir ضمیر انعکاسی uns به‌کار می‌رود."),
qa("Which form is dative feminine after in?","پس از in برای اسم مؤنث در داتیو کدام شکل درست است؟",listOf("in diesem Stadt","in dieser Stadt","in diese Stadt","in diesen Stadt"),1,"Feminine dative of dieser is dieser.","داتیو مؤنث dieser، شکل dieser است."),
qa("Complete: Ich komme ___ einem Monat zurück.","کامل کن: Ich komme ___ einem Monat zurück.",listOf("an","in","auf","über"),1,"In + dative can express a future time interval.","in همراه داتیو می‌تواند زمان آینده را بیان کند."),
qa("Choose the correct genitive phrase after während.","عبارت گنیتیو درست پس از während را انتخاب کن.",listOf("während der Film","während des Films","während dem Film","während den Film"),1,"Während is taught with genitive: des Films.","während در این ساختار گنیتیو می‌گیرد: des Films."),
qa("Which preposition follows sich verlieben?","پس از sich verlieben کدام حرف اضافه می‌آید؟",listOf("an","über","in","von"),2,"Sich verlieben takes in + accusative.","sich verlieben با in و آکوزاتیو می‌آید."),
qa("Choose the correct question about a thing: What are you waiting for?","پرسش درست دربارهٔ یک چیز را انتخاب کن: منتظر چه چیزی هستی؟",listOf("Auf wen wartest du?","Worauf wartest du?","Was wartest du?","Wem wartest du?"),1,"For things, use wo(r)- plus the required preposition.","برای اشیا از wo(r)- به‌همراه حرف اضافهٔ لازم استفاده می‌شود."),
qa("Choose the correct answer referring to a thing.","پاسخ درست برای اشاره به یک چیز را انتخاب کن.",listOf("Ich warte auf ihm.","Darauf warte ich.","Ich warte daran.","Worauf warte ich darauf."),1,"Da(r)- compounds refer back to things, not people.","ترکیب‌های da(r)- به چیزها اشاره می‌کنند، نه اشخاص."),
qa("Which form is correct for 'during the concerts'?","شکل درست «در طول کنسرت‌ها» کدام است؟",listOf("während den Konzerte","während der Konzerte","während des Konzerte","während die Konzerte"),1,"Plural genitive uses der.","گنیتیو جمع از der استفاده می‌کند."),
qa("Choose the correct verb-preposition case.","حالت درست فعل و حرف اضافه را انتخاب کن.",listOf("warten auf + Dativ","träumen von + Dativ","sich interessieren für + Dativ","sich ärgern über + Dativ"),1,"Träumen von takes dative; the other listed combinations take accusative.","träumen von داتیو می‌گیرد؛ ترکیب‌های دیگرِ فهرست آکوزاتیو می‌گیرند."),
qa("What does sich beschweren über mean?","sich beschweren über چه معنایی دارد؟",listOf("To be interested in","To complain about","To wait for","To dream of"),1,"Sich beschweren über means to complain about.","sich beschweren über یعنی از چیزی شکایت کردن."),
qa("Choose the correct form: in ___ Haus.","شکل درست را انتخاب کن: in ___ Haus.",listOf("dieser","dieses","diesem","diesen"),2,"Location uses dative; neuter dative is diesem.","مکان داتیو می‌گیرد و داتیو خنثی diesem است."),
qa("Which word formation is correct? wohnen →","کدام اسم‌سازی درست است؟ wohnen →",listOf("der Wohner","die Wohnung","das Wohnenung","die Wohn"),1,"The suffix -ung commonly forms feminine nouns.","پسوند -ung معمولاً اسم مؤنث می‌سازد."),
qa("Choose the correct da-compound for über.","ترکیب da درست برای über را انتخاب کن.",listOf("daran","darauf","darüber","davon"),2,"Da + über becomes darüber.","da + über به darüber تبدیل می‌شود."),
qa("Choose the correct question about a person: Who are you waiting for?","پرسش درست دربارهٔ شخص را انتخاب کن: منتظر چه کسی هستی؟",listOf("Worauf wartest du?","Auf wen wartest du?","Darauf wartest du?","Wem wartest du?"),1,"For a person, use the preposition plus wen/wem, not wo-compounds.","برای شخص از حرف اضافه به‌همراه wen یا wem استفاده می‌شود، نه ترکیب wo.")
)),
Lesson(7,"Schule und Beruf","مدرسه و شغل",listOf(
sec("ohne + accusative; mit + dative","ohne + آکوزاتیو؛ mit + داتیو",
"""Prepositions determine the case of the noun phrase that follows. Ohne (without) always takes accusative; mit (with/by means of) takes dative. Masculine accusative: ohne meinen Laptop; masculine dative: mit meinem Laptop. Neuter: ohne mein Büro / mit meinem Büro. Feminine: ohne meine Familie / mit meiner Familie. Plural: ohne meine Freunde / mit meinen Freunden.
The case applies to the whole phrase, including possessive determiners and adjectives. With mit, dative plural commonly adds -n to the noun: mit meinen Freunden. Do not choose the case from the verb; memorize the preposition's government.""",
"""حروف اضافه حالت دستوری گروه اسمی بعد از خود را تعیین می‌کنند. ohne به معنی «بدون» همیشه آکوزاتیو می‌گیرد؛ mit به معنی «با/به‌وسیلهٔ» داتیو می‌گیرد. مذکر آکوزاتیو: ohne meinen Laptop؛ مذکر داتیو: mit meinem Laptop. خنثی: ohne mein Büro / mit meinem Büro. مؤنث: ohne meine Familie / mit meiner Familie. جمع: ohne meine Freunde / mit meinen Freunden.
حالت دستوری روی تمام گروه اسمی، از جمله ضمیر ملکی و صفت، اثر می‌گذارد. در جمع داتیو با mit معمولاً به اسم n اضافه می‌شود: mit meinen Freunden. حالت را از فعل حدس نزن؛ حالت موردنیاز هر حرف اضافه را حفظ کن.""",
listOf("Ohne meinen Laptop kann ich nicht arbeiten. — I cannot work without my laptop.","Ich reise mit meiner Familie. — I travel with my family.","Er kommt mit seinen Freunden. — He comes with his friends."),
listOf("Ohne meinen Laptop kann ich nicht arbeiten. — بدون لپ‌تاپم نمی‌توانم کار کنم.","Ich reise mit meiner Familie. — با خانواده‌ام سفر می‌کنم.","Er kommt mit seinen Freunden. — او با دوستانش می‌آید."),
listOf("Gender","ohne + Akk.","mit + Dat."),listOf(listOf("Masculine","meinen Laptop","meinem Laptop"),listOf("Neuter","mein Büro","meinem Büro"),listOf("Feminine","meine Familie","meiner Familie"),listOf("Plural","meine Freunde","meinen Freunden"))),
sec("Modal verbs in the Präteritum","فعل‌های مُدال در Präteritum",
"""Modal verbs describe necessity, ability, permission, intention and obligation. Their Präteritum forms are used frequently in stories and everyday speech: müssen → musste, können → konnte, dürfen → durfte, wollen → wollte, sollen → sollte. The forms are usually regular in their endings, and the singular forms often have no umlaut.
In a main clause, the modal is conjugated in position 2 and the dependent infinitive goes to the end: Ich musste gestern arbeiten. With a subordinate conjunction such as weil, the conjugated modal moves to the end after the infinitive: ..., weil ich arbeiten musste. Learn the meaning differences: müssen = have to; können = be able to; dürfen = be allowed to; wollen = want to; sollen = be supposed to.""",
"""فعل‌های مُدال ضرورت، توانایی، اجازه، قصد و وظیفه را بیان می‌کنند. شکل Präteritum آن‌ها در روایت و مکالمه زیاد استفاده می‌شود: müssen → musste، können → konnte، dürfen → durfte، wollen → wollte، sollen → sollte. پسوندهای صرف معمولاً منظم‌اند و در شکل مفرد اغلب اوملاوت حذف می‌شود.
در جملهٔ اصلی، فعل مُدال صرف‌شده در جایگاه دوم و مصدر وابسته در انتها قرار می‌گیرد: Ich musste gestern arbeiten. با حرف ربط وابسته‌ساز مانند weil، فعل مُدال صرف‌شده پس از مصدر به انتهای جمله می‌رود: ..., weil ich arbeiten musste. تفاوت معنا را حفظ کن: müssen = مجبور بودن؛ können = توانستن؛ dürfen = اجازه داشتن؛ wollen = خواستن؛ sollen = قرار بودن/وظیفه داشتن.""",
listOf("Wir mussten viel lernen. — We had to study a lot.","Sie konnte gut Klavier spielen. — She could play the piano well.","Wir durften singen. — We were allowed to sing.","Ich wollte Arzt werden. — I wanted to become a doctor."),
listOf("Wir mussten viel lernen. — مجبور بودیم زیاد درس بخوانیم.","Sie konnte gut Klavier spielen. — او می‌توانست پیانو را خوب بنوازد.","Wir durften singen. — اجازه داشتیم آواز بخوانیم.","Ich wollte Arzt werden. — می‌خواستم پزشک شوم."),
listOf("Infinitive","ich","du","wir"),listOf(listOf("müssen","musste","musstest","mussten"),listOf("können","konnte","konntest","konnten"),listOf("dürfen","durfte","durftest","durften"),listOf("wollen","wollte","wolltest","wollten"),listOf("sollen","sollte","solltest","sollten"))),
sec("deshalb, wenn and dass","deshalb، wenn و dass",
"""Deshalb means therefore/that is why. It connects a reason with its consequence. It is an adverb in a main clause, so if it comes first the conjugated verb remains in position 2 and the subject follows it: Ich bin krank, deshalb bleibe ich zu Hause.
Wenn means if or when and introduces a subordinate clause. The conjugated verb goes to the end: Wenn ich Zeit habe, komme ich. Dass means that and introduces a clause reporting a thought, opinion or fact: Ich finde, dass Deutsch interessant ist. The comma separates the clauses. If the subordinate clause comes first, the following main clause begins with its verb: Wenn es regnet, bleiben wir hier.""",
"""deshalb به معنی «بنابراین/به همین دلیل» است و دلیل را به نتیجه وصل می‌کند. این واژه در جملهٔ اصلی نقش قید دارد؛ بنابراین اگر در ابتدای جمله بیاید، فعل صرف‌شده همچنان جایگاه دوم را می‌گیرد و فاعل بعد از آن می‌آید: Ich bin krank, deshalb bleibe ich zu Hause.
wenn به معنی «اگر/وقتی که» جملهٔ وابسته می‌سازد و فعل صرف‌شده به انتهای آن می‌رود: Wenn ich Zeit habe, komme ich. dass به معنی «که» است و جمله‌ای برای بیان فکر، نظر یا واقعیت معرفی می‌کند: Ich finde, dass Deutsch interessant ist. بین جمله‌ها ویرگول می‌آید. اگر جملهٔ وابسته ابتدا بیاید، جملهٔ اصلی بعد از آن با فعل آغاز می‌شود: Wenn es regnet, bleiben wir hier.""",
listOf("Ich bin müde, deshalb gehe ich ins Bett. — I am tired, therefore I am going to bed.","Wenn ich Zeit habe, rufe ich dich an. — If I have time, I will call you.","Ich glaube, dass er heute kommt. — I think that he is coming today."),
listOf("Ich bin müde, deshalb gehe ich ins Bett. — خسته‌ام، بنابراین به رختخواب می‌روم.","Wenn ich Zeit habe, rufe ich dich an. — اگر وقت داشته باشم به تو زنگ می‌زنم.","Ich glaube, dass er heute kommt. — فکر می‌کنم امروز می‌آید."))),
listOf(q("Ohne takes which case?","ohne کدام حالت را می‌گیرد؟",listOf("Dative","Accusative","Genitive","Nominative"),listOf("داتیو","آکوزاتیو","گنیتیو","نومیناتیو"),1,"Ohne always takes accusative.","ohne همیشه آکوزاتیو می‌گیرد."),
q("Choose the correct phrase: with my mother.","عبارت درست برای «با مادرم» را انتخاب کن.",listOf("mit meine Mutter","mit meiner Mutter","mit meinen Mutter","mit meinem Mutter"),listOf("mit meine Mutter","mit meiner Mutter","mit meinen Mutter","mit meinem Mutter"),1,"Mit takes dative; feminine dative is meiner.","mit داتیو می‌گیرد و مؤنث داتیو meiner است."),
q("Präteritum of können for wir is ...","Präteritum فعل können برای wir چیست؟",listOf("konnte","konntest","konnten","konntet"),listOf("konnte","konntest","konnten","konntet"),2,"The wir form is konnten.","شکل wir برابر konnten است."),
q("Where is the verb in a wenn-clause?","فعل در جملهٔ wenn کجا قرار می‌گیرد؟",listOf("Position 2","At the end","Position 1","Before wenn"),listOf("جایگاه دوم","انتهای جمله","جایگاه اول","قبل از wenn"),1,"Wenn introduces a subordinate clause; the verb goes last.","wenn جملهٔ وابسته می‌سازد و فعل به انتها می‌رود."),
q("Complete: Ich glaube, dass er heute ___.","کامل کن: Ich glaube, dass er heute ___.",listOf("kommt","kommen","komme ich","ist kommen"),listOf("kommt","kommen","komme ich","ist kommen"),0,"The conjugated verb comes at the end of the dass-clause.","فعل صرف‌شده در انتهای جملهٔ dass می‌آید."),
qa("Choose the correct phrase with mit and a plural noun.","عبارت درست با mit و اسم جمع را انتخاب کن.",listOf("mit meinen Freunden","mit meine Freunde","mit meinen Freund","mit meiner Freunden"),0,"Mit takes dative; dative plural uses meinen and often adds -n to the noun.","mit داتیو می‌گیرد؛ در جمع داتیو معمولاً meinen و پسوند n به اسم اضافه می‌شود."),
qa("Mit takes which case?","mit کدام حالت را می‌گیرد؟",listOf("Dative","Accusative","Genitive","Nominative"),0,"Mit takes dative.","mit داتیو می‌گیرد."),
qa("Complete: ohne ___ Laptop.","کامل کن: ohne ___ Laptop.",listOf("meinem","meinen","meiner","mein"),1,"Laptop is masculine accusative after ohne: meinen.","Laptop مذکر است و پس از ohne آکوزاتیو meinen می‌گیرد."),
qa("Complete: mit ___ Freunden.","کامل کن: mit ___ Freunden.",listOf("meine","meinen","meiner","mein"),1,"Dative plural after mit uses meinen.","داتیو جمع پس از mit از meinen استفاده می‌کند."),
qa("Choose the Präteritum of müssen for wir.","گذشتهٔ Präteritum فعل müssen برای wir کدام است؟",listOf("musste","mussten","musstest","musstet"),1,"The wir form is mussten.","شکل wir برابر mussten است."),
qa("Complete: Sie ___ gestern nicht kommen. (können)","کامل کن: Sie ___ gestern nicht kommen. (können)",listOf("konnte","konnten","könntest","können"),1,"Sie plural takes konnten in Präteritum.","sie جمع در Präteritum شکل konnten می‌گیرد."),
qa("Which modal verb expresses permission?","کدام فعل مُدال اجازه را بیان می‌کند؟",listOf("müssen","dürfen","sollen","wollen"),1,"Dürfen expresses permission.","dürfen اجازه را بیان می‌کند."),
qa("Choose the correct word order with a modal in past tense.","ترتیب درست جمله با فعل مُدال در گذشته را انتخاب کن.",listOf("Ich musste arbeiten gestern.","Ich musste gestern arbeiten.","Ich arbeiten musste gestern.","Ich gestern arbeiten musste."),1,"The conjugated modal is in position 2; infinitive at the end.","فعل مُدال صرف‌شده در جایگاه دوم و مصدر در انتهای جمله است."),
qa("Deshalb introduces what relationship?","deshalb چه رابطه‌ای را بیان می‌کند؟",listOf("Reason","Consequence","Condition","Contrast"),1,"Deshalb introduces a consequence: therefore/that is why.","deshalb نتیجه را بیان می‌کند: بنابراین/به همین دلیل."),
qa("Complete: Ich bin krank, deshalb ___ ich zu Hause.","کامل کن: Ich bin krank, deshalb ___ ich zu Hause.",listOf("bleibe","ich bleibe","bleiben","blieb"),0,"After deshalb in position 1, the verb comes in position 2.","پس از deshalb در جایگاه اول، فعل در جایگاه دوم می‌آید."),
qa("Which word introduces a condition?","کدام واژه شرط را معرفی می‌کند؟",listOf("dass","wenn","deshalb","aber"),1,"Wenn introduces a conditional or temporal subordinate clause.","wenn جملهٔ وابستهٔ شرطی یا زمانی می‌سازد."),
qa("Where does the verb go in a wenn-clause?","فعل در جملهٔ wenn کجا می‌رود؟",listOf("Position 1","Position 2","At the end","After the comma only"),2,"The conjugated verb goes to the end of a wenn-clause.","فعل صرف‌شده در انتهای جملهٔ wenn قرار می‌گیرد."),
qa("What does dass introduce?","dass چه نوع جمله‌ای را معرفی می‌کند؟",listOf("A subordinate content clause","A question","A command","A comparison"),0,"Dass introduces a subordinate clause expressing content or a statement.","dass جملهٔ وابستهٔ محتوایی یا گزارشی می‌سازد."),
qa("Choose the correct sentence.","جملهٔ درست را انتخاب کن.",listOf("Ich glaube, dass er kommt.","Ich glaube, dass kommt er.","Ich glaube, dass er kommen.","Ich glaube dass, er kommt."),0,"After dass, the conjugated verb goes to the end and a comma is used.","پس از dass فعل صرف‌شده به انتها می‌رود و ویرگول لازم است."),
qa("Choose the correct Präteritum of dürfen for ich.","Präteritum درست dürfen برای ich کدام است؟",listOf("durfte","dürfte","durften","durftest"),0,"The past form is durfte; dürfte is Konjunktiv II.","گذشته durfte است؛ dürfte حالت Konjunktiv II است.")
)),
Lesson(8,"Gesundheit und Glück","سلامتی و خوشبختی",listOf(
sec("Time: bis and von ... bis","زمان: bis و von ... bis",
"""Bis means until/up to and marks an endpoint in time or space. Von ... bis means from ... to and gives both the starting point and endpoint. Time expressions often appear without an article: von Montag bis Freitag, von 9 bis 17 Uhr. When an article or preposition is required by the expression, keep its normal case.
In a main clause, a time phrase can come first; the conjugated verb still occupies position 2: Bis Freitag bleibe ich hier. Do not confuse bis with seit: seit describes a period continuing from the past until now, while bis gives a future or stated endpoint.""",
"""bis به معنی «تا» است و نقطهٔ پایانی زمان یا مکان را نشان می‌دهد. von ... bis به معنی «از ... تا» است و هم نقطهٔ شروع و هم پایان را مشخص می‌کند. عبارت‌های زمانی اغلب بدون آرتیکل می‌آیند: von Montag bis Freitag، von 9 bis 17 Uhr. اگر ساختار به آرتیکل یا حرف اضافه نیاز داشته باشد، حالت معمول آن را حفظ کن.
عبارت زمانی می‌تواند ابتدای جملهٔ اصلی بیاید؛ فعل صرف‌شده همچنان جایگاه دوم را اشغال می‌کند: Bis Freitag bleibe ich hier. bis را با seit اشتباه نکن: seit بازه‌ای را نشان می‌دهد که از گذشته تا اکنون ادامه دارد، اما bis پایان مشخصی را بیان می‌کند.""",
listOf("Ich arbeite von Montag bis Freitag. — I work from Monday to Friday.","Der Kurs dauert bis 17 Uhr. — The course lasts until 5 p.m.","Bis morgen! — See you tomorrow!"),
listOf("Ich arbeite von Montag bis Freitag. — از دوشنبه تا جمعه کار می‌کنم.","Der Kurs dauert bis 17 Uhr. — کلاس تا ساعت ۱۷ ادامه دارد.","Bis morgen! — تا فردا!")),
sec("Comparative and superlative review","مرور حالت تفضیلی و عالی",
"""The comparative is usually adjective + -er and compares two items with als: älter als, schneller als. Equality uses so ... wie: genauso groß wie. The superlative is commonly am + adjective + -(e)sten: am schönsten, am interessantesten. When an adjective is placed before a noun, it takes an adjective ending instead: der schönste Tag.
Umlaut changes occur in many short adjectives: warm → wärmer → am wärmsten; groß → größer → am größten; jung → jünger → am jüngsten. Irregular forms: gut → besser → am besten; viel → mehr → am meisten; gern → lieber → am liebsten. The superlative ending may include e for pronunciation after certain final sounds.""",
"""حالت تفضیلی معمولاً با افزودن -er ساخته می‌شود و با als دو مورد را مقایسه می‌کند: älter als، schneller als. برابری با so ... wie بیان می‌شود: genauso groß wie. حالت عالی اغلب با am + صفت + -(e)sten ساخته می‌شود: am schönsten، am interessantesten. وقتی صفت پیش از اسم بیاید، پسوند صفت می‌گیرد: der schönste Tag.
در بسیاری از صفت‌های کوتاه تغییر اوملاوت رخ می‌دهد: warm → wärmer → am wärmsten؛ groß → größer → am größten؛ jung → jünger → am jüngsten. شکل‌های بی‌قاعده: gut → besser → am besten؛ viel → mehr → am meisten؛ gern → lieber → am liebsten. برای سهولت تلفظ، در برخی پایان‌ها e به پسوند عالی اضافه می‌شود.""",
listOf("Er ist jünger als seine Schwester. — He is younger than his sister.","Sie ist genauso groß wie ich. — She is as tall as I am.","Das ist das interessanteste Buch. — That is the most interesting book."),
listOf("Er ist jünger als seine Schwester. — او از خواهرش جوان‌تر است.","Sie ist genauso groß wie ich. — او به اندازهٔ من قدبلند است.","Das ist das interessanteste Buch. — این جالب‌ترین کتاب است."),
listOf("Positive","Comparative","Superlative"),listOf(listOf("warm","wärmer","am wärmsten"),listOf("groß","größer","am größten"),listOf("jung","jünger","am jüngsten"),listOf("gut","besser","am besten"))),
sec("Konjunktiv II of sein: wäre","Konjunktiv II فعل sein: wäre",
"""Wäre is the Konjunktiv II form of sein and expresses a wish, imagined situation or preference. Forms: ich wäre, du wärst, er/sie/es wäre, wir wären, ihr wärt, sie/Sie wären. It is different from war, which is Präteritum and reports a past fact.
Use wäre gern or wäre lieber to express what someone would like: Ich wäre jetzt gern zu Hause. / Ich wäre lieber gesund. In a main clause, wäre is conjugated in position 2. A comparison: Ich war krank (I was ill: fact in the past) versus Ich wäre gern gesund (I would like to be healthy: wish).""",
"""wäre شکل Konjunktiv II فعل sein است و آرزو، موقعیت فرضی یا ترجیح را بیان می‌کند. صرف آن: ich wäre، du wärst، er/sie/es wäre، wir wären، ihr wärt، sie/Sie wären. این شکل با war که Präteritum است و واقعیتی در گذشته را گزارش می‌کند تفاوت دارد.
برای بیان خواسته از wäre gern یا wäre lieber استفاده کن: Ich wäre jetzt gern zu Hause. / Ich wäre lieber gesund. در جملهٔ اصلی، wäre صرف‌شده در جایگاه دوم می‌آید. مقایسه: Ich war krank یعنی بیمار بودم (واقعیت گذشته)، اما Ich wäre gern gesund یعنی دوست داشتم سالم باشم (آرزو).""",
listOf("Ich wäre jetzt gerne da. — I would like to be there now.","Wir wären lieber zu Hause. — We would rather be at home.","Sie wäre gern gesund. — She would like to be healthy."),
listOf("Ich wäre jetzt gerne da. — دوست داشتم الان آنجا باشم.","Wir wären lieber zu Hause. — ترجیح می‌دادیم خانه باشیم.","Sie wäre gern gesund. — او دوست دارد سالم باشد."),
listOf("Person","sein → Konjunktiv II"),listOf(listOf("ich","wäre"),listOf("du","wärst"),listOf("er/sie/es","wäre"),listOf("wir","wären"),listOf("ihr","wärt"),listOf("sie/Sie","wären"))),
sec("Adjective endings in nominative after ein","پسوند صفت در نومیناتیو پس از ein",
"""When an adjective comes before a noun, it needs an ending. In nominative after ein, the adjective carries the gender information that the article does not fully show: masculine ein schönER Tag, neuter ein schönES Land, feminine eine schönE Frau. With plural nouns there is no plural ein; use schöne Menschen or keine schönen Menschen depending on the determiner.
The ending depends on case, gender and the determiner. Do not choose it from the adjective's meaning. Compare ein interessanter Film (masculine), ein interessantes Buch (neuter), eine interessante Sendung (feminine). Intensifiers such as sehr, wirklich and richtig do not remove the adjective ending.""",
"""وقتی صفت پیش از اسم بیاید، باید پسوند بگیرد. در نومیناتیو پس از ein، صفت اطلاعات جنس را که آرتیکل به‌طور کامل نشان نمی‌دهد منتقل می‌کند: مذکر ein schönER Tag، خنثی ein schönES Land، مؤنث eine schönE Frau. برای اسم جمع، ein جمع معمولی ندارد؛ می‌گوییم schöne Menschen یا بسته به تعیین‌کننده keine schönen Menschen.
پسوند به حالت، جنس و تعیین‌کننده بستگی دارد؛ آن را از معنی صفت انتخاب نکن. مقایسه کن: ein interessanter Film (مذکر)، ein interessantes Buch (خنثی)، eine interessante Sendung (مؤنث). قیدهایی مانند sehr، wirklich و richtig پسوند صفت را حذف نمی‌کنند.""",
listOf("Das ist ein schöner Tag. — This is a beautiful day.","Das ist ein schönes Land. — This is a beautiful country.","Das ist eine nette Frau. — This is a nice woman."),
listOf("Das ist ein schöner Tag. — این روز زیبایی است.","Das ist ein schönes Land. — این کشور زیبایی است.","Das ist eine nette Frau. — این خانم مهربانی است."),
listOf("Gender","Example"),listOf(listOf("Masculine","ein schönER Tag"),listOf("Neuter","ein schönES Land"),listOf("Feminine","eine schönE Frau"),listOf("Plural","schönE Menschen")))),
listOf(q("Which phrase means 'from Monday to Friday'?","کدام عبارت یعنی «از دوشنبه تا جمعه»؟",listOf("bis Montag Freitag","von Montag bis Freitag","seit Montag zu Freitag","von Montag zu Freitag"),listOf("bis Montag Freitag","von Montag bis Freitag","seit Montag zu Freitag","von Montag zu Freitag"),1,"The fixed range is von ... bis.","ساختار بازهٔ زمانی von ... bis است."),
q("Choose the comparative of jung.","حالت تفضیلی jung را انتخاب کن.",listOf("junger","jünger","am jüngsten","jungst"),listOf("junger","jünger","am jüngsten","jungst"),1,"Jung takes an umlaut: jünger.","jung اوملاوت می‌گیرد و به jünger تبدیل می‌شود."),
q("Konjunktiv II of sein for wir is ...","Konjunktiv II فعل sein برای wir چیست؟",listOf("wäre","wärst","wären","wärt"),listOf("wäre","wärst","wären","wärt"),2,"The wir form is wären.","شکل wir برابر wären است."),
q("Complete: ein ___ Tag.","کامل کن: ein ___ Tag.",listOf("schöne","schönes","schöner","schönen"),listOf("schöne","schönes","schöner","schönen"),2,"Masculine nominative after ein uses -er.","مذکر نومیناتیو بعد از ein پسوند -er می‌گیرد."),
q("Which sentence expresses a wish, not a past fact?","کدام جمله آرزو را بیان می‌کند، نه واقعیت گذشته؟",listOf("Ich war krank.","Ich wäre gern gesund.","Ich bin krank.","Ich werde krank."),listOf("Ich war krank.","Ich wäre gern gesund.","Ich bin krank.","Ich werde krank."),1,"Wäre gern expresses a wish; war is past tense.","wäre gern آرزو را بیان می‌کند؛ war گذشته است."),
qa("Choose the correct comparative of groß.","حالت تفضیلی درست groß را انتخاب کن.",listOf("großer","größer","am größten","mehr groß"),1,"Groß takes an umlaut: größer.","groß اوملاوت می‌گیرد: größer."),
qa("Complete: genauso schön ___ du.","کامل کن: genauso schön ___ du.",listOf("als","wie","denn","so"),1,"Equality uses so ... wie.","برای برابری از so ... wie استفاده می‌شود."),
qa("Choose the Konjunktiv II of sein for ich.","Konjunktiv II فعل sein برای ich کدام است؟",listOf("war","wäre","bin","sei"),1,"The ich form is wäre.","شکل ich برابر wäre است."),
qa("Which sentence expresses a wish?","کدام جمله آرزو را بیان می‌کند؟",listOf("Ich war gern dort.","Ich wäre gern dort.","Ich bin gern dort gestern.","Ich werde gern dort."),1,"Wäre gern expresses a hypothetical wish.","wäre gern آرزوی فرضی را بیان می‌کند."),
qa("Choose the correct adjective ending: ein schön___ Tag.","پسوند صفت درست را انتخاب کن: ein schön___ Tag.",listOf("-e","-er","-es","-en"),1,"Masculine nominative after ein takes -er.","مذکر نومیناتیو پس از ein پسوند er می‌گیرد."),
qa("Complete: ein schön___ Land.","کامل کن: ein schön___ Land.",listOf("-e","-er","-es","-en"),2,"Neuter nominative after ein takes -es.","خنثی نومیناتیو پس از ein پسوند es می‌گیرد."),
qa("Complete: eine schön___ Frau.","کامل کن: eine schön___ Frau.",listOf("-e","-er","-es","-en"),0,"Feminine nominative takes -e.","مؤنث نومیناتیو پسوند e می‌گیرد."),
qa("Which form is the superlative of jung?","حالت عالی jung کدام است؟",listOf("jünger","am jüngsten","am jungsten","am jüngerer"),1,"The superlative is am jüngsten.","حالت عالی am jüngsten است."),
qa("Choose the correct time phrase for 'from Monday to Friday'.","عبارت زمانی درست برای «از دوشنبه تا جمعه» را انتخاب کن.",listOf("von Montag bis Freitag","bis Montag von Freitag","von Montag zu Freitag","seit Montag für Freitag"),0,"The pattern is von ... bis ... .","الگوی درست von ... bis ... است."),
qa("Choose the correct plural adjective phrase.","عبارت صفتی جمع درست را انتخاب کن.",listOf("schöner Menschen","schöne Menschen","schönen Menschen","schönes Menschen"),1,"Plural nominative without an indefinite article takes -e.","جمع نومیناتیو بدون آرتیکل نامعین پسوند e می‌گیرد.")
)),
Lesson(9,"Freie Zeit","اوقات فراغت",listOf(
sec("dann and main-clause word order","dann و ترتیب جملهٔ اصلی",
"""Dann means then/after that and links events in sequence. It is an adverb, not a subordinating conjunction. When dann is placed first, it occupies position 1 and the conjugated verb must come in position 2; the subject follows the verb: Dann komme ich. / Dann sehen wir die Nachrichten. This is the same inversion used with heute, deshalb and other fronted elements.
Do not place the verb at the end after dann. Compare dann with wenn: dann is an adverb in a main clause; wenn introduces a subordinate clause and sends the conjugated verb to the end.""",
"""dann به معنی «سپس/بعد از آن» است و رویدادها را به ترتیب به هم وصل می‌کند. این واژه قید است، نه حرف ربط وابسته‌ساز. وقتی dann در ابتدای جمله بیاید، جایگاه اول را می‌گیرد و فعل صرف‌شده باید در جایگاه دوم قرار بگیرد؛ فاعل پس از فعل می‌آید: Dann komme ich. / Dann sehen wir die Nachrichten. این همان وارونگی ترتیب با heute، deshalb و عناصر آغازین دیگر است.
پس از dann فعل را به انتهای جمله نفرست. تفاوت آن با wenn را به خاطر بسپار: dann قید جملهٔ اصلی است؛ wenn جملهٔ وابسته می‌سازد و فعل را به انتها می‌برد.""",
listOf("Ich rufe dich an. Dann komme ich. — I will call you. Then I will come.","Dann sehen wir die Nachrichten. — Then we watch the news."),
listOf("Ich rufe dich an. Dann komme ich. — به تو زنگ می‌زنم و بعد می‌آیم.","Dann sehen wir die Nachrichten. — سپس اخبار را می‌بینیم.")),
sec("Adjective endings in accusative after ein","پسوند صفت در آکوزاتیو پس از ein",
"""In accusative, masculine adjectives after ein take -en because the article einen already marks the case: einen spannendEN Krimi. Neuter keeps -es: ein spannendES Buch. Feminine uses -e: eine lustigE Show. Plural without an indefinite article commonly uses -e: interessante Filme. The key contrast is masculine nominative ein spannender Krimi versus masculine accusative einen spannenden Krimi.
First identify the object (accusative), then its gender, then the determiner. The ending follows that combination. The adjective itself does not change according to whether the object is animate or inanimate.""",
"""در آکوزاتیو، صفت مذکر پس از ein پسوند -en می‌گیرد، چون آرتیکل einen حالت را نشان می‌دهد: einen spannendEN Krimi. خنثی پسوند -es را حفظ می‌کند: ein spannendES Buch. مؤنث از -e استفاده می‌کند: eine lustigE Show. جمع بدون آرتیکل نامعین معمولاً -e می‌گیرد: interessante Filme. تفاوت مهم: نومیناتیو مذکر ein spannender Krimi در برابر آکوزاتیو مذکر einen spannenden Krimi.
ابتدا مفعول بودن (آکوزاتیو)، سپس جنس و بعد تعیین‌کننده را مشخص کن. پسوند صفت به جاندار یا بی‌جان بودن مفعول بستگی ندارد.""",
listOf("Ich sehe einen spannenden Film. — I am watching an exciting film.","Sie liest ein interessantes Buch. — She is reading an interesting book.","Wir schauen eine lustige Show. — We are watching a funny show."),
listOf("Ich sehe einen spannenden Film. — یک فیلم هیجان‌انگیز می‌بینم.","Sie liest ein interessantes Buch. — او یک کتاب جالب می‌خواند.","Wir schauen eine lustige Show. — یک برنامهٔ خنده‌دار تماشا می‌کنیم."),
listOf("Gender","Accusative example"),listOf(listOf("Masculine","einen spannendEN Krimi"),listOf("Neuter","ein spannendES Buch"),listOf("Feminine","eine lustigE Show"),listOf("Plural","interessantE Filme"))),
sec("Adjective endings in dative after ein","پسوند صفت در داتیو پس از ein",
"""In the dative patterns taught here, the adjective ending is -en for masculine, neuter, feminine and plural: mit einem kleinEN Koffer, mit einem tollEN Smartphone, mit einer gutEN Kamera, mit neuEN Schuhen. The article carries the dative form (einem/einer); the adjective takes -en.
Dative plural nouns commonly add -n if they do not already end in -n or -s: mit neuen Schuhen, mit alten Freunden. The dative is often used after prepositions such as mit, aus, von and zu, and for the recipient of certain verbs.""",
"""در الگوهای داتیو این درس، صفت برای مذکر، خنثی، مؤنث و جمع پسوند -en می‌گیرد: mit einem kleinEN Koffer، mit einem tollEN Smartphone، mit einer gutEN Kamera، mit neuEN Schuhen. آرتیکل شکل داتیو را نشان می‌دهد (einem/einer) و صفت -en می‌گیرد.
اسم جمع داتیو معمولاً در صورتی که از قبل به n یا s ختم نشده باشد، n اضافه می‌گیرد: mit neuen Schuhen، mit alten Freunden. داتیو اغلب پس از حروف اضافهٔ mit، aus، von و zu و نیز برای دریافت‌کنندهٔ برخی فعل‌ها استفاده می‌شود.""",
listOf("Mit einem kleinen Koffer reise ich. — I travel with a small suitcase.","Sie fotografiert mit einer guten Kamera. — She takes photos with a good camera.","Er kommt mit neuen Schuhen. — He comes with new shoes."),
listOf("Mit einem kleinen Koffer reise ich. — با یک چمدان کوچک سفر می‌کنم.","Sie fotografiert mit einer guten Kamera. — او با دوربین خوبی عکس می‌گیرد.","Er kommt mit neuen Schuhen. — او با کفش‌های جدید می‌آید."),
listOf("Gender","Dative example"),listOf(listOf("Masculine","einem kleinEN Koffer"),listOf("Neuter","einem tollEN Smartphone"),listOf("Feminine","einer gutEN Kamera"),listOf("Plural","mit neuEN Schuhen"))),
sec("Verbs with dative and accusative objects","فعل‌های دارای مفعول داتیو و آکوزاتیو",
"""Some verbs take two objects: a recipient (dative, WEM? = to whom?) and a thing (accusative, WAS? = what?). Common verbs include schenken (give as a present), geben (give), zeigen (show), kaufen (buy for someone) and schicken (send). A common noun pattern is dative recipient before accusative thing: Ich schenke meiner Mutter eine Kamera.
When both objects are pronouns, the accusative pronoun usually comes before the dative pronoun: Ich schenke es ihr. When one object is a pronoun and the other a noun, the pronoun commonly comes first: Ich schenke ihm ein Buch; Ich schenke es meiner Mutter. Identify the case before worrying about order.""",
"""بعض فعل‌ها دو مفعول می‌گیرند: دریافت‌کننده (داتیو، WEM? = به چه کسی؟) و شیء (آکوزاتیو، WAS? = چه چیزی؟). فعل‌های رایج شامل schenken (هدیه دادن)، geben (دادن)، zeigen (نشان دادن)، kaufen (برای کسی خریدن) و schicken (فرستادن) هستند. الگوی رایج با دو گروه اسمی این است که دریافت‌کنندهٔ داتیو پیش از شیء آکوزاتیو می‌آید: Ich schenke meiner Mutter eine Kamera.
وقتی هر دو مفعول ضمیر باشند، معمولاً ضمیر آکوزاتیو پیش از ضمیر داتیو می‌آید: Ich schenke es ihr. وقتی یکی ضمیر و دیگری اسم باشد، معمولاً ضمیر زودتر می‌آید: Ich schenke ihm ein Buch؛ Ich schenke es meiner Mutter. پیش از بررسی ترتیب، حالت هر مفعول را تشخیص بده.""",
listOf("Ich schenke meinem Vater einen Laptop. — I give my father a laptop.","Ich kaufe meiner Mutter eine Kamera. — I buy my mother a camera.","Ich zeige meinen Kindern die Stadt. — I show my children the city.","Ich schenke es ihr. — I give it to her."),
listOf("Ich schenke meinem Vater einen Laptop. — به پدرم یک لپ‌تاپ هدیه می‌دهم.","Ich kaufe meiner Mutter eine Kamera. — برای مادرم یک دوربین می‌خرم.","Ich zeige meinen Kindern die Stadt. — شهر را به فرزندانم نشان می‌دهم.","Ich schenke es ihr. — آن را به او هدیه می‌دهم."),
listOf("Question","Case","Role"),listOf(listOf("Wem?","Dative","Recipient"),listOf("Was?","Accusative","Thing")))),
listOf(q("Where does the verb go after Dann at the beginning?","وقتی Dann ابتدا بیاید فعل کجا می‌آید؟",listOf("At the end","Position 2","Position 1","After the object"),listOf("انتهای جمله","جایگاه دوم","جایگاه اول","بعد از مفعول"),1,"Dann occupies position 1; the verb remains position 2.","Dann جایگاه اول را می‌گیرد و فعل در جایگاه دوم می‌ماند."),
q("Choose the masculine accusative phrase.","عبارت مذکر آکوزاتیو را انتخاب کن.",listOf("ein spannender Krimi","einen spannenden Krimi","einem spannenden Krimi","einen spannender Krimi"),listOf("ein spannender Krimi","einen spannenden Krimi","einem spannenden Krimi","einen spannender Krimi"),1,"Accusative masculine after einen takes adjective ending -en.","مذکر آکوزاتیو پس از einen پسوند -en می‌گیرد."),
q("Which dative adjective ending is used in this lesson?","در این درس صفت در داتیو چه پسوندی می‌گیرد؟",listOf("-e","-er","-es","-en"),listOf("-e","-er","-es","-en"),3,"Dative adjective endings in these patterns are -en.","پسوند صفت در این الگوهای داتیو -en است."),
q("Identify the dative object: Ich schenke meiner Mutter eine Kamera.","مفعول داتیو را مشخص کن.",listOf("Ich","meiner Mutter","eine Kamera","schenke"),listOf("Ich","meiner Mutter","eine Kamera","schenke"),1,"Meiner Mutter is the recipient, so it is dative.","meiner Mutter دریافت‌کننده است؛ بنابراین داتیو است."),
q("When both objects are pronouns, choose the usual order.","وقتی هر دو مفعول ضمیرند، ترتیب رایج را انتخاب کن.",listOf("Ich schenke ihr es.","Ich schenke es ihr.","Ich es schenke ihr.","Ich schenke es sie."),listOf("Ich schenke ihr es.","Ich schenke es ihr.","Ich es schenke ihr.","Ich schenke es sie."),1,"The accusative pronoun commonly comes before the dative pronoun.","ضمیر آکوزاتیو معمولاً پیش از ضمیر داتیو می‌آید."),
qa("When dann starts a main clause, where is the verb?","وقتی dann ابتدای جملهٔ اصلی بیاید، فعل کجا قرار می‌گیرد؟",listOf("Position 1","Position 2","At the end","After the subject always"),1,"Dann occupies position 1; the finite verb is in position 2.","dann جایگاه اول را می‌گیرد و فعل صرف‌شده در جایگاه دوم می‌آید."),
qa("Choose the correct masculine accusative adjective ending.","پسوند صفت درست در آکوزاتیو مذکر را انتخاب کن.",listOf("einen spannendER Krimi","einen spannendEN Krimi","ein spannendE Krimi","einen spannendES Krimi"),1,"Masculine accusative after einen takes adjective ending -en.","مذکر آکوزاتیو پس از einen پسوند صفت en می‌گیرد."),
qa("Complete: ein spannend___ Buch.","کامل کن: ein spannend___ Buch.",listOf("-e","-er","-es","-en"),2,"Neuter accusative after ein takes -es.","خنثی آکوزاتیو پس از ein پسوند es می‌گیرد."),
qa("Complete: eine lustig___ Show.","کامل کن: eine lustig___ Show.",listOf("-e","-er","-es","-en"),0,"Feminine accusative takes -e.","مؤنث آکوزاتیو پسوند e می‌گیرد."),
qa("Choose the dative phrase.","عبارت داتیو را انتخاب کن.",listOf("mit einen kleinen Koffer","mit einem kleinen Koffer","mit ein kleiner Koffer","mit eines kleinen Koffer"),1,"Mit takes dative; adjective ending is -en.","mit داتیو می‌گیرد و پسوند صفت en است."),
qa("Complete: mit einer gut___ Kamera.","کامل کن: mit einer gut___ Kamera.",listOf("-e","-er","-es","-en"),3,"Dative adjective endings after an article are -en.","پسوند صفت در داتیو پس از آرتیکل en است."),
qa("Choose the correct dative plural phrase.","عبارت داتیو جمع درست را انتخاب کن.",listOf("mit neue Schuhe","mit neuen Schuhen","mit neuer Schuhe","mit neuen Schuh"),1,"Dative plural uses -en on the adjective and often -n on the noun.","داتیو جمع پسوند en برای صفت و معمولاً n برای اسم می‌گیرد."),
qa("In Ich schenke meiner Mutter ein Buch, what is meiner Mutter?","در جملهٔ Ich schenke meiner Mutter ein Buch، عبارت meiner Mutter چیست؟",listOf("Nominative subject","Dative recipient","Accusative object","Genitive"),1,"The recipient is dative and answers Wem?","گیرنده داتیو است و به پرسش Wem? پاسخ می‌دهد."),
qa("In the same sentence, what is ein Buch?","در همان جمله، ein Buch چه نقشی دارد؟",listOf("Dative recipient","Accusative thing given","Nominative subject","Genitive"),1,"The thing given is the accusative object.","چیزی که داده می‌شود مفعول آکوزاتیو است."),
qa("Choose the correct pronoun order: I give it to her.","ترتیب درست ضمیرها را انتخاب کن: آن را به او می‌دهم.",listOf("Ich schenke ihr es.","Ich schenke es ihr.","Ich ihr schenke es.","Ich schenke sie ihm."),1,"When both objects are pronouns, accusative usually comes before dative.","وقتی هر دو مفعول ضمیر باشند، معمولاً آکوزاتیو پیش از داتیو می‌آید."),
qa("Which question identifies the recipient?","کدام پرسش گیرنده را مشخص می‌کند؟",listOf("Was?","Wen?","Wem?","Wo?"),2,"Wem asks for the dative recipient.","Wem گیرندهٔ داتیو را مشخص می‌کند."),
qa("Choose the correct sentence with dann.","جملهٔ درست با dann را انتخاب کن.",listOf("Dann ich komme.","Dann komme ich.","Dann komme mich.","Dann kommen ich."),1,"The finite verb follows dann immediately in position 2.","فعل صرف‌شده بلافاصله پس از dann در جایگاه دوم می‌آید."),
qa("Complete: Ich kaufe ___ Mutter eine Kamera.","کامل کن: Ich kaufe ___ Mutter eine Kamera.",listOf("meine","meiner","meinen","mein"),1,"The person receiving/buying for is dative feminine: meiner Mutter.","شخص دریافت‌کننده داتیو مؤنث است: meiner Mutter."),
qa("Choose the correct accusative pronoun for das Buch.","ضمیر آکوزاتیو درست برای das Buch کدام است؟",listOf("ihm","es","ihn","ihr"),1,"Das Buch is neuter, so the accusative pronoun is es.","das Buch خنثی است؛ ضمیر آکوزاتیو آن es است."),
qa("Choose the correct dative adjective ending.","پسوند صفت درست در داتیو را انتخاب کن.",listOf("mit einem kleinEN Koffer","mit einem kleinER Koffer","mit einem kleinES Koffer","mit einem kleinE Koffer"),0,"Dative adjective endings in this pattern are -en.","پسوند صفت در این الگوی داتیو en است.")
)),
Lesson(10,"So macht es Spaß!","این‌طوری لذت‌بخش است!",listOf(
sec("aus + dative: material and origin","aus + داتیو: جنس و مبدأ",
"""Aus takes dative. It can describe the material something is made of or the place someone comes from. Material: aus Holz, aus Papier, aus Glas, aus Plastik, aus Wolle. Origin: aus Italien, aus der Schule, aus dem Haus. The article changes according to dative: aus dem Haus, aus der Stadt, aus den Bergen.
Do not confuse aus with von. Aus often means from inside a place or origin/country; von often marks a source, person, activity or point: vom Friseur, von der Arbeit. Both take dative in these patterns.""",
"""aus داتیو می‌گیرد. این حرف اضافه می‌تواند جنسِ ساخته‌شدن چیزی یا محل مبدأ شخص را نشان دهد. جنس: aus Holz، aus Papier، aus Glas، aus Plastik، aus Wolle. مبدأ: aus Italien، aus der Schule، aus dem Haus. آرتیکل مطابق داتیو تغییر می‌کند: aus dem Haus، aus der Stadt، aus den Bergen.
aus را با von اشتباه نکن. aus اغلب خروج از داخل مکان یا مبدأ/کشور را نشان می‌دهد؛ von بیشتر منبع، شخص، فعالیت یا نقطه را بیان می‌کند: vom Friseur، von der Arbeit. هر دو در این الگوها داتیو می‌گیرند.""",
listOf("Der Stuhl ist aus Holz. — The chair is made of wood.","Der Ball ist aus Plastik. — The ball is made of plastic.","Er kommt aus Italien. — He comes from Italy."),
listOf("Der Stuhl ist aus Holz. — صندلی از چوب ساخته شده است.","Der Ball ist aus Plastik. — توپ از پلاستیک است.","Er kommt aus Italien. — او اهل ایتالیاست.")),
sec("über + accusative: about a topic","über + آکوزاتیو: دربارهٔ یک موضوع",
"""When über means about/concerning a topic, it takes accusative. The case is visible in masculine phrases: über den Freund, über meinen Freund. Neuter: über das Leben; feminine: über die Stadt; plural: über die Städte. This is a fixed prepositional pattern and should be learned with the meaning.
Über can also be a two-way preposition for physical location (above/over), where dative/accusative depends on WO/WOHIN. In this lesson's meaning “about a subject”, use accusative regardless of physical movement.""",
"""وقتی über به معنی «دربارهٔ» یک موضوع باشد، آکوزاتیو می‌گیرد. حالت در عبارت مذکر مشخص است: über den Freund، über meinen Freund. خنثی: über das Leben؛ مؤنث: über die Stadt؛ جمع: über die Städte. این یک الگوی ثابت حرف اضافه‌ای است و باید همراه معنی حفظ شود.
über همچنین می‌تواند حرف اضافهٔ دوحالته برای مکان فیزیکی به معنی «بالای/روی» باشد؛ در آن کاربرد انتخاب داتیو یا آکوزاتیو به WO/WOHIN بستگی دارد. اما در معنی «دربارهٔ موضوع»، صرف‌نظر از حرکت فیزیکی، آکوزاتیو به‌کار می‌رود.""",
listOf("Ein Buch über meinen Freund. — A book about my friend.","Wir sprechen über das Leben. — We are talking about life.","Ein Artikel über die Stadt. — An article about the city."),
listOf("Ein Buch über meinen Freund. — کتابی دربارهٔ دوستم.","Wir sprechen über das Leben. — دربارهٔ زندگی صحبت می‌کنیم.","Ein Artikel über die Stadt. — مقاله‌ای دربارهٔ شهر.")),
sec("Genitive possession and association","گنیتیو برای مالکیت و ارتباط",
"""Genitive expresses possession or association and often corresponds to of or apostrophe-s in English. Articles: masculine des, neuter des, feminine der, plural der. Masculine and neuter singular nouns usually add -s or -es: des Monats, des Jahres, des T-Shirts, des Geldes. Feminine and plural nouns do not add this genitive ending.
The genitive phrase often follows the noun it describes: die Farbe des T-Shirts (the colour of the T-shirt), der Mitarbeiter des Monats (employee of the month). Recognize the article first, then check whether the masculine/neuter noun needs -s or -es.""",
"""گنیتیو مالکیت یا ارتباط را بیان می‌کند و اغلب معادل of یا 's در انگلیسی است. آرتیکل‌ها: مذکر des، خنثی des، مؤنث der، جمع der. اسم مذکر و خنثی مفرد معمولاً -s یا -es می‌گیرد: des Monats، des Jahres، des T-Shirts، des Geldes. اسم مؤنث و جمع این پسوند گنیتیو را نمی‌گیرند.
گروه گنیتیو اغلب پس از اسمی می‌آید که آن را توصیف می‌کند: die Farbe des T-Shirts (رنگ تی‌شرت)، der Mitarbeiter des Monats (کارمند ماه). ابتدا آرتیکل را تشخیص بده و سپس بررسی کن اسم مذکر یا خنثی به -s یا -es نیاز دارد.""",
listOf("Die Farbe des T-Shirts ist schön. — The colour of the T-shirt is nice.","Der Mitarbeiter des Monats. — Employee of the month.","Die Gewinnerin der Show. — The female winner of the show."),
listOf("Die Farbe des T-Shirts ist schön. — رنگ تی‌شرت زیباست.","Der Mitarbeiter des Monats. — کارمند ماه.","Die Gewinnerin der Show. — برندهٔ زن برنامه." ),
listOf("Gender/number","Genitive article","Example"),listOf(listOf("Masculine","des","des Monats"),listOf("Neuter","des","des Jahres"),listOf("Feminine","der","der Show"),listOf("Plural","der","der Schuhe"))),
sec("Adjective endings with definite articles","پسوند صفت با آرتیکل معرفه",
"""With a definite article, adjective endings are mostly -e in nominative singular and -en in many other forms. Nominative: der schwarze Mantel, das neue Buch, die schwarze Jacke, die neuen Schuhe. Accusative: den schwarzen Mantel, das neue Buch, die schwarze Jacke, die neuen Schuhe. Dative: dem schwarzen Mantel, dem neuen Buch, der schwarzen Jacke, den neuen Schuhen.
A practical method: identify the case, gender and number; inspect the article; then apply the adjective ending. In masculine accusative, the article den clearly marks the case and the adjective takes -en. In dative all genders take -en, and dative plural noun commonly adds -n.""",
"""با آرتیکل معرفه، پسوند صفت در نومیناتیو مفرد اغلب -e و در بسیاری از حالت‌های دیگر -en است. نومیناتیو: der schwarze Mantel، das neue Buch، die schwarze Jacke، die neuen Schuhe. آکوزاتیو: den schwarzen Mantel، das neue Buch، die schwarze Jacke، die neuen Schuhe. داتیو: dem schwarzen Mantel، dem neuen Buch، der schwarzen Jacke، den neuen Schuhen.
روش کاربردی: حالت، جنس و تعداد را مشخص کن؛ آرتیکل را بررسی کن؛ سپس پسوند صفت را انتخاب کن. در مذکر آکوزاتیو، آرتیکل den حالت را مشخص می‌کند و صفت -en می‌گیرد. در داتیو همهٔ جنس‌ها -en می‌گیرند و اسم جمع داتیو معمولاً n اضافه می‌کند.""",
listOf("Der schwarze Mantel ist teuer. — The black coat is expensive.","Ich kaufe den schwarzen Mantel. — I am buying the black coat.","Mit dem neuen Buch lerne ich. — I study with the new book."),
listOf("Der schwarze Mantel ist teuer. — پالتوی سیاه گران است.","Ich kaufe den schwarzen Mantel. — پالتوی سیاه را می‌خرم.","Mit dem neuen Buch lerne ich. — با کتاب جدید درس می‌خوانم."),
listOf("Case","Masculine","Neuter","Feminine","Plural"),listOf(listOf("Nominative","der schwarze","das neue","die schwarze","die neuen"),listOf("Accusative","den schwarzen","das neue","die schwarze","die neuen"),listOf("Dative","dem schwarzen","dem neuen","der schwarzen","den neuen"))),
sec("lassen: having something done","lassen: سپردن انجام کار به دیگری",
"""Lassen can mean to let/allow someone to do something or to have/get something done by someone else. In this lesson it is practised in the causative service sense: Ich lasse meine Uhr reparieren (I am having my watch repaired). Present forms: ich lasse, du lässt, er/sie/es lässt, wir lassen, ihr lasst, sie/Sie lassen.
Structure: subject + conjugated lassen + object + infinitive at the end. The second verb remains an infinitive, not a participle: Wir lassen das Auto waschen. Do not write *gewaschen after lassen in this construction. Context determines whether lassen means allow or arrange for a service.""",
"""lassen می‌تواند به معنی اجازه دادن به کسی برای انجام کاری یا سپردن انجام کاری به شخص دیگر باشد. در این درس بیشتر کاربرد سببی و خدماتی تمرین می‌شود: Ich lasse meine Uhr reparieren یعنی «ساعتم را برای تعمیر می‌دهم». صرف زمان حال: ich lasse، du lässt، er/sie/es lässt، wir lassen، ihr lasst، sie/Sie lassen.
ساختار: فاعل + lassen صرف‌شده + مفعول + مصدر در انتها. فعل دوم مصدر باقی می‌ماند، نه Partizip II: Wir lassen das Auto waschen. در این ساختار بعد از lassen ننویس *gewaschen. بافت جمله مشخص می‌کند که lassen اجازه دادن است یا سپردن انجام خدمات.""",
listOf("Ich lasse meine Uhr reparieren. — I am having my watch repaired.","Wir lassen das Auto waschen. — We are having the car washed.","Sie lässt die Wohnung putzen. — She is having the apartment cleaned."),
listOf("Ich lasse meine Uhr reparieren. — ساعتم را برای تعمیر می‌دهم.","Wir lassen das Auto waschen. — ماشین را برای شست‌وشو می‌دهیم.","Sie lässt die Wohnung putzen. — او خانه را برای نظافت می‌دهد."),
listOf("Person","lassen"),listOf(listOf("ich","lasse"),listOf("du","lässt"),listOf("er/sie/es","lässt"),listOf("wir","lassen"),listOf("ihr","lasst"),listOf("sie/Sie","lassen")))),
listOf(q("Aus takes which case?","aus کدام حالت را می‌گیرد؟",listOf("Accusative","Dative","Genitive","Nominative"),listOf("آکوزاتیو","داتیو","گنیتیو","نومیناتیو"),1,"Aus takes dative.","aus داتیو می‌گیرد."),
q("Über meaning 'about' takes ...","über در معنی «دربارهٔ» چه حالتی می‌گیرد؟",listOf("Dative","Accusative","Genitive","No case"),listOf("داتیو","آکوزاتیو","گنیتیو","بدون حالت"),1,"Über meaning about takes accusative.","über در معنی دربارهٔ آکوزاتیو می‌گیرد."),
q("Choose the genitive phrase: of the year.","عبارت گنیتیو «سال» را انتخاب کن.",listOf("dem Jahr","den Jahr","des Jahres","der Jahr"),listOf("dem Jahr","den Jahr","des Jahres","der Jahr"),2,"Neuter genitive uses des and the noun ending -es here.","خنثی گنیتیو des می‌گیرد و اینجا اسم -es می‌گیرد."),
q("Complete: Wir lassen das Auto ___.","کامل کن: Wir lassen das Auto ___.",listOf("gewaschen","waschen","wäscht","gewascht"),listOf("gewaschen","waschen","wäscht","gewascht"),1,"The second verb after causative lassen remains infinitive.","فعل دوم پس از lassen سببی به شکل مصدر می‌ماند."),
q("Choose the dative plural phrase.","عبارت داتیو جمع را انتخاب کن.",listOf("mit den neuen Schuhe","mit den neuen Schuhen","mit die neuen Schuhen","mit dem neuen Schuhen"),listOf("mit den neuen Schuhe","mit den neuen Schuhen","mit die neuen Schuhen","mit dem neuen Schuhen"),1,"Dative plural uses den and usually adds -n to the noun.","داتیو جمع از den استفاده می‌کند و معمولاً به اسم n اضافه می‌شود."),
qa("Which case follows aus?","پس از aus کدام حالت می‌آید؟",listOf("Accusative","Dative","Genitive","Nominative"),1,"Aus takes dative.","aus داتیو می‌گیرد."),
qa("Choose the correct material phrase.","عبارت درست برای جنس را انتخاب کن.",listOf("aus Holz","aus Holzes","aus den Holz","aus das Holz"),0,"Material is expressed with aus + dative; Holz is uncountable here.","جنس با aus و داتیو بیان می‌شود؛ Holz در اینجا بدون آرتیکل آمده است."),
qa("Complete: ein Artikel über ___ Stadt.","کامل کن: ein Artikel über ___ Stadt.",listOf("der","die","dem","den"),1,"Über meaning about takes accusative; feminine is die Stadt.","über به معنی دربارهٔ آکوزاتیو می‌گیرد؛ مؤنث die Stadt است."),
qa("Choose the correct genitive masculine form.","شکل گنیتیو مذکر درست را انتخاب کن.",listOf("des Mann","dem Mann","des Mannes","den Mann"),2,"Masculine genitive uses des and usually -s/-es on the noun.","گنیتیو مذکر des و معمولاً پسوند s یا es برای اسم می‌گیرد."),
qa("Complete: die Farbe ___ T-Shirts.","کامل کن: die Farbe ___ T-Shirts.",listOf("der","des","dem","den"),1,"T-Shirt is neuter genitive: des T-Shirts.","T-Shirt خنثی است و گنیتیو آن des T-Shirts است."),
qa("Choose the correct adjective phrase: der ___ Mantel.","عبارت صفتی درست را انتخاب کن: der ___ Mantel.",listOf("schwarze","schwarzen","schwarzer","schwarzes"),0,"With a definite article in nominative masculine, use -e.","با آرتیکل معرفه در نومیناتیو مذکر، پسوند e می‌آید."),
qa("Complete: mit dem neu___ Buch.","کامل کن: mit dem neu___ Buch.",listOf("-e","-en","-er","-es"),1,"Dative adjective ending after a definite article is -en.","پسوند صفت در داتیو پس از آرتیکل معرفه en است."),
qa("Choose the correct form of lassen: Er ___ das Auto waschen.","شکل درست lassen را انتخاب کن: Er ___ das Auto waschen.",listOf("lasse","lässt","lassen","lasst"),1,"The third-person singular form is lässt.","شکل سوم‌شخص مفرد lässt است."),
qa("Where does the infinitive go with lassen?","مصدر در ساختار lassen کجا قرار می‌گیرد؟",listOf("Immediately after the subject","At the end","Before lassen","After the object but before the subject"),1,"The second verb remains an infinitive at the end.","فعل دوم به‌صورت مصدر در انتهای جمله می‌آید."),
qa("In Ich schenke meinem Vater die Uhr, identify the dative object.","در جملهٔ Ich schenke meinem Vater die Uhr، مفعول داتیو را مشخص کن.",listOf("Ich","meinem Vater","die Uhr","schenke"),1,"The recipient meinem Vater is dative.","گیرنده یعنی meinem Vater در حالت داتیو است."),
qa("Choose the correct accusative plural definite adjective phrase.","عبارت صفتی آکوزاتیو جمع با آرتیکل معرفه را انتخاب کن.",listOf("die neue Schuhe","die neuen Schuhe","den neuen Schuhe","die neuer Schuhe"),1,"Plural with a definite article uses -en in accusative.","جمع با آرتیکل معرفه در آکوزاتیو پسوند en می‌گیرد."),
qa("Which article is used in feminine genitive?","در گنیتیو مؤنث کدام آرتیکل استفاده می‌شود؟",listOf("des","dem","der","die"),2,"Feminine genitive uses der.","گنیتیو مؤنث der است."),
qa("Complete: Ich lasse meine Uhr ___.","کامل کن: Ich lasse meine Uhr ___.",listOf("repariert","reparieren","repariere","reparierst"),1,"After lassen, the second verb is infinitive.","پس از lassen فعل دوم به‌صورت مصدر می‌آید."),
qa("Choose the correct phrase: über ___ Freund.","عبارت درست را انتخاب کن: über ___ Freund.",listOf("meinem","meinen","mein","meines"),1,"Über meaning about takes accusative; masculine is meinen Freund.","über به معنی دربارهٔ آکوزاتیو می‌گیرد؛ مذکر meinen Freund است."),
qa("Which statement about genitive is correct?","کدام گزاره دربارهٔ گنیتیو درست است؟",listOf("It marks possession/association.","It always marks movement.","It is only used with people.","It replaces accusative."),0,"Genitive commonly expresses possession or association.","گنیتیو معمولاً مالکیت یا ارتباط را بیان می‌کند.")
)),
Lesson(11,"Welt im Wandel","جهان در حال تغییر",listOf(
sec("Indirect questions with W-words","پرسش‌های غیرمستقیم با کلمات پرسشی",
"""An indirect question embeds a question inside another sentence. It is often more polite or less direct. Keep the question word (was, wer, wie, wo, wann, warum) and move the conjugated verb to the end of the indirect clause. Direct: Was kostet das? Indirect: Wissen Sie, was das kostet? The introductory main clause keeps normal main-clause word order.
Use common frames: Können Sie mir sagen, ...?; Ich möchte wissen, ...; Weißt du, ...? A comma separates the introductory clause and the indirect question. In the embedded clause, the verb is final even when the direct question had verb-second order.""",
"""پرسش غیرمستقیم، یک سؤال را درون جمله‌ای دیگر قرار می‌دهد و اغلب مؤدبانه‌تر یا غیرمستقیم‌تر است. کلمهٔ پرسشی (was، wer، wie، wo، wann، warum) حفظ می‌شود و فعل صرف‌شده به انتهای جملهٔ پرسشی وابسته می‌رود. مستقیم: Was kostet das? غیرمستقیم: Wissen Sie, was das kostet? جملهٔ معرفی‌کننده ترتیب عادی جملهٔ اصلی را حفظ می‌کند.
از قالب‌های رایج استفاده کن: Können Sie mir sagen, ...?؛ Ich möchte wissen, ...؛ Weißt du, ...? بین جملهٔ معرفی‌کننده و سؤال غیرمستقیم ویرگول می‌آید. در جملهٔ وابسته فعل در انتهاست، حتی اگر در سؤال مستقیم ترتیب فعل دوم بوده باشد.""",
listOf("Was ist das? → Wissen Sie, was das ist? — What is that? → Do you know what that is?","Wie arbeitet die Bank? → Können Sie sagen, wie die Bank arbeitet? — How does the bank work? → Can you say how the bank works?"),
listOf("Was ist das? → Wissen Sie, was das ist? — آن چیست؟ ← می‌دانید آن چیست؟","Wie arbeitet die Bank? → Können Sie sagen, wie die Bank arbeitet? — بانک چگونه کار می‌کند؟ ← می‌توانید بگویید بانک چگونه کار می‌کند؟")),
sec("Yes/no indirect questions with ob","پرسش بله/خیر غیرمستقیم با ob",
"""Use ob (whether/if) when the direct question can be answered yes or no and has no W-question word. The conjugated verb goes to the end after ob: Hast du Zeit? → Ich weiß nicht, ob du Zeit hast. Ist das wichtig? → Ich weiß nicht, ob das wichtig ist.
Do not use ob for a question that already begins with was, wo, wer, wie, etc. Keep the distinction clear: ob = whether/if for yes-no questions; a W-word = the specific information requested. The same polite introductory frames can be used.""",
"""وقتی سؤال مستقیم پاسخ بله یا خیر دارد و کلمهٔ پرسشی W ندارد، از ob به معنی «آیا/که آیا» استفاده کن. فعل صرف‌شده پس از ob به انتها می‌رود: Hast du Zeit? → Ich weiß nicht, ob du Zeit hast. Ist das wichtig? → Ich weiß nicht, ob das wichtig ist.
برای سؤالی که از قبل با was، wo، wer، wie و مانند آن شروع می‌شود، از ob استفاده نکن. تفاوت را روشن نگه دار: ob برای سؤال‌های بله/خیر است؛ کلمهٔ W نوع اطلاعات موردنیاز را مشخص می‌کند. همان قالب‌های مؤدبانهٔ معرفی سؤال نیز قابل استفاده‌اند.""",
listOf("Ich weiß nicht, ob er heute kommt. — I do not know whether he is coming today.","Ich wollte fragen, ob du ein Konto hast. — I wanted to ask whether you have an account."),
listOf("Ich weiß nicht, ob er heute kommt. — نمی‌دانم آیا امروز می‌آید یا نه.","Ich wollte fragen, ob du ein Konto hast. — می‌خواستم بپرسم آیا حساب بانکی داری یا نه.")),
sec("Possessive forms dein and Ihr","ضمیرهای ملکی dein و Ihr",
"""Dein is informal singular your. Ihr with a capital I is formal your (addressing Sie). Lowercase ihr can mean her or their, so capitalization matters. The endings follow the familiar possessive determiner pattern: nominative dein Wagen, dein Haus, deine Katze, deine Freunde; accusative deinen Wagen, dein Haus, deine Katze, deine Freunde. Formal: Ihr Wagen, Ihr Haus, Ihre Katze, Ihre Freunde; accusative Ihren Wagen, Ihr Haus, Ihre Katze, Ihre Freunde.
Use dein with a friend or family member you address as du. Use Ihr when addressing someone formally as Sie. The possessive ending is determined by the noun that follows, not by the person who owns it.""",
"""dein ضمیر ملکی «مال تو» برای خطاب غیررسمی مفرد است. Ihr با I بزرگ به معنی «مال شما» در خطاب رسمی با Sie است. ihr با حرف کوچک می‌تواند به معنی «مال او» یا «مال آن‌ها» باشد؛ بنابراین بزرگی حرف اهمیت دارد. پسوندها از الگوی ضمیر ملکی پیروی می‌کنند: نومیناتیو dein Wagen، dein Haus، deine Katze، deine Freunde؛ آکوزاتیو deinen Wagen، dein Haus، deine Katze، deine Freunde. شکل رسمی: Ihr Wagen، Ihr Haus، Ihre Katze، Ihre Freunde؛ آکوزاتیو Ihren Wagen، Ihr Haus، Ihre Katze، Ihre Freunde.
با دوست یا عضو خانواده‌ای که با du خطاب می‌کنی از dein استفاده کن. هنگام خطاب رسمی با Sie از Ihr استفاده کن. پسوند ملکی را اسم بعد از آن تعیین می‌کند، نه صاحب اسم.""",
listOf("Ist das dein Wagen? — Is that your car?","Ist das Ihr Haus, Frau Müller? — Is that your house, Ms Müller?","Ich kenne ihre Freunde. — I know her/their friends."),
listOf("Ist das dein Wagen? — آیا این ماشین توست؟","Ist das Ihr Haus, Frau Müller? — آیا این خانهٔ شماست، خانم مولر؟","Ich kenne ihre Freunde. — دوستان او/آن‌ها را می‌شناسم."),
listOf("Case","Masculine","Neuter","Feminine"),listOf(listOf("Nominative","dein Wagen","dein Haus","deine Katze"),listOf("Accusative","deinen Wagen","dein Haus","deine Katze"))),
sec("Wem and wen; dative and accusative","Wem و wen؛ داتیو و آکوزاتیو",
"""Wem asks for a dative person (to whom?/for whom?) and wen asks for an accusative person (whom?). Was often asks for an accusative thing. The verb determines which case is required. Gehören always takes dative: Wem gehört der Kugelschreiber? — Meinem Freund. The dative pronouns include mir, dir, ihm, ihr, uns, euch, ihnen/Ihnen.
Do not confuse the question word with the subject. In Das Buch gehört mir, Das Buch is the nominative subject and mir is the dative complement. Learn common dative verbs such as helfen, danken, gefallen and gehören.""",
"""Wem دربارهٔ شخص در حالت داتیو می‌پرسد (به چه کسی؟/برای چه کسی؟) و wen دربارهٔ شخص در آکوزاتیو می‌پرسد (چه کسی را؟). was اغلب دربارهٔ شیء در آکوزاتیو است. فعل تعیین می‌کند کدام حالت لازم است. gehören همیشه داتیو می‌گیرد: Wem gehört der Kugelschreiber? — Meinem Freund. ضمیرهای داتیو شامل mir، dir، ihm، ihr، uns، euch، ihnen/Ihnen هستند.
کلمهٔ پرسشی را با فاعل اشتباه نگیر. در Das Buch gehört mir، عبارت Das Buch فاعل نومیناتیو و mir متمم داتیو است. فعل‌های داتیوساز رایج مانند helfen، danken، gefallen و gehören را حفظ کن.""",
listOf("Wem gehört das Buch? — Meiner Lehrerin. — Who does the book belong to? — My teacher.","Wen siehst du? — Meinen Bruder. — Whom do you see? — My brother.","Das Buch gehört mir. — The book belongs to me."),
listOf("Wem gehört das Buch? — Meiner Lehrerin. — کتاب متعلق به چه کسی است؟ — معلمم.","Wen siehst du? — Meinen Bruder. — چه کسی را می‌بینی؟ — برادرم.","Das Buch gehört mir. — کتاب متعلق به من است."),
listOf("Question","Case","Meaning"),listOf(listOf("Wem?","Dative","To whom?"),listOf("Wen?","Accusative","Whom?"),listOf("Was?","Usually accusative","What?"))),
sec("Present passive: werden + Partizip II","مجهول زمان حال: werden + Partizip II",
"""Use passive when the action or result is more important than the person doing it, or when the agent is unknown or irrelevant. Present passive = conjugated werden + Partizip II at the end. Werden forms: ich werde, du wirst, er/sie/es wird, wir werden, ihr werdet, sie/Sie werden. The participle does not change for gender; werden agrees with the new subject.
To transform active into passive: find the active accusative object; make it the passive nominative subject; conjugate werden to agree with it; put the Partizip II at the end. Active: Der Computer speichert den Text. Passive: Der Text wird gespeichert. Plural: Jemand sortiert die Briefe. → Die Briefe werden sortiert. The agent can be omitted if unimportant.""",
"""وقتی خودِ عمل یا نتیجه از انجام‌دهنده مهم‌تر است، یا انجام‌دهنده ناشناس یا بی‌اهمیت است، از مجهول استفاده می‌کنیم. مجهول زمان حال = werden صرف‌شده + Partizip II در انتها. صرف werden: ich werde، du wirst، er/sie/es wird، wir werden، ihr werdet، sie/Sie werden. Partizip با جنس تغییر نمی‌کند؛ werden با فاعل جدید هماهنگ می‌شود.
برای تبدیل معلوم به مجهول: مفعول آکوزاتیو جملهٔ معلوم را پیدا کن؛ آن را فاعل نومیناتیو مجهول کن؛ werden را مطابق فاعل جدید صرف کن؛ Partizip II را در انتها قرار بده. معلوم: Der Computer speichert den Text. مجهول: Der Text wird gespeichert. جمع: Jemand sortiert die Briefe. → Die Briefe werden sortiert. اگر انجام‌دهنده مهم نباشد می‌توان آن را حذف کرد.""",
listOf("Der Text wird gespeichert. — The text is saved.","Die Briefe werden sortiert. — The letters are sorted.","Die Post wird jetzt geleert. — The mail is being emptied now."),
listOf("Der Text wird gespeichert. — متن ذخیره می‌شود.","Die Briefe werden sortiert. — نامه‌ها مرتب می‌شوند.","Die Post wird jetzt geleert. — نامه‌ها اکنون خالی/جمع‌آوری می‌شوند."),
listOf("Subject","werden"),listOf(listOf("ich","werde"),listOf("du","wirst"),listOf("er/sie/es","wird"),listOf("wir","werden"),listOf("ihr","werdet"),listOf("sie/Sie","werden")))),
listOf(q("Which word introduces a yes/no indirect question?","کدام واژه سؤال غیرمستقیم بله/خیر را معرفی می‌کند؟",listOf("was","ob","wer","wie"),listOf("was","ob","wer","wie"),1,"Ob introduces embedded yes/no questions.","ob پرسش غیرمستقیم بله/خیر را معرفی می‌کند."),
q("Choose the correct indirect question.","سؤال غیرمستقیم درست را انتخاب کن.",listOf("Ich weiß, wo ist die Bank.","Ich weiß, wo die Bank ist.","Ich weiß, wo die Bank sein.","Ich weiß, wo ist Bank die."),listOf("Ich weiß, wo ist die Bank.","Ich weiß, wo die Bank ist.","Ich weiß, wo die Bank sein.","Ich weiß, wo ist Bank die."),1,"The conjugated verb goes to the end of the indirect question.","فعل صرف‌شده در سؤال غیرمستقیم به انتها می‌رود."),
q("Wem asks for which case?","Wem کدام حالت را می‌پرسد؟",listOf("Accusative","Dative","Genitive","Nominative"),listOf("آکوزاتیو","داتیو","گنیتیو","نومیناتیو"),1,"Wem is the dative question word.","Wem کلمهٔ پرسشی داتیو است."),
q("Complete the passive: Der Text ___ gespeichert.","مجهول را کامل کن: Der Text ___ gespeichert.",listOf("werden","wird","wirst","werdet"),listOf("werden","wird","wirst","werdet"),1,"Der Text is singular, so use wird.","Der Text مفرد است، پس از wird استفاده می‌کنیم."),
q("What happens to the active accusative object in passive?","مفعول آکوزاتیو جملهٔ معلوم در مجهول چه می‌شود؟",listOf("It disappears always","It becomes nominative subject","It becomes dative","It stays accusative"),listOf("همیشه حذف می‌شود","به فاعل نومیناتیو تبدیل می‌شود","داتیو می‌شود","آکوزاتیو باقی می‌ماند"),1,"The active accusative object becomes the passive subject.","مفعول آکوزاتیو جملهٔ معلوم به فاعل جملهٔ مجهول تبدیل می‌شود."),
qa("Choose the correct indirect yes/no question.","پرسش غیرمستقیم بله/خیر درست را انتخاب کن.",listOf("Ich weiß nicht, ob sie heute arbeitet.","Ich weiß nicht, ob arbeitet sie heute.","Ich weiß nicht, sie ob heute arbeitet.","Ich weiß nicht, ob sie arbeiten heute."),0,"Use ob for yes/no questions and put the conjugated verb at the end.","برای پرسش بله/خیر از ob استفاده کن و فعل صرف‌شده را به انتهای جمله ببر."),
qa("Which connector is used for an indirect yes/no question?","برای سؤال غیرمستقیم بله/خیر از کدام واژه استفاده می‌شود؟",listOf("wenn","dass","ob","weil"),2,"Ob introduces embedded yes/no questions.","ob سؤال غیرمستقیم بله/خیر را معرفی می‌کند."),
qa("Complete: Ich weiß nicht, ob er heute ___.","کامل کن: Ich weiß nicht, ob er heute ___.",listOf("kommt","kommen","kommt er","er kommt"),0,"After ob, the conjugated verb goes at the end.","پس از ob فعل صرف‌شده در انتهای جمله می‌آید."),
qa("Choose formal 'your' in a polite address.","ضمیر ملکی «مال شما» در خطاب رسمی را انتخاب کن.",listOf("dein","ihr","Ihr","euer"),2,"Ihr with a capital I is formal your.","Ihr با I بزرگ به معنی «مال شما» در خطاب رسمی است."),
qa("Which question asks for a dative person?","کدام کلمه دربارهٔ شخص در داتیو می‌پرسد؟",listOf("Wen?","Wem?","Wer?","Was?"),1,"Wem is the dative question word.","Wem کلمهٔ پرسشی داتیو است."),
qa("Choose the correct sentence with gehören.","جملهٔ درست با gehören را انتخاب کن.",listOf("Das Buch gehört ich.","Das Buch gehört mir.","Das Buch gehöre mich.","Das Buch gehören mir."),1,"Gehören takes dative; mir is the dative form.","gehören داتیو می‌گیرد و mir شکل داتیو است."),
qa("Complete: Wen ___ du?","کامل کن: Wen ___ du?",listOf("hilfst","siehst","gehörst","dankst"),1,"Wen asks for an accusative person; sehen takes accusative.","Wen دربارهٔ شخص آکوزاتیو می‌پرسد؛ sehen آکوزاتیو می‌گیرد."),
qa("Choose the present passive form.","شکل مجهول زمان حال را انتخاب کن.",listOf("werden + infinitive","haben + Partizip II","werden + Partizip II","sein + infinitive"),2,"Present passive is conjugated werden + Partizip II.","مجهول زمان حال با werden صرف‌شده و Partizip II ساخته می‌شود."),
qa("Complete: Die Briefe ___ sortiert.","کامل کن: Die Briefe ___ sortiert.",listOf("wird","werden","werde","wirst"),1,"Briefe is plural, so use werden.","Briefe جمع است؛ بنابراین werden به‌کار می‌رود."),
qa("Transform: Der Computer speichert den Text.","جمله را مجهول کن: Der Computer speichert den Text.",listOf("Der Text wird gespeichert.","Der Text werden gespeichert.","Den Text wird speichern.","Der Computer wird gespeichert."),0,"The accusative object becomes the passive subject.","مفعول آکوزاتیو به فاعل جملهٔ مجهول تبدیل می‌شود."),
qa("Choose the correct Partizip II of schreiben.","Partizip II درست schreiben کدام است؟",listOf("geschreibt","geschrieben","geschreibet","schreiben"),1,"The past participle is geschrieben.","Partizip II فعل schreiben برابر geschrieben است."),
qa("Complete: Ich möchte wissen, was die Bank ___.","کامل کن: Ich möchte wissen, was die Bank ___.",listOf("macht","machen","macht die Bank","gemacht"),0,"In an indirect W-question, the finite verb is last.","در سؤال غیرمستقیم W، فعل صرف‌شده در انتها قرار می‌گیرد."),
qa("Choose the correct accusative form of dein with Wagen.","شکل آکوزاتیو dein همراه Wagen را انتخاب کن.",listOf("dein Wagen","deinen Wagen","deinem Wagen","deiner Wagen"),1,"Masculine accusative is deinen Wagen.","آکوزاتیو مذکر deinen Wagen است."),
qa("Which form of werden goes with ich?","کدام شکل werden با ich می‌آید؟",listOf("wirst","wird","werde","werden"),2,"The first-person singular is werde.","اول‌شخص مفرد werde است."),
qa("Choose the correct passive plural sentence.","جملهٔ مجهول جمع درست را انتخاب کن.",listOf("Die E-Mails wird gespeichert.","Die E-Mails werden gespeichert.","Die E-Mails werdet gespeichert.","Die E-Mails werde gespeichert."),1,"Plural subject E-Mails requires werden.","فاعل جمع E-Mails به فعل werden نیاز دارد."),
qa("Choose the correct indirect question frame.","قالب درست سؤال غیرمستقیم را انتخاب کن.",listOf("Können Sie sagen, wie arbeitet die Bank?","Können Sie sagen, wie die Bank arbeitet?","Können Sie sagen, wie die Bank arbeiten?","Können Sie sagen wie, die Bank arbeitet?"),1,"The verb moves to the end of the embedded clause.","فعل به انتهای جملهٔ وابسته منتقل می‌شود."),
qa("Which word is used for 'whether' in an indirect question?","برای «آیا» در سؤال غیرمستقیم از کدام واژه استفاده می‌شود؟",listOf("ob","wenn","denn","als"),0,"Ob means whether/if in embedded yes/no questions.","ob در سؤال غیرمستقیم بله/خیر به معنی «آیا» است."),
qa("Choose the correct nominative formal possessive.","شکل نومیناتیو ملکی رسمی درست را انتخاب کن.",listOf("Ihren Wagen","Ihr Wagen","Ihrem Wagen","Ihre Wagen"),1,"Nominative masculine formal possessive is Ihr Wagen.","ملکی رسمی مذکر در نومیناتیو Ihr Wagen است."),
qa("What happens to the active subject in a basic passive sentence?","فاعل جملهٔ معلوم در جملهٔ مجهول ساده چه می‌شود؟",listOf("It always becomes dative.","It is often omitted or can be expressed with von.","It becomes accusative.","It becomes the participle."),1,"The agent is often omitted; when stated, von can introduce it.","انجام‌دهنده اغلب حذف می‌شود و در صورت ذکر می‌تواند با von بیاید."),
qa("Choose the correct passive of Jemand sortiert die Briefe.","مجهول درست Jemand sortiert die Briefe را انتخاب کن.",listOf("Die Briefe werden sortiert.","Die Briefe wird sortiert.","Jemand werden sortiert.","Die Briefe sortieren werden."),0,"Die Briefe is plural and becomes the passive subject.","Die Briefe جمع است و فاعل جملهٔ مجهول می‌شود.")
)),
Lesson(12,"Ab in den Urlaub","بزن بریم تعطیلات",listOf(
sec("an, in, auf: location and destination","an، in، auf: مکان و مقصد",
"""This lesson revises the two-way prepositions an, in and auf. Dative answers WO? (where is someone/something?) and accusative answers WOHIN? (where is someone going?). Learn common location/destination pairs: am See → an den See; im Süden → in den Süden; am Meer → ans Meer; im Ausland → ins Ausland; auf dem Land → aufs Land; in der Stadt → in die Stadt; auf der Insel → auf die Insel; in den Bergen → in die Berge.
Common contractions: an + dem = am; an + das = ans; in + dem = im; in + das = ins; auf + das = aufs. The contraction does not change the case: am See is dative, ans Meer is accusative. Some geographical names use fixed idiomatic prepositions; learn the complete expression.""",
"""این درس حروف اضافهٔ دوحالتهٔ an، in و auf را مرور می‌کند. داتیو پاسخ WO? (شخص/چیز کجاست؟) و آکوزاتیو پاسخ WOHIN? (شخص به کجا می‌رود؟) است. جفت‌های رایج مکان و مقصد را حفظ کن: am See → an den See؛ im Süden → in den Süden؛ am Meer → ans Meer؛ im Ausland → ins Ausland؛ auf dem Land → aufs Land؛ in der Stadt → in die Stadt؛ auf der Insel → auf die Insel؛ in den Bergen → in die Berge.
ترکیب‌های رایج: an + dem = am؛ an + das = ans؛ in + dem = im؛ in + das = ins؛ auf + das = aufs. کوتاه‌سازی حالت دستوری را تغییر نمی‌دهد: am See داتیو و ans Meer آکوزاتیو است. برخی نام‌های جغرافیایی حرف اضافهٔ اصطلاحی ثابتی دارند؛ کل عبارت را حفظ کن.""",
listOf("Ich bin am Meer. — I am at the sea.","Ich fahre ans Meer. — I am travelling to the sea.","Wir sind in der Stadt. — We are in the city.","Wir fahren in die Berge. — We are going to the mountains."),
listOf("Ich bin am Meer. — کنار دریا هستم.","Ich fahre ans Meer. — به کنار دریا سفر می‌کنم.","Wir sind in der Stadt. — در شهر هستیم.","Wir fahren in die Berge. — به کوهستان می‌رویم."),
listOf("WO? Dative","WOHIN? Accusative"),listOf(listOf("am See","an den See"),listOf("im Süden","in den Süden"),listOf("am Meer","ans Meer"),listOf("in der Stadt","in die Stadt"),listOf("auf dem Land","aufs Land"))),
sec("aus, von and bis zu","aus، von و bis zu",
"""These prepositions take dative in the patterns shown. Aus means from/out of, often from inside a place or from a country: aus dem Park, aus dem Haus, aus der Schule. Von means from a person, activity, workplace or source: vom Friseur, vom Training, von der Arbeit. Bis zu means as far as/up to: bis zum Park, bis zum Rathaus, bis zur Kreuzung.
Contractions: von + dem = vom; zu + dem = zum; zu + der = zur. Check the article and dative ending after the preposition. Do not confuse bis zu with bare bis, which can behave differently and often appears before a time or place without an article.""",
"""این حروف اضافه در الگوهای این درس داتیو می‌گیرند. aus به معنی «از داخل/از» است و اغلب خروج از داخل مکان یا مبدأ کشور را نشان می‌دهد: aus dem Park، aus dem Haus، aus der Schule. von برای مبدأ شخص، فعالیت، محل کار یا منبع به‌کار می‌رود: vom Friseur، vom Training، von der Arbeit. bis zu به معنی «تا/تا نزدیکیِ» است: bis zum Park، bis zum Rathaus، bis zur Kreuzung.
ترکیب‌ها: von + dem = vom؛ zu + dem = zum؛ zu + der = zur. پس از حرف اضافه آرتیکل و پسوند داتیو را بررسی کن. bis zu را با bis تنها اشتباه نگیر؛ bis تنها اغلب پیش از زمان یا مکان بدون آرتیکل می‌آید.""",
listOf("Ich komme aus dem Haus. — I am coming out of the house.","Sie kommt von der Arbeit. — She is coming from work.","Wir gehen bis zum Park. — We are going as far as the park."),
listOf("Ich komme aus dem Haus. — از خانه بیرون می‌آیم.","Sie kommt von der Arbeit. — او از محل کار می‌آید.","Wir gehen bis zum Park. — تا پارک پیاده می‌رویم.")),
sec("Fixed verb-preposition combinations","ترکیب‌های ثابت فعل و حرف اضافه",
"""A verb can require a particular preposition and case. Memorize all three parts together: träumen von + dative; sich freuen auf + accusative; warten auf + accusative; sich interessieren für + accusative; sich ärgern über + accusative; sich erinnern an + accusative; denken an + accusative. Do not translate the preposition literally from English/Persian; the German verb decides the required combination.
For example, warten auf den Bus, träumen von einem Urlaub, sich interessieren für Kultur. The preposition's case affects articles and pronouns: auf den Urlaub, von einem Tee, für einen Tag.""",
"""یک فعل ممکن است حرف اضافه و حالت دستوری مشخصی بخواهد. هر سه بخش را با هم حفظ کن: träumen von + داتیو؛ sich freuen auf + آکوزاتیو؛ warten auf + آکوزاتیو؛ sich interessieren für + آکوزاتیو؛ sich ärgern über + آکوزاتیو؛ sich erinnern an + آکوزاتیو؛ denken an + آکوزاتیو. حرف اضافه را از انگلیسی یا فارسی کلمه‌به‌کلمه ترجمه نکن؛ خود فعل آلمانی ترکیب لازم را تعیین می‌کند.
مثلاً warten auf den Bus، träumen von einem Urlaub، sich interessieren für Kultur. حالت حرف اضافه بر آرتیکل و ضمیر اثر می‌گذارد: auf den Urlaub، von einem Tee، für einen Tag.""",
listOf("Wir warten auf den Bus. — We are waiting for the bus.","Sie freuen sich auf den Urlaub. — They are looking forward to the holiday.","Er träumt von einem heißen Tee. — He dreams of a hot tea.","Ich interessiere mich für Kultur. — I am interested in culture."),
listOf("Wir warten auf den Bus. — منتظر اتوبوس هستیم.","Sie freuen sich auf den Urlaub. — مشتاق تعطیلات هستند.","Er träumt von einem heißen Tee. — او خواب یک چای داغ را می‌بیند.","Ich interessiere mich für Kultur. — به فرهنگ علاقه دارم.")),
sec("wo(r)- questions and da(r)- answers","پرسش‌های wo(r)- و پاسخ‌های da(r)-",
"""When asking about a thing with a prepositional verb, use wo(r)- plus the required preposition: wofür, worüber, worauf, woran, wovon. Insert r before a vowel-starting preposition: wo + an → woran; wo + auf → worauf; wo + über → worüber. For people, use the preposition plus wen/wem: auf wen, über wen, von wem.
In answers referring to a thing or idea, use da(r)- plus the same preposition: dafür, darüber, darauf, daran, davon. Example: Worauf freust du dich? — Auf den Urlaub. / Darauf freue ich mich. Do not use da-compounds for people: Ich warte auf ihn, not *Ich warte darauf when referring to a man.""",
"""برای پرسیدن دربارهٔ یک شیء همراه فعل و حرف اضافه، از wo(r)- و همان حرف اضافه استفاده کن: wofür، worüber، worauf، woran، wovon. پیش از حرف اضافه‌ای که با واکه شروع می‌شود r می‌آید: wo + an → woran؛ wo + auf → worauf؛ wo + über → worüber. برای اشخاص از حرف اضافه همراه wen/wem استفاده می‌کنیم: auf wen، über wen، von wem.
در پاسخ و برای اشاره به شیء یا مفهوم از da(r)- همراه همان حرف اضافه استفاده کن: dafür، darüber، darauf، daran، davon. مثال: Worauf freust du dich? — Auf den Urlaub. / Darauf freue ich mich. از ترکیب‌های da برای اشخاص استفاده نکن: Ich warte auf ihn، نه *Ich warte darauf وقتی منظور یک مرد است.""",
listOf("Wofür interessierst du dich? — What are you interested in?","Dafür interessiere ich mich. — I am interested in that.","Woran erinnerst du dich? — What do you remember?","Daran erinnere ich mich. — I remember that."),
listOf("Wofür interessierst du dich? — به چه چیزی علاقه داری؟","Dafür interessiere ich mich. — به آن علاقه دارم.","Woran erinnerst du dich? — چه چیزی را به یاد می‌آوری؟","Daran erinnere ich mich. — آن را به یاد می‌آورم.")),
sec("für + accusative: duration","für + آکوزاتیو: مدت‌زمان",
"""Für takes accusative and can express how long a planned stay or activity lasts: für einen Tag, für ein Wochenende, für eine Nacht, für zwei Wochen, für einen Monat. Masculine accusative changes the article: ein Tag → für einen Tag. Neuter remains ein Wochenende; feminine uses eine Nacht; plural has no extra article in these examples.
Do not confuse für with seit. Für describes a planned or bounded duration (Wir fahren für zwei Wochen in Urlaub); seit describes a period that began in the past and continues now (Ich wohne seit zwei Jahren hier).""",
"""für آکوزاتیو می‌گیرد و می‌تواند مدت یک اقامت یا فعالیت را نشان دهد: für einen Tag، für ein Wochenende، für eine Nacht، für zwei Wochen، für einen Monat. در مذکر آکوزاتیو آرتیکل تغییر می‌کند: ein Tag → für einen Tag. خنثی به شکل ein Wochenende می‌ماند؛ مؤنث eine Nacht است؛ و در این مثال‌ها جمع آرتیکل اضافی ندارد.
für را با seit اشتباه نکن. für مدت برنامه‌ریزی‌شده یا محدود را بیان می‌کند (Wir fahren für zwei Wochen in Urlaub)؛ seit بازه‌ای را نشان می‌دهد که در گذشته آغاز شده و هنوز ادامه دارد (Ich wohne seit zwei Jahren hier).""",
listOf("Ich bleibe für ein Wochenende. — I am staying for a weekend.","Wir fahren für zwei Wochen. — We are going away for two weeks.","Sie bleibt für eine Nacht. — She is staying for one night."),
listOf("Ich bleibe für ein Wochenende. — یک آخر هفته می‌مانم.","Wir fahren für zwei Wochen. — برای دو هفته سفر می‌کنیم.","Sie bleibt für eine Nacht. — او یک شب می‌ماند.")),
),
listOf(q("Choose the destination: to the sea.","مقصد «به دریا» را انتخاب کن.",listOf("am Meer","ans Meer","im Meer","auf dem Meer"),listOf("am Meer","ans Meer","im Meer","auf dem Meer"),1,"Destination asks WOHIN? and uses accusative: ans Meer.","مقصد پاسخ WOHIN? است و آکوزاتیو می‌گیرد: ans Meer."),
q("Which contraction means von + dem?","کدام کوتاه‌شدهٔ von + dem است؟",listOf("zum","zur","vom","am"),listOf("zum","zur","vom","am"),2,"Von + dem contracts to vom.","von + dem به vom تبدیل می‌شود."),
q("Träumen takes which preposition and case?","träumen کدام حرف اضافه و حالت را می‌گیرد؟",listOf("auf + accusative","von + dative","für + accusative","über + genitive"),listOf("auf + آکوزاتیو","von + داتیو","für + آکوزاتیو","über + گنیتیو"),1,"The fixed combination is träumen von + dative.","ترکیب ثابت träumen von + داتیو است."),
q("How do you ask 'What are you interested in?'","«به چه چیزی علاقه داری؟» را چگونه می‌پرسی؟",listOf("Wofür interessierst du dich?","Für wen interessierst du dich?","Woran interessierst du?","Was interessierst du?"),listOf("Wofür interessierst du dich?","Für wen interessierst du dich?","Woran interessierst du?","Was interessierst du?"),0,"For a thing, use wofür with sich interessieren für.","برای شیء از wofür همراه sich interessieren für استفاده می‌شود."),
q("Which phrase means 'for two weeks'?","کدام عبارت یعنی «برای دو هفته»؟",listOf("seit zwei Wochen","für zwei Wochen","von zwei Wochen","mit zwei Wochen"),listOf("seit zwei Wochen","für zwei Wochen","von zwei Wochen","mit zwei Wochen"),1,"Für expresses duration and takes accusative.","für مدت را بیان می‌کند و آکوزاتیو می‌گیرد."),
qa("Choose the correct location: at the lake.","مکان درست «کنار دریاچه» را انتخاب کن.",listOf("an den See","am See","ans See","im See"),1,"Location asks WO? and uses dative: am See.","مکان پاسخ WO? است و داتیو می‌گیرد: am See."),
qa("Choose the correct destination: to the city.","مقصد درست «به شهر» را انتخاب کن.",listOf("in der Stadt","in die Stadt","im Stadt","in dem Stadt"),1,"Destination asks WOHIN? and uses accusative.","مقصد پاسخ WOHIN? است و آکوزاتیو می‌گیرد."),
qa("Which contraction means an + das?","کدام کوتاه‌شده به معنی an + das است؟",listOf("am","ans","im","ins"),1,"An + das contracts to ans.","an + das به ans تبدیل می‌شود."),
qa("Choose the correct phrase: in the countryside (location).","عبارت درست برای «در روستا/حومه» در حالت مکان را انتخاب کن.",listOf("aufs Land","auf dem Land","auf das Land","auf den Land"),1,"Location uses dative: auf dem Land.","مکان داتیو می‌گیرد: auf dem Land."),
qa("Choose the correct origin phrase: from school.","عبارت درست «از مدرسه» را انتخاب کن.",listOf("von die Schule","aus der Schule","aus die Schule","von dem Schule"),1,"Aus der Schule uses dative feminine.","aus der Schule داتیو مؤنث می‌گیرد."),
qa("Complete: Ich komme ___ Training.","کامل کن: Ich komme ___ Training.",listOf("aus dem","vom","bis zur","an den"),1,"Von + dem contracts to vom; von is used for the source/activity.","von + dem به vom تبدیل می‌شود و برای مبدأ فعالیت به‌کار می‌رود."),
qa("Choose the correct contraction: zu + der.","کوتاه‌شدهٔ درست zu + der را انتخاب کن.",listOf("zum","zur","vom","ans"),1,"Zu + der contracts to zur.","zu + der به zur تبدیل می‌شود."),
qa("Which combination takes dative?","کدام ترکیب داتیو می‌گیرد؟",listOf("warten auf","sich freuen auf","träumen von","sich interessieren für"),2,"Träumen von takes dative.","träumen von داتیو می‌گیرد."),
qa("Complete: Wir warten ___ Bus.","کامل کن: Wir warten ___ Bus.",listOf("auf den","auf dem","von den","für dem"),0,"Warten auf takes accusative: auf den Bus.","warten auf آکوزاتیو می‌گیرد: auf den Bus."),
qa("Choose the correct da-compound for an.","ترکیب da درست برای an را انتخاب کن.",listOf("darauf","daran","darüber","davon"),1,"Da + an becomes daran.","da + an به daran تبدیل می‌شود."),
qa("Which question is correct for a person you are thinking about?","برای شخصی که به او فکر می‌کنی کدام پرسش درست است؟",listOf("Woran denkst du?","An wen denkst du?","Daran denkst du?","Wofür denkst du?"),1,"For a person, use an wen, not woran.","برای شخص از an wen استفاده می‌شود، نه woran."),
qa("Choose the correct duration: for one day.","مدت درست «برای یک روز» را انتخاب کن.",listOf("für ein Tag","für einen Tag","für einem Tag","seit einen Tag"),1,"Für takes accusative; masculine ein Tag becomes einen Tag.","für آکوزاتیو می‌گیرد؛ ein Tag مذکر به einen Tag تبدیل می‌شود."),
qa("Which sentence describes a continuing period from the past?","کدام جمله بازه‌ای را نشان می‌دهد که از گذشته تا حال ادامه دارد؟",listOf("Ich bleibe für zwei Wochen.","Ich wohne seit zwei Jahren hier.","Ich fahre ans Meer.","Ich komme vom Training."),1,"Seit describes a period that began in the past and continues now.","seit بازه‌ای را نشان می‌دهد که در گذشته آغاز شده و هنوز ادامه دارد."),
qa("Choose the correct destination contraction.","کوتاه‌شدهٔ درست برای مقصد را انتخاب کن.",listOf("Ich fahre im Meer.","Ich fahre ans Meer.","Ich bin ans Meer.","Ich fahre am Meer."),1,"Ans Meer is accusative destination; am Meer is dative location.","ans Meer مقصد آکوزاتیو است؛ am Meer مکان داتیو است."),
qa("Complete: Er träumt ___ einem Urlaub.","کامل کن: Er träumt ___ einem Urlaub.",listOf("auf","von","für","über"),1,"Träumen von takes dative.","träumen von داتیو می‌گیرد."),
qa("Choose the correct preposition for 'to the mountains'.","حرف اضافهٔ درست برای «به کوهستان» را انتخاب کن.",listOf("in den Bergen","in die Berge","im Berge","auf den Bergen"),1,"Destination uses accusative plural: in die Berge.","مقصد با آکوزاتیو جمع می‌آید: in die Berge."),
qa("Which phrase means 'up to the intersection'?","کدام عبارت یعنی «تا تقاطع»؟",listOf("bis zur Kreuzung","bis der Kreuzung","bis zu die Kreuzung","bis zum Kreuzung"),0,"Bis zu takes dative; feminine is zur Kreuzung.","bis zu داتیو می‌گیرد؛ مؤنث به‌شکل zur Kreuzung می‌آید."),
qa("Choose the correct wo(r)- form for über.","شکل درست wo(r)- برای über را انتخاب کن.",listOf("woran","worauf","worüber","wofür"),2,"Wo + über becomes worüber.","wo + über به worüber تبدیل می‌شود."),
qa("Choose the correct response: Worauf freust du dich?","پاسخ درست را انتخاب کن: Worauf freust du dich?",listOf("Darauf freue ich mich.","Daran freue ich mich.","Dafür freue ich mich.","Worauf freue ich mich."),0,"The answer referring to the holiday/thing is darauf.","برای اشاره به آن چیز از darauf استفاده می‌شود."),
qa("Choose the correct dative plural location phrase.","عبارت مکانی داتیو جمع را انتخاب کن.",listOf("in die Bergen","in den Bergen","in dem Berge","in der Bergen"),1,"Dative plural uses den Bergen.","داتیو جمع به شکل in den Bergen می‌آید.")
    )),
)

)

// Quiz banks are localized for Persian and English and sized per lesson difficulty.
