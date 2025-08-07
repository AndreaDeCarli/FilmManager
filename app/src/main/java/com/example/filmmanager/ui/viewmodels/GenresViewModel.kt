package com.example.filmmanager.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.filmmanager.data.database.Genre
import com.example.filmmanager.data.repository.FilmsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class GenresState(val genres: List<Genre>)

class GenresViewModel(
    private val repository: FilmsRepository
) : ViewModel() {
    val state = repository.genres.map { GenresState(genres = it) }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = GenresState(emptyList())
    )

    fun addGenre(genre: Genre) = viewModelScope.launch{
        repository.addGenre(genre)
    }


}