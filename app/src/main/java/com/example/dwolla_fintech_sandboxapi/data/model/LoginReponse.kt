package com.example.dwolla_fintech_sandboxapi.data.model

data class LoginReponse(
    val success: Boolean? = null,
    val message: String? = null,
    val user_id: Int? = null,
    val token: String? = null,
    val refresh_token: String? = null,
    val error: String? = null
)
