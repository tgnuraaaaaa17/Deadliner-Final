package com.example.deadliner.data.remote

data class TodoDto(
    val id: Int,
    val todo: String,
    val completed: Boolean,
    val userId: Int
)

data class TodosResponse(
    val todos: List<TodoDto>
)