package com.application.dictionary_compose_mvvm.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.application.dictionary_compose_mvvm.data.local.entity.WordInfoEntity

/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: WordInfoDatabase.kt
 */
@Database(
    entities = [WordInfoEntity::class],
    version = 1
)
@TypeConverters(Converters::class)
abstract class WordInfoDatabase: RoomDatabase() {

    abstract val dao: WordInfoDao
}