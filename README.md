# Deadliner

Deadliner helps students track assignments, subjects and deadlines. Students can create, view, edit, complete, favorite and delete tasks. The app also offers search, subject filters, a study timer with a notification, and a public task-idea feed.

**Download:** the debug APK is attached to the [v1.0 release](https://github.com/tgnuraaaaaa17/Deadliner-Final/releases/tag/v1.0). It installs on a clean emulator or device (API 25+).

## Features

- Sign up, sign in and sign out with Firebase Authentication (the session is kept after restart; sign out asks for confirmation)
- Create, view, edit, complete, favorite and delete tasks stored in Cloud Firestore (deleting and leaving a form with unsaved changes ask for confirmation)
- Search, subject filters and an A–Z sort that is remembered between launches
- Study timer with a notification when the session finishes (runtime permission on Android 13+)
- Task ideas loaded from a public REST API and cached locally, so they stay available offline
- Light and dark themes

## Run locally

1. Open the project folder in Android Studio and wait for Gradle sync.
2. Use an Android emulator or device with API 25 or newer.
3. Run the `app` configuration, or build the APK with `./gradlew :app:assembleDebug`.

### Firebase setup

The app expects `app/google-services.json` for the Firebase project of this application. To use your own Firebase project:

1. Create a Firebase project and register an Android app with the package `com.example.deadliner`.
2. Download `google-services.json` and place it in `app/`.
3. In **Authentication → Sign-in method**, enable **Email/Password**.
4. In **Firestore Database**, create a database and set these security rules (each user can only access their own data under `users/{uid}`, there is no test mode):

```
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /users/{userId}/{document=**} {
      allow read, write: if request.auth != null && request.auth.uid == userId;
    }
  }
}
```

### API key

No API key is needed. Task ideas come from the public `https://dummyjson.com/todos` endpoint. Internet access is needed for sign in, for cloud operations and for refreshing the ideas feed.

## Libraries

Jetpack Compose with Material 3, Navigation Compose, Koin (dependency injection), Kotlin Coroutines and Flow, Firebase Authentication, Cloud Firestore, Firebase Analytics and Cloud Messaging, Retrofit with Gson, Room, and Preferences DataStore.

## Architecture

The app uses a single Activity, Jetpack Compose, Navigation Compose, MVVM and unidirectional data flow. The `domain` layer has no Android, Room, Retrofit or Firebase imports. Repository interfaces live in `domain`, their implementations in `data`.

```mermaid
flowchart TD
    UI[Compose screens] -->|events| VM[ViewModels]
    VM -->|state via StateFlow| UI
    VM --> UC[Save and delete use cases]
    UC --> TR[TaskRepository in domain]
    TR --> FS[TaskRepositoryImpl with Firestore in data]
    VM --> AR[AuthRepository in domain]
    AR --> FA[FirebaseAuthRepository in data]
    VM --> IR[IdeaRepository]
    IR --> API[Retrofit API]
    IR --> DB[Room DAO and database]
    VM --> SR[SettingsRepository]
    SR --> DS[DataStore]
```

### Package tree

```
com.example.deadliner
├── MainActivity.kt            single Activity, hosts AppNavigation only
├── DeadlinerApp.kt            Application, starts Koin
├── ui/                        presentation layer
│   ├── AppNavigation.kt       NavHost and routes (detail/{taskId} takes an argument)
│   ├── TasksViewModel.kt, AuthViewModel.kt, IdeasViewModel.kt
│   ├── TasksUiState.kt, AuthUiState.kt
│   ├── screens/               Compose screens
│   ├── components/            reusable components
│   └── theme/                 Material 3 colors, typography, spacing
├── domain/                    business logic, no Android imports
│   ├── model/                 Task, Idea
│   ├── repository/            TaskRepository (interface)
│   ├── auth/                  AuthRepository (interface)
│   └── usecase/               SaveTaskUseCase, DeleteTaskUseCase
├── data/                      implementations
│   ├── repository/            TaskRepositoryImpl, IdeaRepository, SettingsRepository, TaskDocument (mapper)
│   ├── auth/                  FirebaseAuthRepository
│   ├── remote/                ApiService, DTOs (Retrofit)
│   └── local/                 Room entity, DAO, database
├── di/                        Koin modules (app, network, firebase)
└── notifications/             timer notification helper, messaging service
```

## Course checklist

| Requirement | Implementation |
| --- | --- |
| AR-1–3 | `domain`, `data`, `ui`, `di`; `domain/repository/TaskRepository.kt` and `data/repository/TaskRepositoryImpl.kt` |
| AR-4 | `domain/usecase/SaveTaskUseCase.kt`, `DeleteTaskUseCase.kt` |
| AR-5–7 | `ui/TasksViewModel.kt`, `AuthViewModel.kt`, `di/AppModule.kt` |
| AR-8 | `data/repository/TaskDocument.kt`, `IdeaRepository.kt` |
| AR-9–10 | `MainActivity.kt`, `AndroidManifest.xml`, `notifications/PushService.kt` |
| FN-1 | Debug APK in the [v1.0 release](https://github.com/tgnuraaaaaa17/Deadliner-Final/releases/tag/v1.0), installed and tested on a clean emulator |
| FN-2–3 | `ui/screens/AddTaskScreen.kt`, `TaskDetailScreen.kt`, `ui/AppNavigation.kt` |
| FN-4 | `data/remote/ApiService.kt`, `di/NetworkModule.kt`, `IdeaRepository.kt` |
| FN-5 | `ui/screens/HomeScreen.kt`, `TaskListScreen.kt`, `IdeasScreen.kt` |
| FN-6, FN-8 | `data/local/IdeaDao.java`, `IdeaDatabase.java`, `IdeaRepository.kt` |
| FN-7 | `data/repository/SettingsRepository.kt`, `ui/TasksViewModel.kt` |
| FN-9–11 | `ui/TasksViewModel.kt`, `TasksUiState.kt`, `IdeasViewModel.kt`, `ui/screens/AuthScreen.kt` |
| FN-12 | `ui/screens/HomeScreen.kt`, `StudyTimerCard.kt`, `notifications/StudyNotificationHelper.kt` |
| FN-13–14 | `data/auth/FirebaseAuthRepository.kt`, `data/repository/TaskRepositoryImpl.kt` (data under `users/{uid}/tasks`, owner-only rules above) |
| UI-1–10 | `ui/screens`, `ui/components`, `ui/theme` |
| CQ-1–4 | Kotlin sources and `./gradlew :app:lintDebug` |
| DD-1–7 | Git history, this README, screenshots, demo video and the v1.0 release |

## Screenshots

| Sign in | Create account | Home |
| --- | --- | --- |
| ![Sign in](screenshots/sign_in.png) | ![Create account](screenshots/sign_up.png) | ![Home](screenshots/home_final.png) |

| All tasks | Add task | Task ideas |
| --- | --- | --- |
| ![All tasks](screenshots/tasks_final.png) | ![Add task](screenshots/add_final.png) | ![Task ideas](screenshots/ideas_final.png) |

| Task details | Sign out confirmation |
| --- | --- |
| ![Task details](screenshots/details_final.png) | ![Sign out confirmation](screenshots/signout_confirmation.png) |

### Dark theme

| Home | Task details | Add task |
| --- | --- | --- |
| ![Home, dark](screenshots/home_dark.png) | ![Task details, dark](screenshots/details_dark.png) | ![Add task, dark](screenshots/add_dark.png) |

## Build and test

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
./gradlew :app:lintDebug
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Demo video

[Watch the two-minute Deadliner walkthrough](final-materials/Deadliner_Demo.webm). The video is silent and shows account screens, task management, ideas, the study timer and sign out confirmation.

## Future improvements

Add a structured date picker, reminder scheduling that survives process termination, and more automated UI tests.
