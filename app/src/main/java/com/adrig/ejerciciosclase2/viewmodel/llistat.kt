package com.adrig.ejerciciosclase2.viewmodel

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.activityViewModels
import com.adrig.ejerciciosclase2.R
import com.adrig.ejerciciosclase2.databinding.FragmentLlistatBinding
import kotlin.getValue

class llistat : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    private val alumneList: AlumneList by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding = FragmentLlistatBinding.inflate(inflater)

        val tvAlumne = binding.textViewAlumneValue
        val tvCurs = binding.textViewCursValue
        val contenedor = binding.contenedorNotas

        val alumne : AlumneItem? = alumneList.obtenerAlumnoPorId(arguments?.getInt("idAlumne") ?: -1)

        // Rellenamos los textos superiores
        tvAlumne.text = alumne!!.alumne
        tvCurs.text = alumne.curso

        // Añadimos las notas
        alumne.modulos?.forEach { (modulo, nota) ->
            val tv = TextView(requireContext()).apply {
                text = "$modulo : $nota"
                textSize = 24f
                setPadding(0, 20, 0, 20)
            }
            contenedor.addView(tv)
        }

        return binding.root
    }
}