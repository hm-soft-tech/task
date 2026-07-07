package com.example.extech_test.domain.model

import com.example.extech_test.data.remote.dto.Meta

data class ProductsDetail(
    val availabilityStatus: String,
    val brand: String,
    val category: String,
    val description: String,
    val discountPercentage: Double,
    val id: Int,
    val images: List<String>,
    val meta: Meta,
    val minimumOrderQuantity: Int,
    val price: Double,
    val rating: Double,
)
