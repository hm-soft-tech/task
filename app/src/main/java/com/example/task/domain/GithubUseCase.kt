package com.example.task.domain

import javax.inject.Inject

class GithubUseCase @Inject constructor(private val githubRepository: GithubRepository) {



    operator suspend fun invoke(querytext: String) = githubRepository.getGithubresult(querytext)



}