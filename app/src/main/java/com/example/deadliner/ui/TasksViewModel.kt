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