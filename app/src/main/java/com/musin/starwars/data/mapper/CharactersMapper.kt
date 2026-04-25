package com.musin.starwars.data.mapper

import com.musin.starwars.data.local.CharacterDbModel
import com.musin.starwars.data.remote.dto.CharactersDto
import com.musin.starwars.data.remote.dto.FilmDto
import com.musin.starwars.data.remote.dto.HomeWorldDto
import com.musin.starwars.data.remote.dto.SpeciesDto
import com.musin.starwars.data.remote.dto.StarshipsDto
import com.musin.starwars.data.remote.dto.VehiclesDto
import com.musin.starwars.domain.entity.Character
import kotlinx.serialization.json.Json

fun String.extractIdFromUrl(): Int =
    this.trimEnd('/').split("/").last().toIntOrNull() ?: 0

private fun List<String>.fromListToString(): String =
    this.joinToString(",")

private fun String.fromStringToList(): List<String> =
    if (this.isBlank()) emptyList() else this.split(",")

private val json = Json { ignoreUnknownKeys = true }

fun CharactersDto.toDbModel(): CharacterDbModel {

    return CharacterDbModel(
        id = this.url.extractIdFromUrl(),
        name = this.name,
        height = this.height,
        mass = this.mass,
        hairColor = this.hairColor,
        eyeColor = this.eyeColor,
        skinColor = this.skinColor,
        birthYear = this.birthYear,
        gender = this.gender,
        homeWorld = this.homeWorld,
        films = this.films.fromListToString(),
        species = this.species.fromListToString(),
        vehicles = this.vehicles.fromListToString(),
        starships = this.starships.fromListToString(),
        url = this.url
    )
}

fun CharacterDbModel.toDomain(): Character {
    return Character(
        id = this.id,
        name = this.name,
        height = this.height,
        mass = this.mass,
        hairColor = this.hairColor,
        eyeColor = this.eyeColor,
        skinColor = this.skinColor,
        birthYear = this.birthYear,
        gender = this.gender,
        homeWorld = this.homeWorld,
        films = this.films.fromStringToList(),
        species = this.species.fromStringToList(),
        vehicles = this.vehicles.fromStringToList(),
        starships = this.starships.fromStringToList(),
        url = this.url
    )
}

fun FilmDto.toDomain(): String = this.title
fun SpeciesDto.toDomain(): String = this.name
fun HomeWorldDto.toDomain(): String = this.name
fun StarshipsDto.toDomain(): String = this.name
fun VehiclesDto.toDomain(): String = this.name


fun List<CharactersDto>.toDbModelList(): List<CharacterDbModel> =
    this.map { it.toDbModel() }

fun List<CharacterDbModel>.toDomainList(): List<Character> =
    this.map { it.toDomain() }