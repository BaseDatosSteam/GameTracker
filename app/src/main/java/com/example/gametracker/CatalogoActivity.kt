package com.example.gametracker

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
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

        // recuperamos el usuario activo desde el intent
        val usuarioActivo = intent.getStringExtra("EXTRA_USUARIO").orEmpty()

        // configuramos el recycler view y el adaptador
        adaptador = CatalogoAdapter { juego ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("EXTRA_USUARIO", usuarioActivo)
            intent.putExtra("EXTRA_GAME_ID", juego.gameID)
            intent.putExtra("EXTRA_TITULO", juego.title)
            intent.putExtra("EXTRA_IMAGEN", juego.thumb)
            intent.putExtra("EXTRA_PRECIO_NORMAL", juego.normalPrice)
            intent.putExtra("EXTRA_PRECIO_OFERTA", juego.salePrice)
            startActivity(intent)
        }
        binding.rvCatalogo.layoutManager = GridLayoutManager(this, 2)
        binding.rvCatalogo.adapter = adaptador

        // anadimos el listener de scroll para scroll infinito
        binding.rvCatalogo.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                val totalItemCount = binding.rvCatalogo.layoutManager?.itemCount ?: 0

                // si llegamos al final de la lista solicitamos la siguiente tanda
                val esFinalLista = dy > 0 && !binding.rvCatalogo.canScrollVertically(1) && totalItemCount > 0
                if (esFinalLista) {
                    val texto = binding.etBuscarCatalogo.text.toString().trim()
                    val filtro = texto.ifEmpty { null }
                    viewModel.cargarJuegos(reiniciar = false, busqueda = filtro)
                }
            }
        })

        // configuramos la accion de busqueda en el teclado
        binding.etBuscarCatalogo.setOnEditorActionListener { _, _, _ ->
            val texto = binding.etBuscarCatalogo.text.toString().trim()
            val filtro = texto.ifEmpty { null }
            viewModel.cargarJuegos(reiniciar = true, busqueda = filtro)
            true
        }

        // configuramos el observador de cambios de texto para vaciar busqueda
        binding.etBuscarCatalogo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val texto = s?.toString()?.trim().orEmpty()
                if (texto.isEmpty()) {
                    viewModel.cargarJuegos(reiniciar = true, busqueda = null)
                }
            }
        })

        // observamos los datos del viewModel
        viewModel.juegos.observe(this) { lista ->
            adaptador.actualizarLista(lista)
            val contadorTexto = "${lista.size} juegos"
            binding.tvContadorCatalogo.text = contadorTexto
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
            val texto = binding.etBuscarCatalogo.text.toString().trim()
            val filtro = texto.ifEmpty { null }
            viewModel.cargarJuegos(reiniciar = true, busqueda = filtro)
        }

        // configuramos el boton de volver
        binding.btnVolverInicio.setOnClickListener {
            finish()
        }

        // cargamos los juegos al iniciar la actividad
        viewModel.cargarJuegos(reiniciar = true, busqueda = null)
    }
}