# ASTROLOG

ASTROLOG is an Android-first launcher project for Minecraft: Java Edition.

## Current milestone
This repository starts the native Android application and automated APK build pipeline. The first build is a launcher shell; Minecraft runtime installation/launch, Microsoft sign-in, mod-loader installation, and Modrinth downloads are separate integration milestones and are not yet implemented.

## Build an APK
1. Open the **Actions** tab.
2. Select **Build ASTROLOG APK**.
3. Run the workflow (or push a commit to `main`).
4. Download the `ASTROLOG-debug-apk` artifact from the completed run.

## Development
- Android / Kotlin
- Jetpack Compose
- JDK 17
- Gradle 8.9
