<div align="center">

<img src="docs/icon.png" alt="Indoventure icon" width="96" height="96">

# Indoventure

**Discover cultural sites, nature, beaches and more across Indonesia.**

![Kotlin](https://img.shields.io/badge/Kotlin-2.2-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?logo=jetpackcompose&logoColor=white)
![Android](https://img.shields.io/badge/Android-minSdk_24-3DDC84?logo=android&logoColor=white)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
![Last commit](https://img.shields.io/github/last-commit/Jiiooo/Indoventure?logo=github)

[🎬 Demo](#-demo) · [📸 Screenshots](#-screenshots) · [🚀 Getting started](#-getting-started) · [🐞 Report a bug](https://github.com/Jiiooo/Indoventure/issues/new)

<img src="docs/demo.gif" alt="Indoventure demo: welcome, home, favorite, destination detail, category" width="280">

</div>

## 📑 Table of contents

- [Demo](#-demo) · [Screenshots](#-screenshots) · [Features](#-features)
- [App flow](#-app-flow) · [Tech stack](#-tech-stack)
- [Getting started](#-getting-started) · [Project structure](#-project-structure)
- [Roadmap & known limitations](#-roadmap--known-limitations) · [FAQ](#-faq--troubleshooting) · [Credits](#-credits--license)

An Android app for exploring tourist destinations in Indonesia: cultural sites, nature reserves, beaches, religious tourism, shopping, sports, and more. Built with Kotlin and Jetpack Compose (Material 3).

> [!NOTE]
> A team project, built together by [Sassan20](https://github.com/Sassan20) and [Jiiooo](https://github.com/Jiiooo). The UI text is in Indonesian.

## 🎬 Demo

Recorded on an Android emulator: welcome screen → guest entry → favoriting a destination → detail → category list.

<div align="center"><img src="docs/demo.gif" alt="Demo GIF" width="280"></div>

<p align="right"><a href="#indoventure">↑ back to top</a></p>

## 📸 Screenshots

<p>
  <img src="docs/screenshots/welcome.png" width="180" alt="Welcome screen">
  <img src="docs/screenshots/home.png" width="180" alt="Home with categories">
  <img src="docs/screenshots/detail.png" width="180" alt="Destination detail">
  <img src="docs/screenshots/category.png" width="180" alt="Category list">
  <img src="docs/screenshots/home-dark.png" width="180" alt="Home in dark theme">
</p>

<p align="right"><a href="#indoventure">↑ back to top</a></p>

## ✨ Features

<details open>
<summary><b>🧭 Explore</b></summary>

- 🏠 Home screen with featured cultural sites and category chips (9 categories).
- 🗂️ Per-category lists, with an empty state when there is no data yet.
- 🖼️ Destination detail: photo gallery, description, and tabs for location (Google Maps) and reviews.
</details>

<details>
<summary><b>❤️ Personal</b></summary>

- ❤️ Favorites (kept in memory while the app is running).
- ➕ Add-destination form with a photo picker and validation.
- 👤 Account: profile, edit profile, sign out.
</details>

<details>
<summary><b>🤖 Assistant & polish</b></summary>

- 💬 Travel assistant (an IBM Watson widget in a WebView).
- 🌗 Light and dark themes, edge-to-edge layout, and touch targets of at least 48dp with accessibility descriptions.
</details>

<p align="right"><a href="#indoventure">↑ back to top</a></p>

## 🧭 App flow

Navigation routes are defined in `navigation/Screen.kt` and wired in `ui/App.kt` (start destination: `welcome`).

```mermaid
flowchart TD
    W[Welcome] -->|Masuk| L[Login] --> H
    L --> S[Sign up]
    W -->|Masuk sebagai tamu| H[Home]
    H --> C[Category list] --> D[Destination detail]
    H --> D
    D --- DT[Detail / Lokasi / Ulasan tabs]
    H --> CH[Travel assistant chat]
    H --> F[Favorites]
    H --> A[Add destination]
    H --> P[Profile] --> E[Edit profile]
```

<p align="right"><a href="#indoventure">↑ back to top</a></p>

## 🛠️ Tech stack

| Area | Technology |
|---|---|
| Language | ![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white) 2.2 |
| UI | ![Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?logo=jetpackcompose&logoColor=white) + Material 3, Navigation Compose |
| Images | Coil |
| Maps & location | Maps Compose, Google Play Services Location |
| Build | ![Gradle](https://img.shields.io/badge/Gradle-02303A?logo=gradle&logoColor=white) (Kotlin DSL, version catalog), AGP 8.13 |
| Platform | `minSdk` 24, `compileSdk`/`targetSdk` 36 |

<p align="right"><a href="#indoventure">↑ back to top</a></p>

## 🚀 Getting started

**Prerequisites:** Android Studio (recent) or JDK 17+ with the Android SDK, and an emulator or device.

```bash
git clone https://github.com/Jiiooo/Indoventure.git
cd Indoventure
./gradlew installDebug
```

Build a debug APK / run unit tests:

```bash
./gradlew assembleDebug
./gradlew test
```

<details>
<summary><b>🔑 Google Maps API key (optional)</b></summary>

Add the key to `local.properties` in the project root (already in `.gitignore`):

```properties
MAPS_API_KEY=your_key_here
```

Create a key in the [Google Cloud Console](https://console.cloud.google.com/google/maps-apis) (Maps SDK for Android) and restrict it to the package `com.indoventure.indoventure`.
</details>

<details>
<summary><b>🔥 Firebase (optional)</b></summary>

`app/google-services.json` is not stored in the repository. The `google-services` plugin is only applied when that file exists, so the build works without it. To use your own Firebase project, download `google-services.json` from it and place it in `app/`.
</details>

> [!WARNING]
> Maps need your own key. Without a `MAPS_API_KEY` the app still runs; the Location tab shows a button that opens the place in another maps app instead.

<p align="right"><a href="#indoventure">↑ back to top</a></p>

## 🗂️ Project structure

<details>
<summary>Show tree</summary>

```
app/src/main/java/com/indoventure/indoventure/
├── MainActivity.kt
├── data/         # Destination model, static sample data, favorites
├── navigation/   # Screen routes, bottom bar
└── ui/
    ├── App.kt        # NavHost
    ├── components/   # Shared composables
    ├── screens/      # Welcome, auth, home, lists, detail, map, add, profile, chat
    └── theme/        # Color, Theme, Type
docs/                 # README assets (demo GIF, screenshots)
```
</details>

## 🗺️ Roadmap & known limitations

- [x] Home, categories, detail with gallery, map and reviews tabs
- [x] Light/dark themes and accessibility labels
- [ ] A real backend: destination data is static sample data (`data/DestinationData.kt`)
- [ ] Real authentication: sign-in and sign-up are demo screens
- [ ] Persist favorites (they live in memory only)
- [ ] Replace the Watson widget, which loads a script from the internet and may be blank if that service is shut down
- [ ] Add UI tests (only the template example tests exist)

## ❓ FAQ / troubleshooting

<details>
<summary><b>"SDK location not found" when building</b></summary>

Open the project in Android Studio, or set the `ANDROID_HOME` environment variable (or `sdk.dir` in `local.properties`).
</details>

<details>
<summary><b>The Location tab shows no map</b></summary>

No `MAPS_API_KEY` is configured; see the API key section above.
</details>

<details>
<summary><b>The travel assistant screen is blank</b></summary>

It loads an IBM Watson script from the internet; check connectivity, or the service may have been shut down.
</details>

<p align="right"><a href="#indoventure">↑ back to top</a></p>

## 👥 Credits & license

Built by [Sassan20](https://github.com/Sassan20) and [Jiiooo](https://github.com/Jiiooo). Released under the [MIT](LICENSE) license.
