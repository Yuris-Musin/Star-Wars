package com.musin.starwars.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FilmDto(
    @SerialName("title") val title: String = "",
    @SerialName("url") val url: String = ""
)
