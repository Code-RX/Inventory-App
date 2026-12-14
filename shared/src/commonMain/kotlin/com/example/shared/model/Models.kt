package com.example.shared.model

import kotlin.math.round

enum class Role(val label: String) {
    ADMIN("Admin"),
    MANAGER("Manager"),
    ASSOCIATE("Associate")
}

data class User(
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val role: Role
)

data class Item(
    val id: Int,
    val itemNumber: String,
    val name: String,
    val description: String,
    val category: String,
    val quantityOnHand: Int,
    val minStockThreshold: Int,
    val cost: Double
) {
    val isLowStock: Boolean get() = quantityOnHand <= minStockThreshold
    val isOutOfStock: Boolean get() = quantityOnHand <= 0
}

data class DashboardStats(
    val totalItems: Int,
    val totalValue: Double,
    val lowStockCount: Int,
    val categoryCount: Int
)

/** Same math as ItemListViewModel in the Android module, as pure Kotlin. */
fun List<Item>.toStats() = DashboardStats(
    totalItems = size,
    totalValue = sumOf { it.quantityOnHand * it.cost },
    lowStockCount = count { it.isLowStock },
    categoryCount = map { it.category.trim().lowercase() }.filter { it.isNotEmpty() }.toSet().size
)

/** Kotlin common code has no String.format, so format $1,234.50 by hand. */
fun formatCurrency(value: Double): String {
    val cents = round(value * 100).toLong()
    val dollars = (cents / 100).toString()
        .reversed().chunked(3).joinToString(",").reversed()
    val remainder = (cents % 100).toString().padStart(2, '0')
    return "$$dollars.$remainder"
}
