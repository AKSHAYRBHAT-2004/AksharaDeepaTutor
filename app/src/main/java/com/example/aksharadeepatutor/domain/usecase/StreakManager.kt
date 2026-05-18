package com.example.aksharadeepatutor.domain.usecase

import com.example.aksharadeepatutor.data.local.UserEntity
import java.util.Calendar

class StreakManager {
    fun updateStreak(user: UserEntity): UserEntity {
        val currentDate = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        val lastStudyDate = user.lastStudyDate

        if (lastStudyDate == 0L) {
            // First time studying
            return user.copy(currentStreak = 1, lastStudyDate = currentDate)
        }

        val lastStudyCalendar = Calendar.getInstance().apply { timeInMillis = lastStudyDate }
        val daysDifference = ((currentDate - lastStudyCalendar.timeInMillis) / (1000 * 60 * 60 * 24)).toInt()

        return when (daysDifference) {
            0 -> user // Already studied today
            1 -> user.copy(currentStreak = user.currentStreak + 1, lastStudyDate = currentDate)
            else -> user.copy(currentStreak = 1, lastStudyDate = currentDate) // Streak broken
        }
    }
}
