package com.example.dwolla_fintech_sandboxapi.domain

import com.example.dwolla_fintech_sandboxapi.data.AuthApiService
import com.example.dwolla_fintech_sandboxapi.data.model.LoginReponse
import com.example.dwolla_fintech_sandboxapi.data.model.LoginRequest
import com.example.dwolla_fintech_sandboxapi.data.model.LogoutResponse
import com.example.dwolla_fintech_sandboxapi.data.model.RefreshResponse
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterRequest
import com.example.dwolla_fintech_sandboxapi.data.model.RegisterResponse
import com.example.dwolla_fintech_sandboxapi.data.model.ToeknRefreshRequest
import javax.inject.Inject

class AuthRepository @Inject constructor(private val authApiService: AuthApiService) {


    suspend fun registerUserApiCall( request: RegisterRequest): NetworkResponse<RegisterResponse>
    {
        return  try {
            val apiresposne =  authApiService.registerUser(request)
            NetworkResponse.Success(apiresposne)
        }
        catch (e: Exception){
            NetworkResponse.Error(e.message?:"Some error occured")
        }
    }



    suspend fun userLogin(loginRequest: LoginRequest): NetworkResponse<LoginReponse>
    {
        return try {

            val reponse  =  authApiService.loginUser(loginRequest)
            NetworkResponse.Success(reponse)


        }
        catch (e: Exception)
        {

            NetworkResponse.Error(e.message?:"unknown error occour")

        }


    }

    fun refreshTokenSync(refreshToken: String): RefreshResponse? {
        return try {
            val call = authApiService.refreshtokensync(ToeknRefreshRequest(refreshToken))
            val response = call.execute()

            if (response.isSuccessful) {
                response.body()
            }
            else null

        } catch (e: Exception) {
            null
        }
    }



    suspend fun logoutUser(): NetworkResponse<LogoutResponse> {
        return try {

            val response = authApiService.logout()

            val body = response.body()

            if (response.isSuccessful && body != null) {
                NetworkResponse.Success(body)
            } else {
                NetworkResponse.Error(response.message())
            }

        } catch (e: Exception) {

            NetworkResponse.Error(
                e.message ?: "Some error occurred"
            )
        }
    }









}