package com.example.myproject

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.myproject.repository.JokeRepository
import com.example.myproject.repository.QuoteRepository
import com.example.myproject.service.NotificationService

class NotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val quoteRepository = QuoteRepository()
        val jokeRepository = JokeRepository()
        val notificationService = NotificationService(context)
        
        // Send the notification
        notificationService.sendDailyNotification()
    }
}