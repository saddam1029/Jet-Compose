package com.example.jetcompose.Photo

import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

//sBUvIaCyQJZ6lO8zLwF4e8A8Ku0guJTiSoxPV9z6N1aVw2aYAQoE2Z6k
//https://api.pexels.com/v1/search?query=mountains&per_page=10

const val BASE_URL = "https://api.pexels.com"
const val KEY = "sBUvIaCyQJZ6lO8zLwF4e8A8Ku0guJTiSoxPV9z6N1aVw2aYAQoE2Z6k"

interface PhotoInterface {

    @GET("/v1/search")
    suspend fun getPhoto(
        @Query("query") query: String,
        @Query("per_page") per_page: Int
    ): Response<Photo>
}

object PhotoService{

     fun create():PhotoInterface{
        val client = OkHttpClient.Builder()
            .addInterceptor{ chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Authorization", KEY)
                    .build()
                chain.proceed(request)
            }
            .build()

        val retrofit = Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(GsonConverterFactory.create())
            .client(client).build()

        return retrofit.create(PhotoInterface::class.java)
    }
}

