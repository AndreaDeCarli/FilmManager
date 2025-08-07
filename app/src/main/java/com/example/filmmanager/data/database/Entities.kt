package com.example.filmmanager.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Film(
    @PrimaryKey(autoGenerate = true)
    val filmId: Long = 0,

    @ColumnInfo
    val title: String,

    @ColumnInfo
    val year: Int,

    @ColumnInfo
    val duration: Int,

    @ColumnInfo
    val watched: Boolean
)

@Entity
data class Genre(
    @PrimaryKey(autoGenerate = true)
    val genreId: Long = 0,

    @ColumnInfo
    val name: String
)

@Entity(primaryKeys = ["filmId", "genreId"])
data class CrossRef(
    val filmId: Long,
    val genreId: Long
)


