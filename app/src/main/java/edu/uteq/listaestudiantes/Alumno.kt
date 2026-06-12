package edu.uteq.listaestudiantes

import kotlinx.serialization.Serializable

@Serializable
data class Alumno(
    val id: Int,
    val nombres: String,
    val correo: String,
    val telefono: String,
    val foto: String
)

@Serializable
data class Materia(
    val id: Long,
    val nombre: String,
    val nivel: Int
)
