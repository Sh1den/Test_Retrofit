package com.example.test_retrofit.data.repository

import com.example.test_retrofit.data.local.domain.Resource
import com.example.test_retrofit.data.local.entity.ResourceEntity
import com.example.test_retrofit.data.local.mapper.toDomain
import com.example.test_retrofit.data.local.mapper.toEntity
import com.example.test_retrofit.data.remote.Api
import com.example.test_retrofit.data.remote.dto.TestSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

interface Repository {
    fun getPage(page: Int,limit: Int): Flow<Resource>
}


class RepositoryImpl @Inject constructor(
    private val localSource: LocalSource,
    private val networkSource: NetworkSource
): Repository{
    override fun getPage(page: Int,limit: Int): Flow<Resource> = flow{
        networkSource.getTest(page,limit).fold(
            onSuccess = { listSource ->
                localSource.upsertResource(ResourceEntity(page,listSource))
            },
            onFailure = {}
        )
        val listSource = localSource.getLocalTestPage(page)
        emitAll(listSource)
    }
}