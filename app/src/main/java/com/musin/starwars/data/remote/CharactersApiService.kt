package com.musin.starwars.data.remote

import com.musin.starwars.data.remote.dto.CharactersDto
import com.musin.starwars.data.remote.dto.FilmDto
import com.musin.starwars.data.remote.dto.HomeWorldDto
import com.musin.starwars.data.remote.dto.SpeciesDto
import com.musin.starwars.data.remote.dto.StarshipsDto
import com.musin.starwars.data.remote.dto.VehiclesDto
import retrofit2.http.GET
import retrofit2.http.Url

interface CharactersApiService {

    @GET("people/")
    suspend fun loadCharacters(): List<CharactersDto>

    @GET
    fun loadHomeworld(@Url url: String): HomeWorldDto

    @GET
    fun loadFilms(@Url url: String): FilmDto

    @GET
    fun loadStarships(@Url url: String): StarshipsDto

    @GET
    fun loadSpecies(@Url url: String): SpeciesDto

    @GET
    fun loadVehicles(@Url url: String): VehiclesDto

}