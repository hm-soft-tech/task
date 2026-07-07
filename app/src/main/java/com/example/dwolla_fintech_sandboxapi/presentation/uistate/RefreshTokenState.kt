package com.example.dwolla_fintech_sandboxapi.presentation.uistate

import com.example.dwolla_fintech_sandboxapi.data.model.RefreshResponse

sealed class RefreshTokenState {

    object Idle : RefreshTokenState()

    object Loading : RefreshTokenState()

    data class Success(
        val result: RefreshResponse
       ) : RefreshTokenState()

    data class Error(
        var message: String
    ): RefreshTokenState()


}