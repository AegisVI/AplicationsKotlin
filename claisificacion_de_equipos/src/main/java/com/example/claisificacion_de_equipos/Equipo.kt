package com.example.claisificacion_de_equipos

data class Equipo(val nombre: String, val victorias: Int, val empates: Int) {
    init {
        require(nombre.isNotBlank()) {"El nombre no puede estar vacío"}
        require(victorias in 0..40) {"Las victorias deben estar entre 0 y 40"}
        require(empates in 0..40) {"Los empates deben estar entre 0 y 40"}
    }

    val puntos: Int get() = 3 * victorias + empates
}