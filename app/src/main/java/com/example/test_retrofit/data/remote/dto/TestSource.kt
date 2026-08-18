package com.example.test_retrofit.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TestSource(
    @SerializedName("id")
    val idSource: Int,
    @SerializedName("created_at")
    val crateAt: String,
    val name: String
)