package com.example.newsinshort.util

import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object ErrorHandler {
    
    fun getErrorMessage(throwable: Throwable): String {
        return when (throwable) {
            is IOException -> "Network error. Please check your internet connection."
            is SocketTimeoutException -> "Request timeout. Please try again."
            is UnknownHostException -> "No internet connection. Please check your network."
            is HttpException -> {
                when (throwable.code()) {
                    400 -> "Bad request. Please try again."
                    401 -> "Unauthorized. Please check your API key."
                    403 -> "Forbidden. Access denied."
                    404 -> "Content not found."
                    429 -> "Too many requests. Please try again later."
                    500 -> "Server error. Please try again later."
                    502, 503, 504 -> "Service temporarily unavailable."
                    else -> "Something went wrong. Please try again."
                }
            }
            else -> throwable.message ?: "Unknown error occurred"
        }
    }
}

sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null
) {
    class Success<T>(data: T) : Resource<T>(data)
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
    class Loading<T>(data: T? = null) : Resource<T>(data)
}
