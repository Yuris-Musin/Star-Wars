package com.musin.starwars.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [CharacterDbModel::class],
    version = 7,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class CharactersDatabase: RoomDatabase() {

    abstract fun characterDao(): CharacterDao
}