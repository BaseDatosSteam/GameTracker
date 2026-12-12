package com.example.gametracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.gametracker.data.AppDatabase
import com.example.gametracker.model.Usuario
import kotlinx.coroutines.launch

// viewmodel para gestionar la comprobacion y el registro de usuarios en room
class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val usuarioDao = AppDatabase.obtenerBaseDatos(application).usuarioDao()

    private val _usuarioExistente = MutableLiveData<String?>()
    val usuarioExistente: LiveData<String?> get() = _usuarioExistente

    private val _usuarioNoExiste = MutableLiveData<String?>()
    val usuarioNoExiste: LiveData<String?> get() = _usuarioNoExiste

    // consulta en la base de datos si el nombre introducido ya esta registrado
    fun verificarUsuario(nombre: String) {
        viewModelScope.launch {
            val usuario = usuarioDao.obtenerUsuario(nombre)
            if (usuario != null) {
                _usuarioExistente.value = usuario.nombreUsuario
            } else {
                _usuarioNoExiste.value = nombre
            }
        }
    }

    // inserta un nuevo perfil en room y notifica el acceso
    fun registrarUsuario(nombre: String) {
        viewModelScope.launch {
            usuarioDao.insertarUsuario(Usuario(nombreUsuario = nombre))
            _usuarioExistente.value = nombre
        }
    }

    // limpia los eventos de navegacion tras consumirlos
    fun limpiarEventos() {
        _usuarioExistente.value = null
        _usuarioNoExiste.value = null
    }
}