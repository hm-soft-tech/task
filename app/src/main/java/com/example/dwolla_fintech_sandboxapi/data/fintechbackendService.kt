package com.example.dwolla_fintech_sandboxapi.data

import com.example.dwolla_fintech_sandboxapi.data.model.LoginReponse
import com.example.dwolla_fintech_sandboxapi.data.model.LoginRequest
import com.example.dwolla_fintech_sandboxapi.data.model.RefreshResponse
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterRequest
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterResponse
import com.example.dwolla_fintech_sandboxapi.data.model.TestResponse
import com.example.dwolla_fintech_sandboxapi.data.model.ToeknRefreshRequest
import com.example.dwolla_fintech_sandboxapi.data.model.TokenVerifyReposne
import com.example.dwolla_fintech_sandboxapi.data.model.UserResponse
import okhttp3.Call
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface fintechbackendService {


  @POST("public/refresh_token.php")
  suspend fun refreshtoken(@Body toeknRefreshRequest: ToeknRefreshRequest): RefreshResponse



  @GET("public/get_user.php")
  suspend fun getUser(): Response<UserResponse>






  @POST("")
  suspend fun internalTransaction()










}