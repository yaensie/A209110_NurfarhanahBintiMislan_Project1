package com.example.a209110_nurfarhanahbintimislan_project1.data

data class FeelioUiState(
    val username: String = "",
    val mood: String = "",
    val hasCheckedIn: Boolean = false,
    val journal: String = ""
)

data class JournalEntry(
    val topic: String,
    val content: String,
    val dateTime: String
)

data class SleepEntry(
    val sleepTime: String,
    val wakeTime: String,
    val totalHours: Double,
    val quality: String,
    val dateTime: String
)

data class MindfulnessTask(
    val id: Int,
    val title: String,
    var isDone: Boolean = false
)