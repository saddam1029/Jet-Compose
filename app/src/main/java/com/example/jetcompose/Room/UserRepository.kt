package com.example.jetcompose.Room

import androidx.lifecycle.LiveData

class UserRepository(private val userDao: UserDao) {

    suspend fun insert(user: User) {
        userDao.insertUser(user)
    }

    suspend fun delete(user: User) {
        userDao.deleteUser(user)
    }

    fun getUser(): LiveData<List<User>> {
        return userDao.getUser()
    }
}