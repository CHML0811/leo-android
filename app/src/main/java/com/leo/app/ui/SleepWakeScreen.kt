package com.leo.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SleepWakeScreen() {
    var sleepAlarmEnabled by remember { mutableStateOf(true) }
    var wakeAlarmEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(24.dp)
    ) {
        Text(
            text = "SLEEP & WAKE",
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp
        )
        Spacer(modifier = Modifier.height(48.dp))

        AlarmRow(
            title = "BEDTIME (10:00 PM)",
            enabled = sleepAlarmEnabled,
            onCheckedChange = { sleepAlarmEnabled = it }
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        AlarmRow(
            title = "WAKE (6:00 AM)",
            enabled = wakeAlarmEnabled,
            onCheckedChange = { wakeAlarmEnabled = it }
        )
    }
}

@Composable
fun AlarmRow(title: String, enabled: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = if (enabled) Color.White else Color(0xFF666666),
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )
        Switch(
            checked = enabled,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFF333333),
                uncheckedThumbColor = Color(0xFF666666),
                uncheckedTrackColor = Color(0xFF111111)
            )
        )
    }
}
