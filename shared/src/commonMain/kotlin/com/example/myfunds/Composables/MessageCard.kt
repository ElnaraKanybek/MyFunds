package com.example.myfunds.Composables


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors
import androidx.compose.ui.graphics.Color

/**
 * Displays a message inside a styled card.
 *
 * This component is used to communicate information, warnings,
 * validation messages, or other feedback to the user.
 *
 * The card displays the provided message using the application's
 * primary text color and allows its background color to be
 * customized depending on the type of message.
 *
 * @param message The text displayed inside the card.
 * @param backgroundColor The background color used to distinguish
 *                        different types of messages.
 *
 * AI Contribution: 15%.
 * AI assisted with extracting the existing message UI from the
 * original CanIAffordIt screen into a reusable Composable function.
 * The message display and styling were based on the original
 * implementation. AI primarily assisted with code organization
 * and component separation.
 *
 *
 * By: Youana
 */
@Composable
fun MessageCard(
    message: String,
    backgroundColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        )
    ) {
        Text(
            text = message,
            modifier = Modifier.padding(16.dp),
            color = MyFundsColors.TextPrimary
        )
    }
}
