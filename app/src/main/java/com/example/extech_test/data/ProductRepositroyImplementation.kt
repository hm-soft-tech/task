package com.example.extech_test.data

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSourceFactory
import com.example.extech_test.domain.model.ProductsDetail
import com.example.extech_test.domain.repository.ProductRepository
import com.example.extech_test.domain.todomainProductDetail
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepositroyImplementation @Inject constructor(private val api: ProductApi) : ProductRepository {


    override  fun getAllproducts(): Flow<PagingData<ProductsDetail>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 5
            ),
            pagingSourceFactory = {
                ProductPagingSource(api)
            }
        ).flow
    }
    override suspend  fun getAllproductswithoutpagination(): List<ProductsDetail> {
       val  reponse  = api.getAllProductswithoutPaging()
       return try {
            if (reponse.isSuccessful)
            {
              val body = reponse.body()?: throw IllegalStateException("body is null")

               body.products.map {it.todomainProductDetail()  }
            }
          else{
                throw Exception(
                    reponse.errorBody()?.string() ?: reponse.message()
                )
          }
       }
       catch (e: Exception){
         throw e
       }

    }





}