package com.example.test_retrofit

import com.example.test_retrofit.data.remote.Api
import com.example.test_retrofit.data.remote.dto.TestSource
import kotlinx.coroutines.runBlocking
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    private var api: Api = Api()

    @Test
    fun putTest() = runBlocking {
        val testSource = TestSource(id = 2, crateAt = "asdad", name = "aboba")
        print(api.instant.testPut(testSource.id,testSource))
    }
    @Test
    fun deleteTest() = runBlocking {
        print(api.instant.testDelete(1))
    }
    @Test
    fun testGet() = runBlocking {
        print(api.instant.testGet(page = 1, limit = 10))
    }
}