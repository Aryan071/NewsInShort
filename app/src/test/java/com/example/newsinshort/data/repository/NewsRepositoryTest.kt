package com.example.newsinshort.data.repository

import com.example.newsinshort.data.database.NewsDao
import com.example.newsinshort.data.model.Article
import com.example.newsinshort.data.model.NewsResponse
import com.example.newsinshort.data.model.Source
import com.example.newsinshort.data.network.NewsApiService
import com.example.newsinshort.util.NetworkResult
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever
import retrofit2.Response

class NewsRepositoryTest {

    @Mock
    private lateinit var apiService: NewsApiService

    @Mock
    private lateinit var newsDao: NewsDao

    private lateinit var repository: NewsRepository
    private val apiKey = "test_api_key"

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        repository = NewsRepository(apiService, newsDao, apiKey)
    }

    @Test
    fun `getTopHeadlines returns success when api call succeeds`() = runTest {
        // Given
        val articles = listOf(
            Article(
                url = "test-url",
                title = "Test Title",
                description = "Test Description",
                imageUrl = "test-image-url",
                content = "Test Content",
                publishedAt = "2024-01-01",
                source = Source("test-id", "Test Source")
            )
        )
        val newsResponse = NewsResponse("ok", 1, articles)
        val response = Response.success(newsResponse)

        whenever(newsDao.getAllArticles()).thenReturn(flowOf(emptyList()))
        whenever(apiService.getTopHeadlines(apiKey = apiKey)).thenReturn(response)

        // When
        val results = repository.getTopHeadlines().toList()

        // Then
        assert(results.size >= 2) // Loading + Success
        assert(results.last() is NetworkResult.Success)
        assert((results.last() as NetworkResult.Success).data == articles)
    }

    @Test
    fun `getTopHeadlines returns error when api call fails`() = runTest {
        // Given
        val errorResponse = Response.error<NewsResponse>(404, okhttp3.ResponseBody.create(null, "Not Found"))

        whenever(newsDao.getAllArticles()).thenReturn(flowOf(emptyList()))
        whenever(apiService.getTopHeadlines(apiKey = apiKey)).thenReturn(errorResponse)

        // When
        val results = repository.getTopHeadlines().toList()

        // Then
        assert(results.last() is NetworkResult.Error)
    }
}
