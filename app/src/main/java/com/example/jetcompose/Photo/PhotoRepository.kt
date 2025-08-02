package com.example.jetcompose.Photo

import retrofit2.Response
import retrofit2.http.Query

class PhotoRepository{

     private val photoAPi = PhotoService.create()

    suspend fun getPhoto(query: String, page: Int): Response<Photo>{
        return photoAPi.getPhoto(query,page)
    }
}