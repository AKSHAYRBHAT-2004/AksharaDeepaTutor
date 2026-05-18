package com.example.aksharadeepatutor.data.model

data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

data class ChapterContent(
    val chapterId: Int,
    val title: String,
    val videoUrl: String,
    val questions: List<Question>
)

data class SubjectContent(
    val subjectId: Int,
    val chapters: List<ChapterContent>
)
