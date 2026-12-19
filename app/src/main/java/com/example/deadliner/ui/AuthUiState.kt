package com.example.deadliner.ui

data class AuthUiState(
    val isRegistering: Boolean = true,
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val errorMessage: String? = null
)