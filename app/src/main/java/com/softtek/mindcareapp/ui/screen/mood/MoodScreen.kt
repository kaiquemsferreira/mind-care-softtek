package com.softtek.mindcareapp.ui.screen.mood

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
import com.softtek.mindcareapp.viewmodel.MoodViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodScreen(
    modifier: Modifier = Modifier,
    viewModel: MoodViewModel = hiltViewModel(),
    onBackClick: () -> Unit
) {
    val moods by viewModel.moodList.collectAsState()
    var note by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Diário de Humor", fontWeight = FontWeight.SemiBold) },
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
            Text("Como você está se sentindo hoje?", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("😀", "😐", "😔", "😡", "😨").forEach { emoji ->
                    Button(onClick = {
                        viewModel.addMoodSafely(emoji, note.takeIf { it.isNotBlank() })
                        note = ""
                    }) {
                        Text(emoji)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = { Text("Deseja deixar um comentário?") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(20.dp))
            HorizontalDivider()
            Text("Histórico", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            LazyColumn {
                items(moods) { mood ->
                    MoodEntryCard(
                        mood = mood.mood,
                        timestamp = mood.timestamp, // pode ser null
                        note = mood.notes
                    )
                }
            }
        }
    }
}

@Composable
fun MoodEntryCard(mood: String, timestamp: Long?, note: String?) {
    val formatter = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()) }
    val ts = timestamp ?: System.currentTimeMillis()
    val formattedTime = formatter.format(Date(ts))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Humor: $mood", style = MaterialTheme.typography.titleMedium)
            Text("Registrado em: $formattedTime", style = MaterialTheme.typography.bodySmall)
            if (!note.isNullOrBlank()) {
                Text("Nota: $note", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
