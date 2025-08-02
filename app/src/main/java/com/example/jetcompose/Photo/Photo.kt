package com.example.jetcompose.Photo

data class Photo(
    val next_page: String,
    val page: Int,
    val per_page: Int,
    val photos: List<PhotoX>,
    val total_results: Int
)