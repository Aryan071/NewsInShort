package com.example.newsinshort.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.newsinshort.data.model.Article

@Database(
    entities = [Article::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class NewsDatabase : RoomDatabase() {
    
    abstract fun newsDao(): NewsDao
    
    companion object {
        const val DATABASE_NAME = "news_database"
    }
}
