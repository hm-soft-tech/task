package com.example.extech_test.domain

import com.example.extech_test.data.remote.dto.Product
import com.example.extech_test.domain.model.ProductsDetail


fun Product.todomainProductDetail() = ProductsDetail(
    availabilityStatus = availabilityStatus,
    brand = brand,
    category = category,
    description = description,
    discountPercentage = discountPercentage,
    id = id,
    images = images,
    meta = meta,
    minimumOrderQuantity = minimumOrderQuantity,
    price = price,
    rating = rating
)  
