# Deutiv 🇩🇪

**Deutiv** is an offline-first Android app for learning and reviewing German grammar at **A2 level**, based on the *Starten Via A2* course.

It combines Persian-friendly explanations, German examples with translations, structured grammar tables, and lesson-focused quizzes. Lessons and quizzes are included in the app, so you can study without an internet connection.

**معرفی فارسی**

دوتیو یک برنامهٔ اندرویدی برای یادگیری و مرور گرامر زبان آلمانی در سطح A2 و بر اساس کتاب *Starten Via A2* است. در این برنامه توضیحات فارسی، مثال‌های آلمانی همراه با ترجمه، جدول‌های آموزشی و آزمون‌های اختصاصی هر درس در یک محیط ساده و قابل استفاده به‌صورت آفلاین ارائه می‌شوند.

---

## Features | امکانات

- **12 lessons** following the *Starten Via A2* course sequence.
- Persian and English learning interface.
- Grammar explanations organized into focused sections.
- German examples paired with Persian translations.
- Separate grammar structure cards for sentence patterns and transformations.
- Reference tables for verb forms, grammatical cases, adjective endings, prepositions, and common mistakes.
- Multiple-choice quizzes for each lesson.
- Cumulative review questions covering previously studied lessons.
- Light and dark themes.
- Persian typography and right-to-left text support.
- Offline access to lessons and quizzes; no account required.

## Course outline | فهرست درس‌ها

| Lesson | German title | Main topics |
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

*This is a brief overview; the lessons cover additional grammar details and examples.*

## Download and installation | دریافت و نصب

1. Open the [Releases page](https://github.com/ivise47/deutiv/releases).
2. Download the APK attached to the latest release.
3. Open the APK on your Android device.
4. If prompted, allow your browser or file manager to install apps from this source.
5. Follow the Android installation instructions.

For safety, download APK files only from this repository's official Releases page. GitHub Actions artifacts are temporary build outputs and are not intended as permanent release downloads.

## Build from source | ساخت از کد منبع

### Requirements

- JDK 17
- Android SDK
- Android Gradle Plugin 8.7.3
- Gradle 8.9

Build a debug APK:

```bash
gradle assembleDebug
```

The APK is generated at:

```
app/build/outputs/apk/debug/app-debug.apk
```

The repository includes a GitHub Actions workflow to build the Android APK when changes are pushed to configured branches.

## Technology

- Kotlin
- Jetpack Compose
- Material 3
- Android Gradle Plugin 8.7.3
- Minimum supported Android version: Android 6.0 (API 23)

## Project links

- [Source code](https://github.com/ivise47/deutiv)
- [Report an issue / Send feedback](https://github.com/ivise47/deutiv/issues)
- [Download releases](https://github.com/ivise47/deutiv/releases)

## Font and licensing

The app uses the Vazirmatn font for Persian text. The font is distributed under the SIL Open Font License 1.1; see the font license included in the repository.

No project-wide open-source license has been specified yet. Until a license is added, the source code remains subject to the default copyright rules. The font's own license remains applicable to that font.
