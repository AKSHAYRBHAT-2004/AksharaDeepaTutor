package com.example.aksharadeepatutor.data.repository

import com.example.aksharadeepatutor.data.local.AppDao
import com.example.aksharadeepatutor.data.local.QuizResultEntity
import com.example.aksharadeepatutor.data.local.SubjectEntity
import com.example.aksharadeepatutor.data.local.UserEntity
import kotlinx.coroutines.flow.Flow

class AppRepository(private val appDao: AppDao) {

    val user: Flow<UserEntity?> = appDao.getUser()
    val allSubjects: Flow<List<SubjectEntity>> = appDao.getAllSubjects()
    val allQuizResults: Flow<List<QuizResultEntity>> = appDao.getAllQuizResults()

    suspend fun saveUser(userEntity: UserEntity) {
        appDao.insertUser(userEntity)
    }

    suspend fun saveSubjects(subjects: List<SubjectEntity>) {
        appDao.insertSubjects(subjects)
    }

    suspend fun saveQuizResult(result: QuizResultEntity) {
        appDao.insertQuizResult(result)
    }

    fun getQuizResultsForSubject(subjectId: Int): Flow<List<QuizResultEntity>> {
        return appDao.getQuizResultsForSubject(subjectId)
    }
}
