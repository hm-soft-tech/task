package com.example.dwolla_fintech_sandboxapi.navigations

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.dwolla_fintech_sandboxapi.data.model.UserResponse
import com.example.dwolla_fintech_sandboxapi.presentation.uistate.GetUserState
import com.example.dwolla_fintech_sandboxapi.presentation.viewmodel.GetUserViewModel
import com.example.dwolla_fintech_sandboxapi.presentation.viewmodel.LogoutViewModel
import com.example.dwolla_fintech_sandboxapi.screens.HomeScreen
import com.example.dwolla_fintech_sandboxapi.screens.loginScreen
import com.example.dwolla_fintech_sandboxapi.screens.registerUser
import com.example.dwolla_fintech_sandboxapi.screens.splashScreen


@SuppressLint("SuspiciousIndentation")
@Composable
fun Navigation(){


 val backstack  = rememberNavBackStack(ScreenName.SplashScreen)

    NavDisplay(
        backStack = backstack,

        onBack = {
            if (backstack.size >1)
            {backstack.removeLastOrNull()}

        }
        ,
        entryProvider = entryProvider {

           entry<ScreenName.SplashScreen> {
               splashScreen(
                 ontimeFinished = {
                     backstack.removeLastOrNull()
                     backstack.add(ScreenName.LoginScreen)
                 }
               ) {
                   backstack.removeLastOrNull()
                   backstack.add(ScreenName.HomeScreen)
               }
           }

            entry<ScreenName.LoginScreen> {
                loginScreen(movetoRegister = {
                    backstack.removeLastOrNull()
                    backstack.add(ScreenName.RegisterScreen)}){
                    backstack.removeLastOrNull()
                    backstack.add(ScreenName.HomeScreen)

                }
            }

         entry<ScreenName.RegisterScreen> {
             registerUser{
              backstack.removeLastOrNull()
              backstack.add(ScreenName.HomeScreen)
             }
        }

       entry<ScreenName.HomeScreen> {
           val viewModel = hiltViewModel<GetUserViewModel>()
           val  viewModellogout = hiltViewModel<LogoutViewModel>()
           val  data  = viewModel.userdetailFlow.collectAsState()
           val userdata  = data.value.userResponse
           val  isloading = data.value.isLoading
           val  errormesage = data.value.errormessage

          HomeScreen(
              userResponse = userdata?: UserResponse(false,null),
              isloading,
              errormesage,
              transactions = emptyList(),
              onSendMoney = { },
              onViewAll = {

              }
          ) {
          viewModellogout.userLogout()
          backstack.removeLastOrNull()
          backstack.add(ScreenName.LoginScreen)

          }


       }







        }
    )




}


