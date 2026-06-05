package edu.uteq.listaestudiantes

import kotlinx.serialization.Serializable

@Serializable
data class Alumno(
    val id: Long,
    val foto: String?,
    val nombres: String,
    val correo: String?,
    val paralelo: String,
    val telefono: String?
)

@Serializable
data class Materia(
    val id: Long,
    val nombre: String,
    val nivel: Int
)