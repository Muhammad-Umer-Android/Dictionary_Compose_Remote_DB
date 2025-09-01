package com.application.dictionary_compose_mvvm.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.application.dictionary_compose_mvvm.domain.model.Meaning

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: WordInfoEntity.kt
 */
@Entity
data class WordInfoEntity(
    val word: String,
    val phonetic: String?,
    val origin: String?,
    val meanings: List<Meaning>,
    @PrimaryKey val id: Int? = null
)