# Talkative Bible — Android source starter

Original Kotlin + Jetpack Compose Android project. Package: `com.outhebuilder.talkativebible`.

## Included in this first implementation foundation
- Original navy / warm ivory / gold visual identity
- Home navigation and devotional cards
- Local sample devotion content, save/unsave interaction
- Talking Bible language selector and Android TextToSpeech integration
- Prayer Center and Rosary mystery selection
- Daily Gospel, Angelo's Prayer and 3 O'clock Prayer entry screens
- Bible trivia interaction
- Settings language selector
- GitHub Actions workflow to build and upload a debug APK

## Important status
This is the **Phase 1 UI and interaction foundation**, not the finished production app. It does not yet include a complete Bible corpus, authenticated accounts, cloud synchronization, production notifications, admin CMS, full community backend, or approved translations/audio. The sample text is illustrative and must not be presented as the complete liturgical or biblical content.

## Build
Open in Android Studio with JDK 17 and Android SDK 35, or run:
`gradle assembleDebug`

The GitHub Actions workflow builds `app/build/outputs/apk/debug/app-debug.apk`.

## Planned implementation phases
1. Verify reference APK feature inventory and finish navigation/UI.
2. Integrate public-domain Douay-Rheims text, Latin text resources and licensed Tagalog/Cebuano translations.
3. Add robust offline database, bookmarks, reading history and progress.
4. Add scheduled reminders, audio controls and background playback.
5. Add secure accounts, cloud sync, moderation and admin content management.
6. Add accessibility, automated tests, signing and release APK.
