package com.example.deadliner.domain.usecase

import com.example.deadliner.domain.repository.TaskRepository

class SaveTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(id: String?, title: String, subject: String, deadline: String) {
        require(title.isNotBlank() && subject.isNotBlank() && deadline.isNotBlank())
        if (id == null) repository.addTask(title.trim(), subject, deadline.trim())
        else repository.updateTask(id, title.trim(), subject, deadline.trim())
    }
}
