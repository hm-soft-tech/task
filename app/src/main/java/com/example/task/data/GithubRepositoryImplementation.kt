package com.example.task.data

import com.example.task.data.dto.Item
import com.example.task.domain.GithubRepository
import javax.inject.Inject

class GithubRepositoryImplementation @Inject constructor(private val githubService: GithubService)   : GithubRepository {



    override suspend fun getGithubresult(querytext: String): List<Item> {

       val response = githubService.getGithubResult(querytext)

      return  try {
           if (!response.isSuccessful)
           {
            throw  IllegalStateException("response not succefull")
           }
           response.body()?: "data is null"

          response.body()?.items!!

        }
        catch (e: Exception)
        {

            throw e



        }




    }


}