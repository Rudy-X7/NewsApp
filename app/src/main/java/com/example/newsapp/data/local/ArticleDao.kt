package com.example.newsapp.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.newsapp.data.model.FavoriteArticle

@Dao
interface ArticleDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(article: FavoriteArticle)

    @Delete
    suspend fun delete(article: FavoriteArticle)

    @Query("SELECT * FROM favorites")
    fun getAllFavorites(): LiveData<List<FavoriteArticle>>
}


