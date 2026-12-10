package com.example.myfunds.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/**
 * Displays a single row containing a descriptive label and its
 * corresponding value.
 *
 * The label is aligned to the left, while the value is aligned
 * to the right. The value can also be displayed using a custom
 * color to highlight important financial information.
 *
 * This component is reused by other result cards to present
 * financial details in a consistent format.
 *
 * @param label The description displayed on the left side.
 * @param value The corresponding value displayed on the right side.
 * @param valueColor The color used for the value. Defaults to
 *                   the application's primary text color.
 *
 * AI Contribution: 10%.
 * AI assisted with extracting the existing result-row UI from
 * the original CanIAffordIt screen into a reusable Composable.
 * The original display structure and functionality were retained.
 * AI primarily assisted with code organization and reusability.
 *
 * By:Youana
 */
@Composable
fun ResultLine(
    label: String,
    value: String,
    valueColor: Color = MyFundsColors.TextPrimary
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MyFundsColors.TextSecondary,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
    }
}
