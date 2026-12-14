package com.example.myfunds.UI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import org.jetbrains.compose.resources.painterResource
import myfunds.shared.generated.resources.Res
import myfunds.shared.generated.resources.about


// About Us screen: who we are and why we built MyFunds.
@Composable
fun AboutUsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "About Us",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        // Why we built the app
        AboutCard(
            title = "Why MyFunds?",
            text = "Students often run out of money before payday and do not know how much " +
                "they can safely spend today. Writing down every purchase is tiring, so " +
                "MyFunds works from your monthly plan instead. You set your income, your " +
                "savings goal and your payday, and the app shows what is safe to spend today."
        )
        // Team image
        Image(
            painter = painterResource(Res.drawable.about),
            contentDescription = "MyFunds Team",
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .height(180.dp)
                .clip(RoundedCornerShape(20.dp)),
            contentScale = ContentScale.Crop
        )

        // The team
        AboutCard(
            title = "Our team",
            text = "We are three Computer Technology students at John Abbott College:\n\n" +
                "Mariya Benlazrek\nElnara Kanybek\nYouana Beshay"
        )

        // What the app offers
        AboutCard(
            title = "What you can do",
            text = "Plan your month, split your flexible spending into categories, " +
                "keep an eye on categories close to their limit, and check whether " +
                "you can afford a purchase before you buy it."
        )
    }
}

// One rounded card with a title and a paragraph
@Composable
private fun AboutCard(title: String, text: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(title, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
        Text(text, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
