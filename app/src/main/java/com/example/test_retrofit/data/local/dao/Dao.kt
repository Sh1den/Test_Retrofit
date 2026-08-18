package com.example.test_retrofit.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import com.example.test_retrofit.data.local.entity.ResourceEntity
import com.example.test_retrofit.data.remote.dto.TestSource
import kotlinx.coroutines.flow.Flow

@Dao
interface TestDao {
    @Query("Select * from ResourceEntity Where page = :page")
    fun getPage(page: Int): Flow<ResourceEntity>

    @Upsert
    suspend fun insertResource(resourceEntity: ResourceEntity)

    @Delete
    suspend fun deleteResource(resourceEntity: ResourceEntity)

}