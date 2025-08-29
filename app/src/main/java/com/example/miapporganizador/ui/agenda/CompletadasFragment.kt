package com.example.miapporganizador.ui.agenda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.miapporganizador.databinding.FragmentCompletadasBinding

class CompletadasFragment : Fragment() {

    private var _binding: FragmentCompletadasBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCompletadasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textCompletadas.text = "Tareas Completadas\n\n• Revisión de requisitos\n• Planificación del proyecto\n• Contratación de equipo"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}