package com.example.filmmanager.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.filmmanager.data.database.Genre
import com.example.filmmanager.data.repository.FilmsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SearchFilmState(
    val text: String = "",
    val duration: Int = 240,
    val year: Int = 0,
    val watched: Int = 0,
    val genres: Set<Genre> = emptySet()
)

interface SearchFilmActions {
    fun setName(name: String)
    fun setWatched(number: Int)
    fun setDuration(number: Int)
    fun setYear(number: Int)
    fun addGenre(genre: Genre)
    fun popGenre(genre: Genre)
}

class SearchViewModel() : ViewModel() {
    private val _state = MutableStateFlow(SearchFilmState())
    val state = _state.asStateFlow()

    val actions = object : SearchFilmActions {
        override fun setName(name: String) =
            _state.update { it.copy(text = name) }

        override fun setWatched(number: Int) =
            _state.update { it.copy(watched = number) }

        override fun setDuration(number: Int) =
            _state.update { it.copy(duration = number) }

        override fun setYear(number: Int) =
            _state.update { it.copy(year = number) }

        override fun addGenre(genre: Genre) =
            _state.update { it.copy(genres = it.genres.plus(genre)) }

        override fun popGenre(genre: Genre) =
            _state.update { it.copy(genres = it.genres.minus(genre)) }

    }
}