package com.ivdu.app

import android.os.Bundle
import android.app.Activity
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DeutivPersianFont = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_bold, FontWeight.Bold)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { DeutivApp() } }
}

@Composable
private fun DeutivApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("deutiv_settings", 0) }
    var dark by remember { mutableStateOf(prefs.getBoolean("dark", false)) }
    var language by remember { mutableStateOf(prefs.getString("language", "en") ?: "en") }
    var page by remember { mutableStateOf("home") }
    var lessonNo by remember { mutableIntStateOf(1) }
    val fa = language == "fa"
    BackHandler(enabled = true) {
        when (page) {
            "quiz" -> page = "lesson"
            "lesson" -> page = "lessons"
            "lessons" -> page = "levels"
            "levels", "settings" -> page = "home"
            else -> (context as? Activity)?.finish()
        }
    }
    val scheme = if (dark) darkColorScheme(primary = Color(0xFF8CB8D8), onPrimary = Color(0xFF10263A), secondary = Color(0xFF83BDB6), background = Color(0xFF111A25), surface = Color(0xFF1B2735), surfaceVariant = Color(0xFF263545), primaryContainer = Color(0xFF29445A), secondaryContainer = Color(0xFF29433F)) else lightColorScheme(primary = Color(0xFF244C72), secondary = Color(0xFF397F7A), background = Color(0xFFF5F7F8), surface = Color.White, primaryContainer = Color(0xFFE6EEF4), secondaryContainer = Color(0xFFE7F1EF))
    val baseTypography = Typography()
    fun persianStyle(style: androidx.compose.ui.text.TextStyle) = style.copy(fontFamily = DeutivPersianFont)
    val appTypography = if (fa) baseTypography.copy(
        displayLarge = persianStyle(baseTypography.displayLarge),
        displayMedium = persianStyle(baseTypography.displayMedium),
        displaySmall = persianStyle(baseTypography.displaySmall),
        headlineLarge = persianStyle(baseTypography.headlineLarge),
        headlineMedium = persianStyle(baseTypography.headlineMedium),
        headlineSmall = persianStyle(baseTypography.headlineSmall),
        titleLarge = persianStyle(baseTypography.titleLarge),
        titleMedium = persianStyle(baseTypography.titleMedium),
        titleSmall = persianStyle(baseTypography.titleSmall),
        bodyLarge = persianStyle(baseTypography.bodyLarge),
        bodyMedium = persianStyle(baseTypography.bodyMedium),
        bodySmall = persianStyle(baseTypography.bodySmall),
        labelLarge = persianStyle(baseTypography.labelLarge),
        labelMedium = persianStyle(baseTypography.labelMedium),
        labelSmall = persianStyle(baseTypography.labelSmall)
    ) else baseTypography
    MaterialTheme(colorScheme = scheme, typography = appTypography) {
        CompositionLocalProvider(
            LocalLayoutDirection provides if (fa) LayoutDirection.Rtl else LayoutDirection.Ltr,
            LocalTextStyle provides LocalTextStyle.current.copy(fontFamily = if (fa) DeutivPersianFont else FontFamily.Default)
        ) {
            Scaffold(bottomBar = {
                NavigationBar {
                    NavigationBarItem(page != "settings", { page = "home" }, icon = { Icon(Icons.Default.MenuBook, null) }, label = { Text(if (fa) "درس‌ها" else "Lessons") })
                    NavigationBarItem(page == "settings", { page = "settings" }, icon = { Icon(Icons.Default.Settings, null) }, label = { Text(if (fa) "تنظیمات" else "Settings") })
                }
            }) { inset ->
                when (page) {
                    "levels" -> LevelsScreen(fa, { page = "home" }, { page = "lessons" }, Modifier.padding(inset))
                    "lessons" -> LessonsScreen(fa, { page = "levels" }, { lessonNo = it; page = "lesson" }, Modifier.padding(inset))
                    "lesson" -> LessonScreen(courseLessons[lessonNo - 1], fa, { page = "lessons" }, { page = "quiz" }, Modifier.padding(inset))
                    "quiz" -> QuizScreen(courseLessons[lessonNo - 1], fa, { page = "lesson" }, Modifier.padding(inset))
                    "settings" -> SettingsScreen(fa, dark, { dark = it; prefs.edit().putBoolean("dark", it).apply() }, { language = it; prefs.edit().putString("language", it).apply() }, Modifier.padding(inset))
                    else -> HomeScreen(fa, { page = "levels" }, Modifier.padding(inset))
                }
            }
        }
    }
}

@Composable private fun Header(title: String, back: (() -> Unit)? = null) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
        if (back != null) IconButton(onClick = back) { Icon(Icons.AutoMirrored.Filled.ArrowBack, if (LocalLayoutDirection.current == LayoutDirection.Rtl) "بازگشت" else "Back") }
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    }
}
@Composable private fun HomeScreen(fa: Boolean, open: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Spacer(Modifier.height(8.dp))
        Text("Deutiv", fontSize = 42.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
        Text(if (fa) "گرامر آلمانی را قدم‌به‌قدم یاد بگیر." else "Build your German grammar, one step at a time.", style = MaterialTheme.typography.titleMedium)
        Card(Modifier.fillMaxWidth().clickable { open() }, shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
            Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(if (fa) "مرور گرامر" else "Grammar review", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(if (fa) "۱۲ درس کامل، مثال‌های آلمانی و آزمون‌های آفلاین" else "12 detailed lessons, German examples and offline quizzes.")
                Text(if (fa) "انتخاب سطح ←" else "Choose a level →", fontWeight = FontWeight.Bold)
            }
        }
        Text(if (fa) "از یک درس شروع کن و با تمرین پیش برو." else "Start with a lesson and learn through practice.", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
@Composable private fun LevelsScreen(fa: Boolean, back: () -> Unit, choose: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Header(if (fa) "سطح دوره" else "Course levels", back)
        Text(if (fa) "سطح زبان آلمانی را انتخاب کن" else "Choose your German level", color = MaterialTheme.colorScheme.onSurfaceVariant)
        listOf("A1", "A2", "B1", "B2", "C1", "C2").forEach { level ->
            val active = level == "A2"
            Card(Modifier.fillMaxWidth().padding(top = 10.dp).clickable(enabled = active) { choose() }, shape = RoundedCornerShape(16.dp), border = BorderStroke(1.dp, if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)) {
                Row(Modifier.padding(17.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(level, Modifier.weight(1f), fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text(if (active) { if (fa) "در دسترس" else "Available" } else { if (fa) "به‌زودی" else "Coming soon" }, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    if (active) Icon(Icons.Default.ArrowForward, null, Modifier.padding(start = 8.dp))
                }
            }
        }
    }
}
@Composable private fun LessonsScreen(fa: Boolean, back: () -> Unit, choose: (Int) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Surface(modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp), shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.primaryContainer, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
            Row(Modifier.padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = back) { Icon(Icons.AutoMirrored.Filled.ArrowBack, if (fa) "بازگشت" else "Back") }
                Column(Modifier.weight(1f)) {
                    Text("Starten Via", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Text(if (fa) "A2 · فهرست درس‌ها" else "A2 · Lessons", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }
        }
        Text(if (fa) "یک درس را انتخاب کن" else "Choose a lesson")
        courseLessons.forEach { lesson ->
            Card(Modifier.fillMaxWidth().padding(top = 9.dp).clickable { choose(lesson.number) }, shape = RoundedCornerShape(16.dp)) {
                Row(Modifier.padding(15.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("%02d".format(lesson.number), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Column(Modifier.weight(1f).padding(start = 13.dp)) {
                        Text(if (fa) "درس ${lesson.number}" else "Lesson ${lesson.number}", fontWeight = FontWeight.Bold)
                        Text(if (fa) lesson.titleFa else lesson.titleEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(if (fa) "${lesson.sections.size} بخش آموزشی · ${lesson.questions.size} سؤال" else "${lesson.sections.size} grammar sections · ${lesson.questions.size} questions", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }
                    Icon(Icons.Default.ChevronRight, null)
                }
            }
        }
    }
}
@Composable
private fun LessonParagraph(value: String, fa: Boolean, modifier: Modifier = Modifier) {
    val rulePattern = Regex("[A-Za-zÄÖÜäöüß0-9_-]+\\s*(?:→|/|↔|یا|و)\\s*[A-Za-zÄÖÜäöüß0-9_-]+(?:[،,]\\s*[A-Za-zÄÖÜäöüß0-9_-]+\\s*(?:→|/|↔)\\s*[A-Za-zÄÖÜäöüß0-9_-]+)*")
    val matches = rulePattern.findAll(value).toList()
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(7.dp)) {
        if (matches.isEmpty()) {
            Text(value, lineHeight = 29.sp, textAlign = TextAlign.Start,
                style = MaterialTheme.typography.bodyLarge.copy(fontFamily = if (fa) DeutivPersianFont else FontFamily.Default,
                    textDirection = if (fa) TextDirection.ContentOrRtl else TextDirection.ContentOrLtr))
        } else {
            var cursor = 0
            matches.forEach { match ->
                if (match.range.first > cursor) {
                    Text(value.substring(cursor, match.range.first), lineHeight = 29.sp, textAlign = TextAlign.Start,
                        style = MaterialTheme.typography.bodyLarge.copy(fontFamily = if (fa) DeutivPersianFont else FontFamily.Default,
                            textDirection = if (fa) TextDirection.ContentOrRtl else TextDirection.ContentOrLtr))
                }
                Card(shape = RoundedCornerShape(10.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))) {
                    Text(match.value, Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
                        fontFamily = FontFamily.Monospace, fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Start, style = MaterialTheme.typography.bodyMedium.copy(textDirection = TextDirection.ContentOrLtr))
                }
                cursor = match.range.last + 1
            }
            if (cursor < value.length) {
                Text(value.substring(cursor), lineHeight = 29.sp, textAlign = TextAlign.Start,
                    style = MaterialTheme.typography.bodyLarge.copy(fontFamily = if (fa) DeutivPersianFont else FontFamily.Default,
                        textDirection = if (fa) TextDirection.ContentOrRtl else TextDirection.ContentOrLtr))
            }
        }
    }
}
private data class GrammarFrame(val formula: String, val fa: String, val en: String)

private fun grammarFrame(title: String): GrammarFrame? {
    val t = title.lowercase()
    return when {
        "dative pronouns" in t -> GrammarFrame("فاعل + فعل داتیوساز + متمم Dativ", "فعل‌هایی مانند helfen و danken شخص دریافت‌کننده را در داتیو می‌آورند.", "Dative verbs assign the recipient to the dative case.")
        "perfekt" in t -> GrammarFrame("فاعل + haben / sein (صرف‌شده) + ... + Partizip II", "فعل کمکی در جایگاه دوم و Partizip II در انتهای جمله قرار می‌گیرد.", "The auxiliary is in position 2; Partizip II goes at the end.")
        "separable verbs" in t -> GrammarFrame("فاعل + بنِ صرف‌شده + ... + پیشوند", "در جملهٔ اصلی پیشوند جدا می‌شود؛ با فعل مُدال، مصدر کامل در انتها می‌آید.", "The prefix moves to the end of a main clause; after a modal, keep the infinitive together.")
        "weil-clauses" in t -> GrammarFrame("جملهٔ اصلی, weil + فاعل + ... + فعل صرف‌شده", "در جملهٔ وابسته با weil، فعل صرف‌شده به انتهای همان جمله می‌رود.", "A weil-clause sends its conjugated verb to the clause-final position.")
        "demonstrative" in t || "dieser and dative" in t -> GrammarFrame("dieser / diese / dieses + اسم", "پسوند ضمیر اشاره با جنس، شمار و حالت دستوری اسم هماهنگ می‌شود.", "The demonstrative ending agrees with gender, number and case.")
        "welcher" in t -> GrammarFrame("welch- + پسوند مطابق جنس، شمار و حالت اسم", "welcher برای انتخاب از میان گزینه‌هاست؛ was für ein برای پرسیدن نوع است.", "Welcher asks which one; was für ein asks what kind.")
        "comparative" in t || "superlative" in t -> GrammarFrame("صفت + -er + als  |  so + صفت + wie  |  am + -(e)sten", "برای برتری از als، برای برابری از so … wie و برای عالی از am … sten استفاده کن.", "Use -er + als, so … wie, and am … sten.")
        "nationalities" in t -> GrammarFrame("کشور → صفت ملیت → نام شخص", "نام کشور، صفت ملیت و نام فرد شکل و قواعد بزرگ‌نویسی متفاوتی دارند.", "Country names, nationality adjectives and people nouns follow different formation and capitalization patterns.")
        "modal verbs in the präteritum" in t -> GrammarFrame("فاعل + فعل مُدالِ گذشته + ... + مصدر", "فعل مُدال در Präteritum صرف می‌شود و مصدر فعل اصلی در انتهای جمله می‌آید.", "Conjugate the modal in Präteritum and place the main infinitive at the end.")
        "präteritum" in t -> GrammarFrame("فاعل + فعل در Präteritum + ادامهٔ جمله", "فعل صرف‌شده در جملهٔ اصلی در جایگاه دوم قرار می‌گیرد.", "The conjugated Präteritum verb occupies position 2 in a main clause.")
        "giving advice" in t -> GrammarFrame("فاعل + sollte(n) + ... + مصدر", "برای توصیه، sollte صرف می‌شود و فعل اصلی به صورت مصدر در انتهای جمله می‌آید.", "Conjugate sollte; place the main verb infinitive at the end.")
        "opposites of adjectives" in t -> GrammarFrame("فاعل + sein / aussehen + صفت", "صفت پس از sein یا aussehen پسوند نمی‌گیرد؛ پیش از اسم، پسوند لازم است.", "Predicative adjectives have no ending; attributive adjectives do.")
        "two-way prepositions" in t || "an, in, auf" in t -> GrammarFrame("Wo? + Dativ  →  Wohin? + Akkusativ", "مکان ثابت داتیو می‌گیرد؛ مقصد و تغییر مکان آکوزاتیو می‌گیرد.", "Use dative for location and accusative for destination.")
        "position and placement" in t -> GrammarFrame("liegen / stehen / sitzen + Dativ  ↔  legen / stellen / setzen + Akkusativ", "فعل‌های اول وضعیت را نشان می‌دهند؛ فعل‌های دوم جابه‌جایی به محل را.", "Position verbs describe where something is; placement verbs describe moving it.")
        "possessive determiner euer" in t -> GrammarFrame("euer- + پسوندِ جنس / شمار / حالت", "euer هنگام گرفتن بعضی پسوندها به eur- تبدیل می‌شود؛ مانند eure و eurem.", "The stem euer- loses its second e before some endings.")
        "indefinite pronouns" in t -> GrammarFrame("einer / eine / eins / welche", "ضمیر نامعین می‌تواند جای اسم تکراری را بگیرد و جنس و حالت آن را حفظ کند.", "An indefinite pronoun replaces a repeated noun while preserving gender and case.")
        "konjunktiv ii" in t -> GrammarFrame("hätte / könnte / wäre + ...", "برای خواسته، درخواست مؤدبانه یا موقعیت فرضی از Konjunktiv II استفاده می‌شود.", "Konjunktiv II expresses wishes, polite requests and hypothetical situations.")
        "reflexive verbs" in t -> GrammarFrame("فاعل + فعل + ضمیر انعکاسی + ...", "ضمیر انعکاسی با فاعل هماهنگ می‌شود؛ حالت آن را ساختار فعل تعیین می‌کند.", "The reflexive pronoun agrees with the subject; the verb pattern determines its case.")
        "time expressions" in t -> GrammarFrame("seit + Dativ  |  während + Genitiv  |  in + Dativ", "seit بازهٔ ادامه‌دار، während هم‌زمانی و in فاصلهٔ زمانی را نشان می‌دهد.", "Use seit for a continuing period, während for during, and in for an interval.")
        "verbs with prepositions" in t || "fixed verb-preposition" in t -> GrammarFrame("فعل + حرف اضافهٔ ثابت + حالت دستوری", "فعل و حرف اضافه را با هم حفظ کن؛ حرف اضافه حالت متمم را تعیین می‌کند.", "Learn the verb and its fixed preposition together; the preposition determines case.")
        "word formation" in t -> GrammarFrame("مصدر / بن فعل + پسوند اسم‌ساز → اسم", "اسم ساخته‌شده با حرف بزرگ نوشته می‌شود و آرتیکل مخصوص خودش را دارد.", "A derived noun is capitalized and has its own gender and article.")
        "ohne +" in t -> GrammarFrame("mit + Dativ  |  ohne + Akkusativ", "mit داتیو و ohne آکوزاتیو می‌گیرد؛ آرتیکل و ضمیر نیز باید تغییر کنند.", "Mit governs dative; ohne governs accusative.")
        "modal verbs" in t -> GrammarFrame("فاعل + فعل مُدالِ صرف‌شده + ... + مصدر", "فعل مُدال در Präteritum صرف می‌شود و مصدر فعل اصلی در انتهای جمله می‌آید.", "Conjugate the modal in Präteritum and place the main infinitive at the end.")
        "deshalb" in t -> GrammarFrame("Deshalb + فعل صرف‌شده + فاعل + ...", "اگر deshalb ابتدای جمله بیاید، فعل صرف‌شده بلافاصله پس از آن قرار می‌گیرد.", "When deshalb starts the clause, it is followed by the finite verb.")
        "aus, von and bis zu" in t -> GrammarFrame("aus + Dativ  |  von + Dativ  |  bis zu + Dativ", "aus مبدأ از داخل، von مبدأ از نقطه یا شخص و bis zu حد نهایی را نشان می‌دهد.", "Aus, von and bis zu express different kinds of origin and endpoint; each governs dative here.")
        "bis" in t || "von ..." in t -> GrammarFrame("von + Dativ ... bis + زمان  |  bis zu + Dativ + اسم", "برای بیان بازه از von … bis استفاده کن؛ bis zu پیش از اسم داتیو می‌گیرد.", "Use von … bis for a range; bis zu before a noun governs dative.")
        "adjective endings" in t -> GrammarFrame("آرتیکل + صفتِ صرف‌شده + اسم", "پسوند صفت را با توجه به جنس، شمار، حالت و نوع آرتیکل انتخاب کن.", "Choose the adjective ending from gender, number, case and article type.")
        "dann and" in t -> GrammarFrame("Dann + فعل صرف‌شده + فاعل + ...", "اگر dann ابتدای جمله باشد، فعل در جایگاه دوم و فاعل پس از آن می‌آید.", "When dann starts the clause, the finite verb remains in position 2.")
        "verbs with dative and accusative" in t -> GrammarFrame("فاعل + فعل + Dativ (به چه کسی؟) + Akkusativ (چه چیزی؟)", "گیرنده در داتیو و چیزِ منتقل‌شده در آکوزاتیو می‌آید.", "The recipient is dative; the thing transferred is accusative.")
        "aus + dative" in t -> GrammarFrame("aus + Dativ", "aus برای مبدأ از داخل و جنس/مادهٔ سازنده به‌کار می‌رود و داتیو می‌گیرد.", "Aus expresses origin from inside and material; it governs dative.")
        "über + accusative" in t -> GrammarFrame("über + Akkusativ", "وقتی über به معنی «دربارهٔ موضوعی» باشد، متمم آن آکوزاتیو است.", "Über meaning about a topic governs accusative.")
        "genitive" in t -> GrammarFrame("مالک + Genitiv  |  des / der + اسم", "گنیتیو مالکیت یا وابستگی را نشان می‌دهد؛ اسم مذکر و خنثی معمولاً s یا es می‌گیرد.", "Genitive marks possession; masculine and neuter nouns commonly take -s or -es.")
        "lassen:" in t -> GrammarFrame("فاعل + lassen (صرف‌شده) + مفعول + مصدر", "وقتی انجام کاری را به دیگری می‌سپاریم، lassen صرف می‌شود و فعل اصلی در انتها می‌آید.", "Use conjugated lassen plus an object and the main infinitive at the end.")
        "yes/no indirect" in t -> GrammarFrame("جملهٔ اصلی + , ob + فاعل + ... + فعل", "برای پرسش غیرمستقیم بله/خیر از ob استفاده کن؛ فعل به انتها می‌رود.", "Use ob for an indirect yes/no question; the finite verb goes to the end.")
        "indirect questions" in t -> GrammarFrame("جملهٔ اصلی + , + کلمهٔ پرسشی + فاعل + ... + فعل", "در پرسش غیرمستقیم، فعل به انتهای جملهٔ وابسته می‌رود و ویرگول لازم است.", "An indirect W-question sends the finite verb to the end.")
        "possessive forms" in t -> GrammarFrame("dein- / Ihr- + پسوندِ اسم", "dein برای du و Ihr برای خطاب رسمی Sie است؛ پسوند با اسم هماهنگ می‌شود.", "Dein belongs to du; Ihr is the formal possessive for Sie.")
        "wem and wen" in t -> GrammarFrame("Wem? → Dativ  |  Wen? → Akkusativ", "Wem دربارهٔ شخص در داتیو و wen دربارهٔ شخص در آکوزاتیو می‌پرسد.", "Wem asks for a dative person; wen asks for an accusative person.")
        "passive" in t -> GrammarFrame("فاعلِ دریافت‌کننده + werden (صرف‌شده) + ... + Partizip II", "در مجهول زمان حال، werden صرف می‌شود و Partizip II در انتهای جمله می‌آید.", "Present passive uses conjugated werden and a final Partizip II.")
        "wo(r)-" in t -> GrammarFrame("wo(r) + حرف اضافه؟  →  da(r) + حرف اضافه", "برای چیزها از wo(r)- و da(r)- استفاده کن؛ دربارهٔ اشخاص، حرف اضافه + wen/wem می‌آید.", "Use wo(r)- to ask about things and da(r)- to refer back; ask about people with preposition + wen/wem.")
        "für +" in t -> GrammarFrame("für + Akkusativ", "für مدت برنامه‌ریزی‌شده را بیان می‌کند و آکوزاتیو می‌گیرد؛ آن را با seit اشتباه نگیر.", "Für describes a bounded duration and governs accusative; distinguish it from seit.")
        else -> null
    }
}

private fun additionalExamples(title: String): List<Pair<String, String>> = when (title) {
    "Dative pronouns and dative verbs" -> listOf("Kannst du mir bitte helfen? — Can you help me, please?" to "می‌توانی لطفاً به من کمک کنی؟", "Die Tasche gehört meiner Schwester. — The bag belongs to my sister." to "کیف متعلق به خواهرم است.")
    "Perfekt: haben or sein?" -> listOf("Ich habe heute lange gearbeitet. — I worked for a long time today." to "امروز مدت زیادی کار کردم.", "Meine Eltern sind spät angekommen. — My parents arrived late." to "والدینم دیر رسیدند.")
    "Separable verbs and seit + dative" -> listOf("Der Zug fährt um acht Uhr ab. — The train departs at eight." to "قطار ساعت هشت حرکت می‌کند.", "Sie lebt seit fünf Monaten in Hamburg. — She has lived in Hamburg for five months." to "او پنج ماه است در هامبورگ زندگی می‌کند.")
    "weil-clauses and verb-final word order" -> listOf("Ich nehme einen Schirm mit, weil es regnet. — I take an umbrella because it is raining." to "چتر برمی‌دارم، چون باران می‌بارد.", "Wir bleiben hier, weil der Bus noch nicht kommt. — We stay here because the bus is not coming yet." to "اینجا می‌مانیم، چون اتوبوس هنوز نمی‌آید.")
    "Demonstrative articles: dieser / diese / dieses" -> listOf("Dieses Haus ist sehr alt. — This house is very old." to "این خانه خیلی قدیمی است.", "Diese Schuhe sind bequem. — These shoes are comfortable." to "این کفش‌ها راحت هستند.")
    "welcher: asking which?" -> listOf("Welche Tasche gehört dir? — Which bag is yours?" to "کدام کیف مال توست؟", "Was für einen Film möchtest du sehen? — What kind of film would you like to watch?" to "دوست داری چه نوع فیلمی ببینی؟")
    "Comparative and superlative" -> listOf("Mein Bruder ist jünger als ich. — My brother is younger than me." to "برادرم از من کوچک‌تر است.", "Heute ist der wärmste Tag der Woche. — Today is the warmest day of the week." to "امروز گرم‌ترین روز هفته است.")
    "Nationalities and the verb aussehen" -> listOf("Er sieht wie ein Deutscher aus. — He looks like a German." to "او شبیه یک آلمانی به نظر می‌رسد.", "Sie sieht müde, aber freundlich aus. — She looks tired but friendly." to "او خسته اما مهربان به نظر می‌رسد.")
    "Regular verbs in the Präteritum" -> listOf("Gestern lernte ich bis spät. — Yesterday I studied until late." to "دیروز تا دیروقت درس خواندم.", "Wir warteten eine Stunde. — We waited for an hour." to "یک ساعت منتظر ماندیم.")
    "Irregular verbs in the Präteritum" -> listOf("Er nahm den Schlüssel und ging hinaus. — He took the key and went outside." to "او کلید را برداشت و بیرون رفت.", "Als Kind las ich jeden Abend. — As a child, I read every evening." to "در کودکی هر شب مطالعه می‌کردم.")
    "Giving advice with sollte" -> listOf("Du solltest mehr Wasser trinken. — You should drink more water." to "بهتر است آب بیشتری بنوشی.", "Ihr solltet früher schlafen gehen. — You should go to bed earlier." to "بهتر است زودتر بخوابید.")
    "Opposites of adjectives" -> listOf("Die Aufgabe ist einfach, nicht schwierig. — The task is easy, not difficult." to "این تمرین آسان است، نه دشوار.", "Der Raum sieht hell und sauber aus. — The room looks bright and clean." to "اتاق روشن و تمیز به نظر می‌رسد.")
    "Two-way prepositions: WO? and WOHIN?" -> listOf("Die Katze schläft unter dem Tisch. — The cat is sleeping under the table." to "گربه زیر میز خوابیده است.", "Ich stelle die Vase neben das Fenster. — I put the vase next to the window." to "گلدان را کنار پنجره می‌گذارم.")
    "Position and placement verbs" -> listOf("Das Bild hängt an der Wand. — The picture is hanging on the wall." to "تابلو به دیوار آویزان است.", "Sie setzt das Kind auf den Stuhl. — She seats the child on the chair." to "او کودک را روی صندلی می‌نشاند.")
    "Possessive determiner euer" -> listOf("Ist das euer neues Auto? — Is that your new car?" to "آیا آن ماشین جدید شماست؟", "Ich spreche mit euren Eltern. — I am speaking with your parents." to "با والدین شما صحبت می‌کنم.")
    "Indefinite pronouns: einer, eins, eine, welche" -> listOf("Hast du einen Stift? — Ja, ich habe einen. — Do you have a pen? Yes, I have one." to "خودکار داری؟ بله، یکی دارم.", "Brauchst du Gläser? — Ja, ich brauche welche. — Do you need glasses? Yes, I need some." to "لیوان لازم داری؟ بله، چندتا لازم دارم.")
    "Konjunktiv II: hätte and könnte" -> listOf("Könntest du das Fenster öffnen? — Could you open the window?" to "ممکن است پنجره را باز کنی؟", "Ich hätte gern einen Kaffee. — I would like a coffee." to "یک قهوه میل دارم.")
    "Reflexive verbs and pronouns" -> listOf("Wir treffen uns um sechs Uhr. — We meet at six." to "ساعت شش همدیگر را ملاقات می‌کنیم.", "Er interessiert sich für Geschichte. — He is interested in history." to "او به تاریخ علاقه‌مند است.")
    "dieser and dative forms" -> listOf("Mit diesem Bus fahre ich zur Schule. — I go to school by this bus." to "با این اتوبوس به مدرسه می‌روم.", "Bei dieser Lehrerin lerne ich viel. — I learn a lot with this teacher." to "از این معلم چیزهای زیادی یاد می‌گیرم.")
    "Time expressions: in + dative; während + genitive" -> listOf("In einer Woche beginnt der Kurs. — The course starts in a week." to "دوره یک هفتهٔ دیگر شروع می‌شود.", "Während des Essens sprechen wir nicht. — We do not talk during the meal." to "هنگام غذا خوردن صحبت نمی‌کنیم.")
    "Verbs with prepositions; wo(r)- and da(r)-" -> listOf("Woran erinnerst du dich? — An den Urlaub. — What do you remember? The holiday." to "چه چیزی را به یاد می‌آوری؟ تعطیلات را.", "Ich warte darauf, dass du anrufst. — I am waiting for you to call." to "منتظرم که زنگ بزنی.")
    "Word formation: verbs into nouns" -> listOf("Das Lesen macht mir Spaß. — Reading is fun for me." to "مطالعه برایم لذت‌بخش است.", "Sein Beruf ist Fahrer. — His profession is driver." to "شغل او رانندگی است.")
    "ohne + accusative; mit + dative" -> listOf("Ich fahre mit meinem Bruder. — I am travelling with my brother." to "با برادرم سفر می‌کنم.", "Sie geht ohne ihren Regenschirm. — She goes without her umbrella." to "او بدون چترش می‌رود.")
    "Modal verbs in the Präteritum" -> listOf("Als Kind durfte ich länger spielen. — As a child, I was allowed to play longer." to "در کودکی اجازه داشتم بیشتر بازی کنم.", "Wir mussten gestern viel lernen. — We had to study a lot yesterday." to "دیروز مجبور بودیم زیاد درس بخوانیم.")
    "deshalb, wenn and dass" -> listOf("Ich bin krank, deshalb bleibe ich zu Hause. — I am ill, so I am staying home." to "بیمارم، بنابراین در خانه می‌مانم.", "Ich hoffe, dass du bald kommst. — I hope that you come soon." to "امیدوارم به‌زودی بیایی.")
    "Time: bis and von ... bis" -> listOf("Die Bibliothek ist von neun bis sechs geöffnet. — The library is open from nine to six." to "کتابخانه از ساعت ۹ تا ۶ باز است.", "Warte bitte bis morgen. — Please wait until tomorrow." to "لطفاً تا فردا صبر کن.")
    "Comparative and superlative review" -> listOf("Der Zug ist schneller als der Bus. — The train is faster than the bus." to "قطار از اتوبوس سریع‌تر است.", "Das ist die beste Lösung. — That is the best solution." to "این بهترین راه‌حل است.")
    "Konjunktiv II of sein: wäre" -> listOf("Wenn ich frei wäre, würde ich mitkommen. — If I were free, I would come along." to "اگر آزاد بودم، همراه می‌آمدم.", "Es wäre schön, dich zu sehen. — It would be nice to see you." to "دیدنت خوب می‌شد.")
    "Adjective endings in nominative after ein" -> listOf("Ein netter Nachbar hilft uns. — A kind neighbour helps us." to "یک همسایهٔ مهربان به ما کمک می‌کند.", "Ein kleines Kind spielt im Garten. — A small child is playing in the garden." to "یک کودک کوچک در باغ بازی می‌کند.")
    "dann and main-clause word order" -> listOf("Zuerst essen wir, dann gehen wir spazieren. — First we eat, then we go for a walk." to "اول غذا می‌خوریم، بعد قدم می‌زنیم.", "Dann ruft meine Schwester an. — Then my sister calls." to "بعد خواهرم تماس می‌گیرد.")
    "Adjective endings in accusative after ein" -> listOf("Ich kaufe einen roten Pullover. — I am buying a red sweater." to "یک پلیور قرمز می‌خرم.", "Sie sucht ein günstiges Hotel. — She is looking for an inexpensive hotel." to "او دنبال یک هتل ارزان است.")
    "Adjective endings in dative after ein" -> listOf("Wir wohnen in einem alten Haus. — We live in an old house." to "در یک خانهٔ قدیمی زندگی می‌کنیم.", "Er fährt mit einer netten Kollegin. — He is travelling with a nice colleague." to "او با یک همکار مهربان سفر می‌کند.")
    "Verbs with dative and accusative objects" -> listOf("Die Mutter gibt dem Kind einen Apfel. — The mother gives the child an apple." to "مادر به کودک یک سیب می‌دهد.", "Ich zeige meinem Freund die Fotos. — I show my friend the photos." to "عکس‌ها را به دوستم نشان می‌دهم.")
    "aus + dative: material and origin" -> listOf("Der Tisch ist aus Holz. — The table is made of wood." to "میز از چوب ساخته شده است.", "Sie kommt gerade aus dem Büro. — She is just coming from the office." to "او همین الان از اداره می‌آید.")
    "über + accusative: about a topic" -> listOf("Wir sprechen über den neuen Film. — We are talking about the new film." to "دربارهٔ فیلم جدید صحبت می‌کنیم.", "Er schreibt einen Artikel über die Umwelt. — He is writing an article about the environment." to "او مقاله‌ای دربارهٔ محیط زیست می‌نویسد.")
    "Genitive possession and association" -> listOf("Das ist das Fahrrad meines Bruders. — That is my brother's bicycle." to "این دوچرخهٔ برادرم است.", "Die Farbe des Hauses ist weiß. — The colour of the house is white." to "رنگ خانه سفید است.")
    "Adjective endings with definite articles" -> listOf("Der alte Bahnhof wird renoviert. — The old station is being renovated." to "ایستگاه قدیمی در حال بازسازی است.", "Ich besuche die berühmte Stadt. — I am visiting the famous city." to "از شهر مشهور دیدن می‌کنم.")
    "lassen: having something done" -> listOf("Ich lasse mein Fahrrad reparieren. — I am having my bicycle repaired." to "دوچرخه‌ام را برای تعمیر می‌دهم.", "Wir lassen die Küche renovieren. — We are having the kitchen renovated." to "آشپزخانه را برای بازسازی می‌سپاریم.")
    "Indirect questions with W-words" -> listOf("Kannst du mir sagen, wo der Bahnhof ist? — Can you tell me where the station is?" to "می‌توانی بگویی ایستگاه کجاست؟", "Ich weiß nicht, wann der Film beginnt. — I do not know when the film starts." to "نمی‌دانم فیلم چه زمانی شروع می‌شود.")
    "Yes/no indirect questions with ob" -> listOf("Weißt du, ob der Laden geöffnet ist? — Do you know whether the shop is open?" to "می‌دانی فروشگاه باز است یا نه؟", "Er fragt, ob wir Zeit haben. — He asks whether we have time." to "او می‌پرسد آیا وقت داریم یا نه.")
    "Possessive forms dein and Ihr" -> listOf("Ist das dein Schlüssel? — Is that your key?" to "آیا این کلید توست؟", "Wie lautet Ihr Familienname? — What is your surname? (formal)" to "نام خانوادگی شما چیست؟ (رسمی)")
    "Wem and wen; dative and accusative" -> listOf("Wem schreibst du? — Ich schreibe meiner Mutter. — Whom are you writing to? My mother." to "به چه کسی نامه می‌نویسی؟ به مادرم.", "Wen besuchst du? — Ich besuche meinen Onkel. — Whom are you visiting? My uncle." to "به دیدن چه کسی می‌روی؟ عمویم.")
    "Present passive: werden + Partizip II" -> listOf("Die Straße wird repariert. — The street is being repaired." to "خیابان در حال تعمیر است.", "Die Briefe werden heute verschickt. — The letters are being sent today." to "نامه‌ها امروز فرستاده می‌شوند.")
    "an, in, auf: location and destination" -> listOf("Das Bild hängt an der Tür. — The picture is hanging on the door." to "تابلو به در آویزان است.", "Wir gehen in den Supermarkt. — We are going into the supermarket." to "به داخل سوپرمارکت می‌رویم.")
    "aus, von and bis zu" -> listOf("Ich komme vom Arzt. — I am coming from the doctor." to "از مطب پزشک می‌آیم.", "Gehen Sie bitte bis zur Ampel. — Please go as far as the traffic light." to "لطفاً تا چراغ راهنمایی بروید.")
    "Fixed verb-preposition combinations" -> listOf("Sie denkt oft an ihre Familie. — She often thinks about her family." to "او اغلب به خانواده‌اش فکر می‌کند.", "Wir interessieren uns für Musik. — We are interested in music." to "ما به موسیقی علاقه‌مندیم.")
    "wo(r)- questions and da(r)- answers" -> listOf("Wofür interessierst du dich? — Dafür interessiere ich mich. — What are you interested in? I am interested in that." to "به چه چیزی علاقه داری؟ به آن علاقه دارم.", "Wovon erzählt er? — Davon erzählt er oft. — What is he talking about? He often talks about that." to "او دربارهٔ چه چیزی صحبت می‌کند؟ اغلب دربارهٔ آن صحبت می‌کند.")
    "für + accusative: duration" -> listOf("Wir mieten die Wohnung für ein Jahr. — We are renting the apartment for one year." to "آپارتمان را برای یک سال اجاره می‌کنیم.", "Sie bleibt für drei Tage in Köln. — She is staying in Cologne for three days." to "او برای سه روز در کلن می‌ماند.")
    else -> emptyList()
}

@Composable
private fun GrammarStructureCard(title: String, fa: Boolean) {
    val frame = grammarFrame(title) ?: return
    Card(Modifier.fillMaxWidth().padding(top = 12.dp), shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.62f))) {
        Column(Modifier.padding(13.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(if (fa) "قالب و ساختار گرامری" else "Grammar structure", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(frame.formula, fontWeight = FontWeight.Bold, fontFamily = if (fa) DeutivPersianFont else FontFamily.Monospace, lineHeight = 26.sp,
                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = if (fa) DeutivPersianFont else FontFamily.Monospace,
                    textDirection = if (fa) TextDirection.ContentOrRtl else TextDirection.ContentOrLtr))
            Text(if (fa) frame.fa else frame.en, style = MaterialTheme.typography.bodyMedium.copy(fontFamily = if (fa) DeutivPersianFont else FontFamily.Default), lineHeight = 25.sp)
        }
    }
}

@Composable
private fun ExampleCard(example: String, fa: Boolean) {
    Card(Modifier.fillMaxWidth().padding(top = 6.dp), shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f))) {
        LessonParagraph(example, fa, Modifier.padding(12.dp))
    }
}
private fun grammarCell(value: String, fa: Boolean): String {
    if (!fa) return value
    return when (value) {
        "Gender / person" -> "جنسیت / شخص"; "Article / pronoun" -> "آرتیکل / ضمیر"; "Example" -> "مثال"
        "Masculine" -> "مذکر"; "Feminine" -> "مؤنث"; "Neuter" -> "خنثی"; "Plural" -> "جمع"
        "Question" -> "پرسش"; "What it identifies" -> "کاربرد"; "Recipient / person" -> "گیرنده / شخص"
        "Accusative person" -> "شخص در آکوزاتیو"; "Accusative thing" -> "چیز در آکوزاتیو"
        "Use" -> "کاربرد"; "Location" -> "مکان ثابت"; "Destination" -> "مقصد / حرکت"; "Fixed preposition" -> "حرف اضافهٔ ثابت"
        "Case" -> "حالت"; "Dative" -> "داتیو"; "Akkusativ" -> "آکوزاتیو"; "Accusative" -> "آکوزاتیو"
        "Gender" -> "جنسیت"; "Dativ" -> "داتیو"; "Infinitive" -> "مصدر"; "Partizip II" -> "اسم مفعول"
        "Auxiliary" -> "فعل کمکی"; "Person" -> "شخص"; "Form / auxiliary" -> "صرف / فعل کمکی"
        "Verb position" -> "جایگاه فعل"; "Element" -> "جزء جمله"; "Position" -> "جایگاه"
        "Context" -> "ساختار"; "Degree" -> "درجه"; "Pattern" -> "الگو"; "Positive" -> "ساده"
        "Comparative" -> "تفضیلی"; "Equality" -> "برابری"; "Superlative" -> "عالی"
        "Clause type" -> "نوع جمله"; "Connector" -> "پیونددهنده"; "Function" -> "کارکرد"; "Reason" -> "دلیل"
        "Consequence" -> "نتیجه"; "Condition" -> "شرط"; "At the end" -> "در انتهای جمله"
        "Main clause" -> "جملهٔ اصلی"; "Subordinate clause" -> "جملهٔ وابسته"; "Subordinate first" -> "ابتدا جملهٔ وابسته"
        "Statement" -> "خبری"; "Time first" -> "قید زمان در ابتدا"; "Verb at end" -> "فعل در انتها"
        "Verb position 2" -> "فعل در جایگاه دوم"; "Final position" -> "انتهای جمله"
        "Part" -> "بخش"; "Rule / position" -> "قاعده / جایگاه"; "Rule" -> "قاعده"
        "Step" -> "مرحله"; "What to do" -> "چه کاری انجام شود؟"; "Check" -> "بررسی"
        "Mistake" -> "اشتباه"; "Why it is wrong" -> "علت نادرستی"; "Correct check" -> "شکل درست"
        "Subject" -> "فاعل"; "Finite verb" -> "فعل صرف‌شده"; "Connector" -> "پیونددهنده"
        "After verb" -> "پس از فعل"; "Middle" -> "بخش میانی"; "End" -> "پایان جمله"
        "Rest" -> "باقی جمله"; "New subject" -> "فاعل جدید"; "Object" -> "مفعول"
        "Verb" -> "فعل"; "Noun" -> "اسم"; "Adjective" -> "صفت"; "Article" -> "آرتیکل"
        "Adjective stem" -> "بن صفت"; "Noun or replacement" -> "اسم یا جایگزین آن"
        "Possessive stem" -> "بن ضمیر ملکی"; "Ending" -> "پسوند"; "Owner" -> "مالک"
        "Infinitive" -> "مصدر"; "Preposition" -> "حرف اضافه"; "Noun / complement" -> "اسم / متمم"
        "Article / pronoun" -> "آرتیکل / ضمیر"; "Prepositional phrase" -> "گروه حرف اضافه"
        "Reflexive pronoun" -> "ضمیر انعکاسی"; "Dative" -> "داتیو"; "Accusative" -> "آکوزاتیو"
        "Nominative" -> "نومیناتیو"; "Genitive" -> "گنیتیو"; "Masculine" -> "مذکر"
        "Feminine" -> "مؤنث"; "Neuter" -> "خنثی"; "Plural" -> "جمع"
        "Dative plural" -> "داتیو جمع"; "Masculine accusative" -> "آکوزاتیو مذکر"
        "Wrong ending" -> "پسوند نادرست"; "Wrong case" -> "حالت دستوری نادرست"
        "Wrong auxiliary" -> "فعل کمکی نادرست"; "Wrong preposition" -> "حرف اضافهٔ نادرست"
        "No comma" -> "نبود ویرگول"; "Verb in position 2" -> "فعل در جایگاه دوم"
        "Old object case" -> "حالت مفعول قبلی"; "Partizip II" -> "Partizip II"
        "Position 1" -> "جایگاه اول"; "Position 2" -> "جایگاه دوم"; "Position" -> "جایگاه"
        "Time phrase" -> "عبارت زمانی"; "Question" -> "پرسش"; "Meaning" -> "معنی"
        "Example" -> "مثال"; "Typical use" -> "کاربرد رایج"; "Case / gender" -> "حالت / جنس"
        "Auxiliary" -> "فعل کمکی"; "Person" -> "شخص"; "Use" -> "کاربرد"
        "Verb type" -> "نوع فعل"; "Pattern" -> "الگو"; "Function" -> "کارکرد"
        "Full sentence" -> "جملهٔ کامل"; "Main clause" -> "جملهٔ اصلی"
        "Subordinate clause" -> "جملهٔ وابسته"; "Finite werden" -> "werden صرف‌شده"
        "Present passive" -> "مجهول زمان حال"; "Common mistakes" -> "اشتباه‌های رایج"
        "do not add ge-" -> "پیشوند ge- اضافه نمی‌شود"; "at the end" -> "در انتهای جمله"
        "Dative before accusative" -> "ابتدا داتیو، سپس آکوزاتیو"
        "Accusative before dative" -> "ابتدا آکوزاتیو، سپس داتیو"
        "therefore" -> "بنابراین"; "if / when" -> "اگر / وقتی که"; "that" -> "که"
        "from inside / origin" -> "از داخل / مبدأ"; "from a point/person" -> "از یک نقطه / شخص"
        "up to / as far as" -> "تا / تا محدودهٔ"; "planned / bounded duration" -> "مدت برنامه‌ریزی‌شده"
        "started in past and continues" -> "از گذشته آغاز شده و هنوز ادامه دارد"
        "feminine" -> "مؤنث"; "often masculine" -> "اغلب مذکر"; "neuter" -> "خنثی"
        "most verbs; transitive verbs" -> "بیشتر فعل‌ها و فعل‌های متعدی"
        "change of place/state; sein, bleiben, werden" -> "تغییر مکان یا حالت؛ همچنین sein، bleiben و werden"
        "no ge- + -t" -> "بدون ge- و با پسوند t"
        "no ge-" -> "بدون پیشوند ge-"
        "often stem change + -en" -> "اغلب همراه با تغییر بن و پسوند en"
        "prefix + ge + stem" -> "پیشوند + ge + بن فعل"
        "this (masculine)" -> "این (مذکر)"; "this (feminine) / these" -> "این (مؤنث) / این‌ها"; "this (neuter)" -> "این (خنثی)"
        "which one? (choice)" -> "کدام‌یک؟ (انتخاب از میان گزینه‌ها)"; "what kind of?" -> "چه نوع؟"
        "I should / was supposed to" -> "باید / قرار بود"; "you should" -> "بهتر است"; "you (plural) should" -> "بهتر است شما"; "you formal should" -> "بهتر است شما (رسمی)"
        "subject if not already first" -> "فاعل، اگر در ابتدا نیامده باشد"
        "time / connector" -> "قید زمان / پیونددهنده"; "conjugated verb" -> "فعل صرف‌شده"
        "object / adverb" -> "مفعول / قید"; "other information" -> "اطلاعات تکمیلی"
        "past-tense verb" -> "فعل در زمان گذشته"; "subject / time" -> "فاعل / زمان"
        "person" -> "شخص"; "fixed prep + case" -> "حرف اضافهٔ ثابت + حالت دستوری"
        "select the required preposition" -> "حرف اضافهٔ موردنیاز را انتخاب کن"
        "use the required case" -> "حالت دستوری لازم را به‌کار ببر"
        "complete the phrase" -> "گروه را کامل کن"
        "shows gender / case" -> "جنس و حالت دستوری را نشان می‌دهد"
        "add the correct ending" -> "پسوند درست را اضافه کن"
        "matches gender and number" -> "با جنس و تعداد اسم هماهنگ باشد"
        "doer" -> "انجام‌دهنده"; "transfer / give" -> "انتقال دادن / بخشیدن"
        "recipient: to whom?" -> "گیرنده: به چه کسی؟"; "thing: what?" -> "چیز: چه چیزی؟"
        "agree with new subject" -> "با فاعل جدید هماهنگ شود"
        "from inside / origin" -> "از داخل / مبدأ"; "from a point/person" -> "از یک نقطه / شخص"
        "feminine" -> "مؤنث"; "often masculine" -> "اغلب مذکر"; "neuter" -> "خنثی"
        "position verb + Dative" -> "فعلِ بیانگر وضعیت + داتیو"
        "placement verb + Accusative" -> "فعلِ قراردادن + آکوزاتیو"
        "the thing owned" -> "چیزِ متعلق به مالک"; "possessed noun + owner" -> "اسمِ متعلق + مالک"
        "Start" -> "آغاز"; "End" -> "پایان"; "Duration" -> "مدت"; "Continuing period" -> "بازهٔ ادامه‌دار"
        "von + Dative" -> "von + داتیو"; "bis + time / place" -> "bis + زمان / مکان"
        "für + Accusative" -> "für + آکوزاتیو"; "seit + Dative" -> "seit + داتیو"
        "noun in Genitive" -> "اسم در حالت گنیتیو"; "des / der" -> "des / der"
        "base form" -> "شکل پایه"; "add a noun-forming ending" -> "پسوند اسم‌ساز اضافه کن"
        "capitalize the noun" -> "اسم را با حرف بزرگ بنویس"; "learn article with noun" -> "آرتیکل را همراه اسم حفظ کن"
        "Location" -> "مکان ثابت"; "Destination" -> "مقصد / حرکت"; "State" -> "وضعیت"; "Action" -> "عمل / جابه‌جایی"
        else -> value
    }
}
@Composable
private fun PrepositionVisual(fa: Boolean) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val outline = MaterialTheme.colorScheme.outlineVariant
    Card(
        Modifier.fillMaxWidth().padding(top = 12.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f))
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(if (fa) "نمایش تصویری مکان و مقصد" else "Location and destination", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(false, true).forEach { moving ->
                    Column(Modifier.weight(1f).background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp)).padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Canvas(Modifier.fillMaxWidth().height(82.dp)) {
                            val tableY = size.height * 0.66f
                            val tableLeft = size.width * 0.16f
                            val tableWidth = size.width * 0.68f
                            drawRect(outline, Offset(tableLeft, tableY), Size(tableWidth, 5.dp.toPx()))
                            drawRect(outline, Offset(tableLeft + 8.dp.toPx(), tableY + 5.dp.toPx()), Size(5.dp.toPx(), size.height * 0.25f))
                            drawRect(outline, Offset(tableLeft + tableWidth - 13.dp.toPx(), tableY + 5.dp.toPx()), Size(5.dp.toPx(), size.height * 0.25f))
                            val objectSize = 22.dp.toPx()
                            val objectX = size.width / 2f - objectSize / 2f
                            val objectY = if (moving) size.height * 0.12f else tableY - objectSize
                            drawRect(primary, Offset(objectX, objectY), Size(objectSize, objectSize), style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3.dp.toPx()))
                            if (moving) {
                                val x = size.width / 2f
                                val startY = objectY + objectSize + 2.dp.toPx()
                                val endY = tableY - 5.dp.toPx()
                                drawLine(secondary, Offset(x, startY), Offset(x, endY), strokeWidth = 3.dp.toPx())
                                drawLine(secondary, Offset(x, endY), Offset(x - 5.dp.toPx(), endY - 6.dp.toPx()), strokeWidth = 3.dp.toPx())
                                drawLine(secondary, Offset(x, endY), Offset(x + 5.dp.toPx(), endY - 6.dp.toPx()), strokeWidth = 3.dp.toPx())
                            }
                        }
                        Text(if (moving) { if (fa) "به کجا؟" else "Where to?" } else { if (fa) "کجا؟" else "Where?" }, fontWeight = FontWeight.Bold)
                        Text(if (moving) "Wohin? · Akkusativ" else "Wo? · Dativ", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        Text(if (moving) "Ich lege es auf den Tisch." else "Es liegt auf dem Tisch.", style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center)
                    }
                }
            }
        }
    }
}
@Composable private fun LessonScreen(lesson: Lesson, fa: Boolean, back: () -> Unit, quiz: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
        Header(if (fa) "درس ${lesson.number}" else "Lesson ${lesson.number}", back)
        Text(if (fa) lesson.titleFa else lesson.titleEn, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(if (fa) "سرفصل‌های این درس" else "In this lesson", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 18.dp))
        lesson.sections.forEachIndexed { index, section ->
            Row(Modifier.padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primaryContainer) { Text("${index + 1}", Modifier.padding(horizontal = 10.dp, vertical = 5.dp), fontWeight = FontWeight.Bold) }
                Text(if (fa) section.titleFa else section.titleEn, Modifier.padding(start = 10.dp), fontWeight = FontWeight.Medium)
            }
        }
        lesson.sections.forEachIndexed { index, section ->
            HorizontalDivider(Modifier.padding(vertical = 17.dp))
            Text(if (fa) section.titleFa else section.titleEn, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            val explanation = if (fa) section.fa else section.en
            val paragraphs = explanation.split('\n').map { it.trim() }.filter { it.isNotEmpty() }
            if (paragraphs.isNotEmpty()) LessonParagraph(paragraphs.first(), fa, Modifier.padding(top = 10.dp))
            GrammarStructureCard(section.titleEn, fa)
            // Keep each German sentence visible in Persian mode and pair it with its Persian translation.
            val baseExamples = if (fa) {
                section.examplesEn.mapIndexed { exampleIndex, englishLine ->
                    val german = englishLine.substringBefore(" — ").ifBlank { englishLine }
                    val translation = section.examplesFa.getOrNull(exampleIndex).orEmpty()
                    if (translation.isBlank()) german else german + "\n" + translation
                }
            } else section.examplesEn
            val addedExamples = additionalExamples(section.titleEn).map { pair ->
                if (fa) {
                    val german = pair.first.substringBefore(" — ").ifBlank { pair.first }
                    german + "\n" + pair.second
                } else pair.first
            }
            val examples = baseExamples + addedExamples
            examples.take(2).forEach { ExampleCard(it, fa) }
            paragraphs.drop(1).forEach { LessonParagraph(it, fa, Modifier.padding(top = 10.dp)) }
            if (section.titleEn.contains("two-way prepositions", ignoreCase = true) || section.titleEn.contains("position and placement", ignoreCase = true)) {
                PrepositionVisual(fa)
            }
            if (section.headers.isNotEmpty()) {
                Card(Modifier.fillMaxWidth().padding(top = 12.dp), shape = RoundedCornerShape(13.dp)) {
                    Column(Modifier.padding(8.dp)) {
                        Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp))) {
                            section.headers.forEach { Text(grammarCell(it, fa), Modifier.weight(1f).padding(9.dp), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center) }
                        }
                        section.rows.forEachIndexed { rowIndex, row ->
                            Row(Modifier.fillMaxWidth().background(if (rowIndex % 2 == 0) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))) {
                                row.forEach { Text(grammarCell(it, fa), Modifier.weight(1f).padding(8.dp), style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center) }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }
            section.extraTables.forEach { table ->
                Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(13.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                    Column(Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(if (fa) table.titleFa else table.titleEn, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(start = 4.dp, top = 3.dp))
                        Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp))) {
                            table.headers.forEach { Text(grammarCell(it, fa), Modifier.weight(1f).padding(8.dp), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall, textAlign = TextAlign.Center) }
                        }
                        table.rows.forEachIndexed { rowIndex, row ->
                            Row(Modifier.fillMaxWidth().background(if (rowIndex % 2 == 0) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.42f))) {
                                row.forEach { Text(grammarCell(it, fa), Modifier.weight(1f).padding(8.dp), style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center) }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }
            if (examples.size > 2) {
                Text(if (fa) "مثال‌های بیشتر" else "More examples", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 13.dp))
                examples.drop(2).forEach { ExampleCard(it, fa) }
            }
        }
        Button(quiz, Modifier.fillMaxWidth().padding(top = 22.dp, bottom = 25.dp), shape = RoundedCornerShape(13.dp)) {
            Icon(Icons.Default.Quiz, null); Spacer(Modifier.width(8.dp)); Text(if (fa) "شروع آزمون درس" else "Take lesson test")
        }
    }
}
@Composable private fun QuizScreen(lesson: Lesson, fa: Boolean, back: () -> Unit, modifier: Modifier = Modifier) {
    var answers by remember(lesson.number) { mutableStateOf(mapOf<Int, Int>()) }
    var submitted by remember(lesson.number) { mutableStateOf(false) }
    val qs = lesson.questions
    val score = qs.indices.count { answers[it] == qs[it].answer }
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
        Header(if (fa) "آزمون درس ${lesson.number}" else "Lesson ${lesson.number} test", back)
        val reviewCount = qs.count { it.isReview }
        val lessonCount = qs.size - reviewCount
        Text(if (fa) "${qs.size} سؤال چهارگزینه‌ای · ${lessonCount} سؤال اختصاصی · ${reviewCount} سؤال مرور ترکیبی" else "${qs.size} multiple-choice questions · ${lessonCount} lesson questions · ${reviewCount} cumulative review questions")
        qs.forEachIndexed { i, q ->
            Card(Modifier.fillMaxWidth().padding(top = 13.dp), shape = RoundedCornerShape(15.dp)) {
                Column(Modifier.padding(14.dp)) {
                    Text(
                        if (q.isReview) { if (fa) "مرور ترکیبی · سؤال ${i + 1}" else "Cumulative review · Question ${i + 1}" }
                        else { if (fa) "سؤال اختصاصی درس · ${i + 1}" else "Lesson topic · Question ${i + 1}" },
                        color = if (q.isReview) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(if (fa) q.fa else q.en, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(vertical = 8.dp))
                    val options = if (fa) q.optionsFa else q.optionsEn
                    options.forEachIndexed { j, option ->
                        val chosen = answers[i] == j
                        Surface(color = if (submitted && j == q.answer) Color(0xFFDDF3E2) else if (chosen) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp).clickable(enabled = !submitted) { answers = answers + (i to j) }) {
                            Row(Modifier.padding(7.dp), verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(chosen, { if (!submitted) answers = answers + (i to j) })
                                Text(option)
                            }
                        }
                    }
                    if (submitted) {
                        Text((if (fa) "پاسخ درست: " else "Correct answer: ") + options[q.answer], color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
                        Text(if (fa) q.whyFa else q.whyEn, Modifier.padding(top = 4.dp), lineHeight = 22.sp)
                    }
                }
            }
        }
        if (!submitted) Button({ submitted = true }, Modifier.fillMaxWidth().padding(top = 18.dp)) { Text(if (fa) "بررسی پاسخ‌ها" else "Check answers") }
        else {
            val wrong = answers.size - score
            val blank = qs.size - answers.size
            Card(Modifier.fillMaxWidth().padding(top = 16.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text(if (fa) "نتیجهٔ آزمون" else "Your result", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(if (fa) "درست: $score   غلط: $wrong   بی‌پاسخ: $blank" else "Correct: $score   Wrong: $wrong   Unanswered: $blank")
                    Text("$score / ${qs.size}", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
                    OutlinedButton({ answers = emptyMap(); submitted = false }) { Text(if (fa) "تلاش دوباره" else "Try again") }
                }
            }
        }
    }
}
@Composable private fun SettingsScreen(fa: Boolean, dark: Boolean, setDark: (Boolean) -> Unit, setLanguage: (String) -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current // Used to open the external project link in the browser.
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Header(if (fa) "تنظیمات" else "Settings")
        Text(if (fa) "زبان برنامه" else "App language", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text(if (fa) "زبان موردنظر را انتخاب کن" else "Choose your preferred language")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 12.dp)) {
                    FilterChip(fa, { setLanguage("fa") }, label = { Text("فارسی") })
                    FilterChip(!fa, { setLanguage("en") }, label = { Text("English") })
                }
                Text(if (fa) "همهٔ بخش‌های درس و آزمون نیز با این انتخاب تغییر می‌کنند." else "Lesson explanations, examples and quizzes use this language too.", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 8.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Text(if (fa) "نمایش" else "Appearance", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 22.dp))
        Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text(if (fa) "پوستهٔ برنامه" else "App theme")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 12.dp)) {
                    FilterChip(!dark, { setDark(false) }, label = { Text(if (fa) "روشن" else "Light") }, leadingIcon = { Icon(Icons.Default.LightMode, null) })
                    FilterChip(dark, { setDark(true) }, label = { Text(if (fa) "تیره" else "Dark") }, leadingIcon = { Icon(Icons.Default.DarkMode, null) })
                }
            }
        }
        Text(if (fa) "دربارهٔ برنامه" else "About", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 22.dp))
        Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AboutRow(if (fa) "نام برنامه" else "App name", "Deutiv")
                AboutRow(if (fa) "نسخه" else "Version", "1.1.0")
                AboutRow(if (fa) "سازنده" else "Developer", "Mehdi Rahimi")
                AboutRow("GitHub", "github.com/ivise47/deutiv", onClick = {
                    val intent = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse("https://github.com/ivise47/deutiv"))
                    context.startActivity(intent)
                })
            }
        }
        Text(if (fa) "تمام محتوای آموزشی به‌صورت آفلاین در برنامه قرار دارد." else "All learning content is bundled for offline use.", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
@Composable private fun AboutRow(label: String, value: String, onClick: (() -> Unit)? = null) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier).padding(vertical = 3.dp)
    ) {
        Text(label, Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontWeight = FontWeight.SemiBold, color = if (onClick != null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface)
        if (onClick != null) Icon(Icons.Default.OpenInNew, null, Modifier.padding(start = 6.dp).size(16.dp), tint = MaterialTheme.colorScheme.primary)
    }
}
