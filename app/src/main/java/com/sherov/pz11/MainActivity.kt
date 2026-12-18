package com.sherov.pz11

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sherov.pz11.ui.TaskScreen
import com.sherov.pz11.ui.theme.Pz11Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pz11Theme {
                TaskScreen()
            }
        }
    }
}
