package com.application.dictionary_compose_mvvm.data.remote.dto

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: MeaningDto.kt
 */
data class MeaningDto(
    val definitions: List<DefinitionDto>,
    val partOfSpeech: String
)