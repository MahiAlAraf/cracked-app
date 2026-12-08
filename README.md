# CRACKED (Android, personal use)

![logo](docs/logo.png)

Brutalist black-and-white study app: language courses, compiler, handwriting generator, daily quiz, certificates.
Kotlin + Jetpack Compose. Min Android 10 (API 29).

## Build the APK

**Option A: Android Studio (easiest)**
1. Install Android Studio. Open this folder (`File > Open`). Wait for Gradle sync.
2. `Build > Build Bundle(s) / APK(s) > Build APK(s)`.
3. The file is at `app/build/outputs/apk/debug/app-debug.apk`. Copy it to your phone and tap it
   (allow "install unknown apps" for your file manager when asked).

**Option B: command line** (needs JDK 17 and the Android SDK): `./gradlew assembleDebug`

**Option C: GitHub Actions**: push to a private repo, run the "Build APK" workflow, download the artifact.

## Set up the online features (Settings screen)

| Feature | What it needs |
|---|---|
| Compiler (Python, C, C++, Java, Rust, Go, Kotlin, Ruby, PHP) | A Judge0 server. Default is the public `https://ce.judge0.com` (rate limited, may change). You can point it at your own Judge0. |
| Compiler (JavaScript, HTML) | Nothing. Runs in an in-app WebView. |
| Handwriting: "Solve with AI", certificate line | Settings > AI Service: pick Anthropic, OpenAI, Gemini or any OpenAI-compatible server, then model + API key. Called straight from the phone. |
| Handwriting: "Write my text" | Nothing. Fully offline. |
| Certificate citation line | Optional. Uses the same API key; falls back to a fixed sentence without it. |

## Notes
- Java programs must use `public class Main`.
- Handwriting uses the phone's built-in cursive font. For a better look, put a handwriting `.ttf` at
  `app/src/main/assets/fonts/handwriting.ttf` (create the folders) and rebuild.
- Excel output holds the answers as text in a script font (Excel cannot hold handwriting images the way PDF/Docs/Image can).
- Certificates are stored on the phone permanently and can be re-downloaded as PDF, Docs or Image (saved to Downloads/Cracked).
- Delete History in Settings erases progress, points, streak and quiz records but keeps certificates.
- Levels per language: Beginner 0, Novice 20, Intermediate 50, Proficient 85, Advanced 110 points.
- Exam unlocks after all 6 lessons are marked complete; pass mark is 70% (7 of 10).

## Layout (bottom dock)
- **CODE**: Learn, Compiler (terminal), Daily Quiz, Certificates
- **STUDENT**: Handwriting assistant, Cover page generator
- **SETTINGS**: profile picture, name/email, 12 colour themes, alerts, API key, history, update check

## Updates
Every push to `main` builds a signed APK and publishes it under **Releases** (`v<run number>`).
All builds use the same signing key (`app/cracked-release.jks`), so each new APK installs over the old one
and keeps your progress. Keep the repo **private**: the key and its password are in the repo.
