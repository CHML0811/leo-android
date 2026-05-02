package com.leo.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
fun PlanScreen(blocks: List<TimeBlock>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF000000))
            .padding(16.dp)
    ) {
        Text(
            text = "PLAN",
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp
        )
        Spacer(modifier = Modifier.height(24.dp))

        if (blocks.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "NO BLOCKS TODAY", color = Color(0xFF666666))
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(blocks) { block ->
                    TimeBlockItem(block)
                }
            }
        }
    }
}

@Composable
fun TimeBlockItem(block: TimeBlock) {
    val isWork = block.type == "WORK"
    val bgColor = if (isWork) Color(0xFF222222) else Color(0xFF111111)
    val textColor = if (isWork) Color.White else Color(0xFFAAAAAA)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bgColor)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = block.title.uppercase(),
                color = textColor,
                fontSize = 18.sp,
                fontWeight = if (isWork) FontWeight.Bold else FontWeight.Normal
            )
            Text(
                text = block.type,
                color = Color(0xFF666666),
                fontSize = 12.sp
            )
        }
        Text(
            text = "1h 30m", // Placeholder for actual duration string
            color = Color(0xFF888888),
            fontSize = 14.sp
        )
    }
}
