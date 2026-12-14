package com.example.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shared.data.InMemoryAuthRepository
import com.example.shared.data.InMemoryInventoryRepository
import com.example.shared.model.User
import com.example.shared.presentation.DashboardScreen
import com.example.shared.presentation.LoginScreen
import com.example.shared.theme.BackgroundLight
import com.example.shared.theme.InventoryTheme

private sealed interface Screen {
    data object Login : Screen
    data class Dashboard(val user: User) : Screen
    data class ComingSoon(val title: String, val user: User) : Screen
}

@Composable
fun App() {
    val auth = remember { InMemoryAuthRepository() }
    val inventory = remember { InMemoryInventoryRepository() }
    var screen by remember { mutableStateOf<Screen>(Screen.Login) }

    InventoryTheme {
        when (val current = screen) {
            Screen.Login -> LoginScreen(
                auth = auth,
                onAuthenticated = { screen = Screen.Dashboard(it) }
            )

            is Screen.Dashboard -> DashboardScreen(
                user = current.user,
                items = inventory.getItems(),
                onViewInventory = { screen = Screen.ComingSoon("Warehouse Inventory", current.user) },
                onAddItem = { screen = Screen.ComingSoon("Add New Item", current.user) },
                onLogout = { screen = Screen.Login }
            )

            is Screen.ComingSoon -> Box(Modifier.fillMaxSize().background(BackgroundLight)) {
                Column(Modifier.padding(24.dp)) {
                    TextButton(onClick = { screen = Screen.Dashboard(current.user) }) { Text("Back to dashboard") }
                    Text("${current.title} isn't migrated to Compose yet.")
                }
            }
        }
    }
}
