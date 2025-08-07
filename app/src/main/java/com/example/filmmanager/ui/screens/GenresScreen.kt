package com.example.filmmanager.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.filmmanager.data.database.Genre
import com.example.filmmanager.ui.composables.MainBottomAppBar
import com.example.filmmanager.ui.composables.MainTopAppbar

@Composable
fun GenresScreen(navController: NavController, onAdd: (genre: Genre) -> Unit, genres: List<Genre>){

    var genreName by remember { mutableStateOf("") }

    Scaffold(
        topBar = { MainTopAppbar("Genres", false) },
        bottomBar = { MainBottomAppBar(navController, 2) }
    ) {
        innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            OutlinedTextField(
                modifier = Modifier.padding(10.dp).fillMaxWidth(),
                value = genreName,
                onValueChange = { genreName = it },
                trailingIcon = {
                    IconButton(
                        onClick = { if (genreName != "") {
                            onAdd(Genre(name = genreName))
                            genreName = ""}
                        }
                    ) {
                        Icon(Icons.Filled.Add, "add")
                    }
                }
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(3)
            ) {
                items(genres) {
                    Card(modifier = Modifier.padding(10.dp).border(2.dp, MaterialTheme.colorScheme.surface, CardDefaults.shape).size(100.dp, 40.dp)) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center) {
                            Text(it.name.capitalize(Locale.current))
                        }
                    }
                }
            }
        }
    }
}