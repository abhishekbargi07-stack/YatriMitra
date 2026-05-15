# Suggested Git Commit Timeline

Use as a **logical history** when publishing to GitHub (squash or cherry-pick as needed). Follow [Conventional Commits](https://www.conventionalcommits.org/).

---

## Phase 1 — Project bootstrap

```
chore: initialize Android project with Kotlin and Gradle 8.4
chore: configure AGP 8.2.2, compileSdk 34, and ViewBinding
feat: add Material theme and dark color palette
feat: add SplashActivity with AndroidX SplashScreen API
feat: add MainActivity with Navigation host and bottom navigation
```

## Phase 2 — Data layer

```
feat(data): add RouteEntity and StopEntity with Room annotations
feat(data): add Vehicle, VehiclePosition, Rider, and Arrival entities
feat(data): implement DAOs for all six tables
feat(data): create AppDatabase singleton and KSP configuration
feat(data): add DatabaseSeeder with Bangalore demo routes
feat(data): implement Route, Stop, Vehicle, Rider, and Arrival repositories
```

## Phase 3 — Domain / simulation

```
feat(domain): implement SimulationEngine with 100ms tick loop
feat(domain): add ETA, lerp, and distance helper functions
test: add SimulationEngineTest for ETA and interpolation
```

## Phase 4 — Presentation (MVVM)

```
feat(ui): add MelaViewModel and MelaViewModelFactory
feat(ui): wire StateFlow for routes, stops, and vehicle states
feat(ui): persist vehicle positions and log arrivals from engine
feat(ui): implement HomeFragment with route and stop adapters
feat(ui): add custom RouteView for stop and vehicle rendering
feat(ui): add simulation controls, speed slider, and rider registration
```

## Phase 5 — Secondary screens

```
feat(ui): add HistoryFragment with arrival RecyclerView
feat(ui): add StatsFragment with network statistics cards
feat(ui): connect bottom navigation to nav_graph destinations
```

## Phase 6 — Polish & docs

```
fix: prevent route re-selection from restarting engine unnecessarily
fix: throttle Room position upserts to every 500ms
style: refine route cards and arrival list item layouts
docs: add README with architecture overview and screenshots
docs: add ARCHITECTURE, APP_FLOW, DATABASE, and TESTING guides
chore: add .gitignore for Android Studio and Gradle
chore: add MIT LICENSE and CONTRIBUTING.md
```

## Phase 7 — Release prep (recommended next)

```
fix: share MelaViewModel across fragments via activityViewModels
refactor: rename MelaViewModel to YatriMitraViewModel
refactor: split HistoryFragment and StatsFragment into separate files
build: add Gradle wrapper scripts for CI
ci: add GitHub Actions workflow for test and assembleDebug
```

---

## Example single-release commit

```
feat: initial release of Yatri Mitra v1.0.0

MVVM transit assistant with Room, simulation engine, and custom route map.
Includes Track, History, and Stats screens with unit-tested ETA logic.
```
