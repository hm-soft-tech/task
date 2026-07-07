package com.example.extech_test.domain.usecase

import com.example.extech_test.domain.repository.ProductRepository
import javax.inject.Inject

class GetAllProductUsecase @Inject constructor( private val repository: ProductRepository)   {

    operator  fun invoke()  = repository.getAllproducts()


}