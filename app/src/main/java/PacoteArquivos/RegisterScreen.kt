package com.example.viagensapp
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun RegisterScreen(navController: NavController) {
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var confirmar by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        TextField(nome, { nome = it }, label = { Text("Nome") })
        TextField(email, { email = it }, label = { Text("Email") })
        TextField(telefone, { telefone = it }, label = { Text("Telefone") })
        TextField(senha, { senha = it }, label = { Text("Senha") })
        TextField(confirmar, { confirmar = it }, label = { Text("Confirmar Senha") })

        Button(onClick = {
            if (senha == confirmar && nome.isNotEmpty()) {
                navController.navigate("login")
            }
        }) {
            Text("Registrar")
        }
    }
}