package com.example.dwolla_fintech_sandboxapi.data.interceptor

import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class ApplicationInterceptor @Inject constructor (private val securePrefs: SecurePrefs)  : Interceptor {

     val NO_AUTH = "No-Auth"

    override fun intercept(chain: Interceptor.Chain): Response {

        val request  =  chain.request()

        if (request.header(NO_AUTH)!= null){
        return  chain.proceed(request.newBuilder()
            .removeHeader(NO_AUTH).build())
        }

        val token  = securePrefs.getToken()

        val  newRequest  = if (token!=null)
        {
            request.newBuilder().addHeader("Authorization", "Bearer $token")
             .build()
        }
        else request

        return chain.proceed(newRequest)


         }



}