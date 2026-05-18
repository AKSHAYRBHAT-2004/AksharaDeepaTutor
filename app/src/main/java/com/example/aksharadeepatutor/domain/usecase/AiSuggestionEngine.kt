package com.example.aksharadeepatutor.domain.usecase

import com.example.aksharadeepatutor.data.local.QuizResultEntity
import com.example.aksharadeepatutor.data.local.SubjectEntity

class AiSuggestionEngine {
    
    fun generateSuggestion(recentResults: List<QuizResultEntity>, subject: SubjectEntity): String {
        if (recentResults.isEmpty()) {
            return "Start by taking a quiz in ${subject.name} to get personalized study suggestions!"
        }

        val latestResult = recentResults.first()
        val percentage = (latestResult.score.toFloat() / latestResult.totalQuestions) * 100

        return when {
            percentage < 50 -> "You are weak in ${subject.name} Chapter ${latestResult.chapterAttempted}. Please revise this chapter thoroughly."
            percentage < 80 -> "Good effort in ${subject.name} Chapter ${latestResult.chapterAttempted}, but you can improve. Try reviewing the tricky questions."
            else -> "Excellent work in ${subject.name}! You have mastered Chapter ${latestResult.chapterAttempted}. Ready for the next one?"
        }
    }
}
