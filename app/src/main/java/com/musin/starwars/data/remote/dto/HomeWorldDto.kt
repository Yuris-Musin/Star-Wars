package com.musin.starwars.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HomeWorldDto(
    @SerialName("name") val name: String = "",
    @SerialName("url") val url: String = ""
)
