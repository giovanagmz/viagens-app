package Pacote
@Composable
fun ForgotPasswordScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        TextField(email, { email = it }, label = { Text("Email") })

        Button(onClick = { navController.navigate("login") }) {
            Text("Recuperar Senha")
        }
    }
}