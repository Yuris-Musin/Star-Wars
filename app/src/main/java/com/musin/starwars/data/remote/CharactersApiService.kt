package com.musin.starwars.data.remote

import com.musin.starwars.data.remote.dto.CharactersResponseDto
import com.musin.starwars.data.remote.dto.FilmDto
import com.musin.starwars.data.remote.dto.HomeWorldDto
import com.musin.starwars.data.remote.dto.SpecieDto
import com.musin.starwars.data.remote.dto.StarshipDto
import com.musin.starwars.data.remote.dto.VehicleDto
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

interface CharactersApiService {

    @GET("people/")
    suspend fun loadCharactersPage(@Query("page") page: Int): CharactersResponseDto

    @GET
    suspend fun loadHomeWorld(@Url url: String): HomeWorldDto

    @GET
    suspend fun loadFilm(@Url url: String): FilmDto

    @GET
    suspend fun loadSpecies(@Url url: String): SpecieDto

    @GET
    suspend fun loadVehicle(@Url url: String): VehicleDto

    @GET
    suspend fun loadStarship(@Url url: String): StarshipDto

}