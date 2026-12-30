package com.example.sonely.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sonely.model.Track
import com.example.sonely.repository.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException


class MusicViewModel : ViewModel() {
    private val repository = MusicRepository()

    private val _tracks = MutableStateFlow<List<Track>>(emptyList())
    val tracks: StateFlow<List<Track>> = _tracks

    fun loadTracks(clientId: String) {
        viewModelScope.launch {
            try {
                _tracks.value = repository.getTracks(clientId)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                android.util.Log.e("MusicViewModel", "API error", e)
            }
        }
    }

}

