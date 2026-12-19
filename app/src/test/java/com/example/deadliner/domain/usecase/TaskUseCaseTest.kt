package com.example.deadliner.domain.usecase

import com.example.deadliner.domain.model.Task
import com.example.deadliner.domain.repository.TaskRepository
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskUseCaseTest {
    private class FakeRepository : TaskRepository {
        override val subjects = listOf("Math")
        var added: Task? = null
        var updated: Task? = null
        var deleted: String? = null
        override fun observeTasks() = flowOf(emptyList<Task>())
        override suspend fun addTask(title: String, subject: String, deadline: String) {
            added = Task(title = title, subject = subject, deadline = deadline)
        }
        override suspend fun updateTask(id: String, title: String, subject: String, deadline: String) {
            updated = Task(id = id, title = title, subject = subject, deadline = deadline)
        }
        override suspend fun toggleFavourite(id: String) = Unit
        override suspend fun toggleCompleted(id: String) = Unit
        override suspend fun deleteTask(id: String) { deleted = id }
    }

    @Test fun createsTrimmedTask() = runBlocking {
        val repo = FakeRepository()
        SaveTaskUseCase(repo)(null, " Essay ", "Math", " 20 Dec ")
        assertEquals("Essay", repo.added?.title)
        assertEquals("20 Dec", repo.added?.deadline)
    }

    @Test fun updatesExistingTask() = runBlocking {
        val repo = FakeRepository()
        SaveTaskUseCase(repo)("42", "Report", "Math", "21 Dec")
        assertEquals("42", repo.updated?.id)
        assertEquals("Report", repo.updated?.title)
    }

    @Test fun rejectsBlankTitle() = runBlocking {
        val repo = FakeRepository()
        val rejected = runCatching { SaveTaskUseCase(repo)(null, " ", "Math", "20 Dec") }.isFailure
        assertTrue(rejected)
        assertEquals(null, repo.added)
    }

    @Test fun deletesById() = runBlocking {
        val repo = FakeRepository()
        DeleteTaskUseCase(repo)("42")
        assertEquals("42", repo.deleted)
    }
}
