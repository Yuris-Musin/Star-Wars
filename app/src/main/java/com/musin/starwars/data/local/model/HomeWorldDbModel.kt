package com.musin.starwars.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "homeworlds")
data class HomeWorldDbModel(
    @PrimaryKey val id: Int,
    val name: String,
    val url: String
)