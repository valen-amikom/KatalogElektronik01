package com.example.projectbp2.data.remote

// Dinonaktifkan karena Retrofit dan API tidak lagi digunakan di aplikasi katalog.

/*
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    val api: ApiService by lazy {
        // Interceptor untuk logging
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLogging.Level.BODY // Log semua body request & response
        }

        // OkHttpClient dengan interceptor
        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        // Retrofit instance
        Retrofit.Builder()
            .baseUrl(ApiService.BASE_URL)
            .client(client) // Gunakan OkHttpClient yang sudah dikonfigurasi
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
*/
