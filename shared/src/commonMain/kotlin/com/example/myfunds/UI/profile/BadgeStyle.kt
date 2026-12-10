/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.myfunds.Models.Badge
import com.example.myfunds.theme.MyFundsColors

/** Icon of each badge (kept in the UI layer so the model has no Compose code). */
fun Badge.icon(): ImageVector = when (this) {
    Badge.FIRST_DAY -> Icons.Default.Flag
    Badge.STREAK_3 -> Icons.Default.LocalFireDepartment
    Badge.STREAK_7 -> Icons.Default.Bolt
    Badge.STREAK_14 -> Icons.Default.WorkspacePremium
    Badge.CHALLENGE_DONE -> Icons.Default.EmojiEvents
}

/** Background colour of an earned badge. */
fun Badge.color(): Color = when (this) {
    Badge.FIRST_DAY -> MyFundsColors.TealLight
    Badge.STREAK_3 -> MyFundsColors.WarningBackground
    Badge.STREAK_7 -> MyFundsColors.LavenderLight
    Badge.STREAK_14 -> MyFundsColors.PeriwinkleLight
    Badge.CHALLENGE_DONE -> MyFundsColors.SuccessBackground
}