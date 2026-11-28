package com.example.gametracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.gametracker.model.JuegoFavorito

// dao para gestionar los videojuegos favoritos de cada usuario
@Dao
@JvmSuppressWildcards
interface JuegoDao {

    // metodo para guardar o actualizar un videojuego en la lista de favoritos
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarJuego(juego: JuegoFavorito)

    // metodo para eliminar un videojuego de los favoritos mediante id y  usuario
    @Query("DELETE FROM tabla_favoritos WHERE gameId = :gameId AND usuarioPropietario = :usuario")
    suspend fun eliminarJuego(gameId: String, usuario: String)

    // metodo para obtener la lista de juegos favoritos de un usuario especifico
    @Query("SELECT * FROM tabla_favoritos WHERE usuarioPropietario = :usuario")
    suspend fun obtenerFavoritosPorUsuario(usuario: String): List<JuegoFavorito>

    // metodo para contar cuantos juegos favoritos tiene guardados un usuario
    @Query("SELECT COUNT(*) FROM tabla_favoritos WHERE usuarioPropietario = :usuario")
    suspend fun contarFavoritosPorUsuario(usuario: String): Int

    // metodo para comprobar si un juego concreto ya esta guardado en los favoritos del usuario
    @Query("SELECT EXISTS(SELECT 1 FROM tabla_favoritos WHERE gameId = :gameId AND usuarioPropietario = :usuario)")
    suspend fun existeEnFavoritos(gameId: String, usuario: String): Boolean
}
