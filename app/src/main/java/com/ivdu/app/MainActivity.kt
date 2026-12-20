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
    BackHandler(enabled = true) { (context as? Activity)?.finish() }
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
                Icon(Icons.Default.MenuBook, null, Modifier.size(36.dp))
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
    val annotated = buildAnnotatedString {
        val latin = Regex("[A-Za-zÄÖÜäöüß][A-Za-zÄÖÜäöüß0-9_-]*")
        var cursor = 0
        latin.findAll(value).forEach { match ->
            append(value.substring(cursor, match.range.first))
            withStyle(SpanStyle(color = MaterialTheme.colorScheme.primary, background = MaterialTheme.colorScheme.primaryContainer, fontWeight = FontWeight.SemiBold)) { append(match.value) }
            cursor = match.range.last + 1
        }
        append(value.substring(cursor))
    }
    Text(annotated, modifier = modifier.fillMaxWidth(), lineHeight = 28.sp, textAlign = TextAlign.Start, style = MaterialTheme.typography.bodyLarge.copy(textDirection = if (fa) TextDirection.ContentOrRtl else TextDirection.ContentOrLtr))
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
            LessonParagraph(if (fa) section.fa else section.en, fa, Modifier.padding(top = 10.dp))
            if (section.titleEn.contains("two-way prepositions", ignoreCase = true) || section.titleEn.contains("position and placement", ignoreCase = true)) {
                PrepositionVisual(fa)
            }
            if (section.headers.isNotEmpty()) {
                Card(Modifier.fillMaxWidth().padding(top = 12.dp), shape = RoundedCornerShape(13.dp)) {
                    Column(Modifier.padding(8.dp)) {
                        Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp))) {
                            section.headers.forEach { Text(it, Modifier.weight(1f).padding(9.dp), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center) }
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
            Text(if (fa) "مثال‌ها" else "Examples", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 13.dp))
            val examples = if (fa) section.examplesFa else section.examplesEn
            examples.forEach { example ->
                Card(Modifier.fillMaxWidth().padding(top = 6.dp), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    LessonParagraph(example, fa, Modifier.padding(12.dp))
                }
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
        Text(if (fa) "${qs.size} سؤال چهارگزینه‌ای" else "${qs.size} multiple-choice questions")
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
                AboutRow("GitHub", "github.com/ivise47/deutiv")
            }
        }
        Text(if (fa) "تمام محتوای آموزشی به‌صورت آفلاین در برنامه قرار دارد." else "All learning content is bundled for offline use.", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
@Composable private fun AboutRow(label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) { Text(label, Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant); Text(value, fontWeight = FontWeight.SemiBold) }
}
