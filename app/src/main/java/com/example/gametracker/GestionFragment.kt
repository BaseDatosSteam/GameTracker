package com.example.gametracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.gametracker.databinding.FragmentGestionBinding

// fragmento pantalla gestion para anadir o eliminar el juego de room
class GestionFragment : Fragment() {
    // se crea el binding para el fragmento de gestion
    private var _binding: FragmentGestionBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DetalleViewModel by activityViewModels()

    // se crea la interfaz del fragmento a partir del xml
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // inicializar binding
        _binding = FragmentGestionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // recuperamos los datos del juego y usuario desde la actividad contenedora
        val intent = requireActivity().intent
        val usuario = intent.getStringExtra("EXTRA_USUARIO").orEmpty()
        val gameId = intent.getStringExtra("EXTRA_GAME_ID").orEmpty()
        val titulo = intent.getStringExtra("EXTRA_TITULO").orEmpty()
        val imagen = intent.getStringExtra("EXTRA_IMAGEN").orEmpty()
        val precioNormal = intent.getStringExtra("EXTRA_PRECIO_NORMAL").orEmpty()
        val precioOferta = intent.getStringExtra("EXTRA_PRECIO_OFERTA").orEmpty()

        // observamos si el juego pertenece a la wishlist del usuario activo
        viewModel.esFavorito.observe(viewLifecycleOwner) { guardado ->
            if (guardado) {
                binding.tvEstadoGestion.text = "Este juego ya forma parte de tu lista de deseos personal."
                binding.btnGestionWishlist.text = "Eliminar de Wishlist"
                binding.btnGestionWishlist.setBackgroundResource(R.drawable.bg_button_danger)
            } else {
                binding.tvEstadoGestion.text = "Guarda este juego en tu lista personal para hacer seguimiento."
                binding.btnGestionWishlist.text = "Añadir a Wishlist"
                binding.btnGestionWishlist.setBackgroundResource(R.drawable.bg_button_gradient)
            }
        }

        // boton dinamico para guardar o borrar el juego en room
        binding.btnGestionWishlist.setOnClickListener {
            val estabaGuardado = viewModel.esFavorito.value == true
            viewModel.alternarFavorito(
                usuario = usuario,
                gameId = gameId,
                titulo = titulo,
                imagenUrl = imagen,
                precioNormal = precioNormal,
                precioOferta = precioOferta
            )
            val mensaje = if (estabaGuardado) {
                "Juego eliminado de tu Wishlist"
            } else {
                "Juego añadido a tu Wishlist"
            }
            Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
        }
    }

    // se ejecuta cuando la vista del fragmento va a ser destruida
    override fun onDestroyView() {
        super.onDestroyView()
        // establece a null el _binding para evitar fallos
        _binding = null
    }
}