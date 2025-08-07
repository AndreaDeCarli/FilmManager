package com.example.filmmanager.data.repository

import com.example.filmmanager.data.database.CrossRef
import com.example.filmmanager.data.database.CrossRefDao
import com.example.filmmanager.data.database.Film
import com.example.filmmanager.data.database.FilmDao
import com.example.filmmanager.data.database.Genre
import com.example.filmmanager.data.database.GenreDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class FilmsRepository(
    private val filmsDao: FilmDao,
    private val genreDao: GenreDao,
    private val crossRefDao: CrossRefDao
) {

    val films: Flow<List<Film>> = filmsDao.getAll()

    val genres: Flow<List<Genre>> = genreDao.getAll()


    suspend fun addFilm(film: Film): Long{
        return filmsDao.upsert(film)
    }

    suspend fun deleteFilm(film: Film){
        filmsDao.delete(film)
        val crossrefs = crossRefDao.getAll().first().filter { it.filmId == film.filmId }
        for (cr in crossrefs){
            crossRefDao.delete(cr)
        }
    }

    suspend fun addGenre(genre: Genre){
        genreDao.upsert(genre)
    }

    suspend fun addCrossRef(genreId: Long, filmId: Long){
        crossRefDao.upsert(CrossRef(filmId, genreId))
    }

    suspend fun getGenresByFilm(film: Film): List<Genre>{
        return genreDao.getGenresByFilm(film.filmId).first()
    }

    suspend fun changeWatched(film: Film){
        filmsDao.upsert(film.copy(watched = !film.watched))
    }
}