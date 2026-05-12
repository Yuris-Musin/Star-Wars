package com.musin.starwars.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.musin.starwars.data.local.model.HomeWorldDbModel

@Dao
interface HomeworldDao {

    @Query("SELECT * FROM homeworlds WHERE url = :url LIMIT 1")
    suspend fun getPlanetByUrl(url: String): HomeWorldDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlanets(list: List<HomeWorldDbModel>)
}