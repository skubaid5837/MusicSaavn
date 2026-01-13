package com.example.musicsaavn.repository.remote.saavnapi.dto.song

data class Artists(
    val all: List<All>,
    val featured: List<Featured>,
    val primary: List<Primary>
)