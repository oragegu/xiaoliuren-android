package com.example.xiaoliuren.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.xiaoliuren.AppTab
import com.example.xiaoliuren.XiaoLiuRenViewModel
import com.example.xiaoliuren.ui.screens.CastScreen
import com.example.xiaoliuren.ui.screens.JournalScreen
import com.example.xiaoliuren.ui.screens.LearningScreen
import com.example.xiaoliuren.ui.theme.Cinnabar
import com.example.xiaoliuren.ui.theme.Cream
import com.example.xiaoliuren.ui.theme.Ink
import com.example.xiaoliuren.ui.theme.RicePaper

@Composable
fun XiaoLiuRenApp(viewModel: XiaoLiuRenViewModel) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .windowInsetsPadding(WindowInsets.statusBars),
        containerColor = Cream,
        bottomBar = {
            SoftBottomBar(
                selected = viewModel.selectedTab,
                onSelected = { viewModel.selectedTab = it },
            )
        },
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            when (viewModel.selectedTab) {
                AppTab.Cast -> CastScreen(viewModel = viewModel)
                AppTab.Learn -> LearningScreen()
                AppTab.Journal -> JournalScreen(
                    entries = viewModel.journal,
                    onDelete = viewModel::deleteEntry,
                )
            }
        }
    }
}

@Composable
private fun SoftBottomBar(
    selected: AppTab,
    onSelected: (AppTab) -> Unit,
) {
    NavigationBar(
        modifier = Modifier.navigationBarsPadding(),
        containerColor = RicePaper,
        tonalElevation = 3.dp,
    ) {
        AppTab.entries.forEach { tab ->
            val icon = tab.icon()
            NavigationBarItem(
                selected = selected == tab,
                onClick = { onSelected(tab) },
                icon = { Icon(imageVector = icon, contentDescription = tab.label) },
                label = { Text(tab.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Cinnabar,
                    selectedTextColor = Cinnabar,
                    indicatorColor = Cream,
                    unselectedIconColor = Ink.copy(alpha = 0.58f),
                    unselectedTextColor = Ink.copy(alpha = 0.58f),
                ),
            )
        }
    }
}

private fun AppTab.icon(): ImageVector = when (this) {
    AppTab.Cast -> Icons.Rounded.Explore
    AppTab.Learn -> Icons.Rounded.Book
    AppTab.Journal -> Icons.Rounded.EditNote
}
