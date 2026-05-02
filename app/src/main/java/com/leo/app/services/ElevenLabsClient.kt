package com.leo.app.services

class ElevenLabsClient {
    // This is a mocked client for V1.2 logic.
    // In production, this would make HTTP requests to api.elevenlabs.io

    suspend fun generateLecture(topic: String, goalContext: String): String {
        // Mock generation
        return "https://mock-audio-url.com/lecture.mp3"
    }

    suspend fun generateDailyPodcast(dailyTasks: List<String>): String {
        // Mock generation
        return "https://mock-audio-url.com/daily-podcast.mp3"
    }
}
