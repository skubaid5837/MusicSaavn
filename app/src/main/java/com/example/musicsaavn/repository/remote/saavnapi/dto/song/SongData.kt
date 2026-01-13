package com.example.musicsaavn.repository.remote.saavnapi.dto.song

data class SongData(
    val results: List<Result>,
    val start: Int?,
    val total: Int?,
)