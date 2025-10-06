package com.adrig.ejerciciosclase2.Ejercicio_Intents

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.adrig.ejerciciosclase2.R
import com.adrig.ejerciciosclase2.databinding.ActivityMainBinding

class Ejercicio_Intents : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflamos el layout
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.ButtonEjercicioIntents.setOnClickListener {
            val intent = Intent(this, Ejercicio_Intents::class.java)
            startActivity(intent)
        }
    }
}