package com.example.extech_test.data.remote.dto

data class products_dto(
    val limit: Int,
    val products: List<Product>,
    val skip: Int,
    val total: Int
)