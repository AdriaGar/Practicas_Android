package com.adrig.ejerciciosclase2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.adrig.ejerciciosclase2.Ejercicio_Intents.Ejercicio_Intents
import com.adrig.ejerciciosclase2.databinding.ActivityEjercicioReciclerViewBinding
import com.adrig.ejerciciosclase2.databinding.ActivityMainBinding
import com.adrig.ejerciciosclase2.fragments.pruevaFragments
import com.adrig.ejerciciosclase2.navegacion.navegacionFragments
import com.adrig.ejerciciosclase2.viewmodel.viewmodel

class MainActivity : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Thread.sleep(1000)
        installSplashScreen()

        //Inflamos el layout
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.ButtonEjercicioIntents.setOnClickListener {
            val intent = Intent(this, Ejercicio_Intents::class.java)
            startActivity(intent)
        }

        binding.buttonEjercicioFragments.setOnClickListener {
            val intent = Intent(this, pruevaFragments::class.java)
            startActivity(intent)
        }
        binding.buttonEjercicioReciclerView.setOnClickListener {
            val intent = Intent(this, EjercicioReciclerView::class.java)
            startActivity(intent)
        }
        binding.buttonEjercicioNav.setOnClickListener {
            val intent = Intent(this, navegacionFragments::class.java)
            startActivity(intent)
        }

        binding.buttonviewmodel.setOnClickListener {
            val intent = Intent(this, viewmodel::class.java)
            startActivity(intent)
        }
    }
}