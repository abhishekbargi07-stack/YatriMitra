# Testing Documentation — Yatri Mitra

## Automated Tests

### Unit tests (`app/src/test`)

**Class:** `SimulationEngineTest`

| Test group | Coverage |
|------------|----------|
| `lerp` | Interpolation endpoints, midpoint, clamping |
| `calculateEtaSeconds` | Passed stop, half-route ETA, zero speed, at-stop |
| `formatEta` | HERE, padding, mm:ss |
| `distanceKm` | Symmetry, magnitude |

**Run:**

```bash
./gradlew test
# Report: app/build/reports/tests/testDebugUnitTest/index.html
```

### Recommended additional tests

| Target | Type | Priority |
|--------|------|----------|
| `MelaViewModel.selectRoute` | ViewModel + fake repos | High |
| `DatabaseSeeder` | Instrumented / in-memory Room | Medium |
| `RouteAdapter` / `StopAdapter` | Robolectric | Low |
| Navigation | Espresso + Navigation Testing | Medium |

### Instrumented tests (template)

```kotlin
// androidTest — example
@RunWith(AndroidJUnit4::class)
class MainActivityTest {
    @get:Rule val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test fun bottomNav_showsThreeTabs() {
        onView(withId(R.id.bottomNav)).check(matches(isDisplayed()))
    }
}
```

---

## Manual QA Checklist

### Splash & launch

- [ ] App opens to splash without crash  
- [ ] Transitions to Main within ~1 s  
- [ ] No ANR on cold start  

### Track (Home)

- [ ] All 3 routes appear in horizontal list  
- [ ] Selecting route updates stop list and route map labels  
- [ ] Route line color matches card accent  
- [ ] Two vehicles appear after route select  
- [ ] START enables movement; PAUSE freezes positions  
- [ ] Speed slider updates displayed km/h and movement rate  
- [ ] + AUTO adds third vehicle with toast  
- [ ] Selecting stop shows name under "YOUR STOP"  
- [ ] ETA updates when stop selected (not `--:--`)  
- [ ] Arrival banner shows when vehicle hits **selected** stop  
- [ ] REGISTER without stop selected — should no-op gracefully  
- [ ] REGISTER with stop — success toast  
- [ ] Footer stats line updates arrival count over time  
- [ ] Rotate device — no crash (note: engine may reset per ViewModel scope)  

### History

- [ ] List populates after simulation arrivals  
- [ ] Total count matches footer / stats  
- [ ] Timestamps reasonable (local time)  
- [ ] Scroll performance smooth with 50+ items  

### Stats

- [ ] Route count = 3  
- [ ] Arrival count increases during simulation  
- [ ] Architecture card visible  

### Navigation

- [ ] All bottom tabs switch without crash  
- [ ] State: verify vehicle count on Stats when returning to Track  

### Database / offline

- [ ] Airplane mode — app works (no network required)  
- [ ] Clear data → re-seed on next launch  

### Edge cases

- [ ] Rapid route switching — no duplicate engines / leaks  
- [ ] Pause then change route — new route loads  
- [ ] Very high slider speed — no crash at position 1.0 loop  

---

## Bug Testing Log (template)

| ID | Screen | Steps | Expected | Actual | Severity |
|----|--------|-------|----------|--------|----------|
| B001 | | | | | |

---

## Performance Checks

- [ ] Logcat: no repeated exceptions during 5 min simulation  
- [ ] Memory: Android Profiler — no steady climb after route switches  
- [ ] DB writes throttled (every 500 ms, not every 100 ms tick)  

---

## Pre-Release Test Gate

- [ ] `./gradlew test` green  
- [ ] `./gradlew assembleRelease` green (after signing config)  
- [ ] Tested on API 26 and API 34 devices  
- [ ] ProGuard rules verified if `minifyEnabled true`
