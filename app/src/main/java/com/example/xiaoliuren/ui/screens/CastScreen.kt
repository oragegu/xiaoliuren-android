package com.example.xiaoliuren.ui.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.xiaoliuren.XiaoLiuRenViewModel
import com.example.xiaoliuren.data.XiaoLiuRenCalculator
import com.example.xiaoliuren.model.CastMode
import com.example.xiaoliuren.model.CastResult
import com.example.xiaoliuren.model.FocusArea
import com.example.xiaoliuren.ui.components.InputPill
import com.example.xiaoliuren.ui.components.NumberStepper
import com.example.xiaoliuren.ui.components.PillSegmentedControl
import com.example.xiaoliuren.ui.components.RitualCard
import com.example.xiaoliuren.ui.components.SparkleGlyph
import com.example.xiaoliuren.ui.theme.Cinnabar
import com.example.xiaoliuren.ui.theme.Ink
import com.example.xiaoliuren.ui.theme.SoftGold
import com.example.xiaoliuren.ui.theme.SoftInk
import java.time.LocalDateTime
import java.time.YearMonth
import java.time.format.DateTimeFormatter

@Composable
fun CastScreen(viewModel: XiaoLiuRenViewModel) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Header()
        RitualCard {
            Text(
                text = "问一件眼前事",
                style = MaterialTheme.typography.titleLarge,
                color = Ink,
            )
            OutlinedTextField(
                value = viewModel.question,
                onValueChange = { viewModel.question = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("例如：这次面试会顺利吗？") },
                singleLine = false,
                minLines = 2,
                shape = MaterialTheme.shapes.small,
            )
            PillSegmentedControl(
                options = FocusArea.entries,
                selected = viewModel.focus,
                label = { it.label },
                onSelected = { viewModel.focus = it },
            )
            PillSegmentedControl(
                options = CastMode.entries,
                selected = viewModel.mode,
                label = { it.label },
                onSelected = { viewModel.mode = it },
            )
            when (viewModel.mode) {
                CastMode.Time -> TimeModeControls(
                    selectedDateTime = viewModel.selectedDateTime,
                    onDateTimeChange = { viewModel.selectedDateTime = it },
                )
                CastMode.Numbers -> NumberModeControls(viewModel = viewModel)
            }
            Button(
                onClick = viewModel::cast,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = MaterialTheme.shapes.small,
                colors = ButtonDefaults.buttonColors(containerColor = Cinnabar),
            ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("测", style = MaterialTheme.typography.titleMedium)
            }
        }

        viewModel.lastResult?.let { result ->
            ResultCard(
                result = result,
                expanded = viewModel.expandedTraditionalText,
                onExpandedChange = { viewModel.expandedTraditionalText = it },
                onSave = viewModel::saveCurrentResult,
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
    }
}

@Composable
private fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "小六壬",
                style = MaterialTheme.typography.displaySmall,
                color = Ink,
            )
            Text(
                text = "轻轻起一课，再决定下一步。",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftInk,
            )
        }
        SparkleGlyph(active = true)
    }
}

@Composable
private fun TimeModeControls(
    selectedDateTime: LocalDateTime,
    onDateTimeChange: (LocalDateTime) -> Unit,
) {
    val context = LocalContext.current
    val dateFormatter = DateTimeFormatter.ofPattern("yyyy年M月d日")
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
    val inputs = XiaoLiuRenCalculator.timeInputs(selectedDateTime)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(
                onClick = {
                    DatePickerDialog(
                        context,
                        { _, year, month, day ->
                            val monthValue = month + 1
                            val safeDay = day.coerceAtMost(YearMonth.of(year, monthValue).lengthOfMonth())
                            onDateTimeChange(
                                LocalDateTime.of(
                                    year,
                                    monthValue,
                                    safeDay,
                                    selectedDateTime.hour,
                                    selectedDateTime.minute,
                                ),
                            )
                        },
                        selectedDateTime.year,
                        selectedDateTime.monthValue - 1,
                        selectedDateTime.dayOfMonth,
                    ).show()
                },
                modifier = Modifier.weight(1f),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(Icons.Rounded.CalendarMonth, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(selectedDateTime.format(dateFormatter), maxLines = 1)
            }
            OutlinedButton(
                onClick = {
                    TimePickerDialog(
                        context,
                        { _, hour, minute ->
                            onDateTimeChange(selectedDateTime.withHour(hour).withMinute(minute))
                        },
                        selectedDateTime.hour,
                        selectedDateTime.minute,
                        true,
                    ).show()
                },
                modifier = Modifier.weight(1f),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(Icons.Rounded.Schedule, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(selectedDateTime.format(timeFormatter), maxLines = 1)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            InputPill("农历 ${inputs[0]}月")
            InputPill("${inputs[1]}日")
            InputPill("${XiaoLiuRenCalculator.earthlyHourLabel(selectedDateTime.hour)} · ${inputs[2]}")
        }
    }
}

@Composable
private fun NumberModeControls(viewModel: XiaoLiuRenViewModel) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        NumberStepper(
            value = viewModel.firstNumber,
            onValueChange = { viewModel.updateNumber(0, it) },
            label = "一",
            modifier = Modifier.fillMaxWidth(),
        )
        NumberStepper(
            value = viewModel.secondNumber,
            onValueChange = { viewModel.updateNumber(1, it) },
            label = "二",
            modifier = Modifier.fillMaxWidth(),
        )
        NumberStepper(
            value = viewModel.thirdNumber,
            onValueChange = { viewModel.updateNumber(2, it) },
            label = "三",
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun ResultCard(
    result: CastResult,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onSave: () -> Unit,
) {
    val advice = result.palace.advice.getValue(result.focus)
    RitualCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Column {
                Text(
                    text = result.palace.name,
                    style = MaterialTheme.typography.displaySmall,
                    color = Cinnabar,
                )
                Text(
                    text = "${result.palace.tone} · ${result.focus.label} · ${result.mode.label}",
                    style = MaterialTheme.typography.labelLarge,
                    color = SoftInk,
                )
            }
            InputPill(result.inputs.joinToString(" · "))
        }
        Text(
            text = advice,
            style = MaterialTheme.typography.titleMedium,
            color = Ink,
        )
        Text(
            text = result.palace.summary,
            style = MaterialTheme.typography.bodyLarge,
            color = SoftInk,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text("基础卦文", style = MaterialTheme.typography.labelLarge, color = Ink)
                Text("给熟悉六宫的人看", style = MaterialTheme.typography.bodySmall, color = SoftInk)
            }
            Switch(checked = expanded, onCheckedChange = onExpandedChange)
        }
        if (expanded) {
            Text(
                text = result.palace.poem,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                color = Ink,
            )
        }
        Button(
            onClick = onSave,
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small,
            colors = ButtonDefaults.buttonColors(
                containerColor = SoftGold,
                contentColor = Ink,
            ),
        ) {
            Icon(Icons.Rounded.BookmarkAdd, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("记下这一课")
        }
    }
}
