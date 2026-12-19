package com.example.deadliner.data.repository

import com.example.deadliner.domain.model.Task
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import com.google.firebase.firestore.PropertyName

data class TaskDocument(
    @get:DocumentId val id: String = "",
    val title: String = "",
    val subject: String = "",
    val deadline: String = "",
    val description: String = "",
    @get:PropertyName("isCompleted") @set:PropertyName("isCompleted")
    var isCompleted: Boolean? = null,
    @get:PropertyName("isFavourite") @set:PropertyName("isFavourite")
    var isFavourite: Boolean? = null,
    val completed: Boolean? = null,
    val favourite: Boolean? = null,
    @get:ServerTimestamp val createdAt: Timestamp? = null
)

fun TaskDocument.toDomain() = Task(
    id, title, subject, deadline, description, isCompleted ?: completed ?: false, isFavourite ?: favourite ?: false,
    createdAt?.toDate()?.time
)
