package com.musin.starwars.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vehicles")
data class VehicleDbModel(
    @PrimaryKey val id: Int,
    val name: String,
    val url: String
)