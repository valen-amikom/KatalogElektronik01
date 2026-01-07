package com.example.projectbp2.data

// Fitur login dan file ini dinonaktifkan sesuai permintaan untuk menyederhanakan aplikasi menjadi katalog.

/*
import android.app.Application
import com.example.projectbp2.data.dao.UserDao
import com.example.projectbp2.data.entity.UserEntity
import com.example.projectbp2.data.remote.ApiClient
import com.example.projectbp2.data.remote.LoginResponse
import com.example.projectbp2.data.remote.RegisterResponse
import retrofit2.Response

class AuthRepository(application: Application) {

    private val userDao: UserDao
    private val apiService = ApiClient.api

    init {
        val db = AppDatabase.getDatabase(application)
        userDao = db.userDao()
    }

    suspend fun login(email: String, pass: String): Response<LoginResponse> {
        return apiService.login(email, pass)
    }

    suspend fun register(name: String, email: String, pass: String): Response<RegisterResponse> {
        return apiService.register(name, email, pass)
    }
}
*/
