package com.example.gametracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import coil.load
import com.example.gametracker.databinding.FragmentGeneralBinding

// fragmento pantalla general con portada titulo y precio minimo historico
class GeneralFragment : Fragment() {
    // se crea el binding para el fragmento general
    private var _binding: FragmentGeneralBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DetalleViewModel by activityViewModels()

    // se crea la interfaz del fragmento a partir del xml
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // inicializar binding
        _binding = FragmentGeneralBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // cargamos los datos iniciales recibidos en la actividad contenedora
        val intent = requireActivity().intent
        val titulo = intent.getStringExtra("EXTRA_TITULO").orEmpty()
        val imagen = intent.getStringExtra("EXTRA_IMAGEN").orEmpty()
        val precioOferta = intent.getStringExtra("EXTRA_PRECIO_OFERTA").orEmpty()

        binding.tvTituloDetalle.text = titulo
        binding.ivPortadaDetalle.load(imagen)
        binding.tvPrecioMinimoHistorico.text = "Precio mínimo histórico: $precioOferta €"

        // observamos la actualizacion del precio minimo historico desde la api
        viewModel.precioMinimo.observe(viewLifecycleOwner) { minimo ->
            if (minimo.isNotEmpty()) {
                binding.tvPrecioMinimoHistorico.text = "Precio mínimo histórico: $minimo €"
            }
        }
    }

    // se ejecuta cuando la vista del fragmento va a ser destruida
    override fun onDestroyView() {
        super.onDestroyView()
        // establece a null el _binding para evitar fallos
        _binding = null
    }
}