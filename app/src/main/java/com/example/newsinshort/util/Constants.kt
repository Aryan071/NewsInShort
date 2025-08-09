package com.example.newsinshort.util

object Constants {
    const val BASE_URL = "https://newsapi.org/"
    const val CONNECT_TIMEOUT = 15L
    const val READ_TIMEOUT = 15L
    const val WRITE_TIMEOUT = 15L
    
    // Category constants
    const val CATEGORY_ALL = "all"
    const val CATEGORY_GENERAL = "general"
    const val CATEGORY_BUSINESS = "business"
    const val CATEGORY_ENTERTAINMENT = "entertainment"
    const val CATEGORY_HEALTH = "health"
    const val CATEGORY_SCIENCE = "science"
    const val CATEGORY_SPORTS = "sports"
    const val CATEGORY_TECHNOLOGY = "technology"
    
    // Cache durations
    const val CACHE_DURATION_HOURS = 1L
    const val OLD_ARTICLES_THRESHOLD_DAYS = 7L
    
    // Pagination
    const val PAGE_SIZE = 20
    const val INITIAL_PAGE = 1
}

object CategoryConstants {
    val categories = listOf(
        Triple(Constants.CATEGORY_ALL, "All", "https://images.unsplash.com/photo-1588681664899-f142ff2dc9b1?crop=entropy&cs=tinysrgb&fm=jpg&ixlib=rb-1.2.1&q=80&raw_url=true&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=1074"),
        Triple(Constants.CATEGORY_TECHNOLOGY, "Technology", "https://images.unsplash.com/photo-1461749280684-dccba630e2f6?crop=entropy&cs=tinysrgb&fm=jpg&ixlib=rb-1.2.1&q=80&raw_url=true&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=1169"),
        Triple(Constants.CATEGORY_SCIENCE, "Science", "https://media.istockphoto.com/photos/medical-science-laboratory-handsome-latin-male-scientist-writes-picture-id1346675624?s=612x612"),
        Triple(Constants.CATEGORY_SPORTS, "Sports", "https://media.istockphoto.com/photos/cricket-batsman-about-to-strike-ball-picture-id180868820?s=612x612"),
        Triple(Constants.CATEGORY_GENERAL, "General", "https://media.istockphoto.com/photos/headline-picture-id184625088"),
        Triple(Constants.CATEGORY_BUSINESS, "Business", "https://images.unsplash.com/photo-1584964139384-8baf818ba6c8?crop=entropy&cs=tinysrgb&fm=jpg&ixlib=rb-1.2.1&q=80&raw_url=true&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=1974"),
        Triple(Constants.CATEGORY_ENTERTAINMENT, "Entertainment", "https://media.istockphoto.com/photos/party-people-enjoy-concert-at-festival-summer-music-festival-picture-id1324561072"),
        Triple(Constants.CATEGORY_HEALTH, "Health", "https://media.istockphoto.com/photos/fresh-vegetables-and-legumes-in-wooden-box-picture-id1025179654?s=612x612")
    )
}
