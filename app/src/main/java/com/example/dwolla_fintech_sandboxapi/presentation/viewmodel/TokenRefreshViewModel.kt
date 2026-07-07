package com.example.dwolla_fintech_sandboxapi.presentation.viewmodel


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dwolla_fintech_sandboxapi.domain.NetworkResponse
import com.example.dwolla_fintech_sandboxapi.domain.Repository
import com.example.dwolla_fintech_sandboxapi.presentation.uistate.RefreshTokenState
import com.example.dwolla_fintech_sandboxapi.screens.utils.JwtUtils
import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TokenRefreshViewModel @Inject constructor(private val repository: Repository
      , private val  securePrefs: SecurePrefs

    ) : ViewModel() {


  private val _refreshtokenflow  = MutableStateFlow<RefreshTokenState>(RefreshTokenState.Idle)
   val   refreshtokenflow: StateFlow<RefreshTokenState> = _refreshtokenflow



    fun refreshTokenfromapi(tokn: String){
        viewModelScope.launch {
         _refreshtokenflow.value = RefreshTokenState.Loading
         val response = repository.refreshToken(tokn)

          when(response){
             is NetworkResponse.Error ->{
               _refreshtokenflow.value = RefreshTokenState.Error(response.msg)
             }
             is NetworkResponse.Success ->{
             _refreshtokenflow.value = RefreshTokenState.Success(response.data)
                 Log.d("masg", "new access token: ${response.data.token}  :  ${response.data.success}")
                 Log.d("masg", "new refresh token: ${response.data.refresh_token}")

               // securePrefs.clearToken()
               Log.d("masg","saved token ${securePrefs.getToken()} : saved refresh token ${securePrefs.getRefreshToken()}")

               response.data.refresh_token?.let {
                   securePrefs.saveRefreshToken(it)
                   Log.d("masg","refresh token  =  ${securePrefs.getRefreshToken()} : ")
               }

               response.data.token?.let {
                   securePrefs.saveToken(it)
                   val payload = JwtUtils.decodePayload(it)
                   Log.d("masg", "saved token exp: ${payload?.optLong("exp")}")
                   Log.d("masg", "current time:    ${System.currentTimeMillis() / 1000}")

                   Log.d("masg","token =  ${securePrefs.getToken()} :")
               }

             }
         }

     }



    }




}