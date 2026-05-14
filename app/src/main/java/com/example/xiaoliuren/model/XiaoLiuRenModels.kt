package com.example.xiaoliuren.model

import java.time.Instant

enum class FocusArea(val label: String) {
    Overview("总览"),
    Love("感情"),
    Career("事业"),
    Study("学业"),
    Wellness("身心"),
}

enum class CastMode(val label: String) {
    Time("时辰"),
    Numbers("灵数"),
}

data class Palace(
    val name: String,
    val tone: String,
    val poem: String,
    val summary: String,
    val advice: Map<FocusArea, String>,
)

data class CastResult(
    val palace: Palace,
    val focus: FocusArea,
    val mode: CastMode,
    val inputs: List<Int>,
    val question: String,
)

data class JournalEntry(
    val id: String,
    val question: String,
    val palaceName: String,
    val tone: String,
    val focus: FocusArea,
    val mode: CastMode,
    val inputs: List<Int>,
    val advice: String,
    val createdAt: Instant,
)
