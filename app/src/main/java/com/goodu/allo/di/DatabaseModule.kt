package com.goodu.allo.di

import android.content.Context
import com.goodu.allo.data.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun provideCallDao(database: AppDatabase): com.goodu.allo.data.db.dao.CallDao {
        return database.callDao()
    }

    @Provides
    @Singleton
    fun provideContactDao(database: AppDatabase): com.goodu.allo.data.db.dao.ContactDao {
        return database.contactDao()
    }
}