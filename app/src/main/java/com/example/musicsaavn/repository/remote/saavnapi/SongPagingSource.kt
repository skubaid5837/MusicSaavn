package com.example.musicsaavn.repository.remote.saavnapi

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.musicsaavn.repository.remote.saavnapi.dto.song.Result

class SongPagingSource(
    private val saavnApi: SaavnApi,
    private val query: String
) : PagingSource<Int, Result>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Result> {
        // Start paging from page 1. params.key is null on the first load.
        val currentPage = params.key ?: 1

        return try {
            // params.loadSize comes from the PagingConfig (we'll set it to 20)
            val response = saavnApi.searchSongs(
                query = query,
                page = currentPage,
                limit = params.loadSize
            )

            val songs = response.data.results

            LoadResult.Page(
                data = songs,
                // prevKey: null means we are at the beginning
                prevKey = if (currentPage == 1) null else currentPage - 1,
                // nextKey: null means we reached the end of the server data
                nextKey = if (songs.isEmpty()) null else currentPage + 1
            )
        } catch (exception: Exception) {
            LoadResult.Error(exception)
        }
    }

    /**
     * The refresh key is used for subsequent refreshes of the data.
     * It ensures the user stays at the same scroll position after a refresh.
     */
    override fun getRefreshKey(state: PagingState<Int, Result>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}