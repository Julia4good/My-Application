   // In app/src/main/java/com/example/myapplication/MainActivity.kt
   package com.example.myapplication

   import android.os.Bundle
   import androidx.activity.ComponentActivity
   import androidx.activity.compose.setContent
   import androidx.activity.enableEdgeToEdge
   import androidx.compose.foundation.layout.fillMaxSize
   import androidx.compose.foundation.layout.padding
   import androidx.compose.material3.Scaffold
   import androidx.compose.material3.Text
   import androidx.compose.runtime.Composable
   import androidx.compose.ui.Modifier
   import androidx.compose.ui.tooling.preview.Preview
   import androidx.navigation.compose.NavHost
   import androidx.navigation.compose.composable
   import androidx.navigation.compose.rememberNavController
   import com.example.myapplication.ui.login.ForgotPasswordScreen // Import your screen
   import com.example.myapplication.ui.login.LoginScreen // Import your screen
   import com.example.myapplication.ui.theme.MyApplicationTheme

   class MainActivity : ComponentActivity() {
       override fun onCreate(savedInstanceState: Bundle?) {
           super.onCreate(savedInstanceState)
           enableEdgeToEdge()
           setContent {
               MyApplicationTheme {
                   // A surface container using the 'background' color from the theme
                   Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                       AppNavigation(modifier = Modifier.padding(innerPadding))
                   }
               }
           }
       }
   }

   @Composable
   fun AppNavigation(modifier: Modifier = Modifier) {
       val navController = rememberNavController()

       NavHost(
           navController = navController,
           startDestination = "login", // Or your preferred start screen
           modifier = modifier
       ) {
           composable("login") {
               LoginScreen(
                   onLoginClick = { username, password ->
                       // TODO: Implement login logic
                       // e.g., navigate to a home screen on success
                       // navController.navigate("home") { popUpTo("login") { inclusive = true } }
                       println("Login attempt with Username: $username, Password: $password")
                   },
                   onForgotPasswordClick = {
                       navController.navigate("forgot_password")
                   }
               )
           }
           composable("forgot_password") {
               ForgotPasswordScreen(
                   onSendResetLinkClick = { email ->
                       // TODO: Implement password reset link logic
                       println("Forgot password attempt for email: $email")
                       navController.popBackStack() // Navigate back after attempting
                   },
                   onBackToLoginClick = {
                       navController.popBackStack()
                   }
               )
           }
           // Add other destinations like a "home" screen
           // composable("home") { HomeScreen() }
       }
   }

   // You can keep Greeting and its preview or remove them if no longer needed
   @Composable
   fun Greeting(name: String, modifier: Modifier = Modifier) {
       Text(
           text = "Hello $name!",
           modifier = modifier
       )
   }

   @Preview(showBackground = true)
   @Composable
   fun GreetingPreview() {
       MyApplicationTheme {
           Greeting("Android")
       }
   }
   