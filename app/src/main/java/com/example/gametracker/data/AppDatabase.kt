package com.example.gametracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.gametracker.model.JuegoFavorito
import com.example.gametracker.model.Usuario

// base de datos que  gestiona las tablas locales
@Database(entities = [Usuario::class, JuegoFavorito::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao

    abstract fun juegoDao(): JuegoDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun obtenerBaseDatos(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "juegos_database"
                ).build()
                INSTANCE = instancia
                instancia
            }
        }
    }
}
