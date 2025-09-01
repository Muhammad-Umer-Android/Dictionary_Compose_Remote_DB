package com.application.dictionary_compose_mvvm.domain.repository

import com.application.dictionary_compose_mvvm.domain.model.WordInfo
import com.application.dictionary_compose_mvvm.domain.util.Resource
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: WordInfoRepository.kt
 */
interface WordInfoRepository {

    fun getWordInfo(word: String): Flow<Resource<List<WordInfo>>>
}