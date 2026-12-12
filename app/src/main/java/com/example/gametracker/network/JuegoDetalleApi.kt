package com.example.gametracker.network

import com.google.gson.annotations.SerializedName

// modelo de datos para la respuesta del detalle del videojuego en la api
data class JuegoDetalleApi(
    @SerializedName("info") val info: InfoJuegoApi,
    @SerializedName("cheapestPriceEver") val cheapestPriceEver: PrecioMinimoApi?,
    @SerializedName("deals") val deals: List<OfertaTiendaApi>
)

// informacion basica del videojuego
data class InfoJuegoApi(
    @SerializedName("title") val title: String,
    @SerializedName("thumb") val thumb: String
)

// registro del precio minimo historico
data class PrecioMinimoApi(
    @SerializedName("price") val price: String,
    @SerializedName("date") val date: Long
)

// oferta individual del videojuego en una tienda concreta
data class OfertaTiendaApi(
    @SerializedName("storeID") val storeID: String,
    @SerializedName("dealID") val dealID: String,
    @SerializedName("price") val price: String,
    @SerializedName("retailPrice") val retailPrice: String,
    @SerializedName("savings") val savings: String
)