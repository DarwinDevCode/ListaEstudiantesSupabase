package edu.uteq.listaestudiantes

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var listViewAlumnos: ListView
    private lateinit var spinnerSemestre: AutoCompleteTextView
    private lateinit var spinnerMaterias: AutoCompleteTextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listViewAlumnos = findViewById(R.id.listViewAlumnos)
        spinnerSemestre = findViewById(R.id.spinnerSemestre)
        spinnerMaterias = findViewById(R.id.spinnerMaterias)

        val supabase = createSupabaseClient(
            supabaseUrl = "https://rfikxhubuuxbgsiwlbsl.supabase.co",
            supabaseKey = "sb_publishable_6jltOzd2FOqpoHyhkUcomw_LxAKQIxs"
        ) {
            install(Postgrest)
        }

        configurarFiltros(supabase)
        cargarAlumnos(supabase)
    }

    private fun configurarFiltros(supabase: io.github.jan.supabase.SupabaseClient) {
        val semestres = arrayOf("Primero", "Segundo", "Tercero", "Cuarto", "Quinto", "Sexto", "Séptimo", "Octavo", "Noveno", "Décimo")
        val semestreAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, semestres)
        spinnerSemestre.setAdapter(semestreAdapter)
        spinnerSemestre.setText("Sexto", false)

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val materias = supabase.postgrest["materias"]
                    .select { filter { eq("nivel", 6) } }
                    .decodeList<Materia>()

                val nombresMaterias = materias.map { it.nombre }

                withContext(Dispatchers.Main) {
                    val materiaAdapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_dropdown_item_1line, nombresMaterias)
                    spinnerMaterias.setAdapter(materiaAdapter)
                    spinnerMaterias.setText("Aplicaciones Móviles", false)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun cargarAlumnos(supabase: io.github.jan.supabase.SupabaseClient) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val alumnos = supabase.postgrest["alumnos"]
                    .select()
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