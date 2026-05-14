package com.example.xiaoliuren

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.xiaoliuren.data.JournalRepository
import com.example.xiaoliuren.data.XiaoLiuRenCalculator
import com.example.xiaoliuren.model.CastMode
import com.example.xiaoliuren.model.CastResult
import com.example.xiaoliuren.model.FocusArea
import com.example.xiaoliuren.model.JournalEntry
import java.time.Instant
import java.time.LocalDateTime
import java.util.UUID

class XiaoLiuRenViewModel(application: Application) : AndroidViewModel(application) {
    private val journalRepository = JournalRepository(application)

    var selectedTab by mutableStateOf(AppTab.Cast)
    var question by mutableStateOf("")
    var focus by mutableStateOf(FocusArea.Overview)
    var mode by mutableStateOf(CastMode.Time)
    var selectedDateTime by mutableStateOf(LocalDateTime.now())
    var expandedTraditionalText by mutableStateOf(false)
    var lastResult by mutableStateOf<CastResult?>(null)
        private set

    var firstNumber by mutableIntStateOf(1)
    var secondNumber by mutableIntStateOf(1)
    var thirdNumber by mutableIntStateOf(1)

    private val _journal = mutableStateListOf<JournalEntry>()
    val journal: List<JournalEntry> get() = _journal

    init {
        _journal.addAll(journalRepository.load())
    }

    fun cast() {
        val inputs = when (mode) {
            CastMode.Time -> XiaoLiuRenCalculator.timeInputs(selectedDateTime)
            CastMode.Numbers -> listOf(firstNumber, secondNumber, thirdNumber)
        }
        lastResult = XiaoLiuRenCalculator.cast(inputs, focus, mode, question)
        expandedTraditionalText = false
    }

    fun updateNumber(position: Int, value: Int) {
        val next = value.coerceIn(1, 99)
        when (position) {
            0 -> firstNumber = next
            1 -> secondNumber = next
            2 -> thirdNumber = next
        }
    }

    fun saveCurrentResult() {
        val result = lastResult ?: return
        val entry = JournalEntry(
            id = UUID.randomUUID().toString(),
            question = result.question,
            palaceName = result.palace.name,
            tone = result.palace.tone,
            focus = result.focus,
            mode = result.mode,
            inputs = result.inputs,
            advice = result.palace.advice.getValue(result.focus),
            createdAt = Instant.now(),
        )
        _journal.clear()
        _journal.addAll(journalRepository.save(entry))
        selectedTab = AppTab.Journal
    }

    fun deleteEntry(id: String) {
        _journal.clear()
        _journal.addAll(journalRepository.delete(id))
    }
}

enum class AppTab(val label: String) {
    Cast("测"),
    Learn("识"),
    Journal("记"),
}
