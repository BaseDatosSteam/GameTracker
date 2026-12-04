package com.example.gametracker.network

import retrofit2.http.GET
import retrofit2.http.Query

// interfaz de retrofit para las peticiones de juegos y ofertas
interface ApiJuegos {

    // petición get al endpoint de la api para traer las ofertas
    // suspend permite  la llamada en segundo plano sin bloquear la app
    @GET("deals")
    suspend fun obtenerOfertas(
        @Query("pageNumber") pageNumber: Int,
        @Query("pageSize") pageSize: Int = 20,
        @Query("title") title: String? = null
    ): List<OfertaApi>
}
