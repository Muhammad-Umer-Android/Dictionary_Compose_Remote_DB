package com.application.dictionary_compose_mvvm.domain.model

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: Definition.kt
 */
data class Definition(
    val antonyms: List<String>,
    val definition: String,
    val example: String?,
    val synonyms: List<String>
)