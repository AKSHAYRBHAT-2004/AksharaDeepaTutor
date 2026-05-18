package com.example.aksharadeepatutor.ui.screens

import android.graphics.Color
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.PercentFormatter

import com.example.aksharadeepatutor.data.local.QuizResultEntity
import com.example.aksharadeepatutor.data.local.SubjectEntity

@Composable
fun ProgressAnalyticsScreen(
    subjects: List<SubjectEntity>,
    quizResults: List<QuizResultEntity>
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Overall Progress", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        if (quizResults.isEmpty()) {
            Text(
                "Take some quizzes to see your progress report!",
                style = MaterialTheme.typography.titleMedium,
                color = androidx.compose.ui.graphics.Color.Gray
            )
        }

        // Summary cards
        for (subject in subjects) {
            val subjectResults = quizResults.filter { it.subjectId == subject.id }
            val attempts = subjectResults.size
            val avgPercent = if (subjectResults.isNotEmpty()) {
                val totalScore = subjectResults.sumOf { it.score }
                val totalQuestions = subjectResults.sumOf { it.totalQuestions }
                if (totalQuestions > 0) (totalScore * 100) / totalQuestions else 0
            } else 0

            Text(
                text = "${subject.name}: $attempts quizzes taken | Avg Score: $avgPercent%",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        AndroidView(
            modifier = Modifier.fillMaxWidth().height(400.dp),
            factory = { context ->
                PieChart(context).apply {
                    description.isEnabled = false
                    isDrawHoleEnabled = true
                    setHoleColor(android.graphics.Color.TRANSPARENT)
                    setTransparentCircleColor(android.graphics.Color.WHITE)
                    setTransparentCircleAlpha(110)
                    holeRadius = 58f
                    transparentCircleRadius = 61f
                    setDrawCenterText(true)
                    centerText = "Score %\nper Subject"
                    setUsePercentValues(true)

                    updatePieData(this, subjects, quizResults)
                }
            },
            update = { chart ->
                updatePieData(chart, subjects, quizResults)
            }
        )
    }
}

private fun updatePieData(
    chart: PieChart,
    subjects: List<SubjectEntity>,
    quizResults: List<QuizResultEntity>
) {
    val entries = ArrayList<PieEntry>()

    for (subject in subjects) {
        val subjectResults = quizResults.filter { it.subjectId == subject.id }
        val avgPercent = if (subjectResults.isNotEmpty()) {
            val totalScore = subjectResults.sumOf { it.score }
            val totalQuestions = subjectResults.sumOf { it.totalQuestions }
            if (totalQuestions > 0) (totalScore.toFloat() / totalQuestions) * 100f else 0f
        } else {
            0f
        }
        entries.add(PieEntry(avgPercent, subject.name))
    }

    val hasData = entries.any { it.value > 0f }
    if (!hasData) {
        entries.clear()
        entries.add(PieEntry(1f, "No Data Yet"))
    }

    val dataset = PieDataSet(entries, "").apply {
        colors = listOf(
            android.graphics.Color.parseColor("#1E88E5"),
            android.graphics.Color.parseColor("#4CAF50"),
            android.graphics.Color.parseColor("#FF9800"),
            android.graphics.Color.parseColor("#F44336")
        )
        valueTextSize = 14f
        valueTextColor = android.graphics.Color.WHITE
        valueFormatter = PercentFormatter(chart)
    }

    chart.data = PieData(dataset)
    chart.notifyDataSetChanged()
    chart.invalidate()
}
