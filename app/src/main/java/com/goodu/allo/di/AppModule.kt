package com.goodu.allo.di

import android.content.Context
import com.goodu.allo.data.datasource.CallDataSource
import com.goodu.allo.data.datasource.CallDataSourceImpl
import com.goodu.allo.data.datasource.ContactDataSource
import com.goodu.allo.data.datasource.ContactDataSourceImpl
import com.goodu.allo.data.datasource.PreferencesDataSource
import com.goodu.allo.data.datasource.PreferencesDataSourceImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCallDataSource(callDao: com.goodu.allo.data.db.dao.CallDao): CallDataSource {
        return CallDataSourceImpl(callDao)
    }

    @Provides
    @Singleton
    fun provideContactDataSource(contactDao: com.goodu.allo.data.db.dao.ContactDao): ContactDataSource {
        return ContactDataSourceImpl(contactDao)
    }

    @Provides
    @Singleton
    fun providePreferencesDataSource(
        @ApplicationContext context: Context
    ): PreferencesDataSource {
        return PreferencesDataSourceImpl(
            context.createDataStore(name = "allo_preferences")
        )
    }
}