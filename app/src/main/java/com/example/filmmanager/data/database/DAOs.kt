package com.example.filmmanager.data.database

import android.database.sqlite.SQLiteQuery
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface FilmDao{
    @Query("SELECT * from Film")
    fun getAll(): Flow<List<Film>>

    @Upsert
    suspend fun upsert(film: Film): Long

    @Delete
    suspend fun delete(film: Film)
}


@Dao
interface GenreDao{
    @Query("SELECT * from Genre")
    fun getAll(): Flow<List<Genre>>

    @Upsert
    suspend fun upsert(genre: Genre)

    @Delete
    suspend fun delete(genre: Genre)

    @Query("SELECT * from genre JOIN crossref ON genre.genreId = crossref.genreId WHERE filmId = :id ORDER BY genre.name")
    fun getGenresByFilm(id: Long): Flow<List<Genre>>
}

@Dao
interface CrossRefDao{
    @Query("SELECT * from CrossRef")
    fun getAll(): Flow<List<CrossRef>>

    @Upsert
    suspend fun upsert(crossRef: CrossRef)

    @Delete
    suspend fun delete(crossRef: CrossRef)
}