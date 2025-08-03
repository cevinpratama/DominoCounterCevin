package com.example.dominocountercevin
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanUtamaScreen() {
    var totalScoreTeamA by remember { mutableStateOf(0) }
    var totalScoreTeamB by remember { mutableStateOf(0) }
    var historyTeamA by remember { mutableStateOf<List<Int>>(emptyList()) }
    var historyTeamB by remember { mutableStateOf<List<Int>>(emptyList()) }
    var inputScoreTeamA by remember { mutableStateOf("") }
    var inputScoreTeamB by remember { mutableStateOf("") }

    var showResetDialog by remember { mutableStateOf(false) }

    val primaryColor = Color(0xFF1E212B)
    val secondaryColor = Color(0xFF6C757D)
    val backgroundColor = Color(0xFFFFFFFF)

    Scaffold(
        containerColor = backgroundColor
    ) { paddingValues ->
        if (showResetDialog) {
            AlertDialog(
                onDismissRequest = { showResetDialog = false },
                title = { Text(text = "Reset Game", color = primaryColor) },
                text = { Text("Apakah Anda yakin ingin mereset semua skor? Tindakan ini tidak dapat diurungkan.", color = secondaryColor) },
                containerColor = Color.White,
                confirmButton = {
                    Button(
                        onClick = {
                            totalScoreTeamA = 0
                            totalScoreTeamB = 0
                            historyTeamA = emptyList()
                            historyTeamB = emptyList()
                            inputScoreTeamA = ""
                            inputScoreTeamB = ""
                            showResetDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFD32F2F), // Warna merah yang lebih lembut
                            contentColor = Color.White
                        )
                    ) {
                        Text("Ya, Reset")
                    }
                },
                dismissButton = {
                    Button(
                        onClick = { showResetDialog = false },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color.Black
                        ),
                        modifier = Modifier.border(BorderStroke(1.dp, Color.LightGray), shape = RoundedCornerShape(100))
                    ) {
                        Text("Batal")
                    }
                }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ScoreDisplay("Total", totalScoreTeamA, primaryColor, secondaryColor)
                Box(
                    modifier = Modifier
                        .height(80.dp)
                        .width(1.dp)
                        .background(Color(0xFFE5E5E5))
                )
                ScoreDisplay("Total", totalScoreTeamB, primaryColor, secondaryColor)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    ScoreInput(
                        teamName = "Tim A",
                        inputValue = inputScoreTeamA,
                        onInputChange = { inputScoreTeamA = it },
                        onAddClick = {
                            val scoreToAdd = inputScoreTeamA.toIntOrNull() ?: 0
                            if (scoreToAdd > 0) {
                                totalScoreTeamA += scoreToAdd
                                historyTeamA = historyTeamA + scoreToAdd
                                inputScoreTeamA = ""
                            }
                        },
                        primaryColor = primaryColor,
                        secondaryColor = secondaryColor
                    )
                    HistoryDisplay(history = historyTeamA, primaryColor = primaryColor, secondaryColor = secondaryColor)
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    ScoreInput(
                        teamName = "Tim B",
                        inputValue = inputScoreTeamB,
                        onInputChange = { inputScoreTeamB = it },
                        onAddClick = {
                            val scoreToAdd = inputScoreTeamB.toIntOrNull() ?: 0
                            if (scoreToAdd > 0) {
                                totalScoreTeamB += scoreToAdd
                                historyTeamB = historyTeamB + scoreToAdd
                                inputScoreTeamB = ""
                            }
                        },
                        primaryColor = primaryColor,
                        secondaryColor = secondaryColor
                    )
                    HistoryDisplay(history = historyTeamB, primaryColor = primaryColor, secondaryColor = secondaryColor)
                }
            }

            Button(
                onClick = { showResetDialog = true },
                modifier = Modifier.fillMaxWidth(0.6f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF000000),
                    contentColor = Color(0xFFFFFFFF)
                )
            ) {
                Text("Reset Game", fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
fun ScoreDisplay(teamName: String, score: Int, primaryColor: Color, secondaryColor: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = teamName, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = secondaryColor)
        Text(text = "$score", fontSize = 42.sp, fontWeight = FontWeight.Bold, color = primaryColor)
    }
}

@Composable
fun ScoreInput(
    teamName: String,
    inputValue: String,
    onInputChange: (String) -> Unit,
    onAddClick: () -> Unit,
    primaryColor: Color,
    secondaryColor: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = teamName, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = secondaryColor)
        OutlinedTextField(
            value = inputValue,
            onValueChange = onInputChange,
            placeholder = { Text("0", color = secondaryColor.copy(alpha = 0.5f)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.width(120.dp),
            textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center, color = primaryColor, fontSize = 16.sp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Black,
                cursorColor = Color.Black,
                unfocusedBorderColor = secondaryColor.copy(alpha = 0.4f)
            )
        )
        Button(
            onClick = onAddClick,
            modifier = Modifier.width(120.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF000000), contentColor = Color.White),
            enabled = inputValue.isNotBlank() && inputValue.toIntOrNull() != null && inputValue.toInt() > 0
        ) {
            Text("Tambah", fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun HistoryDisplay(history: List<Int>, primaryColor: Color, secondaryColor: Color) {
    if (history.isNotEmpty()) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = "Histori", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = secondaryColor)
            val recentHistory = history.takeLast(3)
            recentHistory.forEachIndexed { index, score ->
                val actualRound = history.size - recentHistory.size + index + 1
                Text(
                    text = "R$actualRound: +$score",
                    fontSize = 12.sp,
                    color = primaryColor,
                    modifier = Modifier
                        .background(Color(0xFFF8F9FA), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
            if (history.size > 3) {
                Text(
                    text = "... +${history.size - 3} ronde lagi",
                    fontSize = 10.sp,
                    color = secondaryColor.copy(alpha = 0.7f),
                    fontStyle = FontStyle.Italic
                )
            }
        }
    }
}






