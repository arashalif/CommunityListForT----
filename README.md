# T***** Community

An Android take-home project that shows T***** community members from the remote API and lets the user like or unlike each member. Liked member IDs are stored on the device, so the state remains after relaunching the app.

## APK

Download or open the debug APK here:

[apk/*-community-debug.apk](apk/tandem-community-debug.apk)

## Features

* Fetches community members from `https://XXXXXX2019.web.app/api/community_{page}.json`
* Supports pagination starting from page `1`
* Shows `NEW` for members with `referenceCnt == 0`
* Toggles liked state when a member card is tapped
* Persists liked member IDs locally with DataStore Preferences
* Keeps remote API data as the source of truth for member profile data

## Tech Stack

* Kotlin
* Jetpack Compose
* Material 3
* Kotlin Coroutines
* StateFlow
* Hilt
* Retrofit
* OkHttp logging interceptor
* Kotlin Serialization
* Jetpack DataStore Preferences
* Coil
* JUnit
* MockWebServer
* Compose UI testing

## Android Studio Setup

The project is a single-module Android application.

* Android Gradle Plugin: `8.13.2`
* Gradle wrapper: `9.4.1`
* Kotlin: `2.2.10`
* Java target: `17`
* Compile SDK: `36.1`
* Target SDK: `36`
* Min SDK: `23`


Let Android Studio sync Gradle, then run the `app` configuration.

## Run From Terminal

Build a debug APK:

```bash
./gradlew assembleDebug
```

Install on a connected device or emulator:

```bash
./gradlew installDebug
```

Run unit tests:

```bash
./gradlew testDebugUnitTest
```

Compile Android UI tests:

```bash
./gradlew :app:compileDebugAndroidTestKotlin
```

Run Android UI tests on a connected device or emulator:

```bash
./gradlew connectedDebugAndroidTest
```

## Architecture

The code is organized by feature layers inside the app module:

* `domain`: business models, repository contract, and use cases
* `data`: Retrofit API, DTOs, mappers, repository implementation, DataStore persistence, and Hilt modules
* `presentation`: Compose UI, UI state, intents, UI models, and ViewModel

The domain layer does not depend on Retrofit, DataStore, Hilt, DTOs, or Android framework classes. The repository combines remote member data with locally stored liked IDs and returns domain models to the rest of the app.

## Notes

The included APK is a debug build signed with the default Android debug signing config.
