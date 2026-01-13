package com.example.musicsaavn.repository.model

import com.example.musicsaavn.repository.remote.saavnapi.dto.song.ImageXXX

data class Artist(
    val id: String,
    val image: List<ImageXXX>,
    val name: String,
    val role: String,
    val type: String,
    val url: String
)