package com.example.gametracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.gametracker.databinding.FragmentGestionBinding

// fragmento panbtalla gestion
class GestionFragment : Fragment() {
    // se crea el binding para el fragmento de gestion
    private var _binding: FragmentGestionBinding? = null
    private val binding get() = _binding!!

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

    // se ejecuta cuando la vista del fragmento va a ser destruida
    override fun onDestroyView() {
        super.onDestroyView()
        // establece a null el _binding para eviar fallos
        _binding = null
    }
}