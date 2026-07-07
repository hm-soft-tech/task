package com.example.extech_test.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.dwolla_fintech_sandboxapi.presentation.viewmodel.GetUserViewModel
import com.example.extech_test.domain.model.ProductsDetail
import com.example.extech_test.presentation.viewmodel.GetAllProductViewmodl
import com.example.extech_test.presentation.viewmodel.ProductUIState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EtchHomeScreen(
  viewModel: GetAllProductViewmodl = hiltViewModel()
 ){

   val data =  viewModel.pagingdata.collectAsLazyPagingItems()
    val getproduct by viewModel.product_flow.collectAsStateWithLifecycle()

    Scaffold(
    topBar = {
        TopAppBar(title = { Text("Home Screen") },
        colors = TopAppBarDefaults.topAppBarColors(
         containerColor = Color.Black,
         titleContentColor = Color.White
        )
      )
    }
    ){innerpaggind ->
        when
        { getproduct.isLoading ->{

        }
         getproduct.errormessage != null ->{

         }
         getproduct.date.isNotEmpty() ->{


        }
        }


        LazyColumn(modifier = Modifier.padding(innerpaggind),
              ) {


            items(data.itemCount){index->
              val productdetail = data.get(index)
               productdetail?.let {
                 productCard(
                 productsDetail = it
                 )
               }
            }


        }



    }





}

@Composable
fun productCard(modifier: Modifier = Modifier, productsDetail: ProductsDetail){
    Card(
     modifier =    modifier.fillMaxWidth()
         .clip(RoundedCornerShape(10.dp))
         , elevation = CardDefaults.cardElevation(
           defaultElevation = 10.dp
           )
        , colors = CardDefaults.cardColors(
            containerColor = Color.Gray
        )
    ){
        Row(horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
            ) {
            Column(verticalArrangement = Arrangement.Center) {
              Text(productsDetail.category)
              Text(productsDetail.brand)

            }

            Column(verticalArrangement = Arrangement.Center) {
                Text(productsDetail.rating.toString())
                Text(productsDetail.price.toString())

            }


        }



    }




}



