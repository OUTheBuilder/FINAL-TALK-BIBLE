# Reference APK inspection notes

Inspected file: `Daily Bible Devotion_7.0.3.apk`
Size: 89,227,053 bytes
ZIP entries: 2,541
DEX files: 7

Directly observed package contents include:
- AndroidX Compose artifacts, including Compose UI, Foundation, Material 3, Navigation Compose and Activity Compose.
- Kotlin and kotlinx-coroutines artifacts.
- AndroidX Room and DataStore artifacts.
- Firebase components including Firestore, Auth, Analytics, Crashlytics and In-App Messaging-related classes/resources.
- Salem Web Network SDK references, including `com.salemwebnetwork...`, `view_salem_ads`, and `salemBilling.db`.
- Google Play Billing-related resources.
- App assets include `devotionsScreen.jpeg`, `devoDetails.jpeg`, `comments.jpeg`, `about.html`, and `legal.html`.
- Font resources include Caviar Dreams and Montserrat families.

Limitations:
- The APK is a compiled package, not its original project or server source.
- A full behavioral inventory requires installing/running it and testing every screen and interaction.
- Packaged SDK references do not prove that every corresponding feature is enabled or used in every app session.
- The new app uses independently written code and original branding; no original code or proprietary content is copied.
