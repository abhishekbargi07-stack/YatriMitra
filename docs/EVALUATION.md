# Internship / Project Evaluation Review

*Reviewer lens: Android intern candidate, MVVM + Room capstone.*

---

## Strengths

1. **Clear architecture story** — MVVM, Repository, Room, Navigation, ViewBinding documented and implemented.  
2. **Custom UI engineering** — `RouteView` canvas with vehicles, stops, and `lerp` shows initiative beyond template apps.  
3. **Reactive stack** — `StateFlow`, `SharedFlow`, `repeatOnLifecycle`, `flatMapLatest` used correctly.  
4. **Domain logic tested** — `SimulationEngineTest` covers ETA math (high signal for reviewers).  
5. **Realistic data model** — 6 tables, foreign keys, seed data with lat/long for future Maps.  
6. **Polished dark UI** — Cohesive colors, cards, bottom nav, screenshots-ready.  
7. **Simulation + persistence** — Arrivals and positions written to Room, not memory-only.  

---

## Weaknesses

1. **ViewModel scoping** — Separate `MelaViewModel` per fragment → Stats shows `0` vehicles when not on Track tab.  
2. **Naming drift** — `MelaViewModel` vs app name *Yatri Mitra*; `OtherFragments.kt` bundle.  
3. **No Gradle wrapper binaries** in zip — clone may not build until Studio generates wrapper.  
4. **Missing instrumented/UI tests** — Only engine unit tests.  
5. **Destructive migrations** — Not production-safe.  
6. **Release hardening** — `minifyEnabled false`, no signing docs in repo until now.  
7. **REGISTER flow** — Purpose unclear to end users; no rider list UI.  
8. **No real GPS/API** — Expected for student scope, but label as *simulation* on Play Store.  

---

## Improvement Suggestions (Priority)

| Priority | Action | Effort |
|----------|--------|--------|
| P0 | `activityViewModels<MelaViewModel>()` | Low |
| P0 | Add `gradlew` + wrapper jar to repo | Low |
| P1 | Rename ViewModel + split fragment files | Low |
| P1 | Room migrations v2 + export schema | Medium |
| P2 | Hilt DI | Medium |
| P2 | History grouping + route filter | Medium |
| P3 | Maps + Firebase stretch goals | High |

---

## Rubric Score (Estimated)

| Criterion | Weight | Score (/10) | Notes |
|-----------|--------|-------------|-------|
| Architecture | 25% | 8.5 | Solid MVVM; VM scope issue |
| Code quality | 20% | 7.5 | Clean Kotlin; file organization |
| UI/UX | 20% | 8.0 | Strong visual; minor UX gaps |
| Data layer | 15% | 8.5 | Room well structured |
| Testing | 10% | 6.0 | Unit tests only |
| Documentation | 10% | 9.0 | After README + docs package |

**Weighted total: ~7.9 / 10** → **Strong pass** for internship portfolio; **8.5+** achievable after P0/P1 fixes.

---

## Interview Talking Points

- Explain ETA formula and why normalized stop `position` simplifies map-less prototype.  
- Walk through `initEngineForRoute` cancellation (avoid leaks).  
- Discuss upgrading to `RemoteMediator` + GTFS.  
- Acknowledge simulation vs production GPS openly.

---

## Expected Evaluator Questions

1. Why separate repositories instead of one `AppRepository`?  
2. How would you share simulation state across fragments?  
3. How do you prevent duplicate arrival logs? (`passedStops` set in engine)  
4. What migration would you write for schema v2?
