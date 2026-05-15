# Build & Deployment Readiness

## Current Build Configuration

| Setting | Value |
|---------|-------|
| `compileSdk` / `targetSdk` | 34 |
| `minSdk` | 26 |
| `versionCode` | 1 |
| `versionName` | 1.0.0 |
| JVM | 17 |
| ViewBinding | enabled |
| Release minify | **disabled** |

## Local Build

### Android Studio

1. **Build → Make Project**  
2. **Build → Build Bundle(s) / APK(s) → Build APK(s)**  

### Command line

```bash
# Generate wrapper if missing (requires Gradle installed)
gradle wrapper --gradle-version 8.4

# Debug
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug

# Unit tests
./gradlew test
```

## Pre-GitHub Checklist

**Remove / never commit:**

| Path | Reason |
|------|--------|
| `.idea/` | IDE-specific |
| `.gradle/` | Cache |
| `build/`, `app/build/` | Generated |
| `local.properties` | SDK path (machine-specific) |
| `captures/` | Profiler captures |
| `*.iml` | Module metadata |
| `.DS_Store` | macOS |

**Keep:**

- `app/src/` (all source & res)  
- `gradle/wrapper/gradle-wrapper.properties`  
- Root & app `build.gradle`, `settings.gradle`, `gradle.properties`  
- `README.md`, `.gitignore`, `LICENSE`, `docs/`  

**Recommended before first push:**

- [ ] Add `gradlew` + `gradlew.bat` + `gradle-wrapper.jar` (via Android Studio sync)  
- [ ] Add app icons under `res/mipmap-*` if missing  
- [ ] Verify project builds on clean clone  

## Release Signing

Create `keystore.properties` (gitignored):

```properties
storeFile=../release.keystore
storePassword=***
keyAlias=yatrimitra
keyPassword=***
```

In `app/build.gradle`:

```gradle
android {
    signingConfigs {
        release {
            def props = new Properties()
            file("../keystore.properties").withInputStream { props.load(it) }
            storeFile file(props['storeFile'])
            storePassword props['storePassword']
            keyAlias props['keyAlias']
            keyPassword props['keyPassword']
        }
    }
    buildTypes {
        release {
            signingConfig signingConfigs.release
            minifyEnabled true
            shrinkResources true
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
        }
    }
}
```

## Play Store Readiness

- [ ] Privacy policy URL (if collecting rider names)  
- [ ] Screenshots (phone + optional tablet)  
- [ ] Short & full description  
- [ ] Content rating questionnaire  
- [ ] `POST_NOTIFICATIONS` — document use or remove until implemented  

## CI Example (GitHub Actions)

```yaml
name: Android CI
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: 17
      - name: Grant execute permission
        run: chmod +x gradlew
      - name: Unit tests
        run: ./gradlew test
      - name: Assemble Debug
        run: ./gradlew assembleDebug
```

## Versioning Strategy

- **versionCode:** increment every Play upload  
- **versionName:** semver `MAJOR.MINOR.PATCH`  
- Tag releases: `v1.0.0`
