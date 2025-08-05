package com.example.newsapp.ui.viewmodel

import androidx.lifecycle.*
import com.example.newsapp.data.model.Article
import com.example.newsapp.data.repository.NewsRepository
import kotlinx.coroutines.launch
import retrofit2.Response


class NewsViewModel : ViewModel() {

    private val repository = NewsRepository()
    private val _newsList = MutableLiveData<List<Article>>()
    val newsList: LiveData<List<Article>> = _newsList

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchNews(apiKey: String) {
        viewModelScope.launch {
            try {
                val response: Response<List<Article>> = repository.getTopHeadlines(apiKey)
                if (response.isSuccessful) {
                    _newsList.postValue(response.body())
                } else {
                    _error.postValue("API Error: ${response.code()}")
                }
            } catch (e: Exception) {
                _error.postValue("Network Error: ${e.message}")
            }
        }
    }
}
