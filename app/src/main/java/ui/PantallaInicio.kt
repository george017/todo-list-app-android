package com.example.todolistapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolistapp.data.TipoTarea

@Composable
fun PantallaInicio(
    pendientes: Int,
    completadas: Int,
    pendientesPorTipo: (TipoTarea) -> Int,
    onVerLista: () -> Unit,
    onAgregar: () -> Unit
) {
    Scaffold(topBar = { BarraSuperior("Mis tareas") }) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Resumen", style = MaterialTheme.typography.titleLarge)

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("$pendientes", style = MaterialTheme.typography.displaySmall)
                        Text("Pendientes")
                    }
                }
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("$completadas", style = MaterialTheme.typography.displaySmall)
                        Text("Completadas")
                    }
                }
            }

            Text(
                "Tareas pendientes por tipo",
                style = MaterialTheme.typography.titleSmall
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TipoTarea.entries.forEach { tipo ->
                    AssistChip(
                        onClick = { },
                        label = { Text("${tipo.etiqueta}: ${pendientesPorTipo(tipo)}") }
                    )
                }
            }

            Button(onClick = onVerLista, modifier = Modifier.fillMaxWidth()) {
                Text("Ver lista de tareas")
            }
            OutlinedButton(onClick = onAgregar, modifier = Modifier.fillMaxWidth()) {
                Text("+  Agregar tarea")
            }
        }
    }
}