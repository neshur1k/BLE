package com.example.angatkinmirea.presentation
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.angatkinmirea.presentation.theme.MyApplicationTheme
import com.example.angatkinmirea.presentation.ui.BleScannerScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                BleScannerScreen()
            }
        }
    }
}