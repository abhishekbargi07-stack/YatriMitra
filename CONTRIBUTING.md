# Contributing to Yatri Mitra

Thank you for your interest in contributing.

## Getting Started

1. Fork and clone the repository.
2. Open in Android Studio and sync Gradle.
3. Run unit tests: `./gradlew test`
4. Create a branch: `git checkout -b feature/your-feature-name`

## Code Standards

- **Kotlin:** official style (`kotlin.code.style=official`)
- **Architecture:** keep UI in Fragments; business logic in ViewModel / `SimulationEngine`; data access via Repositories only
- **Naming:** `*Entity` for Room, `*Dao`, `*Repository`, `*Fragment`, `*Adapter`
- **No secrets** in commits (`local.properties`, keystores, API keys)

## Pull Request Checklist

- [ ] Builds without errors (`assembleDebug`)
- [ ] Unit tests pass
- [ ] No `.idea/`, `build/`, or `local.properties` in the diff
- [ ] Screenshots updated if UI changed
- [ ] README or `docs/` updated if behavior changed

## Reporting Issues

Include: device/API level, steps to reproduce, expected vs actual behavior, and logcat snippet if applicable.
