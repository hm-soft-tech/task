package com.example.task.data

import com.example.task.data.dto.githubresult
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface GithubService {



   @GET("search/users")
   suspend fun getGithubResult(@Query("q") query: String) : Response<githubresult>






}