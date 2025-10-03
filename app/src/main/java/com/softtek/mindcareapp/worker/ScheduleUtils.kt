package com.softtek.mindcareapp.worker

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

fun scheduleDailyReminder(context: Context) {
    val workManager = WorkManager.getInstance(context)

    val dailyWorkRequest = PeriodicWorkRequestBuilder<NotificationWorker>(
        24, TimeUnit.HOURS
    )
        .setInitialDelay(24, TimeUnit.HOURS)
        .build()

    workManager.enqueueUniquePeriodicWork(
        "daily_mindcare_reminder",
        ExistingPeriodicWorkPolicy.KEEP,
        dailyWorkRequest
    )

    val immediateWork = OneTimeWorkRequestBuilder<NotificationWorker>().build()
    workManager.enqueue(immediateWork)
}

