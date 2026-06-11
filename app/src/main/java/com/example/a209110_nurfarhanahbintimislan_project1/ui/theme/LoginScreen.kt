package com.example.a209110_nurfarhanahbintimislan_project1.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a209110_nurfarhanahbintimislan_project1.R
import com.example.a209110_nurfarhanahbintimislan_project1.ui.theme.A209110_NurfarhanahBintiMislan_Project1Theme

@Composable
fun LoginScreen(
    currentUsername: String,
    onLogin: (String) -> Unit // connect to navigation
) {
    var username by remember { mutableStateOf(currentUsername) }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    val correctUsername = stringResource(R.string.nameOwner)
    val correctPassword = stringResource(R.string.passwordOwner)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "App Logo",
                    modifier = Modifier
                        .size(300.dp)
                        .padding(bottom = 12.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Welcome Back! ${if (currentUsername.isNotBlank()) currentUsername else ""}",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Username
                OutlinedTextField(
                    value = username,
                    onValueChange = {
                        username = it
                        error = ""
                    },
                    label = { Text(
                        "Username",
                        style = MaterialTheme.typography.bodyMedium)
                    },
                    singleLine = true,

                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Password
                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        error = ""
                    },
                    label = { Text(
                        "Password",
                        style = MaterialTheme.typography.bodyMedium
                    ) },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (error.isNotEmpty()) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (
                            password == correctPassword
                        ) {
                            onLogin(username)
                        } else {
                            error = "Wrong username or password"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Login",
                        style = MaterialTheme.typography.displayMedium)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    A209110_NurfarhanahBintiMislan_Project1Theme {
        LoginScreen(
            currentUsername = "",
            onLogin = {}
        )
    }
}
