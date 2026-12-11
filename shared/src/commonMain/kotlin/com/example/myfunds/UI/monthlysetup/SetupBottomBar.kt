/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.monthlysetup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** Sticky bottom area: save errors, "Plan saved!" message, Save and Discard buttons. */
@Composable
fun SetupBottomBar(
    errors: List<String>,
    saved: Boolean,
    onSave: () -> Unit,
    onDiscard: () -> Unit,
) {
    HorizontalDivider(color = MyFundsColors.Divider)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MyFundsColors.White)
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (errors.isNotEmpty()) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MyFundsColors.ErrorBackground),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
            ) {
                Column(Modifier.heightIn(max = 110.dp).verticalScroll(rememberScrollState()).padding(12.dp)) {
                    errors.forEach { Text(it, color = MyFundsColors.TextPrimary, style = MaterialTheme.typography.bodySmall) }
                }
            }
        }
        if (saved) {
            Text(
                "Plan saved!",
                color = MyFundsColors.Success,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp),
            )
        }
        Button(
            onClick = onSave,
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MyFundsColors.Teal,
                contentColor = MyFundsColors.TextPrimary,
            ),
            modifier = Modifier.fillMaxWidth().height(56.dp),
        ) { Text("Save plan", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium) }
        TextButton(onClick = onDiscard) {
            Text("Discard changes", fontWeight = FontWeight.Bold, color = MyFundsColors.TextSecondary)
        }
    }
}