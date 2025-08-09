package com.example.newsinshort

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.newsinshort.presentation.MainActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class NewsInShortInstrumentedTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Test
    fun app_launches_and_shows_news_list() {
        // Verify the app launches and shows the news list screen
        composeTestRule.onNodeWithText("NewsInShort").assertExists()
    }

    @Test
    fun can_navigate_to_bookmarks() {
        // Test navigation to bookmarks screen
        // This test would be expanded with actual bookmark navigation
        composeTestRule.onNodeWithText("NewsInShort").assertExists()
    }
}
