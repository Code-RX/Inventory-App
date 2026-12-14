package com.example.shared.data

import com.example.shared.model.Item
import com.example.shared.model.Role
import com.example.shared.model.User

sealed interface AuthResult {
    data class Success(val user: User) : AuthResult
    data class Error(val message: String) : AuthResult
}

/**
 * Placeholder repositories so the Compose screens run on JVM and Wasm today.
 * Swap these for SQLite (JVM) / IndexedDB (Wasm) implementations later and keep
 * the screens unchanged. Passwords here are kept in memory only and are NOT hashed;
 * do not reuse this class for anything persistent.
 */
interface AuthRepository {
    fun authenticate(username: String, password: String): AuthResult
    fun register(user: User, password: String): AuthResult
}

interface InventoryRepository {
    fun getItems(): List<Item>
}

class InMemoryAuthRepository : AuthRepository {
    private val accounts = mutableMapOf<String, Pair<String, User>>()

    private val demoUser = User("demo", "Demo", "User", "demo@example.com", Role.ADMIN)

    override fun authenticate(username: String, password: String): AuthResult {
        // Matches the Android app: blank credentials open demo mode.
        if (username.isBlank() && password.isBlank()) return AuthResult.Success(demoUser)
        val account = accounts[username]
        return if (account != null && account.first == password) {
            AuthResult.Success(account.second)
        } else {
            AuthResult.Error("Invalid username or password.")
        }
    }

    override fun register(user: User, password: String): AuthResult {
        if (accounts.containsKey(user.username)) return AuthResult.Error("Username already exists.")
        accounts[user.username] = password to user
        return AuthResult.Success(user)
    }
}

class InMemoryInventoryRepository : InventoryRepository {
    private val items = listOf(
        Item(1, "SKU-1001", "Heavy Duty Drill", "Professional grade cordless hammer drill", "Hardware", 15, 5, 89.99),
        Item(2, "SKU-1002", "Safety Goggles", "Anti-fog protective eyewear with UV protection", "Hardware", 50, 10, 12.50),
        Item(3, "SKU-2001", "Printer Paper Case", "Case of 10 reams 20lb white copy paper", "Office Supplies", 0, 5, 35.00)
    )

    override fun getItems(): List<Item> = items
}
