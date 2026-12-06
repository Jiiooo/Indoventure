# Indoventure

An Android app for exploring tourist destinations in Indonesia: cultural sites, nature reserves, beaches, religious tourism, shopping, sports, and more. Built with Kotlin and Jetpack Compose (Material 3).

> A team project, built together by [Sassan20](https://github.com/Sassan20) and [Jiiooo](https://github.com/Jiiooo).

<p>
  <img src="docs/screenshots/welcome.png" width="180" alt="Welcome screen">
  <img src="docs/screenshots/home.png" width="180" alt="Home with categories">
  <img src="docs/screenshots/detail.png" width="180" alt="Destination detail">
  <img src="docs/screenshots/category.png" width="180" alt="Category list">
  <img src="docs/screenshots/home-dark.png" width="180" alt="Home in dark theme">
</p>

## Features

- Home screen with featured cultural sites and category chips (9 categories).
- Per-category lists, with an empty state when there is no data yet.
- Destination detail: photo gallery, description, and tabs for location (Google Maps) and reviews.
- Favorites (kept in memory while the app is running).
- Add-destination form with a photo picker and validation.
- Account: profile, edit profile, sign out.
- Travel assistant (an IBM Watson widget in a WebView).
- Light and dark themes, edge-to-edge layout, and touch targets of at least 48dp with accessibility descriptions.

## Tech stack

Kotlin 2.2, Jetpack Compose + Material 3, Navigation Compose, Coil, Maps Compose, Google Play Services Location, and Gradle (Kotlin DSL) with a version catalog, AGP 8.13. `minSdk` 24, `compileSdk`/`targetSdk` 36.

## Running the app

1. Open the project in a recent version of Android Studio, or use JDK 17+ for Gradle.
2. (Optional) Add a Google Maps key so the **Location** tab shows a map. Add it to `local.properties` in the project root (this file is already in `.gitignore`):

   ```properties
   MAPS_API_KEY=your_key_here
   ```

   Create a key in the [Google Cloud Console](https://console.cloud.google.com/google/maps-apis) (Maps SDK for Android) and restrict it to the package `com.indoventure.indoventure`. Without a key the app still runs; the Location tab shows a button that opens the place in another maps app instead.
3. Build and install:

   ```bash
   ./gradlew installDebug
   ```

### Firebase

`app/google-services.json` is not stored in the repository. The `google-services` plugin is only applied when that file exists, so the build works without it. To use your own Firebase project, download `google-services.json` from it and place it in `app/`.

## Notes

- Destination data is static sample data (`data/DestinationData.kt`); there is no backend yet.
- Sign-in and sign-up are demo screens without real authentication.
- The travel assistant widget loads an IBM Watson script from the internet; if that service has been shut down, the screen is blank.

## License

[MIT](LICENSE)
