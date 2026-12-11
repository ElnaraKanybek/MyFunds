package com.example.myfunds.Composables.Budget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfunds.Calculation.RebalanceResult

// The rebalancer's suggestion. Nothing is saved until the user taps Accept. AI MARIYA
@Composable
fun RebalancePreviewCard(
    result: RebalanceResult,
    onAccept: () -> Unit,
    onDiscard: () -> Unit
) {
    val textColor = MaterialTheme.colorScheme.onTertiary

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.tertiary, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Suggested rebalance", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = textColor)
        Text(result.message, fontSize = 13.sp, color = textColor)

        for (change in result.changes) {
            RebalanceChangeRow(change)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onAccept) { Text("Accept") }
            OutlinedButton(onClick = onDiscard) { Text("Discard") }
        }
    }
}
