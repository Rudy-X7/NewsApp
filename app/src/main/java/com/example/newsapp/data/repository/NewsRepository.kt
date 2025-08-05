package com.example.newsapp.data.repository


import com.example.newsapp.data.model.Article
import com.example.newsapp.data.network.RetrofitClient
import retrofit2.Response

class NewsRepository {

    suspend fun getTopHeadlines(apiKey: String): Response<List<Article>> {
        val response = RetrofitClient.api.getTopHeadlines(apiKey = apiKey)
        return if (response.isSuccessful && response.body() != null) {
            Response.success(response.body()!!.articles)
        } else {
            Response.error(response.code(), response.errorBody()!!)
        }
    }
}
