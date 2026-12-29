package com.example.sonely.model


data class Track(
    val id: String,
    val name: String,
    val artist_name: String,
    val duration: Int,
    val image: String,
    val audio: String,
    val audiodownload: String,
    val audiodownload_allowed: Boolean
)