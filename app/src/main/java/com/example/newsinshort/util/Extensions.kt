package com.example.newsinshort.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import java.text.SimpleDateFormat
import java.util.*

/**
 * Extension functions and utilities for the app
 */

// Date formatting extension
fun String.formatDate(): String {
    return try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
        val outputFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        val date = inputFormat.parse(this)
        outputFormat.format(date ?: Date())
    } catch (e: Exception) {
        this
    }
}

// Time ago extension
fun String.timeAgo(): String {
    return try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
        val date = inputFormat.parse(this)
        val now = Date()
        val diffInMillis = now.time - (date?.time ?: 0)
        
        when {
            diffInMillis < 60000 -> "Just now"
            diffInMillis < 3600000 -> "${diffInMillis / 60000}m ago"
            diffInMillis < 86400000 -> "${diffInMillis / 3600000}h ago"
            else -> "${diffInMillis / 86400000}d ago"
        }
    } catch (e: Exception) {
        this
    }
}

// Lifecycle-aware composable
@Composable
fun LifecycleAware(
    lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current,
    onEvent: (Lifecycle.Event) -> Unit
) {
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            onEvent(event)
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }
}

// Safe string operations
fun String?.orEmpty(): String = this ?: ""

fun String?.isNotNullOrEmpty(): Boolean = !this.isNullOrEmpty()

// List extensions
fun <T> List<T>.safe(index: Int): T? = if (index in indices) this[index] else null

// URL validation
fun String.isValidUrl(): Boolean {
    return try {
        java.net.URL(this).toURI()
        true
    } catch (e: Exception) {
        false
    }
}
