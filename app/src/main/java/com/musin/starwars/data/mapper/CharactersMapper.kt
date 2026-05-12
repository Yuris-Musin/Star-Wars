package com.musin.starwars.data.mapper

import com.musin.starwars.data.local.model.CharacterDbModel
import com.musin.starwars.data.local.model.FilmDbModel
import com.musin.starwars.data.local.model.HomeWorldDbModel
import com.musin.starwars.data.local.model.SpeciesDbModel
import com.musin.starwars.data.local.model.StarshipDbModel
import com.musin.starwars.data.local.model.VehicleDbModel
import com.musin.starwars.data.remote.dto.FilmDto
import com.musin.starwars.data.remote.dto.HomeWorldDto
import com.musin.starwars.data.remote.dto.CharacterDto
import com.musin.starwars.data.remote.dto.SpecieDto
import com.musin.starwars.data.remote.dto.StarshipDto
import com.musin.starwars.data.remote.dto.VehicleDto
import com.musin.starwars.domain.entity.Character

fun CharacterDto.toDbModel(): CharacterDbModel {
    val extractedId = url.trimEnd('/').split("/").lastOrNull()?.toIntOrNull()
        ?: name.hashCode()

    return CharacterDbModel(
        id = extractedId,
        name = name,
        height = height,
        mass = mass,
        hairColor = hairColor,
        eyeColor = eyeColor,
        skinColor = skinColor,
        birthYear = birthYear,
        gender = gender,
        homeWorld = homeworld,
        films = films,
        species = species,
        vehicles = vehicles,
        starships = starships
    )
}

fun CharacterDbModel.toDomain(
    planetName: String = homeWorld,
    filmNames: List<String> = films,
    speciesNames: List<String> = species,
    vehicleNames: List<String> = vehicles,
    starshipNames: List<String> = starships
): Character {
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
        homeWorld = planetName,
        films = filmNames,
        species = speciesNames,
        vehicles = vehicleNames,
        starships = starshipNames
    )
}

fun HomeWorldDto.toDbModel(): HomeWorldDbModel {
    val extractedId = url.trimEnd('/').split("/").lastOrNull()?.toIntOrNull()
        ?: name.hashCode()
    return HomeWorldDbModel(id = extractedId, name = name, url = url)
}

fun FilmDto.toDbModel(): FilmDbModel {
    val extractedId = url.trimEnd('/').split("/").lastOrNull()?.toIntOrNull()
        ?: title.hashCode()
    return FilmDbModel(id = extractedId, title = title, url = url)
}

fun SpecieDto.toDbModel(): SpeciesDbModel {
    val extractedId = url.trimEnd('/').split("/").lastOrNull()?.toIntOrNull()
        ?: name.hashCode()
    return SpeciesDbModel(id = extractedId, name = name, url = url)
}

fun VehicleDto.toDbModel(): VehicleDbModel {
    val extractedId = url.trimEnd('/').split("/").lastOrNull()?.toIntOrNull()
        ?: name.hashCode()
    return VehicleDbModel(id = extractedId, name = name, url = url)
}

fun StarshipDto.toDbModel(): StarshipDbModel {
    val extractedId = url.trimEnd('/').split("/").lastOrNull()?.toIntOrNull()
        ?: name.hashCode()
    return StarshipDbModel(id = extractedId, name = name, url = url)
}