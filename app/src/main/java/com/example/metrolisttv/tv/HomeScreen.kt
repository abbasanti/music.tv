package com.example.metrolisttv.tv

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.focusable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Text

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0E1013))
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            listOf("Inicio", "Buscar", "Biblioteca").forEach { TabItem(it) }
        }
        Text("Escuchado recientemente", color = Color.White, fontSize = 24.sp)
        Text("Tendencias", color = Color.White, fontSize = 24.sp)
        Text("Playlists", color = Color.White, fontSize = 24.sp)
    }
}

@Composable
private fun TabItem(title: String) {
    var focused by remember { mutableStateOf(false) }
    Text(
        text = title,
        fontSize = 28.sp,
        color = if (focused) Color(0xFF3D8BFF) else Color(0xFFF2F4F7),
        modifier = Modifier
            .onFocusChanged { focused = it.isFocused }
            .focusable()
            .padding(8.dp)
    )
}
