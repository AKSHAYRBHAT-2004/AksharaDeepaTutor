package com.example.aksharadeepatutor.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.aksharadeepatutor.data.repository.ContentProvider

@Composable
fun ChapterListScreen(
    subjectId: Int,
    subjectName: String,
    totalChapters: Int,
    onChapterClick: (Int) -> Unit
) {
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "$subjectName Chapters",
            style = MaterialTheme.typography.headlineLarge
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(totalChapters) { index ->
                val chapterNumber = index + 1
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        val chapterContent = ContentProvider.getChapterContent(subjectId, chapterNumber)
                        val title = chapterContent?.title ?: "Chapter $chapterNumber"
                        
                        Text(text = "$chapterNumber. $title", style = MaterialTheme.typography.titleLarge)
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = { 
                                    val videoUrl = chapterContent?.videoUrl ?: "https://www.youtube.com"
                                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl))
                                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    context.startActivity(intent)
                                }
                            ) {
                                Text("Watch Video")
                            }

                            Button(
                                onClick = { onChapterClick(chapterNumber) },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                            ) {
                                Text("Take Quiz")
                            }
                        }
                    }
                }
            }
        }
    }
}
