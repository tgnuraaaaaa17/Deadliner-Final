package com.example.deadliner.domain.model

data class Task(
    val id: String = "",
    val title: String = "",
    val subject: String = "",
    val deadline: String = "",
    val description: String = "",
    val isCompleted: Boolean = false,
    val isFavourite: Boolean = false,
    val createdAtMillis: Long? = null
)
