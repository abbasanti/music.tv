package com.example.metrolisttv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.metrolisttv.tv.HomeScreen
import com.example.metrolisttv.ui.theme.MetrolistTVTheme

class MainActivity : ComponentActivity() {

    private var selectedTab by mutableStateOf("Inicio")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MetrolistTVTheme {
                HomeScreen(
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it }
                )
            }
        }
    }
}
