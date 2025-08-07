package com.example.filmmanager

import android.content.Context
import androidx.room.Room
import com.example.filmmanager.data.database.FilmsDatabase
import com.example.filmmanager.data.repository.FilmsRepository
import com.example.filmmanager.ui.viewmodels.AddFilmViewModel
import com.example.filmmanager.ui.viewmodels.FilmsViewModel
import com.example.filmmanager.ui.viewmodels.GenresViewModel
import com.example.filmmanager.ui.viewmodels.SearchViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val appModule = module {

    single {
        Room.databaseBuilder(
            get(),
            FilmsDatabase::class.java,
            "films"
        ).fallbackToDestructiveMigration()
            .build()
    }

    single {
        FilmsRepository(
            get<FilmsDatabase>().filmDAO(),
            get<FilmsDatabase>().genreDAO(),
            get<FilmsDatabase>().crossRefDAO(),
        )
    }

    viewModel { FilmsViewModel(get()) }

    viewModel { GenresViewModel(get()) }

    viewModel { AddFilmViewModel() }

    viewModel { SearchViewModel() }
}