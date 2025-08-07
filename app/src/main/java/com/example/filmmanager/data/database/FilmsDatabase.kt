package com.example.filmmanager.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Film::class, Genre::class, CrossRef::class], version = 2)
abstract class FilmsDatabase: RoomDatabase() {
    abstract fun filmDAO(): FilmDao
    abstract fun genreDAO(): GenreDao
    abstract fun crossRefDAO(): CrossRefDao
}