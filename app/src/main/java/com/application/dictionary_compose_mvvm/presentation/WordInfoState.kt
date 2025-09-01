package com.application.dictionary_compose_mvvm.presentation

import com.application.dictionary_compose_mvvm.domain.model.WordInfo

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: WordInfoState.kt
 */
data class WordInfoState(
    val wordInfoItems: List<WordInfo> = emptyList(),
    val isLoading: Boolean = false
)