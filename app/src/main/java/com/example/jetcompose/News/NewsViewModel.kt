package com.example.jetcompose.News

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class NewsViewModel():ViewModel() {
    private val newsRepository = NewsRepository()

    private val _article = MutableLiveData<List<Article>>()
    val articles: LiveData<List<Article>> = _article

    suspend fun fetchNews() {
        val response = newsRepository.fetchNews("bitcoin", 1)
        if (response.isSuccessful) {
            _article.postValue(response.body()?.articles)
        } else {
            Log.e("News", "Failed to fetch: ${response.errorBody()?.string()}")
        }
    }

}