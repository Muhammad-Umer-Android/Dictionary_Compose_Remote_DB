package com.application.dictionary_compose_mvvm.data.util

import com.google.gson.Gson
import java.lang.reflect.Type

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: GsonParser.kt
 */
class GsonParser(
    private val gson: Gson
): JsonParser {

    override fun <T> fromJson(json: String, type: Type): T? {
        return gson.fromJson(json, type)
    }

    override fun <T> toJson(obj: T, type: Type): String? {
        return gson.toJson(obj, type)
    }
}