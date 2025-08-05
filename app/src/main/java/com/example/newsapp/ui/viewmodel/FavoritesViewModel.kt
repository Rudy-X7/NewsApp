package com.example.newsapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.newsapp.data.local.AppDatabase
import com.example.newsapp.data.model.FavoriteArticle
import com.example.newsapp.data.repository.RoomRepository
import kotlinx.coroutines.launch

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).articleDao()
    private val repository = RoomRepository(dao)

    val favorites: LiveData<List<FavoriteArticle>> = repository.allFavorites

    fun addFavorite(article: FavoriteArticle) {
        viewModelScope.launch {
            repository.addToFavorites(article)
        }
    }

    fun removeFavorite(article: FavoriteArticle) {
        viewModelScope.launch {
            repository.removeFromFavorites(article)
        }
    }
}


