package com.example.xiaoliuren.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.xiaoliuren.ui.theme.Cinnabar
import com.example.xiaoliuren.ui.theme.GoldWash
import com.example.xiaoliuren.ui.theme.Ink
import com.example.xiaoliuren.ui.theme.RicePaper
import com.example.xiaoliuren.ui.theme.SoftGold
import com.example.xiaoliuren.ui.theme.SoftInk
import com.example.xiaoliuren.ui.theme.WarmSurface

@Composable
fun RitualCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = WarmSurface),
        border = BorderStroke(1.dp, RicePaper),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        content = {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                content = content,
            )
        },
    )
}

@Composable
fun <T> PillSegmentedControl(
    options: List<T>,
    selected: T,
    label: (T) -> String,
    onSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(RicePaper, RoundedCornerShape(8.dp))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        options.forEach { option ->
            val isSelected = option == selected
            Box(
                modifier = Modifier
                    .weight(1f)
                    .defaultMinSize(minHeight = 38.dp)
                    .background(
                        color = if (isSelected) WarmSurface else Color.Transparent,
                        shape = RoundedCornerShape(6.dp),
                    )
                    .border(
                        width = if (isSelected) 1.dp else 0.dp,
                        color = if (isSelected) SoftGold.copy(alpha = 0.8f) else Color.Transparent,
                        shape = RoundedCornerShape(6.dp),
                    )
                    .clickable { onSelected(option) }
                    .padding(horizontal = 6.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = label(option),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isSelected) Cinnabar else SoftInk,
                    maxLines = 1,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
fun NumberStepper(
    value: Int,
    onValueChange: (Int) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .background(WarmSurface, RoundedCornerShape(8.dp))
            .border(1.dp, RicePaper, RoundedCornerShape(8.dp))
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = SoftInk)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            IconButton(onClick = { onValueChange(value - 1) }) {
                Icon(Icons.Rounded.Remove, contentDescription = "减少")
            }
            OutlinedTextField(
                value = value.toString(),
                onValueChange = { raw ->
                    val parsed = raw.filter { it.isDigit() }.toIntOrNull()
                    onValueChange(parsed ?: 1)
                },
                modifier = Modifier.widthIn(min = 58.dp, max = 76.dp),
                textStyle = MaterialTheme.typography.titleMedium.copy(textAlign = TextAlign.Center),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )
            IconButton(onClick = { onValueChange(value + 1) }) {
                Icon(Icons.Rounded.Add, contentDescription = "增加")
            }
        }
    }
}

@Composable
fun InputPill(text: String, modifier: Modifier = Modifier) {
    AssistChip(
        modifier = modifier.height(34.dp),
        onClick = {},
        label = {
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = Ink,
            )
        },
        border = BorderStroke(1.dp, SoftGold.copy(alpha = 0.45f)),
        colors = androidx.compose.material3.AssistChipDefaults.assistChipColors(
            containerColor = GoldWash.copy(alpha = 0.42f),
        ),
    )
}

@Composable
fun SparkleGlyph(
    modifier: Modifier = Modifier,
    active: Boolean = true,
) {
    val transition = rememberInfiniteTransition(label = "sparkle")
    val scale by transition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1300),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "sparkle-scale",
    )
    val rotation by transition.animateFloat(
        initialValue = -6f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "sparkle-rotation",
    )

    Canvas(
        modifier = modifier
            .size(68.dp)
            .scale(if (active) scale else 1f)
            .alpha(if (active) 1f else 0.78f),
    ) {
        val w = size.width
        val h = size.height
        rotate(rotation, pivot = Offset(w * 0.52f, h * 0.5f)) {
            drawLine(
                color = Cinnabar.copy(alpha = 0.9f),
                start = Offset(w * 0.28f, h * 0.72f),
                end = Offset(w * 0.58f, h * 0.28f),
                strokeWidth = 9f,
            )
            drawCircle(
                color = Cinnabar.copy(alpha = 0.16f),
                radius = w * 0.2f,
                center = Offset(w * 0.54f, h * 0.34f),
            )
        }
        drawPath(
            path = sparklePath(center = Offset(w * 0.74f, h * 0.23f), radius = w * 0.14f),
            color = SoftGold,
        )
        drawPath(
            path = sparklePath(center = Offset(w * 0.27f, h * 0.28f), radius = w * 0.08f),
            color = SoftGold.copy(alpha = 0.78f),
        )
    }
}

private fun sparklePath(center: Offset, radius: Float): Path = Path().apply {
    moveTo(center.x, center.y - radius)
    lineTo(center.x + radius * 0.28f, center.y - radius * 0.28f)
    lineTo(center.x + radius, center.y)
    lineTo(center.x + radius * 0.28f, center.y + radius * 0.28f)
    lineTo(center.x, center.y + radius)
    lineTo(center.x - radius * 0.28f, center.y + radius * 0.28f)
    lineTo(center.x - radius, center.y)
    lineTo(center.x - radius * 0.28f, center.y - radius * 0.28f)
    close()
}
