package com.example.extech_test.data

import com.example.extech_test.data.remote.dto.products_dto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductApi {

    @GET("products")
    suspend fun getAllProducts(
        @Query("skip") skip: Int,
        @Query("limit") limit: Int
    ): Response<products_dto>


    @GET("products")
    suspend fun getAllProductswithoutPaging(

    ): Response<products_dto>




}





