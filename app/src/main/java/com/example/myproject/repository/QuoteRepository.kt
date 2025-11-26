package com.example.myproject.repository

import com.example.myproject.model.Quote
import kotlin.random.Random

class QuoteRepository {
    private val quotes = listOf(
        Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote("Life is what happens when you're busy making other plans.", "John Lennon"),
        Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
        Quote("It is during our darkest moments that we must focus to see the light.", "Aristotle"),
        Quote("Whoever is happy will make others happy too.", "Anne Frank"),
        Quote("The purpose of our lives is to be happy.", "Dalai Lama"),
        Quote("Get busy living or get busy dying.", "Stephen King"),
        Quote("You only live once, but if you do it right, once is enough.", "Mae West"),
        Quote("Many of life’s failures are people who did not realize how close they were to success when they gave up.", "Thomas A. Edison"),
        Quote("If you want to live a happy life, tie it to a goal, not to people or things.", "Albert Einstein")
    )

    fun getRandomQuote(): Quote {
        return quotes[Random.nextInt(quotes.size)]
    }
}