package com.example.wordapp.data

import com.example.wordapp.model.Word
import kotlinx.coroutines.flow.Flow

class WordRepository(private val wordDao: WordDao) {
    fun getAllWords(): Flow<List<Word>> = wordDao.getAllWords()

    fun getWordCount(): Flow<Int> = wordDao.getWordCount()

    suspend fun getWordById(id: Int): Word? = wordDao.getWordById(id)

    suspend fun insertWord(word: Word): Long = wordDao.insertWord(word)

    suspend fun updateWord(word: Word) = wordDao.updateWord(word)

    suspend fun deleteWord(word: Word) = wordDao.deleteWord(word)
}