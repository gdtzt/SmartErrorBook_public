package com.smart.errorbook.data.repository

import com.smart.errorbook.data.local.db.dao.SubjectDao
import com.smart.errorbook.data.local.db.entity.SubjectEntity
import com.smart.errorbook.domain.model.Subject
import com.smart.errorbook.domain.repository.SubjectRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SubjectRepositoryImpl(
    private val subjectDao: SubjectDao
) : SubjectRepository {

    override suspend fun addSubject(subject: Subject) {
        subjectDao.insert(subject.toEntity())
    }

    override suspend fun updateSubject(subject: Subject) {
        subjectDao.update(subject.toEntity())
    }

    override suspend fun deleteSubject(id: Long) {
        subjectDao.getById(id)?.let { subjectDao.delete(it) }
    }

    override suspend fun getSubjectById(id: Long): Subject? {
        return subjectDao.getById(id)?.toDomain()
    }

    override fun getAllSubjects(): Flow<List<Subject>> {
        return subjectDao.getAll().map { list -> list.map { it.toDomain() } }
    }

    private fun Subject.toEntity(): SubjectEntity {
        return SubjectEntity(
            id = id,
            name = name,
            color = color,
            icon = icon,
            questionCount = questionCount
        )
    }

    private fun SubjectEntity.toDomain(): Subject {
        return Subject(
            id = id,
            name = name,
            color = color,
            icon = icon,
            questionCount = questionCount
        )
    }
}