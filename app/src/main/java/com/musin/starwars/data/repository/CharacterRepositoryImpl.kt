package com.musin.starwars.data.repository

import com.musin.starwars.data.local.CharacterDao
import com.musin.starwars.data.mapper.toDbModelList
import com.musin.starwars.data.mapper.toDomain
import com.musin.starwars.data.mapper.toDomainList
import com.musin.starwars.data.remote.CharactersApiService
import com.musin.starwars.domain.entity.Character
import com.musin.starwars.domain.repository.CharactersRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val apiService: CharactersApiService,
    private val characterDao: CharacterDao

) : CharactersRepository {

    override fun getCharacters(): Flow<Result<List<Character>>> {
        return characterDao.getAllCharacters().map { dbModels ->
            Result.success(dbModels.toDomainList())
        }
    }

    override suspend fun getCharacterDetails(name: String): Result<Character> = runCatching {
        val dbModel = characterDao.getCharacterByName(name)
            ?: throw NoSuchElementException("Персонаж '$name' не найден в базе")

        coroutineScope {
            val homeworldNameDeferred = async {
                apiService.loadHomeworld(dbModel.homeWorld).toDomain()
            }

            val filmNamesDeferred = dbModel.films.split(",").filter { it.isNotBlank() }.map { url ->
                async { apiService.loadFilms(url).toDomain() }
            }

            val speciesNamesDeferred = dbModel.species.split(",").filter { it.isNotBlank() }.map { url ->
                async { apiService.loadSpecies(url).toDomain() }
            }

            val vehiclesNamesDeferred = dbModel.vehicles.split(",").filter { it.isNotBlank() }.map { url ->
                async { apiService.loadVehicles(url).toDomain() }
            }

            val starshipsNamesDeferred = dbModel.starships.split(",").filter { it.isNotBlank() }.map { url ->
                async { apiService.loadStarships(url).toDomain() }
            }

            Character(
                id = dbModel.id,
                name = dbModel.name,
                height = dbModel.height,
                mass = dbModel.mass,
                hairColor = dbModel.hairColor,
                eyeColor = dbModel.eyeColor,
                skinColor = dbModel.skinColor,
                birthYear = dbModel.birthYear,
                gender = dbModel.gender,
                url = dbModel.url,
                homeWorld = homeworldNameDeferred.await(),
                films = filmNamesDeferred.awaitAll(),
                species = speciesNamesDeferred.awaitAll(),
                vehicles = vehiclesNamesDeferred.awaitAll(),
                starships = starshipsNamesDeferred.awaitAll()
            )
        }
    }

    override suspend fun refreshCharacters(): Result<Unit> {
        return try {
            val remoteCharacters = apiService.loadCharacters()
            val dbModels = remoteCharacters.toDbModelList()
            characterDao.deleteAllCharacters()
            characterDao.insertCharacters(dbModels)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun searchCharacters(query: String): Flow<Result<List<Character>>> {
        return characterDao.searchCharacters(query).map { dbModels ->
            Result.success(dbModels.toDomainList())
        }
    }
}