package com.example.vocabularyapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.wordapp.WordApplication
import com.example.wordapp.ui.screens.main.MainViewModel
import com.example.wordapp.ui.screens.settings.EditViewModel
import com.example.wordapp.ui.screens.settings.SettingsViewModel

class MainViewModelFactory(
    private val application: WordApplication
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        return MainViewModel(
            application.container.wordRepository,
            application.container.userPreferencesRepository
        ) as T
    }
}

class EditViewModelFactory(
    private val application: WordApplication,
    private val wordId: Int?
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        return EditViewModel(
            application.container.wordRepository,
            wordId
        ) as T
    }
}

class SettingsViewModelFactory(
    private val application: WordApplication
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        return SettingsViewModel(
            application.container.userPreferencesRepository
        ) as T
    }
}