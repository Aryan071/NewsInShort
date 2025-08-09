package com.example.newsinshort.presentation.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.newsinshort.data.model.Article
import com.example.newsinshort.data.model.Source
import com.example.newsinshort.data.repository.NewsRepository
import com.example.newsinshort.util.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class NewsViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Mock
    private lateinit var repository: NewsRepository

    private lateinit var viewModel: NewsViewModel
    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadNews updates uiState with success result`() = runTest {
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
        val successFlow = flowOf(NetworkResult.Success(articles))
        whenever(repository.getTopHeadlines(false)).thenReturn(successFlow)

        // When
        viewModel = NewsViewModel(repository)

        // Then
        assert(!viewModel.uiState.value.isLoading)
        assert(viewModel.uiState.value.articles == articles)
        assert(viewModel.uiState.value.error == null)
    }

    @Test
    fun `loadNews updates uiState with error result`() = runTest {
        // Given
        val errorMessage = "Network error"
        val errorFlow = flowOf(NetworkResult.Error<List<Article>>(errorMessage))
        whenever(repository.getTopHeadlines(false)).thenReturn(errorFlow)

        // When
        viewModel = NewsViewModel(repository)

        // Then
        assert(!viewModel.uiState.value.isLoading)
        assert(viewModel.uiState.value.articles.isEmpty())
        assert(viewModel.uiState.value.error == errorMessage)
    }
}
