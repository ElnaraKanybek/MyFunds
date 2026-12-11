package com.example.myfunds.Composables.Budget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Two buttons to fix mistakes in the spent amount of one category. Design idea with AI MARIYA
//  - "Set spent total": replaces the spent total with the number typed in "Amount spent"
//  - "Reset spending": sets the spent total back to 0 (after a confirmation)
@Composable
fun SpendingFixButtons(
    category: String,
    onSetTotal: () -> Unit,
    onReset: () -> Unit
) {
    var showConfirm by remember { mutableStateOf(false) }

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier) {
        OutlinedButton(onClick = onSetTotal) { Text("Set spent total") }
        OutlinedButton(onClick = { showConfirm = true }) { Text("Reset spending") }
    }

    if (showConfirm) {
        ConfirmDialog(
            title = "Reset $category spending?",
            message = "The spent amount of $category goes back to 0. Your budget amount stays the same.",
            confirmLabel = "Reset",
            onConfirm = {
                showConfirm = false
                onReset()
            },
            onDismiss = { showConfirm = false }
        )
    }
}
