package com.smart.errorbook.data.repository

import com.smart.errorbook.data.local.db.dao.TagDao
import com.smart.errorbook.data.local.db.entity.TagEntity
import com.smart.errorbook.domain.model.Tag
import com.smart.errorbook.domain.repository.TagRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TagRepositoryImpl(
    private val tagDao: TagDao
) : TagRepository {

    override suspend fun addTag(tag: Tag) {
        tagDao.insert(tag.toEntity())
    }

    override suspend fun updateTag(tag: Tag) {
        tagDao.update(tag.toEntity())
    }

    override suspend fun deleteTag(id: Long) {
        tagDao.getById(id)?.let { tagDao.delete(it) }
    }

    override suspend fun getTagById(id: Long): Tag? {
        return tagDao.getById(id)?.toDomain()
    }

    override fun getAllTags(): Flow<List<Tag>> {
        return tagDao.getAll().map { list -> list.map { it.toDomain() } }
    }

    private fun Tag.toEntity(): TagEntity {
        return TagEntity(
            id = id,
            name = name,
            color = color,
            questionCount = questionCount
        )
    }

    private fun TagEntity.toDomain(): Tag {
        return Tag(
            id = id,
            name = name,
            color = color,
            questionCount = questionCount
        )
    }
}