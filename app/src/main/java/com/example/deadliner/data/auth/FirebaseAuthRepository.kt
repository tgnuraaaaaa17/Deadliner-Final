package com.example.deadliner.data.auth

import com.example.deadliner.domain.auth.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await

class FirebaseAuthRepository(
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {

    override val currentUserId: String?
        get() = firebaseAuth.currentUser?.uid

    override suspend fun signIn(email: String, password: String) {
        firebaseAuth
            .signInWithEmailAndPassword(email.trim(), password)
            .await()

        saveFcmToken()
    }

    override suspend fun register(email: String, password: String) {
        firebaseAuth
            .createUserWithEmailAndPassword(email.trim(), password)
            .await()

        saveFcmToken()
    }

    private suspend fun saveFcmToken() {
        val uid = firebaseAuth.currentUser?.uid ?: return
        val token = FirebaseMessaging.getInstance().token.await()

        firestore.collection("users")
            .document(uid)
            .set(
                mapOf("fcmToken" to token),
                SetOptions.merge()
            )
            .await()
    }

    override fun signOut() {
        firebaseAuth.signOut()
    }
}