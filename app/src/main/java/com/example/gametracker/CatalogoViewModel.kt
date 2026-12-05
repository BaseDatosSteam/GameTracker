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

    private val _mensajeError = MutableLiveData<String>()
    val mensajeError: LiveData<String> get() = _mensajeError

    fun cargarJuegos() {
        viewModelScope.launch {
            _cargando.value = true
            _errorRed.value = false
            try {
                // llamada a la api con retrofit
                val lista = RetrofitClient.api.obtenerOfertas(0)
                Log.d("CatalogoVM", "ofertas recibidas: ${lista.size}")
                _juegos.value = lista
            } catch (e: HttpException) {
                // leemos el cuerpo del error y la url exacta que rechazo el servidor
                val urlLlamada = e.response()?.raw()?.request?.url
                val detalleServidor = e.response()?.errorBody()?.string()
                Log.e("CatalogoVM", "error http ${e.code()} en $urlLlamada -> $detalleServidor", e)
                _mensajeError.value = "HTTP ${e.code()}: $detalleServidor"
                _juegos.value = emptyList()
                _errorRed.value = true
            } catch (e: Exception) {
                Log.e("CatalogoVM", "error al cargar ofertas", e)
                _mensajeError.value = "${e.javaClass.simpleName}: ${e.localizedMessage}"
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
