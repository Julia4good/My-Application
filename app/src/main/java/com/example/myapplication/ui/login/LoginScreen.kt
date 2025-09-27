   // In app/src/main/java/com/example/myapplication/ui/login/LoginScreen.kt
   package com.example.myapplication.ui.login // Or your chosen package

   import androidx.compose.foundation.layout.*
   import androidx.compose.material3.*
   import androidx.compose.runtime.*
   import androidx.compose.ui.Alignment
   import androidx.compose.ui.Modifier
   import androidx.compose.ui.text.input.PasswordVisualTransformation
   import androidx.compose.ui.tooling.preview.Preview
   import androidx.compose.ui.unit.dp
   // Import your app's theme if LoginScreenPreview uses it directly
   // import com.example.myapplication.ui.theme.MyApplicationTheme

   @Composable
   fun LoginScreen(
       onLoginClick: (String, String) -> Unit,
       onForgotPasswordClick: () -> Unit
   ) {
       var username by remember { mutableStateOf("") }
       var password by remember { mutableStateOf("") }

       Column(
           modifier = Modifier
               .fillMaxSize()
               .padding(16.dp),
           horizontalAlignment = Alignment.CenterHorizontally,
           verticalArrangement = Arrangement.Center
       ) {
           Text("Login", style = MaterialTheme.typography.headlineMedium)
           Spacer(modifier = Modifier.height(16.dp))

           OutlinedTextField(
               value = username,
               onValueChange = { username = it },
               label = { Text("Username or Email") },
               singleLine = true,
               modifier = Modifier.fillMaxWidth()
           )
           Spacer(modifier = Modifier.height(8.dp))

           OutlinedTextField(
               value = password,
               onValueChange = { password = it },
               label = { Text("Password") },
               singleLine = true,
               visualTransformation = PasswordVisualTransformation(),
               modifier = Modifier.fillMaxWidth()
           )
           Spacer(modifier = Modifier.height(16.dp))

           Button(
               onClick = { onLoginClick(username, password) },
               modifier = Modifier.fillMaxWidth()
           ) {
               Text("Login")
           }
           Spacer(modifier = Modifier.height(8.dp))

           TextButton(onClick = onForgotPasswordClick) {
               Text("Forgot Password?")
           }
       }
   }

   @Preview(showBackground = true)
   @Composable
   fun LoginScreenPreview() {
       // Make sure to wrap with your app's theme for accurate preview
       // MyApplicationTheme {
       MaterialTheme { // Using default MaterialTheme if your app theme isn't directly available
           LoginScreen(onLoginClick = { _, _ -> }, onForgotPasswordClick = {})
       }
       // }
   }
   