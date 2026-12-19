package com.example.deadliner.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.deadliner.domain.auth.AuthRepository
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    fun toggleMode() {
        _uiState.value = _uiState.value.copy(
            isRegistering = !_uiState.value.isRegistering,
            errorMessage = null
        )
    }

    fun authenticate(
        email: String,
        password: String,
        confirmPassword: String
    ) {
        val cleanEmail = email.trim()
        val registering = _uiState.value.isRegistering

        if (cleanEmail.isBlank() || password.isBlank()) {
            showError("Enter your email and password.")
            return
        }

        if (registering && password.length < 6) {
            showError("Password must be at least 6 characters.")
            return
        }

        if (registering && password != confirmPassword) {
            showError("Passwords do not match.")
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                isAuthenticated = false
            )

            try {
                if (registering) {
                    authRepository.register(cleanEmail, password)
                } else {
                    authRepository.signIn(cleanEmail, password)
                }

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isAuthenticated = true
                )
            } catch (error: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = readableError(error)
                )
            }
        }
    }

    private fun showError(message: String) {
        _uiState.value = _uiState.value.copy(errorMessage = message)
    }

    private fun readableError(error: Exception): String = when (error) {
        is FirebaseAuthWeakPasswordException ->
            "Password must be at least 6 characters."

        is FirebaseAuthUserCollisionException ->
            "An account with this email already exists."

        is FirebaseAuthInvalidCredentialsException ->
            "The email or password is invalid."

        is FirebaseNetworkException ->
            "Check your internet connection and try again."

        else -> "Authentication failed. Please try again."
    }
}