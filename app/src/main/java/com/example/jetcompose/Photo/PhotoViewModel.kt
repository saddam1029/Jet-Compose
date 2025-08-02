package com.example.jetcompose.Photo

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PhotoViewModel():ViewModel() {

    private val photoRepository = PhotoRepository()

    private val _photo = MutableLiveData<List<PhotoX>>()
    val photo: LiveData<List<PhotoX>> = _photo

    suspend fun fetchPhoto(){
        val response = photoRepository.getPhoto("mountains",10)
        if (response.isSuccessful){
            _photo.postValue(response.body()?.photos)
        }
        else{
            Log.e("Photo","Fail to get Photo ${response.errorBody()?.string()}")
        }
    }
}