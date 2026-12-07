package com.example.todolistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.*
import com.example.todolistapp.ui.*
import com.example.todolistapp.ui.theme.TodoListAppTheme

class MainActivity : ComponentActivity() {

    private val vm: TareasViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoListAppTheme {
                var pantalla by remember { mutableStateOf<Pantalla>(Pantalla.Inicio) }
                var origenAgregar by remember { mutableStateOf<Pantalla>(Pantalla.Inicio) }
                val actual = pantalla

                when (actual) {
                    Pantalla.Inicio -> PantallaInicio(
                        pendientes = vm.pendientes,
                        completadas = vm.completadas,
                        pendientesPorTipo = { vm.pendientesPorTipo(it) },
                        onVerLista = { pantalla = Pantalla.Lista },
                        onAgregar = {
                            origenAgregar = Pantalla.Inicio
                            pantalla = Pantalla.Agregar
                        }
                    )

                    Pantalla.Lista -> {
                        BackHandler { pantalla = Pantalla.Inicio }
                        PantallaLista(
                            tareas = vm.tareas,
                            onAgregar = {
                                origenAgregar = Pantalla.Lista
                                pantalla = Pantalla.Agregar
                            },
                            onAbrir = { pantalla = Pantalla.Detalle(it) },
                            onCompletar = { vm.marcarCompletada(it) },
                            onEliminar = { vm.eliminar(it) },
                            onAtras = { pantalla = Pantalla.Inicio }
                        )
                    }

                    Pantalla.Agregar -> {
                        BackHandler { pantalla = origenAgregar }
                        PantallaAgregar(
                            onAtras = { pantalla = origenAgregar },
                            onGuardar = { nombre, descripcion, tipo ->
                                vm.agregar(nombre, descripcion, tipo)
                                pantalla = Pantalla.Lista
                            }
                        )
                    }

                    is Pantalla.Detalle -> {
                        BackHandler { pantalla = Pantalla.Lista }
                        PantallaDetalle(
                            tarea = vm.buscar(actual.id),
                            onAtras = { pantalla = Pantalla.Lista },
                            onCompletar = { vm.marcarCompletada(it) },
                            onEliminar = {
                                vm.eliminar(it)
                                pantalla = Pantalla.Lista
                            }
                        )
                    }
                }
            }
        }
    }
}