package com.example.xiaoliuren.data

import android.icu.util.ChineseCalendar
import com.example.xiaoliuren.model.CastMode
import com.example.xiaoliuren.model.CastResult
import com.example.xiaoliuren.model.FocusArea
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Date

object XiaoLiuRenCalculator {
    fun cast(
        inputs: List<Int>,
        focus: FocusArea,
        mode: CastMode,
        question: String,
    ): CastResult {
        val index = inputs.sumOf { it - 1 }.floorMod(6)
        return CastResult(
            palace = PalaceRepository.palaces[index],
            focus = focus,
            mode = mode,
            inputs = inputs,
            question = question.trim(),
        )
    }

    fun timeInputs(dateTime: LocalDateTime): List<Int> {
        val zone = ZoneId.systemDefault()
        val date = Date.from(dateTime.atZone(zone).toInstant())
        val chineseCalendar = ChineseCalendar().apply { time = date }
        val lunarMonth = chineseCalendar.get(ChineseCalendar.MONTH) + 1
        val lunarDay = chineseCalendar.get(ChineseCalendar.DAY_OF_MONTH)
        return listOf(lunarMonth, lunarDay, earthlyHourIndex(dateTime.hour))
    }

    fun earthlyHourLabel(hour: Int): String {
        val names = listOf("子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥")
        return "${names[earthlyHourIndex(hour) - 1]}时"
    }

    private fun earthlyHourIndex(hour: Int): Int = when (hour) {
        23, 0 -> 1
        1, 2 -> 2
        3, 4 -> 3
        5, 6 -> 4
        7, 8 -> 5
        9, 10 -> 6
        11, 12 -> 7
        13, 14 -> 8
        15, 16 -> 9
        17, 18 -> 10
        19, 20 -> 11
        else -> 12
    }

    private fun Int.floorMod(other: Int): Int = Math.floorMod(this, other)
}
