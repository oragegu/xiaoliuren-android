package com.example.xiaoliuren.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.xiaoliuren.model.JournalEntry
import com.example.xiaoliuren.ui.components.InputPill
import com.example.xiaoliuren.ui.components.RitualCard
import com.example.xiaoliuren.ui.theme.Cinnabar
import com.example.xiaoliuren.ui.theme.Ink
import com.example.xiaoliuren.ui.theme.SoftInk
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun JournalScreen(
    entries: List<JournalEntry>,
    onDelete: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("记", style = MaterialTheme.typography.displaySmall, color = Ink)
        if (entries.isEmpty()) {
            RitualCard {
                Text("还没有记录", style = MaterialTheme.typography.titleLarge, color = Ink)
                Text(
                    text = "测完后点“记下这一课”，这里会保存你的问题和结果。",
                    style = MaterialTheme.typography.bodyLarge,
                    color = SoftInk,
                )
            }
        } else {
            entries.forEach { entry ->
                JournalEntryCard(entry = entry, onDelete = { onDelete(entry.id) })
            }
        }
        Spacer(modifier = Modifier.padding(bottom = 8.dp))
    }
}

@Composable
private fun JournalEntryCard(
    entry: JournalEntry,
    onDelete: () -> Unit,
) {
    val formatter = DateTimeFormatter.ofPattern("yyyy年M月d日 HH:mm")
    val createdAt = entry.createdAt.atZone(ZoneId.systemDefault()).format(formatter)
    RitualCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(entry.palaceName, style = MaterialTheme.typography.headlineMedium, color = Cinnabar)
                Text(createdAt, style = MaterialTheme.typography.bodySmall, color = SoftInk)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Rounded.DeleteOutline, contentDescription = "删除")
            }
        }
        Text(
            text = entry.question.ifBlank { "未写问题" },
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Medium),
            color = Ink,
        )
        Text(entry.advice, style = MaterialTheme.typography.bodyLarge, color = SoftInk)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            InputPill("${entry.tone} · ${entry.focus.label}")
            InputPill("${entry.mode.label} · ${entry.inputs.joinToString(" · ")}")
        }
    }
}
