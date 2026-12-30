package com.example.sonely.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object RetrofitClient {
    private const val  Base_url = "https://api.jamendo.com/v3.0/"
        val api : ApiService by lazy{
            Retrofit.Builder()

                .baseUrl(Base_url)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        }
}