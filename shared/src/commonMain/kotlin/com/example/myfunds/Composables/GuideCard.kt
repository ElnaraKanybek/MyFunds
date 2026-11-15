package com.example.myfunds.Composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import com.example.myfunds.theme.MyFundsColors

/**
 * Displays an informational card for the Budgeting Guide screen.
 *
 * Each card contains a full-color illustration, a title, a subtitle,
 * and a detailed description to provide students with practical
 * financial education and budgeting advice.
 *
 * The card is static and does not perform any navigation or
 * interactive actions.
 *
 * @param title The heading displayed at the top of the card.
 * @param subtitle A short description introducing the topic.
 * @param icon The illustration displayed beside the card content.
 * @param details Detailed information or practical budgeting advice.
 * @param backgroundColor The background color used for the card.
 */

@Composable

fun GuideCard(
    title: String,
    subtitle : String,
    icon : Painter,
    details : String,
    backgroundColor : Color
    ) {
    // Create a rounded card using the background color provided.
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        elevation =  CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        // Arrange the illustration and text content horizontally.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Full-color illustration (preserves original PNG colors)

            Image(
                painter = icon,
                contentDescription = title,
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.width(20.dp))
            // Arrange the title, subtitle and details vertically.
            Column(
                modifier = Modifier.weight(1f)
            ) {
                // Display the card heading.
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MyFundsColors.TextPrimary
                )

                Spacer(Modifier.height(6.dp))

                // Display a short introduction to the topic.
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary
                )
                Spacer(Modifier.height(4.dp))
                // Display the detailed budgeting information.
                Text(
                    text = details,
                    style =  MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary
                )
            }

        }

    }
}
