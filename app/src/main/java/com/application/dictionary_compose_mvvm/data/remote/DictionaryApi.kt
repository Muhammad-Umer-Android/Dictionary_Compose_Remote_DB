package com.application.dictionary_compose_mvvm.data.remote

import com.application.dictionary_compose_mvvm.data.remote.dto.WordInfoDto
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: DictionaryApi.kt
 */
interface DictionaryApi {

    @GET("/api/v2/entries/en/{word}")
    suspend fun getWordInfo(
        @Path("word") word: String
    ): List<WordInfoDto>

    companion object {
        const val BASE_URL = "https://api.dictionaryapi.dev/"
    }
}