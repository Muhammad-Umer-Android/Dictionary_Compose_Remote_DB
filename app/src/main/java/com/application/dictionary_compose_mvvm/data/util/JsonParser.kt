package com.application.dictionary_compose_mvvm.data.util

import java.lang.reflect.Type

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: JsonParser.kt
 */
interface JsonParser {

    fun <T> fromJson(json: String, type: Type): T?

    fun <T> toJson(obj: T, type: Type): String?
}