package com.example.metrolisttv.tv

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.Text

@Composable
fun HomeScreen(
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            listOf("Inicio", "Buscar", "Biblioteca").forEach { tab ->
                Text(
                    text = tab,
                    modifier = Modifier,
                    color = if (tab == selectedTab) {
                        androidx.compose.ui.graphics.Color(0xFF3D8BFF)
                    } else {
                        androidx.compose.ui.graphics.Color(0xFFF2F4F7)
                    }
                )
            }
        }

        Text("Escuchado recientemente")
        Text("Tendencias")
        Text("Playlists")
    }
}
