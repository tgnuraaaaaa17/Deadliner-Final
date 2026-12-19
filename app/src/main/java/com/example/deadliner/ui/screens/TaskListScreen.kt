package com.example.deadliner.ui.screens

import android.content.res.Configuration
import com.example.deadliner.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.deadliner.data.repository.sampleTasks
import com.example.deadliner.domain.model.Task
import com.example.deadliner.ui.TasksViewModel
import com.example.deadliner.ui.components.SectionHeader
import com.example.deadliner.ui.components.TaskCard
import com.example.deadliner.ui.theme.DeadlinerTheme
import com.example.deadliner.ui.theme.Spacing

@Composable
fun TaskListRoute(
    viewModel: TasksViewModel,
    onTaskClick: (String) -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    TaskListScreen(
        tasks = state.allTasks,
        isLoading = state.isLoading,
        errorMessage = state.error,
        onRetry = viewModel::loadTasks,
        onTaskClick = onTaskClick,
        onFavouriteClick = viewModel::onFavouriteClick,
        onBack = onBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(
    tasks: List<Task>,
    onTaskClick: (String) -> Unit,
    onFavouriteClick: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    onRetry: () -> Unit = {}
) {
    val backLabel = stringResource(R.string.action_back)
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("All tasks") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.semantics { contentDescription = backLabel }) {
                        Text("←")
                    }
                }
            )
        }
    ) { padding ->
        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            errorMessage != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement =
                            Arrangement.spacedBy(Spacing.md)
                    ) {
                        Text(
                            text = errorMessage,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.error
                        )

                        Button(onClick = onRetry) {
                            Text("Retry")
                        }
                    }
                }
            }

            tasks.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No tasks yet",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                ) {
                    SectionHeader("${tasks.size} tasks")

                    LazyColumn(
                        contentPadding = PaddingValues(Spacing.md),
                        verticalArrangement =
                            Arrangement.spacedBy(Spacing.sm)
                    ) {
                        items(
                            items = tasks,
                            key = { task -> task.id }
                        ) { task ->
                            TaskCard(
                                task = task,
                                onClick = {
                                    onTaskClick(task.id)
                                },
                                onFavouriteClick = {
                                    onFavouriteClick(task.id)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskListScreenPreview() {
    DeadlinerTheme {
        TaskListScreen(
            tasks = sampleTasks,
            onTaskClick = {},
            onFavouriteClick = {},
            onBack = {}
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun TaskListScreenDarkPreview() {
    DeadlinerTheme {
        TaskListScreen(
            tasks = sampleTasks,
            onTaskClick = {},
            onFavouriteClick = {},
            onBack = {}
        )
    }
}