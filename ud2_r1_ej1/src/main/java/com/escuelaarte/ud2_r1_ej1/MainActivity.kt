package com.escuelaarte.ud2_r1_ej1

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.escuelaarte.pmdm_2dam.R

data class Pelicula(val titulo: String, val anio: Int, val duracion: Int)

fun duracionTotal(peliculas: List<Pelicula>): Int = peliculas.sumOf { it.duracion }

class MainActivity : AppCompatActivity() {
    private val peliculas = mutableListOf<Pelicula>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTitulo = findViewById<EditText>(R.id.etTitulo)
        val etAnio = findViewById<EditText>(R.id.etAnio)
        val etDuracion = findViewById<EditText>(R.id.etDuracion)
        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        val resumen = findViewById<TextView>(R.id.tvResumen)
        val lista = findViewById<ListView>(R.id.lvPeliculas)
        val adapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, mutableListOf())
        lista.adapter = adapter

        fun refrescar() {
            val filas = peliculas.map { "${it.titulo} (${it.anio}) · ${it.duracion} min" }
            adapter.clear()
            adapter.addAll(filas)
            adapter.notifyDataSetChanged()
            resumen.text = "Películas: ${peliculas.size} · Duración: ${duracionTotal(peliculas)} min"
        }

        btnAgregar.setOnClickListener {
            val titulo = etTitulo.text.toString().trim()
            val anio = etAnio.text.toString().toIntOrNull()
            val duracion = etDuracion.text.toString().toIntOrNull()
            when {
                titulo.isEmpty() -> etTitulo.error = "Introduce un título"
                anio == null || anio !in 1900..2100 -> etAnio.error = "Año entre 1900 y 2100"
                duracion == null || duracion !in 1..500 -> etDuracion.error = "Duración entre 1 y 500"
                peliculas.any { it.titulo.equals(titulo, ignoreCase = true) } ->
                    etTitulo.error = "Título duplicado"
                else -> {
                    peliculas.add(Pelicula(titulo, anio, duracion))
                    etTitulo.text.clear()
                    etAnio.text.clear()
                    etDuracion.text.clear()
                    refrescar()
                }
            }
        }

        lista.setOnItemClickListener { _, _, posicion, _ ->
            peliculas.removeAt(posicion)
            refrescar()
        }
        refrescar()
    }
}