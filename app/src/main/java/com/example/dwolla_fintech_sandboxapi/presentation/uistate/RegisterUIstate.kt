package com.example.dwolla_fintech_sandboxapi.presentation.uistate

import com.example.dwolla_fintech_sandboxapi.data.model.RegisterResponse

sealed class RegisterUiState {

    object Idle : RegisterUiState()

    object Loading : RegisterUiState()

    data class Success(
        val result: RegisterResponse
    ) : RegisterUiState()

    data class Error(
        var message: String
    ) : RegisterUiState()
}
