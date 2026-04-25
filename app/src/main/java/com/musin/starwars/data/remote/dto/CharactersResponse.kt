package com.musin.starwars.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CharactersResponse(
    val results: List<CharactersDto>
)