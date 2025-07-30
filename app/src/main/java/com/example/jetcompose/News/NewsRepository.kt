package com.example.jetcompose.News

import okhttp3.Response

class NewsRepository {
    private val newsApi: NewsInterface = NewsService.getInstance().create(NewsInterface::class.java)

    suspend fun fetchNews(q: String, page: Int): retrofit2.Response<News> {
        return newsApi.getNews(q,page)
    }
}