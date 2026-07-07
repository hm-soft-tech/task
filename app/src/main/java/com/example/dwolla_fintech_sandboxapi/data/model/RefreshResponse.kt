package com.example.dwolla_fintech_sandboxapi.data.model

data class RefreshResponse(
    val success: Boolean? = null,
    val token: String? = null,
    val refresh_token: String? = null,
    val error: String? = null
)
