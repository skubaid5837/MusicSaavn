package com.example.musicsaavn.repository.remote.saavnapi.dto.song

data class Result(
    val album: Album,
    val artists: Artists,
    val copyright: String,
    val downloadUrl: List<DownloadUrl>,
    val duration: Int,
    val explicitContent: Boolean,
    val hasLyrics: Boolean,
    val id: String,
    val image: List<ImageXXX>,
    val label: String,
    val language: String,
    val lyricsId: String?,
    val name: String,
    val playCount: Int,
    val releaseDate: Any?,
    val type: String,
    val url: String,
    val year: String
)