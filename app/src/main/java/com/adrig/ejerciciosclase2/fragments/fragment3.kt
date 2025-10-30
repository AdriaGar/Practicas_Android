package com.adrig.ejerciciosclase2.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.adrig.ejerciciosclase2.R
import com.adrig.ejerciciosclase2.databinding.FragmentFragment1Binding
import com.adrig.ejerciciosclase2.databinding.FragmentFragment3Binding


class fragment3 : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val binding = FragmentFragment3Binding.inflate(inflater)


        return binding.root
    }
}