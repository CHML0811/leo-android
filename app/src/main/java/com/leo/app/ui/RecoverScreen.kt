package com.leo.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.leo.app.models.TimeBlock

@Composable
fun RecoverScreen(block: TimeBlock, onEndRest: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "RECOVER",
            color = Color(0xFF666666),
            fontSize = 24.sp,
            letterSpacing = 8.sp
        )
        
        Spacer(modifier = Modifier.height(64.dp))
        
        // Knowledge Card Placeholder (V1.4 Curriculum Integration)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color(0xFF111111))
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "FIRST PRINCIPLES (CURRICULUM)",
                    color = Color(0xFF444444),
                    fontSize = 12.sp,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "What is the absolute core foundation of this topic?", // Mock curriculum node
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 36.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "— AI Generated Node",
                    color = Color(0xFFAAAAAA),
                    fontSize = 14.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(64.dp))
        
        Text(
            text = "SKIP REST",
            color = Color(0xFF888888),
            fontSize = 14.sp,
            letterSpacing = 2.sp,
            modifier = Modifier.clickable { onEndRest() }
        )
    }
}
