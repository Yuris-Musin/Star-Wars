package com.musin.starwars.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterDto(
    @SerialName("name") val name: String = "",
    @SerialName("height") val height: String = "",
    @SerialName("mass") val mass: String = "",
    @SerialName("hair_color") val hairColor: String = "",
    @SerialName("eye_color") val eyeColor: String = "",
    @SerialName("skin_color") val skinColor: String = "",
    @SerialName("birth_year") val birthYear: String = "",
    @SerialName("gender") val gender: String = "",
    @SerialName("homeworld") val homeworld: String = "",
    @SerialName("films") val films: List<String> = emptyList(),
    @SerialName("species") val species: List<String> = emptyList(),
    @SerialName("vehicles") val vehicles: List<String> = emptyList(),
    @SerialName("starships") val starships: List<String> = emptyList(),
    @SerialName("url") val url: String = ""
)