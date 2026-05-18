package com.example.aksharadeepatutor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aksharadeepatutor.ui.screens.*
import com.example.aksharadeepatutor.ui.theme.AksharaDeepaTutorTheme
import com.example.aksharadeepatutor.utils.TextToSpeechHelper

class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels()
    private lateinit var ttsHelper: TextToSpeechHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ttsHelper = TextToSpeechHelper(this)

        setContent {
            AksharaDeepaTutorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(mainViewModel, ttsHelper)
                }
            }
        }
    }

    override fun onDestroy() {
        if (::ttsHelper.isInitialized) {
            ttsHelper.shutdown()
        }
        super.onDestroy()
    }
}

@Composable
fun AppNavigation(viewModel: MainViewModel, ttsHelper: TextToSpeechHelper) {
    val navController = rememberNavController()
    val userState by viewModel.userState.collectAsState()
    val subjects by viewModel.subjects.collectAsState()
    val quizResults by viewModel.quizResults.collectAsState()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onNavigateToNext = {
                if (userState != null) {
                    navController.navigate("dashboard") {
                        popUpTo("splash") { inclusive = true }
                    }
                } else {
                    navController.navigate("login") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            })
        }

        composable("login") {
            LoginScreen(onLoginSuccess = { name ->
                viewModel.login(name)
                navController.navigate("dashboard") {
                    popUpTo("login") { inclusive = true }
                }
            })
        }

        composable("dashboard") {
            DashboardScreen(
                userName = userState?.name ?: "Student",
                streakCount = userState?.currentStreak ?: 0,
                onNavigateToSubjects = { navController.navigate("subjects") },
                onNavigateToAnalytics = { navController.navigate("analytics_hub") }
            )
        }

        composable("subjects") {
            SubjectListScreen(
                subjects = subjects,
                onSubjectClick = { subjectId ->
                    navController.navigate("chapters/$subjectId")
                }
            )
        }

        composable("chapters/{subjectId}") { backStackEntry ->
            val subjectId = backStackEntry.arguments?.getString("subjectId")?.toIntOrNull() ?: 1
            val subject = subjects.find { it.id == subjectId }
            if (subject != null) {
                ChapterListScreen(
                    subjectId = subjectId,
                    subjectName = subject.name,
                    totalChapters = subject.totalChapters,
                    onChapterClick = { chapterId ->
                        navController.navigate("quiz/$subjectId/$chapterId")
                    }
                )
            }
        }

        composable("quiz/{subjectId}/{chapterId}") { backStackEntry ->
            val subjectId = backStackEntry.arguments?.getString("subjectId")?.toIntOrNull() ?: 1
            val chapterId = backStackEntry.arguments?.getString("chapterId")?.toIntOrNull() ?: 1
            val subjectName = subjects.find { it.id == subjectId }?.name ?: "Subject"
            
            val questions = com.example.aksharadeepatutor.data.repository.ContentProvider.getChapterContent(subjectId, chapterId)?.questions ?: emptyList()

            QuizScreen(
                subjectName = "$subjectName - Chapter $chapterId",
                questions = questions,
                onQuizComplete = { score, total ->
                    viewModel.saveQuizResult(subjectId, score, total, chapterId)
                    val suggestion = viewModel.getAiSuggestion(subjectId)
                    navController.navigate("results/$score/$total?suggestion=$suggestion") {
                        popUpTo("quiz/$subjectId/$chapterId") { inclusive = true }
                    }
                },
                onReadAloud = { text ->
                    ttsHelper.speak(text)
                }
            )
        }

        composable("results/{score}/{total}?suggestion={suggestion}") { backStackEntry ->
            val score = backStackEntry.arguments?.getString("score")?.toIntOrNull() ?: 0
            val total = backStackEntry.arguments?.getString("total")?.toIntOrNull() ?: 0
            val suggestion = backStackEntry.arguments?.getString("suggestion") ?: "Good job!"

            ResultsScreen(
                score = score,
                total = total,
                aiSuggestion = suggestion,
                onNavigateHome = {
                    navController.navigate("dashboard") {
                        popUpTo(0)
                    }
                }
            )
        }

        composable("analytics_hub") {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Button(onClick = { navController.navigate("strength_map") }) {
                    Text("View Strength Map (Radar)")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { navController.navigate("progress_analytics") }) {
                    Text("View Progress (Pie Chart)")
                }
            }
        }

        composable("strength_map") {
            StrengthMapScreen(subjects, quizResults)
        }

        composable("progress_analytics") {
            ProgressAnalyticsScreen(subjects, quizResults)
        }
    }
}
