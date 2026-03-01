package com.example.myapplication_test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication_test.ui.theme.MyApplication_TestTheme

data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplication_TestTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    QuizScreen()
                }
            }
        }
    }
}

@Composable
fun QuizScreen() {
    val questions = remember {
        listOf(
            Question(
                "What is the capital of India?",
                listOf("New Delhi", "Mumbai", "Bengaluru", "Jaipur","dsfsd"),
                0
            ),
            Question(
                "Which language is used for Android?",
                listOf("Java", "Python", "Kotlin", "A and C","sdsfds"),
                correctIndex = 3
            ),
            Question(
                "Who owns Android?",
                listOf("Apple", "Google", "Microsoft", "Samsung","sdfdsf"),
                correctIndex = 3
            )
        )
    }

    var currentIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf(-1) }
    var score by remember { mutableStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {

        if (isFinished) {
            Text(
                text = "Wow Quiz Finished!",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Your Score: $score / ${questions.size}",
                style = MaterialTheme.typography.titleLarge
            )

        } else {
            val question = questions[currentIndex]

            Text(
                text = "Question ${currentIndex + 1}/${questions.size}",
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = question.text,
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            question.options.forEachIndexed { index, option ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedOption == index,
                        onClick = { selectedOption = index }
                    )
                    Text(text = option)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedOption != -1,
                onClick = {
                    if (selectedOption == question.correctIndex) {
                        score++
                    }

                    if (currentIndex < questions.size - 1) {
                        currentIndex++
                        selectedOption = -1
                    } else {
                        isFinished = true
                    }
                }
            ) {
                Text("Next")
            }
        }
    }
}
