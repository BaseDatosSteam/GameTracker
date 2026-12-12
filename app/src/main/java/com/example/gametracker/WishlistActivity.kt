package com.example.gametracker

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gametracker.databinding.ActivityWishlistBinding

class WishlistActivity : AppCompatActivity() {
    // se crea el binding con la clase generada
    private lateinit var binding: ActivityWishlistBinding
    private val viewModel: WishlistViewModel by viewModels()
    private lateinit var adaptador: WishlistAdapter
    private var usuarioActivo: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // inicializacion
        binding = ActivityWishlistBinding.inflate(layoutInflater)

        // asignacion
        setContentView(binding.root)

        // poner el binding.root
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        usuarioActivo = intent.getStringExtra("EXTRA_USUARIO").orEmpty()

        // configuramos el adaptador con navegacion al detalle del juego
        adaptador = WishlistAdapter { juego ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("EXTRA_USUARIO", usuarioActivo)
            intent.putExtra("EXTRA_GAME_ID", juego.gameId)
            intent.putExtra("EXTRA_TITULO", juego.titulo)
            intent.putExtra("EXTRA_IMAGEN", juego.imagenUrl)
            intent.putExtra("EXTRA_PRECIO_NORMAL", juego.precioNormal)
            intent.putExtra("EXTRA_PRECIO_OFERTA", juego.precioOferta)
            startActivity(intent)
        }

        binding.rvWishlist.layoutManager = LinearLayoutManager(this)
        binding.rvWishlist.adapter = adaptador

        // configuramos el gesto swipe to delete en las celdas de la wishlist
        val swipeCallback = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val posicion = viewHolder.adapterPosition
                val juegoEliminado = adaptador.obtenerJuegoEnPosicion(posicion)
                viewModel.eliminarFavorito(juegoEliminado, usuarioActivo)
                Toast.makeText(
                    this@WishlistActivity,
                    "${juegoEliminado.titulo} eliminado de tu Wishlist",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        ItemTouchHelper(swipeCallback).attachToRecyclerView(binding.rvWishlist)

        // filtrado local en tiempo real al escribir en la barra de busqueda
        binding.etBuscarWishlist.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.aplicarFiltro(s?.toString().orEmpty())
            }
        })

        // observamos la lista de favoritos del usuario
        viewModel.favoritos.observe(this) { lista ->
            adaptador.actualizarLista(lista)
            binding.tvContadorListaWishlist.text = "${lista.size} juegos"

            if (lista.isEmpty()) {
                binding.rvWishlist.visibility = View.GONE
                binding.tvWishlistVacia.visibility = View.VISIBLE
            } else {
                binding.rvWishlist.visibility = View.VISIBLE
                binding.tvWishlistVacia.visibility = View.GONE
            }
        }

        // boton para ir al catalogo a buscar juegos nuevos
        binding.btnAnadirDesdeWishlist.setOnClickListener {
            val intent = Intent(this, CatalogoActivity::class.java)
            intent.putExtra("EXTRA_USUARIO", usuarioActivo)
            startActivity(intent)
        }

        // boton volver al dashboard
        binding.btnVolverInicioWishlist.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        if (usuarioActivo.isNotEmpty()) {
            viewModel.cargarFavoritos(usuarioActivo)
        }
    }
}