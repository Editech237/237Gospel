package com.example.a237gospel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a237gospel.navigation.MainScreen
import com.example.a237gospel.ui.theme.Theme237Gospel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Theme237Gospel {
                MainScreen()
            }
        }
    }
}