package com.adrig.ejerciciosclase2.viewmodel

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.ListFragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.adrig.ejerciciosclase2.R
import com.adrig.ejerciciosclase2.clases.Adapter
import com.adrig.ejerciciosclase2.clases.Birra
import com.adrig.ejerciciosclase2.databinding.AlumneBinding
import com.adrig.ejerciciosclase2.databinding.FragmentAlumneBinding
import com.adrig.ejerciciosclase2.databinding.FragmentFragment2Binding
import androidx.fragment.app.activityViewModels


class alumne : Fragment() {

    private val alumneList: AlumneList by activityViewModels()


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,  savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val binding = FragmentAlumneBinding.inflate(inflater)

        val reciclerView: RecyclerView = binding.recyclerviewAlumne

        reciclerView.layoutManager = LinearLayoutManager(context)

        //Alumnos
        alumneList.agregarAlumno(AlumneItem(1,"Jorge", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(2, "Ana", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(3, "Luis", "DAM2"))
        alumneList.agregarAlumno(AlumneItem(4, "Marta", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(5, "Carlos", "DAM2"))
        alumneList.agregarAlumno(AlumneItem(6, "Elena", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(7, "Pablo", "DAM2"))
        alumneList.agregarAlumno(AlumneItem(8, "Sara", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(9, "David", "DAM2"))
        alumneList.agregarAlumno(AlumneItem(10, "Laura", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(11, "Hugo", "DAM2"))
        alumneList.agregarAlumno(AlumneItem(12, "Clara", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(13, "Andrés", "DAM2"))
        alumneList.agregarAlumno(AlumneItem(14, "Paula", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(15, "Iván", "DAM2"))
        alumneList.agregarAlumno(AlumneItem(16, "Natalia", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(17, "Sergio", "DAM2"))
        alumneList.agregarAlumno(AlumneItem(18, "Julia", "DAM1"))
        alumneList.agregarAlumno(AlumneItem(19, "Adrián", "DAM2"))
        alumneList.agregarAlumno(AlumneItem(20, "Noelia", "DAM1"))


        val adapter = AlumneAdapter(alumneList.alumnos.value) { alumne ->
            val bundle = Bundle().apply {
                putInt("idAlumne", alumne.id)
            }
            findNavController().navigate(R.id.action_alumne_to_notes, bundle)
        }
        reciclerView.adapter = adapter

        return binding.root
    }
}