package com.example.projectbp2.data.remote

// Dinonaktifkan karena Retrofit dan API tidak lagi digunakan di aplikasi katalog.

/*
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    // Ganti "192.168.1.10" dengan alamat IP komputer Anda
    companion object {
        const val BASE_URL = "http://192.168.1.10/api_server/"
    }

    @FormUrlEncoded
    @POST("login.php")
    suspend fun login(
        @Field("email") email: String,
        @Field("password") pass: String
    ): Response<LoginResponse>

    @FormUrlEncoded
    @POST("register.php")
    suspend fun register(
        @Field("name") name: String,
        @Field("email") email: String,
        @Field("password") pass: String
    ): Response<RegisterResponse>

    @GET("get_products.php")
    suspend fun getProducts(): Response<ProductResponse>
}
*/
