# Changes Log - Mental Health Tracker Android

## Overview
This log documents repository hygiene updates performed on branch `review-fixes`.

## Changes Made
1. **`.gitignore` Hardening**:
   - Verified exclusions for all Android build outputs and artifacts:
     - Root and subproject build directories: `/build/`, `build/`, `app/build/`
     - Binaries and bundles: `*.apk`, `*.aab`, `*.aar`
     - Gradle caches and local secrets: `.gradle/`, `local.properties`
     - C++ and memory dumps: `.cxx/`, `*.hprof`
   - Verified `local.properties` is untracked and safely ignored.
2. **License**:
   - Confirmed `LICENSE` is present, valid MIT License authored to Prachi Zala (Copyright 2026).
3. **Gradle Wrapper Verification**:
   - Verified `gradle/wrapper/gradle-wrapper.properties` configuration: Gradle 8.5 with `validateDistributionUrl=true`.
   - Verified `gradle-wrapper.jar` integrity (SHA-256: `76805E32C009C0CF0DD5D206BDDC9FB22EA42E84DB904B764F3047DE095493F3`).
   - Verified execution via `./gradlew.bat --version` and `./gradlew.bat test --dry-run` (both exited 0, BUILD SUCCESSFUL).

## Manual Steps (Optional)
None required. Repository hygiene and build isolation are verified.
