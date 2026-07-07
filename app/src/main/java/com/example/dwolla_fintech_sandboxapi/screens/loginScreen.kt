package com.example.dwolla_fintech_sandboxapi.screens

import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dwolla_fintech_sandboxapi.data.model.LoginRequest
import com.example.dwolla_fintech_sandboxapi.presentation.uistate.LoginUserState
import com.example.dwolla_fintech_sandboxapi.presentation.viewmodel.TokenRefreshViewModel
import com.example.dwolla_fintech_sandboxapi.presentation.viewmodel.UserLoginViewModel
import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun loginScreen(viewModel: UserLoginViewModel = hiltViewModel(), movetoRegister :()->Unit,movetoHome: () -> Unit){

   val formstate by viewModel.formfieldsstate.collectAsState()

    Scaffold(modifier = Modifier.fillMaxSize(),
     topBar = { TopAppBar(title = { Text("LoginScreen") },
     colors = TopAppBarDefaults.topAppBarColors(
     containerColor = Color.Blue,
     titleContentColor = Color.White
     )
     ) })  {innnerpadding->

        Column(modifier = Modifier.padding(innnerpadding)) {

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                value = formstate.email,
                onValueChange = {
                   viewModel.update_email(it)
                }
              , placeholder = { Text("Enter you email") }
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                value = formstate.password ,
                onValueChange = {
                    viewModel.update_password(it)
                }
                , placeholder = { Text("Enter you password") }
            )

            Spacer(modifier = Modifier.height(20.dp))
            Button(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
              onClick = {
              if (formstate.email.isNotEmpty()  || formstate.password.isNotEmpty())
              {
                  val obj  = LoginRequest(formstate.email,formstate.password)
                  viewModel.loginUser(obj)
              }


                },
            colors = ButtonDefaults.buttonColors(
             contentColor = Color.White,
             containerColor = Color.Blue
            )

            ) {
                Text("Login")
            }

            Text("Dont have account register it First",
                modifier = Modifier.fillMaxWidth().padding(8.dp)   )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                onClick = {

                    movetoRegister.invoke()
                }
                   ,     colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Cyan
                , contentColor = Color.White
            )
            ) {
                Text("Register")
            }

           val response by viewModel.loginflow.collectAsState()

            val isLoading    = response is LoginUserState.Loading
            val errorMessage = (response as? LoginUserState.Error)?.message


             LaunchedEffect(response) {

               when(response){
                   is LoginUserState.Error -> Unit

                   is LoginUserState.Success ->{
                    movetoHome.invoke()
                   }
                 else -> Unit
               }
             }

            if (isLoading)
            {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    CircularProgressIndicator()
                }
            }

            errorMessage?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
            }



            }











        }


    }








