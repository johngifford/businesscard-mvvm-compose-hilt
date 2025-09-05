# BusinessCard MVVM (Android • Kotlin • Compose • Hilt)

A polished, production-style **sample app** that showcases what I deliver on Android: clean **MVVM**, reactive **Flow/Coroutines**, dependency injection with **Hilt**, modern **Jetpack Compose** UI, and a focused feature set (share as text or vCard) with **unit tests** to back it up.

> This repo is intentionally small and focused so reviewers can understand the architecture in just a few minutes.

---

## Highlights

- **MVVM** with a single source of truth and unidirectional data flow
- **Jetpack Compose** UI (Material 3)
- **Kotlin Coroutines + Flow/StateFlow** for reactive state
- **Hilt (Dagger)** for DI (constructor injection, modules)
- **One-off UI effects** (share, navigation) via `Channel` → Flow
- **Share contact** as **plain text**
- **Unit tests** with `kotlinx-coroutines-test` + Turbine

---

## Tech Stack

- **Language:** Kotlin (2.x)
- **UI:** Jetpack Compose + Material 3
- **Architecture:** MVVM, state, unidirectional data flow
- **Async:** Coroutines, Flow/StateFlow
- **DI:** Hilt (Dagger) + KSP
- **Testing:** JUnit4, Turbine, kotlinx-coroutines-test, Truth

---

## App Tour

- **`data/`**
    - `BusinessCardRepository` - interface
    - `InMemoryBusinessCardRepository` - `StateFlow` single source of truth (can replace with Room)
- **`di/`**
    - `DataModule` - binds repo implementation (`@Binds`, `@InstallIn(SingletonComponent::class)`)
- **`model/`**
    - `BusinessCard` - data model
- **`ui/`**
    - `CardViewModel` (`@HiltViewModel`) - collects repo flow → `StateFlow<UiState>`, emits `UiEffect` for one-off actions (Share)
    - `UiState` / `UiEffect` - renderable state vs one-time events
    - `BusinessCardScreen` - Compose UI with `Scaffold`, fields, Share button
    - `MainActivity` (`@AndroidEntryPoint`) - collects `state` and `effects` 
- **`App.kt`** (`@HiltAndroidApp`) - DI entry point
