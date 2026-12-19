package com.example.deadliner.domain.repository

import com.example.deadliner.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    val subjects: List<String>

    fun observeTasks(): Flow<List<Task>>
    suspend fun addTask(title: String, subject: String, deadline: String)
    suspend fun toggleFavourite(id: String)
    suspend fun toggleCompleted(id: String)
    suspend fun updateTask(id: String, title: String, subject: String, deadline: String)
    suspend fun deleteTask(id: String)
}