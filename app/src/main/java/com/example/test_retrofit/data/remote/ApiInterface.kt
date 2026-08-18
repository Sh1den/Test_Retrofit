package com.example.test_retrofit.data.remote

import com.example.test_retrofit.data.remote.dto.TestSource
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiInterface {
    @GET("profile")
    suspend fun testGet(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): List<TestSource>

    @PUT("profile/{user_id}")
    suspend fun testPut(
        @Path("user_id") id: Int,
        @Body source: TestSource
    )
    @POST("profile")
    suspend fun testPost(
        @Body source: TestSource
    )
    @GET("profile")
    suspend fun testFind(
        @Query("search") query: String
    ): List<TestSource>
    @DELETE("profile/{id}")
    suspend fun testDelete(
        @Path("id") id: Int
    )
}