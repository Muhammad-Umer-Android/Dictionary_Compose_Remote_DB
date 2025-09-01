package com.application.dictionary_compose_mvvm.di

import android.app.Application
import androidx.room.Room
import com.application.dictionary_compose_mvvm.data.local.Converters
import com.application.dictionary_compose_mvvm.data.local.WordInfoDatabase
import com.application.dictionary_compose_mvvm.data.remote.DictionaryApi
import com.application.dictionary_compose_mvvm.data.repository.WordInfoRepositoryImpl
import com.application.dictionary_compose_mvvm.data.util.GsonParser
import com.application.dictionary_compose_mvvm.domain.repository.WordInfoRepository
import com.application.dictionary_compose_mvvm.domain.use_case.GetWordInfo
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: WordInfoModule.kt
 */
@Module
@InstallIn(SingletonComponent::class)
object WordInfoModule {

    @Provides
    @Singleton
    fun provideGetWordInfoUseCase(repository: WordInfoRepository): GetWordInfo {
        return GetWordInfo(repository)
    }

    @Provides
    @Singleton
    fun provideWordInfoRepository(
        db: WordInfoDatabase,
        api: DictionaryApi
    ): WordInfoRepository {
        return WordInfoRepositoryImpl(api, db.dao)
    }

    @Provides
    @Singleton
    fun provideWordInfoDatabase(app: Application): WordInfoDatabase {
        return Room.databaseBuilder(
            app, WordInfoDatabase::class.java, "word_db"
        ).addTypeConverter(Converters(GsonParser(Gson())))
            .build()
    }

    @Provides
    @Singleton
    fun provideDictionaryApi(): DictionaryApi {
        return Retrofit.Builder()
            .baseUrl(DictionaryApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DictionaryApi::class.java)
    }
}