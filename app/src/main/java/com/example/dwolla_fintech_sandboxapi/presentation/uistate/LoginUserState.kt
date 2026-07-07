package com.example.dwolla_fintech_sandboxapi.presentation.uistate

import com.example.dwolla_fintech_sandboxapi.data.model.LoginReponse

sealed class LoginUserState {

    object Idle : LoginUserState()

    object Loading : LoginUserState()

    data class Success(
        val result: LoginReponse
    ) : LoginUserState()

    data class Error(
        var message: String
    ) : LoginUserState()





}