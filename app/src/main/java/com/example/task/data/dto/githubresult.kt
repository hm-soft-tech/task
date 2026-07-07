package com.example.task.data.dto

data class githubresult(
    val incomplete_results: Boolean,
    val items: List<Item>,
    val total_count: Int
)