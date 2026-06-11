package com.example.a209110_nurfarhanahbintimislan_project1.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a209110_nurfarhanahbintimislan_project1.data.FeelioUiState
import com.example.a209110_nurfarhanahbintimislan_project1.data.JournalEntry
import com.example.a209110_nurfarhanahbintimislan_project1.data.SleepEntry
import kotlinx.coroutines.flow.MutableStateFlow
import androidx.compose.runtime.getValue
import com.example.a209110_nurfarhanahbintimislan_project1.data.MindfulnessTask
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class FeelioViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FeelioUiState())
    val uiState: StateFlow<FeelioUiState> = _uiState.asStateFlow()

    private val _journals = MutableStateFlow<List<JournalEntry>>(emptyList())
    val journals: StateFlow<List<JournalEntry>> = _journals.asStateFlow()

    private val _sleepEntry = MutableStateFlow<SleepEntry?>(null)
    val sleepEntry: StateFlow<SleepEntry?> = _sleepEntry.asStateFlow()

    val mindfulnessCheckedCount: Int
        get() = mindfulnessTasks.count { it.isDone }

    val mindfulnessTotalCount: Int
        get() = mindfulnessTasks.size

    var mindfulnessTasks by mutableStateOf(
        listOf(
            MindfulnessTask(1, "Wake up in the morning"),
            MindfulnessTask(2, "Briskwalks 30 minutes"),
            MindfulnessTask(3, "Make a breakfast"),
            MindfulnessTask(4, "Journal")
        )
    )

    var sleepMessage by mutableStateOf<String?>(null)

    fun updateUsername(name: String) {
        _uiState.value = _uiState.value.copy(username = name)
    }

    fun updateMood(selectedMood: String) {
        _uiState.value = _uiState.value.copy(mood = selectedMood)
    }

    fun setCheckedIn(value: Boolean) {
        _uiState.value = _uiState.value.copy(hasCheckedIn = value)
    }

    fun toggleTask(index: Int, isDone: Boolean) {
        if (index in mindfulnessTasks.indices) {
            mindfulnessTasks = mindfulnessTasks.toMutableList().apply {
                this[index] = this[index].copy(isDone = isDone)
            }
        }

    }

    fun addTask(title: String) {
        mindfulnessTasks = mindfulnessTasks + MindfulnessTask(
            id = mindfulnessTasks.size + 1,
            title = title
        )

    }

    fun editTask(index: Int, title: String) {

        if (index in mindfulnessTasks.indices) {
            mindfulnessTasks = mindfulnessTasks.toMutableList().apply {
                this[index] = this[index].copy(title = title)
            }
        }
    }

    fun addSleepLog(sleepTime: String, wakeTime: String) {

        val formatter = java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault())

        val sleep = formatter.parse(sleepTime) ?: return
        val wake = formatter.parse(wakeTime) ?: return

        var diff = wake.time - sleep.time

        // handle overnight sleep
        if (diff < 0) {
            diff += 24 * 60 * 60 * 1000
        }

        val hours = diff / (1000.0 * 60 * 60)

        val quality = when {
            hours < 5 -> "Poor"
            hours < 7 -> "Okay"
            else -> "Good"
        }

        val dateTime = java.text.SimpleDateFormat(
            "dd MMM yyyy",
            java.util.Locale.getDefault()
        ).format(java.util.Date())

        _sleepEntry.value = SleepEntry(
            sleepTime = sleepTime,
            wakeTime = wakeTime,
            totalHours = "%.1f".format(Locale.US, hours).toDouble(),
            quality = quality,
            dateTime = dateTime
        )
    }

    fun showSleepMessage() {
        sleepMessage = "The sleep log already filled in for today"
    }

    fun clearMessage() {
        sleepMessage = null
    }

    fun addJournal(topic: String, content: String) {
        val currentTime = java.text.SimpleDateFormat(
            "dd MMM yyyy, HH:mm",
            java.util.Locale.getDefault()
        ).format(java.util.Date())

        val newJournal = JournalEntry(
            topic = topic,
            content = content,
            dateTime = currentTime
        )

        _journals.value = _journals.value + newJournal
    }
}