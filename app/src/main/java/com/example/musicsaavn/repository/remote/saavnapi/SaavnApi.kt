package com.example.musicsaavn.repository.remote.saavnapi

import com.example.musicsaavn.repository.remote.saavnapi.dto.song.SongResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SaavnApi {

    @GET("search/songs")
    suspend fun searchSongs(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("limit") limit: Int = 20
    ): SongResponse

    @GET("search/artists")
    suspend fun getArtist(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("limit") limit: Int = 20
    ): SongResponse
}