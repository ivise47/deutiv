# Deutiv 🇩🇪

**Deutiv** is an offline-first Android app for learning and reviewing German grammar at **A2 level**, based on the *Starten Via A2* course.

Deutiv brings Persian-friendly explanations, German examples, structured grammar references, and lesson-focused quizzes together in one simple mobile app. The learning content is bundled in the app, so an internet connection is not required for normal study.

**فارسی:**  
دوتیو یک برنامهٔ اندرویدی برای یادگیری و مرور گرامر زبان آلمانی در سطح A2 است که بر اساس کتاب *Starten Via A2* طراحی شده است. این برنامه توضیحات فارسی، مثال‌های آلمانی همراه با ترجمه، جدول‌های آموزشی و آزمون‌های درس‌محور را در محیطی ساده و آفلاین ارائه می‌کند.

---

## Features | امکانات

- **12 A2 lessons** following the course sequence.
- **Bilingual interface and study content** in Persian and English.
- **Grammar explanations** organized into focused learning sections.
- **German examples with translations** shown alongside the relevant grammar topic.
- **Structured grammar cards and tables** for sentence patterns, verb forms, cases, adjective endings, prepositions, and common mistakes.
- **Lesson quizzes** with multiple-choice questions and explanatory feedback.
- **Cumulative review questions** to practise material from earlier lessons.
- **Light and dark themes.**
- **Persian-friendly typography and right-to-left layout.**
- **Offline learning:** lessons and quizzes are included in the app; no account is required.

## Course outline | فهرست درس‌ها

| Lesson | German title | Main theme |
|---:|---|---|
| 1 | Starten wir! | Course foundations and everyday communication |
| 2 | Gut aussehen | Appearance and describing people |
| 3 | Familie und Freunde | Past tense and talking about people |
| 4 | Die Ferienwohnung | Location, direction, and two-way prepositions |
| 5 | Guten Appetit | Indefinite pronouns and polite requests |
| 6 | Trends & mehr | Reflexive verbs and prepositional verbs |
| 7 | Schule und Beruf | Modal verbs, clauses, and expressing reasons |
| 8 | Gesundheit und Glück | Dative/accusative objects and adjective forms |
| 9 | Freie Zeit | Adjective declension and everyday activities |
| 10 | So macht es Spaß! | Materials, genitive, and lassen |
| 11 | Welt im Wandel | Comparisons and additional sentence structures |
| 12 | Ab in den Urlaub | Place, direction, and prepositional adverbs |

*The outline is a short orientation, not a complete list of every grammar point in each lesson.*

## Download and installation | دریافت و نصب

1. Open the **Releases** section of this repository.
2. Download the APK attached to the release.
3. Open the downloaded APK on your Android device.
4. If Android asks for permission, allow installation from the app or browser you used to download it.
5. Continue with the Android installation prompt.

Only install APK files published in this repository's Releases section. GitHub Actions artifacts are temporary build outputs and are not the recommended permanent download.

## Build from source | ساخت از کد منبع

Requirements:
- JDK 17
- Android SDK / Android Gradle Plugin 8.7.3
- Gradle 8.9

Build a debug APK:

```bash
gradle assembleDebug
```

The generated APK is located at:

```
app/build/outputs/apk/debug/app-debug.apk
```

The repository includes a GitHub Actions workflow that builds the debug APK when code is pushed to the configured branches.

## Technology

- Kotlin
- Jetpack Compose
- Material 3
- Android Gradle Plugin 8.7.3
- Minimum Android version: Android 6.0 (API 23)

## Project links

- **Repository:** https://github.com/ivise47/deutiv
- **Issues and feedback:** https://github.com/ivise47/deutiv/issues
- **Releases:** https://github.com/ivise47/deutiv/releases

## Language and font

The app includes the Vazirmatn font for Persian text. The font is distributed under the SIL Open Font License 1.1; see the font license included in the repository.

## License

No project-wide open-source license has been specified yet. Unless a license is added to this repository, the source code remains subject to the default copyright rules. The bundled Vazirmatn font retains its own license.
