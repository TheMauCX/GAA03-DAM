package com.example.miapporganizador.ui.agenda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.miapporganizador.databinding.FragmentPendientesBinding

class PendientesFragment : Fragment() {

    private var _binding: FragmentPendientesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPendientesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textPendientes.text = "Tareas Pendientes\n\n• Reunión con equipo\n• Revisar documentos\n• Preparar presentación"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}