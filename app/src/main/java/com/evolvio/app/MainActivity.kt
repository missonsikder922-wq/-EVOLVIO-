
package com.evolvio.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Dark = Color(0xFF0D0F12)
private val CardDark = Color(0xFF191D23)
private val Gold = Color(0xFFD6B66C)
private val SoftWhite = Color(0xFFF1F1ED)
private val Muted = Color(0xFF92969E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EvolvioApp()
        }
    }
}

@Composable
fun EvolvioApp() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Dark)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "EVOLVIO",
                color = Gold,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 5.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "মিশন সিকদার",
                color = SoftWhite,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "BIG DREAM. BETTER FUTURE.",
                color = Muted,
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = CardDark
                ),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(22.dp)) {
                    Text(
                        text = "THE CODE OF MY LIFE",
                        color = Gold,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "NO EXCUSES. NO SHORTCUTS.\nJUST PROGRESS.",
                        color = SoftWhite,
                        fontSize = 13.sp,
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "TODAY'S OVERVIEW",
                color = Gold,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            DashboardCard("আজকের কাজ", "আপনার প্রতিদিনের কাজের তালিকা")
            DashboardCard("সময়সূচি", "দিনের সময় ও রুটিন")
            DashboardCard("উন্নতির হিসাব", "নিজের অগ্রগতি দেখুন")
            DashboardCard("নিজের ডায়েরি", "প্রতিদিনের কথা লিখে রাখুন")

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "DISCIPLINE  •  FOCUS  •  FUTURE",
                color = Gold,
                fontSize = 11.sp,
                letterSpacing = 1.5.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun DashboardCard(title: String, subtitle: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = CardDark
        ),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = title,
                color = SoftWhite,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = subtitle,
                color = Muted,
                fontSize = 12.sp
            )
        }
    }
}
