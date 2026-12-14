/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** Speech bubble + mascot for the selected duration. Switching tabs crossfades to the next mascot. */
@Composable
fun StartMascot(durationDays: Int) {
    val bob by rememberInfiniteTransition(label = "mascot").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1100, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "bob",
    )

    Crossfade(targetState = ChallengeLevel.forDays(durationDays), label = "level") { level ->
        val shape = RoundedCornerShape(20.dp)
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Text(
                level.bubble,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                color = MyFundsColors.TextPrimary,
                modifier = Modifier
                    .clip(shape)
                    .background(MyFundsColors.White)
                    .border(BorderStroke(1.5.dp, level.accent), shape)
                    .padding(horizontal = 18.dp, vertical = 12.dp),
            )
            when (level) {
                ChallengeLevel.STARTER -> PiggyMascot(bob)
                ChallengeLevel.BUILDER -> CoinMascot(bob)
                ChallengeLevel.MASTER -> JarMascot(bob)
            }
        }
    }
}
