package com.example.dwolla_fintech_sandboxapi.navigations

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


sealed interface  ScreenName : NavKey {

    @Serializable
    object  SplashScreen : ScreenName
    @Serializable
    object  LoginScreen : ScreenName

    @Serializable
    object RegisterScreen : ScreenName


    @Serializable
    object  HomeScreen : ScreenName




 }