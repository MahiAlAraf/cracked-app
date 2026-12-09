package com.cracked.app

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.util.Calendar
import java.util.concurrent.TimeUnit

object Notify {
    const val CHANNEL = "daily_quiz"
    const val EXTRA_DAILY = "open_daily"
    private const val WORK_NAME = "daily_quiz"

    fun ensureChannel(ctx: Context) {
        val channel = NotificationChannel(CHANNEL, "Daily quiz", NotificationManager.IMPORTANCE_DEFAULT)
        channel.description = "A short quiz reminder once a day"
        ctx.getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    fun schedule(ctx: Context) {
        val now = Calendar.getInstance()
        val next = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, AppState.notifyHour)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (timeInMillis <= now.timeInMillis) add(Calendar.DAY_OF_YEAR, 1)
        }
        val delay = next.timeInMillis - now.timeInMillis
        val request = PeriodicWorkRequestBuilder<DailyQuizWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .build()
        WorkManager.getInstance(ctx)
            .enqueueUniquePeriodicWork(WORK_NAME, ExistingPeriodicWorkPolicy.UPDATE, request)
    }

    fun cancel(ctx: Context) {
        WorkManager.getInstance(ctx).cancelUniqueWork(WORK_NAME)
    }

    @SuppressLint("MissingPermission")
    fun post(ctx: Context) {
        Accounts.init(ctx)
        val borrowed = AppState.profileId.isEmpty()
        if (borrowed) {
            val id = Accounts.lastUsed() ?: return
            AppState.load(ctx, id)
        }
        val skip = !AppState.notifyOn || AppState.dailyDoneToday()
        if (borrowed) AppState.unload()
        if (skip) return
        val manager = NotificationManagerCompat.from(ctx)
        if (!manager.areNotificationsEnabled()) return
        ensureChannel(ctx)
        val intent = Intent(ctx, MainActivity::class.java).apply {
            putExtra(EXTRA_DAILY, true)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pending = PendingIntent.getActivity(
            ctx, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(ctx, CHANNEL)
            .setSmallIcon(R.drawable.ic_notif)
            .setContentTitle("Daily quiz is ready")
            .setContentText("Five quick questions. Keep your streak alive.")
            .setContentIntent(pending)
            .setAutoCancel(true)
            .build()
        manager.notify(1001, notification)
    }
}

class DailyQuizWorker(ctx: Context, params: WorkerParameters) : Worker(ctx, params) {
    override fun doWork(): Result {
        Notify.post(applicationContext)
        return Result.success()
    }
}
