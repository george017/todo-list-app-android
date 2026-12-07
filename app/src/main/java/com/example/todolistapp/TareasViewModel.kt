package com.example.todolistapp

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import com.example.todolistapp.data.Tarea
import com.example.todolistapp.data.TareaRepositorio
import com.example.todolistapp.data.TipoTarea

class TareasViewModel(app: Application) : AndroidViewModel(app) {

    private val repositorio = TareaRepositorio(app)

    val tareas = mutableStateListOf<Tarea>().apply { addAll(repositorio.cargar()) }

    private var siguienteId = (tareas.maxOfOrNull { it.id } ?: 0) + 1

    val pendientes: Int get() = tareas.count { !it.completada }
    val completadas: Int get() = tareas.count { it.completada }

    fun pendientesPorTipo(tipo: TipoTarea): Int =
        tareas.count { !it.completada && it.tipo == tipo }

    fun buscar(id: Int): Tarea? = tareas.firstOrNull { it.id == id }

    fun agregar(nombre: String, descripcion: String, tipo: TipoTarea) {
        tareas.add(Tarea(siguienteId++, nombre.trim(), descripcion.trim(), tipo))
        guardar()
    }

    fun marcarCompletada(id: Int) {
        val i = tareas.indexOfFirst { it.id == id }
        if (i >= 0) {
            tareas[i] = tareas[i].copy(completada = true)
            guardar()
        }
    }

    fun eliminar(id: Int) {
        tareas.removeAll { it.id == id }
        guardar()
    }

    private fun guardar() = repositorio.guardar(tareas.toList())
}