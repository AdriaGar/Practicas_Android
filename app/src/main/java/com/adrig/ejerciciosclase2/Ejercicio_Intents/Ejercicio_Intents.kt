package com.adrig.ejerciciosclase2.Ejercicio_Intents

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.adrig.ejerciciosclase2.MainActivity
import com.adrig.ejerciciosclase2.databinding.ActivityEjercicioIntentsBinding

class Ejercicio_Intents : AppCompatActivity() {

    private lateinit var binding : ActivityEjercicioIntentsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflamos el layout
        binding = ActivityEjercicioIntentsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.ButtonRegistro.setOnClickListener {
            val intent = Intent(this, Ejercicio_Intents2::class.java)
            intent.putExtra("nombre", binding.EditTextNombre.text.toString())
            startActivity(intent)
        }
        binding.ButtonVolver.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}