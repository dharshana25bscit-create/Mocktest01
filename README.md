# RainWater Calculator (`Mocktest01`)

> **Repository:** https://github.com/dharshana25bscit-create/Mocktest01.git  
> **App Package Name:** `rainwater_calculator`  
> **Platform:** Android & Web (Flutter)  
> **Version:** `1.0.0+1`  
> **Status:** Active Prototype (Core App Shell & Theme Implemented)

---

## Project Metadata

| Field | Value |
| --- | --- |
| **Project Name** | RainWater Calculator |
| **Repository** | `dharshana25bscit-create/Mocktest01` |
| **Application Directory** | `Source-Code/` |
| **Package Identifier** | `rainwater_calculator` |
| **Version / Build** | `1.0.0+1` |
| **Dart SDK Constraint** | `^3.14.3` |
| **Primary Framework** | Flutter (Material 3 via `material_ui: ^1.14.0`) |
| **Persistence Package** | `shared_preferences: ^2.5.3` |
| **Publish Mode** | Private (`publish_to: 'none'`) |
| **Release Output Directory** | `apk/` |
| **Branch** | `main` |

---

## Overview

**RainWater Calculator** is a cross-platform Flutter application designed to help households, students, and sustainability planners estimate rainwater harvesting potential and manage collection planning locally on their device.

The current repository contains the complete project scaffold, Material 3 light/dark theming, four-tab navigation shell (`Home`, `Calculate`, `History`, and `Guide`), and supporting automation scripts inside `setup/`. The app runs completely offline with no external backend dependency, preparing a clean foundation for interactive rainwater calculations, saved history persistence, and harvesting guides.

---

## Objectives

- Provide an accessible, offline-first mobile tool for rainwater harvesting planning.
- Deliver a clean Material 3 interface supporting both light and dark system themes.
- Organize core user flows into four focused tabs using stateful navigation (`IndexedStack`).
- Establish a maintainable Flutter project layout (`core/`, `models/`, `providers/`, `routes/`, `screens/`, `services/`, `theme/`, `utils/`, `widgets/`).
- Standardize local setup, build verification, changelog progression, and release APK generation.

---

## End-Users and Capabilities

| End-User | Capabilities in Current App |
| --- | --- |
| **Homeowners & Residents** | Open the dashboard, launch the rainwater calculation flow, and navigate to harvesting tips. |
| **Students & Researchers** | Explore the structured Flutter codebase, Material 3 theming, and multi-tab app architecture. |
| **Developers & Contributors** | Run static analysis, execute widget tests, build Android APKs, and extend placeholder modules for calculations and local history. |

---

## Implemented Features

- **Material 3 Theme System (`lib/theme/app_theme.dart`):**
  - Seed-based color scheme (`#177B86`) with full `light` and `dark` `ThemeData` definitions.
  - Automatic system theme following (`ThemeMode.system`).
  - Consistent rounded card styling (`elevation: 0`, `borderRadius: 20`).
- **Four-Tab Navigation Shell (`lib/app.dart`):**
  - Uses `IndexedStack` to preserve tab state across switches.
  - Bottom `NavigationBar` with four destinations:
    - **Home (`DashboardScreen`):** Displays the *RainWater Collection planner* header, gradient call-to-action card (*"Estimate your rainwater potential"*), and **Start calculation** button that navigates directly to the Calculator tab.
    - **Calculate (`CalculatorScreen`):** Scaffolded screen with `AppBar` titled *Rainwater calculator* ready for input fields and yield calculation logic.
    - **History (`HistoryScreen`):** Scaffolded screen with empty-state placeholder (*No saved calculations*) ready for persisted entries.
    - **Guide (`GuideScreen`):** Scaffolded screen with `AppBar` titled *Water guide* and *Harvesting tips* placeholder content.
- **Project Architecture & Dependencies:**
  - Configured `pubspec.yaml` with `material_ui`, `shared_preferences`, `flutter_lints`, and `flutter_launcher_icons`.
  - Pre-created feature directories inside `Source-Code/lib/` for clean separation of concerns.
- **Repository Tooling:**
  - Automated setup scripts (`setup/setup.ps1`, `setup/setup.sh`).
  - Changelog progression documentation in `CHANGELOG.md`.

---

## Technical Stack

| Category | Technology / Package |
| --- | --- |
| **Language** | Dart (`^3.14.3`) |
| **Framework** | Flutter |
| **UI Library** | Material 3 (`material_ui: ^1.14.0`) |
| **Local Key-Value Storage** | `shared_preferences: ^2.5.3` |
| **App Icon Generation** | `flutter_launcher_icons: ^0.14.3` |
| **Linting & Static Analysis** | `flutter_lints: ^6.0.0`, `analysis_options.yaml` |
| **Testing** | `flutter_test` |
| **Target Platforms** | Android (APK), Web (`web/`) |
| **Version Control** | Git & GitHub |

---

## Architecture & Workflow Diagram

```mermaid
flowchart TD
    Main["main.dart (runApp)"] --> App["RainWaterApp (lib/app.dart)"]
    App --> Theme["AppTheme (light / dark, seed #177B86)"]
    App --> Scaffold["Scaffold + IndexedStack"]
    Scaffold --> Nav["Bottom NavigationBar"]

    Nav --> Home["0: DashboardScreen"]
    Nav --> Calc["1: CalculatorScreen"]
    Nav --> Hist["2: HistoryScreen"]
    Nav --> Guide["3: GuideScreen"]

    Home -- "Start calculation button" --> Calc
    Calc -. "Planned: save calculation" .-> Prefs["SharedPreferences (Local Storage)"]
    Prefs -. "Planned: load saved entries" .-> Hist
```

### Project Directory Structure

```text
.
├── Source-Code/
│   ├── android/                 # Native Android Gradle project
│   ├── web/                     # Web build manifest and icons
│   ├── lib/
│   │   ├── main.dart            # Application entry point
│   │   ├── app.dart             # Root widget, MaterialApp, NavigationBar
│   │   ├── theme/app_theme.dart # Light & dark Material 3 themes
│   │   ├── screens/             # Dashboard, Calculator, History, Guide screens
│   │   ├── core/                # Reserved for core constants/config
│   │   ├── models/              # Reserved for data models
│   │   ├── providers/           # Reserved for state management
│   │   ├── routes/              # Reserved for named routes
│   │   ├── services/            # Reserved for storage/calculation services
│   │   ├── utils/               # Reserved for helper utilities
│   │   └── widgets/             # Reserved for reusable UI components
│   ├── test/widget_test.dart    # Flutter widget tests
│   └── pubspec.yaml             # Dependencies and asset configuration
├── apk/                         # Release APK output folder
├── assets/                      # Icons and documentation screenshots
├── setup/                       # Setup scripts and workflow docs
├── CHANGELOG.md                 # Commit progression log
└── README.md                    # Project documentation
```

---

## Database and Storage Schemas

- **Current Implementation:** No remote database or cloud backend is connected. The app operates entirely offline.
- **Configured Storage Layer:** `shared_preferences` (`^2.5.3`) is declared in `Source-Code/pubspec.yaml` for lightweight local key-value persistence on device.
- **Planned Local Record Schema (JSON-serialized list in `SharedPreferences`):**

| Field | Type | Description |
| --- | --- | --- |
| `id` | `String` | Unique calculation identifier (e.g., timestamp/UUID) |
| `roofArea` | `double` | Catchment roof area (sq. m or sq. ft) |
| `rainfall` | `double` | Rainfall depth (mm) |
| `runoffCoefficient` | `double` | Surface collection efficiency factor (0.0–1.0) |
| `harvestableLiters` | `double` | Estimated rainwater yield in liters |
| `createdAt` | `String` | ISO-8601 timestamp of the calculation |

---

## Collection and Rules Summary

Because this project does **not** use Firebase Firestore, MongoDB, or a remote SQL database, there are no server-side collections or security rules files in the repository.

| Storage Mechanism | Collection / Key | Access Rule Summary |
| --- | --- | --- |
| Local `SharedPreferences` | *(Planned)* `calculation_history` | Accessible strictly on-device within the app sandbox; no network sync or multi-user access. |

---

## Installation & Steps

### Prerequisites
- **Flutter SDK** (compatible with Dart `^3.14.3`)
- **Android Studio / Android SDK & JDK** (for Android builds and emulators)
- **Git**

### Setup & Run Locally

```bash
# 1. Clone the repository
git clone https://github.com/dharshana25bscit-create/Mocktest01.git
cd Mocktest01

# 2. Navigate to the Flutter application directory
cd Source-Code

# 3. Install dependencies
flutter pub get

# 4. Run static analysis and tests
flutter analyze
flutter test

# 5. Launch on a connected device, emulator, or Chrome
flutter run
```

*(Optional)* If you add a custom icon at `assets/icon.png`, regenerate launcher icons from `Source-Code/`:

```bash
dart run flutter_launcher_icons
```

---

## Building and Installing the APK

### 1. Build the Release APK

```bash
cd Source-Code
flutter build apk --release
```

The compiled APK will be generated at:

```text
Source-Code/build/app/outputs/flutter-apk/app-release.apk
```

You can copy it into the repository's `apk/` directory for release distribution.

### 2. Install on an Android Device

**Option A — Using ADB (USB Debugging enabled):**
```bash
adb install Source-Code/build/app/outputs/flutter-apk/app-release.apk
```

**Option B — Manual Transfer:**
1. Copy the `.apk` file to your Android phone.
2. Open the file from a file manager.
3. Allow installation from unknown sources if prompted, then tap **Install**.

---

## Security Practices Implemented

- **Offline-First & Zero Network Exposure:** No remote APIs, hardcoded API keys, tokens, or credentials exist in the source code.
- **Private Package Configuration:** `publish_to: 'none'` in `pubspec.yaml` prevents accidental publishing to `pub.dev`.
- **Debug Banner Disabled:** `debugShowCheckedModeBanner: false` for clean release presentation.
- **On-Device Sandboxed Storage:** Uses Android's app-private storage via `shared_preferences` (once persistence is wired up).
- **Static Analysis & Linting:** `flutter_lints` is enabled via `analysis_options.yaml` to catch common Dart and Flutter issues early.

---

## Future Enhancements

- Implement full rainwater harvesting calculator inputs (roof area, rainfall intensity, runoff coefficient, storage tank sizing) on `CalculatorScreen`.
- Wire up `shared_preferences` serialization to save, view, filter, and delete calculations on `HistoryScreen`.
- Populate `GuideScreen` with interactive harvesting tips, filtration stages, and maintenance checklists.
- Add unit and widget tests covering calculation accuracy and persistence flows.
- Export calculation summaries as PDF or shareable text reports.
- Add optional cloud backup and multi-device synchronization if needed in future releases.

---

## Contributions

Contributions are welcome! To contribute to this project:

1. Fork the repository: https://github.com/dharshana25bscit-create/Mocktest01
2. Create a feature branch:
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. Make your changes inside `Source-Code/` and verify them:
   ```bash
   cd Source-Code
   flutter analyze
   flutter test
   ```
4. Commit your changes with a clear message and push to your branch:
   ```bash
   git commit -m "feat: describe your change"
   git push origin feature/your-feature-name
   ```
5. Open a Pull Request against the `main` branch.

---

*For commit-by-commit release history, see [CHANGELOG.md](CHANGELOG.md).*
