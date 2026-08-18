package com.example.test_retrofit.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.test_retrofit.data.local.dao.TestDao
import com.example.test_retrofit.data.local.domain.Resource

@Database(
    entities = [Resource::class],
    version = 1
)
abstract class Database : RoomDatabase() {
    abstract fun resourceDao(): TestDao
}