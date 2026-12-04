package com.example.gametracker.network

import com.google.gson.annotations.SerializedName

// modelo de datos para la oferta de la api
data class OfertaApi(
    // conversion de los datros del json a las variables
    @SerializedName("dealID") val dealID: String,
    @SerializedName("title") val title: String,
    @SerializedName("salePrice") val salePrice: String,
    @SerializedName("normalPrice") val normalPrice: String,
    @SerializedName("savings") val savings: String,
    @SerializedName("thumb") val thumb: String,
    @SerializedName("gameID") val gameID: String,
    @SerializedName("storeID") val storeID: String
)
