package com.example.deadliner.presentation

import com.example.deadliner.domain.model.Task

sealed interface TasksUiState {
    data object Loading : TasksUiState
    data class Success(val items: List<Task>) : TasksUiState
    data class Error(val message: String) : TasksUiState
}