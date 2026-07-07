package com.example.dwolla_fintech_sandboxapi.screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterRequest
import com.example.dwolla_fintech_sandboxapi.presentation.uistate.RegisterUiState
import com.example.dwolla_fintech_sandboxapi.presentation.viewmodel.RegisterViewModel
import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun registerUser(viewModel: RegisterViewModel = hiltViewModel(),movetohomeScreen:()-> Unit){

    val context  = LocalContext.current
    Scaffold(modifier = Modifier.fillMaxSize(), topBar = { TopAppBar(
        title = { Text("Register Screen") }
        , colors = TopAppBarDefaults.topAppBarColors(
          containerColor = Color.Blue,
          titleContentColor = Color.White  
        )
    ) }){innerpadding->

        val state = viewModel.formState.collectAsState().value
         Column(
             verticalArrangement = Arrangement.Top,
             horizontalAlignment = Alignment.CenterHorizontally,

             modifier = Modifier.padding(innerpadding))
         {

              OutlinedTextField(
               modifier = Modifier.fillMaxWidth().padding(8.dp),
                value = state.name?:"",
                onValueChange ={
                 viewModel.onNameChange(it)
                },
                  placeholder = { Text("Enter you name") }
            )
            Spacer(modifier = Modifier.height(20.dp))

             OutlinedTextField(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
             value = state.email?:"",
             onValueChange = {
               viewModel.onEmailChange(it)
             },
                 placeholder = { Text("Enter you email") }
            )
            Spacer(modifier = Modifier.height(20.dp))

             OutlinedTextField(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            value = state.password?:"",
            onValueChange = {
             viewModel.onPasswordChange(it)
            }
               ,     placeholder = { Text("Enter you password") }
            )

            Spacer(modifier = Modifier.height(20.dp))


            Button(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                onClick = {
            val obj =  RegisterRequest(
                  name = state.name!!,
                  email = state.email!!,
                  password = state.password!!
              )
             viewModel.registerUser(obj)
             state.name =null
             state.email =null
             state.password =null


            },
           colors = ButtonDefaults.buttonColors(
            containerColor = Color.Blue
            , contentColor = Color.White
           )

                ) {
              Text("Register")
            }

          Spacer(modifier = Modifier.height(20.dp))
         val state = viewModel.registerFlow.collectAsState().value

          when(state){

              is RegisterUiState.Error ->{

                Text("${state.message}")
               Log.d("masg","error :  ${state.message}")
              }
              RegisterUiState.Idle -> {

              }
              RegisterUiState.Loading -> {
                  CircularProgressIndicator()
              }
              is RegisterUiState.Success ->{
               Log.d("masg","token = ${state.result.token} : ${state.result.refresh_token} ")

                  val secureprefobj = SecurePrefs(context)


                  state.result.token?.let {
                      secureprefobj.saveToken(it)
                  }
                  state.result.refresh_token?.let {
                      secureprefobj.saveRefreshToken(it)

                  }
                  movetohomeScreen.invoke()

              }
          }




            
        } 
        
        
        
        
        
        
    }   
    
    
    
    
}