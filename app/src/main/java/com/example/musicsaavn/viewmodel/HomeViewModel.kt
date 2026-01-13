package com.example.musicsaavn.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.musicsaavn.repository.remote.saavnapi.MusicRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(private val repository: MusicRepository) : ViewModel() {
    val songs = repository.getTrendingSongs().cachedIn(viewModelScope)
}