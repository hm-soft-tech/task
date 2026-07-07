package com.example.task.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.task.data.dto.Item


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GithubScreen(githubViewModel: GithubViewModel = hiltViewModel()){

     val datalist = githubViewModel._githubflow.collectAsStateWithLifecycle()

    var queryText  by  remember { mutableStateOf("") }

    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Home") },


        )

    } ) {innerpadding->

        Column(modifier = Modifier.padding(innerpadding)) {
            TextField(value =  queryText, onValueChange = {
                queryText = it

            }

            )

           Button(onClick = {
             githubViewModel.getdatafromgithub(queryText)

           }) {

             Text("Serch on github")
           }
        }

        when{
           datalist.value.isloading ->{
               CircularProgressIndicator()
           }
         datalist.value.errormessage?.isNotEmpty() == true ->{

            Text("${datalist.value.errormessage}")

         }
         datalist.value.data.isNotEmpty() ->{

            LazyColumn {

                 items(datalist.value.data){
                       gitgubcard(it)


                 }
             }


         }


        }











        }





}

@Composable
fun gitgubcard(item: Item){

    Column(verticalArrangement = Arrangement.Center) {

     Text("${item.login}")





    }




}



