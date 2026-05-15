# Room Database Documentation

## Overview

- **Database name:** `yatri_mitra.db`  
- **Version:** 1  
- **Access:** `AppDatabase.getInstance(context)` singleton  
- **Migration strategy:** `fallbackToDestructiveMigration()` (dev-friendly; replace for production)

## Tables (6)

### `routes`

| Column | Type | Notes |
|--------|------|-------|
| routeId | String PK | e.g. `R1`, `R3` |
| name | String | Display name |
| description | String | Corridor label |
| lengthKm | Float | Used in ETA & movement |
| colorHex | String | Route card / map accent |
| isActive | Boolean | Filter in DAO |
| createdAt | Long | Epoch ms |

### `stops`

| Column | Type | Notes |
|--------|------|-------|
| stopId | String PK | |
| routeId | String FK → routes | CASCADE delete |
| name | String | |
| position | Float | Normalized 0.0–1.0 along route |
| latitude, longitude | Double | Seeded coords (future Maps) |

### `vehicles`

| Column | Type | Notes |
|--------|------|-------|
| vehicleId | String PK | e.g. `AUTO-001` |
| routeId | String FK | SET NULL on route delete |
| driverName, capacity | | Defaults |

### `vehicle_positions`

| Column | Type | Notes |
|--------|------|-------|
| vehicleId | String PK FK | CASCADE with vehicle |
| routeId | String | |
| position, speedKmh | Float | Updated during simulation |
| updatedAt | Long | |

### `riders`

| Column | Type | Notes |
|--------|------|-------|
| riderId | String PK | UUID |
| stopId | String FK → stops | |
| name, stopName | String | |

### `arrivals`

| Column | Type | Notes |
|--------|------|-------|
| id | Long PK auto | |
| vehicleId, stopId, stopName | String | |
| arrivedAt | Long | Default `now` |

## DAO Highlights

- **Reactive reads:** `Flow` return types for UI collection  
- **Arrivals:** `observeRecent()` LIMIT 100; `observeTotalCount()` for stats  
- **Cleanup queries:** `deleteStale`, `deleteOlderThan`, `deleteExpired` (not yet wired in UI)

## Seeded Data (`DatabaseSeeder`)

| Route ID | Name | Stops |
|----------|------|-------|
| R1 | Vijayanagar → Majestic | 7 |
| R2 | Village Center → Bus Stand | 6 |
| R3 | Hebbal → KR Puram | 7 |

## Data Flow Diagram

```mermaid
flowchart TD
    Seed[DatabaseSeeder] -->|insertAll| Routes & Stops
    User[User on Track tab] --> VM[MelaViewModel]
  VM -->|read| Routes & Stops
    VM -->|write| Vehicles & Positions & Arrivals & Riders
    Engine[SimulationEngine] -->|arrival events| VM
```

## Production Recommendations

1. Enable `exportSchema = true` and commit `app/schemas/`.  
2. Add `Migration` objects instead of destructive fallback.  
3. Index `arrivals.arrivedAt` for history pagination.  
4. Use `PagingSource` for arrival list at scale.
