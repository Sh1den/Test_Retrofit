package com.example.test_retrofit.data.local.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.test_retrofit.data.remote.dto.TestSource

@Entity
data class ResourceEntity(
    @PrimaryKey(false)
    val page: Int,
    val listSource: List<TestSource>
)