package com.musin.starwars.domain.entity

data class Character(
    val id: Int,
    val name: String,
    val height: String,
    val mass: String,
    val hairColor: String,
    val eyeColor: String,
    val skinColor: String,
    val birthYear: String,
    val gender: String,
    val homeWorld: String,
    val films: List<String>,
    val species: List<String>,
    val vehicles: List<String>,
    val starships: List<String>,
    val url: String
)