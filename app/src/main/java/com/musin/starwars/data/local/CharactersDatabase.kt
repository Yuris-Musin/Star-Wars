package com.musin.starwars.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.musin.starwars.data.local.dao.CharacterDao
import com.musin.starwars.data.local.dao.FilmDao
import com.musin.starwars.data.local.dao.HomeworldDao
import com.musin.starwars.data.local.dao.SpeciesDao
import com.musin.starwars.data.local.dao.StarshipDao
import com.musin.starwars.data.local.dao.VehicleDao
import com.musin.starwars.data.local.model.CharacterDbModel
import com.musin.starwars.data.local.model.FilmDbModel
import com.musin.starwars.data.local.model.HomeWorldDbModel
import com.musin.starwars.data.local.model.SpeciesDbModel
import com.musin.starwars.data.local.model.StarshipDbModel
import com.musin.starwars.data.local.model.VehicleDbModel

@Database(
    entities = [
        CharacterDbModel::class,
        HomeWorldDbModel::class,
        FilmDbModel::class,
        SpeciesDbModel::class,
        VehicleDbModel::class,
        StarshipDbModel::class
    ],
    version = 9,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class CharactersDatabase : RoomDatabase() {

    abstract fun characterDao(): CharacterDao
    abstract fun planetDao(): HomeworldDao
    abstract fun filmDao(): FilmDao
    abstract fun speciesDao(): SpeciesDao
    abstract fun vehicleDao(): VehicleDao
    abstract fun starshipDao(): StarshipDao
}