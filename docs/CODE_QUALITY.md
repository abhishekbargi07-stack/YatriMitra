# Code Quality & Improvement Guide

## Naming Conventions

| Current | Recommendation |
|---------|----------------|
| `MelaViewModel` | Rename to `YatriMitraViewModel` or `TrackViewModel` for clarity |
| `OtherFragments.kt` | Split into `HistoryFragment.kt`, `StatsFragment.kt` |
| `Adapters.kt` | Split per adapter or use `RouteAdapter.kt`, etc. |
| `OtherEntities.kt` | One file per entity or `VehicleEntities.kt` |
| `Daos.kt` | Optional split; acceptable for small projects |

## Modularization Roadmap

```
:app
:core:common      # UiState, extensions
:core:database    # Room, entities, DAOs
:core:data        # repositories
:feature:track    # HomeFragment, RouteView, engine binding
:feature:history
:feature:stats
```

## Reusable Components

- Extract **stat card** composable/custom view used on Home footer + Stats screen  
- **BaseFragment** with `viewModels` factory boilerplate  
- **EtaFormatter** object (already on `SimulationEngine` — move to `domain` package)  
- Shared **theme tokens** in `values/themes.xml` (Material 3 color roles)

## Documentation

- KDoc on public ViewModel functions  
- README formula section matches `SimulationEngine` KDoc ✓  
- Add `@sample` for ETA in tests  

## UI Optimization

- Use `ListAdapter` + `DiffUtil` (already likely in adapters — verify)  
- `RecyclerView.setHasFixedSize(true)` where lists are static height  
- Reduce `RouteView` invalidate region to vehicle bounds only  
- Material 3 `Slider`, `FilledButton` for control row consistency  

## Performance

| Area | Issue | Fix |
|------|-------|-----|
| ViewModel scope | 3 instances | `activityViewModels()` |
| DB writes | Every 500ms × N vehicles | Debounce or write on pause only |
| Engine tick | 100ms always | `delay` only when Track tab visible |
| `flatMapLatest` | Good | Keep for route switches |

## Clean Architecture (optional evolution)

```
presentation → domain (use cases) → data
```

Example use cases:

- `ObserveRouteDetailsUseCase`  
- `StartSimulationUseCase`  
- `LogArrivalUseCase`  

## Production-Level Integrations

### Firebase

- **Auth:** anonymous or phone login for riders  
- **Firestore:** sync arrivals & fleet metadata  
- **FCM:** push “Your auto is 2 min away”  

### Google Maps

- Plot `StopEntity.latitude/longitude` as markers  
- Polyline along route (Directions API or static encoded polyline)  

### Live GPS

- Fused Location Provider for user position  
- Replace `SimulationEngine` delta with driver telematics feed  

### Real-time updates

- WebSocket / MQTT channel per `routeId`  
- Map JSON → `VehicleState` updates  

### Push notifications

- `WorkManager` + geofence or ETA threshold  
- Channel: “Arrivals” (permission already in manifest)  

### Offline caching

- Room as single source of truth ✓  
- Add `NetworkBoundResource` pattern for API sync  

### API integration

```text
GET /routes
GET /routes/{id}/stops
GET /routes/{id}/vehicles
POST /riders
```

Use Retrofit + Moshi; cache with Room.

## Advanced Features (Originality / Internship)

| Feature | Impact |
|---------|--------|
| GTFS-realtime parser | Shows industry awareness |
| QR stop check-in | Interactive demo |
| Accessibility (TalkBack labels on RouteView) | Inclusivity |
| Widget: next ETA | Platform depth |
| Hindi/Kannada `strings.xml` | Localization |
| Dark/light theme toggle | UX polish |
| Jetpack Compose migration (one screen) | Modern stack |
| Hilt dependency injection | Enterprise pattern |
| Baseline Profiles | Performance story |

## UI/UX Improvements

### Bottom navigation

- Use Material 3 `NavigationBar` with labeled icons  
- Show badge on History when new arrival while off-tab  
- Preserve scroll position per tab  

### Route cards

- Selected state: elevation + border ring  
- Show active vehicle count per route  
- Snap helper for horizontal pager feel  

### Statistics screen

- Live refresh when shared ViewModel used  
- Mini chart (arrivals per hour) with MPAndroidChart or Canvas  
- Pull-to-refresh for DB re-query  

### Arrival display

- Group by date: “Today”, “Yesterday”  
- Show route name on each row  
- Swipe-to-delete with undo  

### Splash screen

- Branded icon + tagline on `Theme.YatriMitra.Splash`  
- Optional `SplashScreen.setOnExitAnimationListener`  

### Dark mode

- Already dark-themed — add **light theme** in `values-night` inverse  
- `DayNight` theme + system setting follow  
