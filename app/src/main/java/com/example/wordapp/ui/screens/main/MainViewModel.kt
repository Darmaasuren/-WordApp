package com.example.wordapp.ui.screens.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wordapp.data.DisplayMode
import com.example.wordapp.data.UserPreferences
import com.example.wordapp.data.UserPreferencesRepository
import com.example.wordapp.data.WordRepository
import com.example.wordapp.model.Word
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val wordRepository: WordRepository,
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex: StateFlow<Int> = _currentIndex.asStateFlow()

    val words: StateFlow<List<Word>> = wordRepository.getAllWords()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val currentWord: StateFlow<Word?> = combine(
        words,
        currentIndex
    ) {
        wordList, index ->
        wordList.getOrNull(index)
    }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val userPreferences = userPreferencesRepository.userPreferencesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserPreferences()

        )

    private val _mongolianVisible = MutableStateFlow(true)
    val mongolianVisible: StateFlow<Boolean> = _mongolianVisible.asStateFlow()

    private val _foreignVisible = MutableStateFlow(true)
    val foreignVisible: StateFlow<Boolean> = _foreignVisible.asStateFlow()

    init {
        viewModelScope.launch {
            userPreferences.collect { prefs ->
                when (prefs.displayMode) {
                    DisplayMode.BOTH -> {
                        _mongolianVisible.value = true
                        _foreignVisible.value = true
                    }
                    DisplayMode.FOREIGN_ONLY -> {
                        _mongolianVisible.value = false
                        _foreignVisible.value = true
                    }
                    DisplayMode.MONGOLIAN_ONLY -> {
                        _mongolianVisible.value = true
                        _foreignVisible.value = false
                    }
                }
            }
        }
    }

    fun nextWord() {
        val wordList = words.value
        if (wordList.isNotEmpty()) {
            _currentIndex.value = (_currentIndex.value + 1) % wordList.size
        }
    }

    fun previousWord() {
        val wordList = words.value
        if (wordList.isNotEmpty()) {
            _currentIndex.value = if (_currentIndex.value > 0) {
                _currentIndex.value - 1
            } else {
                wordList.size - 1
            }
        }
    }

    fun toggleMongolianVisibility() {
        _mongolianVisible.value = !_mongolianVisible.value
    }

    fun deleteWord(word: Word) {
        viewModelScope.launch {
            wordRepository.deleteWord(word)
            if (_currentIndex.value > 0) {
                _currentIndex.value -= 1
            }
        }
    }
}