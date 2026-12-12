package com.example.gametracker.network

import com.google.gson.annotations.SerializedName

// modelo de datos para identificar el nombre de cada tienda oficial
data class TiendaApi(
    @SerializedName("storeID") val storeID: String,
    @SerializedName("storeName") val storeName: String,
    @SerializedName("isActive") val isActive: Int
)