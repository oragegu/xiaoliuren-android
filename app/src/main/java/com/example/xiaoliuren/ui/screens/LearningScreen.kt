package com.example.xiaoliuren.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.xiaoliuren.data.PalaceRepository
import com.example.xiaoliuren.ui.components.InputPill
import com.example.xiaoliuren.ui.components.RitualCard
import com.example.xiaoliuren.ui.theme.Cinnabar
import com.example.xiaoliuren.ui.theme.Ink
import com.example.xiaoliuren.ui.theme.SoftInk

@Composable
fun LearningScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("六宫速览", style = MaterialTheme.typography.displaySmall, color = Ink)
        Text(
            text = "小六壬把眼前事落到六个状态。可以把它当作一套提问工具：先看趋势，再决定下一步怎么做。",
            style = MaterialTheme.typography.bodyLarge,
            color = SoftInk,
        )
        PalaceRepository.palaces.forEach { palace ->
            RitualCard {
                InputPill(palace.tone)
                Text(palace.name, style = MaterialTheme.typography.headlineMedium, color = Cinnabar)
                Text(palace.summary, style = MaterialTheme.typography.bodyLarge, color = SoftInk)
                Text(palace.poem, style = MaterialTheme.typography.bodyMedium, color = Ink)
            }
        }
        Spacer(modifier = Modifier.padding(bottom = 8.dp))
    }
}
