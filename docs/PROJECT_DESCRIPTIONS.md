# Project Descriptions (Copy-Ready)

## GitHub Repository Description (short)

> Yatri Mitra — Android MVVM app for public transport routes, stop ETAs, arrival history, and vehicle simulation with Room offline storage.

**Topics:** `android` `kotlin` `mvvm` `room-database` `jetpack-navigation` `coroutines` `public-transport` `material-design`

---

## GitHub About (1 paragraph)

Yatri Mitra is a Kotlin Android application that helps commuters explore bus/auto corridors, pick boarding stops, and view ETA-style arrival estimates. Built with MVVM, Repository pattern, Room (6 tables), Navigation Component, and a custom Canvas route map driven by a 100ms simulation engine. Includes arrival logging, statistics dashboard, and unit-tested ETA math—all offline-first.

---

## Resume Bullet Points

- Developed **Yatri Mitra**, an Android (Kotlin) public transport assistant with **MVVM**, **Room**, and **Coroutines/StateFlow** serving 3 seeded routes and 20+ stops.  
- Implemented a **SimulationEngine** (100ms tick) computing ETAs via `remainingKm / speed × 3600`, persisting vehicle positions and arrival events to SQLite.  
- Built custom **`RouteView`** canvas with stop markers, multi-vehicle tracking, and `lerp`-based animation.  
- Architected **Repository layer** over 6 Room tables with foreign keys; single-Activity + Navigation Component UI.  
- Authored **unit tests** for core transit math (`lerp`, ETA formatting, distance).  

**Tech:** Kotlin, Android SDK 34, Room, KSP, ViewBinding, Material 3, JUnit

---

## Internship Submission Cover Blurb

**Project title:** Yatri Mitra — Smart Public Transport Assistant  

**Duration / role:** [Insert dates] · Individual Android project  

**Summary:**  
I built Yatri Mitra to demonstrate end-to-end Android architecture for transit use cases: route and stop management, ETA estimation, simulated vehicle movement, and persistent arrival history. The app uses MVVM with a Repository abstraction over Room, exposes UI state through Kotlin Flows, and separates simulation logic from persistence. A custom route visualization provides real-time feedback without requiring Google Maps API keys, while stop coordinates are stored for future map integration.

**Deliverables:** APK-ready module, README, architecture docs, unit tests, screenshots.

**Learning outcomes:** Jetpack Navigation, ViewBinding, reactive UIs, schema design, coroutine lifecycle management, and testable domain logic.

---

## LinkedIn Project Entry

**Yatri Mitra | Android Public Transport Assistant**

Built a production-style Android app helping users track routes, select boarding stops, and monitor simulated vehicle arrivals with ETA estimates.

🔹 MVVM + Repository + Room (offline-first)  
🔹 Kotlin Coroutines & StateFlow  
🔹 Custom route map (Canvas) + Material UI  
🔹 Jetpack Navigation · ViewBinding  
🔹 Unit-tested simulation/ETA engine  

#AndroidDevelopment #Kotlin #MVVM #RoomDatabase #MobileDevelopment

---

## Elevator Pitch (30 seconds)

*"Yatri Mitra is an Android app I built in Kotlin that models public transport corridors—you pick a route and boarding stop, and the app shows moving vehicles, ETAs, and a full arrival history stored offline in Room. It uses MVVM, repositories, and a simulation engine I unit-tested, with a custom drawn route map. It's designed to plug into real GPS or GTFS feeds later."*
