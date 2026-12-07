package com.example.todolistapp.data

enum class TipoTarea(val etiqueta: String) {
    TRABAJO("Trabajo"),
    CASA("Casa"),
    NEGOCIOS("Negocios")
}

data class Tarea(
    val id: Int = 0,
    val nombre: String,
    val descripcion: String,
    val tipo: TipoTarea,
    val completada: Boolean = false
)