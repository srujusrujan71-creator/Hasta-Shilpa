# Hasta-Shilpa

Android app for artisans with login/register, design trends, material tracking, blueprint browsing, price suggestions, and marketplace screens.

## Build

Use the Gradle wrapper from the project root:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat lintDebug
.\gradlew.bat testDebugUnitTest
```

The generated debug APK is written to:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Firebase Setup

Firebase config files are intentionally ignored by Git. Before building on a new machine, place your Firebase `google-services.json` file at:

```text
app/google-services.json
```

Do not commit real Firebase config or signing keys to GitHub.

## Java/Gradle

Use JDK 17 or 21 for Gradle builds. If Gradle accidentally uses a broken IDE runtime, set the Gradle JDK in Android Studio or set `JAVA_HOME` before running the wrapper.
