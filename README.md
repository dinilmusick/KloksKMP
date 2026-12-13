# KloksKMP

Reusable Service Blocks (`Kloks`) for **Kotlin Multiplatform** (Android / JVM & iOS) in the **ULTRST Armada** ecosystem.

## Targets
- `jvm()` (Android / JVM compatible)
- `iosArm64()`, `iosSimulatorArm64()`, `iosX64()`

## Responsibilities
- Shared SSE parser (`SseParser`)
- Shared `AuthSessionManager`
- Shared `UpdateChecker` & `AppUpdateManifest`
- Portable `KeyValueStore` contract

## Build & Test
```bash
gradle jvmTest --no-daemon
```
