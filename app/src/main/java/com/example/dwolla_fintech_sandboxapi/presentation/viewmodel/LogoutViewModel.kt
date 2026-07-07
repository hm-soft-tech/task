package com.example.dwolla_fintech_sandboxapi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dwolla_fintech_sandboxapi.domain.AuthRepository
import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LogoutViewModel @Inject constructor(
    private val  authRepository: AuthRepository,
    private val securePrefs: SecurePrefs
    )   : ViewModel() {




    fun userLogout(){
      viewModelScope.launch {
          try {
              authRepository.logoutUser()
          } catch (e: Exception) {

          }
      }
      securePrefs.clearToken()



    }





}