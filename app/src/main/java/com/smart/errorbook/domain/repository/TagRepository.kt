package com.smart.errorbook.domain.repository

import com.smart.errorbook.domain.model.Tag
import kotlinx.coroutines.flow.Flow

interface TagRepository {
    suspend fun addTag(tag: Tag)
    suspend fun updateTag(tag: Tag)
    suspend fun deleteTag(id: Long)
    suspend fun getTagById(id: Long): Tag?
    fun getAllTags(): Flow<List<Tag>>
}