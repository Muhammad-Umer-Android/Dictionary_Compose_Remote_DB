package com.application.dictionary_compose_mvvm.domain.util

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: Resource.kt
 */
typealias SimpleResource = Resource<Unit>

sealed class Resource<T>(val data: T? = null, val message: String? = null) {
    class Loading<T>(data: T? = null): Resource<T>(data)
    class Success<T>(data: T?): Resource<T>(data)
    class Error<T>(message: String, data: T? = null): Resource<T>(data, message)
}