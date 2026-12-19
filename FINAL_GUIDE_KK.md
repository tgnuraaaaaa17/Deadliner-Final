# Deadliner финалына арналған нұсқаулық

Код жоба файлдарына енгізілді. Оларды қайта көшіріп жазудың қажеті жоқ. Төменде әр файлдың орны, қызметі және Android Studio ішінде ашу жолы берілген. Толық код осы нұсқаулықтың соңында да берілген.

## 1. Файлды ашу

1. Android Studio ішінде сол жақтағы **Project** панелін аш.
2. Жоғарыдағы көрініс тізімінен **Project** таңда. Бұл нақты папкаларды көрсетеді.
3. `app → src → main → java → com → example → deadliner` ішіне кір.
4. Кестедегі папкадан файлды екі рет бас.
5. Жаңа Kotlin файл керек болса, тиісті пакетке оң жақ батырмамен басып, **New → Kotlin Class/File → File** таңда. Файл атауын кеңейтімсіз жаз.
6. Java файл үшін **New → Java Class** таңда. Атауы кестедегідей болсын.

Кейбір бұрынғы папкалардың атауында соңғы бос орын бар. Android Studio пакет көрінісінде олар бірігіп көрінуі мүмкін. Нақты жолды тексеру үшін Project көрінісін қолдан.

## 2. Қосылған файлдар

Барлық жол `app/src/main/java/com/example/deadliner/` ішінен басталады.

| Файл | Қызметі |
| --- | --- |
| `domain/usecase/SaveTaskUseCase.kt` | Тапсырма қосу және өңдеу |
| `domain/usecase/DeleteTaskUseCase.kt` | Тапсырма жою |
| `domain/model/Idea.kt` | API ұсынған тапсырма үлгісі |
| `data/repository/TaskDocument.kt` | Бұлттағы деректі домен моделіне айналдыру |
| `data/repository/IdeaRepository.kt` | API мен Room арасындағы байланыс |
| `data/repository/SettingsRepository.kt` | Сұрыптау баптауын сақтау |
| `data/local/CachedIdea.java` | Room кестесінің моделі |
| `data/local/IdeaDao.java` | Кэшті оқу және жаңарту |
| `data/local/IdeaDatabase.java` | Room дерекқоры |
| `ui/IdeasViewModel.kt` | Идеялар экранының күйі |
| `ui/screens/IdeasScreen.kt` | Идеялар тізімі |

## 3. Өзгертілген негізгі файлдар

| Файл | Не өзгерді |
| --- | --- |
| `ui/screens/HomeScreen.kt` | Шығуды растау, сұрыптау, идеялар, айналдыру |
| `ui/screens/AddTaskScreen.kt` | Қосып-өңдеу формасы, сақталмаған өзгерісті растау |
| `ui/screens/TaskDetailScreen.kt` | Өңдеу батырмасы, жою аяқталған соң қайту |
| `ui/TasksViewModel.kt` | Сақтау, жою, сұрыптау және экран күйі |
| `ui/TasksUiState.kt` | Сақтау мен сұрыптау күйі |
| `ui/AppNavigation.kt` | Өңдеу және идеялар бағыттары |
| `domain/model/Task.kt` | Firebase-ке тәуелсіз тапсырма моделі |
| `domain/repository /TaskRepository.kt` | Өңдеу әдісі |
| `data/repository /TaskRepositoryImpl.kt` | Деректерді оқу және өзгерту |
| `di/AppModule.kt`, `di/NetworkModule.kt` | Koin арқылы тәуелділіктерді байланыстыру |
| `app/build.gradle.kts` | Room және DataStore кітапханалары |

## 4. Іске қосу және тексеру

1. **Sync Project with Gradle Files** бас.
2. **Device Manager** арқылы эмулятор ашып, **Run** бас.
3. Тіркеліп, тапсырма қос. Толық ақпараттан өңдеп, қайта сақта.
4. Тапсырма формасына мәтін жазып, артқа қайт. Растау терезесін тексер.
5. Жою және аккаунттан шығу растауларын тексер.
6. **Task ideas** аш. Бір рет жаңартқаннан кейін интернетсіз кэштің көрінуін тексер.
7. **Sort** батырмасын басып, қолданбаны қайта аш. Баптау сақталуы керек.
8. Экранды бұрып, формадағы мәтінді тексер.
9. Таймерді іске қосып, хабарландыруға рұқсат бермегендегі және бергендегі әрекетті тексер.

## 5. Тапсыру

- README ішіндегі ескі суреттерді жаңа экран суреттерімен ауыстыр.
- Екі минуттық бейне жазып, сілтемесін README ішіне енгіз.
- Debug APK файлын `app/build/outputs/apk/debug/app-debug.apk` жолынан ал.
- GitHub-та APK үшін Release жариялау және Teams ішіне сілтеме мен презентация жүктеу әлі өзіңе қалады.
- Мерзім 20.12.2026, сағат 01:00.

## 6. Қорғау

Үш минутта мәселені, негізгі экрандарды, архитектураны және болашақ жақсартуларды түсіндір. Демо кезінде қосу → өңдеу → аяқтау → жою жолын көрсет. Бір батырманың оқиғасы ViewModel, use case, repository арқылы дерекке қалай жететінін түсіндіре ал.

## 7. Толық код

Төмендегі код көшірмелері жоба файлдарымен бірдей. Өзгеріс енгізсең, алдымен жоба файлын өзгерт.

### app/src/main/java/com/example/deadliner/domain/model/Task.kt

```kotlin
package com.example.deadliner.domain.model

data class Task(
    val id: String = "",
    val title: String = "",
    val subject: String = "",
    val deadline: String = "",
    val description: String = "",
    val isCompleted: Boolean = false,
    val isFavourite: Boolean = false,
    val createdAtMillis: Long? = null
)

```

### app/src/main/java/com/example/deadliner/domain/model/Idea.kt

```kotlin
package com.example.deadliner.domain.model

data class Idea(val id: Int, val title: String)

```

### app/src/main/java/com/example/deadliner/domain/repository /TaskRepository.kt

```kotlin
package com.example.deadliner.domain.repository

import com.example.deadliner.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    val subjects: List<String>

    fun observeTasks(): Flow<List<Task>>
    suspend fun addTask(title: String, subject: String, deadline: String)
    suspend fun toggleFavourite(id: String)
    suspend fun toggleCompleted(id: String)
    suspend fun updateTask(id: String, title: String, subject: String, deadline: String)
    suspend fun deleteTask(id: String)
}
```

### app/src/main/java/com/example/deadliner/domain/usecase/SaveTaskUseCase.kt

```kotlin
package com.example.deadliner.domain.usecase

import com.example.deadliner.domain.repository.TaskRepository

class SaveTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(id: String?, title: String, subject: String, deadline: String) {
        require(title.isNotBlank() && subject.isNotBlank() && deadline.isNotBlank())
        if (id == null) repository.addTask(title.trim(), subject, deadline.trim())
        else repository.updateTask(id, title.trim(), subject, deadline.trim())
    }
}

```

### app/src/main/java/com/example/deadliner/domain/usecase/DeleteTaskUseCase.kt

```kotlin
package com.example.deadliner.domain.usecase

import com.example.deadliner.domain.repository.TaskRepository

class DeleteTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(id: String) = repository.deleteTask(id)
}

```

### app/src/main/java/com/example/deadliner/data/repository/TaskDocument.kt

```kotlin
package com.example.deadliner.data.repository

import com.example.deadliner.domain.model.Task
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import com.google.firebase.firestore.PropertyName

data class TaskDocument(
    @get:DocumentId val id: String = "",
    val title: String = "",
    val subject: String = "",
    val deadline: String = "",
    val description: String = "",
    @get:PropertyName("isCompleted") @set:PropertyName("isCompleted")
    var isCompleted: Boolean? = null,
    @get:PropertyName("isFavourite") @set:PropertyName("isFavourite")
    var isFavourite: Boolean? = null,
    val completed: Boolean? = null,
    val favourite: Boolean? = null,
    @get:ServerTimestamp val createdAt: Timestamp? = null
)

fun TaskDocument.toDomain() = Task(
    id, title, subject, deadline, description, isCompleted ?: completed ?: false, isFavourite ?: favourite ?: false,
    createdAt?.toDate()?.time
)

```

### app/src/main/java/com/example/deadliner/data/repository /TaskRepositoryImpl.kt

```kotlin
package com.example.deadliner.data.repository

import com.example.deadliner.domain.model.Task
import com.example.deadliner.domain.repository.TaskRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class TaskRepositoryImpl(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth
) : TaskRepository {

    override val subjects = sampleSubjects

    private fun tasksCollection() =
        db.collection("users")
            .document(checkNotNull(auth.currentUser?.uid) {
                "User must be signed in before loading tasks."
            })
            .collection("tasks")

    override fun observeTasks(): Flow<List<Task>> = callbackFlow {
        var registration: ListenerRegistration? = null

        try {
            registration = tasksCollection()
                .orderBy("createdAt")
                .addSnapshotListener { snapshot, error ->
                    if (error != null) {
                        close(error)
                        return@addSnapshotListener
                    }

                    if (snapshot != null) {
                        trySend(snapshot.toObjects(TaskDocument::class.java).map { it.toDomain() })
                    }
                }
        } catch (error: Exception) {
            close(error)
        }

        awaitClose { registration?.remove() }
    }

    override suspend fun addTask(
        title: String,
        subject: String,
        deadline: String
    ) {
        tasksCollection().add(
            TaskDocument(
                title = title,
                subject = subject,
                deadline = deadline,
                description = "No description yet."
            )
        ).await()
    }

    override suspend fun toggleFavourite(id: String) {
        val task = tasksCollection().document(id).get().await()
            .toObject(TaskDocument::class.java) ?: return

        tasksCollection().document(id)
            .update("isFavourite", !(task.isFavourite ?: task.favourite ?: false))
            .await()
    }

    override suspend fun toggleCompleted(id: String) {
        val task = tasksCollection().document(id).get().await()
            .toObject(TaskDocument::class.java) ?: return

        tasksCollection().document(id)
            .update("isCompleted", !(task.isCompleted ?: task.completed ?: false))
            .await()
    }

    override suspend fun updateTask(id: String, title: String, subject: String, deadline: String) {
        tasksCollection().document(id).update(
            mapOf("title" to title, "subject" to subject, "deadline" to deadline)
        ).await()
    }

    override suspend fun deleteTask(id: String) {
        tasksCollection().document(id).delete().await()
    }
}
```

### app/src/main/java/com/example/deadliner/data/repository/IdeaRepository.kt

```kotlin
package com.example.deadliner.data.repository

import com.example.deadliner.data.local.CachedIdea
import com.example.deadliner.data.local.IdeaDao
import com.example.deadliner.data.remote.ApiService
import com.example.deadliner.domain.model.Idea
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class IdeaRepository(private val api: ApiService, private val dao: IdeaDao) {
    fun observe() = dao.observe().map { rows -> rows.map { Idea(it.id, it.title) } }

    suspend fun refresh() {
        val response = api.getTodos()
        val rows = response.todos.map { dto ->
            CachedIdea().apply {
                id = dto.id
                title = dto.todo
            }
        }
        withContext(Dispatchers.IO) { dao.replaceAll(rows) }
    }
}

```

### app/src/main/java/com/example/deadliner/data/repository/SettingsRepository.kt

```kotlin
package com.example.deadliner.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.map

class SettingsRepository(private val store: DataStore<Preferences>) {
    private val sortKey = booleanPreferencesKey("sort_alphabetically")
    val sortAlphabetically = store.data.map { it[sortKey] ?: false }

    suspend fun setSortAlphabetically(enabled: Boolean) {
        store.edit { it[sortKey] = enabled }
    }
}

```

### app/src/main/java/com/example/deadliner/data/local/CachedIdea.java

```java
package com.example.deadliner.data.local;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "cached_ideas")
public class CachedIdea {
    @PrimaryKey public int id;
    @NonNull public String title = "";
}

```

### app/src/main/java/com/example/deadliner/data/local/IdeaDao.java

```java
package com.example.deadliner.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

@Dao
public abstract class IdeaDao {
    @Query("SELECT * FROM cached_ideas ORDER BY id")
    public abstract Flow<List<CachedIdea>> observe();

    @Query("DELETE FROM cached_ideas")
    protected abstract void clear();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    protected abstract void insert(List<CachedIdea> ideas);

    @Transaction
    public void replaceAll(List<CachedIdea> ideas) {
        clear();
        insert(ideas);
    }
}

```

### app/src/main/java/com/example/deadliner/data/local/IdeaDatabase.java

```java
package com.example.deadliner.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {CachedIdea.class}, version = 1, exportSchema = false)
public abstract class IdeaDatabase extends RoomDatabase {
    public abstract IdeaDao ideas();
}

```

### app/src/main/java/com/example/deadliner/di/AppModule.kt

```kotlin
package com.example.deadliner.di

import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.example.deadliner.data.local.IdeaDatabase
import com.example.deadliner.data.repository.IdeaRepository
import com.example.deadliner.data.repository.SettingsRepository
import com.example.deadliner.ui.IdeasViewModel
import com.example.deadliner.data.auth.FirebaseAuthRepository
import com.example.deadliner.data.repository.TaskRepositoryImpl
import com.example.deadliner.domain.usecase.SaveTaskUseCase
import com.example.deadliner.domain.usecase.DeleteTaskUseCase
import com.example.deadliner.domain.auth.AuthRepository
import com.example.deadliner.domain.repository.TaskRepository
import com.example.deadliner.notifications.StudyNotificationHelper
import com.example.deadliner.ui.AuthViewModel
import com.example.deadliner.ui.TasksViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

private val android.content.Context.settingsStore by preferencesDataStore(name = "settings")

val appModule = module {
    single { androidContext().settingsStore }
    single { SettingsRepository(get()) }
    single { Room.databaseBuilder(androidContext(), IdeaDatabase::class.java, "ideas.db").build() }
    single { get<IdeaDatabase>().ideas() }
    single { IdeaRepository(get(), get()) }
    viewModel { IdeasViewModel(get()) }
    single<AuthRepository> {
        FirebaseAuthRepository(
            firebaseAuth = get(),
            firestore = get()
        )
    }
    single<TaskRepository> {
        TaskRepositoryImpl(
            db = get(),
            auth = get()
        )
    }

    single {
        StudyNotificationHelper(androidContext())
    }

    factory { SaveTaskUseCase(get()) }
    factory { DeleteTaskUseCase(get()) }

    viewModel {
        AuthViewModel(authRepository = get())
    }

    viewModel {
        TasksViewModel(
            repository = get(),
            settings = get(),
            saveTask = get(),
            deleteTask = get(),
            notificationHelper = get(),
            analytics = get()
        )
    }

}
```

### app/src/main/java/com/example/deadliner/di/NetworkModule.kt

```kotlin
package com.example.deadliner.di

import com.example.deadliner.data.remote.ApiService
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val networkModule = module {
    single<ApiService> {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}

```

### app/src/main/java/com/example/deadliner/ui/TasksUiState.kt

```kotlin
package com.example.deadliner.ui

import com.example.deadliner.domain.model.Task

data class TaskDraft(
    val title: String = "",
    val deadline: String = "",
    val subject: String? = null
) {
    val canSave: Boolean
        get() = title.isNotBlank() && deadline.isNotBlank() && subject != null
}

data class TasksUiState(
    val isLoading: Boolean = true,
    val error: String? = null,
    val allTasks: List<Task> = emptyList(),
    val visibleTasks: List<Task> = emptyList(),
    val subjects: List<String> = emptyList(),
    val searchQuery: String = "",
    val selectedSubject: String? = null,
    val draft: TaskDraft = TaskDraft(),
    val sortAlphabetically: Boolean = false,
    val isSaving: Boolean = false,
    val saveError: String? = null,


    val timerMinutes: String = "25",
    val timerRemainingSeconds: Int? = null,
    val isTimerRunning: Boolean = false,
    val timerError: String? = null
)
```

### app/src/main/java/com/example/deadliner/ui/TasksViewModel.kt

```kotlin
package com.example.deadliner.ui

import android.os.Bundle
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.deadliner.data.repository.SettingsRepository
import kotlinx.coroutines.flow.asSharedFlow
import com.example.deadliner.domain.usecase.SaveTaskUseCase
import com.example.deadliner.domain.usecase.DeleteTaskUseCase
import com.example.deadliner.domain.model.Task
import com.example.deadliner.domain.repository.TaskRepository
import com.example.deadliner.notifications.StudyNotificationHelper
import com.google.firebase.analytics.FirebaseAnalytics
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.collect


private data class TaskStreamState(
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)
private const val TAG = "TasksViewModel"

class TasksViewModel(
    private val repository: TaskRepository,
    private val settings: SettingsRepository,
    private val saveTask: SaveTaskUseCase,
    private val deleteTask: DeleteTaskUseCase,
    private val notificationHelper: StudyNotificationHelper,
    private val analytics: FirebaseAnalytics
) : ViewModel() {

    private val _uiState = MutableStateFlow(TasksUiState())
    val uiState: StateFlow<TasksUiState> = _uiState.asStateFlow()

    private val retryTasks = MutableSharedFlow<Unit>(
        extraBufferCapacity = 1
    )

    private val _saved = MutableSharedFlow<Unit>()
    val saved = _saved.asSharedFlow()
    private val _deleted = MutableSharedFlow<Unit>()
    val deleted = _deleted.asSharedFlow()
    private var editingId: String? = null

    fun prepareDraft(id: String?, initialTitle: String = "") {
        editingId = id
        val task = _uiState.value.allTasks.firstOrNull { it.id == id }
        if (id != null && task == null) return
        _uiState.update {
            it.copy(
                draft = if (task == null) TaskDraft(title = initialTitle) else TaskDraft(task.title, task.deadline, task.subject),
                saveError = null
            )
        }
    }

    private var tasksJob: Job? = null
    private var studyTimerJob: Job? = null

    @OptIn(ExperimentalCoroutinesApi::class)
    private val tasksState: StateFlow<TaskStreamState> =
        retryTasks
            .onStart {
                emit(Unit)
            }
            .flatMapLatest {
                repository.observeTasks()
                    .map { tasks ->
                        TaskStreamState(
                            tasks = tasks,
                            isLoading = false
                        )
                    }
                    .onStart {
                        emit(TaskStreamState(isLoading = true))
                    }
                    .catch { error ->
                        emit(
                            TaskStreamState(
                                isLoading = false,
                                error = error.localizedMessage
                                    ?: "Could not load tasks."
                            )
                        )
                    }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = TaskStreamState(isLoading = true)
            )

    init {
        viewModelScope.launch {
            settings.sortAlphabetically.collect { enabled ->
                _uiState.update { state ->
                    state.copy(
                        sortAlphabetically = enabled,
                        visibleTasks = filter(state.allTasks, state.searchQuery, state.selectedSubject, enabled)
                    )
                }
            }
        }
        _uiState.update {
            it.copy(subjects = repository.subjects)
        }

        tasksJob = viewModelScope.launch {
            tasksState.collect { streamState ->
                _uiState.update { currentState ->
                    currentState.copy(
                        isLoading = streamState.isLoading,
                        error = streamState.error,
                        allTasks = streamState.tasks,
                        visibleTasks = filter(
                            tasks = streamState.tasks,
                            query = currentState.searchQuery,
                            subject = currentState.selectedSubject,
                            alphabetical = currentState.sortAlphabetically
                        ),
                        subjects = repository.subjects
                    )
                }
            }
        }
    }

    fun loadTasks() {
        retryTasks.tryEmit(Unit)
    }
    override fun onCleared() {
        tasksJob?.cancel()
        studyTimerJob?.cancel()
        Log.d(TAG, "TasksViewModel cleared")
        super.onCleared()
    }


    fun toggleSort() {
        viewModelScope.launch {
            try {
                settings.setSortAlphabetically(!_uiState.value.sortAlphabetically)
            } catch (error: kotlinx.coroutines.CancellationException) {
                throw error
            } catch (error: Exception) {
                showError(error, "Could not save the setting.")
            }
        }
    }

    fun onTimerMinutesChange(value: String) {
        _uiState.update {
            it.copy(
                timerMinutes = value.filter(Char::isDigit).take(3),
                timerError = null
            )
        }
    }

    fun startStudyTimer() {
        val minutes = _uiState.value.timerMinutes.toIntOrNull()

        if (minutes == null || minutes !in 1..180) {
            _uiState.update {
                it.copy(timerError = "Enter a timer from 1 to 180 minutes.")
            }
            return
        }

        studyTimerJob?.cancel()

        var secondsLeft = minutes * 60
        _uiState.update {
            it.copy(
                timerRemainingSeconds = secondsLeft,
                isTimerRunning = true,
                timerError = null
            )
        }

        studyTimerJob = viewModelScope.launch {
            while (secondsLeft > 0) {
                delay(1_000)
                secondsLeft -= 1

                _uiState.update {
                    it.copy(timerRemainingSeconds = secondsLeft)
                }
            }

            _uiState.update {
                it.copy(
                    isTimerRunning = false,
                    timerRemainingSeconds = 0
                )
            }

            try {
                val notificationShown =
                    notificationHelper.showTimerFinished()

                if (!notificationShown) {
                    _uiState.update {
                        it.copy(
                            timerError =
                                "Allow notifications to receive the timer alert."
                        )
                    }
                }
            } catch (error: SecurityException) {
                _uiState.update {
                    it.copy(
                        timerError =
                            "Notification permission is not available."
                    )
                }
            }
        }
    }

    fun stopStudyTimer() {
        studyTimerJob?.cancel()
        studyTimerJob = null

        _uiState.update {
            it.copy(
                isTimerRunning = false,
                timerRemainingSeconds = null,
                timerError = null
            )
        }
    }

    fun onTimerPermissionDenied() {
        _uiState.update {
            it.copy(
                timerError =
                    "Notifications are denied. Allow them in app settings."
            )
        }
    }

    // MARK: Search and filters

    fun onSearchChange(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                visibleTasks = filter(
                    tasks = state.allTasks,
                    query = query,
                    subject = state.selectedSubject,
                    alphabetical = state.sortAlphabetically
                )
            )
        }
    }

    fun onSubjectSelected(subject: String) {
        _uiState.update { state ->
            val selectedSubject =
                if (state.selectedSubject == subject) null else subject

            state.copy(
                selectedSubject = selectedSubject,
                visibleTasks = filter(
                    tasks = state.allTasks,
                    query = state.searchQuery,
                    subject = selectedSubject,
                    alphabetical = state.sortAlphabetically
                )
            )
        }
    }

    // MARK: Firestore actions

    fun onFavouriteClick(id: String) {
        viewModelScope.launch {
            runCatching {
                repository.toggleFavourite(id)
            }.onFailure { error ->
                showError(error, "Could not update the task.")
            }
        }
    }

    fun onToggleCompleted(id: String) {
        val task = _uiState.value.allTasks.firstOrNull { it.id == id }
        val willBeCompleted = task?.isCompleted == false

        viewModelScope.launch {
            runCatching {
                repository.toggleCompleted(id)
            }.onSuccess {
                if (willBeCompleted) {
                    logTaskCompleted()
                }
            }.onFailure { error ->
                showError(error, "Could not update the task.")
            }
        }
    }

    fun onDraftTitleChange(title: String) {
        _uiState.update {
            it.copy(draft = it.draft.copy(title = title))
        }
    }

    fun onDraftDeadlineChange(deadline: String) {
        _uiState.update {
            it.copy(draft = it.draft.copy(deadline = deadline))
        }
    }

    fun onDraftSubjectSelected(subject: String) {
        _uiState.update {
            it.copy(draft = it.draft.copy(subject = subject))
        }
    }

    fun onSaveTask() {
        val draft = _uiState.value.draft
        val subject = draft.subject ?: return
        if (!draft.canSave || _uiState.value.isSaving) return
        _uiState.update { it.copy(isSaving = true, saveError = null) }
        viewModelScope.launch {
            try {
                saveTask(editingId, draft.title, subject, draft.deadline)
                if (editingId == null) logTaskCreated(subject)
                _uiState.update { it.copy(draft = TaskDraft(), isSaving = false) }
                _saved.emit(Unit)
            } catch (error: kotlinx.coroutines.CancellationException) {
                throw error
            } catch (error: Exception) {
                _uiState.update { it.copy(isSaving = false, saveError = "Could not save. Please try again.") }
            }
        }
    }

    fun onDeleteTask(id: String) {
        viewModelScope.launch {
            try {
                deleteTask(id)
                _deleted.emit(Unit)
            } catch (error: kotlinx.coroutines.CancellationException) {
                throw error
            } catch (error: Exception) {
                showError(error, "Could not delete the task.")
            }
        }
    }

    // MARK: State and Analytics

    private fun publish(tasks: List<Task>) {
        _uiState.update { state ->
            state.copy(
                isLoading = false,
                error = null,
                allTasks = tasks,
                visibleTasks = filter(
                    tasks = tasks,
                    query = state.searchQuery,
                    subject = state.selectedSubject,
                    alphabetical = state.sortAlphabetically
                )
            )
        }
    }

    private fun showError(error: Throwable, fallback: String) {
        Log.e(TAG, fallback, error)
        _uiState.update {
            it.copy(
                isLoading = false,
                error = error.localizedMessage ?: fallback
            )
        }
    }

    private fun logTaskCreated(subject: String) {
        val params = Bundle().apply {
            putString("subject", subject)
        }
        analytics.logEvent("task_created", params)
    }

    private fun logTaskCompleted() {
        val params = Bundle().apply {
            putBoolean("completed", true)
        }
        analytics.logEvent("task_completed", params)
    }

    private fun filter(
        tasks: List<Task>,
        query: String,
        subject: String?,
        alphabetical: Boolean = false
    ): List<Task> {
        val filtered = tasks.filter { task ->
            (subject == null || task.subject == subject) &&
                    (
                            query.isBlank() ||
                                    task.title.contains(
                                        other = query.trim(),
                                        ignoreCase = true
                                    )
                            )
        }
        return if (alphabetical) filtered.sortedBy { it.title.lowercase() } else filtered
    }
}
```

### app/src/main/java/com/example/deadliner/ui/IdeasViewModel.kt

```kotlin
package com.example.deadliner.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.deadliner.data.repository.IdeaRepository
import com.example.deadliner.domain.model.Idea
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class IdeasUiState(
    val ideas: List<Idea> = emptyList(),
    val loading: Boolean = true,
    val error: String? = null
)

class IdeasViewModel(private val repository: IdeaRepository) : ViewModel() {
    private val _state = MutableStateFlow(IdeasUiState())
    val state = _state.asStateFlow()

    private var refreshing = false

    init {
        viewModelScope.launch {
            repository.observe().catch {
                _state.update { it.copy(error = "Could not read the local cache.", loading = false) }
            }.collect { ideas -> _state.update { it.copy(ideas = ideas) } }
        }
        refresh()
    }

    fun refresh() {
        if (_state.value.loading && refreshing) return
        refreshing = true
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            try {
                repository.refresh()
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                _state.update { it.copy(error = "Could not refresh. Saved ideas remain available.") }
            } finally {
                refreshing = false
                _state.update { it.copy(loading = false) }
            }
        }
    }

}

```

### app/src/main/java/com/example/deadliner/ui/AppNavigation.kt

```kotlin
package com.example.deadliner.ui

import android.net.Uri
import com.example.deadliner.ui.screens.IdeasScreen
import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.deadliner.domain.auth.AuthRepository
import com.example.deadliner.ui.screens.AddTaskRoute
import com.example.deadliner.ui.screens.AuthScreen
import com.example.deadliner.ui.screens.HomeRoute
import com.example.deadliner.ui.screens.TaskDetailRoute
import com.example.deadliner.ui.screens.TaskListRoute
import com.google.firebase.analytics.FirebaseAnalytics
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val authRepository = koinInject<AuthRepository>()
    val analytics = koinInject<FirebaseAnalytics>()

    val startDestination = if (authRepository.currentUserId == null) {
        "auth"
    } else {
        "home"
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("auth") {
            val authViewModel: AuthViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "auth")
            }

            AuthScreen(
                viewModel = authViewModel,
                onAuthenticated = {
                    navController.navigate("home") {
                        popUpTo("auth") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("home") {
            val viewModel: TasksViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "home")
            }

            HomeRoute(
                viewModel = viewModel,
                onTaskClick = { taskId ->
                    navController.navigate("detail/$taskId")
                },
                onAddClick = {
                    navController.navigate("add")
                },
                onSeeAllClick = {
                    navController.navigate("list")
                },
                onIdeas = { navController.navigate("ideas") },
                onSignOut = {
                    authRepository.signOut()
                    navController.navigate("auth") {
                        popUpTo("home") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("list") {
            val viewModel: TasksViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "list")
            }

            TaskListRoute(
                viewModel = viewModel,
                onTaskClick = { taskId ->
                    navController.navigate("detail/$taskId")
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "detail/{taskId}",
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.StringType
                }
            )
        ) { entry ->
            val viewModel: TasksViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "detail")
            }

            TaskDetailRoute(
                taskId = entry.arguments?.getString("taskId"),
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                },
                onEdit = { id -> navController.navigate("edit/$id") }
            )
        }

        composable(
            route = "edit/{taskId}",
            arguments = listOf(navArgument("taskId") { type = NavType.StringType })
        ) { entry ->
            val viewModel: TasksViewModel = koinViewModel()
            AddTaskRoute(
                viewModel = viewModel,
                taskId = entry.arguments?.getString("taskId"),
                onBack = { navController.popBackStack() }
            )
        }

        composable("ideas") {
            val viewModel: IdeasViewModel = koinViewModel()
            IdeasScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onUse = { title -> navController.navigate("add?title=${Uri.encode(title)}") }
            )
        }

        composable(
            route = "add?title={title}",
            arguments = listOf(navArgument("title") { type = NavType.StringType; defaultValue = "" })
        ) { entry ->
            val viewModel: TasksViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "add")
            }

            AddTaskRoute(
                viewModel = viewModel,
                initialTitle = entry.arguments?.getString("title").orEmpty(),
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

private fun logScreenView(
    analytics: FirebaseAnalytics,
    screenName: String
) {
    val params = Bundle().apply {
        putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName)
    }

    analytics.logEvent(
        FirebaseAnalytics.Event.SCREEN_VIEW,
        params
    )
}
```

### app/src/main/java/com/example/deadliner/ui/screens/HomeScreen.kt

```kotlin
package com.example.deadliner.ui.screens

import androidx.compose.ui.unit.dp
import android.Manifest
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.example.deadliner.R

import android.content.pm.PackageManager
import android.content.res.Configuration
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.material3.AlertDialog
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.deadliner.data.repository.sampleSubjects
import com.example.deadliner.data.repository.sampleTasks
import com.example.deadliner.ui.TasksUiState
import com.example.deadliner.ui.TasksViewModel
import com.example.deadliner.ui.components.SectionHeader
import com.example.deadliner.ui.components.SubjectChip
import com.example.deadliner.ui.components.TaskCard
import com.example.deadliner.ui.theme.DeadlinerTheme
import com.example.deadliner.ui.theme.Spacing

@Composable
fun HomeRoute(
    viewModel: TasksViewModel,
    onTaskClick: (String) -> Unit,
    onAddClick: () -> Unit,
    onSeeAllClick: () -> Unit,
    onSignOut: () -> Unit,
    onIdeas: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.startStudyTimer()
        } else {
            viewModel.onTimerPermissionDenied()
        }
    }

    val onStartTimer = {
        val permissionGranted =
            Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                    ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED

        if (permissionGranted) {
            viewModel.startStudyTimer()
        } else {
            permissionLauncher.launch(
                Manifest.permission.POST_NOTIFICATIONS
            )
        }
    }

    HomeScreen(
        uiState = uiState,
        onSearchChange = viewModel::onSearchChange,
        onSubjectSelected = viewModel::onSubjectSelected,
        onFavouriteClick = viewModel::onFavouriteClick,
        onRetry = viewModel::loadTasks,
        onTaskClick = onTaskClick,
        onAddClick = onAddClick,
        onSeeAllClick = onSeeAllClick,
        onSignOut = onSignOut,
        onIdeas = onIdeas,
        onSort = viewModel::toggleSort,
        onTimerMinutesChange = viewModel::onTimerMinutesChange,
        onStartTimer = onStartTimer,
        onStopTimer = viewModel::stopStudyTimer
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    uiState: TasksUiState,
    onSearchChange: (String) -> Unit,
    onSubjectSelected: (String) -> Unit,
    onFavouriteClick: (String) -> Unit,
    onRetry: () -> Unit,
    onTaskClick: (String) -> Unit,
    onAddClick: () -> Unit,
    onSeeAllClick: () -> Unit,
    onSignOut: () -> Unit,
    onTimerMinutesChange: (String) -> Unit,
    onStartTimer: () -> Unit,
    onStopTimer: () -> Unit,
    modifier: Modifier = Modifier,
    onIdeas: () -> Unit = {},
    onSort: () -> Unit = {}
) {
    var confirmSignOut by rememberSaveable { mutableStateOf(false) }
    if (confirmSignOut) {
        AlertDialog(
            onDismissRequest = { confirmSignOut = false },
            title = { Text("Sign out?") },
            text = { Text("Are you sure you want to sign out?") },
            confirmButton = {
                TextButton(onClick = { confirmSignOut = false; onSignOut() }) { Text("Sign out") }
            },
            dismissButton = {
                TextButton(onClick = { confirmSignOut = false }) { Text("Cancel") }
            }
        )
    }
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Deadliner") },
                actions = {
                    TextButton(
                        onClick = onSeeAllClick,
                        modifier = Modifier.heightIn(
                            min = Spacing.touchTarget
                        )
                    ) {
                        Text("All")
                    }

                    TextButton(
                        onClick = { confirmSignOut = true },
                        modifier = Modifier.heightIn(
                            min = Spacing.touchTarget
                        )
                    ) {
                        Text("Sign out")
                    }
                }
            )
        },
        floatingActionButton = {
            val addLabel = stringResource(R.string.action_add_task)
            FloatingActionButton(
                onClick = onAddClick,
                modifier = Modifier.semantics { contentDescription = addLabel }
            ) {
                Text(
                    "+",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            item {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchChange,
                    label = { Text("Search tasks") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = Spacing.md)
                )
            }
            item {
                androidx.compose.foundation.layout.Row {
                    TextButton(onClick = onIdeas) { Text("Task ideas") }
                    TextButton(onClick = onSort) {
                        Text(if (uiState.sortAlphabetically) "Sort: default" else "Sort: A–Z")
                    }
                }
            }
            item {
                StudyTimerCard(
                    minutes = uiState.timerMinutes,
                    secondsLeft = uiState.timerRemainingSeconds,
                    isRunning = uiState.isTimerRunning,
                    error = uiState.timerError,
                    onMinutesChange = onTimerMinutesChange,
                    onStart = onStartTimer,
                    onStop = onStopTimer
                )
            }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = Spacing.md),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    items(uiState.subjects, key = { it }) { subject ->
                        SubjectChip(
                            label = subject,
                            selected = subject == uiState.selectedSubject,
                            onClick = { onSubjectSelected(subject) }
                        )
                    }
                }
            }
            item { SectionHeader("Upcoming deadlines") }
            when {
                uiState.isLoading -> item { CircularProgressIndicator(Modifier.padding(Spacing.md)) }
                uiState.error != null -> item {
                    Column(Modifier.padding(Spacing.md)) {
                        Text(uiState.error, color = MaterialTheme.colorScheme.error)
                        Button(onClick = onRetry) { Text("Retry") }
                    }
                }
                uiState.visibleTasks.isEmpty() -> item {
                    Text("No tasks found", Modifier.padding(Spacing.md))
                }
                else -> items(uiState.visibleTasks, key = { it.id }) { task ->
                    androidx.compose.foundation.layout.Box(Modifier.padding(horizontal = Spacing.md)) {
                        TaskCard(
                            task = task,
                            onClick = { onTaskClick(task.id) },
                            onFavouriteClick = { onFavouriteClick(task.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CenteredBox(
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

private val contentState = TasksUiState(
    isLoading = false,
    allTasks = sampleTasks,
    visibleTasks = sampleTasks,
    subjects = sampleSubjects
)

@Composable
private fun PreviewHome(state: TasksUiState) {
    DeadlinerTheme {
        HomeScreen(
            uiState = state,
            onSearchChange = {},
            onSubjectSelected = {},
            onFavouriteClick = {},
            onRetry = {},
            onTaskClick = {},
            onAddClick = {},
            onSeeAllClick = {},
            onSignOut = {},
            onTimerMinutesChange = {},
            onStartTimer = {},
            onStopTimer = {}
        )
    }
}

@Preview(showBackground = true, name = "Loading")
@Composable
private fun HomeLoadingPreview() {
    PreviewHome(
        TasksUiState(
            isLoading = true,
            subjects = sampleSubjects
        )
    )
}

@Preview(showBackground = true, name = "Content")
@Composable
private fun HomeContentPreview() {
    PreviewHome(contentState)
}

@Preview(
    showBackground = true,
    name = "Content dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun HomeContentDarkPreview() {
    PreviewHome(contentState)
}

@Preview(showBackground = true, name = "Empty")
@Composable
private fun HomeEmptyPreview() {
    PreviewHome(
        contentState.copy(
            visibleTasks = emptyList(),
            searchQuery = "zzz"
        )
    )
}

@Preview(showBackground = true, name = "Error")
@Composable
private fun HomeErrorPreview() {
    PreviewHome(
        TasksUiState(
            isLoading = false,
            error = "Could not load tasks. Check your connection.",
            subjects = sampleSubjects
        )
    )
}
```

### app/src/main/java/com/example/deadliner/ui/screens/AddTaskScreen.kt

```kotlin
package com.example.deadliner.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import android.content.res.Configuration
import com.example.deadliner.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.deadliner.data.repository.sampleSubjects
import com.example.deadliner.ui.TaskDraft
import com.example.deadliner.ui.TasksViewModel
import com.example.deadliner.ui.components.SubjectChip
import com.example.deadliner.ui.theme.DeadlinerTheme
import com.example.deadliner.ui.theme.Spacing

@Composable
fun AddTaskRoute(
    viewModel: TasksViewModel,
    onBack: () -> Unit,
    taskId: String? = null,
    initialTitle: String = ""
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var prepared by rememberSaveable(taskId) { mutableStateOf(false) }

    LaunchedEffect(taskId, uiState.allTasks) {
        if (!prepared && (taskId == null || uiState.allTasks.any { it.id == taskId })) {
            viewModel.prepareDraft(taskId, initialTitle)
            prepared = true
        }
    }
    LaunchedEffect(viewModel) {
        viewModel.saved.collect { onBack() }
    }
    if (!prepared && taskId != null) {
        Scaffold { padding ->
            Column(Modifier.padding(padding).padding(Spacing.md)) {
                Text(if (uiState.isLoading) "Loading..." else uiState.error ?: "Task unavailable")
                TextButton(onClick = onBack) { Text("Back") }
            }
        }
        return
    }
    AddTaskScreen(
        subjects = uiState.subjects,
        draft = uiState.draft,
        onTitleChange = viewModel::onDraftTitleChange,
        onDeadlineChange = viewModel::onDraftDeadlineChange,
        onSubjectSelected = viewModel::onDraftSubjectSelected,
        onSave = viewModel::onSaveTask,
        onBack = onBack,
        isEditing = taskId != null,
        isSaving = uiState.isSaving,
        error = uiState.saveError,
        initialDraft = if (taskId == null) TaskDraft(title = initialTitle) else
            uiState.allTasks.firstOrNull { it.id == taskId }?.let { TaskDraft(it.title, it.deadline, it.subject) } ?: TaskDraft()
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(
    subjects: List<String>,
    draft: TaskDraft,
    onTitleChange: (String) -> Unit,
    onDeadlineChange: (String) -> Unit,
    onSubjectSelected: (String) -> Unit,
    onSave: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    isEditing: Boolean = false,
    isSaving: Boolean = false,
    error: String? = null,
    initialDraft: TaskDraft = TaskDraft()
) {
    var titleEdited by rememberSaveable { mutableStateOf(false) }
    var deadlineEdited by rememberSaveable { mutableStateOf(false) }
    var confirmExit by rememberSaveable { mutableStateOf(false) }
    val requestBack = {
        if (!isSaving) {
            if (draft != initialDraft) confirmExit = true
            else onBack()
        }
    }
    BackHandler(onBack = requestBack)
    if (confirmExit) {
        AlertDialog(
            onDismissRequest = { confirmExit = false },
            title = { Text("Discard changes?") },
            text = { Text("Your unsaved changes will be lost.") },
            confirmButton = { TextButton(onClick = { confirmExit = false; onBack() }) { Text("Discard") } },
            dismissButton = { TextButton(onClick = { confirmExit = false }) { Text("Keep editing") } }
        )
    }
    val backLabel = stringResource(R.string.action_back)
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Edit task" else "Add task") },
                navigationIcon = { IconButton(onClick = requestBack, modifier = Modifier.semantics { contentDescription = backLabel }) { Text("←") } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            OutlinedTextField(
                value = draft.title,
                onValueChange = { titleEdited = true; onTitleChange(it) },
                label = { Text("Task") },
                isError = titleEdited && draft.title.isBlank(),
                supportingText = {
                    if (titleEdited && draft.title.isBlank()) Text(stringResource(R.string.title_required))
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = draft.deadline,
                onValueChange = { deadlineEdited = true; onDeadlineChange(it) },
                label = { Text("Deadline (e.g. 10 Oct)") },
                isError = deadlineEdited && draft.deadline.isBlank(),
                supportingText = {
                    if (deadlineEdited && draft.deadline.isBlank()) Text(stringResource(R.string.deadline_required))
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Text("Subject", style = MaterialTheme.typography.titleMedium)
            if (draft.subject == null) {
                Text(stringResource(R.string.subject_required), style = MaterialTheme.typography.bodySmall)
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                items(subjects) { s ->
                    SubjectChip(
                        label = s,
                        selected = s == draft.subject,
                        onClick = { onSubjectSelected(s) }
                    )
                }
            }
            if (error != null) Text(error, color = MaterialTheme.colorScheme.error)
            Button(
                onClick = onSave,
                enabled = draft.canSave && !isSaving,
                modifier = Modifier.fillMaxWidth().heightIn(min = Spacing.touchTarget)
            ) {
                Text(if (isSaving) "Saving..." else "Save")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddTaskScreenPreview() {
    DeadlinerTheme {
        AddTaskScreen(sampleSubjects, TaskDraft(), {}, {}, {}, {}, {})
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AddTaskScreenDarkPreview() {
    DeadlinerTheme {
        AddTaskScreen(sampleSubjects, TaskDraft("Essay", "10 Oct", "Math"), {}, {}, {}, {}, {})
    }
}
```

### app/src/main/java/com/example/deadliner/ui/screens/TaskDetailScreen.kt

```kotlin
package com.example.deadliner.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.deadliner.R
import com.example.deadliner.data.repository.sampleTasks
import com.example.deadliner.domain.model.Task
import com.example.deadliner.ui.TasksViewModel
import com.example.deadliner.ui.theme.DeadlinerTheme
import com.example.deadliner.ui.theme.Spacing

@Composable
fun TaskDetailRoute(
    taskId: String?,
    viewModel: TasksViewModel,
    onBack: () -> Unit,
    onEdit: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val task = uiState.allTasks.firstOrNull { it.id == taskId }

    LaunchedEffect(viewModel) {
        viewModel.deleted.collect { onBack() }
    }
    if (task != null) {
        TaskDetailScreen(
            task = task,
            onToggleCompleted = {
                viewModel.onToggleCompleted(task.id)
            },
            onDelete = {
                viewModel.onDeleteTask(task.id)
            },
            onBack = onBack,
            onEdit = { onEdit(task.id) },
            error = uiState.error
        )
    } else {
        Column(Modifier.padding(Spacing.md)) {
            Text(if (uiState.isLoading) "Loading..." else uiState.error ?: "Task unavailable")
            TextButton(onClick = onBack) { Text("Back") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    task: Task,
    onToggleCompleted: () -> Unit,
    onDelete: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    onEdit: () -> Unit = {},
    error: String? = null
) {
    var showDeleteDialog by remember(task.id) {
        mutableStateOf(false)
    }

    val backLabel = stringResource(R.string.action_back)
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Task details") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.semantics { contentDescription = backLabel }) {
                        Text("←")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            Image(
                painter = painterResource(R.drawable.deadliner_banner),
                contentDescription = "Illustration for ${task.title}",
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f),
                contentScale = ContentScale.Crop
            )

            Text(
                text = task.title,
                style = MaterialTheme.typography.headlineSmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                Text(
                    task.subject,
                    style = MaterialTheme.typography.labelLarge
                )
                Text("·")
                Text(
                    "Deadline: ${task.deadline}",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Text(
                text = task.description,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 6,
                overflow = TextOverflow.Ellipsis
            )

            Button(
                onClick = onToggleCompleted,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = Spacing.touchTarget)
            ) {
                Text(
                    if (task.isCompleted) {
                        "Completed ✓ (tap to undo)"
                    } else {
                        "Mark as completed"
                    }
                )
            }

            if (error != null) Text(error, color = MaterialTheme.colorScheme.error)
            TextButton(onClick = onEdit) { Text("Edit task") }
            TextButton(
                onClick = { showDeleteDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = Spacing.touchTarget)
            ) {
                Text(
                    text = "Delete task",
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },
            title = {
                Text("Delete task?")
            },
            text = {
                Text("This task will be permanently deleted.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        onDelete()
                    }
                ) {
                    Text(
                        text = "Delete",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskDetailScreenPreview() {
    DeadlinerTheme {
        TaskDetailScreen(
            task = sampleTasks[0],
            onToggleCompleted = {},
            onDelete = {},
            onBack = {}
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun TaskDetailScreenDarkPreview() {
    DeadlinerTheme {
        TaskDetailScreen(
            task = sampleTasks[0].copy(isCompleted = true),
            onToggleCompleted = {},
            onDelete = {},
            onBack = {}
        )
    }
}
```

### app/src/main/java/com/example/deadliner/ui/screens/IdeasScreen.kt

```kotlin
package com.example.deadliner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.deadliner.ui.IdeasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IdeasScreen(viewModel: IdeasViewModel, onBack: () -> Unit, onUse: (String) -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = {
        TopAppBar(title = { Text("Task ideas") }, navigationIcon = {
            TextButton(onClick = onBack) { Text("Back") }
        })
    }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Examples from the public task feed")
            if (state.loading) LinearProgressIndicator(Modifier.fillMaxWidth())
            state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Button(onClick = viewModel::refresh, enabled = !state.loading) { Text("Refresh / Retry") }
            if (!state.loading && state.ideas.isEmpty()) Text("No saved ideas yet.")
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.ideas, key = { it.id }) { idea ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text(idea.title)
                            TextButton(onClick = { onUse(idea.title) }) { Text("Use as task title") }
                        }
                    }
                }
            }
        }
    }
}

```

### app/build.gradle.kts

```kotlin
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.deadliner"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.deadliner"
        minSdk = 25
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation("androidx.room:room-runtime:2.8.5")
    implementation("androidx.room:room-ktx:2.8.5")
    annotationProcessor("androidx.room:room-compiler:2.8.5")
    implementation("androidx.datastore:datastore-preferences:1.1.7")
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation(platform(libs.koin.bom))
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)
    implementation("androidx.navigation:navigation-compose:2.9.0")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation(platform("com.google.firebase:firebase-bom:35.2.0"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-firestore")
    implementation("com.google.firebase:firebase-messaging")
    implementation("com.google.firebase:firebase-analytics")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.11.0")
}
```

### app/src/test/java/com/example/deadliner/domain/usecase/TaskUseCaseTest.kt

```kotlin
package com.example.deadliner.domain.usecase

import com.example.deadliner.domain.model.Task
import com.example.deadliner.domain.repository.TaskRepository
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskUseCaseTest {
    private class FakeRepository : TaskRepository {
        override val subjects = listOf("Math")
        var added: Task? = null
        var updated: Task? = null
        var deleted: String? = null
        override fun observeTasks() = flowOf(emptyList<Task>())
        override suspend fun addTask(title: String, subject: String, deadline: String) {
            added = Task(title = title, subject = subject, deadline = deadline)
        }
        override suspend fun updateTask(id: String, title: String, subject: String, deadline: String) {
            updated = Task(id = id, title = title, subject = subject, deadline = deadline)
        }
        override suspend fun toggleFavourite(id: String) = Unit
        override suspend fun toggleCompleted(id: String) = Unit
        override suspend fun deleteTask(id: String) { deleted = id }
    }

    @Test fun createsTrimmedTask() = runBlocking {
        val repo = FakeRepository()
        SaveTaskUseCase(repo)(null, " Essay ", "Math", " 20 Dec ")
        assertEquals("Essay", repo.added?.title)
        assertEquals("20 Dec", repo.added?.deadline)
    }

    @Test fun updatesExistingTask() = runBlocking {
        val repo = FakeRepository()
        SaveTaskUseCase(repo)("42", "Report", "Math", "21 Dec")
        assertEquals("42", repo.updated?.id)
        assertEquals("Report", repo.updated?.title)
    }

    @Test fun rejectsBlankTitle() = runBlocking {
        val repo = FakeRepository()
        val rejected = runCatching { SaveTaskUseCase(repo)(null, " ", "Math", "20 Dec") }.isFailure
        assertTrue(rejected)
        assertEquals(null, repo.added)
    }

    @Test fun deletesById() = runBlocking {
        val repo = FakeRepository()
        DeleteTaskUseCase(repo)("42")
        assertEquals("42", repo.deleted)
    }
}

```
