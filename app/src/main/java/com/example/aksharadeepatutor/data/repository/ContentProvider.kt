package com.example.aksharadeepatutor.data.repository

import com.example.aksharadeepatutor.data.model.ChapterContent
import com.example.aksharadeepatutor.data.model.SubjectContent

object ContentProvider {

    val subjects = listOf(
        SubjectContent(1, AlgebraContent.chapters),
        SubjectContent(2, PhysicsContent.chapters),
        SubjectContent(3, ChemistryContent.chapters)
    )

    fun getChapterContent(subjectId: Int, chapterId: Int): ChapterContent? {
        val subject = subjects.find { it.subjectId == subjectId }
        return subject?.chapters?.find { it.chapterId == chapterId }
    }
}
