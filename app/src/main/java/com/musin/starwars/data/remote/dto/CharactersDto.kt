package com.musin.starwars.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharactersDto(
    @SerialName("name") val name: String = "",
    @SerialName("height") val height: String = "",
    @SerialName("mass") val mass: String = "",
    @SerialName("hair_color") val hairColor: String = "",
    @SerialName("eye_color") val eyeColor: String = "",
    @SerialName("skin_color") val skinColor: String = "",
    @SerialName("birth_year") val birthYear: String = "",
    @SerialName("gender") val gender: String = "",
    @SerialName("homeworld") val homeWorld: String = "",
    @SerialName("films") val films: List<String> = listOf(),
    @SerialName("species") val species: List<String> = listOf(),
    @SerialName("vehicles") val vehicles: List<String> = listOf(),
    @SerialName("starships") val starships: List<String> = listOf(),
    @SerialName("url") val url: String = ""
)