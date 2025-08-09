package com.example.newsinshort.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsinshort.data.model.Article
import com.example.newsinshort.data.repository.NewsRepository
import com.example.newsinshort.util.Constants
import com.example.newsinshort.util.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewsViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()
    
    private val _selectedCategory = MutableStateFlow(Constants.CATEGORY_ALL)
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()
    
    init {
        loadNews()
    }
    
    fun loadNews(category: String = Constants.CATEGORY_ALL, forceRefresh: Boolean = false) {
        viewModelScope.launch {
            _selectedCategory.value = category
            
            val flow = if (category == Constants.CATEGORY_ALL) {
                repository.getTopHeadlines(forceRefresh)
            } else {
                repository.getNewsByCategory(category, forceRefresh)
            }
            
            flow.collect { result ->
                when (result) {
                    is NetworkResult.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                            error = null
                        )
                    }
                    is NetworkResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            articles = result.data ?: emptyList(),
                            isLoading = false,
                            error = null
                        )
                    }
                    is NetworkResult.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }
    
    fun searchNews(query: String) {
        if (query.isBlank()) {
            loadNews(_selectedCategory.value)
            return
        }
        
        viewModelScope.launch {
            repository.searchNews(query).collect { result ->
                when (result) {
                    is NetworkResult.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                            error = null
                        )
                    }
                    is NetworkResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            articles = result.data ?: emptyList(),
                            isLoading = false,
                            error = null,
                            isSearching = true
                        )
                    }
                    is NetworkResult.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }
    
    fun toggleBookmark(article: Article) {
        viewModelScope.launch {
            repository.toggleBookmark(article)
            // Update the local state
            val updatedArticles = _uiState.value.articles.map { 
                if (it.url == article.url) {
                    it.copy(isBookmarked = !it.isBookmarked)
                } else it
            }
            _uiState.value = _uiState.value.copy(articles = updatedArticles)
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    fun onRefresh() {
        loadNews(_selectedCategory.value, forceRefresh = true)
    }
    
    fun clearSearch() {
        _uiState.value = _uiState.value.copy(isSearching = false)
        loadNews(_selectedCategory.value)
    }
}

data class NewsUiState(
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSearching: Boolean = false
)
