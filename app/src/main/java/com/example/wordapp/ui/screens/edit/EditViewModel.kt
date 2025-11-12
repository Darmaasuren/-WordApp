package com.example.wordapp.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wordapp.data.WordRepository
import com.example.wordapp.model.Word
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EditViewModel(
    private val wordRepository: WordRepository,
    private val wordId: Int?
) : ViewModel() {

    private val _mongolianWord = MutableStateFlow("")
    val mongolianWord: StateFlow<String> = _mongolianWord.asStateFlow()

    private val _foreignWord = MutableStateFlow("")
    val foreignWord: StateFlow<String> = _foreignWord.asStateFlow()

    private val _isEditMode = MutableStateFlow(false)
    val isEditMode: StateFlow<Boolean> = _isEditMode.asStateFlow()

    init {
        wordId?.let { id ->
            if (id != -1) {
                viewModelScope.launch {
                    wordRepository.getWordById(id)?.let { word ->
                        _mongolianWord.value = word.mongolianWord
                        _foreignWord.value = word.foreignWord
                        _isEditMode.value = true
                    }
                }
            }
        }
    }

    fun updateMongolianWord(text: String) {
        _mongolianWord.value = text
    }

    fun updateForeignWord(text: String) {
        _foreignWord.value = text
    }

    fun saveWord(onSuccess: () -> Unit) {
        if (_mongolianWord.value.isBlank() || _foreignWord.value.isBlank()) {
            return
        }

        viewModelScope.launch {
            val word = Word(
                id = wordId ?: 0,
                mongolianWord = _mongolianWord.value.trim(),
                foreignWord = _foreignWord.value.trim()
            )

            if (_isEditMode.value) {
                wordRepository.updateWord(word)
            } else {
                wordRepository.insertWord(word)
            }

            onSuccess()
        }
    }
}