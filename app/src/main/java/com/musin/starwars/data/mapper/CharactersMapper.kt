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

fun CharactersDto.toDbModel(): CharacterDbModel {
    return CharacterDbModel(
        id = name.hashCode(), // можно потом заменить на UUID
        name = name,
        height = height,
        mass = mass,
        hairColor = hairColor,
        eyeColor = eyeColor,
        skinColor = skinColor,
        birthYear = birthYear,
        gender = gender,
        homeWorld = homeworld?.name ?: "",
        films = films.map { it.title },
        species = species.map { it.name },
        vehicle = vehicles.map { it.name },
        starship = starships.map { it.name }
    )
}

fun CharacterDbModel.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        height = height,
        mass = mass,
        hairColor = hairColor,
        eyeColor = eyeColor,
        skinColor = skinColor,
        birthYear = birthYear,
        gender = gender,
        homeWorld = homeWorld,
        films = films,
        species = species,
        vehicles = vehicle,
        starships = starship
    )
}