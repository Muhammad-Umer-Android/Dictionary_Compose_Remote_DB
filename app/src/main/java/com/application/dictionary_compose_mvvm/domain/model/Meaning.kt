package com.application.dictionary_compose_mvvm.domain.model

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: Meaning.kt
 */
data class Meaning(
    val definitions: List<Definition>,
    val partOfSpeech: String
)