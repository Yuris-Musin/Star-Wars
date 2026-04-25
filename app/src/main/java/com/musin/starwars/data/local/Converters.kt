package com.musin.starwars.data.local

import androidx.room.TypeConverter

class Converters {
    private val separator = ","

    @TypeConverter
    fun fromStringList(list: List<String>): String {
        return list.joinToString(separator)
    }

    @TypeConverter
    fun toStringList(data: String): List<String> {
        // Возвращаем пустой список, если строка пустая, чтобы избежать [""]
        return if (data.isEmpty()) emptyList() else data.split(separator)
    }
}