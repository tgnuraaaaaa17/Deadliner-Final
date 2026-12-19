package com.example.deadliner.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.deadliner.data.remote.RetrofitInstance
import com.example.deadliner.data.remote.TodoDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException


sealed interface TodosUiState {
    object Loading : TodosUiState
    data class Success(val todos: List<TodoDto>) : TodosUiState
    data class Error(val message: String) : TodosUiState
}

class TodosViewModel : ViewModel() {
    private val _state = MutableStateFlow<TodosUiState>(TodosUiState.Loading)
    val state: StateFlow<TodosUiState> = _state

    init { load() }

    fun load() {
        _state.value = TodosUiState.Loading
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getTodos()
                _state.value = TodosUiState.Success(response.todos)
            } catch (e: IOException) {
                _state.value = TodosUiState.Error("No internet connection")
            } catch (e: HttpException) {
                _state.value = TodosUiState.Error("Server error: ${e.code()}")
            }
        }
    }
}