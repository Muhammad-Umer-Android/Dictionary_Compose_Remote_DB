package com.application.dictionary_compose_mvvm.data.repository

import com.application.dictionary_compose_mvvm.data.local.WordInfoDao
import com.application.dictionary_compose_mvvm.data.mapper.toWordInfo
import com.application.dictionary_compose_mvvm.data.mapper.toWordInfoEntity
import com.application.dictionary_compose_mvvm.data.remote.DictionaryApi
import com.application.dictionary_compose_mvvm.domain.model.WordInfo
import com.application.dictionary_compose_mvvm.domain.repository.WordInfoRepository
import com.application.dictionary_compose_mvvm.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: WordInfoRepositoryImpl.kt
 */
class WordInfoRepositoryImpl(
    private val api: DictionaryApi,
    private val dao: WordInfoDao
) : WordInfoRepository {

    override fun getWordInfo(word: String): Flow<Resource<List<WordInfo>>> = flow {
        emit(Resource.Loading())

        // 1. Load cached data
        val cachedWordInfos = dao.getWordInfos(word).map { it.toWordInfo() }
        emit(Resource.Loading(data = cachedWordInfos))

        try {
            // 2. Fetch remote
            val remoteWordInfos = api.getWordInfo(word)

            // 3. Update cache
            dao.deleteWordInfos(remoteWordInfos.map { it.word })
            dao.insertWordInfos(remoteWordInfos.map { it.toWordInfoEntity() })
        } catch (e: HttpException) {
            emit(Resource.Error(
                message = "Oops, something went wrong!",
                data = cachedWordInfos
            ))
        } catch (e: IOException) {
            emit(Resource.Error(
                message = "Couldn't reach server, check your internet connection.",
                data = cachedWordInfos
            ))
        }

        // 4. Emit updated data from DB
        val newWordInfos = dao.getWordInfos(word).map { it.toWordInfo() }
        emit(Resource.Success(newWordInfos))
    }
}