package com.example.caloriescracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.caloriescracker.ui.DashboardScreen
import com.example.caloriescracker.ui.LoginScreen
import com.example.caloriescracker.viewmodel.CaloriesViewModel



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val caloriesViewModel: CaloriesViewModel = viewModel()

            var isLoggedIn by remember { mutableStateOf(false) }
            var userName by remember { mutableStateOf("Jack Austin") }

            MaterialTheme {
                if (!isLoggedIn) {
                    LoginScreen { enteredUser, _ ->
                        userName = if (enteredUser.isNotBlank()) enteredUser else "Jack Austin"
                        isLoggedIn = true
                    }
                } else {
                    DashboardScreen(
                        userName = userName,
                        viewModel = caloriesViewModel
                    )
                }
            }
        }
    }



}
