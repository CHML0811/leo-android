package com.leo.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.leo.app.models.TimeBlock

@Composable
fun LockInScreen(block: TimeBlock, onEndSession: () -> Unit, onPlayBank: (String) -> Unit = {}) {
    var isOverloaded by remember { mutableStateOf(false) } // For the "fail loudly" feature

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (isOverloaded) {
            Text(
                text = "YOU ARE 47 MINUTES OVER CAPACITY THIS WEEK. CUT SOMETHING.",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(Color.Red.copy(alpha = 0.8f))
                    .padding(16.dp)
            )
            Spacer(modifier = Modifier.height(32.dp))
        }

        Text(
            text = "LOCK IN",
            color = Color(0xFF666666),
            fontSize = 24.sp,
            letterSpacing = 8.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = block.title.uppercase(),
            color = Color.White,
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Timer Placeholder
        Box(
            modifier = Modifier
                .size(240.dp)
                .clip(CircleShape)
                .background(Color(0xFF111111)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "45:00",
                color = Color.White,
                fontSize = 64.sp,
                fontWeight = FontWeight.Light
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Music Banks (V1.1)
        Text(text = "SOUND BANK", color = Color(0xFF666666), fontSize = 12.sp, letterSpacing = 2.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            val banks = listOf("EDM", "CLASSICAL", "AMBIENT", "528HZ")
            banks.forEach { bank ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(CircleShape)
                        .background(Color(0xFF222222))
                        .clickable { onPlayBank(bank) }
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = bank, color = Color.White, fontSize = 10.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Stop Button
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Color.White)
                .clickable { onEndSession() },
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(Color.Black)
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Overload test button
        Text(
            text = "Trigger Overload (Debug)",
            color = Color(0xFF444444),
            modifier = Modifier.clickable { isOverloaded = true }
        )
    }
}
