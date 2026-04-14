package com.example.viagensapp
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LoginScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {

        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") })

        TextField(
            value = senha,
            onValueChange = { senha = it },
            label = { Text("Senha") },
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation()
        )

        Button(onClick = { showPassword = !showPassword }) {
            Text("Mostrar/Ocultar Senha")
        }

        Button(onClick = { navController.navigate("menu") }) {
            Text("Login")
        }

        Button(onClick = { navController.navigate("register") }) {
            Text("Novo Usuário")
        }

        Button(onClick = { navController.navigate("forgot") }) {
            Text("Esqueci a senha")
        }
    }
}