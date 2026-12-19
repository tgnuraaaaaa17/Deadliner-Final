package com.example.deadliner.domain.auth

interface AuthRepository {
    val currentUserId: String?

    suspend fun signIn(email: String, password: String)

    suspend fun register(email: String, password: String)

    fun signOut()
}