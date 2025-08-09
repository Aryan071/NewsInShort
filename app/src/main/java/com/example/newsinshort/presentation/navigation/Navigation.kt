package com.example.newsinshort.presentation.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.newsinshort.data.model.Article
import com.example.newsinshort.data.model.Source
import com.example.newsinshort.presentation.ui.screens.BookmarkScreen
import com.example.newsinshort.presentation.ui.screens.NewsDetailScreen
import com.example.newsinshort.presentation.ui.screens.NewsListScreen

@Composable
fun NewsNavigation(
    navController: NavHostController = rememberNavController()
) {
    // Simple state management for article passing
    var selectedArticle by remember { mutableStateOf<Article?>(null) }
    
    NavHost(
        navController = navController,
        startDestination = Screen.NewsList.route
    ) {
        composable(Screen.NewsList.route) {
            NewsListScreen(
                onArticleClick = { article ->
                    selectedArticle = article
                    navController.navigate(Screen.NewsDetail.route)
                },
                onBookmarksClick = {
                    navController.navigate(Screen.Bookmarks.route)
                }
            )
        }
        
        composable(Screen.NewsDetail.route) {
            val article = selectedArticle ?: Article(
                url = "https://example.com",
                title = "Article not found",
                description = "The selected article could not be loaded.",
                imageUrl = null,
                content = "Please go back and try again.",
                publishedAt = null,
                source = Source(null, "NewsInShort")
            )
            
            NewsDetailScreen(
                article = article,
                onBackClick = { 
                    selectedArticle = null
                    navController.popBackStack() 
                }
            )
        }
        
        composable(Screen.Bookmarks.route) {
            BookmarkScreen(
                onBackClick = { navController.popBackStack() },
                onArticleClick = { article ->
                    selectedArticle = article
                    navController.navigate(Screen.NewsDetail.route)
                }
            )
        }
    }
}

sealed class Screen(val route: String) {
    object NewsList : Screen("news_list")
    object NewsDetail : Screen("news_detail")
    object Bookmarks : Screen("bookmarks")
}
