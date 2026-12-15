
package com.evolvio.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkBackground = Color(0xFF101114)
private val Gold = Color(0xFFD6B56D)
private val CardBackground = Color(0xFF202126)
private val SoftWhite = Color(0xFFF4F0E8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                EvolvioDashboard()
            }
        }
    }
}

@Composable
fun EvolvioDashboard() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = DarkBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = "EVOLVIO",
                color = Gold,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "মিশন সিকদার",
                color = SoftWhite,
                fontSize = 19.sp,
                modifier = Modifier.padding(top = 12.dp)
            )

            Text(
                text = "THE CODE OF MY LIFE",
                color = Gold,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 5.dp)
            )

            Text(
                text = "NO EXCUSES. NO SHORTCUTS. JUST PROGRESS.",
                color = Color.LightGray,
                fontSize = 10.sp,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "আজকের অগ্রগতি",
                color = SoftWhite,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            DashboardCard("আজকের কাজ", "নিজের কাজগুলো সম্পন্ন করুন")
            DashboardCard("সময়সূচি", "দিনের সময় পরিকল্পনা করুন")
            DashboardCard("উন্নতির হিসাব", "নিজের অগ্রগতি দেখুন")
            DashboardCard("নিজের ডায়েরি", "আজকের অভিজ্ঞতা লিখুন")

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "DISCIPLINE • FOCUS • FUTURE",
                color = Gold,
                fontSize = 12.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun DashboardCard(title: String, description: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = title,
                color = Gold,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = description,
                color = SoftWhite,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}
