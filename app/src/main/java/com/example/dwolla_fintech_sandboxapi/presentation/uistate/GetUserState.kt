package com.example.dwolla_fintech_sandboxapi.presentation.uistate

import com.example.dwolla_fintech_sandboxapi.data.model.UserResponse

data class GetUserState(
   val isLoading : Boolean = false,
   val userResponse: UserResponse ? =null,
    val errormessage: String = ""
  )








