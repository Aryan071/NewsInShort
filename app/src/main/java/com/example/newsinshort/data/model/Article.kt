package com.example.newsinshort.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "articles")
data class Article(
    @PrimaryKey
    val url: String,
    val title: String?,
    val description: String?,
    @SerializedName("urlToImage")
    val imageUrl: String?,
    val content: String?,
    val publishedAt: String?,
    val source: Source?,
    val category: String = "general",
    val isBookmarked: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable

@Parcelize
data class Source(
    val id: String?,
    val name: String?
) : Parcelable
