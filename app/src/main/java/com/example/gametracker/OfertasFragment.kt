package com.example.gametracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gametracker.databinding.FragmentOfertasBinding

// fragmento pantalla ofertas con comparativa de precios por tienda
class OfertasFragment : Fragment() {
    // se crea el binding para el fragmento de ofertas
    private var _binding: FragmentOfertasBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DetalleViewModel by activityViewModels()
    private lateinit var adaptador: OfertaAdapter

    // se crea la interfaz del fragmento a partir del xml
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // inicializar binding
        _binding = FragmentOfertasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // configuramos el recyclerview de tiendas
        adaptador = OfertaAdapter()
        binding.rvOfertas.layoutManager = LinearLayoutManager(requireContext())
        binding.rvOfertas.adapter = adaptador

        // observamos el listado de tiendas y ofertas descargado de la api
        viewModel.ofertasTiendas.observe(viewLifecycleOwner) { lista ->
            adaptador.actualizarLista(lista)
            binding.tvSubtituloOfertas.text = "Comparativa en ${lista.size} tiendas oficiales"
        }
    }

    // se ejecuta cuando la vista del fragmento va a ser destruida
    override fun onDestroyView() {
        super.onDestroyView()
        // establece a null el _binding para evitar fallos
        _binding = null
    }
}