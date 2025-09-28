package com.ultra.dictionary
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class WordEntry(val word: String, val phonetic: String?, val meanings: List<Meaning>, val origin: String?)
data class Meaning(val partOfSpeech: String, val definitions: List<Definition>, val synonyms: List<String>, val antonyms: List<String>)
data class Definition(val definition: String, val example: String?)

class DictionaryViewModel : ViewModel() {
    private val _wordData = MutableStateFlow<WordEntry?>(null)
    val wordData: StateFlow<WordEntry?> = _wordData
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun searchWord(word: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _wordData.value = null
            try {
                val response = ApiClient.api.getWordEntries(word.trim().lowercase())
                _wordData.value = response.firstOrNull() ?: throw Exception("No definitions found for \"$word\"")
            } catch (e: Exception) {
                _error.value = e.message ?: "Error fetching data"
            } finally {
                _isLoading.value = false
            }
        }
    }
}