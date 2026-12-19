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