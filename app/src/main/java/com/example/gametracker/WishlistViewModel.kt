package com.example.gametracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.gametracker.data.AppDatabase
import com.example.gametracker.model.JuegoFavorito
import kotlinx.coroutines.launch

// viewmodel para gestionar la lista de deseos local y el filtrado por usuario
class WishlistViewModel(application: Application) : AndroidViewModel(application) {
    private val juegoDao = AppDatabase.obtenerBaseDatos(application).juegoDao()

    private var listaCompleta: List<JuegoFavorito> = emptyList()
    private var filtroActual: String = ""

    private val _favoritos = MutableLiveData<List<JuegoFavorito>>()
    val favoritos: LiveData<List<JuegoFavorito>> get() = _favoritos

    // recupera de room los juegos guardados exclusivamente por el usuario activo
    fun cargarFavoritos(usuario: String) {
        viewModelScope.launch {
            listaCompleta = juegoDao.obtenerFavoritosPorUsuario(usuario)
            aplicarFiltro(filtroActual)
        }
    }

    // filtra en memoria los resultados locales segun el texto escrito
    fun aplicarFiltro(texto: String) {
        filtroActual = texto.trim()
        if (filtroActual.isEmpty()) {
            _favoritos.value = listaCompleta
        } else {
            _favoritos.value = listaCompleta.filter { juego ->
                juego.titulo.contains(filtroActual, ignoreCase = true)
            }
        }
    }

    // elimina un juego de room y refresca la lista del usuario
    fun eliminarFavorito(juego: JuegoFavorito, usuario: String) {
        viewModelScope.launch {
            juegoDao.eliminarJuego(juego.gameId, usuario)
            cargarFavoritos(usuario)
        }
    }
}