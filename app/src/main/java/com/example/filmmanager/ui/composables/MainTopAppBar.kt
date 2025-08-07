package com.example.filmmanager.ui.composables

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopAppbar(title: String, showActions: Boolean, onClickAction: () -> Unit = {}, onRandom: () -> Unit = {}){
    TopAppBar(
        title = { Text(title) },
        modifier = Modifier,
        actions = {
            if (showActions) {
                Button(onClick = onRandom, colors = ButtonDefaults.buttonColors().copy(containerColor = MaterialTheme.colorScheme.inverseOnSurface)) {
                    Text("Random")
                }
                Button(onClick = onClickAction) {
                    Icon(Icons.Filled.Search, "search")
                }
            }
        },
        colors = TopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            scrolledContainerColor = MaterialTheme.colorScheme.primary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}