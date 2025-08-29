package com.example.miapporganizador.ui.configuracion

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.miapporganizador.databinding.FragmentConfigurationBinding
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.MaterialAutoCompleteTextView

class ConfigurationFragment : Fragment() {

    private var _binding: FragmentConfigurationBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentConfigurationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Configurar spinner de idiomas
        val idiomas = arrayOf("Español", "English", "Français", "Deutsch")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, idiomas)
        binding.spinnerIdioma.setAdapter(adapter)
        binding.spinnerIdioma.setText(idiomas[0], false)

        // Configurar switches y listeners
        binding.switchNotificaciones.setOnCheckedChangeListener { _, isChecked ->
            mostrarMensaje("Notificaciones ${if (isChecked) "activadas" else "desactivadas"}")
        }

        binding.switchTemaOscuro.setOnCheckedChangeListener { _, isChecked ->
            mostrarMensaje("Tema oscuro ${if (isChecked) "activado" else "desactivado"}")
        }

        binding.buttonGuardar.setOnClickListener {
            guardarConfiguraciones()
        }

        binding.buttonAcercaDe.setOnClickListener {
            mostrarAcercaDe()
        }
    }

    private fun guardarConfiguraciones() {
        val notificaciones = binding.switchNotificaciones.isChecked
        val temaOscuro = binding.switchTemaOscuro.isChecked
        val idioma = binding.spinnerIdioma.text.toString() // CORRECCIÓN AQUÍ

        mostrarMensaje("Configuraciones guardadas:\nNotificaciones: $notificaciones\nTema oscuro: $temaOscuro\nIdioma: $idioma")
    }

    private fun mostrarAcercaDe() {
        mostrarMensaje("MiAppOrganizador v1.0\nDesarrollado con ❤️ usando Material Design")
    }

    private fun mostrarMensaje(mensaje: String) {
        view?.let {
            Snackbar.make(it, mensaje, Snackbar.LENGTH_LONG).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}