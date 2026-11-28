package com.example.gametracker.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// usuario registrado en la aplicacion
@Entity(tableName = "tabla_usuarios")
data class Usuario(
    @PrimaryKey val nombreUsuario: String
)
