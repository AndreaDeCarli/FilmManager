package com.example.filmmanager.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.filmmanager.data.database.Film
import com.example.filmmanager.data.database.Genre
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AddFilmState(
    val title: String = "",
    val duration: String = "",
    val year: String = "",
    val watched: Boolean = false,
    val genres: Set<Genre> = emptySet()

) {
    val canSubmit get() = title.isNotBlank() && duration.isNotBlank() && year.isNotBlank()

    fun toFilm() = Film(
        title = title,
        duration = duration.toInt(),
        year = year.toInt(),
        watched = watched,
    )
}

interface AddFilmActions {
    fun setName(name: String)
    fun setWatched(watched: Boolean)
    fun setDuration(duration: String)
    fun setYear(year: String)
    fun addGenre(genre: Genre)
    fun popGenre(genre: Genre)
}

class AddFilmViewModel : ViewModel() {
    private val _state = MutableStateFlow(AddFilmState())
    val state = _state.asStateFlow()

    val actions = object : AddFilmActions {
        override fun setName(name: String) =
            _state.update { it.copy(title = name) }

        override fun setWatched(watched: Boolean) =
            _state.update { it.copy(watched = watched) }

        override fun setDuration(duration: String) =
            _state.update { it.copy(duration = duration) }

        override fun setYear(year: String) =
            _state.update { it.copy(year = year) }

        override fun addGenre(genre: Genre) =
            _state.update { it.copy(genres = it.genres.plus(genre)) }

        override fun popGenre(genre: Genre) =
            _state.update { it.copy(genres = it.genres.minus(genre)) }
    }
}