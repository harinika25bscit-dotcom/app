# Learnova — Cultural & Historical Heritage Learning App

**Learnova** is an educational Android application built with Jetpack Compose and Material 3 that helps users **discover, understand, explore, and preserve** cultural and historical heritage.

## Key Features
- **Discover (Home)**: Daily Heritage Spotlight, learning progress tracker, best quiz score summary, and curated featured heritage sites.
- **Explore**: Searchable and filterable catalog across **Monuments**, **Living Traditions**, and **Civilizations**.
- **Understand (Site Details)**: Historical overviews, key architectural/cultural highlights, UNESCO/era metadata, and "Did You Know?" facts.
- **Preserve & Engage**: Interactive Heritage Quiz with instant explanations, bookmarking, and completion tracking persisted locally via Jetpack DataStore.

## Tech Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose + Material 3
- **Navigation**: Navigation Compose
- **Persistence**: Jetpack DataStore Preferences
- **Build System**: Gradle (Android Studio)

## Build APK
```powershell
.\gradlew.bat assembleDebug
```
Output APK: `app/build/outputs/apk/debug/app-debug.apk`
