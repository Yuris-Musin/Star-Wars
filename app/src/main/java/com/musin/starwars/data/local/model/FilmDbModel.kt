package com.musin.starwars.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "films")
data class FilmDbModel(
    @PrimaryKey val id: Int,
    val title: String,
    val url: String
)