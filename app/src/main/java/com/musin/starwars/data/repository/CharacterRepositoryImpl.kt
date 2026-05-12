package com.musin.starwars.data.repository

import com.musin.starwars.data.local.dao.CharacterDao
import com.musin.starwars.data.local.dao.FilmDao
import com.musin.starwars.data.local.dao.HomeworldDao
import com.musin.starwars.data.local.dao.SpeciesDao
import com.musin.starwars.data.local.dao.StarshipDao
import com.musin.starwars.data.local.dao.VehicleDao
import com.musin.starwars.data.mapper.toDbModel
import com.musin.starwars.data.mapper.toDomain
import com.musin.starwars.data.remote.CharactersApiService
import com.musin.starwars.data.remote.dto.CharacterDto
import com.musin.starwars.domain.entity.Character
import com.musin.starwars.domain.repository.CharactersRepository
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: CharactersApiService,
    private val characterDao: CharacterDao,
    private val homeworldDao: HomeworldDao,
    private val filmDao: FilmDao,
    private val speciesDao: SpeciesDao,
    private val vehicleDao: VehicleDao,
    private val starshipDao: StarshipDao
) : CharactersRepository {

    override fun getCharacters(): Flow<List<Character>> {
        return characterDao.getAllCharacters().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun getCharacterDetails(id: Int): Character {
        val dbModel = characterDao.getCharacterById(id)
            ?: throw IllegalStateException("Character not found")

        val planetName = resolveHomeWorld(dbModel.homeWorld)
        val filmNames = dbModel.films.map { resolveFilm(it) }
        val speciesNames = dbModel.species.map { resolveSpecies(it) }
        val vehicleNames = dbModel.vehicles.map { resolveVehicle(it) }
        val starshipNames = dbModel.starships.map { resolveStarship(it) }

        return dbModel.toDomain(
            planetName = planetName,
            filmNames = filmNames,
            speciesNames = speciesNames,
            vehicleNames = vehicleNames,
            starshipNames = starshipNames
        )
    }

    private suspend fun resolveHomeWorld(url: String): String {
        if (url.isBlank()) return "Unknown"
        homeworldDao.getPlanetByUrl(url)?.let { return it.name }
        return runCatching {
            api.loadHomeWorld(url).toDbModel().also { homeworldDao.insertPlanets(listOf(it)) }.name
        }.getOrDefault(url)
    }

    private suspend fun resolveFilm(url: String): String {
        if (url.isBlank()) return "Unknown"
        filmDao.getFilmByUrl(url)?.let { return it.title }
        return runCatching {
            api.loadFilm(url).toDbModel().also { filmDao.insertFilms(listOf(it)) }.title
        }.getOrDefault(url)
    }

    private suspend fun resolveSpecies(url: String): String {
        if (url.isBlank()) return "Unknown"
        speciesDao.getSpeciesByUrl(url)?.let { return it.name }
        return runCatching {
            api.loadSpecies(url).toDbModel().also { speciesDao.insertSpecies(listOf(it)) }.name
        }.getOrDefault(url)
    }

    private suspend fun resolveVehicle(url: String): String {
        if (url.isBlank()) return "Unknown"
        vehicleDao.getVehicleByUrl(url)?.let { return it.name }
        return runCatching {
            api.loadVehicle(url).toDbModel().also { vehicleDao.insertVehicles(listOf(it)) }.name
        }.getOrDefault(url)
    }

    private suspend fun resolveStarship(url: String): String {
        if (url.isBlank()) return "Unknown"
        starshipDao.getStarshipByUrl(url)?.let { return it.name }
        return runCatching {
            api.loadStarship(url).toDbModel().also { starshipDao.insertStarships(listOf(it)) }.name
        }.getOrDefault(url)
    }

    override suspend fun refreshCharacters() {

        try {
            val allPeople = mutableListOf<CharacterDto>()
            var page = 1
            var hasNext = true

            while (hasNext && page <= 10) {
                val response = api.loadCharactersPage(page)
                allPeople.addAll(response.results)
                hasNext = response.next != null
                page++
            }

            if (allPeople.isEmpty()) {
                throw IllegalStateException("API returned empty list")
            }

            val dbModels = allPeople.map { it.toDbModel() }
            characterDao.insertCharacters(dbModels)

            coroutineScope {
                val homeworlds = allPeople.map { it.homeworld }.distinct().filter { it.isNotBlank() }
                val films = allPeople.flatMap { it.films }.distinct().filter { it.isNotBlank() }
                val species = allPeople.flatMap { it.species }.distinct().filter { it.isNotBlank() }
                val vehicles = allPeople.flatMap { it.vehicles }.distinct().filter { it.isNotBlank() }
                val starships = allPeople.flatMap { it.starships }.distinct().filter { it.isNotBlank() }

                val jobs = mutableListOf<Deferred<Unit>>()

                jobs.addAll(homeworlds.map { url ->
                    async {
                        if (homeworldDao.getPlanetByUrl(url) == null) {
                            runCatching {
                                api.loadHomeWorld(url).toDbModel().also {
                                    homeworldDao.insertPlanets(listOf(it))
                                }
                            }
                        }
                    }
                })

                jobs.addAll(films.map { url ->
                    async {
                        if (filmDao.getFilmByUrl(url) == null) {
                            runCatching {
                                api.loadFilm(url).toDbModel().also {
                                    filmDao.insertFilms(listOf(it))
                                }
                            }
                        }
                    }
                })

                jobs.addAll(species.map { url ->
                    async {
                        if (speciesDao.getSpeciesByUrl(url) == null) {
                            runCatching {
                                api.loadSpecies(url).toDbModel().also {
                                    speciesDao.insertSpecies(listOf(it))
                                }
                            }
                        }
                    }
                })

                jobs.addAll(vehicles.map { url ->
                    async {
                        if (vehicleDao.getVehicleByUrl(url) == null) {
                            runCatching {
                                api.loadVehicle(url).toDbModel().also {
                                    vehicleDao.insertVehicles(listOf(it))
                                }
                            }
                        }
                    }
                })

                jobs.addAll(starships.map { url ->
                    async {
                        if (starshipDao.getStarshipByUrl(url) == null) {
                            runCatching {
                                api.loadStarship(url).toDbModel().also {
                                    starshipDao.insertStarships(listOf(it))
                                }
                            }
                        }
                    }
                })

                jobs.awaitAll()
            }

        } catch (e: Exception) {
            throw e
        }

    }

    override fun searchCharacters(query: String): Flow<List<Character>> {
        return characterDao.searchCharacters(query).map { list ->
            list.map { it.toDomain() }
        }
    }
}