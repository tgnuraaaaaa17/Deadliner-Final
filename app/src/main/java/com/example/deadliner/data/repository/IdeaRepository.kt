package com.example.deadliner.data.repository

import com.example.deadliner.data.local.CachedIdea
import com.example.deadliner.data.local.IdeaDao
import com.example.deadliner.data.remote.ApiService
import com.example.deadliner.domain.model.Idea
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class IdeaRepository(private val api: ApiService, private val dao: IdeaDao) {
    fun observe() = dao.observe().map { rows -> rows.map { Idea(it.id, it.title) } }

    suspend fun refresh() {
        val response = api.getTodos()
        val rows = response.todos.map { dto ->
            CachedIdea().apply {
                id = dto.id
                title = dto.todo
            }
        }
        withContext(Dispatchers.IO) { dao.replaceAll(rows) }
    }
}
