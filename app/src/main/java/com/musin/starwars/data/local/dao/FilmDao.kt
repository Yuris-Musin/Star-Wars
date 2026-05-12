package com.musin.starwars.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.musin.starwars.data.local.model.FilmDbModel

@Dao
interface FilmDao {

    @Query("SELECT * FROM films WHERE url = :url LIMIT 1")
    suspend fun getFilmByUrl(url: String): FilmDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFilms(list: List<FilmDbModel>)
}