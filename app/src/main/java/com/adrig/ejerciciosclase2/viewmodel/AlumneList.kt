package com.adrig.ejerciciosclase2.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AlumneList : ViewModel() {
    // Lista interna mutable
    private val _alumnos = MutableLiveData<MutableList<AlumneItem>>(mutableListOf())

    // Lista pública inmutable para los fragmentos
    val alumnos: LiveData<MutableList<AlumneItem>> = _alumnos

    // Función para agregar un alumno
    fun agregarAlumno(alumno: AlumneItem) {
        val listaActual = _alumnos.value ?: mutableListOf()
        listaActual.add(alumno)
        _alumnos.value = listaActual
    }

    // Función para obtener un alumno por ID
    fun obtenerAlumnoPorId(id: Int): AlumneItem? {
        return _alumnos.value?.find { it.id == id }
    }
}