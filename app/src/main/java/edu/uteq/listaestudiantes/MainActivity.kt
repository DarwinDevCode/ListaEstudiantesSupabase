package edu.uteq.listaestudiantes

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var listViewAlumnos: ListView
    private lateinit var spinnerSemestre: Spinner
    private lateinit var spinnerMaterias: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listViewAlumnos = findViewById(R.id.listViewAlumnos)
        spinnerSemestre = findViewById(R.id.spinnerSemestre)
        spinnerMaterias = findViewById(R.id.spinnerMaterias)

        configurarFiltros()
        cargarAlumnos()
    }

    private fun configurarFiltros() {
        val semestres = arrayOf(
            "Primero", "Segundo", "Tercero", "Cuarto", "Quinto",
            "Sexto", "Séptimo", "Octavo", "Noveno", "Décimo"
        )
        val semestreAdapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_item, semestres
        )
        semestreAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerSemestre.adapter = semestreAdapter
        spinnerSemestre.setSelection(5) // "Sexto"

        spinnerSemestre.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val nivel = position + 1
                cargarMaterias(nivel)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun cargarMaterias(nivel: Int) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val materias = SupabaseClientHolder.client.postgrest["materias"]
                    .select { filter { eq("nivel", nivel) } }
                    .decodeList<Materia>()

                val nombresMaterias = materias.map { it.nombre }

                withContext(Dispatchers.Main) {
                    val materiaAdapter = ArrayAdapter(
                        this@MainActivity,
                        android.R.layout.simple_spinner_item,
                        nombresMaterias
                    )
                    materiaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                    spinnerMaterias.adapter = materiaAdapter

                    spinnerMaterias.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                        override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                            cargarAlumnos()
                        }
                        override fun onNothingSelected(parent: AdapterView<*>?) {}
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MainActivity, "Error al cargar materias: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun cargarAlumnos() {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val alumnos = SupabaseClientHolder.client.postgrest["alumnos"]
                    .select {
                        order("nombres", Order.ASCENDING)
                    }
                    .decodeList<Alumno>()

                withContext(Dispatchers.Main) {
                    val adapter = AlumnoAdapter(this@MainActivity, alumnos)
                    listViewAlumnos.adapter = adapter
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MainActivity, "Error de red: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}