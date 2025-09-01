package com.application.dictionary_compose_mvvm.data.local

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.application.dictionary_compose_mvvm.data.util.JsonParser
import com.application.dictionary_compose_mvvm.domain.model.Meaning
import com.google.gson.reflect.TypeToken

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: Converters.kt
 */
@ProvidedTypeConverter
class Converters(
    private val jsonParser: JsonParser
) {
    @TypeConverter
    fun fromMeaningsJson(json: String): List<Meaning> {
        return jsonParser.fromJson<ArrayList<Meaning>>(
            json,
            object : TypeToken<ArrayList<Meaning>>(){}.type
        ) ?: emptyList()
    }

    @TypeConverter
    fun toMeaningsJson(meanings: List<Meaning>): String {
        return jsonParser.toJson(
            meanings,
            object : TypeToken<ArrayList<Meaning>>(){}.type
        ) ?: "[]"
    }
}