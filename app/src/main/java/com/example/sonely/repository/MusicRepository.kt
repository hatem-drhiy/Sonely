package com.example.sonely.repository

import com.example.sonely.api.ApiService
import com.example.sonely.api.RetrofitClient
//import com.example.sonely.database.TrackDao
import com.example.sonely.model.Track

class MusicRepository {
    suspend fun getTracks(client_id : String): List<Track>{
        val response = RetrofitClient.api.getTracks(client_id)
        return response.results
    }
}