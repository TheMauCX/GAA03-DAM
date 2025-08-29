package com.example.miapporganizador.ui.inicio

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.miapporganizador.databinding.FragmentInicioBinding

class InicioFragment : Fragment() {

    private var _binding: FragmentInicioBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInicioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Configurar el contenido de inicio
        binding.textWelcome.text = "¡Bienvenido a MiAppOrganizador!"
        binding.textDescription.text = "Organiza tus tareas de manera eficiente\n\n• Gestiona tus pendientes\n• Monitorea el progreso\n• Mantén un registro de tareas completadas"

        binding.cardStats.apply {
            setOnClickListener {
                // Navegar a estadísticas o mostrar más información
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}