package com.example.gametracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.gametracker.databinding.FragmentOfertasBinding

// fragmento panbtalla ofertas
class OfertasFragment : Fragment() {
    // se crea el binding para el fragmento de ofertas
    private var _binding: FragmentOfertasBinding? = null
    private val binding get() = _binding!!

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

    // se ejecuta cuando la vista del fragmento va a ser destruida
    override fun onDestroyView() {
        super.onDestroyView()
        // establece a null el _binding para eviar fallos
        _binding = null
    }
}