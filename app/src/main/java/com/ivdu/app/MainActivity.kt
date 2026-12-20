package com.ivdu.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { IvduApp() }
    }
}

private data class Question(val text: String, val options: List<String>, val answer: Int, val why: String)
private data class GrammarSection(
    val title: String,
    val explanation: String,
    val examples: List<String> = emptyList(),
    val headers: List<String> = emptyList(),
    val rows: List<List<String>> = emptyList()
)
private data class Lesson(
    val number: Int,
    val title: String,
    val topics: List<String>,
    val sections: List<GrammarSection>,
    val questions: List<Question>
)

private val courseLessons = (1..12).map { n ->
    if (n == 3) Lesson(
        3,
        "Familie und Freunde",
        listOf("Regular verbs in the Präteritum", "Irregular verbs in the Präteritum", "Using sollte for advice", "Opposites of adjectives"),
        listOf(
            GrammarSection(
                "1. Regular verbs in the Präteritum",
                "The Präteritum is a past tense. In written German it is common in stories and reports. Regular (weak) verbs form it by adding -te to the verb stem, followed by the personal endings. For sagen, the stem is sag- and the past form is sagte.",
                listOf("Ich sagte die Wahrheit. — I told the truth.", "Wir lernten zusammen. — We studied together.", "Sie machte gestern Sport. — She did sports yesterday."),
                listOf("Person", "sagen"),
                listOf(listOf("ich", "sagte"), listOf("du", "sagtest"), listOf("er / sie / es", "sagte"), listOf("wir", "sagten"), listOf("ihr", "sagtet"), listOf("sie / Sie", "sagten"))
            ),
            GrammarSection(
                "2. Important irregular verbs in the Präteritum",
                "Irregular (strong) verbs often change their vowel in the Präteritum. Their forms must be learned individually. The personal endings are not always identical to those of regular verbs.",
                listOf("Ich war gestern zu Hause. — I was at home yesterday.", "Er hatte keine Zeit. — He had no time.", "Wir kamen spät an. — We arrived late.", "Sie dachte an ihre Familie. — She thought about her family."),
                listOf("Infinitive", "ich", "du", "er / sie / es", "wir", "ihr", "sie / Sie"),
                listOf(
                    listOf("dürfen", "durfte", "durftest", "durfte", "durften", "durftet", "durften"),
                    listOf("denken", "dachte", "dachtest", "dachte", "dachten", "dachtet", "dachten"),
                    listOf("kennen", "kannte", "kanntest", "kannte", "kannten", "kanntet", "kannten"),
                    listOf("sprechen", "sprach", "sprachst", "sprach", "sprachen", "spracht", "sprachen"),
                    listOf("kommen", "kam", "kamst", "kam", "kamen", "kamt", "kamen"),
                    listOf("sein", "war", "warst", "war", "waren", "wart", "waren"),
                    listOf("haben", "hatte", "hattest", "hatte", "hatten", "hattet", "hatten")
                )
            ),
            GrammarSection(
                "3. Giving advice with sollte",
                "Use sollte (the Konjunktiv II form of sollen) to give a suggestion or friendly advice. It is softer and less direct than a command. Conjugate sollte according to the subject.",
                listOf("Du solltest mehr schlafen. — You should sleep more.", "Ihr solltet mit euren Freunden sprechen. — You should talk to your friends.", "Man sollte regelmäßig Sport machen. — One should exercise regularly."),
                listOf("Person", "sollen → sollte"),
                listOf(listOf("ich", "sollte"), listOf("du", "solltest"), listOf("er / sie / es", "sollte"), listOf("wir", "sollten"), listOf("ihr", "solltet"), listOf("sie / Sie", "sollten"))
            ),
            GrammarSection(
                "4. Adjective opposites",
                "Some adjectives form their opposite with the prefix un-. Learn the pairs below. Not every adjective uses un-, so learn each pair as vocabulary.",
                listOf("Er ist freundlich, aber sein Bruder ist unfreundlich. — He is friendly, but his brother is unfriendly.", "Das ist praktisch, aber nicht unpraktisch. — That is practical, not impractical."),
                listOf("Adjective", "Opposite"),
                listOf(listOf("freundlich", "unfreundlich"), listOf("sympathisch", "unsympathisch"), listOf("praktisch", "unpraktisch"))
            )
        ),
        listOf(
            Question("Choose the correct Präteritum form: Ich ___ meiner Freundin die Wahrheit. (sagen)", listOf("sage", "sagte", "gesagt", "sagtest"), 1, "Sagen is a regular verb. Its Präteritum stem is sag- + -te: ich sagte."),
            Question("Choose the correct form: Du ___ gestern sehr müde. (sein)", listOf("war", "warst", "warstest", "bist"), 1, "The Präteritum of sein for du is warst."),
            Question("Complete: Wir ___ am Samstag nach Hause. (kommen)", listOf("kamen", "kommt", "kommten", "gekommen"), 0, "Kommen is irregular: ich kam, wir kamen."),
            Question("Which is the correct Präteritum form of haben for ihr?", listOf("hattet", "hatten", "hattest", "hatte"), 0, "The correct form is ihr hattet."),
            Question("Complete the advice: Du ___ mehr schlafen.", listOf("sollte", "solltest", "solltet", "sollten"), 1, "With du, sollte takes the ending -st: du solltest."),
            Question("Complete: Ihr ___ mit euren Freunden sprechen.", listOf("sollte", "solltest", "solltet", "sollten"), 2, "With ihr, the correct form is solltet."),
            Question("What is the opposite of freundlich?", listOf("praktisch", "sympathisch", "unfreundlich", "unsympathisch"), 2, "The opposite of freundlich is unfreundlich."),
            Question("What is the opposite of sympathisch?", listOf("unsympathisch", "unpraktisch", "unfreundlich", "praktisch"), 0, "The opposite of sympathisch is unsympathisch."),
            Question("Choose the correct sentence in the Präteritum.", listOf("Wir sprechen gestern.", "Wir sprachen gestern.", "Wir gesprechen gestern.", "Wir sprach gestern."), 1, "Sprechen is irregular: wir sprachen."),
            Question("Choose the correct form: Er ___ an seine Familie. (denken)", listOf("denkte", "dachte", "denkst", "gedacht"), 1, "Denken has the Präteritum form dachte; it is not *denkte.")
        )
    ) else Lesson(
        n,
        "Lesson $n",
        listOf("Textbook content to be added"),
        emptyList(),
        emptyList()
    )
}

@Composable
private fun IvduApp() {
    var dark by remember { mutableStateOf(false) }
    var language by remember { mutableStateOf("en") }
    var page by remember { mutableStateOf("home") }
    var lessonNo by remember { mutableIntStateOf(1) }
    val scheme = if (dark) darkColorScheme(primary = Color(0xFF9BC7FF), background = Color(0xFF10151D), surface = Color(0xFF19212C)) else lightColorScheme(primary = Color(0xFF245A9B), background = Color(0xFFF5F7FB), surface = Color.White)
    MaterialTheme(colorScheme = scheme) {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(page != "settings", { page = "home" }, icon = { Icon(Icons.Default.Book, null) }, label = { Text(if (language == "fa") "گرامر" else "Grammar") })
                    NavigationBarItem(page == "settings", { page = "settings" }, icon = { Icon(Icons.Default.Settings, null) }, label = { Text(if (language == "fa") "تنظیمات" else "Settings") })
                }
            }
        ) { inset ->
            AnimatedContent(page, transitionSpec = { fadeIn() togetherWith fadeOut() }, modifier = Modifier.padding(inset), label = "navigation") { p ->
                when (p) {
                    "levels" -> LevelsScreen({ page = "home" }, { page = "lessons" })
                    "lessons" -> LessonsScreen({ page = "levels" }, { lessonNo = it; page = "lesson" })
                    "lesson" -> LessonScreen(courseLessons[lessonNo - 1], { page = "lessons" }, { page = "quiz" })
                    "quiz" -> QuizScreen(courseLessons[lessonNo - 1], { page = "lesson" })
                    "settings" -> SettingsScreen(dark, { dark = it }, language, { language = it })
                    else -> HomeScreen { page = "levels" }
                }
            }
        }
    }
}

@Composable private fun Header(title: String, back: (() -> Unit)? = null) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 18.dp)) {
        if (back != null) IconButton(onClick = back) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    }
}

@Composable private fun HomeScreen(open: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Spacer(Modifier.height(24.dp))
        Text("Deutiv", fontSize = 44.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
        Text("German grammar, made clear.", style = MaterialTheme.typography.titleMedium)
        Card(Modifier.fillMaxWidth().clickable { open() }, shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
            Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(Icons.Default.MenuBook, null, modifier = Modifier.size(36.dp))
                Text("Grammar review", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("Lessons, examples and offline multiple-choice tests.")
                Text("Choose a level  →", fontWeight = FontWeight.Bold)
            }
        }
        Text("Learn at your own pace", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text("Clear explanations, useful tables and practice — no internet connection required.")
    }
}

@Composable private fun LevelsScreen(back: () -> Unit, choose: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Header("Course levels", back)
        Text("Choose your German level", color = MaterialTheme.colorScheme.onSurfaceVariant)
        listOf("A1", "A2", "B1", "B2", "C1", "C2").forEach { level ->
            val active = level == "A2"
            Card(Modifier.fillMaxWidth().padding(top = 10.dp).clickable(enabled = active) { choose() }, shape = RoundedCornerShape(18.dp), border = BorderStroke(1.dp, if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)) {
                Row(Modifier.padding(18.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(level, Modifier.weight(1f), fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text(if (active) "Available" else "Coming soon", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    if (active) Icon(Icons.Default.ArrowForward, null, Modifier.padding(start = 8.dp))
                }
            }
        }
    }
}

@Composable private fun LessonsScreen(back: () -> Unit, choose: (Int) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Header("Starten wir! · A2", back)
        Text("Choose a lesson")
        courseLessons.forEach { lesson ->
            Card(Modifier.fillMaxWidth().padding(top = 9.dp).clickable { choose(lesson.number) }, shape = RoundedCornerShape(16.dp)) {
                Row(Modifier.padding(16.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("%02d".format(lesson.number), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Column(Modifier.weight(1f).padding(start = 14.dp)) {
                        Text("Lesson " + lesson.number, fontWeight = FontWeight.Bold)
                        Text(lesson.title, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Icon(Icons.Default.ChevronRight, null)
                }
            }
        }
    }
}

@Composable private fun LessonScreen(lesson: Lesson, back: () -> Unit, quiz: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Header("Lesson " + lesson.number, back)
        Text(lesson.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("In this lesson", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 20.dp))
        lesson.topics.forEachIndexed { i, topic ->
            Row(Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primaryContainer) {
                    Text((i + 1).toString(), Modifier.padding(horizontal = 11.dp, vertical = 6.dp), fontWeight = FontWeight.Bold)
                }
                Text(topic, Modifier.padding(start = 12.dp))
            }
        }
        if (lesson.sections.isEmpty()) {
            Text("This lesson's textbook notes and test will be added after its pages are available.", modifier = Modifier.padding(top = 18.dp))
        } else {
            lesson.sections.forEachIndexed { index, section ->
                HorizontalDivider(Modifier.padding(vertical = 18.dp))
                Text(section.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(section.explanation, Modifier.padding(top = 10.dp), lineHeight = 25.sp)
                if (section.headers.isNotEmpty()) {
                    Card(Modifier.fillMaxWidth().padding(top = 12.dp), shape = RoundedCornerShape(14.dp)) {
                        Column(Modifier.padding(10.dp)) {
                            Row {
                                section.headers.forEach { heading ->
                                    Text(heading, Modifier.weight(1f).padding(5.dp), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
                                }
                            }
                            HorizontalDivider()
                            section.rows.forEach { row ->
                                Row {
                                    row.forEach { cell ->
                                        Text(cell, Modifier.weight(1f).padding(5.dp), style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            }
                        }
                    }
                }
                if (section.examples.isNotEmpty()) {
                    Text("Examples", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
                    section.examples.forEach { example ->
                        Card(Modifier.fillMaxWidth().padding(top = 6.dp), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                            Text(example, Modifier.padding(12.dp), lineHeight = 22.sp)
                        }
                    }
                }
            }
        }
        Button(quiz, Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 24.dp), shape = RoundedCornerShape(14.dp)) {
            Icon(Icons.Default.Quiz, null); Spacer(Modifier.width(8.dp)); Text("Take lesson test")
        }
    }
}

@Composable private fun QuizScreen(lesson: Lesson, back: () -> Unit) {
    var answers by remember(lesson.number) { mutableStateOf(mapOf<Int, Int>()) }
    var submitted by remember(lesson.number) { mutableStateOf(false) }
    val qs = lesson.questions
    val score = qs.indices.count { answers[it] == qs[it].answer }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Header("Lesson test", back)
        if (qs.isEmpty()) {
            Text("The quiz for this lesson will be added from the textbook material.")
        } else {
            Text(qs.size.toString() + " multiple-choice questions")
            qs.forEachIndexed { i, q ->
                Card(Modifier.fillMaxWidth().padding(top = 14.dp), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Question " + (i + 1), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text(q.text, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(vertical = 8.dp))
                        q.options.forEachIndexed { j, option ->
                            val chosen = answers[i] == j
                            Surface(
                                color = if (submitted && j == q.answer) Color(0xFFDDF3E2) else if (chosen) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp).clickable(enabled = !submitted) { answers = answers + (i to j) }
                            ) { Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) { RadioButton(chosen, { if (!submitted) answers = answers + (i to j) }); Text(option) } }
                        }
                        if (submitted) {
                            Text("Correct answer: " + q.options[q.answer], color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
                            Text(q.why, Modifier.padding(top = 4.dp))
                        }
                    }
                }
            }
            if (!submitted) Button({ submitted = true }, Modifier.fillMaxWidth().padding(top = 18.dp)) { Text("Check answers") }
            else {
                val wrong = answers.size - score
                val blank = qs.size - answers.size
                Card(Modifier.fillMaxWidth().padding(top = 16.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Your result", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Correct: " + score + "   Wrong: " + wrong + "   Unanswered: " + blank)
                        Text(score.toString() + " / " + qs.size, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
                        OutlinedButton({ answers = emptyMap(); submitted = false }) { Text("Try again") }
                    }
                }
            }
        }
    }
}

@Composable private fun SettingsScreen(dark: Boolean, setDark: (Boolean) -> Unit, language: String, setLanguage: (String) -> Unit) {
    val fa = language == "fa"
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Header(if (fa) "تنظیمات" else "Settings")
        Text(if (fa) "زبان برنامه" else "App language", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text(if (fa) "زبان موردنظر را انتخاب کن" else "Choose your preferred language", fontWeight = FontWeight.SemiBold)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 12.dp)) {
                    FilterChip(language == "fa", { setLanguage("fa") }, label = { Text("فارسی") })
                    FilterChip(language == "en", { setLanguage("en") }, label = { Text("English") })
                }
                Text(if (fa) "زبان انتخاب‌شده برای رابط برنامه اعمال می‌شود." else "Your selection is applied to the app interface.", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 8.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Text(if (fa) "نمایش" else "Appearance", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 22.dp))
        Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text(if (fa) "پوستهٔ برنامه" else "Choose app theme", fontWeight = FontWeight.SemiBold)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 12.dp)) {
                    FilterChip(!dark, { setDark(false) }, label = { Text(if (fa) "روشن" else "Light") }, leadingIcon = { Icon(Icons.Default.LightMode, null) })
                    FilterChip(dark, { setDark(true) }, label = { Text(if (fa) "تیره" else "Dark") }, leadingIcon = { Icon(Icons.Default.DarkMode, null) })
                }
            }
        }
        Text(if (fa) "دربارهٔ برنامه" else "About", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 24.dp))
        Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
                AboutRow(if (fa) "نام برنامه" else "App name", "Deutiv")
                AboutRow(if (fa) "نسخه" else "Version", "1.0.0")
                AboutRow(if (fa) "سازنده" else "Developer", "Mehdi Rahimi")
                AboutRow("GitHub", "github.com/ivise47/deutiv")
            }
        }
        Text(if (fa) "قابل استفاده به‌صورت آفلاین؛ بدون نیاز به حساب کاربری یا اینترنت." else "Offline-first. No account or internet connection is required.", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 18.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
@Composable private fun AboutRow(label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontWeight = FontWeight.SemiBold)
    }
}
