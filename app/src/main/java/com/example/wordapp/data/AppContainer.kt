package com.example.wordapp.data

import android.content.Context
import androidx.room.Room

interface AppContainer {
    val wordRepository: WordRepository
    val userPreferencesRepository: UserPreferencesRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    private val database: WordDatabase by lazy {
        Room.databaseBuilder(
            context.applicationContext,
            WordDatabase::class.java,
            "word_database"
        )
            .build()
    }

    override val wordRepository: WordRepository by lazy {
        WordRepository(database.wordDao())
    }

    override val userPreferencesRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepository(context.applicationContext)
    }
}