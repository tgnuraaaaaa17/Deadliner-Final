package com.example.deadliner.domain.usecase

import com.example.deadliner.domain.repository.TaskRepository

class DeleteTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(id: String) = repository.deleteTask(id)
}
