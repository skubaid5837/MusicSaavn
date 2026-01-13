package com.example.musicsaavn.repository.remote.saavnapi.dto.song

data class Primary(
    val id: String,
    val image: List<ImageXXX>,
    val name: String,
    val role: String,
    val type: String,
    val url: String
)