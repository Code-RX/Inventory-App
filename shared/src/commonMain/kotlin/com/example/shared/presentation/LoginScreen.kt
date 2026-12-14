package com.example.shared.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role as SemanticsRole
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shared.data.AuthRepository
import com.example.shared.data.AuthResult
import com.example.shared.model.Role
import com.example.shared.model.User
import com.example.shared.theme.BackgroundLight
import com.example.shared.theme.Primary
import com.example.shared.theme.TextSecondary

@Composable
fun LoginScreen(
    auth: AuthRepository,
    onAuthenticated: (User) -> Unit
) {
    var registering by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var role by remember { mutableStateOf(Role.ASSOCIATE) }
    var error by remember { mutableStateOf<String?>(null) }

    fun submit() {
        val result = if (registering) {
            if (listOf(firstName, lastName, email, username, password).any { it.isBlank() }) {
                AuthResult.Error("Fill in every field to create your account.")
            } else {
                auth.register(
                    User(username.trim(), firstName.trim(), lastName.trim(), email.trim(), role),
                    password
                )
            }
        } else {
            auth.authenticate(username.trim(), password)
        }
        when (result) {
            is AuthResult.Success -> onAuthenticated(result.user)
            is AuthResult.Error -> error = result.message
        }
    }

    Box(
        modifier = Modifier.fillMaxSize().background(BackgroundLight),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 440.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Scouts Inventory App",
                color = Primary,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Warehouse Inventory Management & Tracker",
                color = TextSecondary,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
            )

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (registering) {
                        Field("First name", firstName) { firstName = it }
                        Field("Last name", lastName) { lastName = it }
                        Field("Email address", email, KeyboardType.Email) { email = it }

                        Text("Select role:", fontWeight = FontWeight.Bold)
                        Row(Modifier.fillMaxWidth()) {
                            Role.entries.forEach { option ->
                                Row(
                                    modifier = Modifier
                                        .weight(1f)
                                        .selectable(
                                            selected = role == option,
                                            role = SemanticsRole.RadioButton,
                                            onClick = { role = option }
                                        ),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(selected = role == option, onClick = null)
                                    Text(option.label, modifier = Modifier.padding(start = 4.dp), fontSize = 14.sp)
                                }
                            }
                        }
                    }

                    Field("Username", username) { username = it }

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it; error = null },
                        label = { Text("Password") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        visualTransformation =
                            if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(onDone = { submit() }),
                        trailingIcon = {
                            TextButton(onClick = { showPassword = !showPassword }) {
                                Text(if (showPassword) "Hide" else "Show")
                            }
                        }
                    )

                    error?.let {
                        Text(it, color = MaterialTheme.colorScheme.error, fontSize = 14.sp)
                    }

                    Button(
                        onClick = { submit() },
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        contentPadding = ButtonDefaults.ContentPadding
                    ) {
                        Text(if (registering) "Sign Up" else "Log In", fontSize = 16.sp, modifier = Modifier.padding(vertical = 8.dp))
                    }
                }
            }

            TextButton(
                onClick = { registering = !registering; error = null },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text(
                    if (registering) "Already have an account? Log In." else "New User? Click here to register.",
                    color = Primary,
                    fontWeight = FontWeight.Bold
                )
            }

            if (!registering) {
                Text(
                    "Leave username and password blank for demo login",
                    color = TextSecondary,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun Field(
    label: String,
    value: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    onChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
    )
}
