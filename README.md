🚀 TIKO – Track It, Keep Optimized

TIKO (Track It, Keep Optimized) is a Compose Multiplatform (CMP) application designed to track user movement on Google Maps while providing AI-powered insights to optimize routes, travel schedules, and overall productivity.

This project demonstrates the use of modern Android and KMP practices combined with AI-driven features.

🌟 Features (MVP)

✅ Cross-Platform (CMP) – Shared business logic across Android, iOS, Desktop, and Web.
✅ User Authentication – Secure login/signup flow with token-based session handling.
✅ Location Tracking – Real-time GPS tracking with Google Maps integration (Android first).
✅ Route Optimization – AI-based analysis for suggesting faster or more efficient routes.
✅ Schedule Management – Tracks travel history and predicts optimal timings.
✅ Data Visualization – Charts, history logs, and insights for improving routines.
✅ Offline Support – Caching routes and user data for limited connectivity scenarios.

📱 Roadmap (Future Scope)

🔹 Smart Notifications – Reminders when it’s the best time to leave for work, meetings, or travel.
🔹 Wearable Integration – Support for Android Wear/Smartwatches.
🔹 Collaborative Features – Share routes and schedules with family, friends, or teams.
🔹 AI-Powered Assistant – Natural voice queries: “When should I leave for office today?”
🔹 PIP Mode (Android TV / Android) – Track routes while multitasking.

🎯 Tech Learnings

Kotlin Multiplatform (KMP + CMP): Shared business logic across Android, iOS, Desktop, and Web.

Jetpack Compose & Compose Multiplatform: Declarative UI development for all targets.

Google Maps SDK in Compose: Embedding and customizing interactive maps.

Dependency Injection with Hilt (Android) and Koin (Multiplatform).

Networking with Ktor Client: Fetching real-time route and traffic data.

AI Integration: Leveraging ML/AI APIs for route optimization and predictive analysis.

Room / SQLDelight + DataStore: Offline-first architecture with caching.

Navigation 3.0 in Compose: Modern screen and flow handling.

Authentication Flows: Secure login, signup, and token management.

CI/CD Setup: Building pipelines for Android/iOS CMP apps.

🛠️ Tech Stack

Language: Kotlin (100%)

UI: Jetpack Compose + Compose Multiplatform

Backend APIs: Google Maps Platform + AI APIs

Persistence: Room / SQLDelight + Proto DataStore

DI: Hilt (Android) + Koin (Multiplatform)

Networking: Ktor Client

Build Tools: Gradle (KMP Setup)

🚀 Getting Started

Clone the repo

Open in Android Studio (Ladybug or newer)

Sync Gradle & Run on Android (iOS/desktop/web support coming soon)

👉 TIKO combines modern Android practices, CMP, Maps, and AI into a single project to demonstrate the potential of cross-platform Kotlin development.

=======================================================================================================================================================================================

This is a Kotlin Multiplatform project targeting Android, iOS, Web, Desktop (JVM), Server.

* [/composeApp](./composeApp/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./composeApp/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./composeApp/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./composeApp/src/jvmMain/kotlin)
    folder is the appropriate location.

* [/iosApp](./iosApp/iosApp) contains iOS applications. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

* [/server](./server/src/main/kotlin) is for the Ktor server application.

* [/shared](./shared/src) is for the code that will be shared between all targets in the project.
  The most important subfolder is [commonMain](./shared/src/commonMain/kotlin). If preferred, you
  can add code to the platform-specific folders here too.

### Build and Run Android Application

To build and run the development version of the Android app, use the run configuration from the run widget
in your IDE’s toolbar or build it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:assembleDebug
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:assembleDebug
  ```

### Build and Run Desktop (JVM) Application

To build and run the development version of the desktop app, use the run configuration from the run widget
in your IDE’s toolbar or run it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:run
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:run
  ```

### Build and Run Server

To build and run the development version of the server, use the run configuration from the run widget
in your IDE’s toolbar or run it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :server:run
  ```
- on Windows
  ```shell
  .\gradlew.bat :server:run
  ```

### Build and Run Web Application

To build and run the development version of the web app, use the run configuration from the run widget
in your IDE’s toolbar or run it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:wasmJsBrowserDevelopmentRun
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:wasmJsBrowserDevelopmentRun
  ```

### Build and Run iOS Application

To build and run the development version of the iOS app, use the run configuration from the run widget
in your IDE’s toolbar or open the [/iosApp](./iosApp) directory in Xcode and run it from there.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html),
[Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform/#compose-multiplatform),
[Kotlin/Wasm](https://kotl.in/wasm/)…

We would appreciate your feedback on Compose/Web and Kotlin/Wasm in the public Slack channel [#compose-web](https://slack-chats.kotlinlang.org/c/compose-web).
If you face any issues, please report them on [YouTrack](https://youtrack.jetbrains.com/newIssue?project=CMP).
