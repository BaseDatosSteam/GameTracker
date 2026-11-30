package com.example.gametracker.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// videojuego favorito guardado por el usuario
@Entity(tableName = "tabla_favoritos")
data class JuegoFavorito(
    // TODO tener en cuenta el id autogenerado para no duplicidades
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioPropietario: String,
    val gameId: String,
    val titulo: String,
    val imagenUrl: String,
    val precioNormal: String,
    val precioOferta: String,
    val precioMinimoHistorico: String
)
