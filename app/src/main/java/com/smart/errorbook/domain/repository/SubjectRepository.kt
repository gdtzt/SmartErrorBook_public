package com.smart.errorbook.domain.repository

import com.smart.errorbook.domain.model.Subject
import kotlinx.coroutines.flow.Flow

interface SubjectRepository {
    suspend fun addSubject(subject: Subject)
    suspend fun updateSubject(subject: Subject)
    suspend fun deleteSubject(id: Long)
    suspend fun getSubjectById(id: Long): Subject?
    fun getAllSubjects(): Flow<List<Subject>>
}