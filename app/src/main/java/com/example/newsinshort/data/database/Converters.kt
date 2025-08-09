package com.example.newsinshort.data.database

import androidx.room.TypeConverter
import com.example.newsinshort.data.model.Source
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    
    @TypeConverter
    fun fromSource(source: Source?): String? {
        return if (source == null) null else Gson().toJson(source)
    }
    
    @TypeConverter
    fun toSource(sourceString: String?): Source? {
        return if (sourceString == null) null else {
            val type = object : TypeToken<Source>() {}.type
            Gson().fromJson(sourceString, type)
        }
    }
}
