package com.example.gametracker

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.gametracker.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {
    // se crea el binding con la clase generada
    private lateinit var binding: ActivityDashboardBinding
    private val viewModel: DashboardViewModel by viewModels()
    private var usuarioActivo: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // inicializacion
        binding = ActivityDashboardBinding.inflate(layoutInflater)

        // asignacion
        setContentView(binding.root)

        // poner el binding.root
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // recuperamos el usuario activo desde el intent
        usuarioActivo = intent.getStringExtra("EXTRA_USUARIO").orEmpty()
        binding.tvSaludoUsuario.text = "Hola, $usuarioActivo"

        // observamos el numero de juegos guardados en room
        viewModel.totalFavoritos.observe(this) { total ->
            val textoContador = if (total == 1) {
                "1 juego guardado en tu Wishlist"
            } else {
                "$total juegos guardados en tu Wishlist"
            }
            binding.tvContadorWishlist.text = textoContador
        }

        // navegacion al catalogo de ofertas
        binding.btnIrCatalogo.setOnClickListener {
            val intent = Intent(this, CatalogoActivity::class.java)
            intent.putExtra("EXTRA_USUARIO", usuarioActivo)
            startActivity(intent)
        }

        // navegacion a la wishlist local del usuario
        binding.btnIrWishlist.setOnClickListener {
            val intent = Intent(this, WishlistActivity::class.java)
            intent.putExtra("EXTRA_USUARIO", usuarioActivo)
            startActivity(intent)
        }

        // cerrar sesion y volver al login limpiando la pila
        binding.btnCerrarSesion.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        // actualizamos el contador cada vez que volvemos al dashboard
        if (usuarioActivo.isNotEmpty()) {
            viewModel.cargarContadorWishlist(usuarioActivo)
        }
    }
}