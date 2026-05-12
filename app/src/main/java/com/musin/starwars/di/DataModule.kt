package com.musin.starwars.di

import android.content.Context
import androidx.room.Room
import com.musin.starwars.data.local.dao.CharacterDao
import com.musin.starwars.data.local.CharactersDatabase
import com.musin.starwars.data.local.dao.FilmDao
import com.musin.starwars.data.local.dao.HomeworldDao
import com.musin.starwars.data.local.dao.SpeciesDao
import com.musin.starwars.data.local.dao.StarshipDao
import com.musin.starwars.data.local.dao.VehicleDao
import com.musin.starwars.data.remote.CharactersApiService
import com.musin.starwars.data.repository.CharacterRepositoryImpl
import com.musin.starwars.domain.repository.CharactersRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Binds
    @Singleton
    fun bindCharactersRepository(impl: CharacterRepositoryImpl): CharactersRepository

    companion object {

        @Provides
        @Singleton
        fun provideJson(): Json {
            return Json {
                ignoreUnknownKeys = true
                coerceInputValues = true
            }
        }

        @Provides
        @Singleton
        fun provideConverterFactory(json: Json): Converter.Factory {
            return json.asConverterFactory("application/json".toMediaType())
        }

        @Provides
        @Singleton
        fun provideOkHttpClient(): OkHttpClient {
            return OkHttpClient.Builder()
                .connectTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
                .readTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
                .writeTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
                .addInterceptor(HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                })
                .build()
        }

        @Provides
        @Singleton
        fun provideRetrofit(
            converterFactory: Converter.Factory,
            okHttpClient: OkHttpClient
        ): Retrofit {
            return Retrofit.Builder()
                .baseUrl("https://swapi-api.hbtn.io/api/")
                .client(okHttpClient)
                .addConverterFactory(converterFactory)
                .build()
        }

        @Provides
        @Singleton
        fun provideApiService(retrofit: Retrofit): CharactersApiService {
            return retrofit.create(CharactersApiService::class.java)
        }

        @Provides
        @Singleton
        fun provideCharactersDataBase(@ApplicationContext context: Context): CharactersDatabase {
            return Room.databaseBuilder(
                context = context,
                klass = CharactersDatabase::class.java,
                name = "characters.db"
            ).fallbackToDestructiveMigration(true).build()
        }

        @Provides
        @Singleton
        fun provideCharacterDao(dataBase: CharactersDatabase): CharacterDao = dataBase.characterDao()

        @Provides
        @Singleton
        fun providePlanetDao(dataBase: CharactersDatabase): HomeworldDao = dataBase.planetDao()

        @Provides
        @Singleton
        fun provideFilmDao(dataBase: CharactersDatabase): FilmDao = dataBase.filmDao()

        @Provides
        @Singleton
        fun provideSpeciesDao(dataBase: CharactersDatabase): SpeciesDao = dataBase.speciesDao()

        @Provides
        @Singleton
        fun provideVehicleDao(dataBase: CharactersDatabase): VehicleDao = dataBase.vehicleDao()

        @Provides
        @Singleton
        fun provideStarshipDao(dataBase: CharactersDatabase): StarshipDao = dataBase.starshipDao()
    }
}