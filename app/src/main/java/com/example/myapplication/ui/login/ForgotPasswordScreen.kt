   // In app/src/main/java/com/example/myapplication/ui/login/ForgotPasswordScreen.kt
   package com.example.myapplication.ui.login // Or your chosen package

   import androidx.compose.foundation.layout.*
   import androidx.compose.material3.*
   import androidx.compose.runtime.*
   import androidx.compose.ui.Alignment
   import androidx.compose.ui.Modifier
   import androidx.compose.ui.tooling.preview.Preview
   import androidx.compose.ui.unit.dp
   // Import your app's theme if ForgotPasswordScreenPreview uses it directly
   // import com.example.myapplication.ui.theme.MyApplicationTheme

   @Composable   fun ForgotPasswordScreen(
       onSendResetLinkClick: (String) -> Unit,
       onBackToLoginClick: () -> Unit
   ) {
       var email by remember { mutableStateOf("") }

       Column(
           modifier = Modifier
               .fillMaxSize()
               .padding(16.dp),
           horizontalAlignment = Alignment.CenterHorizontally,
           verticalArrangement = Arrangement.Center
       ) {
           Text("Reset Password", style = MaterialTheme.typography.headlineMedium)
           Spacer(modifier = Modifier.height(16.dp))

           Text("Enter your email address and we'll send you a link to reset your password.")
           Spacer(modifier = Modifier.height(16.dp))

           OutlinedTextField(
               value = email,
               onValueChange = { email = it },
               label = { Text("Email Address") },
               singleLine = true,
               modifier = Modifier.fillMaxWidth()
           )
           Spacer(modifier = Modifier.height(16.dp))

           Button(
               onClick = { onSendResetLinkClick(email) },
               modifier = Modifier.fillMaxWidth()
           ) {
               Text("Send Reset Link")
           }
           Spacer(modifier = Modifier.height(8.dp))

           TextButton(onClick = onBackToLoginClick) {
               Text("Back to Login")
           }
       }
   }

   @Preview(showBackground = true)
   @Composable
   fun ForgotPasswordScreenPreview() {
       // MyApplicationTheme {
       MaterialTheme {
           ForgotPasswordScreen(onSendResetLinkClick = {}, onBackToLoginClick = {})
       }
       // }
   }
   