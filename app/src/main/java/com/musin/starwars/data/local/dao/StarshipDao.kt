package com.musin.starwars.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.musin.starwars.data.local.model.StarshipDbModel

@Dao
interface StarshipDao {

    @Query("SELECT * FROM starships WHERE url = :url LIMIT 1")
    suspend fun getStarshipByUrl(url: String): StarshipDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStarships(list: List<StarshipDbModel>)
}