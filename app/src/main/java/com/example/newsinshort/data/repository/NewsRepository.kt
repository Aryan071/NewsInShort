package com.example.newsinshort.data.repository

import com.example.newsinshort.data.database.NewsDao
import com.example.newsinshort.data.model.Article
import com.example.newsinshort.data.model.NewsResponse
import com.example.newsinshort.data.network.NewsApiService
import com.example.newsinshort.util.NetworkResult
import com.example.newsinshort.util.ErrorHandler
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NewsRepository @Inject constructor(
    private val apiService: NewsApiService,
    private val newsDao: NewsDao,
    private val apiKey: String
) {
    
    fun getTopHeadlines(forceRefresh: Boolean = false): Flow<NetworkResult<List<Article>>> = flow {
        emit(NetworkResult.Loading())
        
        if (!forceRefresh) {
            val localArticles = newsDao.getAllArticles()
            // Emit cached data first for better UX
            localArticles.collect { articles ->
                if (articles.isNotEmpty()) {
                    emit(NetworkResult.Success(articles))
                }
            }
        }
        
        try {
            val response = apiService.getTopHeadlines(apiKey = apiKey)
            if (response.isSuccessful) {
                response.body()?.let { newsResponse ->
                    val articles = newsResponse.articles.map { article ->
                        article.copy(category = "general")
                    }
                    newsDao.insertArticles(articles)
                    emit(NetworkResult.Success(articles))
                }
            } else {
                emit(NetworkResult.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(NetworkResult.Error(ErrorHandler.getErrorMessage(e)))
        }
    }
    
    fun getNewsByCategory(category: String, forceRefresh: Boolean = false): Flow<NetworkResult<List<Article>>> = flow {
        emit(NetworkResult.Loading())
        
        if (!forceRefresh) {
            val localArticles = newsDao.getArticlesByCategory(category)
            localArticles.collect { articles ->
                if (articles.isNotEmpty()) {
                    emit(NetworkResult.Success(articles))
                }
            }
        }
        
        try {
            val response = apiService.getTopHeadlinesByCategory(category = category, apiKey = apiKey)
            if (response.isSuccessful) {
                response.body()?.let { newsResponse ->
                    val articles = newsResponse.articles.map { article ->
                        article.copy(category = category)
                    }
                    newsDao.deleteArticlesByCategory(category)
                    newsDao.insertArticles(articles)
                    emit(NetworkResult.Success(articles))
                }
            } else {
                emit(NetworkResult.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(NetworkResult.Error(ErrorHandler.getErrorMessage(e)))
        }
    }
    
    fun searchNews(query: String): Flow<NetworkResult<List<Article>>> = flow {
        emit(NetworkResult.Loading())
        
        try {
            val response = apiService.searchNews(query = query, apiKey = apiKey)
            if (response.isSuccessful) {
                response.body()?.let { newsResponse ->
                    emit(NetworkResult.Success(newsResponse.articles))
                }
            } else {
                emit(NetworkResult.Error(response.message()))
            }
        } catch (e: Exception) {
            emit(NetworkResult.Error(ErrorHandler.getErrorMessage(e)))
        }
    }
    
    fun getBookmarkedArticles(): Flow<List<Article>> = newsDao.getBookmarkedArticles()
    
    suspend fun toggleBookmark(article: Article) {
        val updatedArticle = article.copy(isBookmarked = !article.isBookmarked)
        newsDao.updateArticle(updatedArticle)
    }
    
    suspend fun getArticleByUrl(url: String): Article? = newsDao.getArticleByUrl(url)
    
    fun searchLocalArticles(query: String): Flow<List<Article>> = newsDao.searchArticles(query)
}
