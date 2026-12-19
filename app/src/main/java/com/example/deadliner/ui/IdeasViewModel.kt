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
