package com.example.gametracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.gametracker.data.AppDatabase
import kotlinx.coroutines.launch

// viewmodel para consultar el resumen de juegos guardados del usuario activo
class DashboardViewModel(application: Application) : AndroidViewModel(application) {
    private val juegoDao = AppDatabase.obtenerBaseDatos(application).juegoDao()

    private val _totalFavoritos = MutableLiveData<Int>()
    val totalFavoritos: LiveData<Int> get() = _totalFavoritos

    // consulta asincrona en room para contar los juegos de la wishlist del usuario
    fun cargarContadorWishlist(usuario: String) {
        viewModelScope.launch {
            val cantidad = juegoDao.contarFavoritosPorUsuario(usuario)
            _totalFavoritos.value = cantidad
        }
    }
}