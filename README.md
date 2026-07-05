<div align="center">

# 📖 Ultra Dictionary

### A powerful AI-powered English dictionary app built with Jetpack Compose

[![Android](https://img.shields.io/badge/Platform-Android-green?logo=android)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple?logo=kotlin)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-blue?logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-24-orange)](https://developer.android.com/tools/releases/platforms)
[![License](https://img.shields.io/badge/License-MIT-brightgreen)](LICENSE)

</div>

---

## 🌟 About

Ultra Dictionary is a feature-rich English dictionary app that goes beyond simple definitions. It combines multiple data sources — Free Dictionary API, DuckDuckGo Instant Answers, and YouTube — to give you a complete understanding of any word, all in a beautiful Material 3 interface.

---

## ✨ Features

### 🔍 Smart Word Search
- Instant word lookup with a clean search bar
- Auto-focus on the search field when the app opens
- **Voice search** — speak the word instead of typing (speech recognition)
- Keyboard search action support (press Enter to search)

### 📝 Rich Word Details
- **Multiple definitions** grouped by part of speech (noun, verb, adjective, etc.)
- **Phonetic pronunciation** displayed in IPA format (e.g., `/ˈæp.əl/`)
- **Audio pronunciation** — tap the speaker icon to hear the word spoken aloud
- **Slow & normal playback speed** for pronunciation audio
- **Usage examples** for each definition shown with 💡
- **Synonyms & Antonyms** listed per meaning
- **Word origin / etymology** when available
- **Copy word** to clipboard with one tap

### 🧠 AI Topic Explanation
- Contextual topic explanation powered by **DuckDuckGo Instant Answer API**
- Goes beyond the dictionary — gives you a broader understanding of the concept
- Shown as a dedicated "Topic Explanation" card below definitions

### 🎬 Related YouTube Videos
- Automatically fetches **up to 5 related YouTube videos** for every searched word
- Embedded **YouTube player** directly in the app (no need to open browser)
- Tap any video to watch it — opens in YouTube app or browser
- Video thumbnail, title, and channel name displayed

### ❤️ Favorites & History
- **Save favorite words** to revisit later (stored locally with Room)
- **Search history** — tracks your last 20 searched words
- **Clear history** with a confirmation dialog from Settings

### 🎨 Theming & Customization
- **Light / Dark / System** theme options — switch from Settings
- Follows system theme automatically by default
- **Adjustable definition text size** via a slider (12sp – 24sp)
- Beautiful gradient cards throughout the UI

### 🗂️ Navigation Drawer
- Smooth **modal navigation drawer** with animated settings icon
- Quick access to **Home** and **Settings** screens
- Animated settings gear icon with pulse + rotation effect

### ⚙️ Settings Screen
- Clear search history (with confirmation)
- Theme selector (Light / Dark / System)
- Font size slider for definitions
- **Connect with Developer** — YouTube, GitHub, Instagram, Website links
- **Contact Us** — direct email link
- **Legal** — Terms & Conditions, Privacy Policy, Disclaimer

### 🏗️ Error Handling
- Friendly error card when a word is not found
- Fallback to DuckDuckGo when the primary Dictionary API fails
- Silent failure for video fetch — main content always shows

---

## 📸 Screenshots

> *(Add screenshots here)*

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI Framework | Jetpack Compose |
| Design System | Material Design 3 |
| Architecture | MVVM (ViewModel + StateFlow) |
| Networking | Retrofit 2 + Gson |
| Async | Kotlin Coroutines |
| Navigation | Navigation Compose |
| Local Storage | Room Database |
| YouTube Player | AndroidYouTubePlayer |
| Min SDK | API 24 (Android 7.0) |
| Target SDK | API 36 |

---

## 📡 APIs Used

| API | Purpose |
|---|---|
| [Free Dictionary API](https://dictionaryapi.dev/) | Word definitions, phonetics, synonyms, antonyms, audio |
| [DuckDuckGo Instant Answer API](https://api.duckduckgo.com/) | AI topic explanations & fallback definitions |
| [YouTube Data API v3](https://developers.google.com/youtube/v3) | Related educational videos |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- Android SDK 24+
- A [YouTube Data API v3 key](https://console.cloud.google.com/)

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/aakashkailashiya/Ultra-Dictionary.git
   cd Ultra-Dictionary
   ```

2. **Add your YouTube API Key to `local.properties`**
   ```properties
   YOUTUBE_API_KEY=your_youtube_api_key_here
   ```
   > ⚠️ `local.properties` is in `.gitignore` — your key will never be committed.

3. **Open in Android Studio and run**

   Click **Run ▶️** or use `Shift + F10`

---

## 🏗️ Project Structure

```
app/src/main/java/com/ultra/dictionary/
├── MainActivity.kt          # Entry point, drawer & theme setup
├── AppNavigation.kt         # Navigation graph (Home, Settings)
├── DictionaryScreen.kt      # Main search & word display UI
├── DictionaryViewModel.kt   # Business logic, API calls, state
├── DrawerContent.kt         # Animated navigation drawer
├── SettingsScreen.kt        # Theme, text size, links, legal
├── ApiService.kt            # Retrofit interfaces (Dictionary, DDG, YouTube)
├── AppDatabase.kt           # Room DAO (history, favorites)
├── WordEntity.kt            # Room entities
├── models.kt                # Data models (WordEntry, Meaning, Video, etc.)
├── YoutubePlayer.kt         # Embedded YouTube player composable
└── ui/theme/                # Color, Typography, Theme
```

---

## 🔐 API Key Security

The YouTube API key is stored in `local.properties` (excluded from version control) and injected at build time via `BuildConfig`. It is never hardcoded in the source code.

```kotlin
// Access in code
val apiKey = BuildConfig.YOUTUBE_API_KEY
```

---

## 📄 License

```
MIT License — Copyright (c) 2025 Aakash Kailashiya
```

---

## 👤 Developer

**Aakash Kailashiya**

[![YouTube](https://img.shields.io/badge/YouTube-FF0000?logo=youtube&logoColor=white)](https://www.youtube.com/@akashkailashiya)
[![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/aakashkailashiya)
[![Instagram](https://img.shields.io/badge/Instagram-E4405F?logo=instagram&logoColor=white)](https://www.instagram.com/akash_kailashiya/)

---

<div align="center">
⭐ If you found this project helpful, give it a star!
</div>
