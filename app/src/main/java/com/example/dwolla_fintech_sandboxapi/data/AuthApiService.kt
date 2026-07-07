package com.example.dwolla_fintech_sandboxapi.data

import com.example.dwolla_fintech_sandboxapi.data.model.LoginReponse
import com.example.dwolla_fintech_sandboxapi.data.model.LoginRequest
import com.example.dwolla_fintech_sandboxapi.data.model.LogoutResponse
import com.example.dwolla_fintech_sandboxapi.data.model.RefreshResponse
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterRequest
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterResponse
import com.example.dwolla_fintech_sandboxapi.data.model.ToeknRefreshRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface AuthApiService {

    @POST("public/refresh_token.php")
    fun refreshtokensync(@Body toeknRefreshRequest: ToeknRefreshRequest): retrofit2.Call<RefreshResponse>



    @POST("public/register.php")
    @Headers("No-Auth: true")
    suspend fun registerUser(@Body request: RegisterRequest ): RegisterResponse



    @POST("public/login.php")
    @Headers("No-Auth: true")
    suspend fun loginUser(@Body loginRequest: LoginRequest): LoginReponse


    @POST("logout.php")
    suspend fun logout(): Response<LogoutResponse>



}