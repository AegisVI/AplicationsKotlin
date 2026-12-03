package com.example.claisificacion_de_equipos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var etEquipo: EditText
    private lateinit var etVictorias: EditText
    private lateinit var etEmpates: EditText
    private lateinit var tvEstado: TextView
    private lateinit var adapter: EquipoAdapter

    private val equipos = mutableListOf<Equipo>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etEquipo = findViewById(R.id.etEquipo)
        etVictorias = findViewById(R.id.etVictorias)
        etEmpates = findViewById(R.id.etEmpates)
        tvEstado = findViewById(R.id.tvEstado)
        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        val btnOrdenar = findViewById<Button>(R.id.btnOrdenar)
        val rv = findViewById<RecyclerView>(R.id.rvEquipos)

        adapter = EquipoAdapter(equipos)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter
        btnAgregar.setOnClickListener { agregarEquipo() }
        btnOrdenar.setOnClickListener { ordenar() }

    }
    private fun agregarEquipo() {
        val nombre = etEquipo.text.toString().trim()
        val v = etVictorias.text.toString().toIntOrNull()
        val e = etEmpates.text.toString().toIntOrNull()
        if (nombre.isEmpty()) return mostrarError("Escribe el nombre del equipo")
        if (v == null || e == null) return mostrarError("Victorias y empates deben ser positivos")
        if (v !in 0..40 || e !in 0..40) return mostrarError("Victorias y empates deben estar en el rango")
        if (existe(nombre)) return mostrarError("El equipo que has introducido ya existe")

        equipos.add(Equipo(nombre, v, e))
        etEquipo.text.clear(); etVictorias.text.clear(); etEmpates.text.clear()
        etEquipo.requestFocus()
        refrescar("Añadido: $nombre (${equipos.last().puntos} puntos)")
    }

    private fun ordenar() {
        if (equipos.isEmpty()) return mostrarError("No hay equipos que ordenar")
        ordenarEquipos(equipos)
        refrescar("Clasificación ordenada")
    }

    private fun existe(nombre: String) = equipos.any { it.nombre.equals(nombre, ignoreCase = true) }

    private fun ordenarEquipos(lista: MutableList<Equipo>) {
        lista.sortWith(
            compareByDescending<Equipo> { it.puntos }.thenBy(String.CASE_INSENSITIVE_ORDER) { it.nombre }
        )
    }

    private fun mediaPuntos(lista: List<Equipo>): Double =
        if (lista.isEmpty()) 0.0 else lista.sumOf { it.puntos }.toDouble() / lista.size

    private fun calcularLider(lista: List<Equipo>) : Equipo? =
        lista.minWithOrNull(
            compareByDescending<Equipo> { it.puntos }.thenBy(String.CASE_INSENSITIVE_ORDER) { it.nombre }
        )

    private fun refrescar(mensaje: String) {
        adapter.lider = calcularLider(equipos)
        adapter.notifyDataSetChanged()
        tvEstado.setTextColor(getColor(android.R.color.black))
        tvEstado.text = "$mensaje\nMedia: %.2f pts | Líder: %s".format(mediaPuntos(equipos), adapter.lider?.nombre ?: "-")
    }
    private fun mostrarError(msg: String) {
        tvEstado.setTextColor(getColor(android.R.color.holo_red_dark))
        tvEstado.text = msg
    }
}