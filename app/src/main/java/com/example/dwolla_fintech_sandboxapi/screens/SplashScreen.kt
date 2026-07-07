package com.example.dwolla_fintech_sandboxapi.screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dwolla_fintech_sandboxapi.presentation.uistate.RefreshTokenState
import com.example.dwolla_fintech_sandboxapi.presentation.viewmodel.TokenRefreshViewModel

import com.example.dwolla_fintech_sandboxapi.screens.utils.JwtUtils
import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun splashScreen(viewModel: TokenRefreshViewModel = hiltViewModel(), ontimeFinished:()-> Unit,movetohomepage:()-> Unit){
   val context = LocalContext.current
    Scaffold(modifier = Modifier.fillMaxSize(),
     topBar = { TopAppBar(title = { Text("Splash Screen") }
    , colors = TopAppBarDefaults.topAppBarColors(
      containerColor = Color.Blue,
     titleContentColor = Color.White
    )

    ) }){innerpadding->
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().padding(innerpadding)

            ) {

            Text("Splash Screen")
            Spacer(modifier = Modifier.height(20.dp))
            CircularProgressIndicator()

          val checktokenstatus by viewModel.refreshtokenflow.collectAsState()

            LaunchedEffect(key1 = Unit) {
            delay(2000)
            val pref  = SecurePrefs(context)
            val token  = pref.getToken()
            val refreshtoken  = pref.getRefreshToken()

           if (token == null || refreshtoken == null)
           {
              // goto login page
               ontimeFinished.invoke()
              Log.d("masg","token null first time open $token : $refreshtoken ")
               return@LaunchedEffect
           }

             val  isexpired  = JwtUtils.isExpired(token)
             if (isexpired)
             {
             // call to api for refreshtoken
               viewModel.refreshTokenfromapi(refreshtoken)
               Log.d("masg","token expired api call")

                 val payload = JwtUtils.decodePayload(token)
                 val exp = payload?.optLong("exp") ?: 0
                 val current = System.currentTimeMillis() / 1000
                 Log.d("masg", "=== TOKEN CHECK ===")
                 Log.d("masg", "exp:     $exp")
                 Log.d("masg", "current: $current")
                 Log.d("masg", "diff:    ${exp - current} seconds remaining")
                 Log.d("masg", "expired: ${current > exp}")




             }else{

              // then go to home page
                 movetohomepage.invoke()
                 Log.d("masg","everything is ok move to home page")

             }
             //   delay(3000)


             }

            LaunchedEffect(key1 = checktokenstatus) {

                val pref  = SecurePrefs(context)
                 when(checktokenstatus){
                     is RefreshTokenState.Error ->{
                         // move to login page
                         pref.clearToken()
                         ontimeFinished.invoke()
                         Log.d("masg","api call error state")
                     }
                     RefreshTokenState.Idle -> {

                     }
                     RefreshTokenState.Loading -> {


                     }
                     is RefreshTokenState.Success -> {
                         // move to home page
                         movetohomepage.invoke()
                         Log.d("masg","api call success state")

                     }
                 }






            }











            }




        }




       }




