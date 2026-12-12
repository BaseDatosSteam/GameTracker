package com.example.gametracker

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.gametracker.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    // se crea el binding con la clase generada
    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // inicializacion
        binding = ActivityLoginBinding.inflate(layoutInflater)

        // asignacion
        setContentView(binding.root)

        // poner el binding.root
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // observamos si el usuario ya existe para navegar al dashboard
        viewModel.usuarioExistente.observe(this) { nombreUsuario ->
            if (!nombreUsuario.isNullOrEmpty()) {
                viewModel.limpiarEventos()
                irADashboard(nombreUsuario)
            }
        }

        // observamos si el usuario no existe para pedir confirmacion de registro
        viewModel.usuarioNoExiste.observe(this) { nombreNuevo ->
            if (!nombreNuevo.isNullOrEmpty()) {
                viewModel.limpiarEventos()
                mostrarDialogoRegistro(nombreNuevo)
            }
        }

        // configuramos el boton de acceso
        binding.btnLogin.setOnClickListener {
            val nombre = binding.etUsername.text.toString().trim()
            if (nombre.isEmpty()) {
                Toast.makeText(this, "Introduce un nombre de usuario", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.verificarUsuario(nombre)
            }
        }
    }

    // muestra un dialogo emergente para confirmar la creacion del nuevo perfil
    private fun mostrarDialogoRegistro(nombre: String) {
        AlertDialog.Builder(this)
            .setTitle("Crear nuevo perfil")
            .setMessage("El usuario \"$nombre\" no existe. ¿Quieres crear este perfil y acceder?")
            .setPositiveButton("Crear y entrar") { _, _ ->
                viewModel.registrarUsuario(nombre)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    // navega al menu principal pasando el identificador del usuario activo
    private fun irADashboard(nombreUsuario: String) {
        val intent = Intent(this, DashboardActivity::class.java)
        intent.putExtra("EXTRA_USUARIO", nombreUsuario)
        startActivity(intent)
        finish()
    }
}