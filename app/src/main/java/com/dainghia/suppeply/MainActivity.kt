package com.dainghia.suppeply

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.dainghia.suppeply.screen.ImagePickerScreen
import com.dainghia.suppeply.ui.theme.SuppeplyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuppeplyTheme {
                ImagePickerScreen()
            }
        }
    }
}