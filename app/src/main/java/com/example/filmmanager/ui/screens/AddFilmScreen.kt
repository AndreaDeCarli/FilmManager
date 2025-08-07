package com.example.filmmanager.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.text.isDigitsOnly
import androidx.navigation.NavController
import com.example.filmmanager.data.database.Genre
import com.example.filmmanager.ui.viewmodels.AddFilmActions
import com.example.filmmanager.ui.viewmodels.AddFilmState

@Composable
fun AddFilmScreen(navController: NavController, state: AddFilmState, actions: AddFilmActions, onSubmit: () -> Unit, genres: List<Genre>) {

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (state.canSubmit){
                        onSubmit()
                    }
                }
            ) {
                Icon(Icons.Filled.Check, "")
            }
        }
    ) {
        innerPadding ->

        Column(modifier = Modifier
            .padding(10.dp)
            .fillMaxSize()
            .padding(innerPadding)) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Title") },
                value = state.title,
                onValueChange = actions::setName,
                singleLine = true,
                keyboardOptions = KeyboardOptions.Default.copy(
                    capitalization = KeyboardCapitalization.Words
                ),
            )
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Duration") },
                value = state.duration,
                onValueChange = { if (it.isDigitsOnly()) actions.setDuration(it) },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                ),
            )

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Year") },
                value = state.year,
                onValueChange = { if (it.isDigitsOnly()) actions.setYear(it) },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                ),
            )
            Row (
                modifier = Modifier
                    .selectable(selected = state.watched, onClick = {actions.setWatched(!state.watched)})
                    .padding(10.dp)
                    .height(40.dp)
                    .fillMaxWidth()
                ,
                verticalAlignment = Alignment.CenterVertically) {
                Text("Watched:", Modifier.padding(end = 15.dp))
                Switch(
                    checked = state.watched,
                    onCheckedChange = actions::setWatched
                )
            }

            LazyVerticalGrid(
                columns = GridCells.Adaptive(100.dp)
            ) {
                items(genres) {
                    FilterChip(
                        modifier = Modifier.padding(horizontal = 5.dp),
                        trailingIcon = { if (it in state.genres) Icon(Icons.Filled.Close, "") },
                        selected = it in state.genres,
                        onClick = { if (it in state.genres){
                            actions.popGenre(it)
                        }else{
                            actions.addGenre(it)
                        }
                        },
                        label = { Text(it.name, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                    )
                }
            }
        }
    }
}