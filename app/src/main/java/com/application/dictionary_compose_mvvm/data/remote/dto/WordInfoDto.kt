package com.application.dictionary_compose_mvvm.data.remote.dto

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: WordInfoDto.kt
 */
data class WordInfoDto(
    val meanings: List<MeaningDto>,
    val origin: String,
    val phonetic: String,
    val phonetics: List<PhoneticDto>,
    val word: String
)