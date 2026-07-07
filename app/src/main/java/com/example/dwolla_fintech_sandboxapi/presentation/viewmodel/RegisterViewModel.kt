package com.example.dwolla_fintech_sandboxapi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterRequest
import com.example.dwolla_fintech_sandboxapi.domain.AuthRepository
import com.example.dwolla_fintech_sandboxapi.domain.NetworkResponse
import com.example.dwolla_fintech_sandboxapi.domain.Repository
import com.example.dwolla_fintech_sandboxapi.presentation.uistate.RegisterUiState
import com.example.dwolla_fintech_sandboxapi.presentation.uistate.UIModel
import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(private val repository: AuthRepository,
    private val securePrefs: SecurePrefs

    )  : ViewModel() {

  private val _registerFlow = MutableStateFlow<RegisterUiState>(RegisterUiState.Idle)
  var registerFlow : StateFlow<RegisterUiState> = _registerFlow


    private val _formState = MutableStateFlow(UIModel())
    val formState: StateFlow<UIModel> = _formState





    fun registerUser(registerRequest: RegisterRequest){

        _registerFlow.value  = RegisterUiState.Loading
      viewModelScope.launch(Dispatchers.IO) {

     val response  =  repository.registerUserApiCall(registerRequest)

          when(response){
            is NetworkResponse.Error ->{
              _registerFlow.value = RegisterUiState.Error(response.msg)
                            }
            is NetworkResponse.Success -> {
              _registerFlow.value = RegisterUiState.Success(response.data)
                  response.data.refresh_token?.let {
                    securePrefs.saveRefreshToken(it)

                  }
                response.data.token?.let {
                    securePrefs.saveToken(it)

                }

          }
        }

      }



    }


    fun onNameChange(value: String) {
        _formState.value = _formState.value.copy(name = value)
    }

    fun onEmailChange(value: String) {
        _formState.value = _formState.value.copy(email = value)
    }

    fun onPasswordChange(value: String) {
        _formState.value = _formState.value.copy(password = value)
    }






}