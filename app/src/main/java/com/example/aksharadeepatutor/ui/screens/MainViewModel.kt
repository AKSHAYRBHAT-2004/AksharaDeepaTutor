package com.example.aksharadeepatutor.ui.screens

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aksharadeepatutor.data.local.AppDatabase
import com.example.aksharadeepatutor.data.local.QuizResultEntity
import com.example.aksharadeepatutor.data.local.SubjectEntity
import com.example.aksharadeepatutor.data.local.UserEntity
import com.example.aksharadeepatutor.data.repository.AppRepository
import com.example.aksharadeepatutor.domain.usecase.AiSuggestionEngine
import com.example.aksharadeepatutor.domain.usecase.StreakManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AppRepository
    private val streakManager = StreakManager()
    val aiEngine = AiSuggestionEngine()

    private val _userState = MutableStateFlow<UserEntity?>(null)
    val userState: StateFlow<UserEntity?> = _userState

    private val _subjects = MutableStateFlow<List<SubjectEntity>>(emptyList())
    val subjects: StateFlow<List<SubjectEntity>> = _subjects

    private val _quizResults = MutableStateFlow<List<QuizResultEntity>>(emptyList())
    val quizResults: StateFlow<List<QuizResultEntity>> = _quizResults

    init {
        val database = AppDatabase.getDatabase(application)
        repository = AppRepository(database.appDao())

        viewModelScope.launch {
            repository.user.collect { user ->
                _userState.value = user
            }
        }

        viewModelScope.launch {
            repository.allSubjects.collect { subjs ->
                if (subjs.isEmpty()) {
                    loadSampleSubjects()
                } else {
                    _subjects.value = subjs
                }
            }
        }

        viewModelScope.launch {
            repository.allQuizResults.collect { results ->
                _quizResults.value = results
            }
        }
    }

    private fun loadSampleSubjects() {
        val sampleData = listOf(
            SubjectEntity(name = "Algebra", description = "Learn variables and equations", totalChapters = 5),
            SubjectEntity(name = "Physics", description = "Mechanics and thermodynamics", totalChapters = 8),
            SubjectEntity(name = "Chemistry", description = "Organic and inorganic", totalChapters = 6)
        )
        viewModelScope.launch {
            repository.saveSubjects(sampleData)
        }
    }

    fun login(name: String) {
        viewModelScope.launch {
            var currentUser = repository.user.first()
            if (currentUser == null) {
                currentUser = UserEntity(name = name)
            } else {
                currentUser = currentUser.copy(name = name)
            }
            currentUser = streakManager.updateStreak(currentUser)
            repository.saveUser(currentUser)
        }
    }

    fun saveQuizResult(subjectId: Int, score: Int, total: Int, chapter: Int) {
        viewModelScope.launch {
            val result = QuizResultEntity(
                subjectId = subjectId,
                score = score,
                totalQuestions = total,
                timestamp = System.currentTimeMillis(),
                chapterAttempted = chapter
            )
            repository.saveQuizResult(result)
        }
    }

    fun getAiSuggestion(subjectId: Int): String {
        var suggestion = "Keep studying!"
        viewModelScope.launch {
            val subject = repository.allSubjects.first().find { it.id == subjectId }
            if (subject != null) {
                val results = repository.getQuizResultsForSubject(subjectId).first()
                suggestion = aiEngine.generateSuggestion(results, subject)
            }
        }
        return suggestion
    }
}
