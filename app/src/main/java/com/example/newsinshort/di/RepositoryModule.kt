package com.example.newsinshort.di

import com.example.newsinshort.data.database.NewsDao
import com.example.newsinshort.data.network.NewsApiService
import com.example.newsinshort.data.repository.NewsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    
    @Provides
    @Singleton
    fun provideNewsRepository(
        apiService: NewsApiService,
        newsDao: NewsDao,
        @Named("api_key") apiKey: String
    ): NewsRepository {
        return NewsRepository(apiService, newsDao, apiKey)
    }
}
