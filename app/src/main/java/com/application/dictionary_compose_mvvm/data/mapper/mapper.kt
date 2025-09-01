package com.application.dictionary_compose_mvvm.data.mapper

import com.application.dictionary_compose_mvvm.data.local.entity.WordInfoEntity
import com.application.dictionary_compose_mvvm.data.remote.dto.DefinitionDto
import com.application.dictionary_compose_mvvm.data.remote.dto.MeaningDto
import com.application.dictionary_compose_mvvm.data.remote.dto.WordInfoDto
import com.application.dictionary_compose_mvvm.domain.model.Definition
import com.application.dictionary_compose_mvvm.domain.model.Meaning
import com.application.dictionary_compose_mvvm.domain.model.WordInfo


/**
 * @Author: Umer Dev
 * @Created: 01/09/2025
 * @File: mapper.kt
 */

// DTO → Entity
fun WordInfoDto.toWordInfoEntity(): WordInfoEntity {
    return WordInfoEntity(
        word = word,
        phonetic = phonetic ?: "",
        origin = origin ?: "Unknown",
        meanings = meanings.map { it.toMeaning() },
        id = null
    )
}

// Entity → Domain
fun WordInfoEntity.toWordInfo(): WordInfo {
    return WordInfo(
        meanings = meanings,
        origin = origin,
        phonetic = phonetic,
        word = word
    )
}

// MeaningDto → Domain
fun MeaningDto.toMeaning(): Meaning {
    return Meaning(
        definitions = definitions.map { it.toDefinition() },
        partOfSpeech = partOfSpeech
    )
}

// DefinitionDto → Domain
fun DefinitionDto.toDefinition(): Definition {
    return Definition(
        antonyms = antonyms,
        definition = definition,
        example = example,
        synonyms = synonyms
    )
}


