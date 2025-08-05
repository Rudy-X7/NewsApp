package com.example.newsapp.ui.view

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.newsapp.data.model.FavoriteArticle
import com.example.newsapp.databinding.ActivityFavoritesBinding
import com.example.newsapp.ui.viewmodel.FavoritesViewModel
import com.example.newsapp.ui.adapter.NewsAdapter

class FavoritesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoritesBinding
    private lateinit var adapter: NewsAdapter
    private val viewModel: FavoritesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = NewsAdapter()
        binding.favoritesRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.favoritesRecyclerView.adapter = adapter

        viewModel.favorites.observe(this) { list ->
            val articles = list.map {
                // Convert FavoriteArticle to Article to reuse adapter
                com.example.newsapp.data.model.Article(
                    title = it.title,
                    description = it.description,
                    content = null,
                    url = it.url,
                    urlToImage = it.urlToImage
                )
            }
            adapter.submitList(articles)
        }
    }
}


