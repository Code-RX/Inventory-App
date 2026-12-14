package com.example.shared.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shared.model.Item
import com.example.shared.model.Role
import com.example.shared.model.User
import com.example.shared.model.formatCurrency
import com.example.shared.model.toStats
import com.example.shared.theme.Accent
import com.example.shared.theme.BackgroundLight
import com.example.shared.theme.CardLight
import com.example.shared.theme.Divider
import com.example.shared.theme.Primary
import com.example.shared.theme.StatusIn
import com.example.shared.theme.StatusLow
import com.example.shared.theme.StatusOut
import com.example.shared.theme.TextSecondary

@Composable
fun DashboardScreen(
    user: User,
    items: List<Item>,
    onViewInventory: () -> Unit,
    onAddItem: () -> Unit,
    onLogout: () -> Unit
) {
    val stats = remember(items) { items.toStats() }
    val needsAttention = remember(items) { items.filter { it.isLowStock } }

    Scaffold(
        containerColor = BackgroundLight,
        floatingActionButton = {
            // Associates can't add items (same rule as the Android dashboard).
            if (user.role != Role.ASSOCIATE) {
                ExtendedFloatingActionButton(
                    onClick = onAddItem,
                    containerColor = Accent,
                    contentColor = Color.Black
                ) { Text("Add New Item", fontWeight = FontWeight.Bold) }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 960.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Dashboard Overview", color = Primary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    TextButton(onClick = onLogout) {
                        Text("Log out", color = StatusOut, fontWeight = FontWeight.Bold)
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Welcome, ${user.firstName}!")
                    Surface(color = Accent, shape = RoundedCornerShape(4.dp)) {
                        Text(
                            "Role: ${user.role.label}",
                            color = Color.Black,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                KpiGrid(
                    listOf(
                        Kpi(stats.totalItems.toString(), "Total Items", Primary),
                        Kpi(formatCurrency(stats.totalValue), "Total Inventory Value", Primary),
                        Kpi(stats.lowStockCount.toString(), "Low Stock", if (stats.lowStockCount > 0) StatusLow else StatusIn),
                        Kpi(stats.categoryCount.toString(), "Categories", Primary)
                    )
                )

                Button(
                    onClick = onViewInventory,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary)
                ) { Text("View All Inventory Items", fontSize = 16.sp) }

                NeedsAttention(needsAttention)

                // Leave room so the FAB never covers the last row.
                Box(Modifier.height(72.dp))
            }
        }
    }
}

private data class Kpi(val value: String, val label: String, val color: Color)

@Composable
private fun KpiGrid(kpis: List<Kpi>) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val columns = if (maxWidth >= 720.dp) 4 else 2
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            kpis.chunked(columns).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    row.forEach { kpi -> KpiCard(kpi, Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun KpiCard(kpi: Kpi, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardLight),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(kpi.value, color = kpi.color, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(kpi.label, color = TextSecondary, fontSize = 12.sp)
        }
    }
}

@Composable
private fun NeedsAttention(items: List<Item>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardLight),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Needs restocking", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            if (items.isEmpty()) {
                Text(
                    "Every item is above its minimum stock.",
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 8.dp)
                )
            } else {
                items.forEach { item ->
                    HorizontalDivider(Modifier.padding(vertical = 10.dp), color = Divider)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(item.name, fontWeight = FontWeight.Bold)
                            Text(item.itemNumber, color = TextSecondary, fontSize = 12.sp)
                        }
                        Text("Qty: ${item.quantityOnHand}", fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 12.dp))
                        Surface(
                            color = if (item.isOutOfStock) StatusOut else StatusLow,
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                if (item.isOutOfStock) "Out" else "Low",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
