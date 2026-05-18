package com.example.aksharadeepatutor.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.aksharadeepatutor.data.model.Question
import kotlinx.coroutines.delay

@Composable
fun QuizScreen(
    subjectName: String,
    questions: List<Question>,
    onQuizComplete: (score: Int, total: Int) -> Unit,
    onReadAloud: (String) -> Unit
) {
    // 25 minutes = 1500 seconds
    var timeLeft by remember { mutableStateOf(1500) }
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }

    val progress by animateFloatAsState(targetValue = timeLeft / 1500f)

    LaunchedEffect(key1 = timeLeft) {
        if (timeLeft > 0) {
            delay(1000)
            timeLeft--
        } else {
            onQuizComplete(score, questions.size)
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier.fillMaxWidth().height(8.dp)
        )
        val minutes = timeLeft / 60
        val seconds = timeLeft % 60
        Text(
            text = String.format("Time Left: %02d:%02d", minutes, seconds),
            modifier = Modifier.align(Alignment.End)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (questions.isNotEmpty() && currentQuestionIndex < questions.size) {
            val currentQuestion = questions[currentQuestionIndex]
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${currentQuestionIndex + 1}. ${currentQuestion.text}",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { onReadAloud(currentQuestion.text) }) {
                    Text("🔊")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            currentQuestion.options.forEachIndexed { index, answer ->
                Button(
                    onClick = {
                        if (index == currentQuestion.correctIndex) {
                            score++
                        }
                        if (currentQuestionIndex < questions.size - 1) {
                            currentQuestionIndex++
                        } else {
                            onQuizComplete(score, questions.size)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Text(answer)
                }
            }
        } else {
            Text("No questions available for this chapter.")
            Button(onClick = { onQuizComplete(score, 0) }) {
                Text("Go Back")
            }
        }
    }
}
