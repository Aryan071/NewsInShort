package com.example.newsinshort.data.database

import androidx.room.*
import com.example.newsinshort.data.model.Article
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    
    @Query("SELECT * FROM articles ORDER BY createdAt DESC")
    fun getAllArticles(): Flow<List<Article>>
    
    @Query("SELECT * FROM articles WHERE category = :category ORDER BY createdAt DESC")
    fun getArticlesByCategory(category: String): Flow<List<Article>>
    
    @Query("SELECT * FROM articles WHERE isBookmarked = 1 ORDER BY createdAt DESC")
    fun getBookmarkedArticles(): Flow<List<Article>>
    
    @Query("SELECT * FROM articles WHERE title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%'")
    fun searchArticles(query: String): Flow<List<Article>>
    
    @Query("SELECT * FROM articles WHERE url = :url")
    suspend fun getArticleByUrl(url: String): Article?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticles(articles: List<Article>)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticle(article: Article)
    
    @Update
    suspend fun updateArticle(article: Article)
    
    @Query("UPDATE articles SET isBookmarked = :isBookmarked WHERE url = :url")
    suspend fun updateBookmarkStatus(url: String, isBookmarked: Boolean)
    
    @Query("DELETE FROM articles WHERE category = :category AND isBookmarked = 0")
    suspend fun deleteArticlesByCategory(category: String)
    
    @Query("DELETE FROM articles WHERE isBookmarked = 0 AND createdAt < :timestamp")
    suspend fun deleteOldArticles(timestamp: Long)
    
    @Query("DELETE FROM articles")
    suspend fun clearAllArticles()
}
