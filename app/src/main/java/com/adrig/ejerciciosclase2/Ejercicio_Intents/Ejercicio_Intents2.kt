package com.adrig.ejerciciosclase2.Ejercicio_Intents

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.adrig.ejerciciosclase2.MainActivity
import com.adrig.ejerciciosclase2.R
import com.adrig.ejerciciosclase2.databinding.ActivityEjercicioIntents2Binding
import com.adrig.ejerciciosclase2.databinding.ActivityMainBinding

class Ejercicio_Intents2 : AppCompatActivity() {
    private lateinit var binding : ActivityEjercicioIntents2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflamos el layout
        binding = ActivityEjercicioIntents2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val intent : Intent= getIntent()

        val saludo : String = "Hola " + intent.getStringExtra("nombre") + "!"
        binding.Saludo.setText(saludo)



        binding.ButtonVolver.setOnClickListener {
            val intent = Intent(this, Ejercicio_Intents::class.java)
            startActivity(intent)
        }
    }
}