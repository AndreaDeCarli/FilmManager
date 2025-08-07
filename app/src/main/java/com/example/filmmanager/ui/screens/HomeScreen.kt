package com.example.filmmanager.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.filmmanager.data.database.Film
import com.example.filmmanager.data.database.Genre
import com.example.filmmanager.ui.NavRoute
import com.example.filmmanager.ui.composables.GenericAlertDialog
import com.example.filmmanager.ui.composables.MainBottomAppBar
import com.example.filmmanager.ui.composables.MainTopAppbar
import com.example.filmmanager.ui.viewmodels.SearchFilmActions
import com.example.filmmanager.ui.viewmodels.SearchFilmState
import kotlin.random.Random


@Composable
fun HomeScreen( navController: NavController,
                films :Map<Film, List<Genre>>,
                state: SearchFilmState,
                actions: SearchFilmActions,
                onDelete: (film: Film) -> Unit,
                onChange: (film: Film) -> Unit,
                genres: List<Genre>){

    var showSearch by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    var randomChosenFilm by remember { mutableStateOf(Film(title = "", year = 0, duration = 0, watched = false)) }

    val filmsFiltered = films.keys.filter { film ->
            state.text.toLowerCase(Locale.current) in film.title.toLowerCase(Locale.current)
            && film.duration <= state.duration
            && elaborateWatched(state.watched, film)
            && (state.genres.isEmpty() || state.genres.all { it in films[film]!! }) }

    BackHandler {
        if (showSearch){
            showSearch = false
        }
    }

    Scaffold(
        topBar = { MainTopAppbar(
            title = "Films: ${filmsFiltered.size}",
            showActions = true,
            onClickAction = { showSearch = !showSearch },
            onRandom = {
                if (filmsFiltered.isNotEmpty()){
                    randomChosenFilm = filmsFiltered[Random(System.currentTimeMillis()).nextInt(filmsFiltered.size)]
                    showDialog = true
                }
            }) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(NavRoute.AddFilm) }
            ) {
                Icon(Icons.Filled.Add, "")
            }
        },
        bottomBar = { MainBottomAppBar(navController, 1) }
    ){
        innerPadding ->

        if (showDialog){
            GenericAlertDialog(
                title = "${ randomChosenFilm.title.capitalize(Locale.current)} (${randomChosenFilm.year})",
                text = formatDuration(randomChosenFilm.duration),
                confirmText = "ok",
                confirmAction = { showDialog = false },
                onDismissRequest = { showDialog = false },
                icon = Icons.Filled.Refresh
            )
        }

        Column(modifier = Modifier
            .padding(innerPadding)) {

            if (showSearch){
                Column(modifier = Modifier
                    .padding(horizontal = 10.dp)
                    .fillMaxWidth()
                ) {
                    OutlinedTextField(
                        modifier = Modifier
                            .padding(10.dp)
                            .fillMaxWidth(),
                        label = { Text("Title") },
                        value = state.text,
                        onValueChange = actions::setName,
                        singleLine = true,
                        trailingIcon = {
                            if (state.text != ""){
                                IconButton(
                                    onClick = { actions.setName("") },
                                ) { Icon(Icons.Filled.Close, "close") }
                            }
                        }
                    )
                    Row(modifier = Modifier
                        .padding(vertical = 5.dp)
                        .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(formatDuration(state.duration), modifier = Modifier.weight(0.15F))
                        Slider(
                            value = state.duration.toFloat(),
                            onValueChange = { actions.setDuration(it.toInt()) },
                            valueRange = 0.0F..240.0F,
                            steps = 7,
                            modifier = Modifier.weight(0.85F)
                        )
                    }

                    SingleChoiceSegmentedButtonRow (modifier = Modifier.fillMaxWidth()) {
                        SegmentedButton(
                            selected = state.watched == 0,
                            onClick = { actions.setWatched(0) },
                            shape = SegmentedButtonDefaults.itemShape(0, 3),
                            label = { Text("Not Watched") }
                        )

                        SegmentedButton(
                            selected = state.watched == 1,
                            onClick = { actions.setWatched(1) },
                            shape = SegmentedButtonDefaults.itemShape(1, 3),
                            label = { Text("Watched") }
                        )

                        SegmentedButton(
                            selected = state.watched == 2,
                            onClick = { actions.setWatched(2) },
                            shape = SegmentedButtonDefaults.itemShape(2, 3),
                            label = { Text("Both") }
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
                                    actions.addGenre(it) }
                                },
                                label = { Text(
                                    it.name.capitalize(Locale.current), maxLines = 1, overflow = TextOverflow.Ellipsis) }
                            )
                        }
                    }
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                showSearch = false
                            }
                    ) { Icon(Icons.Filled.KeyboardArrowUp, "", Modifier.size(40.dp)) }
                }
            }

            LazyColumn(modifier = Modifier
                .padding(horizontal = 10.dp)) {
                items(filmsFiltered){

                    val colors: CardColors = when (it.watched){
                        true -> CardColors(
                            containerColor = MaterialTheme.colorScheme.inverseSurface,
                            contentColor = MaterialTheme.colorScheme.inverseOnSurface,
                            disabledContainerColor = MaterialTheme.colorScheme.inverseSurface,
                            disabledContentColor = MaterialTheme.colorScheme.inverseSurface
                        )
                        false -> CardColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                            disabledContainerColor = MaterialTheme.colorScheme.surface,
                            disabledContentColor = MaterialTheme.colorScheme.surface
                        )
                    }

                    Card(
                        colors = colors,
                        modifier = Modifier
                            .padding(vertical = 10.dp)
                            .height(120.dp)
                            .fillMaxWidth(),
                        border = if (!it.watched) BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary) else null
                    ) {
                        Row (
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                modifier = Modifier.weight(0.15F),
                                checked = it.watched,
                                onCheckedChange = {value -> onChange(it) }
                            )
                            Column (modifier = Modifier.weight(0.65F)) {

                                Text("${it.title} (${it.year})".capitalize(Locale.current),
                                    textDecoration = if (it.watched) TextDecoration.LineThrough else TextDecoration.None,
                                    fontSize = 20.sp)
                                Text(formatDuration(it.duration))

                                if (films[it] != null){
                                    Row(Modifier.fillMaxWidth()) {
                                        for (g in films[it]!!){
                                            Text(
                                                text = g.name.capitalize(Locale.current),
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier
                                                    .padding(3.dp)
                                                    .border(
                                                        1.dp,
                                                        if (it.watched) MaterialTheme.colorScheme.inverseOnSurface else MaterialTheme.colorScheme.tertiary,
                                                        RoundedCornerShape(10.dp)
                                                    )
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .background(if (it.watched) MaterialTheme.colorScheme.inverseSurface else MaterialTheme.colorScheme.secondary)
                                                    .padding(5.dp),
                                                color = if (it.watched) MaterialTheme.colorScheme.inverseOnSurface else MaterialTheme.colorScheme.onSecondary
                                            )
                                        }
                                    }
                                }


                            }
                            IconButton(
                                modifier = Modifier
                                    .weight(0.2F)
                                    .padding(15.dp),
                                onClick = { onDelete(it) },
                                colors = IconButtonDefaults.iconButtonColors()
                                    .copy(containerColor = MaterialTheme.colorScheme.secondary),
                            ) {
                                Icon(Icons.Filled.Delete, "delete")
                            }
                        }

                    }
                }
            }
        }
    }
}

fun formatDuration(minutes: Int): String{
    val mins = minutes%60
    val hour = (minutes - mins)/60
    val result = "${hour}h${mins}m"
    return result;
}

fun elaborateWatched(value: Int, film: Film): Boolean{
    if (value != 2){
        return if (value == 1){
            film.watched
        }else{
            !film.watched
        }
    }
    return true
}