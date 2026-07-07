package com.example.dwolla_fintech_sandboxapi.domain

import android.util.Log
import com.example.dwolla_fintech_sandboxapi.data.fintechbackendService
import com.example.dwolla_fintech_sandboxapi.data.model.LoginReponse
import com.example.dwolla_fintech_sandboxapi.data.model.LoginRequest
import com.example.dwolla_fintech_sandboxapi.data.model.RefreshResponse
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterRequest
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterResponse
import com.example.dwolla_fintech_sandboxapi.data.model.TestResponse
import com.example.dwolla_fintech_sandboxapi.data.model.ToeknRefreshRequest
import com.example.dwolla_fintech_sandboxapi.data.model.TokenVerifyReposne
import com.example.dwolla_fintech_sandboxapi.data.model.UserResponse
import com.example.dwolla_fintech_sandboxapi.navigations.Navigation
import okhttp3.ResponseBody
import javax.inject.Inject

class Repository @Inject constructor(val fintechbackendService: fintechbackendService) {




    suspend fun refreshToken(refreshtoken: String): NetworkResponse<RefreshResponse>
    {
    return  try {

       val reponse = fintechbackendService.refreshtoken(ToeknRefreshRequest(refreshtoken))
        Log.d("masg","Repository log :  ${reponse.refresh_token } ${reponse.token} ${reponse.success}")
        NetworkResponse.Success(reponse)

      }
      catch (e: Exception){

          Log.d("masg","error :${e.message}")
          NetworkResponse.Error(e.message?:"some error occour")

      }
    }





    suspend fun getUser() : NetworkResponse<UserResponse>{

      return try {
          val response = fintechbackendService.getUser()
          if (response.isSuccessful && response.body()!=null ) {

              Log.d("masg","get user api success :  ${response.body()?.data?.email}")
              NetworkResponse.Success(response.body()!!)


          } else{

              Log.d("masg","get user api error  ${response.code()}")
              NetworkResponse.Error(response.errorBody().toString())

          }

      } catch (e: Exception) {
          Log.d("masg","get user api error  exce ${e.message}")
          NetworkResponse.Error(e.message?:"")
      }



    }















}