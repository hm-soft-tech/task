package com.example.extech_test.data

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.extech_test.domain.model.ProductsDetail
import com.example.extech_test.domain.todomainProductDetail
import javax.inject.Inject

class ProductPagingSource @Inject constructor(
    private val api: ProductApi,
)   : PagingSource<Int, ProductsDetail>() {

    override fun getRefreshKey(state: PagingState<Int, ProductsDetail>): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.prevKey?.plus(1)
             ?: state.closestPageToPosition(position)?.nextKey?.minus(1)
        }



    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ProductsDetail> {
       val skip  = params.key?: 0
       return  try {

            val response = api.getAllProducts(skip, limit = params.loadSize)

            if (!response.isSuccessful) {
                return LoadResult.Error(Exception(""))
            }

            val body = response.body()
                ?: return LoadResult.Error(Exception("Response body is null"))

            LoadResult.Page(
                data = body.products.map { it.todomainProductDetail() },
                prevKey = if (skip == 0) null else maxOf(skip - params.loadSize, 0) ,
                nextKey = if (skip + body.products.size >= body.total) null else skip + body.products.size
            )
        }
       catch (e: Exception)
       {

           LoadResult.Error(Exception(e))
       }





    }





}