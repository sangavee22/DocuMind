package com.documind.app.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.documind.app.ui.theme.DocuMindTheme

@Composable
fun SplashScreen(){
    // Background gradient colors
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF081B50),
            Color(0xFF172D78),
            Color(0xFF263A91)
        )
    )

    Box(modifier = Modifier.fillMaxSize().background(backgroundGradient), contentAlignment = Alignment.Center){
        Column(      modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {
            // App logo
            //TODO later need to change the logo to custom vector image
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "▤",
                    fontSize = 65.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF263A91)
                )

                Box(
                    modifier = Modifier
                        .size(37.dp)
                        .align(Alignment.BottomEnd)
                        .padding(3.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF7257E8)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✦",
                        fontSize = 23.sp,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Application name
            Text(
                text = "DocuMind",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Tagline
            Text(
                text = "Your documents.\nYour intelligent assistant.",
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFFDCE4FF),
                textAlign = TextAlign.Center,
                lineHeight = 25.sp
            )

            Spacer(modifier = Modifier.height(70.dp))

            // Loading indicator
            CircularProgressIndicator(
                modifier = Modifier.size(32.dp),
                color = Color(0xFFB7A5FF),
                strokeWidth = 3.dp
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    DocuMindTheme {
        SplashScreen()
    }
}