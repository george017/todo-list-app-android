package com.example.todolistapp.ui

sealed class Pantalla {
    object Inicio : Pantalla()
    object Lista : Pantalla()
    object Agregar : Pantalla()
    data class Detalle(val id: Int) : Pantalla()
}