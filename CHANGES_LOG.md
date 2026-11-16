# Changes Log - Mental Health Tracker Android

## Overview
This log documents the testing, CI, and documentation upgrades performed on branch `review-fixes` for Work Package 3.

## Changes Made
1. **Espresso Instrumented UI Testing:**
   - Configured Espresso dependencies in `app/build.gradle`:
     * `androidx.test.ext:junit:1.1.5`
     * `androidx.test.espresso:espresso-core:3.5.1`
     * `androidx.test:rules:1.5.0`
   - Added instrumented UI test `MainActivityTest.java` under `app/src/androidTest/java/com/mentalhealth/tracker/`:
     * Validates `MainActivity` launch and header visibility (`tvGreeting`, `tvDate`, `tvStreak`, `tvCurrentMood`).
     * Validates all four interactive dashboard cards exist and render (`cardRelax`, `cardBreath`, `cardJournal`, `cardHistory`).
     * Validates navigation triggers and back stack behavior for Relax and Journal activities.
   - Verified compilation via `./gradlew compileDebugAndroidTestJavaWithJavac` (BUILD SUCCESSFUL).

2. **SQLite Database Contract Testing:**
   - Added `DatabaseContractTest.java` under `app/src/test/java/com/mentalhealth/tracker/`:
     * Validates database name (`MentalHealth.db`) and version (`2`).
     * Validates `mood_logs` schema contract and columns (`id`, `mood`, `note`, `date`, `timestamp`).
     * Validates `journal_entries` schema contract and columns (`id`, `title`, `content`, `sentiment`, `emotion`, `date`, `timestamp`).
     * Validates table creation DDL statements integrity.
   - Verified execution via `./gradlew test` (BUILD SUCCESSFUL in 38s, all unit tests passing).

3. **Android Studio Setup Guide & Documentation:**
   - Updated `README.md` with a comprehensive step-by-step guide for developers using Android Studio:
     * Project import and directory selection.
     * JDK 17 configuration in Android Studio settings.
     * Gradle project sync and dependency indexing.
     * AVD (Android Virtual Device) creation and launch.
     * Running the app on emulators and physical devices.
     * Executing local unit tests and Espresso instrumented tests in Android Studio.
   - Updated repository structure tree in `README.md` to document the new `androidTest/` and `test/` suites.

4. **Repository Hygiene (Carried Forward):**
   - Verified `.gitignore` exclusions for `/build/`, `*.apk`, `*.aab`, `.gradle/`, and `local.properties`.
   - Verified valid MIT License authored to Prachi Zala.
   - Verified Gradle 8.5 wrapper integrity.

## Verification
- Local unit test execution: `./gradlew test` -> **BUILD SUCCESSFUL**.
- Instrumented test compilation: `./gradlew compileDebugAndroidTestJavaWithJavac` -> **BUILD SUCCESSFUL**.

## Manual Steps (Optional)
- To run Espresso UI tests on a live device or emulator: connect an active device/AVD and run `./gradlew connectedAndroidTest`.
