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