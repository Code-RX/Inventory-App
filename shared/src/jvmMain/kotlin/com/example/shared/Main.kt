package com.example.shared

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Scouts Inventory App",
        state = rememberWindowState(width = 1100.dp, height = 800.dp)
    ) {
        App()
    }
}
