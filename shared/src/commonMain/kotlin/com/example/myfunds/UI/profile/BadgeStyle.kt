/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.myfunds.Models.Badge
import com.example.myfunds.theme.MyFundsColors

/** Icon of each badge (kept in the UI layer so the model has no Compose code). */
fun Badge.icon(): ImageVector = when (this) {
    Badge.FIRST_DAY -> Icons.Default.Eco
    Badge.STREAK_3 -> Icons.Default.Bolt
    Badge.STREAK_7 -> Icons.Default.Star
    Badge.STREAK_14 -> Icons.Default.LocalFireDepartment
    Badge.CHALLENGE_DONE -> Icons.Default.EmojiEvents
}

/** Background colour of an earned badge. */
fun Badge.color(): Color = when (this) {
    Badge.FIRST_DAY -> Color(0xFFB4D6A6)          // mockup green
    Badge.STREAK_3 -> MyFundsColors.Lavender
    Badge.STREAK_7 -> MyFundsColors.Periwinkle
    Badge.STREAK_14 -> MyFundsColors.Teal
    Badge.CHALLENGE_DONE -> MyFundsColors.Warning
}