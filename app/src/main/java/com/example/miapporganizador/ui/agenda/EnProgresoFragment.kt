package com.example.miapporganizador.ui.agenda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.miapporganizador.databinding.FragmentEnProgresoBinding

class EnProgresoFragment : Fragment() {

    private var _binding: FragmentEnProgresoBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEnProgresoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textEnprogreso.text = "Tareas en Progreso\n\n• Desarrollo de app (60%)\n• Investigación de mercado\n• Diseño de interfaz"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}