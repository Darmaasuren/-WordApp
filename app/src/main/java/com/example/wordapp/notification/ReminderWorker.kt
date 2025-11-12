package com.example.wordapp.notification

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class ReminderWorker (
    appContext: Context,
    worker: WorkerParameters
): CoroutineWorker(appContext, worker) {

    override suspend fun doWork(): Result {
        NotificationHelper.showNotification(applicationContext)
        return Result.success()
    }
}