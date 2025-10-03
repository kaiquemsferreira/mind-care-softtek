package com.softtek.mindcareapp.ui.screen.support

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportScreen(
    onBackClick: () -> Unit
) {
    val messages = listOf(
        "Você não está sozinho. Respire fundo, vai passar.",
        "A sua saúde mental importa. Cuide de você.",
        "Fale com alguém. Compartilhar ajuda a aliviar.",
        "Você é mais forte do que imagina.",
        "Reserve um tempo para você. Tudo bem pausar."
    )

    val tips = listOf(
        "Faça uma pausa de 5 minutos longe da tela.",
        "Pratique respiração profunda por 1 minuto.",
        "Anote 3 coisas pelas quais é grato(a) hoje.",
        "Tome um copo de água e alongue-se.",
        "Ouça uma música calma por alguns minutos."
    )

    val randomMessage = remember { messages.random() }
    val randomTip = remember { tips.random() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Apoio Emocional", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text("Mensagem para você:", style = MaterialTheme.typography.titleMedium)
            Text(randomMessage, style = MaterialTheme.typography.bodyLarge)

            HorizontalDivider()

            Text("Dica de Bem-Estar:", style = MaterialTheme.typography.titleMedium)
            Text(randomTip, style = MaterialTheme.typography.bodyLarge)

            HorizontalDivider()

            Text("Canais de Ajuda:", style = MaterialTheme.typography.titleMedium)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("📞 CVV - 188", modifier = Modifier.clickable { })
                Text("🌐 www.cvv.org.br", modifier = Modifier.clickable { })
                Text("🧠 Contato com psicólogo interno", modifier = Modifier.clickable { })
            }
        }
    }
}
