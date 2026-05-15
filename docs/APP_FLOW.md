# Application Flow — Yatri Mitra

## 1. Cold Start Flow

```mermaid
flowchart TD
    A[App Launch] --> B[SplashActivity]
    B --> C[installSplashScreen — keep 800ms]
    C --> D[DatabaseSeeder.seedIfEmpty in YatriMitraApp]
    C --> E[MainActivity]
    E --> F[NavHost → HomeFragment default]
    F --> G[Load routes from Room]
    G --> H[Auto-select first route]
    H --> I[initEngineForRoute — 2 vehicles]
```

1. **`YatriMitraApp.onCreate`** launches coroutine to seed DB if empty.  
2. **`SplashActivity`** shows system splash ~800 ms, then starts `MainActivity`.  
3. **`HomeFragment`** collects `routes`; if none selected, calls `selectRoute(first)`.  
4. **`MelaViewModel.initEngineForRoute`** stops prior engine, loads stops, spawns `SimulationEngine`, adds `AUTO-001` and `AUTO-002`, calls `engine.start()`.

---

## 2. Track Screen User Flow

| Step | User action | System response |
|------|-------------|-----------------|
| 1 | Swipe route card | `selectRoute` → new engine, stops list, `RouteView` color |
| 2 | Tap boarding stop | `selectStop` → ETA watch on all vehicles |
| 3 | Tap START | `engine.resume()` |
| 4 | Tap PAUSE | `engine.pause()` |
| 5 | Tap + AUTO | New `VehicleEntity` + engine vehicle |
| 6 | Move speed slider | `setSpeed` on all active vehicles |
| 7 | REGISTER | `RiderEntity` inserted for selected stop |
| 8 | Vehicle crosses stop | Arrival logged → History; banner if user's stop |

---

## 3. Fragment Navigation Flow

- **Bottom nav** wired via `NavigationUI.setupWithNavController`.  
- **No nested graphs** — flat 3-destination graph.  
- **Back:** `navController.navigateUp()` from `MainActivity` (no child stacks per tab).

**Improvement:** Use `activityViewModels<MelaViewModel>()` so simulation continues when switching to History/Stats.

---

## 4. Room Database Flow

### Read path (UI)

```
Fragment → collect StateFlow → ViewModel → Repository → DAO.observe*() → Room → Flow emission
```

### Write path (simulation)

```
SimulationEngine.tick()
  → arrival: ArrivalRepository.log() → arrivals table
  → position (every 500ms): VehicleRepository.upsertPosition() → vehicle_positions table
```

### Write path (user)

```
registerRider(name) → RiderRepository.register() → riders table
addVehicle() → VehicleRepository.insert() + engine.addVehicle()
```

---

## 5. MVVM Workflow (Detailed)

```mermaid
flowchart LR
    subgraph View
        UI[XML + ViewBinding]
        AD[Adapters]
        CV[RouteView Canvas]
    end

    subgraph ViewModel
        VM[MelaViewModel]
    end

    subgraph Model
        REP[Repositories]
        ENG[SimulationEngine]
        ROOM[Room]
    end

    UI -->|clicks| VM
    VM -->|StateFlow| UI
    VM --> REP
    VM --> ENG
    REP --> ROOM
    ENG -->|events| VM
    AD --> UI
    VM -->|vehicleStates| CV
```

**Factory:** `MelaViewModelFactory(database)` builds all five repositories and injects into `MelaViewModel`.

---

## 6. Simulation Engine Workflow

```mermaid
flowchart TD
    T[tick every 100ms] --> P{isPaused?}
    P -->|yes| T
    P -->|no| M[Move each vehicle along 0..1]
    M --> A{position >= stop.position?}
    A -->|yes, first time| E[emit ArrivalEvent]
    A -->|no| ETA[Compute ETA if watched stop set]
    E --> ETA
    ETA --> S[Emit VehicleState list]
    S --> T
    M --> L{position >= 1?}
    L -->|yes| R[Reset to 0, clear passed stops]
```

**Movement (demo scale):**

```
delta = (speedKmh × dtHours / routeLengthKm) × 50
position = min(1, position + delta)
```

The `× 50` factor accelerates movement for visible demo on screen.

---

## 7. Repository Layer Explanation

| Repository | Methods used by ViewModel | Purpose |
|------------|---------------------------|---------|
| `RouteRepository` | `activeRoutes`, `getById`, `observeById` | Route picker & engine init |
| `StopRepository` | `observeByRoute`, `getByRoute` | Stop list & engine stops |
| `VehicleRepository` | `insert`, `upsertPosition`, `observePositions` | Fleet + persistence |
| `ArrivalRepository` | `log`, `observeRecent`, `totalArrivalCount` | History & stats |
| `RiderRepository` | `register` | Optional rider at stop |

Repositories remain **thin** — no business rules beyond UUID generation for riders. Engine rules live in `SimulationEngine`; selection state in ViewModel.

---

## 8. History & Stats Flow

**HistoryFragment**

- Collects `recentArrivals` (last 100) and `totalArrivals`.  
- Does not control simulation (read-only).

**StatsFragment**

- Collects `stats` (`SimStats`: routeCount, vehicleCount, arrivalCount).  
- `vehicleCount` reflects **active engine** vehicles on Track tab's ViewModel instance — may show `0` on Stats tab if ViewModel is separate (known architectural quirk).
