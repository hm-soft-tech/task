package com.example.dwolla_fintech_sandboxapi.domain

sealed class NetworkResponse<out T> {

   data class Error(val msg: String) : NetworkResponse<Nothing>()
   data class Success<T>(val data:T) :  NetworkResponse<T>()

   }