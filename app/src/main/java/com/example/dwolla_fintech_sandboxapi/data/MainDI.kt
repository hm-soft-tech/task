package com.example.dwolla_fintech_sandboxapi.data

import com.example.dwolla_fintech_sandboxapi.data.interceptor.ApplicationAuthenticator
import com.example.dwolla_fintech_sandboxapi.data.interceptor.ApplicationInterceptor
import com.example.dwolla_fintech_sandboxapi.domain.AuthRepository
import com.example.dwolla_fintech_sandboxapi.screens.utils.SecurePrefs
import com.example.extech_test.data.ProductApi
import com.example.extech_test.data.ProductRepositroyImplementation
import com.example.extech_test.domain.repository.ProductRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MainDI {

    val baseurl = "http://192.168.1.5/fintech_dwolla_project/"

    @FintechRetrofit
    @Provides
    @Singleton
    fun provideOkHttpClient(
        securePrefs: SecurePrefs,
        authRepository: dagger.Lazy<AuthRepository>
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(ApplicationInterceptor(securePrefs))
            .authenticator(ApplicationAuthenticator(securePrefs, authRepository))
            .build()
    }

    @FintechRetrofit
    @Provides
    @Singleton
    fun getRetrofit(@FintechRetrofit okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseurl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun getfintechBackendService(@FintechRetrofit retrofit: Retrofit): fintechbackendService {
        return retrofit.create(fintechbackendService::class.java)
    }

    // NOTE: confirm this should point to AuthRetrofit (dummyjson), not fintech
    @Provides
    @Singleton
    fun getauthServiceApi(@AuthRetrofit retrofit: Retrofit): AuthApiService {
        return retrofit.create(AuthApiService::class.java)
    }

    @AuthRetrofit
    @Provides
    @Singleton
    fun getRetoriftObject(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun getProductApi(@FintechRetrofit retrofit: Retrofit): ProductApi {
        return retrofit.create(ProductApi::class.java)
    }

    @Provides
    @Singleton
    fun getProductRepository(productApi: ProductApi): ProductRepository {
        return ProductRepositroyImplementation(productApi)
    }
}

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class FintechRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AuthRetrofit