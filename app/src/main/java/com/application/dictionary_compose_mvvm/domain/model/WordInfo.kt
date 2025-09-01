package com.application.dictionary_compose_mvvm.domain.model

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: WordInfo.kt
 */
data class WordInfo(
    val meanings: List<Meaning>,
    val origin: String?,
    val phonetic: String?,
    val word: String
)