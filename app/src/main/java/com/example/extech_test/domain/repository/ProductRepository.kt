package com.example.extech_test.domain.repository

import androidx.paging.PagingData
import com.example.extech_test.domain.model.ProductsDetail
import kotlinx.coroutines.flow.Flow

interface ProductRepository {




     fun getAllproducts(): Flow<PagingData<ProductsDetail>>


    suspend fun getAllproductswithoutpagination(): List<ProductsDetail>










}