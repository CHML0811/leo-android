package com.leo.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val LeoBlack = Color(0xFF000000)
val LeoWhite = Color(0xFFFFFFFF)
val LeoGray1 = Color(0xFF111111)
val LeoGray2 = Color(0xFF222222)
val LeoGray3 = Color(0xFF333333)
val LeoGray4 = Color(0xFF444444)
val LeoGray5 = Color(0xFF666666)
val LeoGray6 = Color(0xFF888888)
val LeoGray7 = Color(0xFFAAAAAA)
val LeoGray8 = Color(0xFFDDDDDD)

private val LeoColorScheme = darkColorScheme(
    primary = LeoWhite,
    secondary = LeoGray6,
    background = LeoBlack,
    surface = LeoGray1,
    onPrimary = LeoBlack,
    onSecondary = LeoBlack,
    onBackground = LeoWhite,
    onSurface = LeoWhite,
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = LeoColorScheme
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LeoApp()
                }
            }
        }
    }
}

@Composable
fun LeoApp() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "LEO",
            color = LeoWhite,
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 8.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "V1.0 — THE SPINE",
            color = LeoGray6,
            fontSize = 14.sp,
            letterSpacing = 4.sp
        )
    }
}
