package com.example.newsinshort.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsinshort.data.model.Article
import com.example.newsinshort.data.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookmarkViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(BookmarkUiState())
    val uiState: StateFlow<BookmarkUiState> = _uiState.asStateFlow()
    
    init {
        loadBookmarkedArticles()
    }
    
    private fun loadBookmarkedArticles() {
        viewModelScope.launch {
            repository.getBookmarkedArticles().collect { articles ->
                _uiState.value = _uiState.value.copy(
                    bookmarkedArticles = articles,
                    isLoading = false
                )
            }
        }
    }
    
    fun removeBookmark(article: Article) {
        viewModelScope.launch {
            repository.toggleBookmark(article)
        }
    }
}

data class BookmarkUiState(
    val bookmarkedArticles: List<Article> = emptyList(),
    val isLoading: Boolean = true
)
