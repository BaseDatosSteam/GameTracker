package com.example.gametracker.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// cliente singleton de retrofit para la conexion con la api
object RetrofitClient {
    private const val BASE_URL = "https://www.cheapshark.com/api/1.0/"

    // crea la instancia de la api solo cuando se usa por primera vez (lazy como en java)
    val api: ApiJuegos by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiJuegos::class.java)
    }
}
