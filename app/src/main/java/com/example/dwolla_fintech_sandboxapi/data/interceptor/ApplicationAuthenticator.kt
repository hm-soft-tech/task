package com.example.dwolla_fintech_sandboxapi.data.interceptor

import com.example.dwolla_fintech_sandboxapi.domain.AuthRepository
import com.example.dwolla_fintech_sandboxapi.domain.Repository
import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject

class ApplicationAuthenticator @Inject constructor
    (private val securePrefs: SecurePrefs
    ,private val repository: dagger.Lazy<AuthRepository>

    ) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {

        if (responseCount(response)>=2)
        {
            return null
        }

         // here we are getting refresh token
        val refreshToken = securePrefs.getRefreshToken() ?: return null

        // 🔄 Call refresh API (SYNC call required)
        val newTokens = try {
            repository.get().refreshTokenSync(refreshToken)


        } catch (e: Exception) {
            return null
        }


        if (newTokens == null || !(newTokens.success == true)) {
            return null // logout flow
        }

        val newAccessToken = newTokens.token
        val newRefreshToken = newTokens.refresh_token


        // 💾 Save new tokens
        newAccessToken?.let {
            securePrefs.saveToken(it)
        }
       newRefreshToken?.let {
           securePrefs.saveRefreshToken(it)
       }

        // this will proced our original request
        return response.request.newBuilder()
        .header("Authorization", "Bearer $newAccessToken")
        .build()



    }


    private fun responseCount(response: Response): Int {
        var result = 1
        var current = response.priorResponse
        while (current != null) {
            result++
            current = current.priorResponse
        }
        return result
    }


}