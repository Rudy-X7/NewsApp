package com.example.newsapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteArticle(
    @PrimaryKey val url: String,
    val title: String,
    val description: String?,
    val urlToImage: String?
)