package com.example.musicsaavn.repository.remote.saavnapi

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.musicsaavn.repository.remote.saavnapi.dto.song.Result
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MusicRepository @Inject constructor(
    private val saavnApi: SaavnApi
) {

    fun getTrendingSongs(): Flow<PagingData<Result>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { SongPagingSource(saavnApi = saavnApi, query = "top songs") }
        ).flow
    }
}