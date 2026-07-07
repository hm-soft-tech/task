package com.example.task.domain

import com.example.task.data.dto.Item

interface GithubRepository {



    suspend fun  getGithubresult(querytext: String) : List<Item>






}