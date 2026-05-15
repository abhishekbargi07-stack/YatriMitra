# Yatri Mitra

**Smart public transport assistance for routes, stops, arrivals, and live-style vehicle tracking.**

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.22-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android](https://img.shields.io/badge/Android-API%2026%2B-3DDC84?logo=android&logoColor=white)](https://developer.android.com/)
[![Architecture](https://img.shields.io/badge/Architecture-MVVM-orange)](docs/ARCHITECTURE.md)
[![Database](https://img.shields.io/badge/Database-Room-4285F4?logo=sqlite&logoColor=white)](docs/DATABASE.md)

---

## Project Overview

**Yatri Mitra** (*Travel Companion*) is an Android application that helps commuters understand bus/auto routes, select boarding stops, estimate arrival times (ETA), and review transport activity history—all with **offline-first** local storage.

The app ships with seeded Bangalore-style demo corridors (Vijayanagar–Majestic, Village feeder, Hebbal–KR Puram) and a **simulation engine** that moves vehicles along normalized route positions, logs arrivals to Room, and drives a custom canvas route map.

---

## Problem Statement

Public transport users often lack:

- Clear visibility into which stops belong to a route
- Reliable ETA when vehicles are not GPS-tracked in real time
- A simple history of arrivals for planning and trust
- Offline access to route and stop metadata

---

## Proposed Solution

Yatri Mitra combines:

1. **Structured route & stop data** in Room (6 tables, foreign keys)
2. **MVVM + Repository** layers exposing `StateFlow` to Fragments
3. **SimulationEngine** for demo/research-grade vehicle movement and ETA
4. **Single-Activity navigation** with bottom tabs (Track · History · Stats)
5. **Custom `RouteView`** for stop markers, vehicle icons, and smooth `lerp` animation

---

## Features

| Feature | Description |
|--------|-------------|
| Route management | Horizontal route cards with corridor name, distance, and color accent |
| Stop tracking | Boarding-stop list with progress %; syncs with custom route map |
| Arrival simulation | START / PAUSE / + AUTO controls; adjustable speed slider |
| ETA display | Formula-based ETA to selected stop with color-coded urgency |
| Statistics dashboard | Routes, vehicles, total arrivals |
| Transport history | Chronological arrival log (vehicle ID, stop, timestamp) |
| Rider registration | Optional name registration at selected stop |
| Offline storage | Room SQLite; seeded on first launch |
| Navigation | Jetpack Navigation Component + Material Bottom Navigation |
| Unit tests | `SimulationEngine` lerp, ETA, distance helpers |

---

## Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Kotlin |
| UI | XML layouts, ViewBinding, Material Components |
| Architecture | MVVM, Repository pattern |
| Async | Kotlin Coroutines, StateFlow, SharedFlow |
| Database | Room 2.6 (KSP) |
| Navigation | Navigation Component 2.7 |
| Build | Gradle 8.4, AGP 8.2.2 |
| Testing | JUnit 4, kotlinx-coroutines-test |

---

## Architecture Overview

```
┌─────────────────────────────────────────────────────────────┐
│  UI Layer                                                    │
│  SplashActivity → MainActivity → Fragments (Track/History/Stats) │
│  RouteView · RecyclerView Adapters · ViewBinding             │
└──────────────────────────┬──────────────────────────────────┘
                           │ StateFlow / events
┌──────────────────────────▼──────────────────────────────────┐
│  ViewModel (MelaViewModel)                                   │
│  Route selection · Simulation control · Stats aggregation    │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│  Repository Layer                                            │
│  Route · Stop · Vehicle · Rider · Arrival                     │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│  Room (AppDatabase) — 6 tables                               │
└─────────────────────────────────────────────────────────────┘

        SimulationEngine ←→ ViewModel (tick 100ms, arrivals)
```

Detailed diagrams: [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md)

---

## MVVM (Brief)

- **Model:** Room entities + `SimulationEngine` domain logic  
- **View:** Fragments observe `StateFlow`; no direct DB access  
- **ViewModel:** `MelaViewModel` merges repos + engine; survives rotation via `viewModels()` factory  

See [docs/APP_FLOW.md](docs/APP_FLOW.md#mvvm-workflow).

---

## Room Database (Brief)

| Table | Purpose |
|-------|---------|
| `routes` | Route metadata, length, color |
| `stops` | Stops per route (normalized `position` 0–1) |
| `vehicles` | Vehicle registry per route |
| `vehicle_positions` | Persisted simulation positions |
| `riders` | Optional rider registrations |
| `arrivals` | Arrival event log |

See [docs/DATABASE.md](docs/DATABASE.md).

---

## Screenshots

| Track (Home) | Arrival History | Network Statistics |
|:---:|:---:|:---:|
| ![Track](docs/screenshots/01-track.png) | ![History](docs/screenshots/02-history.png) | ![Stats](docs/screenshots/03-stats.png) |

*Splash uses AndroidX SplashScreen API (system splash). IDE layout preview: `docs/screenshots/04-android-studio.png`*

---

## Installation

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or newer  
- JDK 17  
- Android SDK 34  
- Emulator or physical device (API 26+)

### Steps

```bash
git clone https://github.com/abhishekbargi07-stack/YatriMitra.git
cd YatriMitra
```

1. Open the project folder in **Android Studio**.  
2. Wait for **Gradle Sync** (Android Studio will download the Gradle wrapper if missing).  
3. If `gradlew` is absent, run **File → Sync Project with Gradle Files** or generate wrapper: `gradle wrapper`.  
4. Select a device/emulator → **Run** ▶.

---

## Build Instructions

```bash
# Debug APK (from project root, after wrapper exists)
./gradlew assembleDebug

# Release APK (configure signing first — see docs/BUILD_AND_DEPLOY.md)
./gradlew assembleRelease

# Unit tests
./gradlew test
```

Output: `app/build/outputs/apk/debug/app-debug.apk`

Full CI/release checklist: [docs/BUILD_AND_DEPLOY.md](docs/BUILD_AND_DEPLOY.md)

---

## Project Structure

```
YatriMitra/
├── app/
│   ├── src/main/java/com/yatrimitra/
│   │   ├── data/          # db, dao, entity, repository
│   │   ├── ui/            # activities, fragments, adapters, RouteView
│   │   ├── util/          # SimulationEngine
│   │   ├── DatabaseSeeder.kt
│   │   └── YatriMitraApp.kt
│   ├── src/main/res/      # layouts, navigation, values
│   └── src/test/          # unit tests
├── docs/                  # architecture, testing, evaluation
├── gradle/wrapper/
├── build.gradle
├── settings.gradle
└── README.md
```

---

## Documentation Index

| Document | Contents |
|----------|----------|
| [ARCHITECTURE.md](docs/ARCHITECTURE.md) | MVVM, DB, navigation, mermaid diagrams |
| [APP_FLOW.md](docs/APP_FLOW.md) | App flow, simulation engine, repositories |
| [DATABASE.md](docs/DATABASE.md) | Schema, DAOs, data flow |
| [TESTING.md](docs/TESTING.md) | Tests + manual QA checklist |
| [BUILD_AND_DEPLOY.md](docs/BUILD_AND_DEPLOY.md) | Release readiness, signing, CI |
| [CODE_QUALITY.md](docs/CODE_QUALITY.md) | Refactoring & production suggestions |
| [EVALUATION.md](docs/EVALUATION.md) | Internship reviewer scorecard |
| [PROJECT_DESCRIPTIONS.md](docs/PROJECT_DESCRIPTIONS.md) | GitHub, resume, LinkedIn copy |
| [GIT_COMMIT_TIMELINE.md](docs/GIT_COMMIT_TIMELINE.md) | Suggested commit history |

---

## Future Enhancements

- Live GPS / GTFS real-time feeds  
- Google Maps polylines & stop pins  
- Firebase Auth + Cloud Firestore sync  
- Push notifications for “vehicle arriving”  
- AI route suggestions & crowd levels  
- Voice assistant (Hindi/Kannada)  
- Light/dark theme toggle in settings  

---

## Contributing

Contributions are welcome. Please read [CONTRIBUTING.md](CONTRIBUTING.md) before opening a PR.

1. Fork the repository  
2. Create a feature branch (`git checkout -b feature/amazing-feature`)  
3. Commit with [conventional messages](docs/GIT_COMMIT_TIMELINE.md)  
4. Open a Pull Request  

---

## License

This project is licensed under the **MIT License** — see [LICENSE](LICENSE).

---

## Author

Developed as a portfolio / internship-ready Android project demonstrating MVVM, Room, Coroutines, and custom UI.

**Package:** `com.yatrimitra` · **Version:** 1.0.0
