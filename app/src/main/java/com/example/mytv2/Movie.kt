package com.example.mytv2

data class Movie(
    val title: String,
    val year: String,
    val imdbID: String,
    val poster: String,
    val plot: String = "",
    val genre: String = "",
    val director: String = "",
    val actors: String = "",
    val rating: String = ""
)
