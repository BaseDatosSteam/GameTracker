package com.example.gametracker.network

import retrofit2.http.GET
import retrofit2.http.Query

// interfaz de retrofit para las peticiones de juegos y ofertas
interface ApiJuegos {

    // peticion get al endpoint de la api para traer las ofertas
    @GET("deals")
    suspend fun obtenerOfertas(
        @Query("pageNumber") pageNumber: Int,
        @Query("pageSize") pageSize: Int = 20,
        @Query("title") title: String? = null
    ): List<OfertaApi>

    // peticion get para obtener el detalle y las ofertas por tienda de un juego
    @GET("games")
    suspend fun obtenerDetalleJuego(
        @Query("id") gameId: String
    ): JuegoDetalleApi

    // peticion get para descargar el listado de tiendas disponibles
    @GET("stores")
    suspend fun obtenerTiendas(): List<TiendaApi>
}