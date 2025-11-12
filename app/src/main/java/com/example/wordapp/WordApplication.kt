package com.example.wordapp

import android.app.Application
import androidx.work.Configuration
import com.example.wordapp.data.AppContainer
import com.example.wordapp.data.DefaultAppContainer
import com.example.wordapp.notification.NotificationHelper
import com.example.wordapp.notification.WordWorkerFactory
import kotlin.coroutines.Continuation

class WordApplication : Application(), Configuration.Provider {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
        NotificationHelper.createNotificationChannel(this)
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(WordWorkerFactory())
            .build()
}