package com.example.gametracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.gametracker.model.Usuario

// dao para gestionar los usuarios en la base de datos
@Dao
@JvmSuppressWildcards
interface UsuarioDao {

    // metodo para insertar un nuevo usuario en la base de datos
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarUsuario(usuario: Usuario)

    // metodo para consultar un usuario por su nombre
    @Query("SELECT * FROM tabla_usuarios WHERE nombreUsuario = :nombre")
    suspend fun obtenerUsuario(nombre: String): Usuario?
}
