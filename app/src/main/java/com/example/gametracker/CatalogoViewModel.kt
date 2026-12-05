package com.example.gametracker

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gametracker.network.OfertaApi
import com.example.gametracker.network.RetrofitClient
import kotlinx.coroutines.launch

class CatalogoViewModel : ViewModel() {
    private val _juegos = MutableLiveData<List<OfertaApi>>()
    val juegos: LiveData<List<OfertaApi>> get() = _juegos

    private val _cargando = MutableLiveData<Boolean>()
    val cargando: LiveData<Boolean> get() = _cargando

    private val _errorRed = MutableLiveData<Boolean>()
    val errorRed: LiveData<Boolean> get() = _errorRed

    fun cargarJuegos() {
        viewModelScope.launch {
            _cargando.value = true
            _errorRed.value = false
            try {
                // llamada a la api con retrofit
                val lista = RetrofitClient.api.obtenerOfertas(0)
                _juegos.value = lista
            } catch (e: Exception) {
                // en caso de error de red devolvemos lista vacia y marcamos error
                _juegos.value = emptyList()
                _errorRed.value = true
            } finally {
                // finalizamos el estado de carga
                _cargando.value = false
            }
        }
    }
}
