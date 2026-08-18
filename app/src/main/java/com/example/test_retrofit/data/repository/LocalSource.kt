package com.example.test_retrofit.data.repository

import com.example.test_retrofit.data.local.dao.TestDao
import com.example.test_retrofit.data.local.domain.Resource
import com.example.test_retrofit.data.local.entity.ResourceEntity
import com.example.test_retrofit.data.local.mapper.toDomain
import com.example.test_retrofit.data.local.mapper.toEntity
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class LocalSource @Inject constructor(
    private val testDao: TestDao
){
    fun getLocalTestPage(page: Int): Flow<Resource>{
        return testDao.getPage(page).map{it.toDomain()}
    }
    suspend fun upsertResource(resourceEntity: ResourceEntity){
        testDao.insertResource(resourceEntity)
    }
    suspend fun deleteResource(resourceEntity: ResourceEntity){
        testDao.deleteResource(resourceEntity)
    }
}