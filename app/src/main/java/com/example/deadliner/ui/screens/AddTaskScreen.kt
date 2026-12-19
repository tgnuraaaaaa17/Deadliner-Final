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