package com.ultra.dictionary

import com.google.gson.annotations.SerializedName

data class WordEntry(
    val word: String,
    val phonetic: String?,
    val origin: String?,
    val explanation: String?,
    val meanings: List<Meaning>,
    val phonetics: List<Phonetic>?,
    @SerializedName("sourceUrls") val sourceUrls: List<String>?,
    val license: License?
)

data class Meaning(
    val partOfSpeech: String,
    val definitions: List<Definition>,
    val synonyms: List<String>,
    val antonyms: List<String>
)

data class Definition(
    val definition: String,
    val example: String?,
    val synonyms: List<String>,
    val antonyms: List<String>
)

data class Phonetic(
    val text: String?,
    val audio: String?,
    val sourceUrl: String?,
    val license: License?
)

data class License(
    val name: String,
    val url: String
)

data class Video(
    val id: String,
    val title: String,
    val channel: String,
    val thumbnailUrl: String
)
