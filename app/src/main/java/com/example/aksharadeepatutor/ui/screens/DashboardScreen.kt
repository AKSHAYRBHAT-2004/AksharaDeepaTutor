package com.example.aksharadeepatutor.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(
    userName: String,
    streakCount: Int,
    onNavigateToSubjects: () -> Unit,
    onNavigateToAnalytics: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Hello, $userName!",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Your Current Streak: $streakCount days 🔥",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onNavigateToSubjects,
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("Start Studying")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onNavigateToAnalytics,
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("View Analytics")
        }
    }
}
