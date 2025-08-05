package com.example.newsapp.data.repository

import androidx.lifecycle.LiveData
import com.example.newsapp.data.local.ArticleDao
import com.example.newsapp.data.model.FavoriteArticle

class RoomRepository(private val dao: ArticleDao) {

    val allFavorites: LiveData<List<FavoriteArticle>> = dao.getAllFavorites()

    suspend fun addToFavorites(article: FavoriteArticle) {
        dao.insert(article)
    }

    suspend fun removeFromFavorites(article: FavoriteArticle) {
        dao.delete(article)
    }
}


