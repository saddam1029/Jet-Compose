package com.example.jetcompose.News

import okhttp3.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query


// https://newsapi.org/v2/everything?q=bitcoin&apiKey=f48369ff244042c3a85c7d6af5c8378b
//sBUvIaCyQJZ6lO8zLwF4e8A8Ku0guJTiSoxPV9z6N1aVw2aYAQoE2Z6k

const val BASE_URL = "https://newsapi.org"
const val KEY = "f48369ff244042c3a85c7d6af5c8378b"

interface NewsInterface {
    @GET("/v2/everything?apiKey=$KEY")
    suspend fun getNews(@Query("q") q: String, @Query("page") page: Int,): retrofit2.Response<News>
}


object NewsService{

    fun getInstance():Retrofit{
        return Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(GsonConverterFactory.create()).build()
    }

}