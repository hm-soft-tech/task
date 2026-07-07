package com.example.extech_test.domain.usecase

import com.example.extech_test.domain.repository.ProductRepository
import javax.inject.Inject

class GetAllproductusecasewithoutPagination @Inject constructor(private val repository: ProductRepository)  {


    operator suspend fun invoke() = repository.getAllproductswithoutpagination()


}