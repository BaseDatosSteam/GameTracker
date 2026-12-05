package com.example.gametracker

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.gametracker.databinding.ActivityCatalogoBinding

class CatalogoActivity : AppCompatActivity() {
    // se crea el binding con la clase generada
    private lateinit var binding: ActivityCatalogoBinding
    private val viewModel: CatalogoViewModel by viewModels()
    private lateinit var adaptador: CatalogoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // inicializacion
        binding = ActivityCatalogoBinding.inflate(layoutInflater)

        // asignacion
        setContentView(binding.root)

        // poner el binding root
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // configuramos el recycler view y el adaptador
        adaptador = CatalogoAdapter()
        binding.rvCatalogo.layoutManager = GridLayoutManager(this, 2)
        binding.rvCatalogo.adapter = adaptador

        // observamos los datos del viewModel
        viewModel.juegos.observe(this) { lista ->
            adaptador.actualizarLista(lista)
            binding.tvContadorCatalogo.text = "${lista.size} juegos"
        }

        // observamos el estado de carga
        viewModel.cargando.observe(this) { cargando ->
            if (cargando) {
                binding.progressCatalogo.visibility = View.VISIBLE
            } else {
                binding.progressCatalogo.visibility = View.GONE
            }
        }

        // observamos el error de red
        viewModel.errorRed.observe(this) { hayError ->
            if (hayError) {
                binding.layoutErrorCatalogo.visibility = View.VISIBLE
            } else {
                binding.layoutErrorCatalogo.visibility = View.GONE
            }
        }

        // configuramos el boton de reintentar
        binding.btnReintentarCatalogo.setOnClickListener {
            viewModel.cargarJuegos()
        }

        // configuramos el boton de volver
        binding.btnVolverInicio.setOnClickListener {
            finish()
        }

        // cargamos los juegos al iniciar la actividad
        viewModel.cargarJuegos()
    }
}
