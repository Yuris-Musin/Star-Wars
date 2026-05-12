package com.musin.starwars.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.musin.starwars.data.local.model.VehicleDbModel

@Dao
interface VehicleDao {

    @Query("SELECT * FROM vehicles WHERE url = :url LIMIT 1")
    suspend fun getVehicleByUrl(url: String): VehicleDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicles(list: List<VehicleDbModel>)
}