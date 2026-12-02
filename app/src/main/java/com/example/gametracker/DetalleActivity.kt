package com.example.gametracker

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.gametracker.databinding.ActivityDetalleBinding
import com.google.android.material.tabs.TabLayoutMediator

class DetalleActivity : AppCompatActivity() {
    // se crea el binding con la clase generada
    private lateinit var binding: ActivityDetalleBinding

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

        // configurar el adaptador del viewpager
        val adapter = DetallePagerAdapter(this)
        binding.viewPagerDetalle.adapter = adapter

        // conectar tablayout con viewpager
        TabLayoutMediator(binding.tabLayoutDetalle, binding.viewPagerDetalle) { tab, position ->
            // Asignacion del texto segun su posicion
            tab.text = when (position) {
                0 -> "General"
                1 -> "Ofertas"
                2 -> "Gestion"
                else -> ""
            }
        }.attach()

        // establecer evento click para cerrar detalle
        binding.btnCerrarDetalle.setOnClickListener {
            finish()
        }
    }
}