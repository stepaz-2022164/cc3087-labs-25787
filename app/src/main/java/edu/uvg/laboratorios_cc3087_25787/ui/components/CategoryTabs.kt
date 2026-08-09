package edu.uvg.laboratorios_cc3087_25787.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CategoryTabs(activeTab: String, inactiveTab1: String, inactiveTab2: String, modifier: Modifier = Modifier){
    Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(text = activeTab, fontWeight = FontWeight.Bold, color = Color.Black)
        Text(text = inactiveTab1, fontWeight = FontWeight.Normal, color = Color.Gray)
        Text(text = inactiveTab2, fontWeight = FontWeight.Normal, color = Color.Gray)
    }
}