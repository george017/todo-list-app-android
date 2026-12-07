package com.example.todolistapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolistapp.data.Tarea

@Composable
fun PantallaLista(
    tareas: List<Tarea>,
    onAgregar: () -> Unit,
    onAbrir: (Int) -> Unit,
    onCompletar: (Int) -> Unit,
    onEliminar: (Int) -> Unit,
    onAtras: (() -> Unit)? = null
) {
    val pendientes = tareas.filter { !it.completada }

    Scaffold(
        topBar = { BarraSuperior("Lista de tareas", onAtras) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAgregar) {
                Text("+", style = MaterialTheme.typography.headlineMedium)
            }
        }
    ) { padding ->
        if (pendientes.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay tareas pendientes")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(pendientes, key = { it.id }) { tarea ->
                    TarjetaTarea(tarea, onAbrir, onCompletar, onEliminar)
                }
            }
        }
    }
}

@Composable
private fun TarjetaTarea(
    tarea: Tarea,
    onAbrir: (Int) -> Unit,
    onCompletar: (Int) -> Unit,
    onEliminar: (Int) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth().clickable { onAbrir(tarea.id) }) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = tarea.completada,
                onCheckedChange = { onCompletar(tarea.id) }
            )
            Column(modifier = Modifier.weight(1f).padding(horizontal = 8.dp)) {
                Text(tarea.nombre, style = MaterialTheme.typography.titleMedium)
                Text(
                    tarea.tipo.etiqueta,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            IconButton(onClick = { onEliminar(tarea.id) }) {
                Text(
                    "×",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}