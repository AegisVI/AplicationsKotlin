package com.example.claisificacion_de_equipos

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EquipoAdapter(private val equipos: List<Equipo>) :
    RecyclerView.Adapter<EquipoAdapter.EquipoViewHolder>() {

    var lider: Equipo? = null

    class EquipoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val fila: View = view.findViewById(R.id.filaRoot)
        val tvNombre: TextView = view.findViewById(R.id.tvNombre)
        val tvDetalle: TextView = view.findViewById(R.id.tvDetalle)
        val tvPuntos: TextView = view.findViewById(R.id.tvPuntos)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EquipoViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_equipo, parent, false)
        return EquipoViewHolder(v)
    }

    override fun onBindViewHolder(holder: EquipoViewHolder, position: Int) {
        val e = equipos[position]
        holder.tvNombre.text = if (e == lider) "★ ${e.nombre}" else e.nombre
        holder.tvDetalle.text = "${e.victorias}V ${e.empates}E"
        holder.tvPuntos.text = "${e.puntos} pts"

        holder.fila.setBackgroundColor(if (e == lider) Color.parseColor("#FFF59D") else Color.TRANSPARENT)
    }

    override fun getItemCount() = equipos.size
}