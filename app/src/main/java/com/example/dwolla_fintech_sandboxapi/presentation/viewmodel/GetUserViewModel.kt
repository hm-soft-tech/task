package com.example.dwolla_fintech_sandboxapi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dwolla_fintech_sandboxapi.domain.NetworkResponse
import com.example.dwolla_fintech_sandboxapi.domain.Repository
import com.example.dwolla_fintech_sandboxapi.presentation.uistate.GetUserState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GetUserViewModel @Inject constructor(private val repository: Repository)  : ViewModel() {

  private val _userdetailFlow  = MutableStateFlow<GetUserState>(GetUserState())
  val  userdetailFlow : StateFlow<GetUserState> = _userdetailFlow


    init {
        getUserDeatil()
    }

    fun getUserDeatil(){
     _userdetailFlow.value = GetUserState().copy(isLoading = true)
     viewModelScope.launch{

      val  response  =   repository.getUser()
         when(response)
         {
             is NetworkResponse.Error -> {

              _userdetailFlow.value = GetUserState().copy(errormessage = response.msg)
             }
             is NetworkResponse.Success -> {

            _userdetailFlow.value  = GetUserState().copy(userResponse = response.data)


             }
         }

     }






    }




}