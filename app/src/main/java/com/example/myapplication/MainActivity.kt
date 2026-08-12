package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Gawa ng simple Maroon theme colors
private val MaroonColorScheme = lightColorScheme(
    primary = Color(0xFF800000),         // Maroon color para sa Buttons & active highlights
    onPrimary = Color.White,             // Puting text sa loob ng buttons
    primaryContainer = Color(0xFF4A0000),
    secondary = Color(0xFF600000)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = MaroonColorScheme // Inilagay ang Maroon theme dito
            ) {
                Surface {
                    ProfileScreen()
                }
            }
        }
    }
}