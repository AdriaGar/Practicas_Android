package com.adrig.ejerciciosclase2.navegacion

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.NavigationUI.setupWithNavController
import androidx.navigation.ui.setupActionBarWithNavController
import com.adrig.ejerciciosclase2.R
import com.adrig.ejerciciosclase2.databinding.ActivityNavegacionFragmentsBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class navegacionFragments : AppCompatActivity() {

    private lateinit var navController: NavController
    private lateinit var binding : ActivityNavegacionFragmentsBinding
    private lateinit var appBarConfig: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityNavegacionFragmentsBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val navHostFragment = supportFragmentManager.findFragmentById(R.id.navConFragments) as NavHostFragment
        navController = navHostFragment.navController
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        setupWithNavController(bottomNavigationView, navController)



        //Per fer Navigation Drawer
        setupWithNavController(binding.navView,navController)
        val toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout, R.string.nav_open, R.string.nav_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()


        //Afegir Toolbar
        appBarConfig = AppBarConfiguration.Builder(R.id.fav)
            .setDrawerLayout(binding.drawerLayout)
            .build()
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfig)

    }
}