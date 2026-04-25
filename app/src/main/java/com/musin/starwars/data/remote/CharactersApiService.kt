package com.musin.starwars.data.remote

import com.musin.starwars.data.remote.dto.CharactersResponse
import retrofit2.http.GET

interface CharactersApiService {

    @GET("people")
    suspend fun loadCharacters(): CharactersResponse

}