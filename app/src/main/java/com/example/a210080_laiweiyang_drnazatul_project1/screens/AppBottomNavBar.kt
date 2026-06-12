package com.example.a210080_laiweiyang_drnazatul_project1.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a210080_laiweiyang_drnazatul_project1.FundRakyatScreen

@Composable
fun AppBottomNav(
    currentScreen: FundRakyatScreen,
    onHomeClick: () -> Unit,
    onActivityClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp
    ) {
        val items = listOf(
            Triple("🏠", "Home", FundRakyatScreen.Home),
            Triple("📋", "Activity", FundRakyatScreen.Activity),
            Triple("👤", "Profile", FundRakyatScreen.Profile)
        )

        val actions = listOf(onHomeClick, onActivityClick, onProfileClick)

        items.forEachIndexed { index, (icon, label, screen) ->
            NavigationBarItem(
                selected = currentScreen == screen,
                onClick = actions[index],
                icon = { Text(icon, fontSize = 20.sp) },
                label = { Text(label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
