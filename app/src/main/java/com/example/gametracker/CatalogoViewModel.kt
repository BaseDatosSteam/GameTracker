package com.example.gametracker

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gametracker.network.OfertaApi
import com.example.gametracker.network.RetrofitClient
import kotlinx.coroutines.launch
import retrofit2.HttpException

class CatalogoViewModel : ViewModel() {
    private val _juegos = MutableLiveData<List<OfertaApi>>()
    val juegos: LiveData<List<OfertaApi>> get() = _juegos

    private val _cargando = MutableLiveData<Boolean>()
    val cargando: LiveData<Boolean> get() = _cargando

    private val _errorRed = MutableLiveData<Boolean>()
    val errorRed: LiveData<Boolean> get() = _errorRed

    private var paginaActual = 0
    private var cargandoPagina = false
    private var busquedaActual: String? = null

    fun cargarJuegos(reiniciar: Boolean = true, busqueda: String? = null) {
        // si ya esta cargando una pagina salimos para evitar llamadas duplicadas
        if (cargandoPagina) return

        if (reiniciar) {
            paginaActual = 0
            busquedaActual = busqueda
        }

        cargandoPagina = true
        if (paginaActual == 0) {
            _cargando.value = true
        }
        _errorRed.value = false

        viewModelScope.launch {
            try {
                // llamada a la api con retrofit
                val lista = RetrofitClient.api.obtenerOfertas(
                    pageNumber = paginaActual,
                    pageSize = 20,
                    title = busquedaActual,
                )
                Log.d("CatalogoVM", "ofertas recibidas pagina $paginaActual: ${lista.size}")

                val listaActual = if (reiniciar) {
                    mutableListOf()
                } else {
                    _juegos.value?.toMutableList() ?: mutableListOf()
                }

                if (reiniciar) {
                    listaActual.clear()
                }
                listaActual.addAll(lista)
                _juegos.value = listaActual

                if (lista.isNotEmpty()) {
                    paginaActual++
                }
            } catch (e: HttpException) {
                val urlLlamada = e.response()?.raw()?.request?.url
                val detalleServidor = e.response()?.errorBody()?.string()
                Log.e("CatalogoVM", "error http ${e.code()} en $urlLlamada -> $detalleServidor", e)
                if (paginaActual == 0) {
                    _juegos.value = emptyList()
                    _errorRed.value = true
                }
            } catch (e: Exception) {
                Log.e("CatalogoVM", "error al cargar ofertas", e)
                if (paginaActual == 0) {
                    _juegos.value = emptyList()
                    _errorRed.value = true
                }
            } finally {
                cargandoPagina = false
                _cargando.value = false
            }
        }
    }
}
