package com.example.test_retrofit.data.local.mapper

import com.example.test_retrofit.data.local.domain.Resource
import com.example.test_retrofit.data.local.entity.ResourceEntity
import com.example.test_retrofit.data.remote.dto.TestSource

fun ResourceEntity.toDomain(): Resource{
    return Resource(
        listSource = this.listSource
    )
}

fun Resource.toEntity(page: Int): ResourceEntity{
    return ResourceEntity(
        page = page,
        listSource = this.listSource
    )
}