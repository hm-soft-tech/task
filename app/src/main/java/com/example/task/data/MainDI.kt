package com.example.task.data

import com.example.task.domain.GithubRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object MainDI {


    @Provides
    @Singleton
    fun getRetofitobj(): Retrofit{
        return Retrofit.Builder().baseUrl("https://api.github.com/").addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun getGihubService(retrofit: Retrofit): GithubService
    {
        return retrofit.create(GithubService::class.java)
    }


    @Provides
    @Singleton
    fun getrepositoryImplemenation(githubService: GithubService): GithubRepository{
        return GithubRepositoryImplementation(githubService)
    }






}