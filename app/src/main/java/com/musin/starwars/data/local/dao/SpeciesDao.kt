package com.musin.starwars.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.musin.starwars.data.local.model.SpeciesDbModel

@Dao
interface SpeciesDao {

    @Query("SELECT * FROM species WHERE url = :url LIMIT 1")
    suspend fun getSpeciesByUrl(url: String): SpeciesDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSpecies(list: List<SpeciesDbModel>)
}