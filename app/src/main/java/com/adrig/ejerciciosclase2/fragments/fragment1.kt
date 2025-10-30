package com.adrig.ejerciciosclase2.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.adrig.ejerciciosclase2.R
import com.adrig.ejerciciosclase2.databinding.FragmentFragment1Binding

class fragment1 : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val binding = FragmentFragment1Binding.inflate(inflater)

        binding.button.setOnClickListener {
            findNavController().navigate(R.id.action_primerFragment_to_finalFragment, null)
        }

        return binding.root
    }


}