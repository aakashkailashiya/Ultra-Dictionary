package com.ultra.dictionary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DictionaryViewModel : ViewModel() {
    private val _wordData = MutableStateFlow<WordEntry?>(null)
    val wordData: StateFlow<WordEntry?> = _wordData

    private val _videos = MutableStateFlow<List<Video>>(emptyList())
    val videos: StateFlow<List<Video>> = _videos

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _searchHistory = MutableStateFlow<List<String>>(emptyList())
    val searchHistory: StateFlow<List<String>> = _searchHistory

    fun searchWord(word: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _wordData.value = null
            _videos.value = emptyList() // Clear previous videos
            val trimmedWord = word.trim().lowercase()
            if (trimmedWord.isNotBlank() && trimmedWord !in _searchHistory.value) {
                _searchHistory.value = (_searchHistory.value + trimmedWord).take(20) // Limit history size
            }
            try {
                // First, try Dictionary API
                val dictResponse = ApiClient.api.getWordEntries(trimmedWord)
                val entry = dictResponse.firstOrNull() ?: throw Exception("No definitions found for \"$word\"")

                // Fetch explanation from DDG
                var explanation: String? = null
                try {
                    val explainResponse = DdgClient.api.getInstantAnswer(trimmedWord)
                    explanation = explainResponse.AbstractText
                } catch (ex: Exception) {
                    // Ignore explanation fetch failure
                }

                val updatedEntry = entry.copy(
                    explanation = explanation,
                    phonetic = entry.phonetics?.firstOrNull()?.text
                )
                _wordData.value = updatedEntry

                // Fetch related videos from YouTube
                fetchRelatedVideos(trimmedWord)

            } catch (e: Exception) {
                // Fallback to DuckDuckGo
                try {
                    val ddgQuery = "define $trimmedWord"
                    val ddgResponse = DdgClient.api.getInstantAnswer(ddgQuery)
                    val definitionText = ddgResponse.Definition
                    if (definitionText != null) {
                        val source = ddgResponse.DefinitionSource ?: "DuckDuckGo"
                        val meaning = Meaning(
                            partOfSpeech = "general",
                            definitions = listOf(Definition(definitionText, null, emptyList(), emptyList())),
                            synonyms = emptyList(),
                            antonyms = emptyList()
                        )
                        // Fetch explanation separately
                        var explanation: String? = null
                        try {
                            val explainResponse = DdgClient.api.getInstantAnswer(trimmedWord)
                            explanation = explainResponse.AbstractText
                        } catch (ex: Exception) {
                            // Ignore explanation fetch failure
                        }
                        _wordData.value = WordEntry(
                            word = word.trim(),
                            phonetic = null,
                            phonetics = null,
                            origin = "Source: $source",
                            explanation = explanation,
                            meanings = listOf(meaning),
                            sourceUrls = null,
                            license = null
                        )

                        // Fetch related videos from YouTube
                        fetchRelatedVideos(trimmedWord)

                    } else {
                        throw Exception("No definitions found for \"$word\" ")
                    }
                } catch (ex: Exception) {
                    _error.value = ex.message ?: "Error fetching data from all sources"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun fetchRelatedVideos(query: String) {
        viewModelScope.launch {
            try {
                val apiKey = BuildConfig.YOUTUBE_API_KEY
                val response = YoutubeApiClient.api.searchVideos(query, apiKey)
                _videos.value = response.items.map { item ->
                    Video(
                        id = item.id.videoId,
                        title = item.snippet.title,
                        channel = item.snippet.channelTitle,
                        thumbnailUrl = item.snippet.thumbnails.high.url
                    )
                }
            } catch (e: Exception) {
                // Handle video fetch error silently, so it doesn't block the UI
                e.printStackTrace()
            }
        }
    }

    fun clearSearchHistory() {
        _searchHistory.value = emptyList()
    }
}
