# Deadliner

Deadliner helps students track assignments, subjects and deadlines. Students can create, view, edit, complete, favorite and delete tasks. The app also offers search, subject filters, a study timer and a public task-idea feed.

## Run locally

1. Open the project folder in Android Studio and wait for Gradle sync.
2. Use an Android emulator or device with API 25 or newer. Notification permission is requested on supported Android versions when starting the timer.
3. Run the `app` configuration. Internet access is needed for the initial account and cloud operations and for refreshing the public idea feed.
4. Use the Firebase configuration associated with this Android application. The project expects `app/google-services.json`.

## Architecture

The app uses a single Activity, Jetpack Compose, Navigation Compose, MVVM, Koin, Firebase Authentication and Firestore. Retrofit with Gson loads public task ideas. Room caches those ideas and DataStore remembers the home-screen sort setting.

```mermaid
flowchart TD
    UI[Compose screens] -->|events| VM[ViewModels]
    VM -->|state via StateFlow| UI
    VM --> UC[Save and delete use cases]
    UC --> TR[TaskRepository]
    TR --> FS[Firestore implementation]
    VM --> IR[IdeaRepository]
    IR --> API[Retrofit API]
    IR --> DB[Room DAO and database]
    VM --> SR[SettingsRepository]
    SR --> DS[DataStore]
```

## Packages

- `ui` contains navigation, UI states and ViewModels.
- `ui/screens`, `ui/components` and `ui/theme` contain Compose screens, reusable components and styling.
- `domain/model`, `domain/repository` and `domain/usecase` contain domain models, contracts and task actions.
- `data` contains cloud mapping, API models, Room classes and repository implementations.
- `di` contains Koin modules. `notifications` contains the timer notification helper and messaging service.

## Course checklist

| Requirement | Implementation |
| --- | --- |
| AR-1–3 | `domain`, `data`, `ui`, `di`; `TaskRepository` and `TaskRepositoryImpl` |
| AR-4 | `domain/usecase/SaveTaskUseCase.kt`, `DeleteTaskUseCase.kt` |
| AR-5–7 | `ui/TasksViewModel.kt`, `AuthViewModel.kt`, `di/AppModule.kt` |
| AR-8 | `data/repository/TaskDocument.kt`, `IdeaRepository.kt` |
| AR-9–10 | `MainActivity.kt`, `AndroidManifest.xml`, `notifications/PushService.kt` |
| FN-1 | Debug APK in `app/build/outputs/apk/debug/`; clean emulator test still required |
| FN-2–3 | `ui/screens/AddTaskScreen.kt`, `TaskDetailScreen.kt`, `ui/AppNavigation.kt` |
| FN-4 | `data/remote /ApiService.kt`, `di/NetworkModule.kt`, `IdeaRepository.kt` |
| FN-5 | `ui/screens/HomeScreen.kt`, `TaskListScreen.kt`, `IdeasScreen.kt` |
| FN-6, FN-8 | `data/local/IdeaDao.java`, `IdeaDatabase.java`, `IdeaRepository.kt` |
| FN-7 | `data/repository/SettingsRepository.kt`, `ui/TasksViewModel.kt` |
| FN-9–11 | `ui/TasksViewModel.kt`, `TasksUiState.kt`, `IdeasViewModel.kt` |
| FN-12 | `ui/screens/HomeScreen.kt`, `StudyTimerCard.kt`, `notifications/StudyNotificationHelper.kt` |
| FN-13–14 | `data/auth/FirebaseAuthRepository.kt`, `TaskRepositoryImpl.kt`; console verification remains |
| UI-1–10 | `ui/screens`, `ui/components`, `ui/theme`; verify rotation and accessibility on device |
| CQ-1–4 | Kotlin sources and `./gradlew :app:lintDebug` |
| DD-1–7 | Git history, this README, screenshots below; publish APK and demo video before submission |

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

## Final defense

The editable slides are in [Deadliner_Final.pptx](final-materials/Deadliner_Final.pptx). Kazakh speaking notes and questions are in [DEFENSE_KK.md](DEFENSE_KK.md).
