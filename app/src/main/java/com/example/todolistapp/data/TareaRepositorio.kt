package com.example.todolistapp.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class TareaRepositorio(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences("tareas_prefs", Context.MODE_PRIVATE)

    fun cargar(): List<Tarea> {
        val json = prefs.getString("tareas", null) ?: return emptyList()
        return try {
            val arreglo = JSONArray(json)
            (0 until arreglo.length()).map { i ->
                val o = arreglo.getJSONObject(i)
                Tarea(
                    id = o.getInt("id"),
                    nombre = o.getString("nombre"),
                    descripcion = o.getString("descripcion"),
                    tipo = TipoTarea.valueOf(o.getString("tipo")),
                    completada = o.getBoolean("completada")
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun guardar(tareas: List<Tarea>) {
        val arreglo = JSONArray()
        tareas.forEach { t ->
            val o = JSONObject()
            o.put("id", t.id)
            o.put("nombre", t.nombre)
            o.put("descripcion", t.descripcion)
            o.put("tipo", t.tipo.name)
            o.put("completada", t.completada)
            arreglo.put(o)
        }
        prefs.edit().putString("tareas", arreglo.toString()).apply()
    }
}