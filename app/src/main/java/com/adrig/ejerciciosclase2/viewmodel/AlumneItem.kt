package com.adrig.ejerciciosclase2.viewmodel

data class AlumneItem (
    val id: Int = 0,
    val alumne : String,
    val curso : String,
    val modulos : MutableMap<String, String>? = mutableMapOf()
)