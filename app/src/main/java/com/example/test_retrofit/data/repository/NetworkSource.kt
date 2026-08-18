package com.example.test_retrofit.data.repository

import com.example.test_retrofit.data.remote.Api
import com.example.test_retrofit.data.remote.dto.TestSource
import javax.inject.Inject

class NetworkSource @Inject constructor(
    private val api: Api
){
    suspend fun getTest(
        page: Int = 0,
        limit: Int = 20
    ): Result<List<TestSource>> {
        try {
            val data = api.instant.testGet(page, limit)
            return Result.success(data)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}