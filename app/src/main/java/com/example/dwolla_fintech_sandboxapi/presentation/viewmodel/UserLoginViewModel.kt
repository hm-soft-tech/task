package com.example.dwolla_fintech_sandboxapi.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dwolla_fintech_sandboxapi.data.model.LoginRequest
import com.example.dwolla_fintech_sandboxapi.domain.AuthRepository
import com.example.dwolla_fintech_sandboxapi.domain.NetworkResponse
import com.example.dwolla_fintech_sandboxapi.domain.Repository
import com.example.dwolla_fintech_sandboxapi.presentation.uistate.LoginUserState
import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserLoginViewModel @Inject constructor(private val repository: AuthRepository,
                                             private val securePrefs: SecurePrefs )  : ViewModel() {


    private val _loginFlow = MutableStateFlow<LoginUserState>(LoginUserState.Idle)
    val loginflow : StateFlow<LoginUserState> = _loginFlow


    private  val _formfieldsstate = MutableStateFlow<LoginRequest>(LoginRequest())
     val formfieldsstate  : StateFlow<LoginRequest> = _formfieldsstate






    fun loginUser(loginRequest: LoginRequest){
      _loginFlow.value = LoginUserState.Loading
      viewModelScope.launch {
     val reponse  =  repository.userLogin(loginRequest)
         when(reponse){
             is NetworkResponse.Error ->{

               _loginFlow.value = LoginUserState.Error(reponse.msg)

             }
             is NetworkResponse.Success -> {
                 val responsedata = reponse.data
                 _loginFlow.value = LoginUserState.Success(responsedata)

                 responsedata.token?.let {
                   securePrefs.saveToken(it)
                   Log.d("masg"," :${securePrefs.getToken()}")
                }
                 responsedata.refresh_token?.let {
                    securePrefs.saveRefreshToken(it)
                    Log.d("masg"," : ${securePrefs.getRefreshToken()}")
                 }


             }
         }
   }

 }



    fun update_email(newemailvalue : String)
    {
     _formfieldsstate.value = _formfieldsstate.value.copy(email = newemailvalue)
    }
    fun update_password(newpassordvalue: String)
    {
    _formfieldsstate.value = _formfieldsstate.value.copy(password = newpassordvalue)
    }


    fun clearSecurePref(){
      securePrefs.clearToken()
    }












}