package com.example.filmmanager.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.filmmanager.data.database.Film
import com.example.filmmanager.data.database.Genre
import com.example.filmmanager.data.repository.FilmsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FilmsState(val films: Map<Film, List<Genre>>)

class FilmsViewModel(
    private val repository: FilmsRepository
) : ViewModel() {
    val state = repository.films.map { FilmsState(films = it.associateWith { film -> repository.getGenresByFilm(film) }) }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = FilmsState(emptyMap())
    )

    fun addFilm(film: Film, genres: Set<Genre>) = viewModelScope.launch{
        val id = repository.addFilm(film)
        for (genre in genres){
            repository.addCrossRef(genre.genreId, id)
        }
    }

    fun deleteFilm(film: Film) = viewModelScope.launch {
        repository.deleteFilm(film)
    }

    fun addCrossRef(genre: Genre, film: Film) = viewModelScope.launch {
        repository.addCrossRef(genre.genreId, film.filmId)
    }

    fun changeWatched(film: Film) = viewModelScope.launch {
        repository.changeWatched(film)
    }

}