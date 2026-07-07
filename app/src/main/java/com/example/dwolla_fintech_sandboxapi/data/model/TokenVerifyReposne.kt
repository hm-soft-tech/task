package com.example.dwolla_fintech_sandboxapi.data.model

data class TokenVerifyReposne(
    val valid: Boolean,
    val user_id: Int? = null,
    val error: String? = null
)
