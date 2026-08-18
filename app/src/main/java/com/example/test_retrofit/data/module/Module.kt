package com.example.test_retrofit.data.module

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.test_retrofit.data.local.dao.TestDao
import com.example.test_retrofit.data.local.database.Database
import com.example.test_retrofit.data.remote.Api
import com.example.test_retrofit.data.repository.RepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object Module {
    @Singleton
    @Provides
    fun getDatabase(@ApplicationContext context: Context): Database{
        return Room.databaseBuilder(
            context = context,
            klass = Database::class.java,
            name = "testDatabase"
        ).build()
    }
    @Singleton
    @Provides
    fun getTestDao(database: Database): TestDao{
        return database.resourceDao()
    }
}