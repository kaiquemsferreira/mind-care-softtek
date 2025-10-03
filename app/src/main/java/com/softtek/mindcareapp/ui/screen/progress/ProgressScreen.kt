package com.softtek.mindcareapp.ui.screen.progress

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.sharp.KeyboardArrowLeft
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.softtek.mindcareapp.data.model.ProgressEntry
import com.softtek.mindcareapp.viewmodel.ProgressViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    modifier: Modifier = Modifier,
    viewModel: ProgressViewModel = hiltViewModel(),
    onBackClick: () -> Unit
) {
    // Lista de progresso do ViewModel
    val progressList by viewModel.progressList.collectAsState(initial = emptyList())

    // Estados da UI para novo registro
    var score by remember { mutableIntStateOf(50) } // 0..100
    var note by remember { mutableStateOf("") }

    // Mapeia a lista para o formato que (provavelmente) seu gráfico/timeline espera:
    // List<Pair<Long, String>>  -> (timestamp, "score")
    val chartData: List<Pair<Long, String>> = remember(progressList) {
        progressList.map { it.timestamp to it.score.toString() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Progresso", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Sharp.KeyboardArrowLeft,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            // --- Registro rápido ---
            Text("Como avalia seu progresso hoje?", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))

            Text("Score: $score")
            Slider(
                value = score.toFloat(),
                onValueChange = { score = it.toInt() },
                valueRange = 0f..100f
            )

            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = { Text("Observação (opcional)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))
            Button(
                onClick = {
                    // Cria a entrada com score real
                    val entry = ProgressEntry(
                        score = score,
                        description = note.ifBlank { null }
                        // timestamp tem default no data class
                    )
                    viewModel.addProgress(entry)
                    note = ""
                }
            ) {
                Text("Registrar")
            }

            Spacer(Modifier.height(20.dp))
            HorizontalDivider()
            Spacer(Modifier.height(8.dp))

            // --- (Opcional) use chartData aqui caso tenha um composable de gráfico ---
            // Example:
            // ProgressChart(data = chartData)

            Text("Histórico", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))

            LazyColumn {
                items(progressList) { p ->
                    ProgressEntryCard(entry = p)
                }
            }
        }
    }
}

@Composable
private fun ProgressEntryCard(entry: ProgressEntry) {
    val formatter = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()) }
    // Date(timestamp: Long) — correto
    val formatted = formatter.format(Date(entry.timestamp))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Score: ${entry.score}", style = MaterialTheme.typography.titleMedium)
            Text("Registrado em: $formatted", style = MaterialTheme.typography.bodySmall)
            entry.description?.let { d ->
                if (d.isNotBlank()) {
                    Text("Nota: $d", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
