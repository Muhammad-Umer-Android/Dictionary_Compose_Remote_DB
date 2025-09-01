package com.application.dictionary_compose_mvvm.domain.use_case

import com.application.dictionary_compose_mvvm.domain.model.WordInfo
import com.application.dictionary_compose_mvvm.domain.repository.WordInfoRepository
import com.application.dictionary_compose_mvvm.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: GetWordInfo.kt
 */
class GetWordInfo(
    private val repository: WordInfoRepository
) {

    operator fun invoke(word: String): Flow<Resource<List<WordInfo>>> {
        if(word.isBlank()) {
            return flow {  }
        }
        return repository.getWordInfo(word)
    }
}