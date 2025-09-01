package com.application.dictionary_compose_mvvm.data.remote.dto

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: DefinitionDto.kt
 */
data class DefinitionDto(
    val antonyms: List<String>,
    val definition: String,
    val example: String?,
    val synonyms: List<String>
)