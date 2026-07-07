package com.example.dwolla_fintech_sandboxapi.data.model

data class Transaction(
    val name: String,
    val amount: Double,
    val type: String, // "credit" or "debit"
    val date: String
)
