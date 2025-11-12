package com.example.wordapp.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.wordapp.model.Word

@Database(
    entities = [Word::class],
    version = 1,
    exportSchema = false
)

abstract class WordDatabase : RoomDatabase() {
    abstract fun wordDao(): WordDao
}