package com.example.gametracker

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.gametracker.data.AppDatabase
import com.example.gametracker.model.JuegoFavorito
import com.example.gametracker.network.JuegoDetalleApi
import com.example.gametracker.network.OfertaTiendaApi
import com.example.gametracker.network.RetrofitClient
import kotlinx.coroutines.launch

// modelo auxiliar para mostrar cada oferta con el nombre real de la tienda
data class OfertaConNombreTienda(
    val nombreTienda: String,
    val precioOferta: String,
    val descuentoPorcentaje: Int
)

// viewmodel compartido entre las tres pestanas de detalle del videojuego
class DetalleViewModel(application: Application) : AndroidViewModel(application) {
    private val juegoDao = AppDatabase.obtenerBaseDatos(application).juegoDao()

    private val _detalleJuego = MutableLiveData<JuegoDetalleApi?>()
    val detalleJuego: LiveData<JuegoDetalleApi?> get() = _detalleJuego

    private val _ofertasTiendas = MutableLiveData<List<OfertaConNombreTienda>>()
    val ofertasTiendas: LiveData<List<OfertaConNombreTienda>> get() = _ofertasTiendas

    private val _esFavorito = MutableLiveData<Boolean>()
    val esFavorito: LiveData<Boolean> get() = _esFavorito

    private val _precioMinimo = MutableLiveData<String>()
    val precioMinimo: LiveData<String> get() = _precioMinimo

    // descarga los datos detallados del juego y las tiendas desde la api
    fun cargarDetalleDesdeApi(gameId: String, precioRespaldo: String) {
        _precioMinimo.value = precioRespaldo
        viewModelScope.launch {
            try {
                val detalle = RetrofitClient.api.obtenerDetalleJuego(gameId)
                val tiendas = RetrofitClient.api.obtenerTiendas()
                val mapaTiendas = tiendas.associate { it.storeID to it.storeName }

                _detalleJuego.value = detalle
                val minimo = detalle.cheapestPriceEver?.price
                if (!minimo.isNullOrEmpty()) {
                    _precioMinimo.value = minimo
                }

                val listaFormateada = detalle.deals.map { oferta: OfertaTiendaApi ->
                    val nombre = mapaTiendas[oferta.storeID] ?: "Tienda #${oferta.storeID}"
                    val ahorro = oferta.savings.toDoubleOrNull()?.toInt() ?: 0
                    OfertaConNombreTienda(
                        nombreTienda = nombre,
                        precioOferta = oferta.price,
                        descuentoPorcentaje = ahorro
                    )
                }
                _ofertasTiendas.value = listaFormateada
            } catch (e: Exception) {
                Log.e("DetalleVM", "error al cargar detalle del juego", e)
                _ofertasTiendas.value = emptyList()
            }
        }
    }

    // comprueba en room si el juego pertenece a la wishlist del usuario activo
    fun comprobarFavorito(gameId: String, usuario: String) {
        viewModelScope.launch {
            _esFavorito.value = juegoDao.existeEnFavoritos(gameId, usuario)
        }
    }

    // guarda o elimina el juego en room segun su estado actual
    fun alternarFavorito(
        usuario: String,
        gameId: String,
        titulo: String,
        imagenUrl: String,
        precioNormal: String,
        precioOferta: String
    ) {
        viewModelScope.launch {
            val yaExiste = juegoDao.existeEnFavoritos(gameId, usuario)
            if (yaExiste) {
                juegoDao.eliminarJuego(gameId, usuario)
                _esFavorito.value = false
            } else {
                val nuevoFavorito = JuegoFavorito(
                    usuarioPropietario = usuario,
                    gameId = gameId,
                    titulo = titulo,
                    imagenUrl = imagenUrl,
                    precioNormal = precioNormal,
                    precioOferta = precioOferta,
                    precioMinimoHistorico = _precioMinimo.value ?: precioOferta
                )
                juegoDao.guardarJuego(nuevoFavorito)
                _esFavorito.value = true
            }
        }
    }
}