# SALATI V7 — Build & Import Instructions (`docs/BUILD_INSTRUCTIONS.md`)

## 1. Klencod IDE / GitHub Actions Build (Recommended)
1. Extract `SALATI_V7_COMPLETE.zip` and open the `salati_pro` project folder in Klencod IDE.
2. Verify every file is under 180 KB (pre-verified for reliable GitHub Actions batch uploads).
3. Run Build APK (`./gradlew --no-daemon --build-cache --parallel :app:assembleDebug -x lint -x test`).
4. Target toolchain already configured:
   - JDK 17 (`sourceCompatibility = JavaVersion.VERSION_17`)
   - Android Gradle Plugin `8.6.1`, Kotlin `2.0.21`
   - `compileSdk = 34`, `targetSdk = 34`, `minSdk = 26`

## 2. Android Studio Build & Unit Tests
1. Open `salati_pro/` in Android Studio Ladybug (or Hedgehog+).
2. Sync Gradle and run unit tests:
   ```bash
   ./gradlew :app:testDebugUnitTest
   ```
   This executes `QiblaCalculatorTest.kt` (11 Qibla math tests) and `V7CoreLogicTest.kt` (7 V7 Khatma, Dhikr, Emotions, Prophetic Day, and Smart Hifz tests).
3. Build Debug APK:
   ```bash
   ./gradlew :app:assembleDebug
   ```
4. Build Release APK / AAB:
   Configure your signing keystore in `app/build.gradle.kts` and run `./gradlew :app:bundleRelease`.
