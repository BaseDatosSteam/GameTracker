package com.example.gametracker

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.gametracker.databinding.ActivityDetalleBinding
import com.google.android.material.tabs.TabLayoutMediator

class DetalleActivity : AppCompatActivity() {
    // se crea el binding con la clase generada
    private lateinit var binding: ActivityDetalleBinding
    private val viewModel: DetalleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // inicializacion
        binding = ActivityDetalleBinding.inflate(layoutInflater)

        // asignacion
        setContentView(binding.root)

        // poner el binding root
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // recuperamos los datos del juego y usuario recibidos por intent
        val usuarioActivo = intent.getStringExtra("EXTRA_USUARIO").orEmpty()
        val gameId = intent.getStringExtra("EXTRA_GAME_ID").orEmpty()
        val precioOferta = intent.getStringExtra("EXTRA_PRECIO_OFERTA").orEmpty()

        // iniciamos la carga desde api y room en el viewmodel compartido
        if (gameId.isNotEmpty()) {
            viewModel.cargarDetalleDesdeApi(gameId, precioOferta)
            if (usuarioActivo.isNotEmpty()) {
                viewModel.comprobarFavorito(gameId, usuarioActivo)
            }
        }

        // configurar el adaptador del viewpager
        val adapter = DetallePagerAdapter(this)
        binding.viewPagerDetalle.adapter = adapter

        // conectar tablayout con viewpager
        TabLayoutMediator(binding.tabLayoutDetalle, binding.viewPagerDetalle) { tab, position ->
            tab.text = when (position) {
                0 -> "General"
                1 -> "Ofertas"
                2 -> "Gestión"
                else -> ""
            }
        }.attach()

        // establecer evento click para cerrar detalle
        binding.btnCerrarDetalle.setOnClickListener {
            finish()
        }
    }
}