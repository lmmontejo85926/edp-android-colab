package com.example.myapplication.account.ui

sealed interface AuthUiState {
    data object Idle : AuthUiState
    data object Loading : AuthUiState
    data class Error(val message: String) : AuthUiState
    data class AccountCreated(val name: String) : AuthUiState
    data class LoggedIn(val user: com.example.myapplication.account.domain.model.User) : AuthUiState
}