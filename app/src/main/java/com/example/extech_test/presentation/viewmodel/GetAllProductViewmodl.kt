package com.example.extech_test.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.extech_test.domain.model.ProductsDetail
import com.example.extech_test.domain.usecase.GetAllProductUsecase
import com.example.extech_test.domain.usecase.GetAllproductusecasewithoutPagination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class GetAllProductViewmodl @Inject constructor(
    private val getAllProductUsecase: GetAllProductUsecase,
    private val getAllproductusecasewithoutPagination: GetAllproductusecasewithoutPagination
    )   : ViewModel() {

    val pagingdata = getAllProductUsecase().cachedIn(viewModelScope)

    private val _product_flow = MutableStateFlow(ProductUIState())
    val product_flow : StateFlow<ProductUIState> =_product_flow

    init {
        getallproductwithoutPagination()
    }

    fun getallproductwithoutPagination(){
        try {

            _product_flow.update {
                it.copy(
                    isLoading = true,
                    errormessage = null
                )
            }


            viewModelScope.launch {
                val reponse = getAllproductusecasewithoutPagination()
                _product_flow.update {
                    it.copy(
                        isLoading = false,
                        errormessage = null,
                        date = reponse
                    )
                }
            }
        }
        catch (e: Exception)
        {
            _product_flow.update {
                it.copy(errormessage = e.message?:"unknown error occour")
            }
        }



    }





}

data class ProductUIState(
    var isLoading : Boolean  =false,
    var errormessage : String? =null,
    var date: List<ProductsDetail> = emptyList()
)





