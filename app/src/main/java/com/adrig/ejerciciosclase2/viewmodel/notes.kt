package com.adrig.ejerciciosclase2.viewmodel

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.adrig.ejerciciosclase2.R
import com.adrig.ejerciciosclase2.databinding.FragmentAlumneBinding
import com.adrig.ejerciciosclase2.databinding.FragmentNotesBinding
import kotlin.getValue


class notes : Fragment() {
    private val alumneList: AlumneList by activityViewModels()


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val binding = FragmentNotesBinding.inflate(inflater)
        // Inflate the layout for this fragment

        val alumne : AlumneItem? = alumneList.obtenerAlumnoPorId(arguments?.getInt("idAlumne") ?: -1)


        binding.alumne.text = alumne!!.alumne
        binding.curs.text = alumne.curso

        binding.buttonAnadir.setOnClickListener {
            val inputModul = binding.editTextModul.text.toString()
            val inputNota = binding.editTextNota.text.toString()

            if (inputModul.isEmpty() || inputNota.isEmpty()) {
                Toast.makeText(context, "Los campos no pueden estar vacios", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Nota introducida correctamente", Toast.LENGTH_SHORT).show()
                alumne.modulos?.set(inputModul, inputNota)
            }
        }

        binding.buttonVerNotas.setOnClickListener {
            val bundle = Bundle().apply {
                putInt("idAlumne", alumne.id)
            }
            findNavController().navigate(R.id.action_notes_to_llistat, bundle)
        }

        return binding.root
    }


}