package com.example.filmmanager.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.filmmanager.ui.screens.AddFilmScreen
import com.example.filmmanager.ui.screens.GenresScreen
import com.example.filmmanager.ui.screens.HomeScreen
import com.example.filmmanager.ui.viewmodels.AddFilmViewModel
import com.example.filmmanager.ui.viewmodels.FilmsViewModel
import com.example.filmmanager.ui.viewmodels.GenresViewModel
import com.example.filmmanager.ui.viewmodels.SearchViewModel
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

sealed interface NavRoute {
    @Serializable data object HomeScreen: NavRoute
    @Serializable data object AddFilm: NavRoute
    @Serializable data object Genres: NavRoute
}

@Composable
fun FilmNavHost(navController: NavHostController){

    val filmsVm = koinViewModel<FilmsViewModel>()
    val filmsState by filmsVm.state.collectAsStateWithLifecycle()

    val genresVm = koinViewModel<GenresViewModel>()
    val genresState by genresVm.state.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = NavRoute.HomeScreen
    ) {
        composable<NavRoute.HomeScreen>{
            val searchVm = koinViewModel<SearchViewModel>()
            val searchState by searchVm.state.collectAsStateWithLifecycle()
            HomeScreen(navController,
                filmsState.films,
                searchState,
                searchVm.actions,
                { filmsVm.deleteFilm(it) },
                {filmsVm.changeWatched(it)},
                genresState.genres)
        }
        composable<NavRoute.AddFilm> {
            val addFilmVm = koinViewModel<AddFilmViewModel>()
            val addFilmState by addFilmVm.state.collectAsStateWithLifecycle()

            AddFilmScreen(navController = navController,
                state = addFilmState,
                actions = addFilmVm.actions,
                onSubmit = { navController.navigateUp()
                            filmsVm.addFilm(addFilmState.toFilm(), addFilmState.genres) },
                genres = genresState.genres)
        }
        composable<NavRoute.Genres> {
            GenresScreen(navController, { genresVm.addGenre(it) }, genresState.genres)
        }
    }
}