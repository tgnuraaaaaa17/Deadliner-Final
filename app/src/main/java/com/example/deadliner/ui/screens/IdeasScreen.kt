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
