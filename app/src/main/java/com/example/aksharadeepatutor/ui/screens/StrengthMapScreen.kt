package com.example.aksharadeepatutor.ui.screens

import android.graphics.Color
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.RadarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.RadarData
import com.github.mikephil.charting.data.RadarDataSet
import com.github.mikephil.charting.data.RadarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

import com.example.aksharadeepatutor.data.local.QuizResultEntity
import com.example.aksharadeepatutor.data.local.SubjectEntity

@Composable
fun StrengthMapScreen(
    subjects: List<SubjectEntity>,
    quizResults: List<QuizResultEntity>
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Subject Strength Map", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        if (quizResults.isEmpty()) {
            Text(
                "Take some quizzes to see your strength map!",
                style = MaterialTheme.typography.titleMedium,
                color = androidx.compose.ui.graphics.Color.Gray
            )
        }

        AndroidView(
            modifier = Modifier.fillMaxWidth().height(400.dp),
            factory = { context ->
                RadarChart(context).apply {
                    description.isEnabled = false
                    webLineWidth = 1f
                    webColor = android.graphics.Color.LTGRAY
                    webLineWidthInner = 1f
                    webColorInner = android.graphics.Color.LTGRAY
                    webAlpha = 100

                    val entries = ArrayList<RadarEntry>()
                    val subjectNames = ArrayList<String>()

                    for (subject in subjects) {
                        subjectNames.add(subject.name)
                        val subjectResults = quizResults.filter { it.subjectId == subject.id }
                        val averageScore = if (subjectResults.isNotEmpty()) {
                            val totalScore = subjectResults.sumOf { it.score }
                            val totalQuestions = subjectResults.sumOf { it.totalQuestions }
                            if (totalQuestions > 0) (totalScore.toFloat() / totalQuestions) * 100f else 0f
                        } else {
                            0f
                        }
                        entries.add(RadarEntry(averageScore))
                    }

                    val dataset = RadarDataSet(entries, "Strength (%)").apply {
                        color = android.graphics.Color.parseColor("#1E88E5")
                        fillColor = android.graphics.Color.parseColor("#1E88E5")
                        setDrawFilled(true)
                        fillAlpha = 180
                        lineWidth = 2f
                        isDrawHighlightCircleEnabled = true
                        setDrawHighlightIndicators(false)
                    }

                    val data = RadarData(dataset)
                    this.data = data

                    xAxis.valueFormatter = IndexAxisValueFormatter(subjectNames)
                    xAxis.textSize = 14f
                    xAxis.textColor = android.graphics.Color.DKGRAY

                    yAxis.setDrawLabels(false)
                    yAxis.axisMinimum = 0f
                    yAxis.axisMaximum = 100f
                    
                    invalidate()
                }
            },
            update = { chart ->
                val entries = ArrayList<RadarEntry>()
                val subjectNames = ArrayList<String>()

                for (subject in subjects) {
                    subjectNames.add(subject.name)
                    val subjectResults = quizResults.filter { it.subjectId == subject.id }
                    val averageScore = if (subjectResults.isNotEmpty()) {
                        val totalScore = subjectResults.sumOf { it.score }
                        val totalQuestions = subjectResults.sumOf { it.totalQuestions }
                        if (totalQuestions > 0) (totalScore.toFloat() / totalQuestions) * 100f else 0f
                    } else {
                        0f
                    }
                    entries.add(RadarEntry(averageScore))
                }

                val dataset = RadarDataSet(entries, "Strength (%)").apply {
                    color = android.graphics.Color.parseColor("#1E88E5")
                    fillColor = android.graphics.Color.parseColor("#1E88E5")
                    setDrawFilled(true)
                    fillAlpha = 180
                    lineWidth = 2f
                    isDrawHighlightCircleEnabled = true
                    setDrawHighlightIndicators(false)
                }
                chart.data = RadarData(dataset)
                chart.xAxis.valueFormatter = IndexAxisValueFormatter(subjectNames)
                chart.notifyDataSetChanged()
                chart.invalidate()
            }
        )
    }
}
