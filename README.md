# Daily Motivation & Jokes App

This Android app displays daily motivational quotes and jokes in a clean, user-friendly interface. The app also sends daily notifications with a new quote and joke each day.

## Features

- **Motivational Quotes Section**: Displays inspiring quotes from famous personalities
- **Jokes Section**: Shows funny jokes to brighten your day
- **Daily Notifications**: Automatically sends a notification each day with a new quote and joke
- **Refresh Button**: Get new content on-demand with the "Get New Quote & Joke" button
- **Test Notification**: Send a test notification to see how it works

## How It Works

1. When you open the app, it requests notification permissions
2. The app schedules a daily alarm for 9:00 AM to send notifications
3. Each day, you'll receive a notification with a random motivational quote and joke
4. You can also manually refresh the content or send a test notification

## Technical Implementation

- Built with Jetpack Compose for modern Android UI
- Uses AlarmManager for scheduling daily notifications
- Follows Android best practices for notification handling
- Organized with clean architecture principles

## Data Sources

The app includes a collection of:
- 50 motivational quotes from famous figures
- 50 jokes for entertainment

New content is randomly selected each day from these collections.
