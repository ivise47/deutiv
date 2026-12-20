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
private data class Lesson(val number: Int, val title: String, val topics: List<String>, val explanation: String, val questions: List<Question>)

private val courseLessons = (1..12).map { n ->
    Lesson(
        n,
        if (n == 3) "Familie und Freunde" else "Lesson " + n,
        if (n == 3) listOf("Regular and irregular verbs", "Präteritum", "Adjective opposites", "Adjective endings") else listOf("Grammar topic 1", "Grammar topic 2"),
        if (n == 3) "This lesson covers regular and irregular verbs in the Präteritum, adjective opposites and adjective endings. Full textbook-based explanations, tables and examples will be inserted as the lesson pages are transcribed." else "The complete lesson notes will be added from the original Starten wir! A2 material. The app structure is ready for detailed explanations, examples and tables.",
        if (n == 3) listOf(
            Question("Which is the Präteritum form of haben for ich?", listOf("hatte", "habe", "hat", "habt"), 0, "The Präteritum form of haben for ich is hatte."),
            Question("Choose the correct form: ich ___ (sein).", listOf("bin", "war", "wäre", "gewesen"), 1, "The Präteritum form of sein for ich is war."),
            Question("What is the opposite of freundlich?", listOf("sympathisch", "unfreundlich", "glücklich", "praktisch"), 1, "Unfreundlich is the direct opposite of freundlich.")
        ) else emptyList()
    )
}

@Composable
private fun IvduApp() {
    var dark by remember { mutableStateOf(false) }
    var page by remember { mutableStateOf("home") }
    var lessonNo by remember { mutableIntStateOf(1) }
    val scheme = if (dark) darkColorScheme(primary = Color(0xFF9BC7FF), background = Color(0xFF10151D), surface = Color(0xFF19212C)) else lightColorScheme(primary = Color(0xFF245A9B), background = Color(0xFFF5F7FB), surface = Color.White)
    MaterialTheme(colorScheme = scheme) {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(page != "settings", { page = "home" }, icon = { Icon(Icons.Default.Book, null) }, label = { Text("Grammar") })
                    NavigationBarItem(page == "settings", { page = "settings" }, icon = { Icon(Icons.Default.Settings, null) }, label = { Text("Settings") })
                }
            }
        ) { inset ->
            AnimatedContent(page, transitionSpec = { fadeIn() togetherWith fadeOut() }, modifier = Modifier.padding(inset), label = "navigation") { p ->
                when (p) {
                    "levels" -> LevelsScreen({ page = "home" }, { page = "lessons" })
                    "lessons" -> LessonsScreen({ page = "levels" }, { lessonNo = it; page = "lesson" })
                    "lesson" -> LessonScreen(courseLessons[lessonNo - 1], { page = "lessons" }, { page = "quiz" })
                    "quiz" -> QuizScreen(courseLessons[lessonNo - 1], { page = "lesson" })
                    "settings" -> SettingsScreen(dark, { dark = it })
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
        Text("ivdu", fontSize = 44.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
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
                Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primaryContainer) { Text((i + 1).toString(), Modifier.padding(horizontal = 11.dp, vertical = 6.dp), fontWeight = FontWeight.Bold) }
                Text(topic, Modifier.padding(start = 12.dp))
            }
        }
        HorizontalDivider(Modifier.padding(vertical = 16.dp))
        Text("Grammar notes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(lesson.explanation, Modifier.padding(top = 10.dp), lineHeight = 25.sp)
        Card(Modifier.fillMaxWidth().padding(top = 14.dp), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("Examples and tables", fontWeight = FontWeight.Bold)
                Text("Detailed examples and grammar tables will be displayed here.", Modifier.padding(top = 8.dp))
            }
        }
        Button(quiz, Modifier.fillMaxWidth().padding(top = 24.dp), shape = RoundedCornerShape(14.dp)) {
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

@Composable private fun SettingsScreen(dark: Boolean, setDark: (Boolean) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Header("Settings")
        Text("Appearance", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("Choose app theme", fontWeight = FontWeight.SemiBold)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 12.dp)) {
                    FilterChip(!dark, { setDark(false) }, label = { Text("Light") }, leadingIcon = { Icon(Icons.Default.LightMode, null) })
                    FilterChip(dark, { setDark(true) }, label = { Text("Dark") }, leadingIcon = { Icon(Icons.Default.DarkMode, null) })
                }
            }
        }
        Text("About", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 24.dp))
        Card(Modifier.fillMaxWidth().padding(top = 10.dp), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
                AboutRow("App name", "ivdu")
                AboutRow("Version", "1.0.0")
                AboutRow("Developer", "Mehdi Rahimi")
                AboutRow("GitHub", "github.com/ivise47/deutiv")
            }
        }
        Text("Offline-first. No account or internet connection is required.", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 18.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
@Composable private fun AboutRow(label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontWeight = FontWeight.SemiBold)
    }
}
