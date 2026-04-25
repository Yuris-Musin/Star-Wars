package com.musin.starwars.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VehiclesDto(
    @SerialName("name")
    val name: String = "",
    @SerialName("model")
    val model: String = ""
)
