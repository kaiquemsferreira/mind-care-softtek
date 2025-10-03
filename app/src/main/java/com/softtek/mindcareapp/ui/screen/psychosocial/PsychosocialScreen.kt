package com.softtek.mindcareapp.ui.screen.psychosocial

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.softtek.mindcareapp.viewmodel.PsychosocialViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PsychosocialScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    viewModel: PsychosocialViewModel = hiltViewModel()
) {
    val questions by viewModel.questions.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Avaliação Psicossocial", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Voltar")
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
            Text("Responda às perguntas abaixo de acordo com sua experiência no trabalho:")

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(questions) { question ->
                    QuestionItem(
                        question = question.text,
                        selected = question.selectedAnswer,
                        onSelect = { value -> viewModel.updateAnswer(question.id, value) }
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = { viewModel.submitAnswers() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Enviar Respostas")
            }
        }
    }
}

@Composable
fun QuestionItem(
    question: String,
    selected: Int?,
    onSelect: (Int) -> Unit
) {
    Column {
        Text(text = question, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            (1..4).forEach { value ->
                val label = when (value) {
                    1 -> "Nunca"
                    2 -> "Raramente"
                    3 -> "Às vezes"
                    4 -> "Frequente"
                    else -> value.toString()
                }

                AssistChip(
                    onClick = { onSelect(value) },
                    label = { Text(label) },
                    colors = if (selected == value) {
                        AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    } else {
                        AssistChipDefaults.assistChipColors()
                    }
                )
            }
        }
    }
}
