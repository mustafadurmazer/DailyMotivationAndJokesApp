package com.example.myproject.service

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.myproject.MainActivity
import com.example.myproject.R
import com.example.myproject.repository.JokeRepository
import com.example.myproject.repository.QuoteRepository

class NotificationService(private val context: Context) {
    private val quoteRepository = QuoteRepository()
    private val jokeRepository = JokeRepository()
    private val channelId = "daily_motivation_channel"
    private val notificationId = 1

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Daily Motivation"
            val descriptionText = "Daily motivational quotes and jokes"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(channelId, name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun sendDailyNotification() {
        val quote = quoteRepository.getRandomQuote()
        val joke = jokeRepository.getRandomJoke()

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_IMMUTABLE)

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Daily Motivation & Joke")
            .setContentText("${quote.text} - ${quote.author}")
            .setStyle(NotificationCompat.BigTextStyle()
                .bigText("${quote.text} - ${quote.author}\n\n${joke.setup}\n${joke.punchline}"))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)

        // Check for notification permission before sending
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                NotificationManagerCompat.from(context).notify(notificationId, notification.build())
            }
        } else {
            NotificationManagerCompat.from(context).notify(notificationId, notification.build())
        }
    }
}