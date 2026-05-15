# Recommended Repository Structure

## Ideal GitHub layout

```text
YatriMitra/
├── .github/
│   ├── workflows/android-ci.yml
│   └── PULL_REQUEST_TEMPLATE.md
├── app/
│   ├── src/main/
│   │   ├── java/com/yatrimitra/
│   │   │   ├── data/
│   │   │   │   ├── db/
│   │   │   │   ├── dao/
│   │   │   │   ├── entity/
│   │   │   │   └── repository/
│   │   │   ├── domain/              # SimulationEngine (future)
│   │   │   ├── ui/
│   │   │   │   ├── activity/
│   │   │   │   ├── fragment/
│   │   │   │   ├── adapter/
│   │   │   │   ├── viewmodel/
│   │   │   │   └── widget/          # RouteView
│   │   │   ├── util/
│   │   │   ├── DatabaseSeeder.kt
│   │   │   └── YatriMitraApp.kt
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   ├── src/test/
│   └── build.gradle
├── docs/
│   ├── screenshots/
│   ├── ARCHITECTURE.md
│   └── ...
├── gradle/wrapper/
├── .gitignore
├── README.md
├── LICENSE
├── CONTRIBUTING.md
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Package naming (recommended refactor)

| Current | Target |
|---------|--------|
| `ui.MainActivity` | `ui.activity.MainActivity` |
| `fragment.OtherFragments` | `fragment.HistoryFragment` + `StatsFragment` |
| `util.SimulationEngine` | `domain.engine.SimulationEngine` |
| `DatabaseSeeder` | `data.seed.DatabaseSeeder` |

## Files to exclude from Git

See root `.gitignore` and [BUILD_AND_DEPLOY.md](BUILD_AND_DEPLOY.md).

## Branch strategy

| Branch | Purpose |
|--------|---------|
| `main` | Stable releases |
| `develop` | Integration |
| `feature/*` | Features |
| `fix/*` | Bugfixes |

## Release assets

Attach to GitHub Releases:

- `app-release.apk` or `app-release.aab`  
- `CHANGELOG.md`  
- Screenshots zip optional
