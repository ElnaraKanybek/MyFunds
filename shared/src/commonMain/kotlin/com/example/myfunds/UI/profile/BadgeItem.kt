/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.Badge
import com.example.myfunds.theme.MyFundsColors

/** One badge: coloured with its icon when earned, grey with a lock when not. */
@Composable
fun BadgeItem(badge: Badge, earned: Boolean, selected: Boolean, onClick: () -> Unit) {
    val state = if (earned) "earned" else "locked"
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(60.dp)
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .semantics { contentDescription = "${badge.title}, $state" },
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(if (earned) badge.color() else MyFundsColors.SurfaceVariant)
                .border(
                    BorderStroke(2.dp, if (selected) MyFundsColors.TealDark else MyFundsColors.Border),
                    CircleShape,
                ),
        ) {
            Icon(
                imageVector = if (earned) badge.icon() else Icons.Default.Lock,
                contentDescription = null,
                tint = if (earned) MyFundsColors.TextPrimary else MyFundsColors.TextDisabled,
                modifier = Modifier.size(22.dp),
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            badge.title,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = if (earned) FontWeight.Bold else FontWeight.Normal,
            color = if (earned) MyFundsColors.TextPrimary else MyFundsColors.TextDisabled,
            textAlign = TextAlign.Center,
            maxLines = 2,
        )
    }
}