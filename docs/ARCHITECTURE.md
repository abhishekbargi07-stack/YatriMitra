# Architecture Documentation — Yatri Mitra

## 1. High-Level Architecture

Yatri Mitra follows **MVVM + Repository + Room** with a **single Activity** host and three Fragments.

```mermaid
flowchart TB
    subgraph Presentation
        SA[SplashActivity]
        MA[MainActivity]
        HF[HomeFragment]
        HiF[HistoryFragment]
        SF[StatsFragment]
        RV[RouteView]
    end

    subgraph ViewModel
        VM[MelaViewModel]
        SE[SimulationEngine]
    end

    subgraph Data
        RR[RouteRepository]
        SR[StopRepository]
        VR[VehicleRepository]
        AR[ArrivalRepository]
        RiR[RiderRepository]
        DB[(AppDatabase)]
    end

    SA --> MA
    MA --> HF & HiF & SF
    HF --> RV
    HF & HiF & SF --> VM
    VM --> SE
    VM --> RR & SR & VR & AR & RiR
    RR & SR & VR & AR & RiR --> DB
    SE -.->|arrivals / state| VM
```

---

## 2. MVVM Layer Diagram

```mermaid
sequenceDiagram
    participant F as Fragment
    participant VM as MelaViewModel
    participant R as Repository
    participant D as Room DAO
    participant E as SimulationEngine

    F->>VM: selectRoute(id)
    VM->>R: getById / getByRoute
    R->>D: SQL queries
    D-->>R: entities
    VM->>E: initEngineForRoute()
    loop every 100ms
        E-->>VM: stateFlow (VehicleState)
        VM->>R: upsertPosition (every 500ms)
    end
    E-->>VM: arrivals SharedFlow
    VM->>R: arrivalRepo.log()
    VM-->>F: StateFlow updates
    F->>F: update RouteView / RecyclerViews
```

### Responsibilities

| Component | Responsibility |
|-----------|----------------|
| **View** | Inflate layouts, collect flows in `repeatOnLifecycle(STARTED)`, user events |
| **ViewModel** | Selected route/stop, engine lifecycle, expose `StateFlow` |
| **Model** | Entities, DAOs, engine math, persistence |

### Key ViewModel flows

| StateFlow | Source |
|-----------|--------|
| `routes` | `RouteRepository.activeRoutes` |
| `stops` | `StopRepository.observeByRoute(selectedRouteId)` |
| `vehicleStates` | `SimulationEngine.stateFlow` |
| `recentArrivals` | `ArrivalRepository.observeRecent()` |
| `stats` | `combine(routes, vehicleStates, totalArrivals)` |

---

## 3. Repository Pattern

Repositories abstract Room DAOs and keep Fragments/ViewModel free of SQL.

```mermaid
flowchart LR
    VM[MelaViewModel]
    VM --> RR[RouteRepository]
    VM --> SR[StopRepository]
    VM --> VR[VehicleRepository]
    VM --> AR[ArrivalRepository]
    VM --> RiR[RiderRepository]
    RR --> RD[RouteDao]
    SR --> SD[StopDao]
    VR --> VD[VehicleDao]
    VR --> VPD[VehiclePositionDao]
    AR --> AD[ArrivalDao]
    RiR --> RiD[RiderDao]
    RD & SD & VD & VPD & AD & RiD --> DB[(AppDatabase)]
```

**Design choice:** One repository per aggregate (Route, Stop, Vehicle, Arrival, Rider). `VehicleRepository` coordinates `VehicleDao` + `VehiclePositionDao` for cohesive vehicle lifecycle.

---

## 4. Database Layer

```mermaid
erDiagram
    ROUTES ||--o{ STOPS : contains
    ROUTES ||--o{ VEHICLES : serves
    VEHICLES ||--|| VEHICLE_POSITIONS : tracks
    STOPS ||--o{ RIDERS : waits_at
    VEHICLES ||--o{ ARRIVALS : logs

    ROUTES {
        string routeId PK
        string name
        float lengthKm
        string colorHex
    }
    STOPS {
        string stopId PK
        string routeId FK
        string name
        float position
    }
    VEHICLES {
        string vehicleId PK
        string routeId FK
    }
    VEHICLE_POSITIONS {
        string vehicleId PK
        float position
        float speedKmh
    }
    RIDERS {
        string riderId PK
        string stopId FK
    }
    ARRIVALS {
        long id PK
        string vehicleId
        string stopId
    }
```

**Singleton:** `AppDatabase.getInstance(context)` with `fallbackToDestructiveMigration()`.

**Seeding:** `DatabaseSeeder.seedIfEmpty()` on app start (3 routes, 20 stops).

---

## 5. Fragment Navigation Structure

```mermaid
flowchart TB
  subgraph Activities
    Splash[SplashActivity]
    Main[MainActivity]
  end

  subgraph NavHost["nav_graph — start: homeFragment"]
    Home[HomeFragment — Track]
    History[HistoryFragment]
    Stats[StatsFragment]
  end

  Splash -->|Intent after 800ms| Main
  Main --> NavHost
  BottomNav[BottomNavigationView] -->|setupWithNavController| NavHost
```

| Tab | Fragment | Layout |
|-----|----------|--------|
| Track | `HomeFragment` | `fragment_home.xml` |
| History | `HistoryFragment` | `fragment_history.xml` |
| Stats | `StatsFragment` | `fragment_stats.xml` |

**Note:** Each fragment uses its own `viewModels { MelaViewModelFactory }` instance. For shared simulation state across tabs, consider activity-scoped ViewModel (`activityViewModels()`).

---

## 6. Simulation Engine (Architecture Role)

`SimulationEngine` is a **domain service** owned by the ViewModel:

- **Input:** route length, stop list, vehicle configs  
- **Output:** `StateFlow<List<VehicleState>>`, `SharedFlow<ArrivalEvent>`  
- **Tick:** 100 ms (`TICK_MS`)  
- **Persistence:** ViewModel batches position upserts every 5 ticks  

**ETA formula:**

```
remainingKm = (stopPosition - vehiclePosition) × routeLengthKm
etaSeconds  = (remainingKm / speedKmh) × 3600
```

**Animation (RouteView):**

```
lerp(s, e, t) = s + (e - s) × t
```

---

## 7. Scalability Considerations

| Area | Current | Scalable path |
|------|---------|---------------|
| Data source | Local seed | Remote API + Room as cache (`RemoteMediator`) |
| ViewModel scope | Per-fragment | Activity-scoped + `SavedStateHandle` |
| Engine | In-memory | Replace with WebSocket/GPS feed adapter |
| DB migrations | Destructive fallback | Versioned migrations + `exportSchema` |
| Modules | Single `:app` | `:core`, `:data`, `:feature-track` |

See [CODE_QUALITY.md](CODE_QUALITY.md) and [BUILD_AND_DEPLOY.md](BUILD_AND_DEPLOY.md).
