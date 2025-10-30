package com.adrig.ejerciciosclase2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.adrig.ejerciciosclase2.clases.Adapter
import com.adrig.ejerciciosclase2.clases.Birra

class EjercicioReciclerView : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio_recicler_view)

        val reciclerView: RecyclerView = findViewById(R.id.recyclerview)

        reciclerView.layoutManager = LinearLayoutManager(this)
        val data = ArrayList<Birra>()

        for (i in 1..20) {
            data.add(Birra(R.drawable.ic_launcher_background, "Item $i"))
        }
        val adapter = Adapter(data)
        reciclerView.adapter = adapter
    }
}