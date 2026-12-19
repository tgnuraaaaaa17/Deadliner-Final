package com.example.deadliner.data.repository

import com.example.deadliner.domain.model.Task
import com.example.deadliner.domain.repository.TaskRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class TaskRepositoryImpl(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth
) : TaskRepository {

    override val subjects = sampleSubjects

    private fun tasksCollection() =
        db.collection("users")
            .document(checkNotNull(auth.currentUser?.uid) {
                "User must be signed in before loading tasks."
            })
            .collection("tasks")

    override fun observeTasks(): Flow<List<Task>> = callbackFlow {
        var registration: ListenerRegistration? = null

        try {
            registration = tasksCollection()
                .orderBy("createdAt")
                .addSnapshotListener { snapshot, error ->
                    if (error != null) {
                        close(error)
                        return@addSnapshotListener
                    }

                    if (snapshot != null) {
                        trySend(snapshot.toObjects(TaskDocument::class.java).map { it.toDomain() })
                    }
                }
        } catch (error: Exception) {
            close(error)
        }

        awaitClose { registration?.remove() }
    }

    override suspend fun addTask(
        title: String,
        subject: String,
        deadline: String
    ) {
        tasksCollection().add(
            TaskDocument(
                title = title,
                subject = subject,
                deadline = deadline,
                description = "No description yet."
            )
        ).await()
    }

    override suspend fun toggleFavourite(id: String) {
        val task = tasksCollection().document(id).get().await()
            .toObject(TaskDocument::class.java) ?: return

        tasksCollection().document(id)
            .update("isFavourite", !(task.isFavourite ?: task.favourite ?: false))
            .await()
    }

    override suspend fun toggleCompleted(id: String) {
        val task = tasksCollection().document(id).get().await()
            .toObject(TaskDocument::class.java) ?: return

        tasksCollection().document(id)
            .update("isCompleted", !(task.isCompleted ?: task.completed ?: false))
            .await()
    }

    override suspend fun updateTask(id: String, title: String, subject: String, deadline: String) {
        tasksCollection().document(id).update(
            mapOf("title" to title, "subject" to subject, "deadline" to deadline)
        ).await()
    }

    override suspend fun deleteTask(id: String) {
        tasksCollection().document(id).delete().await()
    }
}